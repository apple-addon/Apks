package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m<K, V> extends p042bi.AbstractC3146j<java.util.Map.Entry<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kj.d<K, V> f11296a;

    public m(Kj.d<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11296a = r2
            return
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r3, r0)
            Kj.d<K, V> r2 = r2.f11296a
            java.lang.String r0 = "map"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r3.getKey()
            java.lang.Object r0 = r2.get(r0)
            if (r0 == 0) goto L27
            java.lang.Object r2 = r3.getValue()
            boolean r2 = r0.equals(r2)
            return r2
        L27:
            java.lang.Object r0 = r3.getValue()
            if (r0 != 0) goto L39
            java.lang.Object r3 = r3.getKey()
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto L39
            r2 = 1
            return r2
        L39:
            return r1
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            Kj.d<K, V> r0 = r0.f11296a
            int r0 = r0.d()
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            r6 = this;
            Kj.n r0 = new Kj.n
            Kj.d<K, V> r6 = r6.f11296a
            Kj.s<K, V> r6 = r6.f11272a
            java.lang.String r1 = "node"
            kotlin.jvm.internal.l.g(r6, r1)
            r1 = 8
            E0.u[] r2 = new E0.u[r1]
            r3 = 0
        L10:
            if (r3 >= r1) goto L1d
            Kj.t r4 = new Kj.t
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
