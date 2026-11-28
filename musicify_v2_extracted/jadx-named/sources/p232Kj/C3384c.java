package p232Kj;

import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p088E0.AbstractC0935u;

/* JADX INFO: renamed from: Kj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3384c<K, V> extends C3383b<K, V> {

    /* JADX INFO: renamed from: c */
    public final C3389h<K, V> f11395c;

    /* JADX INFO: renamed from: d */
    public V f11396d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3384c(C3389h<K, V> parentIterator, K k10, V v9) {
        super(k10, v9);
        C19981l.m26525g(parentIterator, "parentIterator");
        this.f11395c = parentIterator;
        this.f11396d = v9;
    }

    @Override // p232Kj.C3383b, java.util.Map.Entry
    public final V getValue() {
        return this.f11396d;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // p232Kj.C3383b, java.util.Map.Entry
    public final V setValue(V v9) {
        V v10 = this.f11396d;
        this.f11396d = v9;
        C3387f<K, V, Map.Entry<K, V>> c3387f = this.f11395c.f11419a;
        C3386e<K, V> c3386e = c3387f.f11414e;
        K k10 = this.f11393a;
        if (!c3386e.containsKey(k10)) {
            return v10;
        }
        boolean z10 = c3387f.f3020c;
        if (!z10) {
            c3386e.put(k10, v9);
        } else {
            if (!z10) {
                throw new NoSuchElementException();
            }
            AbstractC0935u abstractC0935u = ((AbstractC0935u[]) c3387f.f3021d)[c3387f.f3019b];
            Object obj = abstractC0935u.f3047b[abstractC0935u.f3049d];
            c3386e.put(k10, v9);
            c3387f.m5273f(obj != null ? obj.hashCode() : 0, c3386e.f11406c, obj, 0);
        }
        c3387f.f11417h = c3386e.f11408e;
        return v10;
    }
}
