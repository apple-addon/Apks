package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<K, V> implements java.util.Iterator<java.util.Map.Entry<? extends K, ? extends V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lj.p<K, V> f11841a;

    public m(Lj.c<K, V> r3) {
            r2 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            Lj.p r0 = new Lj.p
            java.lang.Object r1 = r3.f11813a
            Kj.d<K, Lj.a<V>> r3 = r3.f11815c
            r0.<init>(r1, r3)
            r2.f11841a = r0
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            Lj.p<K, V> r0 = r0.f11841a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            Lj.p<K, V> r2 = r2.f11841a
            java.lang.Object r0 = r2.f11844a
            Lj.a r2 = r2.a()
            Kj.b r1 = new Kj.b
            V r2 = r2.f11808a
            r1.<init>(r0, r2)
            return r1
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
