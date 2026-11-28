package Uf;

/* JADX INFO: renamed from: Uf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2475a<E> extends Uf.z0<java.lang.Object> implements java.util.ListIterator<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22736b;

    public AbstractC2475a(int r1, int r2) {
            r0 = this;
            r0.<init>()
            F3.m.v(r2, r1)
            r0.f22735a = r1
            r0.f22736b = r2
            return
    }

    public abstract E a(int r1);

    @Override // java.util.ListIterator
    @java.lang.Deprecated
    public final void add(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f22736b
            int r1 = r1.f22735a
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
            int r0 = r0.f22736b
            if (r0 <= 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
            r2 = this;
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L11
            int r0 = r2.f22736b
            int r1 = r0 + 1
            r2.f22736b = r1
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
            int r0 = r0.f22736b
            return r0
    }

    @Override // java.util.ListIterator
    public final E previous() {
            r1 = this;
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L11
            int r0 = r1.f22736b
            int r0 = r0 + (-1)
            r1.f22736b = r0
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
            int r0 = r0.f22736b
            int r0 = r0 + (-1)
            return r0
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
