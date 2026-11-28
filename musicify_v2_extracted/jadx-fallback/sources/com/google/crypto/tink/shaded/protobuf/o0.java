package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends java.util.AbstractList<java.lang.String> implements com.google.crypto.tink.shaded.protobuf.E, java.util.RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.D f55505a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.ListIterator<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.ListIterator<java.lang.String> f55506a;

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
                java.util.ListIterator<java.lang.String> r0 = r0.f55506a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f55506a
                boolean r0 = r0.hasPrevious()
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final java.lang.Object next() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f55506a
                java.lang.Object r0 = r0.next()
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f55506a
                int r0 = r0.nextIndex()
                return r0
        }

        @Override // java.util.ListIterator
        public final java.lang.String previous() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f55506a
                java.lang.Object r0 = r0.previous()
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f55506a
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
        public java.util.Iterator<java.lang.String> f55507a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.Iterator<java.lang.String> r0 = r0.f55507a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.String next() {
                r0 = this;
                java.util.Iterator<java.lang.String> r0 = r0.f55507a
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

    public o0(com.google.crypto.tink.shaded.protobuf.D r1) {
            r0 = this;
            r0.<init>()
            r0.f55505a = r1
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final java.lang.Object C(int r1) {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.D r0 = r0.f55505a
            java.util.ArrayList r0 = r0.f55380b
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final void D0(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.D r0 = r0.f55505a
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final java.util.List<?> h() {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.D r0 = r0.f55505a
            java.util.ArrayList r0 = r0.f55380b
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator<java.lang.String> iterator() {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.o0$b r0 = new com.google.crypto.tink.shaded.protobuf.o0$b
            r0.<init>()
            com.google.crypto.tink.shaded.protobuf.D r1 = r1.f55505a
            java.util.Iterator r1 = r1.iterator()
            r0.f55507a = r1
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator<java.lang.String> listIterator(int r2) {
            r1 = this;
            com.google.crypto.tink.shaded.protobuf.o0$a r0 = new com.google.crypto.tink.shaded.protobuf.o0$a
            r0.<init>()
            com.google.crypto.tink.shaded.protobuf.D r1 = r1.f55505a
            java.util.ListIterator r1 = r1.listIterator(r2)
            r0.f55506a = r1
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.E
    public final com.google.crypto.tink.shaded.protobuf.E o() {
            r0 = this;
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.D r0 = r0.f55505a
            int r0 = r0.size()
            return r0
    }
}
