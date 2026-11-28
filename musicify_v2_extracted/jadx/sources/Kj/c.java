package Kj;

import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h<K, V> f11269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f11270d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h<K, V> parentIterator, K k10, V v9) {
        super(k10, v9);
        kotlin.jvm.internal.l.g(parentIterator, "parentIterator");
        this.f11269c = parentIterator;
        this.f11270d = v9;
    }

    @Override // Kj.b, java.util.Map.Entry
    public final V getValue() {
        return this.f11270d;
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
    @Override // Kj.b, java.util.Map.Entry
    public final V setValue(V v9) {
        V v10 = this.f11270d;
        this.f11270d = v9;
        f<K, V, Map.Entry<K, V>> fVar = this.f11269c.f11293a;
        e<K, V> eVar = fVar.f11288e;
        K k10 = this.f11267a;
        if (!eVar.containsKey(k10)) {
            return v10;
        }
        boolean z10 = fVar.f3017c;
        if (!z10) {
            eVar.put(k10, v9);
        } else {
            if (!z10) {
                throw new NoSuchElementException();
            }
            E0.u uVar = ((E0.u[]) fVar.f3018d)[fVar.f3016b];
            Object obj = uVar.f3044b[uVar.f3046d];
            eVar.put(k10, v9);
            fVar.f(obj != null ? obj.hashCode() : 0, eVar.f11280c, obj, 0);
        }
        fVar.f11291h = eVar.f11282e;
        return v10;
    }
}
