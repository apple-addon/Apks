package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q0 extends java.util.AbstractList<java.lang.String> implements com.google.protobuf.Q, java.util.RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.protobuf.P f55803a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.ListIterator<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.ListIterator<java.lang.String> f55804a;

        @Override // java.util.ListIterator
        public final void add(java.lang.String r1) {
                r0 = this;
                java.lang.String r1 = (java.lang.String) r1
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f55804a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f55804a
                boolean r0 = r0.hasPrevious()
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final java.lang.Object next() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f55804a
                java.lang.Object r0 = r0.next()
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f55804a
                int r0 = r0.nextIndex()
                return r0
        }

        @Override // java.util.ListIterator
        public final java.lang.String previous() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f55804a
                java.lang.Object r0 = r0.previous()
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f55804a
                int r0 = r0.previousIndex()
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // java.util.ListIterator
        public final void set(java.lang.String r1) {
                r0 = this;
                java.lang.String r1 = (java.lang.String) r1
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.util.Iterator<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.Iterator<java.lang.String> f55805a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.Iterator<java.lang.String> r0 = r0.f55805a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.String next() {
                r0 = this;
                java.util.Iterator<java.lang.String> r0 = r0.f55805a
                java.lang.Object r0 = r0.next()
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // java.util.Iterator
        public final void remove() {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }
    }

    public Q0(com.google.protobuf.P r1) {
            r0 = this;
            r0.<init>()
            r0.f55803a = r1
            return
    }

    @Override // com.google.protobuf.Q
    public final java.lang.Object C(int r1) {
            r0 = this;
            com.google.protobuf.P r0 = r0.f55803a
            java.util.ArrayList r0 = r0.f55802b
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // com.google.protobuf.Q
    public final void G(com.google.protobuf.AbstractC4890h r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            com.google.protobuf.P r0 = r0.f55803a
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.google.protobuf.Q
    public final java.util.List<?> h() {
            r0 = this;
            com.google.protobuf.P r0 = r0.f55803a
            java.util.ArrayList r0 = r0.f55802b
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator<java.lang.String> iterator() {
            r1 = this;
            com.google.protobuf.Q0$b r0 = new com.google.protobuf.Q0$b
            r0.<init>()
            com.google.protobuf.P r1 = r1.f55803a
            java.util.Iterator r1 = r1.iterator()
            r0.f55805a = r1
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator<java.lang.String> listIterator(int r2) {
            r1 = this;
            com.google.protobuf.Q0$a r0 = new com.google.protobuf.Q0$a
            r0.<init>()
            com.google.protobuf.P r1 = r1.f55803a
            java.util.ListIterator r1 = r1.listIterator(r2)
            r0.f55804a = r1
            return r0
    }

    @Override // com.google.protobuf.Q
    public final com.google.protobuf.Q o() {
            r0 = this;
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            com.google.protobuf.P r0 = r0.f55803a
            int r0 = r0.size()
            return r0
    }

    @Override // com.google.protobuf.Q
    public final com.google.protobuf.AbstractC4890h t(int r1) {
            r0 = this;
            com.google.protobuf.P r0 = r0.f55803a
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }
}
