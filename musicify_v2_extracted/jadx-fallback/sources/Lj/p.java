package Lj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p<K, V> implements java.util.Iterator<Lj.a<V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f11844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<K, Lj.a<V>> f11845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11846c;

    public p(java.lang.Object r1, java.util.Map<K, Lj.a<V>> r2) {
            r0 = this;
            r0.<init>()
            r0.f11844a = r1
            r0.f11845b = r2
            return
    }

    public final Lj.a<V> a() {
            r3 = this;
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L38
            java.util.Map<K, Lj.a<V>> r0 = r3.f11845b
            java.lang.Object r1 = r3.f11844a
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L1d
            Lj.a r0 = (Lj.a) r0
            int r1 = r3.f11846c
            int r1 = r1 + 1
            r3.f11846c = r1
            java.lang.Object r1 = r0.f11810c
            r3.f11844a = r1
            return r0
        L1d:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Hash code of a key ("
            r1.<init>(r2)
            java.lang.Object r3 = r3.f11844a
            r1.append(r3)
            java.lang.String r3 = ") has changed after it was added to the persistent map."
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L38:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            r3.<init>()
            throw r3
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f11846c
            java.util.Map<K, Lj.a<V>> r1 = r1.f11845b
            int r1 = r1.size()
            if (r0 >= r1) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Object next() {
            r0 = this;
            Lj.a r0 = r0.a()
            return r0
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
