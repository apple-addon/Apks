package F0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c<E> implements java.util.Iterator<E>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f3698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<E, F0.a> f3699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3700c;

    public c(java.lang.Object r1, java.util.Map<E, F0.a> r2) {
            r0 = this;
            r0.<init>()
            r0.f3698a = r1
            r0.f3699b = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f3700c
            java.util.Map<E, F0.a> r1 = r1.f3699b
            int r1 = r1.size()
            if (r0 >= r1) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final E next() {
            r3 = this;
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r3.f3698a
            int r1 = r3.f3700c
            int r1 = r1 + 1
            r3.f3700c = r1
            java.util.Map<E, F0.a> r1 = r3.f3699b
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L1d
            F0.a r1 = (F0.a) r1
            java.lang.Object r1 = r1.f3693b
            r3.f3698a = r1
            return r0
        L1d:
            java.util.ConcurrentModificationException r3 = new java.util.ConcurrentModificationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Hash code of an element ("
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ") has changed after it was added to the persistent set."
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r3.<init>(r0)
            throw r3
        L36:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            r3.<init>()
            throw r3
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
