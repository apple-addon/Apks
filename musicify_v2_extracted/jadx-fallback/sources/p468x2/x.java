package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x<T> implements java.util.Iterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p468x2.I f82889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f82890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Iterator<? extends T> f82891c;

    public x(p468x2.J r1, p468x2.I r2) {
            r0 = this;
            r0.<init>()
            r0.f82889a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f82890b = r2
            r0.f82891c = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            java.util.Iterator<? extends T> r0 = r0.f82891c
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final T next() {
            r4 = this;
            java.util.Iterator<? extends T> r0 = r4.f82891c
            java.lang.Object r0 = r0.next()
            x2.I r1 = r4.f82889a
            java.lang.Object r1 = r1.invoke(r0)
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.util.ArrayList r2 = r4.f82890b
            if (r1 == 0) goto L20
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L20
            java.util.Iterator<? extends T> r3 = r4.f82891c
            r2.add(r3)
            r4.f82891c = r1
            return r0
        L20:
            java.util.Iterator<? extends T> r1 = r4.f82891c
            boolean r1 = r1.hasNext()
            if (r1 != 0) goto L3a
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L3a
            java.lang.Object r1 = p042bi.v.l0(r2)
            java.util.Iterator r1 = (java.util.Iterator) r1
            r4.f82891c = r1
            p042bi.s.M(r2)
            goto L20
        L3a:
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
