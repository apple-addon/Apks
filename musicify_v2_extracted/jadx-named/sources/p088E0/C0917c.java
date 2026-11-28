package p088E0;

import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: E0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0917c<K, V> extends C0916b<K, V> {

    /* JADX INFO: renamed from: c */
    public final C0923i<K, V> f3013c;

    /* JADX INFO: renamed from: d */
    public V f3014d;

    public C0917c(C0923i<K, V> c0923i, K k10, V v9) {
        super(k10, v9);
        this.f3013c = c0923i;
        this.f3014d = v9;
    }

    @Override // p088E0.C0916b, java.util.Map.Entry
    public final V getValue() {
        return this.f3014d;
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
    @Override // p088E0.C0916b, java.util.Map.Entry
    public final V setValue(V v9) {
        V v10 = this.f3014d;
        this.f3014d = v9;
        C0921g<K, V, Map.Entry<K, V>> c0921g = this.f3013c.f3033a;
        C0920f<K, V> c0920f = c0921g.f3028e;
        K k10 = this.f3011a;
        if (!c0920f.containsKey(k10)) {
            return v10;
        }
        boolean z10 = c0921g.f3020c;
        if (!z10) {
            c0920f.put(k10, v9);
        } else {
            if (!z10) {
                throw new NoSuchElementException();
            }
            AbstractC0935u abstractC0935u = ((AbstractC0935u[]) c0921g.f3021d)[c0921g.f3019b];
            Object obj = abstractC0935u.f3047b[abstractC0935u.f3049d];
            c0920f.put(k10, v9);
            c0921g.m1606f(obj != null ? obj.hashCode() : 0, c0920f.f3024c, obj, 0);
        }
        c0921g.f3031h = c0920f.f3026e;
        return v10;
    }
}
