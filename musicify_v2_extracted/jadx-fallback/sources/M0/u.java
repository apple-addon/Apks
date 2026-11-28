package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u<T> implements java.util.ListIterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M0.q<T> f11947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11950d;

    public u(M0.q<T> r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f11947a = r1
            int r2 = r2 + (-1)
            r0.f11948b = r2
            r2 = -1
            r0.f11949c = r2
            int r1 = M0.r.d(r1)
            r0.f11950d = r1
            return
    }

    public final void a() {
            r1 = this;
            M0.q<T> r0 = r1.f11947a
            int r0 = M0.r.d(r0)
            int r1 = r1.f11950d
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
            r1.<init>()
            throw r1
    }

    @Override // java.util.ListIterator
    public final void add(T r3) {
            r2 = this;
            r2.a()
            int r0 = r2.f11948b
            int r0 = r0 + 1
            M0.q<T> r1 = r2.f11947a
            r1.add(r0, r3)
            r3 = -1
            r2.f11949c = r3
            int r3 = r2.f11948b
            int r3 = r3 + 1
            r2.f11948b = r3
            int r3 = M0.r.d(r1)
            r2.f11950d = r3
            return
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            int r0 = r2.f11948b
            M0.q<T> r2 = r2.f11947a
            int r2 = r2.size()
            r1 = 1
            int r2 = r2 - r1
            if (r0 >= r2) goto Ld
            return r1
        Ld:
            r2 = 0
            return r2
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
            r0 = this;
            int r0 = r0.f11948b
            if (r0 < 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
            r3 = this;
            r3.a()
            int r0 = r3.f11948b
            int r0 = r0 + 1
            r3.f11949c = r0
            M0.q<T> r1 = r3.f11947a
            int r2 = r1.size()
            M0.r.a(r0, r2)
            java.lang.Object r1 = r1.get(r0)
            r3.f11948b = r0
            return r1
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
            r0 = this;
            int r0 = r0.f11948b
            int r0 = r0 + 1
            return r0
    }

    @Override // java.util.ListIterator
    public final T previous() {
            r3 = this;
            r3.a()
            int r0 = r3.f11948b
            M0.q<T> r1 = r3.f11947a
            int r2 = r1.size()
            M0.r.a(r0, r2)
            int r0 = r3.f11948b
            r3.f11949c = r0
            java.lang.Object r0 = r1.get(r0)
            int r1 = r3.f11948b
            int r1 = r1 + (-1)
            r3.f11948b = r1
            return r0
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
            r0 = this;
            int r0 = r0.f11948b
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
            r3 = this;
            r3.a()
            int r0 = r3.f11949c
            M0.q<T> r1 = r3.f11947a
            r1.remove(r0)
            int r0 = r3.f11948b
            r2 = -1
            int r0 = r0 + r2
            r3.f11948b = r0
            r3.f11949c = r2
            int r0 = M0.r.d(r1)
            r3.f11950d = r0
            return
    }

    @Override // java.util.ListIterator
    public final void set(T r3) {
            r2 = this;
            r2.a()
            int r0 = r2.f11949c
            if (r0 < 0) goto L13
            M0.q<T> r1 = r2.f11947a
            r1.set(r0, r3)
            int r3 = M0.r.d(r1)
            r2.f11950d = r3
            return
        L13:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()"
            r2.<init>(r3)
            throw r2
    }
}
