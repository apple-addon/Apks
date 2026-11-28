package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j<T> extends D0.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D0.h<T> f2481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public D0.m<? extends T> f2483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2484f;

    public j(D0.h<T> r2, int r3) {
            r1 = this;
            int r0 = r2.f2478h
            r1.<init>(r3, r0)
            r1.f2481c = r2
            int r2 = r2.q()
            r1.f2482d = r2
            r2 = -1
            r1.f2484f = r2
            r1.b()
            return
    }

    public final void a() {
            r1 = this;
            int r0 = r1.f2482d
            D0.h<T> r1 = r1.f2481c
            int r1 = r1.q()
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
            r1.<init>()
            throw r1
    }

    @Override // D0.a, java.util.ListIterator
    public final void add(T r3) {
            r2 = this;
            r2.a()
            int r0 = r2.f2459a
            D0.h<T> r1 = r2.f2481c
            r1.add(r0, r3)
            int r3 = r2.f2459a
            int r3 = r3 + 1
            r2.f2459a = r3
            int r3 = r1.d()
            r2.f2460b = r3
            int r3 = r1.q()
            r2.f2482d = r3
            r3 = -1
            r2.f2484f = r3
            r2.b()
            return
    }

    public final void b() {
            r6 = this;
            D0.h<T> r0 = r6.f2481c
            java.lang.Object[] r1 = r0.f2476f
            if (r1 != 0) goto La
            r0 = 0
            r6.f2483e = r0
            return
        La:
            int r2 = r0.f2478h
            r3 = 1
            int r2 = r2 - r3
            r2 = r2 & (-32)
            int r4 = r6.f2459a
            if (r4 <= r2) goto L15
            r4 = r2
        L15:
            int r0 = r0.f2474d
            int r0 = r0 / 5
            int r0 = r0 + r3
            D0.m<? extends T> r5 = r6.f2483e
            if (r5 != 0) goto L26
            D0.m r3 = new D0.m
            r3.<init>(r1, r4, r2, r0)
            r6.f2483e = r3
            return
        L26:
            r5.f2459a = r4
            r5.f2460b = r2
            r5.f2488c = r0
            java.lang.Object[] r6 = r5.f2489d
            int r6 = r6.length
            if (r6 >= r0) goto L35
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r5.f2489d = r6
        L35:
            java.lang.Object[] r6 = r5.f2489d
            r0 = 0
            r6[r0] = r1
            if (r4 != r2) goto L3d
            r0 = r3
        L3d:
            r5.f2490e = r0
            int r4 = r4 - r0
            r5.b(r4, r3)
            return
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
            r4 = this;
            r4.a()
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3b
            int r0 = r4.f2459a
            r4.f2484f = r0
            D0.m<? extends T> r1 = r4.f2483e
            D0.h<T> r2 = r4.f2481c
            if (r1 != 0) goto L1c
            java.lang.Object[] r1 = r2.f2477g
            int r2 = r0 + 1
            r4.f2459a = r2
            r4 = r1[r0]
            return r4
        L1c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2d
            int r0 = r4.f2459a
            int r0 = r0 + 1
            r4.f2459a = r0
            java.lang.Object r4 = r1.next()
            return r4
        L2d:
            java.lang.Object[] r0 = r2.f2477g
            int r2 = r4.f2459a
            int r3 = r2 + 1
            r4.f2459a = r3
            int r4 = r1.f2460b
            int r2 = r2 - r4
            r4 = r0[r2]
            return r4
        L3b:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            r4.<init>()
            throw r4
    }

    @Override // java.util.ListIterator
    public final T previous() {
            r4 = this;
            r4.a()
            boolean r0 = r4.hasPrevious()
            if (r0 == 0) goto L35
            int r0 = r4.f2459a
            int r1 = r0 + (-1)
            r4.f2484f = r1
            D0.m<? extends T> r1 = r4.f2483e
            D0.h<T> r2 = r4.f2481c
            if (r1 != 0) goto L1e
            java.lang.Object[] r1 = r2.f2477g
            int r0 = r0 + (-1)
            r4.f2459a = r0
            r4 = r1[r0]
            return r4
        L1e:
            int r3 = r1.f2460b
            if (r0 <= r3) goto L2c
            java.lang.Object[] r1 = r2.f2477g
            int r0 = r0 + (-1)
            r4.f2459a = r0
            int r0 = r0 - r3
            r4 = r1[r0]
            return r4
        L2c:
            int r0 = r0 + (-1)
            r4.f2459a = r0
            java.lang.Object r4 = r1.previous()
            return r4
        L35:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            r4.<init>()
            throw r4
    }

    @Override // D0.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
            r4 = this;
            r4.a()
            int r0 = r4.f2484f
            r1 = -1
            if (r0 == r1) goto L27
            D0.h<T> r2 = r4.f2481c
            r2.e(r0)
            int r0 = r4.f2484f
            int r3 = r4.f2459a
            if (r0 >= r3) goto L15
            r4.f2459a = r0
        L15:
            int r0 = r2.d()
            r4.f2460b = r0
            int r0 = r2.q()
            r4.f2482d = r0
            r4.f2484f = r1
            r4.b()
            return
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>()
            throw r4
    }

    @Override // D0.a, java.util.ListIterator
    public final void set(T r3) {
            r2 = this;
            r2.a()
            int r0 = r2.f2484f
            r1 = -1
            if (r0 == r1) goto L17
            D0.h<T> r1 = r2.f2481c
            r1.set(r0, r3)
            int r3 = r1.q()
            r2.f2482d = r3
            r2.b()
            return
        L17:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
    }
}
