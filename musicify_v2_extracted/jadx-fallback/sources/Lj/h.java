package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<K, V> implements java.util.Iterator<K>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lj.i<K, V> f11831a;

    public h(Lj.d<K, V> r3) {
            r2 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            Lj.i r0 = new Lj.i
            java.lang.Object r1 = r3.f11821b
            r0.<init>(r1, r3)
            r2.f11831a = r0
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            Lj.i<K, V> r0 = r0.f11831a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final K next() {
            r0 = this;
            Lj.i<K, V> r0 = r0.f11831a
            r0.a()
            java.lang.Object r0 = r0.f11834c
            return r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r0 = this;
            Lj.i<K, V> r0 = r0.f11831a
            r0.remove()
            return
    }
}
