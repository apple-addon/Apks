package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<K, V> extends p042bi.AbstractC3146j<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kj.d<K, V> f11297a;

    public o(Kj.d<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11297a = r2
            return
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            Kj.d<K, V> r0 = r0.f11297a
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            Kj.d<K, V> r0 = r0.f11297a
            int r0 = r0.d()
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<K> iterator() {
            r6 = this;
            Kj.p r0 = new Kj.p
            Kj.d<K, V> r6 = r6.f11297a
            Kj.s<K, V> r6 = r6.f11272a
            java.lang.String r1 = "node"
            kotlin.jvm.internal.l.g(r6, r1)
            r1 = 8
            E0.u[] r2 = new E0.u[r1]
            r3 = 0
        L10:
            if (r3 >= r1) goto L1d
            Kj.u r4 = new Kj.u
            r5 = 1
            r4.<init>(r5)
            r2[r3] = r4
            int r3 = r3 + 1
            goto L10
        L1d:
            r0.<init>(r6, r2)
            return r0
    }
}
