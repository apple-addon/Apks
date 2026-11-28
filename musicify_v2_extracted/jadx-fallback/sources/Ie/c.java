package Ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements java.util.ListIterator, java.util.Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ie.f f7619c;

    public c(Ie.f r2, int r3) {
            r1 = this;
            int r0 = r2.size()
            r1.<init>()
            if (r3 < 0) goto L12
            if (r3 > r0) goto L12
            r1.f7617a = r0
            r1.f7618b = r3
            r1.f7619c = r2
            return
        L12:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "index"
            java.lang.String r2 = Ie.l.c(r3, r0, r2)
            r1.<init>(r2)
            throw r1
    }

    public final java.lang.Object a(int r1) {
            r0 = this;
            Ie.f r0 = r0.f7619c
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // java.util.ListIterator
    @java.lang.Deprecated
    public final void add(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f7618b
            int r1 = r1.f7617a
            if (r0 >= r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
            r0 = this;
            int r0 = r0.f7618b
            if (r0 <= 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L11
            int r0 = r2.f7618b
            int r1 = r0 + 1
            r2.f7618b = r1
            java.lang.Object r2 = r2.a(r0)
            return r2
        L11:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
            r0 = this;
            int r0 = r0.f7618b
            return r0
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
            r1 = this;
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L11
            int r0 = r1.f7618b
            int r0 = r0 + (-1)
            r1.f7618b = r0
            java.lang.Object r1 = r1.a(r0)
            return r1
        L11:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
            r0 = this;
            int r0 = r0.f7618b
            int r0 = r0 + (-1)
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    @java.lang.Deprecated
    public final void remove() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.ListIterator
    @java.lang.Deprecated
    public final void set(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }
}
