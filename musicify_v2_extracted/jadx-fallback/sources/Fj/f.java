package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<T, R, E> implements Fj.i<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fj.i<T> f4476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<T, R> f4477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<R, java.util.Iterator<E>> f4478c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<E>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Iterator<T> f4479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.Iterator<? extends E> f4480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Fj.f<T, R, E> f4482d;

        public a(Fj.f<T, R, E> r1) {
                r0 = this;
                r0.<init>()
                r0.f4482d = r1
                Fj.i<T> r1 = r1.f4476a
                java.util.Iterator r1 = r1.iterator()
                r0.f4479a = r1
                return
        }

        public final boolean a() {
                r4 = this;
                java.util.Iterator<? extends E> r0 = r4.f4480b
                r1 = 1
                if (r0 == 0) goto Le
                boolean r0 = r0.hasNext()
                if (r0 == 0) goto Le
                r4.f4481c = r1
                return r1
            Le:
                java.util.Iterator<T> r0 = r4.f4479a
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L35
                java.lang.Object r0 = r0.next()
                Fj.f<T, R, E> r2 = r4.f4482d
                oi.l<R, java.util.Iterator<E>> r3 = r2.f4478c
                oi.l<T, R> r2 = r2.f4477b
                java.lang.Object r0 = r2.invoke(r0)
                java.lang.Object r0 = r3.invoke(r0)
                java.util.Iterator r0 = (java.util.Iterator) r0
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto Le
                r4.f4480b = r0
                r4.f4481c = r1
                return r1
            L35:
                r0 = 2
                r4.f4481c = r0
                r0 = 0
                r4.f4480b = r0
                r4 = 0
                return r4
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r2 = this;
                int r0 = r2.f4481c
                r1 = 1
                if (r0 != r1) goto L6
                return r1
            L6:
                r1 = 2
                if (r0 != r1) goto Lb
                r2 = 0
                return r2
            Lb:
                boolean r2 = r2.a()
                return r2
        }

        @Override // java.util.Iterator
        public final E next() {
                r2 = this;
                int r0 = r2.f4481c
                r1 = 2
                if (r0 == r1) goto L21
                if (r0 != 0) goto L14
                boolean r0 = r2.a()
                if (r0 == 0) goto Le
                goto L14
            Le:
                java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                r2.<init>()
                throw r2
            L14:
                r0 = 0
                r2.f4481c = r0
                java.util.Iterator<? extends E> r2 = r2.f4480b
                kotlin.jvm.internal.l.d(r2)
                java.lang.Object r2 = r2.next()
                return r2
            L21:
                java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                r2.<init>()
                throw r2
        }

        @Override // java.util.Iterator
        public final void remove() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r1.<init>(r0)
                throw r1
        }
    }

    public f(Fj.i<? extends T> r2, p308oi.l<? super T, ? extends R> r3, p308oi.l<? super R, ? extends java.util.Iterator<? extends E>> r4) {
            r1 = this;
            java.lang.String r0 = "sequence"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "transformer"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "iterator"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f4476a = r2
            r1.f4477b = r3
            r1.f4478c = r4
            return
    }

    @Override // Fj.i
    public final java.util.Iterator<E> iterator() {
            r1 = this;
            Fj.f$a r0 = new Fj.f$a
            r0.<init>(r1)
            return r0
    }
}
