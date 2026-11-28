package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l<K, V> extends p042bi.AbstractC3142f<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E0.f<K, V> f3032a;

    public l(E0.f<K, V> r1) {
            r0 = this;
            r0.<init>()
            r0.f3032a = r1
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(V r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
            r0 = this;
            E0.f<K, V> r0 = r0.f3032a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            E0.f<K, V> r0 = r0.f3032a
            boolean r0 = r0.containsValue(r1)
            return r0
    }

    @Override // p042bi.AbstractC3142f
    public final int d() {
            r0 = this;
            E0.f<K, V> r0 = r0.f3032a
            int r0 = r0.c()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<V> iterator() {
            r6 = this;
            E0.m r0 = new E0.m
            r1 = 8
            E0.u[] r2 = new E0.u[r1]
            r3 = 0
        L7:
            if (r3 >= r1) goto L14
            E0.z r4 = new E0.z
            r5 = 0
            r4.<init>(r5)
            r2[r3] = r4
            int r3 = r3 + 1
            goto L7
        L14:
            E0.f<K, V> r6 = r6.f3032a
            r0.<init>(r6, r2)
            return r0
    }
}
