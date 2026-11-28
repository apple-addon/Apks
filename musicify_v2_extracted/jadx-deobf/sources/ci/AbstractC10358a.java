package ci;

import bi.AbstractC10070i;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: ci.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10358a<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractC10070i<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry<? extends K, ? extends V> element = (Map.Entry) obj;
        C19981l.m26525g(element, "element");
        return ((C10361d) this).f37921a.m14846h(element);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        C19981l.m26525g(element, "element");
        C10360c<K, V> c10360c = ((C10361d) this).f37921a;
        c10360c.getClass();
        c10360c.m14843c();
        int iM14848j = c10360c.m14848j((K) element.getKey());
        if (iM14848j >= 0) {
            V[] vArr = c10360c.f37902b;
            C19981l.m26522d(vArr);
            if (C19981l.m26521c(vArr[iM14848j], element.getValue())) {
                c10360c.m14852o(iM14848j);
                return true;
            }
        }
        return false;
    }
}
