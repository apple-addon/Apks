package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n<K, V> extends p042bi.AbstractC3146j<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lj.c<K, V> f11842a;

    public n(Lj.c<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11842a = r2
            return
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            Lj.c<K, V> r0 = r0.f11842a
            Kj.d<K, Lj.a<V>> r0 = r0.f11815c
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            Lj.c<K, V> r0 = r0.f11842a
            int r0 = r0.d()
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<K> iterator() {
            r1 = this;
            Lj.o r0 = new Lj.o
            Lj.c<K, V> r1 = r1.f11842a
            r0.<init>(r1)
            return r0
    }
}
