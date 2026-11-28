package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends java.util.concurrent.atomic.AtomicInteger implements Th.b<T>, java.lang.Runnable {
        private static final long serialVersionUID = 3880992722410194083L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f11143b;

        public a(p522zh.k<? super T> r1, T r2) {
                r0 = this;
                r0.<init>()
                r0.f11142a = r1
                r0.f11143b = r2
                return
        }

        @Override // Th.g
        public final void clear() {
                r1 = this;
                r0 = 3
                r1.lazySet(r0)
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                r0 = 3
                r1.set(r0)
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r1 = this;
                int r1 = r1.get()
                r0 = 3
                if (r1 != r0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // Th.c
        public final int g(int r1) {
                r0 = this;
                r1 = 1
                r0.lazySet(r1)
                return r1
        }

        @Override // Th.g
        public final boolean isEmpty() {
                r1 = this;
                int r1 = r1.get()
                r0 = 1
                if (r1 == r0) goto L8
                return r0
            L8:
                r1 = 0
                return r1
        }

        @Override // Th.g
        public final boolean offer(T r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Should not be called!"
                r0.<init>(r1)
                throw r0
        }

        @Override // Th.g
        public final T poll() {
                r2 = this;
                int r0 = r2.get()
                r1 = 1
                if (r0 != r1) goto Le
                r0 = 3
                r2.lazySet(r0)
                T r2 = r2.f11143b
                return r2
            Le:
                r2 = 0
                return r2
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                int r0 = r3.get()
                if (r0 != 0) goto L22
                r0 = 0
                r1 = 2
                boolean r0 = r3.compareAndSet(r0, r1)
                if (r0 == 0) goto L22
                zh.k<? super T> r0 = r3.f11142a
                T r2 = r3.f11143b
                r0.c(r2)
                int r2 = r3.get()
                if (r2 != r1) goto L22
                r1 = 3
                r3.lazySet(r1)
                r0.b()
            L22:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> extends p522zh.i<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f11144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends p522zh.j<? extends R>> f11145b;

        public b(T r1, Dh.g<? super T, ? extends p522zh.j<? extends R>> r2) {
                r0 = this;
                r0.<init>()
                r0.f11144a = r1
                r0.f11145b = r2
                return
        }

        @Override // p522zh.i
        public final void k(p522zh.k<? super R> r2) {
                r1 = this;
                Dh.g<? super T, ? extends zh.j<? extends R>> r0 = r1.f11145b     // Catch: java.lang.Throwable -> L41
                T r1 = r1.f11144a     // Catch: java.lang.Throwable -> L41
                java.lang.Object r1 = r0.mo3apply(r1)     // Catch: java.lang.Throwable -> L41
                java.lang.String r0 = "The mapper returned a null ObservableSource"
                java.util.Objects.requireNonNull(r1, r0)     // Catch: java.lang.Throwable -> L41
                zh.j r1 = (p522zh.j) r1     // Catch: java.lang.Throwable -> L41
                boolean r0 = r1 instanceof Dh.i
                if (r0 == 0) goto L3d
                Dh.i r1 = (Dh.i) r1     // Catch: java.lang.Throwable -> L30
                java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L30
                if (r1 != 0) goto L24
                Eh.c r1 = Eh.c.INSTANCE
                r2.a(r1)
                r2.b()
                return
            L24:
                Kh.s$a r0 = new Kh.s$a
                r0.<init>(r2, r1)
                r2.a(r0)
                r0.run()
                return
            L30:
                r1 = move-exception
                Bh.b.j(r1)
                Eh.c r0 = Eh.c.INSTANCE
                r2.a(r0)
                r2.onError(r1)
                goto L4d
            L3d:
                r1.d(r2)
                return
            L41:
                r1 = move-exception
                Bh.b.j(r1)
                Eh.c r0 = Eh.c.INSTANCE
                r2.a(r0)
                r2.onError(r1)
            L4d:
                return
        }
    }

    public static <T, R> boolean a(p522zh.j<T> r1, p522zh.k<? super R> r2, Dh.g<? super T, ? extends p522zh.j<? extends R>> r3) {
            boolean r0 = r1 instanceof Dh.i
            if (r0 == 0) goto L6d
            r0 = 1
            Dh.i r1 = (Dh.i) r1     // Catch: java.lang.Throwable -> L60
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L60
            if (r1 != 0) goto L16
            Eh.c r1 = Eh.c.INSTANCE
            r2.a(r1)
            r2.b()
            return r0
        L16:
            java.lang.Object r1 = r3.mo3apply(r1)     // Catch: java.lang.Throwable -> L53
            java.lang.String r3 = "The mapper returned a null ObservableSource"
            java.util.Objects.requireNonNull(r1, r3)     // Catch: java.lang.Throwable -> L53
            zh.j r1 = (p522zh.j) r1     // Catch: java.lang.Throwable -> L53
            boolean r3 = r1 instanceof Dh.i
            if (r3 == 0) goto L4f
            Dh.i r1 = (Dh.i) r1     // Catch: java.lang.Throwable -> L42
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L42
            if (r1 != 0) goto L36
            Eh.c r1 = Eh.c.INSTANCE
            r2.a(r1)
            r2.b()
            return r0
        L36:
            Kh.s$a r3 = new Kh.s$a
            r3.<init>(r2, r1)
            r2.a(r3)
            r3.run()
            return r0
        L42:
            r1 = move-exception
            Bh.b.j(r1)
            Eh.c r3 = Eh.c.INSTANCE
            r2.a(r3)
            r2.onError(r1)
            goto L6c
        L4f:
            r1.d(r2)
            return r0
        L53:
            r1 = move-exception
            Bh.b.j(r1)
            Eh.c r3 = Eh.c.INSTANCE
            r2.a(r3)
            r2.onError(r1)
            goto L6c
        L60:
            r1 = move-exception
            Bh.b.j(r1)
            Eh.c r3 = Eh.c.INSTANCE
            r2.a(r3)
            r2.onError(r1)
        L6c:
            return r0
        L6d:
            r1 = 0
            return r1
    }
}
