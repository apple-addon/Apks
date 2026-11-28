package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j<K, V> extends p042bi.AbstractC3145i<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E0.f<K, V> f3031a;

    public j(E0.f<K, V> r1) {
            r0 = this;
            r0.<init>()
            r0.f3031a = r1
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(K r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
            r0 = this;
            E0.f<K, V> r0 = r0.f3031a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            E0.f<K, V> r0 = r0.f3031a
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
            r0 = this;
            E0.f<K, V> r0 = r0.f3031a
            int r0 = r0.c()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator<K> iterator() {
            r6 = this;
            E0.k r0 = new E0.k
            r1 = 8
            E0.u[] r2 = new E0.u[r1]
            r3 = 0
        L7:
            if (r3 >= r1) goto L14
            E0.w r4 = new E0.w
            r5 = 0
            r4.<init>(r5)
            r2[r3] = r4
            int r3 = r3 + 1
            goto L7
        L14:
            E0.f<K, V> r6 = r6.f3031a
            r0.<init>(r6, r2)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            E0.f<K, V> r1 = r1.f3031a
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto Ld
            r1.remove(r2)
            r1 = 1
            return r1
        Ld:
            r1 = 0
            return r1
    }
}
