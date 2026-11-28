package com.google.gson.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class NonNullElementWrapperList<E> extends java.util.AbstractList<E> implements java.util.RandomAccess {
    private final java.util.ArrayList<E> delegate;

    public NonNullElementWrapperList(java.util.ArrayList<E> r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.delegate = r1
            return
    }

    private E nonNull(E r1) {
            r0 = this;
            if (r1 == 0) goto L3
            return r1
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Element must be non-null"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int r2, E r3) {
            r1 = this;
            java.util.ArrayList<E> r0 = r1.delegate
            java.lang.Object r1 = r1.nonNull(r3)
            r0.add(r2, r1)
            return
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(java.lang.Object r1) {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            boolean r0 = r0.contains(r1)
            return r0
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(java.lang.Object r1) {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            boolean r0 = r0.equals(r1)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int r1) {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(java.lang.Object r1) {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            int r0 = r0.indexOf(r1)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(java.lang.Object r1) {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            int r0 = r0.lastIndexOf(r1)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int r1) {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            java.lang.Object r0 = r0.remove(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(java.lang.Object r1) {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            boolean r0 = r0.remove(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(java.util.Collection<?> r1) {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            boolean r0 = r0.removeAll(r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(java.util.Collection<?> r1) {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            boolean r0 = r0.retainAll(r1)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int r2, E r3) {
            r1 = this;
            java.util.ArrayList<E> r0 = r1.delegate
            java.lang.Object r1 = r1.nonNull(r3)
            java.lang.Object r1 = r0.set(r2, r1)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            int r0 = r0.size()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public java.lang.Object[] toArray() {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            java.lang.Object[] r0 = r0.toArray()
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] r1) {
            r0 = this;
            java.util.ArrayList<E> r0 = r0.delegate
            java.lang.Object[] r0 = r0.toArray(r1)
            return r0
    }
}
