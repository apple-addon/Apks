package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J<T> extends p042bi.AbstractC3139c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<T> f36217a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.ListIterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ListIterator<T> f36218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p042bi.J<T> f36219b;

        public a(p042bi.J<? extends T> r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f36219b = r1
                int r2 = p042bi.s.C(r2, r1)
                java.util.List<T> r1 = r1.f36217a
                java.util.ListIterator r1 = r1.listIterator(r2)
                r0.f36218a = r1
                return
        }

        @Override // java.util.ListIterator
        public final void add(T r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.ListIterator<T> r0 = r0.f36218a
                boolean r0 = r0.hasPrevious()
                return r0
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
                r0 = this;
                java.util.ListIterator<T> r0 = r0.f36218a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
                r0 = this;
                java.util.ListIterator<T> r0 = r0.f36218a
                java.lang.Object r0 = r0.previous()
                return r0
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
                r1 = this;
                java.util.ListIterator<T> r0 = r1.f36218a
                int r0 = r0.previousIndex()
                bi.J<T> r1 = r1.f36219b
                int r1 = p042bi.o.s(r1)
                int r1 = r1 - r0
                return r1
        }

        @Override // java.util.ListIterator
        public final T previous() {
                r0 = this;
                java.util.ListIterator<T> r0 = r0.f36218a
                java.lang.Object r0 = r0.next()
                return r0
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
                r1 = this;
                java.util.ListIterator<T> r0 = r1.f36218a
                int r0 = r0.nextIndex()
                bi.J<T> r1 = r1.f36219b
                int r1 = p042bi.o.s(r1)
                int r1 = r1 - r0
                return r1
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
        public final void set(T r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }
    }

    public J(java.util.List<? extends T> r2) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f36217a = r2
            return
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            java.util.List<T> r0 = r0.f36217a
            int r0 = r0.size()
            return r0
    }

    @Override // java.util.List
    public final T get(int r2) {
            r1 = this;
            java.util.List<T> r0 = r1.f36217a
            int r1 = p042bi.s.B(r2, r1)
            java.lang.Object r1 = r0.get(r1)
            return r1
    }

    @Override // p042bi.AbstractC3139c, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator<T> iterator() {
            r2 = this;
            bi.J$a r0 = new bi.J$a
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final java.util.ListIterator<T> listIterator() {
            r2 = this;
            bi.J$a r0 = new bi.J$a
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final java.util.ListIterator<T> listIterator(int r2) {
            r1 = this;
            bi.J$a r0 = new bi.J$a
            r0.<init>(r1, r2)
            return r0
    }
}
