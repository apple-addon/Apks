package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<K, V> implements java.util.Iterator<java.util.Map.Entry<K, V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lj.i<K, V> f11829a;

    public f(Lj.d<K, V> r3) {
            r2 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            Lj.i r0 = new Lj.i
            java.lang.Object r1 = r3.f11821b
            r0.<init>(r1, r3)
            r2.f11829a = r0
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            Lj.i<K, V> r0 = r0.f11829a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r3 = this;
            Lj.i<K, V> r3 = r3.f11829a
            Lj.a r0 = r3.a()
            Lj.b r1 = new Lj.b
            Lj.d<K, V> r2 = r3.f11833b
            Kj.e<K, Lj.a<V>> r2 = r2.f11823d
            java.lang.Object r3 = r3.f11834c
            r1.<init>(r2, r3, r0)
            return r1
    }

    @Override // java.util.Iterator
    public final void remove() {
            r0 = this;
            Lj.i<K, V> r0 = r0.f11829a
            r0.remove()
            return
    }
}
