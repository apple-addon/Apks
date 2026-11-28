package E0;

import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i<K, V> f3010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f3011d;

    public c(i<K, V> iVar, K k10, V v9) {
        super(k10, v9);
        this.f3010c = iVar;
        this.f3011d = v9;
    }

    @Override // E0.b, java.util.Map.Entry
    public final V getValue() {
        return this.f3011d;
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
    @Override // E0.b, java.util.Map.Entry
    public final V setValue(V v9) {
        V v10 = this.f3011d;
        this.f3011d = v9;
        g<K, V, Map.Entry<K, V>> gVar = this.f3010c.f3030a;
        f<K, V> fVar = gVar.f3025e;
        K k10 = this.f3008a;
        if (!fVar.containsKey(k10)) {
            return v10;
        }
        boolean z10 = gVar.f3017c;
        if (!z10) {
            fVar.put(k10, v9);
        } else {
            if (!z10) {
                throw new NoSuchElementException();
            }
            u uVar = ((u[]) gVar.f3018d)[gVar.f3016b];
            Object obj = uVar.f3044b[uVar.f3046d];
            fVar.put(k10, v9);
            gVar.f(obj != null ? obj.hashCode() : 0, fVar.f3021c, obj, 0);
        }
        gVar.f3028h = fVar.f3023e;
        return v10;
    }
}
