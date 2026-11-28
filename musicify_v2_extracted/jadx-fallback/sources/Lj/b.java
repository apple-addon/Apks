package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<K, V> extends Kj.b<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Map<K, Lj.a<V>> f11811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lj.a<V> f11812d;

    public b(java.util.Map<K, Lj.a<V>> r2, K r3, Lj.a<V> r4) {
            r1 = this;
            java.lang.String r0 = "mutableMap"
            kotlin.jvm.internal.l.g(r2, r0)
            V r0 = r4.f11808a
            r1.<init>(r3, r0)
            r1.f11811c = r2
            r1.f11812d = r4
            return
    }

    @Override // Kj.b, java.util.Map.Entry
    public final V getValue() {
            r0 = this;
            Lj.a<V> r0 = r0.f11812d
            V r0 = r0.f11808a
            return r0
    }

    @Override // Kj.b, java.util.Map.Entry
    public final V setValue(V r5) {
            r4 = this;
            Lj.a<V> r0 = r4.f11812d
            Lj.a r1 = new Lj.a
            java.lang.Object r2 = r0.f11809b
            java.lang.Object r3 = r0.f11810c
            r1.<init>(r5, r2, r3)
            r4.f11812d = r1
            java.util.Map<K, Lj.a<V>> r5 = r4.f11811c
            K r4 = r4.f11267a
            r5.put(r4, r1)
            V r4 = r0.f11808a
            return r4
    }
}
