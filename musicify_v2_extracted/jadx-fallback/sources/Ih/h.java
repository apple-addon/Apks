package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T, U> extends Ih.b<T, U> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.g<? super T, ? extends zk.a<? extends U>> f7706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7708e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, U> extends java.util.concurrent.atomic.AtomicReference<zk.c> implements p522zh.f<U>, Ah.b {
        private static final long serialVersionUID = -4606175640614850599L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f7709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ih.h.b<T, U> f7710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f7712d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f7713e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile Th.g<U> f7714f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f7715g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f7716h;

        public a(Ih.h.b<T, U> r1, int r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f7709a = r3
                r0.f7710b = r1
                r0.f7712d = r2
                int r1 = r2 >> 2
                r0.f7711c = r1
                return
        }

        public final void a(long r3) {
                r2 = this;
                int r0 = r2.f7716h
                r1 = 1
                if (r0 == r1) goto L1f
                long r0 = r2.f7715g
                long r0 = r0 + r3
                int r3 = r2.f7711c
                long r3 = (long) r3
                int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r3 < 0) goto L1d
                r3 = 0
                r2.f7715g = r3
                java.lang.Object r2 = r2.get()
                zk.c r2 = (zk.c) r2
                r2.s(r0)
                return
            L1d:
                r2.f7715g = r0
            L1f:
                return
        }

        @Override // zk.b
        public final void b() {
                r1 = this;
                r0 = 1
                r1.f7713e = r0
                Ih.h$b<T, U> r1 = r1.f7710b
                r1.e()
                return
        }

        @Override // zk.b
        public final void c(U r7) {
                r6 = this;
                int r0 = r6.f7716h
                r1 = 2
                if (r0 == r1) goto L8b
                Ih.h$b<T, U> r0 = r6.f7710b
                int r1 = r0.get()
                if (r1 != 0) goto L64
                r1 = 0
                r2 = 1
                boolean r1 = r0.compareAndSet(r1, r2)
                if (r1 == 0) goto L64
                java.util.concurrent.atomic.AtomicLong r1 = r0.f7731k
                long r1 = r1.get()
                Th.g<U> r3 = r6.f7714f
                r4 = 0
                int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r4 == 0) goto L44
                if (r3 == 0) goto L2b
                boolean r4 = r3.isEmpty()
                if (r4 == 0) goto L44
            L2b:
                zh.f r3 = r0.f7722a
                r3.c(r7)
                r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r7 == 0) goto L3e
                java.util.concurrent.atomic.AtomicLong r7 = r0.f7731k
                r7.decrementAndGet()
            L3e:
                r1 = 1
                r6.a(r1)
                goto L5d
            L44:
                if (r3 != 0) goto L4f
                Th.h r3 = new Th.h
                int r1 = r0.f7725d
                r3.<init>(r1)
                r6.f7714f = r3
            L4f:
                boolean r6 = r3.offer(r7)
                if (r6 != 0) goto L5d
                Bh.f r6 = new Bh.f
                r6.<init>()
                r0.onError(r6)
            L5d:
                int r6 = r0.decrementAndGet()
                if (r6 != 0) goto L87
                goto L86
            L64:
                Th.g<U> r1 = r6.f7714f
                if (r1 != 0) goto L71
                Th.h r1 = new Th.h
                int r2 = r0.f7725d
                r1.<init>(r2)
                r6.f7714f = r1
            L71:
                boolean r6 = r1.offer(r7)
                if (r6 != 0) goto L80
                Bh.f r6 = new Bh.f
                r6.<init>()
                r0.onError(r6)
                return
            L80:
                int r6 = r0.getAndIncrement()
                if (r6 == 0) goto L87
            L86:
                return
            L87:
                r0.g()
                return
            L8b:
                Ih.h$b<T, U> r6 = r6.f7710b
                r6.e()
                return
        }

        @Override // zk.b
        public final void d(zk.c r4) {
                r3 = this;
                boolean r0 = Qh.g.e(r3, r4)
                if (r0 == 0) goto L2e
                boolean r0 = r4 instanceof Th.d
                if (r0 == 0) goto L28
                r0 = r4
                Th.d r0 = (Th.d) r0
                r1 = 7
                int r1 = r0.g(r1)
                r2 = 1
                if (r1 != r2) goto L21
                r3.f7716h = r1
                r3.f7714f = r0
                r3.f7713e = r2
                Ih.h$b<T, U> r3 = r3.f7710b
                r3.e()
                return
            L21:
                r2 = 2
                if (r1 != r2) goto L28
                r3.f7716h = r1
                r3.f7714f = r0
            L28:
                int r3 = r3.f7712d
                long r0 = (long) r3
                r4.s(r0)
            L2e:
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r0 = this;
                Qh.g.a(r0)
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r1 = this;
                java.lang.Object r1 = r1.get()
                Qh.g r0 = Qh.g.CANCELLED
                if (r1 != r0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r4) {
                r3 = this;
                Qh.g r0 = Qh.g.CANCELLED
                r3.lazySet(r0)
                Ih.h$b<T, U> r0 = r3.f7710b
                Rh.c r1 = r0.f7728g
                boolean r4 = r1.c(r4)
                if (r4 == 0) goto L33
                r4 = 1
                r3.f7713e = r4
                zk.c r3 = r0.l
                r3.cancel()
                java.util.concurrent.atomic.AtomicReference<Ih.h$a<?, ?>[]> r3 = r0.f7730j
                Ih.h$a<?, ?>[] r4 = Ih.h.b.f7718T
                java.lang.Object r3 = r3.getAndSet(r4)
                Ih.h$a[] r3 = (Ih.h.a[]) r3
                int r4 = r3.length
                r1 = 0
            L23:
                if (r1 >= r4) goto L30
                r2 = r3[r1]
                r2.getClass()
                Qh.g.a(r2)
                int r1 = r1 + 1
                goto L23
            L30:
                r0.e()
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, U> extends java.util.concurrent.atomic.AtomicInteger implements p522zh.f<T>, zk.c {

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public static final Ih.h.a<?, ?>[] f7717Q = null;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public static final Ih.h.a<?, ?>[] f7718T = null;
        private static final long serialVersionUID = -2117620485640801370L;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f7719H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f7720L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final int f7721M;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.f f7722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super T, ? extends zk.a<? extends U>> f7723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f7724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f7725d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile Th.f<U> f7726e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f7727f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Rh.c f7728g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f7729h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicReference<Ih.h.a<?, ?>[]> f7730j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicLong f7731k;
        public zk.c l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public long f7732x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public long f7733y;

        static {
                r0 = 0
                Ih.h$a[] r1 = new Ih.h.a[r0]
                Ih.h.b.f7717Q = r1
                Ih.h$a[] r0 = new Ih.h.a[r0]
                Ih.h.b.f7718T = r0
                return
        }

        public b(p522zh.f r3, Dh.g r4, int r5, int r6) {
                r2 = this;
                r2.<init>()
                Rh.c r0 = new Rh.c
                r0.<init>()
                r2.f7728g = r0
                java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
                r0.<init>()
                r2.f7730j = r0
                java.util.concurrent.atomic.AtomicLong r1 = new java.util.concurrent.atomic.AtomicLong
                r1.<init>()
                r2.f7731k = r1
                r2.f7722a = r3
                r2.f7723b = r4
                r2.f7724c = r5
                r2.f7725d = r6
                r3 = 1
                int r4 = r5 >> 1
                int r3 = java.lang.Math.max(r3, r4)
                r2.f7721M = r3
                Ih.h$a<?, ?>[] r2 = Ih.h.b.f7717Q
                r0.lazySet(r2)
                return
        }

        public final boolean a() {
                r2 = this;
                boolean r0 = r2.f7729h
                r1 = 1
                if (r0 == 0) goto Ld
                Th.f<U> r2 = r2.f7726e
                if (r2 == 0) goto Lc
                r2.clear()
            Lc:
                return r1
            Ld:
                Rh.c r0 = r2.f7728g
                java.lang.Object r0 = r0.get()
                if (r0 == 0) goto L24
                Th.f<U> r0 = r2.f7726e
                if (r0 == 0) goto L1c
                r0.clear()
            L1c:
                Rh.c r0 = r2.f7728g
                zh.f r2 = r2.f7722a
                r0.f(r2)
                return r1
            L24:
                r2 = 0
                return r2
        }

        @Override // zk.b
        public final void b() {
                r1 = this;
                boolean r0 = r1.f7727f
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r1.f7727f = r0
                r1.e()
                return
        }

        @Override // zk.b
        public final void c(T r9) {
                r8 = this;
                boolean r0 = r8.f7727f
                if (r0 == 0) goto L6
                goto Lc5
            L6:
                Dh.g<? super T, ? extends zk.a<? extends U>> r0 = r8.f7723b     // Catch: java.lang.Throwable -> L10c
                java.lang.Object r9 = r0.mo3apply(r9)     // Catch: java.lang.Throwable -> L10c
                java.lang.String r0 = "The mapper returned a null Publisher"
                java.util.Objects.requireNonNull(r9, r0)     // Catch: java.lang.Throwable -> L10c
                zk.a r9 = (zk.a) r9     // Catch: java.lang.Throwable -> L10c
                boolean r0 = r9 instanceof Dh.i
                r1 = 0
                if (r0 == 0) goto Ld3
                Dh.i r9 = (Dh.i) r9     // Catch: java.lang.Throwable -> Lc6
                java.lang.Object r9 = r9.get()     // Catch: java.lang.Throwable -> Lc6
                r0 = 1
                r2 = 2147483647(0x7fffffff, float:NaN)
                if (r9 == 0) goto Lac
                int r3 = r8.get()
                if (r3 != 0) goto L8e
                boolean r3 = r8.compareAndSet(r1, r0)
                if (r3 == 0) goto L8e
                java.util.concurrent.atomic.AtomicLong r3 = r8.f7731k
                long r3 = r3.get()
                Th.f<U> r5 = r8.f7726e
                r6 = 0
                int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r6 == 0) goto L73
                if (r5 == 0) goto L46
                boolean r6 = r5.isEmpty()
                if (r6 == 0) goto L73
            L46:
                zh.f r5 = r8.f7722a
                r5.c(r9)
                r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r9 == 0) goto L59
                java.util.concurrent.atomic.AtomicLong r9 = r8.f7731k
                r9.decrementAndGet()
            L59:
                int r9 = r8.f7724c
                if (r9 == r2) goto L87
                boolean r9 = r8.f7729h
                if (r9 != 0) goto L87
                int r9 = r8.f7720L
                int r9 = r9 + r0
                r8.f7720L = r9
                int r0 = r8.f7721M
                if (r9 != r0) goto L87
                r8.f7720L = r1
                zk.c r9 = r8.l
                long r0 = (long) r0
                r9.s(r0)
                goto L87
            L73:
                if (r5 != 0) goto L79
                Th.f r5 = r8.h()
            L79:
                boolean r9 = r5.offer(r9)
                if (r9 != 0) goto L87
                Bh.f r9 = new Bh.f
                r9.<init>()
                r8.onError(r9)
            L87:
                int r9 = r8.decrementAndGet()
                if (r9 != 0) goto La8
                goto Lc5
            L8e:
                Th.f r0 = r8.h()
                boolean r9 = r0.offer(r9)
                if (r9 != 0) goto La1
                Bh.f r9 = new Bh.f
                r9.<init>()
                r8.onError(r9)
                return
            La1:
                int r9 = r8.getAndIncrement()
                if (r9 == 0) goto La8
                goto Lc5
            La8:
                r8.g()
                return
            Lac:
                int r9 = r8.f7724c
                if (r9 == r2) goto Lc5
                boolean r9 = r8.f7729h
                if (r9 != 0) goto Lc5
                int r9 = r8.f7720L
                int r9 = r9 + r0
                r8.f7720L = r9
                int r0 = r8.f7721M
                if (r9 != r0) goto Lc5
                r8.f7720L = r1
                zk.c r8 = r8.l
                long r0 = (long) r0
                r8.s(r0)
            Lc5:
                return
            Lc6:
                r9 = move-exception
                Bh.b.j(r9)
                Rh.c r0 = r8.f7728g
                r0.c(r9)
                r8.e()
                return
            Ld3:
                Ih.h$a r0 = new Ih.h$a
                int r2 = r8.f7725d
                long r3 = r8.f7732x
                r5 = 1
                long r5 = r5 + r3
                r8.f7732x = r5
                r0.<init>(r8, r2, r3)
            Le1:
                java.util.concurrent.atomic.AtomicReference<Ih.h$a<?, ?>[]> r2 = r8.f7730j
                java.lang.Object r3 = r2.get()
                Ih.h$a[] r3 = (Ih.h.a[]) r3
                Ih.h$a<?, ?>[] r4 = Ih.h.b.f7718T
                if (r3 != r4) goto Lf1
                Qh.g.a(r0)
                return
            Lf1:
                int r4 = r3.length
                int r5 = r4 + 1
                Ih.h$a[] r5 = new Ih.h.a[r5]
                java.lang.System.arraycopy(r3, r1, r5, r1, r4)
                r5[r4] = r0
            Lfb:
                boolean r4 = r2.compareAndSet(r3, r5)
                if (r4 == 0) goto L105
                r9.a(r0)
                return
            L105:
                java.lang.Object r4 = r2.get()
                if (r4 == r3) goto Lfb
                goto Le1
            L10c:
                r9 = move-exception
                Bh.b.j(r9)
                zk.c r0 = r8.l
                r0.cancel()
                r8.onError(r9)
                return
        }

        @Override // zk.c
        public final void cancel() {
                r4 = this;
                boolean r0 = r4.f7729h
                if (r0 != 0) goto L39
                r0 = 1
                r4.f7729h = r0
                zk.c r0 = r4.l
                r0.cancel()
                java.util.concurrent.atomic.AtomicReference<Ih.h$a<?, ?>[]> r0 = r4.f7730j
                Ih.h$a<?, ?>[] r1 = Ih.h.b.f7718T
                java.lang.Object r0 = r0.getAndSet(r1)
                Ih.h$a[] r0 = (Ih.h.a[]) r0
                if (r0 == r1) goto L2c
                int r1 = r0.length
                r2 = 0
            L1a:
                if (r2 >= r1) goto L27
                r3 = r0[r2]
                r3.getClass()
                Qh.g.a(r3)
                int r2 = r2 + 1
                goto L1a
            L27:
                Rh.c r0 = r4.f7728g
                r0.d()
            L2c:
                int r0 = r4.getAndIncrement()
                if (r0 != 0) goto L39
                Th.f<U> r4 = r4.f7726e
                if (r4 == 0) goto L39
                r4.clear()
            L39:
                return
        }

        @Override // zk.b
        public final void d(zk.c r3) {
                r2 = this;
                zk.c r0 = r2.l
                boolean r0 = Qh.g.n(r0, r3)
                if (r0 == 0) goto L27
                r2.l = r3
                zh.f r0 = r2.f7722a
                r0.d(r2)
                boolean r0 = r2.f7729h
                if (r0 != 0) goto L27
                int r2 = r2.f7724c
                r0 = 2147483647(0x7fffffff, float:NaN)
                if (r2 != r0) goto L23
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r3.s(r0)
                return
            L23:
                long r0 = (long) r2
                r3.s(r0)
            L27:
                return
        }

        public final void e() {
                r1 = this;
                int r0 = r1.getAndIncrement()
                if (r0 != 0) goto L9
                r1.g()
            L9:
                return
        }

        public final void g() {
                r24 = this;
                r1 = r24
                zh.f r2 = r1.f7722a
                r4 = 1
            L5:
                boolean r0 = r1.a()
                if (r0 == 0) goto Ld
                goto L1a1
            Ld:
                Th.f<U> r0 = r1.f7726e
                java.util.concurrent.atomic.AtomicLong r5 = r1.f7731k
                long r5 = r5.get()
                r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r9 != 0) goto L20
                r9 = 1
                goto L21
            L20:
                r9 = 0
            L21:
                r11 = 1
                r13 = 0
                if (r0 == 0) goto L5b
                r7 = r13
                r15 = r7
            L29:
                int r17 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
                if (r17 == 0) goto L45
                r17 = 1
                java.lang.Object r3 = r0.poll()
                boolean r18 = r1.a()
                if (r18 == 0) goto L3b
                goto L1a1
            L3b:
                if (r3 != 0) goto L3e
                goto L47
            L3e:
                r2.c(r3)
                long r15 = r15 + r11
                long r7 = r7 + r11
                long r5 = r5 - r11
                goto L29
            L45:
                r17 = 1
            L47:
                int r0 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
                if (r0 == 0) goto L5e
                if (r9 == 0) goto L53
                r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                goto L5e
            L53:
                java.util.concurrent.atomic.AtomicLong r0 = r1.f7731k
                long r5 = -r7
                long r5 = r0.addAndGet(r5)
                goto L5e
            L5b:
                r17 = 1
                r15 = r13
            L5e:
                boolean r0 = r1.f7727f
                Th.f<U> r3 = r1.f7726e
                java.util.concurrent.atomic.AtomicReference<Ih.h$a<?, ?>[]> r7 = r1.f7730j
                java.lang.Object r7 = r7.get()
                Ih.h$a[] r7 = (Ih.h.a[]) r7
                int r8 = r7.length
                if (r0 == 0) goto L7f
                if (r3 == 0) goto L75
                boolean r0 = r3.isEmpty()
                if (r0 == 0) goto L7f
            L75:
                if (r8 != 0) goto L7f
                Rh.c r0 = r1.f7728g
                zh.f r1 = r1.f7722a
                r0.f(r1)
                return
            L7f:
                if (r8 == 0) goto L17f
                r18 = r11
                long r10 = r1.f7733y
                int r0 = r1.f7719H
                if (r8 <= r0) goto L94
                r12 = r7[r0]
                r20 = r13
                long r13 = r12.f7709a
                int r12 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
                if (r12 == 0) goto Lb5
                goto L96
            L94:
                r20 = r13
            L96:
                if (r8 > r0) goto L99
                r0 = 0
            L99:
                r12 = 0
            L9a:
                if (r12 >= r8) goto Lad
                r13 = r7[r0]
                long r13 = r13.f7709a
                int r13 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
                if (r13 != 0) goto La5
                goto Lad
            La5:
                int r0 = r0 + 1
                if (r0 != r8) goto Laa
                r0 = 0
            Laa:
                int r12 = r12 + 1
                goto L9a
            Lad:
                r1.f7719H = r0
                r10 = r7[r0]
                long r10 = r10.f7709a
                r1.f7733y = r10
            Lb5:
                r10 = r5
                r6 = 0
                r5 = r0
                r0 = 0
            Lb9:
                if (r6 >= r8) goto L171
                boolean r12 = r1.a()
                if (r12 == 0) goto Lc3
                goto L1a1
            Lc3:
                r12 = r7[r5]
                r13 = 0
            Lc6:
                Th.g<U> r14 = r12.f7714f
                if (r14 != 0) goto Ld1
                r22 = r4
                r23 = r6
                r14 = r7
                goto L141
            Ld1:
                r22 = r4
                r3 = r20
            Ld5:
                int r23 = (r10 > r20 ? 1 : (r10 == r20 ? 0 : -1))
                if (r23 == 0) goto L113
                boolean r13 = r1.a()
                if (r13 == 0) goto Le1
                goto L1a1
            Le1:
                java.lang.Object r13 = r14.poll()     // Catch: java.lang.Throwable -> Lf0
                if (r13 != 0) goto Le8
                goto L113
            Le8:
                r2.c(r13)
                long r10 = r10 - r18
                long r3 = r3 + r18
                goto Ld5
            Lf0:
                r0 = move-exception
                Bh.b.j(r0)
                Qh.g.a(r12)
                Rh.c r3 = r1.f7728g
                r3.c(r0)
                zk.c r0 = r1.l
                r0.cancel()
                boolean r0 = r1.a()
                if (r0 == 0) goto L109
                goto L1a1
            L109:
                r1.i(r12)
                int r6 = r6 + 1
                r14 = r7
                r0 = r17
                goto L16a
            L113:
                int r14 = (r3 > r20 ? 1 : (r3 == r20 ? 0 : -1))
                if (r14 == 0) goto L131
                if (r9 != 0) goto L124
                java.util.concurrent.atomic.AtomicLong r10 = r1.f7731k
                r23 = r6
                r14 = r7
                long r6 = -r3
                long r6 = r10.addAndGet(r6)
                goto L12c
            L124:
                r23 = r6
                r14 = r7
                r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            L12c:
                r12.a(r3)
                r10 = r6
                goto L134
            L131:
                r23 = r6
                r14 = r7
            L134:
                int r3 = (r10 > r20 ? 1 : (r10 == r20 ? 0 : -1))
                if (r3 == 0) goto L141
                if (r13 != 0) goto L13b
                goto L141
            L13b:
                r7 = r14
                r4 = r22
                r6 = r23
                goto Lc6
            L141:
                boolean r3 = r12.f7713e
                Th.g<U> r4 = r12.f7714f
                if (r3 == 0) goto L15d
                if (r4 == 0) goto L14f
                boolean r3 = r4.isEmpty()
                if (r3 == 0) goto L15d
            L14f:
                r1.i(r12)
                boolean r0 = r1.a()
                if (r0 == 0) goto L159
                goto L1a1
            L159:
                long r15 = r15 + r18
                r0 = r17
            L15d:
                int r3 = (r10 > r20 ? 1 : (r10 == r20 ? 0 : -1))
                if (r3 != 0) goto L163
            L161:
                r10 = r0
                goto L175
            L163:
                int r5 = r5 + 1
                r6 = r23
                if (r5 != r8) goto L16a
                r5 = 0
            L16a:
                int r6 = r6 + 1
                r7 = r14
                r4 = r22
                goto Lb9
            L171:
                r22 = r4
                r14 = r7
                goto L161
            L175:
                r1.f7719H = r5
                r0 = r14[r5]
                long r3 = r0.f7709a
                r1.f7733y = r3
            L17d:
                r3 = r15
                goto L185
            L17f:
                r22 = r4
                r20 = r13
                r10 = 0
                goto L17d
            L185:
                int r0 = (r3 > r20 ? 1 : (r3 == r20 ? 0 : -1))
                if (r0 == 0) goto L192
                boolean r0 = r1.f7729h
                if (r0 != 0) goto L192
                zk.c r0 = r1.l
                r0.s(r3)
            L192:
                if (r10 == 0) goto L198
                r4 = r22
                goto L5
            L198:
                r3 = r22
                int r0 = -r3
                int r4 = r1.addAndGet(r0)
                if (r4 != 0) goto L5
            L1a1:
                return
        }

        public final Th.f h() {
                r2 = this;
                Th.f<U> r0 = r2.f7726e
                if (r0 != 0) goto L1c
                int r0 = r2.f7724c
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r0 != r1) goto L13
                Th.i r0 = new Th.i
                int r1 = r2.f7725d
                r0.<init>(r1)
                goto L1a
            L13:
                Th.h r0 = new Th.h
                int r1 = r2.f7724c
                r0.<init>(r1)
            L1a:
                r2.f7726e = r0
            L1c:
                return r0
        }

        public final void i(Ih.h.a<T, U> r8) {
                r7 = this;
            L0:
                java.util.concurrent.atomic.AtomicReference<Ih.h$a<?, ?>[]> r0 = r7.f7730j
                java.lang.Object r1 = r0.get()
                Ih.h$a[] r1 = (Ih.h.a[]) r1
                int r2 = r1.length
                if (r2 != 0) goto Lc
                goto L37
            Lc:
                r3 = 0
                r4 = r3
            Le:
                if (r4 >= r2) goto L18
                r5 = r1[r4]
                if (r5 != r8) goto L15
                goto L19
            L15:
                int r4 = r4 + 1
                goto Le
            L18:
                r4 = -1
            L19:
                if (r4 >= 0) goto L1c
                goto L37
            L1c:
                r5 = 1
                if (r2 != r5) goto L22
                Ih.h$a<?, ?>[] r2 = Ih.h.b.f7717Q
                goto L31
            L22:
                int r6 = r2 + (-1)
                Ih.h$a[] r6 = new Ih.h.a[r6]
                java.lang.System.arraycopy(r1, r3, r6, r3, r4)
                int r3 = r4 + 1
                int r2 = r2 - r4
                int r2 = r2 - r5
                java.lang.System.arraycopy(r1, r3, r6, r4, r2)
                r2 = r6
            L31:
                boolean r3 = r0.compareAndSet(r1, r2)
                if (r3 == 0) goto L38
            L37:
                return
            L38:
                java.lang.Object r3 = r0.get()
                if (r3 == r1) goto L31
                goto L0
        }

        @Override // zk.b
        public final void onError(java.lang.Throwable r4) {
                r3 = this;
                boolean r0 = r3.f7727f
                if (r0 == 0) goto L8
                Vh.a.a(r4)
                return
            L8:
                Rh.c r0 = r3.f7728g
                boolean r4 = r0.c(r4)
                if (r4 == 0) goto L2f
                r4 = 1
                r3.f7727f = r4
                java.util.concurrent.atomic.AtomicReference<Ih.h$a<?, ?>[]> r4 = r3.f7730j
                Ih.h$a<?, ?>[] r0 = Ih.h.b.f7718T
                java.lang.Object r4 = r4.getAndSet(r0)
                Ih.h$a[] r4 = (Ih.h.a[]) r4
                int r0 = r4.length
                r1 = 0
            L1f:
                if (r1 >= r0) goto L2c
                r2 = r4[r1]
                r2.getClass()
                Qh.g.a(r2)
                int r1 = r1 + 1
                goto L1f
            L2c:
                r3.e()
            L2f:
                return
        }

        @Override // zk.c
        public final void s(long r2) {
                r1 = this;
                boolean r0 = Qh.g.g(r2)
                if (r0 == 0) goto Le
                java.util.concurrent.atomic.AtomicLong r0 = r1.f7731k
                com.apple.android.music.library3.librarypin.q.d(r0, r2)
                r1.e()
            Le:
                return
        }
    }

    public h(p522zh.c r1, Dh.g r2, int r3, int r4) {
            r0 = this;
            r0.<init>(r1)
            r0.f7706c = r2
            r0.f7707d = r3
            r0.f7708e = r4
            return
    }

    @Override // p522zh.c
    public final void h(p522zh.f r5) {
            r4 = this;
            zh.c<T> r0 = r4.f7640b
            boolean r1 = r0 instanceof Dh.i
            Dh.g<? super T, ? extends zk.a<? extends U>> r2 = r4.f7706c
            if (r1 == 0) goto L5e
            Dh.i r0 = (Dh.i) r0     // Catch: java.lang.Throwable -> L56
            java.lang.Object r4 = r0.get()     // Catch: java.lang.Throwable -> L56
            if (r4 != 0) goto L19
            Qh.d r4 = Qh.d.INSTANCE
            r5.d(r4)
            r5.b()
            return
        L19:
            java.lang.Object r4 = r2.mo3apply(r4)     // Catch: java.lang.Throwable -> L4e
            java.lang.String r0 = "The mapper returned a null Publisher"
            java.util.Objects.requireNonNull(r4, r0)     // Catch: java.lang.Throwable -> L4e
            zk.a r4 = (zk.a) r4     // Catch: java.lang.Throwable -> L4e
            boolean r0 = r4 instanceof Dh.i
            if (r0 == 0) goto L4a
            Dh.i r4 = (Dh.i) r4     // Catch: java.lang.Throwable -> L42
            java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L42
            if (r4 != 0) goto L39
            Qh.d r4 = Qh.d.INSTANCE
            r5.d(r4)
            r5.b()
            return
        L39:
            Qh.e r0 = new Qh.e
            r0.<init>(r5, r4)
            r5.d(r0)
            return
        L42:
            r4 = move-exception
            Bh.b.j(r4)
            Qh.d.a(r4, r5)
            goto L5d
        L4a:
            r4.a(r5)
            return
        L4e:
            r4 = move-exception
            Bh.b.j(r4)
            Qh.d.a(r4, r5)
            goto L5d
        L56:
            r4 = move-exception
            Bh.b.j(r4)
            Qh.d.a(r4, r5)
        L5d:
            return
        L5e:
            Ih.h$b r1 = new Ih.h$b
            int r3 = r4.f7707d
            int r4 = r4.f7708e
            r1.<init>(r5, r2, r3, r4)
            r0.g(r1)
            return
    }
}
