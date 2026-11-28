package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends java.util.AbstractList<java.lang.String> implements java.util.RandomAccess, p109ej.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p109ej.m f57436a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.ListIterator<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.ListIterator<java.lang.String> f57437a;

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
                java.util.ListIterator<java.lang.String> r0 = r0.f57437a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f57437a
                boolean r0 = r0.hasPrevious()
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final java.lang.Object next() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f57437a
                java.lang.Object r0 = r0.next()
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f57437a
                int r0 = r0.nextIndex()
                return r0
        }

        @Override // java.util.ListIterator
        public final java.lang.String previous() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f57437a
                java.lang.Object r0 = r0.previous()
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r0 = this;
                java.util.ListIterator<java.lang.String> r0 = r0.f57437a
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
        public java.util.Iterator<java.lang.String> f57438a;

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.Iterator<java.lang.String> r0 = r0.f57438a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final java.lang.String next() {
                r0 = this;
                java.util.Iterator<java.lang.String> r0 = r0.f57438a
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

    public w(p109ej.m r1) {
            r0 = this;
            r0.<init>()
            r0.f57436a = r1
            return
    }

    @Override // p109ej.n
    public final void A0(p109ej.o r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            ej.m r0 = r0.f57436a
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // p109ej.n
    public final java.util.List<?> h() {
            r0 = this;
            ej.m r0 = r0.f57436a
            java.util.ArrayList r0 = r0.f57401a
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            return r0
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator<java.lang.String> iterator() {
            r1 = this;
            ej.w$b r0 = new ej.w$b
            r0.<init>()
            ej.m r1 = r1.f57436a
            java.util.Iterator r1 = r1.iterator()
            r0.f57438a = r1
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator<java.lang.String> listIterator(int r2) {
            r1 = this;
            ej.w$a r0 = new ej.w$a
            r0.<init>()
            ej.m r1 = r1.f57436a
            java.util.ListIterator r1 = r1.listIterator(r2)
            r0.f57437a = r1
            return r0
    }

    @Override // p109ej.n
    public final p109ej.w o() {
            r0 = this;
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            ej.m r0 = r0.f57436a
            int r0 = r0.size()
            return r0
    }

    @Override // p109ej.n
    public final p109ej.c t(int r1) {
            r0 = this;
            ej.m r0 = r0.f57436a
            ej.c r0 = r0.t(r1)
            return r0
    }
}
