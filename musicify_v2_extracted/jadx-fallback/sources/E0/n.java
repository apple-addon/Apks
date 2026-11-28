package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n<K, V> extends p042bi.AbstractC3146j<java.util.Map.Entry<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E0.d<K, V> f3033a;

    public n(E0.d<K, V> r1) {
            r0 = this;
            r0.<init>()
            r0.f3033a = r1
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
            if (r3 != 0) goto Lb
            goto L32
        Lb:
            java.lang.Object r0 = r3.getKey()
            E0.d<K, V> r2 = r2.f3033a
            java.lang.Object r0 = r2.get(r0)
            if (r0 == 0) goto L20
            java.lang.Object r2 = r3.getValue()
            boolean r2 = r0.equals(r2)
            return r2
        L20:
            java.lang.Object r0 = r3.getValue()
            if (r0 != 0) goto L32
            java.lang.Object r3 = r3.getKey()
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto L32
            r2 = 1
            return r2
        L32:
            return r1
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            E0.d<K, V> r0 = r0.f3033a
            int r0 = r0.d()
            return r0
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            r6 = this;
            E0.o r0 = new E0.o
            E0.d<K, V> r6 = r6.f3033a
            E0.t<K, V> r6 = r6.f3013a
            r1 = 8
            E0.u[] r2 = new E0.u[r1]
            r3 = 0
        Lb:
            if (r3 >= r1) goto L18
            E0.v r4 = new E0.v
            r5 = 0
            r4.<init>(r5)
            r2[r3] = r4
            int r3 = r3 + 1
            goto Lb
        L18:
            r0.<init>(r6, r2)
            return r0
    }
}
