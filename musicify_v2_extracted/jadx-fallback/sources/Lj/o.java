package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<K, V> implements java.util.Iterator<K>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lj.p<K, V> f11843a;

    public o(Lj.c<K, V> r3) {
            r2 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            Lj.p r0 = new Lj.p
            java.lang.Object r1 = r3.f11813a
            Kj.d<K, Lj.a<V>> r3 = r3.f11815c
            r0.<init>(r1, r3)
            r2.f11843a = r0
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            Lj.p<K, V> r0 = r0.f11843a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final K next() {
            r1 = this;
            Lj.p<K, V> r1 = r1.f11843a
            java.lang.Object r0 = r1.f11844a
            r1.a()
            return r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }
}
