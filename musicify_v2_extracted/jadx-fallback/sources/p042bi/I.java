package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I<T> extends p042bi.AbstractC3143g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f36214a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.ListIterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ListIterator<T> f36215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p042bi.I<T> f36216b;

        public a(p042bi.I<T> r2, int r3) {
                r1 = this;
                r1.<init>()
                r1.f36216b = r2
                java.util.ArrayList r0 = r2.f36214a
                int r2 = p042bi.s.C(r3, r2)
                java.util.ListIterator r2 = r0.listIterator(r2)
                r1.f36215a = r2
                return
        }

        @Override // java.util.ListIterator
        public final void add(T r1) {
                r0 = this;
                java.util.ListIterator<T> r0 = r0.f36215a
                r0.add(r1)
                r0.previous()
                return
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.ListIterator<T> r0 = r0.f36215a
                boolean r0 = r0.hasPrevious()
                return r0
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
                r0 = this;
                java.util.ListIterator<T> r0 = r0.f36215a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
                r0 = this;
                java.util.ListIterator<T> r0 = r0.f36215a
                java.lang.Object r0 = r0.previous()
                return r0
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r1 = this;
                java.util.ListIterator<T> r0 = r1.f36215a
                int r0 = r0.previousIndex()
                bi.I<T> r1 = r1.f36216b
                int r1 = p042bi.o.s(r1)
                int r1 = r1 - r0
                return r1
        }

        @Override // java.util.ListIterator
        public final T previous() {
                r0 = this;
                java.util.ListIterator<T> r0 = r0.f36215a
                java.lang.Object r0 = r0.next()
                return r0
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r1 = this;
                java.util.ListIterator<T> r0 = r1.f36215a
                int r0 = r0.nextIndex()
                bi.I<T> r1 = r1.f36216b
                int r1 = p042bi.o.s(r1)
                int r1 = r1 - r0
                return r1
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
                r0 = this;
                java.util.ListIterator<T> r0 = r0.f36215a
                r0.remove()
                return
        }

        @Override // java.util.ListIterator
        public final void set(T r1) {
                r0 = this;
                java.util.ListIterator<T> r0 = r0.f36215a
                r0.set(r1)
                return
        }
    }

    public I(java.util.ArrayList r1) {
            r0 = this;
            r0.<init>()
            r0.f36214a = r1
            return
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int r2, T r3) {
            r1 = this;
            java.util.ArrayList r0 = r1.f36214a
            int r1 = p042bi.s.C(r2, r1)
            r0.add(r1, r3)
            return
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
            r0 = this;
            java.util.ArrayList r0 = r0.f36214a
            r0.clear()
            return
    }

    @Override // p042bi.AbstractC3143g
    public final int d() {
            r0 = this;
            java.util.ArrayList r0 = r0.f36214a
            int r0 = r0.size()
            return r0
    }

    @Override // p042bi.AbstractC3143g
    public final T e(int r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f36214a
            int r1 = p042bi.s.B(r2, r1)
            java.lang.Object r1 = r0.remove(r1)
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public final T get(int r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f36214a
            int r1 = p042bi.s.B(r2, r1)
            java.lang.Object r1 = r0.get(r1)
            return r1
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator<T> iterator() {
            r2 = this;
            bi.I$a r0 = new bi.I$a
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator<T> listIterator() {
            r2 = this;
            bi.I$a r0 = new bi.I$a
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.util.ListIterator<T> listIterator(int r2) {
            r1 = this;
            bi.I$a r0 = new bi.I$a
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public final T set(int r2, T r3) {
            r1 = this;
            java.util.ArrayList r0 = r1.f36214a
            int r1 = p042bi.s.B(r2, r1)
            java.lang.Object r1 = r0.set(r1, r3)
            return r1
    }
}
