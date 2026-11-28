package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<T, R> extends Ih.b<T, R> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.g<? super T, ? extends zk.a<? extends R>> f7670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rh.e f7673f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends java.util.concurrent.atomic.AtomicInteger implements p522zh.f<T>, zk.c {
        private static final long serialVersionUID = -4255299542215038287L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends zk.a<? extends R>> f7675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f7677d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Rh.e f7678e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Rh.c f7679f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicLong f7680g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Th.i<Ph.c<R>> f7681h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public zk.c f7682j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public volatile boolean f7683k;
        public volatile boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public volatile Ph.c<R> f7684x;

        public a(p522zh.f r1, Dh.g r2, int r3, int r4, Rh.e r5) {
                r0 = this;
                r0.<init>()
                r0.f7674a = r1
                r0.f7675b = r2
                r0.f7676c = r3
                r0.f7677d = r4
                r0.f7678e = r5
                Th.i r1 = new Th.i
                int r2 = java.lang.Math.min(r4, r3)
                r1.<init>(r2)
                r0.f7681h = r1
                Rh.c r1 = new Rh.c
                r1.<init>()
                r0.f7679f = r1
                java.util.concurrent.atomic.AtomicLong r1 = new java.util.concurrent.atomic.AtomicLong
                r1.<init>()
                r0.f7680g = r1
                return
        }

        public final void a() {
                r2 = this;
                Ph.c<R> r0 = r2.f7684x
                r1 = 0
                r2.f7684x = r1
                if (r0 == 0) goto La
                Qh.g.a(r0)
            La:
                Th.i<Ph.c<R>> r0 = r2.f7681h
                java.lang.Object r0 = r0.poll()
                Ph.c r0 = (Ph.c) r0
                if (r0 == 0) goto L18
                Qh.g.a(r0)
                goto La
            L18:
                return
        }

        @Override // zk.b
        public final void b() {
                r1 = this;
                r0 = 1
                r1.l = r0
                r1.e()
                return
        }

        @Override // zk.b
        public final void c(T r3) {
                r2 = this;
                Dh.g<? super T, ? extends zk.a<? extends R>> r0 = r2.f7675b     // Catch: java.lang.Throwable -> L38
                java.lang.Object r3 = r0.mo3apply(r3)     // Catch: java.lang.Throwable -> L38
                java.lang.String r0 = "The mapper returned a null Publisher"
                java.util.Objects.requireNonNull(r3, r0)     // Catch: java.lang.Throwable -> L38
                zk.a r3 = (zk.a) r3     // Catch: java.lang.Throwable -> L38
                Ph.c r0 = new Ph.c
                int r1 = r2.f7677d
                r0.<init>(r2, r1)
                boolean r1 = r2.f7683k
                if (r1 == 0) goto L19
                goto L37
            L19:
                Th.i<Ph.c<R>> r1 = r2.f7681h
                r1.offer(r0)
                r3.a(r0)
                boolean r3 = r2.f7683k
                if (r3 == 0) goto L37
                Qh.g.a(r0)
                int r3 = r2.getAndIncrement()
                if (r3 != 0) goto L37
            L2e:
                r2.a()
                int r3 = r2.decrementAndGet()
                if (r3 != 0) goto L2e
            L37:
                return
            L38:
                r3 = move-exception
                Bh.b.j(r3)
                zk.c r0 = r2.f7682j
                r0.cancel()
                r2.onError(r3)
                return
        }

        @Override // zk.c
        public final void cancel() {
                r1 = this;
                boolean r0 = r1.f7683k
                if (r0 == 0) goto L5
                goto L21
            L5:
                r0 = 1
                r1.f7683k = r0
                zk.c r0 = r1.f7682j
                r0.cancel()
                Rh.c r0 = r1.f7679f
                r0.d()
                int r0 = r1.getAndIncrement()
                if (r0 != 0) goto L21
            L18:
                r1.a()
                int r0 = r1.decrementAndGet()
                if (r0 != 0) goto L18
            L21:
                return
        }

        @Override // zk.b
        public final void d(zk.c r3) {
                r2 = this;
                zk.c r0 = r2.f7682j
                boolean r0 = Qh.g.n(r0, r3)
                if (r0 == 0) goto L20
                r2.f7682j = r3
                zh.f r0 = r2.f7674a
                r0.d(r2)
                r0 = 2147483647(0x7fffffff, float:NaN)
                int r2 = r2.f7676c
                if (r2 != r0) goto L1c
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                goto L1d
            L1c:
                long r0 = (long) r2
            L1d:
                r3.s(r0)
            L20:
                return
        }

        public final void e() {
                r19 = this;
                r1 = r19
                int r0 = r1.getAndIncrement()
                if (r0 == 0) goto La
                goto L123
            La:
                Ph.c<R> r0 = r1.f7684x
                zh.f r2 = r1.f7674a
                Rh.e r3 = r1.f7678e
                r5 = 1
            L11:
                java.util.concurrent.atomic.AtomicLong r6 = r1.f7680g
                long r6 = r6.get()
                if (r0 != 0) goto L4d
                Rh.e r0 = Rh.e.END
                if (r3 == r0) goto L32
                Rh.c r0 = r1.f7679f
                java.lang.Object r0 = r0.get()
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                if (r0 == 0) goto L32
                r1.a()
                Rh.c r0 = r1.f7679f
                zh.f r1 = r1.f7674a
                r0.f(r1)
                return
            L32:
                boolean r0 = r1.l
                Th.i<Ph.c<R>> r8 = r1.f7681h
                java.lang.Object r8 = r8.poll()
                Ph.c r8 = (Ph.c) r8
                if (r0 == 0) goto L48
                if (r8 != 0) goto L48
                Rh.c r0 = r1.f7679f
                zh.f r1 = r1.f7674a
                r0.f(r1)
                return
            L48:
                if (r8 == 0) goto L4e
                r1.f7684x = r8
                goto L4e
            L4d:
                r8 = r0
            L4e:
                if (r8 == 0) goto Lff
                Th.g<T> r11 = r8.f15472d
                if (r11 == 0) goto Lff
                r12 = 0
            L56:
                int r14 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
                r15 = 0
                r9 = 1
                r4 = 0
                if (r14 == 0) goto Lbd
                boolean r0 = r1.f7683k
                if (r0 == 0) goto L67
                r1.a()
                return
            L67:
                Rh.e r0 = Rh.e.IMMEDIATE
                if (r3 != r0) goto L85
                Rh.c r0 = r1.f7679f
                java.lang.Object r0 = r0.get()
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                if (r0 == 0) goto L85
                r1.f7684x = r4
                Qh.g.a(r8)
                r1.a()
                Rh.c r0 = r1.f7679f
                zh.f r1 = r1.f7674a
                r0.f(r1)
                return
            L85:
                boolean r0 = r8.f15473e
                r17 = r15
                java.lang.Object r15 = r11.poll()     // Catch: java.lang.Throwable -> Lad
                if (r15 != 0) goto L92
                r16 = 1
                goto L94
            L92:
                r16 = 0
            L94:
                if (r0 == 0) goto La2
                if (r16 == 0) goto La2
                r1.f7684x = r4
                zk.c r0 = r1.f7682j
                r0.s(r9)
                r8 = r4
                r0 = 1
                goto Lc0
            La2:
                if (r16 == 0) goto La5
                goto Lbf
            La5:
                r2.c(r15)
                long r12 = r12 + r9
                r8.s(r9)
                goto L56
            Lad:
                r0 = move-exception
                Bh.b.j(r0)
                r1.f7684x = r4
                Qh.g.a(r8)
                r1.a()
                r2.onError(r0)
                return
            Lbd:
                r17 = r15
            Lbf:
                r0 = 0
            Lc0:
                if (r14 != 0) goto L104
                boolean r14 = r1.f7683k
                if (r14 == 0) goto Lca
                r1.a()
                return
            Lca:
                Rh.e r14 = Rh.e.IMMEDIATE
                if (r3 != r14) goto Leb
                Rh.c r14 = r1.f7679f
                java.lang.Object r14 = r14.get()
                java.lang.Throwable r14 = (java.lang.Throwable) r14
                if (r14 == 0) goto Leb
                r1.f7684x = r4
                r8.getClass()
                Qh.g.a(r8)
                r1.a()
                Rh.c r0 = r1.f7679f
                zh.f r1 = r1.f7674a
                r0.f(r1)
                return
            Leb:
                boolean r14 = r8.f15473e
                boolean r11 = r11.isEmpty()
                if (r14 == 0) goto L104
                if (r11 == 0) goto L104
                r1.f7684x = r4
                zk.c r0 = r1.f7682j
                r0.s(r9)
                r8 = r4
                r0 = 1
                goto L104
            Lff:
                r17 = 0
                r12 = r17
                r0 = 0
            L104:
                int r4 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
                if (r4 == 0) goto L117
                r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r4 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
                if (r4 == 0) goto L117
                java.util.concurrent.atomic.AtomicLong r4 = r1.f7680g
                long r6 = -r12
                r4.addAndGet(r6)
            L117:
                if (r0 == 0) goto L11c
            L119:
                r0 = r8
                goto L11
            L11c:
                int r0 = -r5
                int r5 = r1.addAndGet(r0)
                if (r5 != 0) goto L119
            L123:
                return
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r2) {
                r1 = this;
                Rh.c r0 = r1.f7679f
                boolean r2 = r0.c(r2)
                if (r2 == 0) goto Le
                r2 = 1
                r1.l = r2
                r1.e()
            Le:
                return
        }

        @Override // zk.c
        public final void s(long r2) {
                r1 = this;
                boolean r0 = Qh.g.g(r2)
                if (r0 == 0) goto Le
                java.util.concurrent.atomic.AtomicLong r0 = r1.f7680g
                com.apple.android.music.library3.librarypin.q.d(r0, r2)
                r1.e()
            Le:
                return
        }
    }

    public d(p522zh.c r1, Dh.g r2, Rh.e r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f7670c = r2
            r1 = 8
            r0.f7671d = r1
            r1 = 1
            r0.f7672e = r1
            r0.f7673f = r3
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r7) {
            r6 = this;
            Ih.d$a r0 = new Ih.d$a
            Dh.g<? super T, ? extends zk.a<? extends R>> r2 = r6.f7670c
            int r3 = r6.f7671d
            int r4 = r6.f7672e
            Rh.e r5 = r6.f7673f
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            zh.c<T> r6 = r6.f7640b
            r6.g(r0)
            return
    }
}
