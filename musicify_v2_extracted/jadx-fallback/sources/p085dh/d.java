package p085dh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<E> implements java.util.ListIterator<E>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ListIterator<E> f56887a;

    public d(java.util.ListIterator<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f56887a = r2
            return
    }

    @Override // java.util.ListIterator
    public final void add(E r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            java.util.ListIterator<E> r0 = r0.f56887a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
            r0 = this;
            java.util.ListIterator<E> r0 = r0.f56887a
            boolean r0 = r0.hasPrevious()
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final E next() {
            r0 = this;
            java.util.ListIterator<E> r0 = r0.f56887a
            java.lang.Object r0 = r0.next()
            return r0
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
            r0 = this;
            java.util.ListIterator<E> r0 = r0.f56887a
            int r0 = r0.nextIndex()
            return r0
    }

    @Override // java.util.ListIterator
    public final E previous() {
            r0 = this;
            java.util.ListIterator<E> r0 = r0.f56887a
            java.lang.Object r0 = r0.previous()
            return r0
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
            r0 = this;
            java.util.ListIterator<E> r0 = r0.f56887a
            int r0 = r0.previousIndex()
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.ListIterator
    public final void set(E r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
