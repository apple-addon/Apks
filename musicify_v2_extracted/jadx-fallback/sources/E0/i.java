package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i<K, V> implements java.util.Iterator<java.util.Map.Entry<K, V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E0.g<K, V, java.util.Map.Entry<K, V>> f3030a;

    public i(E0.f<K, V> r5) {
            r4 = this;
            r4.<init>()
            r0 = 8
            E0.u[] r1 = new E0.u[r0]
            r2 = 0
        L8:
            if (r2 >= r0) goto L14
            E0.y r3 = new E0.y
            r3.<init>(r4)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L8
        L14:
            E0.g r0 = new E0.g
            r0.<init>(r5, r1)
            r4.f3030a = r0
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            E0.g<K, V, java.util.Map$Entry<K, V>> r0 = r0.f3030a
            boolean r0 = r0.f3017c
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r0 = this;
            E0.g<K, V, java.util.Map$Entry<K, V>> r0 = r0.f3030a
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            return r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r0 = this;
            E0.g<K, V, java.util.Map$Entry<K, V>> r0 = r0.f3030a
            r0.remove()
            return
    }
}
