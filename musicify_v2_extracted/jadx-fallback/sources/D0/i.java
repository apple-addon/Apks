package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i<T> extends D0.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T[] f2479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D0.m<T> f2480d;

    public i(int r1, int r2, int r3, java.lang.Object[] r4, java.lang.Object[] r5) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f2479c = r5
            int r2 = r2 + (-1)
            r2 = r2 & (-32)
            if (r1 <= r2) goto Lc
            r1 = r2
        Lc:
            D0.m r5 = new D0.m
            r5.<init>(r4, r1, r2, r3)
            r0.f2480d = r5
            return
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
            r3 = this;
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L27
            D0.m<T> r0 = r3.f2480d
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L19
            int r1 = r3.f2459a
            int r1 = r1 + 1
            r3.f2459a = r1
            java.lang.Object r3 = r0.next()
            return r3
        L19:
            int r1 = r3.f2459a
            int r2 = r1 + 1
            r3.f2459a = r2
            int r0 = r0.f2460b
            int r1 = r1 - r0
            T[] r3 = r3.f2479c
            r3 = r3[r1]
            return r3
        L27:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            r3.<init>()
            throw r3
    }

    @Override // java.util.ListIterator
    public final T previous() {
            r3 = this;
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L21
            int r0 = r3.f2459a
            D0.m<T> r1 = r3.f2480d
            int r2 = r1.f2460b
            if (r0 <= r2) goto L18
            int r0 = r0 + (-1)
            r3.f2459a = r0
            int r0 = r0 - r2
            T[] r3 = r3.f2479c
            r3 = r3[r0]
            return r3
        L18:
            int r0 = r0 + (-1)
            r3.f2459a = r0
            java.lang.Object r3 = r1.previous()
            return r3
        L21:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            r3.<init>()
            throw r3
    }
}
