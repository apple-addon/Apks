package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface O0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Collection<java.lang.Object>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F.I<java.lang.Object> f64862a;

        public a(int r2) {
                r1 = this;
                int r2 = F.T.f3539a
                F.I r2 = new F.I
                r0 = 6
                r2.<init>(r0)
                r1.<init>()
                r1.f64862a = r2
                return
        }

        @Override // java.util.Collection
        public final boolean add(java.lang.Object r1) {
                r0 = this;
                F.I<java.lang.Object> r0 = r0.f64862a
                boolean r0 = r0.b(r1)
                return r0
        }

        @Override // java.util.Collection
        public final boolean addAll(java.util.Collection<? extends java.lang.Object> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.util.Collection
        public final void clear() {
                r0 = this;
                F.I<java.lang.Object> r0 = r0.f64862a
                r0.c()
                return
        }

        @Override // java.util.Collection
        public final boolean contains(java.lang.Object r1) {
                r0 = this;
                F.I<java.lang.Object> r0 = r0.f64862a
                boolean r0 = r0.a(r1)
                return r0
        }

        @Override // java.util.Collection
        public final boolean containsAll(java.util.Collection<?> r3) {
                r2 = this;
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.Iterator r3 = r3.iterator()
            L6:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L1a
                java.lang.Object r0 = r3.next()
                F.I<java.lang.Object> r1 = r2.f64862a
                boolean r0 = r1.a(r0)
                if (r0 != 0) goto L6
                r2 = 0
                return r2
            L1a:
                r2 = 1
                return r2
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
                r0 = this;
                F.I<java.lang.Object> r0 = r0.f64862a
                int r0 = r0.f3537g
                if (r0 != 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final java.util.Iterator<java.lang.Object> iterator() {
                r1 = this;
                F.I<java.lang.Object> r1 = r1.f64862a
                r1.getClass()
                F.J r0 = new F.J
                r0.<init>(r1)
                F.J$a r1 = new F.J$a
                r1.<init>(r0)
                return r1
        }

        @Override // java.util.Collection
        public final boolean remove(java.lang.Object r1) {
                r0 = this;
                F.I<java.lang.Object> r0 = r0.f64862a
                boolean r0 = r0.g(r1)
                return r0
        }

        @Override // java.util.Collection
        public final boolean removeAll(java.util.Collection<?> r1) {
                r0 = this;
                F.I<java.lang.Object> r0 = r0.f64862a
                boolean r0 = r0.g(r1)
                return r0
        }

        @Override // java.util.Collection
        public final boolean removeIf(java.util.function.Predicate<? super java.lang.Object> r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        @Override // java.util.Collection
        public final boolean retainAll(java.util.Collection<?> r1) {
                r0 = this;
                F.I<java.lang.Object> r0 = r0.f64862a
                boolean r0 = r0.i(r1)
                return r0
        }

        @Override // java.util.Collection
        public final int size() {
                r0 = this;
                F.I<java.lang.Object> r0 = r0.f64862a
                int r0 = r0.f3537g
                return r0
        }

        @Override // java.util.Collection
        public final java.lang.Object[] toArray() {
                r0 = this;
                java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.a(r0)
                return r0
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] r1) {
                r0 = this;
                java.lang.Object[] r0 = kotlin.jvm.internal.C5262f.b(r0, r1)
                return r0
        }
    }

    void a(m1.O0.a r1);

    boolean b(java.lang.Object r1, java.lang.Object r2);
}
