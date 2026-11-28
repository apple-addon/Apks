package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v<T, R> extends Kh.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends p522zh.j<? extends R>> f11158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11159c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.k<R> {
        private static final long serialVersionUID = 3837284832786408377L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Kh.v.b<T, R> f11160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile Th.g<R> f11163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f11164e;

        public a(Kh.v.b<T, R> r1, long r2, int r4) {
                r0 = this;
                r0.<init>()
                r0.f11160a = r1
                r0.f11161b = r2
                r0.f11162c = r4
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r3) {
                r2 = this;
                boolean r0 = Eh.b.o(r2, r3)
                if (r0 == 0) goto L2d
                boolean r0 = r3 instanceof Th.b
                if (r0 == 0) goto L24
                Th.b r3 = (Th.b) r3
                r0 = 7
                int r0 = r3.g(r0)
                r1 = 1
                if (r0 != r1) goto L1e
                r2.f11163d = r3
                r2.f11164e = r1
                Kh.v$b<T, R> r2 = r2.f11160a
                r2.d()
                return
            L1e:
                r1 = 2
                if (r0 != r1) goto L24
                r2.f11163d = r3
                return
            L24:
                Th.i r3 = new Th.i
                int r0 = r2.f11162c
                r3.<init>(r0)
                r2.f11163d = r3
            L2d:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r4 = this;
                long r0 = r4.f11161b
                Kh.v$b<T, R> r2 = r4.f11160a
                long r2 = r2.f11174j
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L12
                r0 = 1
                r4.f11164e = r0
                Kh.v$b<T, R> r4 = r4.f11160a
                r4.d()
            L12:
                return
        }

        @Override // p522zh.k
        public final void c(R r6) {
                r5 = this;
                Th.g<R> r0 = r5.f11163d
                long r1 = r5.f11161b
                Kh.v$b<T, R> r3 = r5.f11160a
                long r3 = r3.f11174j
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L18
                if (r0 == 0) goto L18
                if (r6 == 0) goto L13
                r0.offer(r6)
            L13:
                Kh.v$b<T, R> r5 = r5.f11160a
                r5.d()
            L18:
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r6) {
                r5 = this;
                Kh.v$b<T, R> r0 = r5.f11160a
                r0.getClass()
                long r1 = r5.f11161b
                long r3 = r0.f11174j
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L23
                Rh.c r1 = r0.f11169d
                boolean r1 = r1.b(r6)
                if (r1 == 0) goto L23
                Ah.b r6 = r0.f11172g
                r6.dispose()
                r6 = 1
                r0.f11170e = r6
                r5.f11164e = r6
                r0.d()
                return
            L23:
                Vh.a.a(r6)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> extends java.util.concurrent.atomic.AtomicInteger implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final Kh.v.a<java.lang.Object, java.lang.Object> f11165k = null;
        private static final long serialVersionUID = -3491074160481096299L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super R> f11166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends p522zh.j<? extends R>> f11167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11168c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Rh.c f11169d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f11170e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f11171f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Ah.b f11172g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<Kh.v.a<T, R>> f11173h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile long f11174j;

        static {
                Kh.v$a r0 = new Kh.v$a
                r1 = 1
                r2 = 0
                r3 = -1
                r0.<init>(r2, r3, r1)
                Kh.v.b.f11165k = r0
                Eh.b.a(r0)
                return
        }

        public b(p522zh.k r2, Dh.g r3, int r4) {
                r1 = this;
                r1.<init>()
                java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
                r0.<init>()
                r1.f11173h = r0
                r1.f11166a = r2
                r1.f11167b = r3
                r1.f11168c = r4
                Rh.c r2 = new Rh.c
                r2.<init>()
                r1.f11169d = r2
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f11172g
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f11172g = r2
                zh.k<? super R> r2 = r1.f11166a
                r2.a(r1)
            Lf:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                boolean r0 = r1.f11170e
                if (r0 != 0) goto La
                r0 = 1
                r1.f11170e = r0
                r1.d()
            La:
                return
        }

        @Override // p522zh.k
        public final void c(T r5) {
                r4 = this;
                long r0 = r4.f11174j
                r2 = 1
                long r0 = r0 + r2
                r4.f11174j = r0
                java.util.concurrent.atomic.AtomicReference<Kh.v$a<T, R>> r2 = r4.f11173h
                java.lang.Object r2 = r2.get()
                Kh.v$a r2 = (Kh.v.a) r2
                if (r2 == 0) goto L14
                Eh.b.a(r2)
            L14:
                Dh.g<? super T, ? extends zh.j<? extends R>> r2 = r4.f11167b     // Catch: java.lang.Throwable -> L48
                java.lang.Object r5 = r2.mo3apply(r5)     // Catch: java.lang.Throwable -> L48
                java.lang.String r2 = "The ObservableSource returned is null"
                java.util.Objects.requireNonNull(r5, r2)     // Catch: java.lang.Throwable -> L48
                zh.j r5 = (p522zh.j) r5     // Catch: java.lang.Throwable -> L48
                Kh.v$a r2 = new Kh.v$a
                int r3 = r4.f11168c
                r2.<init>(r4, r0, r3)
            L28:
                java.util.concurrent.atomic.AtomicReference<Kh.v$a<T, R>> r0 = r4.f11173h
                java.lang.Object r0 = r0.get()
                Kh.v$a r0 = (Kh.v.a) r0
                Kh.v$a<java.lang.Object, java.lang.Object> r1 = Kh.v.b.f11165k
                if (r0 != r1) goto L35
                return
            L35:
                java.util.concurrent.atomic.AtomicReference<Kh.v$a<T, R>> r1 = r4.f11173h
            L37:
                boolean r3 = r1.compareAndSet(r0, r2)
                if (r3 == 0) goto L41
                r5.d(r2)
                return
            L41:
                java.lang.Object r3 = r1.get()
                if (r3 == r0) goto L37
                goto L28
            L48:
                r5 = move-exception
                Bh.b.j(r5)
                Ah.b r0 = r4.f11172g
                r0.dispose()
                r4.onError(r5)
                return
        }

        public final void d() {
                r12 = this;
                int r0 = r12.getAndIncrement()
                if (r0 == 0) goto L8
                goto Lc1
            L8:
                zh.k<? super R> r0 = r12.f11166a
                java.util.concurrent.atomic.AtomicReference<Kh.v$a<T, R>> r1 = r12.f11173h
                r2 = 1
                r3 = r2
            Le:
                boolean r4 = r12.f11171f
                if (r4 == 0) goto L14
                goto Lc1
            L14:
                boolean r4 = r12.f11170e
                r5 = 0
                if (r4 == 0) goto L38
                java.lang.Object r4 = r1.get()
                if (r4 != 0) goto L21
                r4 = r2
                goto L22
            L21:
                r4 = r5
            L22:
                Rh.c r6 = r12.f11169d
                java.lang.Object r6 = r6.get()
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                if (r6 == 0) goto L32
                Rh.c r12 = r12.f11169d
                r12.e(r0)
                return
            L32:
                if (r4 == 0) goto L38
                r0.b()
                return
            L38:
                java.lang.Object r4 = r1.get()
                Kh.v$a r4 = (Kh.v.a) r4
                if (r4 == 0) goto Lba
                Th.g<R> r6 = r4.f11163d
                if (r6 == 0) goto Lba
                r7 = r5
            L45:
                boolean r8 = r12.f11171f
                if (r8 == 0) goto L4b
                goto Lc1
            L4b:
                java.lang.Object r8 = r1.get()
                if (r4 == r8) goto L53
            L51:
                r7 = r2
                goto Lb2
            L53:
                Rh.c r8 = r12.f11169d
                java.lang.Object r8 = r8.get()
                java.lang.Throwable r8 = (java.lang.Throwable) r8
                if (r8 == 0) goto L63
                Rh.c r12 = r12.f11169d
                r12.e(r0)
                return
            L63:
                boolean r8 = r4.f11164e
                r9 = 0
                java.lang.Object r10 = r6.poll()     // Catch: java.lang.Throwable -> L6b
                goto L99
            L6b:
                r7 = move-exception
                Bh.b.j(r7)
                Rh.c r10 = r12.f11169d
                r10.c(r7)
            L74:
                boolean r7 = r1.compareAndSet(r4, r9)
                if (r7 == 0) goto L7b
                goto L81
            L7b:
                java.lang.Object r7 = r1.get()
                if (r7 == r4) goto L74
            L81:
                java.util.concurrent.atomic.AtomicReference<Kh.v$a<T, R>> r7 = r12.f11173h
                Kh.v$a<java.lang.Object, java.lang.Object> r10 = Kh.v.b.f11165k
                java.lang.Object r7 = r7.getAndSet(r10)
                Kh.v$a r7 = (Kh.v.a) r7
                if (r7 == 0) goto L90
                Eh.b.a(r7)
            L90:
                Ah.b r7 = r12.f11172g
                r7.dispose()
                r12.f11170e = r2
                r7 = r2
                r10 = r9
            L99:
                if (r10 != 0) goto L9d
                r11 = r2
                goto L9e
            L9d:
                r11 = r5
            L9e:
                if (r8 == 0) goto Lb0
                if (r11 == 0) goto Lb0
            La2:
                boolean r5 = r1.compareAndSet(r4, r9)
                if (r5 == 0) goto La9
                goto Laf
            La9:
                java.lang.Object r5 = r1.get()
                if (r5 == r4) goto La2
            Laf:
                goto L51
            Lb0:
                if (r11 == 0) goto Lb6
            Lb2:
                if (r7 == 0) goto Lba
                goto Le
            Lb6:
                r0.c(r10)
                goto L45
            Lba:
                int r3 = -r3
                int r3 = r12.addAndGet(r3)
                if (r3 != 0) goto Le
            Lc1:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r2 = this;
                boolean r0 = r2.f11171f
                if (r0 != 0) goto L20
                r0 = 1
                r2.f11171f = r0
                Ah.b r0 = r2.f11172g
                r0.dispose()
                java.util.concurrent.atomic.AtomicReference<Kh.v$a<T, R>> r0 = r2.f11173h
                Kh.v$a<java.lang.Object, java.lang.Object> r1 = Kh.v.b.f11165k
                java.lang.Object r0 = r0.getAndSet(r1)
                Kh.v$a r0 = (Kh.v.a) r0
                if (r0 == 0) goto L1b
                Eh.b.a(r0)
            L1b:
                Rh.c r2 = r2.f11169d
                r2.d()
            L20:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f11171f
                return r0
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f11170e
                if (r0 != 0) goto L22
                Rh.c r0 = r1.f11169d
                boolean r0 = r0.b(r2)
                if (r0 == 0) goto L22
                java.util.concurrent.atomic.AtomicReference<Kh.v$a<T, R>> r2 = r1.f11173h
                Kh.v$a<java.lang.Object, java.lang.Object> r0 = Kh.v.b.f11165k
                java.lang.Object r2 = r2.getAndSet(r0)
                Kh.v$a r2 = (Kh.v.a) r2
                if (r2 == 0) goto L1b
                Eh.b.a(r2)
            L1b:
                r2 = 1
                r1.f11170e = r2
                r1.d()
                return
            L22:
                Vh.a.a(r2)
                return
        }
    }

    public v(p522zh.i r1, Dh.g r2, int r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f11158b = r2
            r0.f11159c = r3
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super R> r4) {
            r3 = this;
            zh.j<T> r0 = r3.f11025a
            Dh.g<? super T, ? extends zh.j<? extends R>> r1 = r3.f11158b
            boolean r2 = Kh.s.a(r0, r4, r1)
            if (r2 == 0) goto Lb
            return
        Lb:
            Kh.v$b r2 = new Kh.v$b
            int r3 = r3.f11159c
            r2.<init>(r4, r1, r3)
            r0.d(r2)
            return
    }
}
