package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k<T, U> extends Kh.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super T, ? extends p522zh.j<? extends U>> f11083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11085d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements p522zh.k<U> {
        private static final long serialVersionUID = -4606175640614850599L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Kh.k.b<T, U> f11086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f11087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile Th.g<U> f11088c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11089d;

        public a(Kh.k.b r1) {
                r0 = this;
                r0.<init>()
                r0.f11086a = r1
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r3) {
                r2 = this;
                boolean r0 = Eh.b.o(r2, r3)
                if (r0 == 0) goto L27
                boolean r0 = r3 instanceof Th.b
                if (r0 == 0) goto L27
                Th.b r3 = (Th.b) r3
                r0 = 7
                int r0 = r3.g(r0)
                r1 = 1
                if (r0 != r1) goto L20
                r2.f11089d = r0
                r2.f11088c = r3
                r2.f11087b = r1
                Kh.k$b<T, U> r2 = r2.f11086a
                r2.g()
                return
            L20:
                r1 = 2
                if (r0 != r1) goto L27
                r2.f11089d = r0
                r2.f11088c = r3
            L27:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                r0 = 1
                r1.f11087b = r0
                Kh.k$b<T, U> r1 = r1.f11086a
                r1.g()
                return
        }

        @Override // p522zh.k
        public final void c(U r4) {
                r3 = this;
                int r0 = r3.f11089d
                if (r0 != 0) goto L3b
                Kh.k$b<T, U> r0 = r3.f11086a
                int r1 = r0.get()
                if (r1 != 0) goto L20
                r1 = 0
                r2 = 1
                boolean r1 = r0.compareAndSet(r1, r2)
                if (r1 == 0) goto L20
                zh.k<? super U> r3 = r0.f11093a
                r3.c(r4)
                int r3 = r0.decrementAndGet()
                if (r3 != 0) goto L37
                goto L36
            L20:
                Th.g<U> r1 = r3.f11088c
                if (r1 != 0) goto L2d
                Th.i r1 = new Th.i
                int r2 = r0.f11096d
                r1.<init>(r2)
                r3.f11088c = r1
            L2d:
                r1.offer(r4)
                int r3 = r0.getAndIncrement()
                if (r3 == 0) goto L37
            L36:
                return
            L37:
                r0.h()
                return
            L3b:
                Kh.k$b<T, U> r3 = r3.f11086a
                r3.g()
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                Kh.k$b<T, U> r0 = r1.f11086a
                Rh.c r0 = r0.f11099g
                boolean r2 = r0.c(r2)
                if (r2 == 0) goto L1a
                Kh.k$b<T, U> r2 = r1.f11086a
                r2.getClass()
                r2.f()
                r2 = 1
                r1.f11087b = r2
                Kh.k$b<T, U> r1 = r1.f11086a
                r1.g()
            L1a:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U> extends java.util.concurrent.atomic.AtomicInteger implements Ah.b, p522zh.k<T> {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public static final Kh.k.a<?, ?>[] f11090L = null;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public static final Kh.k.a<?, ?>[] f11091M = null;
        private static final long serialVersionUID = -2117620485640801370L;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f11092H;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super U> f11093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends p522zh.j<? extends U>> f11094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f11096d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile Th.f<U> f11097e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f11098f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Rh.c f11099g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f11100h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<Kh.k.a<?, ?>[]> f11101j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Ah.b f11102k;
        public long l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f11103x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final java.util.ArrayDeque f11104y;

        static {
                r0 = 0
                Kh.k$a[] r1 = new Kh.k.a[r0]
                Kh.k.b.f11090L = r1
                Kh.k$a[] r0 = new Kh.k.a[r0]
                Kh.k.b.f11091M = r0
                return
        }

        public b(p522zh.k r2, Dh.g r3, int r4, int r5) {
                r1 = this;
                r1.<init>()
                Rh.c r0 = new Rh.c
                r0.<init>()
                r1.f11099g = r0
                r1.f11093a = r2
                r1.f11094b = r3
                r1.f11095c = r4
                r1.f11096d = r5
                r2 = 2147483647(0x7fffffff, float:NaN)
                if (r4 == r2) goto L1e
                java.util.ArrayDeque r2 = new java.util.ArrayDeque
                r2.<init>(r4)
                r1.f11104y = r2
            L1e:
                java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
                Kh.k$a<?, ?>[] r3 = Kh.k.b.f11090L
                r2.<init>(r3)
                r1.f11101j = r2
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r2) {
                r1 = this;
                Ah.b r0 = r1.f11102k
                boolean r0 = Eh.b.p(r0, r2)
                if (r0 == 0) goto Lf
                r1.f11102k = r2
                zh.k<? super U> r2 = r1.f11093a
                r2.a(r1)
            Lf:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r1 = this;
                boolean r0 = r1.f11098f
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r1.f11098f = r0
                r1.g()
                return
        }

        @Override // p522zh.k
        public final void c(T r3) {
                r2 = this;
                boolean r0 = r2.f11098f
                if (r0 == 0) goto L5
                return
            L5:
                Dh.g<? super T, ? extends zh.j<? extends U>> r0 = r2.f11094b     // Catch: java.lang.Throwable -> L35
                java.lang.Object r3 = r0.mo3apply(r3)     // Catch: java.lang.Throwable -> L35
                java.lang.String r0 = "The mapper returned a null ObservableSource"
                java.util.Objects.requireNonNull(r3, r0)     // Catch: java.lang.Throwable -> L35
                zh.j r3 = (p522zh.j) r3     // Catch: java.lang.Throwable -> L35
                int r0 = r2.f11095c
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r0 == r1) goto L31
                monitor-enter(r2)
                int r0 = r2.f11092H     // Catch: java.lang.Throwable -> L27
                int r1 = r2.f11095c     // Catch: java.lang.Throwable -> L27
                if (r0 != r1) goto L29
                java.util.ArrayDeque r0 = r2.f11104y     // Catch: java.lang.Throwable -> L27
                r0.offer(r3)     // Catch: java.lang.Throwable -> L27
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
                return
            L27:
                r3 = move-exception
                goto L2f
            L29:
                int r0 = r0 + 1
                r2.f11092H = r0     // Catch: java.lang.Throwable -> L27
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
                goto L31
            L2f:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L27
                throw r3
            L31:
                r2.j(r3)
                return
            L35:
                r3 = move-exception
                Bh.b.j(r3)
                Ah.b r0 = r2.f11102k
                r0.dispose()
                r2.onError(r3)
                return
        }

        public final boolean d() {
                r2 = this;
                boolean r0 = r2.f11100h
                r1 = 1
                if (r0 == 0) goto L6
                return r1
            L6:
                Rh.c r0 = r2.f11099g
                java.lang.Object r0 = r0.get()
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                if (r0 == 0) goto L1b
                r2.f()
                Rh.c r0 = r2.f11099g
                zh.k<? super U> r2 = r2.f11093a
                r0.e(r2)
                return r1
            L1b:
                r2 = 0
                return r2
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                r0 = 1
                r1.f11100h = r0
                boolean r0 = r1.f()
                if (r0 == 0) goto Le
                Rh.c r1 = r1.f11099g
                r1.d()
            Le:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f11100h
                return r0
        }

        public final boolean f() {
                r3 = this;
                Ah.b r0 = r3.f11102k
                r0.dispose()
                java.util.concurrent.atomic.AtomicReference<Kh.k$a<?, ?>[]> r3 = r3.f11101j
                Kh.k$a<?, ?>[] r0 = Kh.k.b.f11091M
                java.lang.Object r3 = r3.getAndSet(r0)
                Kh.k$a[] r3 = (Kh.k.a[]) r3
                r1 = 0
                if (r3 == r0) goto L22
                int r0 = r3.length
            L13:
                if (r1 >= r0) goto L20
                r2 = r3[r1]
                r2.getClass()
                Eh.b.a(r2)
                int r1 = r1 + 1
                goto L13
            L20:
                r3 = 1
                return r3
            L22:
                return r1
        }

        public final void g() {
                r1 = this;
                int r0 = r1.getAndIncrement()
                if (r0 != 0) goto L9
                r1.h()
            L9:
                return
        }

        public final void h() {
                r12 = this;
                zh.k<? super U> r0 = r12.f11093a
                r1 = 1
            L3:
                boolean r2 = r12.d()
                if (r2 == 0) goto Lb
                goto Lde
            Lb:
                Th.f<U> r2 = r12.f11097e
                r3 = 0
                r4 = r3
                if (r2 == 0) goto L26
            L11:
                boolean r5 = r12.d()
                if (r5 == 0) goto L19
                goto Lde
            L19:
                java.lang.Object r5 = r2.poll()
                if (r5 != 0) goto L20
                goto L26
            L20:
                r0.c(r5)
                int r4 = r4 + 1
                goto L11
            L26:
                r2 = 2147483647(0x7fffffff, float:NaN)
                if (r4 == 0) goto L33
                int r3 = r12.f11095c
                if (r3 == r2) goto L3
                r12.k(r4)
                goto L3
            L33:
                boolean r5 = r12.f11098f
                Th.f<U> r6 = r12.f11097e
                java.util.concurrent.atomic.AtomicReference<Kh.k$a<?, ?>[]> r7 = r12.f11101j
                java.lang.Object r7 = r7.get()
                Kh.k$a[] r7 = (Kh.k.a[]) r7
                int r8 = r7.length
                int r9 = r12.f11095c
                if (r9 == r2) goto L50
                monitor-enter(r12)
                java.util.ArrayDeque r9 = r12.f11104y     // Catch: java.lang.Throwable -> L4d
                int r9 = r9.size()     // Catch: java.lang.Throwable -> L4d
                monitor-exit(r12)     // Catch: java.lang.Throwable -> L4d
                goto L51
            L4d:
                r0 = move-exception
                monitor-exit(r12)     // Catch: java.lang.Throwable -> L4d
                throw r0
            L50:
                r9 = r3
            L51:
                if (r5 == 0) goto L67
                if (r6 == 0) goto L5b
                boolean r5 = r6.isEmpty()
                if (r5 == 0) goto L67
            L5b:
                if (r8 != 0) goto L67
                if (r9 != 0) goto L67
                Rh.c r0 = r12.f11099g
                zh.k<? super U> r12 = r12.f11093a
                r0.e(r12)
                return
            L67:
                if (r8 == 0) goto Lcc
                int r5 = r8 + (-1)
                int r6 = r12.f11103x
                int r5 = java.lang.Math.min(r5, r6)
                r6 = r3
            L72:
                if (r6 >= r8) goto Lca
                boolean r9 = r12.d()
                if (r9 == 0) goto L7b
                goto Lde
            L7b:
                r9 = r7[r5]
                Th.g<U> r10 = r9.f11088c
                if (r10 == 0) goto Laf
            L81:
                java.lang.Object r11 = r10.poll()     // Catch: java.lang.Throwable -> L92
                if (r11 != 0) goto L88
                goto Laf
            L88:
                r0.c(r11)
                boolean r11 = r12.d()
                if (r11 == 0) goto L81
                goto Lde
            L92:
                r10 = move-exception
                Bh.b.j(r10)
                Eh.b.a(r9)
                Rh.c r11 = r12.f11099g
                r11.c(r10)
                boolean r10 = r12.d()
                if (r10 == 0) goto La5
                goto Lde
            La5:
                r12.i(r9)
                int r4 = r4 + 1
                int r5 = r5 + 1
                if (r5 != r8) goto Lc7
                goto Lc6
            Laf:
                boolean r10 = r9.f11087b
                Th.g<U> r11 = r9.f11088c
                if (r10 == 0) goto Lc2
                if (r11 == 0) goto Lbd
                boolean r10 = r11.isEmpty()
                if (r10 == 0) goto Lc2
            Lbd:
                r12.i(r9)
                int r4 = r4 + 1
            Lc2:
                int r5 = r5 + 1
                if (r5 != r8) goto Lc7
            Lc6:
                r5 = r3
            Lc7:
                int r6 = r6 + 1
                goto L72
            Lca:
                r12.f11103x = r5
            Lcc:
                if (r4 == 0) goto Ld7
                int r3 = r12.f11095c
                if (r3 == r2) goto L3
                r12.k(r4)
                goto L3
            Ld7:
                int r1 = -r1
                int r1 = r12.addAndGet(r1)
                if (r1 != 0) goto L3
            Lde:
                return
        }

        public final void i(Kh.k.a<T, U> r8) {
                r7 = this;
            L0:
                java.util.concurrent.atomic.AtomicReference<Kh.k$a<?, ?>[]> r0 = r7.f11101j
                java.lang.Object r1 = r0.get()
                Kh.k$a[] r1 = (Kh.k.a[]) r1
                int r2 = r1.length
                r3 = 0
                r4 = r3
            Lb:
                if (r4 >= r2) goto L15
                r5 = r1[r4]
                if (r5 != r8) goto L12
                goto L16
            L12:
                int r4 = r4 + 1
                goto Lb
            L15:
                r4 = -1
            L16:
                if (r4 >= 0) goto L19
                goto L34
            L19:
                r5 = 1
                if (r2 != r5) goto L1f
                Kh.k$a<?, ?>[] r2 = Kh.k.b.f11090L
                goto L2e
            L1f:
                int r6 = r2 + (-1)
                Kh.k$a[] r6 = new Kh.k.a[r6]
                java.lang.System.arraycopy(r1, r3, r6, r3, r4)
                int r3 = r4 + 1
                int r2 = r2 - r4
                int r2 = r2 - r5
                java.lang.System.arraycopy(r1, r3, r6, r4, r2)
                r2 = r6
            L2e:
                boolean r3 = r0.compareAndSet(r1, r2)
                if (r3 == 0) goto L35
            L34:
                return
            L35:
                java.lang.Object r3 = r0.get()
                if (r3 == r1) goto L2e
                goto L0
        }

        public final void j(p522zh.j<? extends U> r7) {
                r6 = this;
            L0:
                boolean r0 = r7 instanceof Dh.i
                r1 = 0
                if (r0 == 0) goto L7e
                Dh.i r7 = (Dh.i) r7
                r0 = 1
                r2 = 2147483647(0x7fffffff, float:NaN)
                java.lang.Object r7 = r7.get()     // Catch: java.lang.Throwable -> L51
                if (r7 != 0) goto L12
                goto L5d
            L12:
                int r3 = r6.get()
                if (r3 != 0) goto L2a
                boolean r3 = r6.compareAndSet(r1, r0)
                if (r3 == 0) goto L2a
                zh.k<? super U> r3 = r6.f11093a
                r3.c(r7)
                int r7 = r6.decrementAndGet()
                if (r7 != 0) goto L4d
                goto L5d
            L2a:
                Th.f<U> r3 = r6.f11097e
                if (r3 != 0) goto L43
                int r3 = r6.f11095c
                if (r3 != r2) goto L3a
                Th.i r3 = new Th.i
                int r4 = r6.f11096d
                r3.<init>(r4)
                goto L41
            L3a:
                Th.h r3 = new Th.h
                int r4 = r6.f11095c
                r3.<init>(r4)
            L41:
                r6.f11097e = r3
            L43:
                r3.offer(r7)
                int r7 = r6.getAndIncrement()
                if (r7 == 0) goto L4d
                goto Lad
            L4d:
                r6.h()
                goto L5d
            L51:
                r7 = move-exception
                Bh.b.j(r7)
                Rh.c r3 = r6.f11099g
                r3.c(r7)
                r6.g()
            L5d:
                int r7 = r6.f11095c
                if (r7 == r2) goto Lad
                monitor-enter(r6)
                java.util.ArrayDeque r7 = r6.f11104y     // Catch: java.lang.Throwable -> L73
                java.lang.Object r7 = r7.poll()     // Catch: java.lang.Throwable -> L73
                zh.j r7 = (p522zh.j) r7     // Catch: java.lang.Throwable -> L73
                if (r7 != 0) goto L75
                int r1 = r6.f11092H     // Catch: java.lang.Throwable -> L73
                int r1 = r1 - r0
                r6.f11092H = r1     // Catch: java.lang.Throwable -> L73
                r1 = r0
                goto L75
            L73:
                r7 = move-exception
                goto L7c
            L75:
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L73
                if (r1 == 0) goto L0
                r6.g()
                goto Lad
            L7c:
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L73
                throw r7
            L7e:
                Kh.k$a r0 = new Kh.k$a
                long r2 = r6.l
                r4 = 1
                long r2 = r2 + r4
                r6.l = r2
                r0.<init>(r6)
            L8a:
                java.util.concurrent.atomic.AtomicReference<Kh.k$a<?, ?>[]> r2 = r6.f11101j
                java.lang.Object r3 = r2.get()
                Kh.k$a[] r3 = (Kh.k.a[]) r3
                Kh.k$a<?, ?>[] r4 = Kh.k.b.f11091M
                if (r3 != r4) goto L9a
                Eh.b.a(r0)
                goto Lad
            L9a:
                int r4 = r3.length
                int r5 = r4 + 1
                Kh.k$a[] r5 = new Kh.k.a[r5]
                java.lang.System.arraycopy(r3, r1, r5, r1, r4)
                r5[r4] = r0
            La4:
                boolean r4 = r2.compareAndSet(r3, r5)
                if (r4 == 0) goto Lae
                r7.d(r0)
            Lad:
                return
            Lae:
                java.lang.Object r4 = r2.get()
                if (r4 == r3) goto La4
                goto L8a
        }

        public final void k(int r2) {
                r1 = this;
            L0:
                int r0 = r2 + (-1)
                if (r2 == 0) goto L21
                monitor-enter(r1)
                java.util.ArrayDeque r2 = r1.f11104y     // Catch: java.lang.Throwable -> L17
                java.lang.Object r2 = r2.poll()     // Catch: java.lang.Throwable -> L17
                zh.j r2 = (p522zh.j) r2     // Catch: java.lang.Throwable -> L17
                if (r2 != 0) goto L19
                int r2 = r1.f11092H     // Catch: java.lang.Throwable -> L17
                int r2 = r2 + (-1)
                r1.f11092H = r2     // Catch: java.lang.Throwable -> L17
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
                goto L1d
            L17:
                r2 = move-exception
                goto L1f
            L19:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
                r1.j(r2)
            L1d:
                r2 = r0
                goto L0
            L1f:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
                throw r2
            L21:
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                boolean r0 = r1.f11098f
                if (r0 == 0) goto L8
                Vh.a.a(r2)
                return
            L8:
                Rh.c r0 = r1.f11099g
                boolean r2 = r0.c(r2)
                if (r2 == 0) goto L16
                r2 = 1
                r1.f11098f = r2
                r1.g()
            L16:
                return
        }
    }

    public k(p522zh.i r1, Dh.g r2, int r3, int r4) {
            r0 = this;
            r0.<init>(r1)
            r0.f11083b = r2
            r0.f11084c = r3
            r0.f11085d = r4
            return
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super U> r5) {
            r4 = this;
            zh.j<T> r0 = r4.f11025a
            Dh.g<? super T, ? extends zh.j<? extends U>> r1 = r4.f11083b
            boolean r2 = Kh.s.a(r0, r5, r1)
            if (r2 == 0) goto Lb
            return
        Lb:
            Kh.k$b r2 = new Kh.k$b
            int r3 = r4.f11084c
            int r4 = r4.f11085d
            r2.<init>(r5, r1, r3, r4)
            r0.d(r2)
            return
    }
}
