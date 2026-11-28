package p085dh;

import p085dh.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<E, P extends p085dh.b> implements java.util.List<E>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<E> f56885a;

    public a(java.util.List<? extends E> r1) {
            r0 = this;
            r0.<init>()
            r0.f56885a = r1
            return
    }

    @Override // java.util.List
    public final void add(int r1, E r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(E r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final boolean addAll(int r1, java.util.Collection<? extends E> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection<? extends E> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            java.util.List<E> r0 = r0.f56885a
            boolean r0 = r0.contains(r1)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.List<E> r1 = r1.f56885a
            boolean r1 = r1.containsAll(r2)
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            java.util.List<E> r0 = r0.f56885a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            return r0
    }

    @Override // java.util.List
    public final E get(int r1) {
            r0 = this;
            java.util.List<E> r0 = r0.f56885a
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
            r0 = this;
            java.util.List<E> r0 = r0.f56885a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r1) {
            r0 = this;
            java.util.List<E> r0 = r0.f56885a
            int r0 = r0.indexOf(r1)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r0 = this;
            java.util.List<E> r0 = r0.f56885a
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator<E> iterator() {
            r1 = this;
            dh.c r0 = new dh.c
            java.util.List<E> r1 = r1.f56885a
            java.util.Iterator r1 = r1.iterator()
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r1) {
            r0 = this;
            java.util.List<E> r0 = r0.f56885a
            int r0 = r0.lastIndexOf(r1)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator<E> listIterator() {
            r1 = this;
            dh.d r0 = new dh.d
            java.util.List<E> r1 = r1.f56885a
            java.util.ListIterator r1 = r1.listIterator()
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator<E> listIterator(int r2) {
            r1 = this;
            dh.d r0 = new dh.d
            java.util.List<E> r1 = r1.f56885a
            java.util.ListIterator r1 = r1.listIterator(r2)
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.List
    public final E remove(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection<? extends java.lang.Object> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final void replaceAll(java.util.function.UnaryOperator<E> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection<? extends java.lang.Object> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final E set(int r1, E r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r0 = this;
            java.util.List<E> r0 = r0.f56885a
            int r0 = r0.size()
            return r0
    }

    @Override // java.util.List
    public final void sort(java.util.Comparator<? super E> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.List
    public final java.util.List<E> subList(int r1, int r2) {
            r0 = this;
            java.util.List<E> r0 = r0.f56885a
            java.util.List r0 = r0.subList(r1, r2)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final java.lang.Object[] toArray() {
            r0 = this;
            java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.a(r0)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] r2) {
            r1 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object[] r1 = kotlin.jvm.internal.C5262f.b(r1, r2)
            return r1
    }

    public final java.lang.String toString() {
            r0 = this;
            java.util.List<E> r0 = r0.f56885a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
