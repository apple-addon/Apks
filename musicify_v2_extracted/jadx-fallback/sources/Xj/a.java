package Xj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.util.concurrent.Executor, java.io.Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater f26460h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater f26461j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f26462k = null;
    public static final Uj.y l = null;
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f26465c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f26466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Xj.d f26467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Xj.d f26468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uj.t<Xj.a.b> f26469g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: Xj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0284a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26470a = null;

        static {
                Xj.a$c[] r0 = Xj.a.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Xj.a$c r1 = Xj.a.c.PARKING     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Xj.a$c r1 = Xj.a.c.BLOCKING     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Xj.a$c r1 = Xj.a.c.CPU_ACQUIRED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Xj.a$c r1 = Xj.a.c.DORMANT     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                Xj.a$c r1 = Xj.a.c.TERMINATED     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                Xj.a.C0284a.f26470a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends java.lang.Thread {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater f26471j = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Xj.k f26472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final kotlin.jvm.internal.F<Xj.g> f26473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Xj.a.c f26474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f26475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f26476e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f26477f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f26478g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Xj.a f26479h;
        private volatile int indexInArray;
        private volatile java.lang.Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        static {
                java.lang.Class<Xj.a$b> r0 = Xj.a.b.class
                java.lang.String r1 = "workerCtl$volatile"
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
                Xj.a.b.f26471j = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public b(Xj.a r3, int r4) {
                r2 = this;
                r2.f26479h = r3
                r2.<init>()
                r0 = 1
                r2.setDaemon(r0)
                java.lang.Class r3 = r3.getClass()
                java.lang.ClassLoader r3 = r3.getClassLoader()
                r2.setContextClassLoader(r3)
                Xj.k r3 = new Xj.k
                r3.<init>()
                r2.f26472a = r3
                kotlin.jvm.internal.F r3 = new kotlin.jvm.internal.F
                r3.<init>()
                r2.f26473b = r3
                Xj.a$c r3 = Xj.a.c.DORMANT
                r2.f26474c = r3
                Uj.y r3 = Xj.a.l
                r2.nextParkedWorker = r3
                long r0 = java.lang.System.nanoTime()
                int r3 = (int) r0
                if (r3 == 0) goto L32
                goto L34
            L32:
                r3 = 42
            L34:
                r2.f26477f = r3
                r2.f(r4)
                return
        }

        public final Xj.g a(boolean r13) {
                r12 = this;
                Xj.a$c r0 = r12.f26474c
                Xj.a$c r1 = Xj.a.c.CPU_ACQUIRED
                r2 = 0
                Xj.k r3 = r12.f26472a
                r4 = 1
                Xj.a r5 = r12.f26479h
                if (r0 != r1) goto Le
                goto L89
            Le:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Xj.a.f26461j
            L10:
                Xj.a r7 = r12.f26479h
                long r8 = r0.get(r7)
                r10 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
                long r10 = r10 & r8
                r1 = 42
                long r10 = r10 >> r1
                int r1 = (int) r10
                if (r1 != 0) goto L76
                r3.getClass()
            L25:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r13 = Xj.k.f26495b
                java.lang.Object r0 = r13.get(r3)
                Xj.g r0 = (Xj.g) r0
                if (r0 != 0) goto L30
                goto L43
            L30:
                boolean r1 = r0.f26486b
                if (r1 != r4) goto L43
            L34:
                boolean r1 = r13.compareAndSet(r3, r0, r2)
                if (r1 == 0) goto L3c
                r2 = r0
                goto L63
            L3c:
                java.lang.Object r1 = r13.get(r3)
                if (r1 == r0) goto L34
                goto L25
            L43:
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r13 = Xj.k.f26497d
                int r13 = r13.get(r3)
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Xj.k.f26496c
                int r0 = r0.get(r3)
            L4f:
                if (r13 == r0) goto L63
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Xj.k.f26498e
                int r1 = r1.get(r3)
                if (r1 != 0) goto L5a
                goto L63
            L5a:
                int r0 = r0 + (-1)
                Xj.g r1 = r3.c(r0, r4)
                if (r1 == 0) goto L4f
                r2 = r1
            L63:
                if (r2 != 0) goto L75
                Xj.d r13 = r5.f26468f
                java.lang.Object r13 = r13.d()
                Xj.g r13 = (Xj.g) r13
                if (r13 != 0) goto L74
                Xj.g r12 = r12.i(r4)
                return r12
            L74:
                return r13
            L75:
                return r2
            L76:
                r10 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
                long r10 = r8 - r10
                java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = Xj.a.f26461j
                boolean r1 = r6.compareAndSet(r7, r8, r10)
                if (r1 == 0) goto L10
                Xj.a$c r0 = Xj.a.c.CPU_ACQUIRED
                r12.f26474c = r0
            L89:
                if (r13 == 0) goto Lbd
                int r13 = r5.f26463a
                int r13 = r13 * 2
                int r13 = r12.d(r13)
                if (r13 != 0) goto L96
                goto L97
            L96:
                r4 = 0
            L97:
                if (r4 == 0) goto La0
                Xj.g r13 = r12.e()
                if (r13 == 0) goto La0
                return r13
            La0:
                r3.getClass()
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r13 = Xj.k.f26495b
                java.lang.Object r13 = r13.getAndSet(r3, r2)
                Xj.g r13 = (Xj.g) r13
                if (r13 != 0) goto Lb1
                Xj.g r13 = r3.b()
            Lb1:
                if (r13 == 0) goto Lb4
                return r13
            Lb4:
                if (r4 != 0) goto Lc4
                Xj.g r13 = r12.e()
                if (r13 == 0) goto Lc4
                return r13
            Lbd:
                Xj.g r13 = r12.e()
                if (r13 == 0) goto Lc4
                return r13
            Lc4:
                r13 = 3
                Xj.g r12 = r12.i(r13)
                return r12
        }

        public final int b() {
                r0 = this;
                int r0 = r0.indexInArray
                return r0
        }

        public final java.lang.Object c() {
                r0 = this;
                java.lang.Object r0 = r0.nextParkedWorker
                return r0
        }

        public final int d(int r3) {
                r2 = this;
                int r0 = r2.f26477f
                int r1 = r0 << 13
                r0 = r0 ^ r1
                int r1 = r0 >> 17
                r0 = r0 ^ r1
                int r1 = r0 << 5
                r0 = r0 ^ r1
                r2.f26477f = r0
                int r2 = r3 + (-1)
                r1 = r2 & r3
                if (r1 != 0) goto L15
                r2 = r2 & r0
                return r2
            L15:
                r2 = 2147483647(0x7fffffff, float:NaN)
                r2 = r2 & r0
                int r2 = r2 % r3
                return r2
        }

        public final Xj.g e() {
                r1 = this;
                r0 = 2
                int r0 = r1.d(r0)
                Xj.a r1 = r1.f26479h
                if (r0 != 0) goto L1d
                Xj.d r0 = r1.f26467e
                java.lang.Object r0 = r0.d()
                Xj.g r0 = (Xj.g) r0
                if (r0 == 0) goto L14
                return r0
            L14:
                Xj.d r1 = r1.f26468f
                java.lang.Object r1 = r1.d()
                Xj.g r1 = (Xj.g) r1
                return r1
            L1d:
                Xj.d r0 = r1.f26468f
                java.lang.Object r0 = r0.d()
                Xj.g r0 = (Xj.g) r0
                if (r0 == 0) goto L28
                return r0
            L28:
                Xj.d r1 = r1.f26467e
                java.lang.Object r1 = r1.d()
                Xj.g r1 = (Xj.g) r1
                return r1
        }

        public final void f(int r3) {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                Xj.a r1 = r2.f26479h
                java.lang.String r1 = r1.f26466d
                r0.append(r1)
                java.lang.String r1 = "-worker-"
                r0.append(r1)
                if (r3 != 0) goto L16
                java.lang.String r1 = "TERMINATED"
                goto L1a
            L16:
                java.lang.String r1 = java.lang.String.valueOf(r3)
            L1a:
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r2.setName(r0)
                r2.indexInArray = r3
                return
        }

        public final void g(java.lang.Object r1) {
                r0 = this;
                r0.nextParkedWorker = r1
                return
        }

        public final boolean h(Xj.a.c r7) {
                r6 = this;
                Xj.a$c r0 = r6.f26474c
                Xj.a$c r1 = Xj.a.c.CPU_ACQUIRED
                if (r0 != r1) goto L8
                r1 = 1
                goto L9
            L8:
                r1 = 0
            L9:
                if (r1 == 0) goto L17
                java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = Xj.a.f26461j
                r3 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
                Xj.a r5 = r6.f26479h
                r2.addAndGet(r5, r3)
            L17:
                if (r0 == r7) goto L1b
                r6.f26474c = r7
            L1b:
                return r1
        }

        public final Xj.g i(int r26) {
                r25 = this;
                r0 = r25
                r1 = r26
                java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = Xj.a.f26461j
                Xj.a r3 = r0.f26479h
                long r4 = r2.get(r3)
                r6 = 2097151(0x1fffff, double:1.0361303E-317)
                long r4 = r4 & r6
                int r2 = (int) r4
                r4 = 2
                r5 = 0
                if (r2 >= r4) goto L16
                return r5
            L16:
                int r6 = r0.d(r2)
                r10 = 0
                r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            L20:
                if (r10 >= r2) goto Lf5
                r15 = 1
                int r6 = r6 + r15
                if (r6 <= r2) goto L27
                r6 = r15
            L27:
                Uj.t<Xj.a$b> r4 = r3.f26469g
                java.lang.Object r4 = r4.b(r6)
                Xj.a$b r4 = (Xj.a.b) r4
                if (r4 == 0) goto Le6
                if (r4 == r0) goto Le6
                r7 = 3
                Xj.k r4 = r4.f26472a
                if (r1 != r7) goto L44
                Xj.g r7 = r4.b()
                r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r18 = 0
                goto L7a
            L44:
                r4.getClass()
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r7 = Xj.k.f26497d
                int r7 = r7.get(r4)
                r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r8 = Xj.k.f26496c
                int r8 = r8.get(r4)
                if (r1 != r15) goto L5c
                r9 = r15
                goto L5d
            L5c:
                r9 = 0
            L5d:
                if (r7 == r8) goto L77
                r18 = 0
                if (r9 == 0) goto L6d
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r13 = Xj.k.f26498e
                int r13 = r13.get(r4)
                if (r13 != 0) goto L6d
            L6b:
                r7 = r5
                goto L7a
            L6d:
                int r13 = r7 + 1
                Xj.g r7 = r4.c(r7, r9)
                if (r7 != 0) goto L7a
                r7 = r13
                goto L5d
            L77:
                r18 = 0
                goto L6b
            L7a:
                kotlin.jvm.internal.F<Xj.g> r13 = r0.f26473b
                if (r7 == 0) goto L87
                r13.f62969a = r7
                r23 = r6
                r7 = -1
                r20 = -1
                goto Lc8
            L87:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = Xj.k.f26495b
                java.lang.Object r14 = r7.get(r4)
                Xj.g r14 = (Xj.g) r14
                if (r14 != 0) goto L94
                r20 = -1
                goto La0
            L94:
                r20 = -1
                boolean r8 = r14.f26486b
                if (r8 == 0) goto L9c
                r8 = r15
                goto L9d
            L9c:
                r8 = 2
            L9d:
                r8 = r8 & r1
                if (r8 != 0) goto La5
            La0:
                r7 = -2
                r23 = r6
                goto Lc8
            La5:
                Xj.e r8 = Xj.i.f26493f
                r8.getClass()
                long r8 = java.lang.System.nanoTime()
                r23 = r6
                long r5 = r14.f26485a
                long r8 = r8 - r5
                long r5 = Xj.i.f26489b
                int r24 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
                if (r24 >= 0) goto Lbd
                long r7 = r5 - r8
                r5 = 0
                goto Lc8
            Lbd:
                r5 = 0
                boolean r6 = r7.compareAndSet(r4, r14, r5)
                if (r6 == 0) goto Ldc
                r13.f62969a = r14
                r7 = r20
            Lc8:
                int r4 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
                if (r4 != 0) goto Ld3
                T r0 = r13.f62969a
                Xj.g r0 = (Xj.g) r0
                r13.f62969a = r5
                return r0
            Ld3:
                int r4 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
                if (r4 <= 0) goto Led
                long r11 = java.lang.Math.min(r11, r7)
                goto Led
            Ldc:
                java.lang.Object r5 = r7.get(r4)
                if (r5 == r14) goto Lbd
                r6 = r23
                r5 = 0
                goto L87
            Le6:
                r23 = r6
                r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            Led:
                int r10 = r10 + 1
                r6 = r23
                r4 = 2
                r5 = 0
                goto L20
            Lf5:
                r16 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r18 = 0
                int r1 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
                if (r1 == 0) goto L101
                goto L103
            L101:
                r11 = r18
            L103:
                r0.f26476e = r11
                r22 = 0
                return r22
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
                r18 = this;
                r1 = r18
                r2 = 0
            L3:
                r0 = r2
            L4:
                Xj.a r3 = r1.f26479h
                r3.getClass()
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = Xj.a.f26462k
                int r3 = r4.get(r3)
                r4 = 1
                if (r3 != r4) goto L14
                goto L1a7
            L14:
                Xj.a$c r3 = r1.f26474c
                Xj.a$c r5 = Xj.a.c.TERMINATED
                if (r3 == r5) goto L1a7
                boolean r3 = r1.f26478g
                Xj.g r3 = r1.a(r3)
                r6 = -2097152(0xffffffffffe00000, double:NaN)
                r8 = 0
                if (r3 == 0) goto L90
                r1.f26476e = r8
                r1.f26475d = r8
                Xj.a$c r0 = r1.f26474c
                Xj.a$c r4 = Xj.a.c.PARKING
                if (r0 != r4) goto L35
                Xj.a$c r0 = Xj.a.c.BLOCKING
                r1.f26474c = r0
            L35:
                boolean r0 = r3.f26486b
                Xj.a r4 = r1.f26479h
                if (r0 == 0) goto L7b
                Xj.a$c r0 = Xj.a.c.BLOCKING
                boolean r0 = r1.h(r0)
                if (r0 == 0) goto L5a
                boolean r0 = r4.j()
                if (r0 == 0) goto L4a
                goto L5a
            L4a:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Xj.a.f26461j
                long r8 = r0.get(r4)
                boolean r0 = r4.i(r8)
                if (r0 == 0) goto L57
                goto L5a
            L57:
                r4.j()
            L5a:
                r4.getClass()
                r3.run()     // Catch: java.lang.Throwable -> L61
                goto L6d
            L61:
                r0 = move-exception
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                java.lang.Thread$UncaughtExceptionHandler r8 = r3.getUncaughtExceptionHandler()
                r8.uncaughtException(r3, r0)
            L6d:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Xj.a.f26461j
                r0.addAndGet(r4, r6)
                Xj.a$c r0 = r1.f26474c
                if (r0 == r5) goto L3
                Xj.a$c r0 = Xj.a.c.DORMANT
                r1.f26474c = r0
                goto L3
            L7b:
                r4.getClass()
                r3.run()     // Catch: java.lang.Throwable -> L82
                goto L3
            L82:
                r0 = move-exception
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
                r4.uncaughtException(r3, r0)
                goto L3
            L90:
                r1.f26478g = r2
                long r10 = r1.f26476e
                int r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r3 == 0) goto Lae
                if (r0 != 0) goto L9d
                r0 = r4
                goto L4
            L9d:
                Xj.a$c r0 = Xj.a.c.PARKING
                r1.h(r0)
                java.lang.Thread.interrupted()
                long r3 = r1.f26476e
                java.util.concurrent.locks.LockSupport.parkNanos(r3)
                r1.f26476e = r8
                goto L3
            Lae:
                java.lang.Object r3 = r1.nextParkedWorker
                Uj.y r5 = Xj.a.l
                if (r3 == r5) goto Lb6
                r3 = r4
                goto Lb7
            Lb6:
                r3 = r2
            Lb7:
                r10 = 2097151(0x1fffff, double:1.0361303E-317)
                if (r3 != 0) goto Lea
                Xj.a r13 = r1.f26479h
                r13.getClass()
                java.lang.Object r3 = r1.nextParkedWorker
                if (r3 == r5) goto Lc7
                goto L4
            Lc7:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r12 = Xj.a.f26460h
                long r14 = r12.get(r13)
                long r3 = r14 & r10
                int r3 = (int) r3
                r4 = 2097152(0x200000, double:1.036131E-317)
                long r4 = r4 + r14
                long r4 = r4 & r6
                int r8 = r1.indexInArray
                Uj.t<Xj.a$b> r9 = r13.f26469g
                java.lang.Object r3 = r9.b(r3)
                r1.nextParkedWorker = r3
                long r8 = (long) r8
                long r16 = r4 | r8
                boolean r3 = r12.compareAndSet(r13, r14, r16)
                if (r3 == 0) goto Lc7
                goto L4
            Lea:
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = Xj.a.b.f26471j
                r5 = -1
                r3.set(r1, r5)
            Lf0:
                java.lang.Object r3 = r1.nextParkedWorker
                Uj.y r6 = Xj.a.l
                if (r3 == r6) goto L4
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = Xj.a.b.f26471j
                int r6 = r3.get(r1)
                if (r6 != r5) goto L4
                Xj.a r6 = r1.f26479h
                r6.getClass()
                java.util.concurrent.atomic.AtomicIntegerFieldUpdater r7 = Xj.a.f26462k
                int r6 = r7.get(r6)
                if (r6 != r4) goto L10d
                goto L4
            L10d:
                Xj.a$c r6 = r1.f26474c
                Xj.a$c r12 = Xj.a.c.TERMINATED
                if (r6 != r12) goto L115
                goto L4
            L115:
                Xj.a$c r6 = Xj.a.c.PARKING
                r1.h(r6)
                java.lang.Thread.interrupted()
                long r13 = r1.f26475d
                int r6 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
                if (r6 != 0) goto L130
                long r13 = java.lang.System.nanoTime()
                Xj.a r6 = r1.f26479h
                r15 = r10
                long r10 = r6.f26465c
                long r13 = r13 + r10
                r1.f26475d = r13
                goto L131
            L130:
                r15 = r10
            L131:
                Xj.a r6 = r1.f26479h
                long r10 = r6.f26465c
                java.util.concurrent.locks.LockSupport.parkNanos(r10)
                long r10 = java.lang.System.nanoTime()
                long r13 = r1.f26475d
                long r10 = r10 - r13
                int r6 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r6 < 0) goto L1a4
                r1.f26475d = r8
                Xj.a r6 = r1.f26479h
                Uj.t<Xj.a$b> r10 = r6.f26469g
                monitor-enter(r10)
                int r7 = r7.get(r6)     // Catch: java.lang.Throwable -> L194
                if (r7 != r4) goto L152
                r7 = r4
                goto L153
            L152:
                r7 = r2
            L153:
                if (r7 == 0) goto L157
                monitor-exit(r10)
                goto L1a4
            L157:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r7 = Xj.a.f26461j     // Catch: java.lang.Throwable -> L194
                long r13 = r7.get(r6)     // Catch: java.lang.Throwable -> L194
                long r13 = r13 & r15
                int r11 = (int) r13     // Catch: java.lang.Throwable -> L194
                int r13 = r6.f26463a     // Catch: java.lang.Throwable -> L194
                if (r11 > r13) goto L165
                monitor-exit(r10)
                goto L1a4
            L165:
                boolean r3 = r3.compareAndSet(r1, r5, r4)     // Catch: java.lang.Throwable -> L194
                if (r3 != 0) goto L16d
                monitor-exit(r10)
                goto L1a4
            L16d:
                int r3 = r1.indexInArray     // Catch: java.lang.Throwable -> L194
                r1.f(r2)     // Catch: java.lang.Throwable -> L194
                r6.h(r1, r3, r2)     // Catch: java.lang.Throwable -> L194
                long r13 = r7.getAndDecrement(r6)     // Catch: java.lang.Throwable -> L194
                long r13 = r13 & r15
                int r7 = (int) r13     // Catch: java.lang.Throwable -> L194
                if (r7 == r3) goto L196
                Uj.t<Xj.a$b> r11 = r6.f26469g     // Catch: java.lang.Throwable -> L194
                java.lang.Object r11 = r11.b(r7)     // Catch: java.lang.Throwable -> L194
                kotlin.jvm.internal.l.d(r11)     // Catch: java.lang.Throwable -> L194
                Xj.a$b r11 = (Xj.a.b) r11     // Catch: java.lang.Throwable -> L194
                Uj.t<Xj.a$b> r13 = r6.f26469g     // Catch: java.lang.Throwable -> L194
                r13.c(r3, r11)     // Catch: java.lang.Throwable -> L194
                r11.f(r3)     // Catch: java.lang.Throwable -> L194
                r6.h(r11, r7, r3)     // Catch: java.lang.Throwable -> L194
                goto L196
            L194:
                r0 = move-exception
                goto L1a2
            L196:
                Uj.t<Xj.a$b> r3 = r6.f26469g     // Catch: java.lang.Throwable -> L194
                r6 = 0
                r3.c(r7, r6)     // Catch: java.lang.Throwable -> L194
                kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L194
                monitor-exit(r10)
                r1.f26474c = r12
                goto L1a4
            L1a2:
                monitor-exit(r10)
                throw r0
            L1a4:
                r10 = r15
                goto Lf0
            L1a7:
                Xj.a$c r0 = Xj.a.c.TERMINATED
                r1.h(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<Xj.a.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Xj.a.c[] $VALUES = null;
        public static final Xj.a.c BLOCKING = null;
        public static final Xj.a.c CPU_ACQUIRED = null;
        public static final Xj.a.c DORMANT = null;
        public static final Xj.a.c PARKING = null;
        public static final Xj.a.c TERMINATED = null;

        static {
                Xj.a$c r0 = new Xj.a$c
                java.lang.String r1 = "CPU_ACQUIRED"
                r2 = 0
                r0.<init>(r1, r2)
                Xj.a.c.CPU_ACQUIRED = r0
                Xj.a$c r1 = new Xj.a$c
                java.lang.String r2 = "BLOCKING"
                r3 = 1
                r1.<init>(r2, r3)
                Xj.a.c.BLOCKING = r1
                Xj.a$c r2 = new Xj.a$c
                java.lang.String r3 = "PARKING"
                r4 = 2
                r2.<init>(r3, r4)
                Xj.a.c.PARKING = r2
                Xj.a$c r3 = new Xj.a$c
                java.lang.String r4 = "DORMANT"
                r5 = 3
                r3.<init>(r4, r5)
                Xj.a.c.DORMANT = r3
                Xj.a$c r4 = new Xj.a$c
                java.lang.String r5 = "TERMINATED"
                r6 = 4
                r4.<init>(r5, r6)
                Xj.a.c.TERMINATED = r4
                Xj.a$c[] r0 = new Xj.a.c[]{r0, r1, r2, r3, r4}
                Xj.a.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Xj.a.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Xj.a.c valueOf(java.lang.String r1) {
                java.lang.Class<Xj.a$c> r0 = Xj.a.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Xj.a$c r1 = (Xj.a.c) r1
                return r1
        }

        public static Xj.a.c[] values() {
                Xj.a$c[] r0 = Xj.a.c.$VALUES
                java.lang.Object r0 = r0.clone()
                Xj.a$c[] r0 = (Xj.a.c[]) r0
                return r0
        }
    }

    static {
            java.lang.Class<Xj.a> r0 = Xj.a.class
            java.lang.String r1 = "parkedWorkersStack$volatile"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r0, r1)
            Xj.a.f26460h = r1
            java.lang.String r1 = "controlState$volatile"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r0, r1)
            Xj.a.f26461j = r1
            java.lang.String r1 = "_isTerminated$volatile"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            Xj.a.f26462k = r0
            Uj.y r0 = new Uj.y
            java.lang.String r1 = "NOT_IN_STACK"
            r0.<init>(r1)
            Xj.a.l = r0
            return
    }

    public a(int r2, long r3, java.lang.String r5, int r6) {
            r1 = this;
            r1.<init>()
            r1.f26463a = r2
            r1.f26464b = r6
            r1.f26465c = r3
            r1.f26466d = r5
            r5 = 1
            if (r2 < r5) goto L7a
            java.lang.String r5 = "Max pool size "
            if (r6 < r2) goto L6a
            r0 = 2097150(0x1ffffe, float:2.938733E-39)
            if (r6 > r0) goto L5a
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 <= 0) goto L3d
            Xj.d r3 = new Xj.d
            r3.<init>()
            r1.f26467e = r3
            Xj.d r3 = new Xj.d
            r3.<init>()
            r1.f26468f = r3
            Uj.t r3 = new Uj.t
            int r4 = r2 + 1
            int r4 = r4 * 2
            r3.<init>(r4)
            r1.f26469g = r3
            long r2 = (long) r2
            r4 = 42
            long r2 = r2 << r4
            r1.controlState$volatile = r2
            return
        L3d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Idle worker keep alive time "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r2 = " must be positive"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L5a:
            java.lang.String r1 = " should not exceed maximal supported number of threads 2097150"
            java.lang.String r1 = J3.C1358q.d(r6, r5, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L6a:
            java.lang.String r1 = " should be greater than or equals to core pool size "
            java.lang.String r1 = J3.r.d(r6, r2, r5, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L7a:
            java.lang.String r1 = "Core pool size "
            java.lang.String r3 = " should be at least 1"
            java.lang.String r1 = J3.C1358q.d(r2, r1, r3)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static /* synthetic */ void c(Xj.a r1, java.lang.Runnable r2, int r3) {
            r3 = r3 & 4
            r0 = 0
            if (r3 == 0) goto L7
            r3 = r0
            goto L8
        L7:
            r3 = 1
        L8:
            r1.b(r2, r0, r3)
            return
    }

    public final int a() {
            r11 = this;
            Uj.t<Xj.a$b> r0 = r11.f26469g
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = Xj.a.f26462k     // Catch: java.lang.Throwable -> L6d
            int r1 = r1.get(r11)     // Catch: java.lang.Throwable -> L6d
            r2 = 0
            r3 = 1
            if (r1 != r3) goto Lf
            r1 = r3
            goto L10
        Lf:
            r1 = r2
        L10:
            if (r1 == 0) goto L15
            monitor-exit(r0)
            r11 = -1
            return r11
        L15:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = Xj.a.f26461j     // Catch: java.lang.Throwable -> L6d
            long r4 = r1.get(r11)     // Catch: java.lang.Throwable -> L6d
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r8 = r4 & r6
            int r8 = (int) r8     // Catch: java.lang.Throwable -> L6d
            r9 = 4398044413952(0x3ffffe00000, double:2.1729226538177E-311)
            long r4 = r4 & r9
            r9 = 21
            long r4 = r4 >> r9
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L6d
            int r4 = r8 - r4
            if (r4 >= 0) goto L30
            r4 = r2
        L30:
            int r5 = r11.f26463a     // Catch: java.lang.Throwable -> L6d
            if (r4 < r5) goto L36
            monitor-exit(r0)
            return r2
        L36:
            int r5 = r11.f26464b     // Catch: java.lang.Throwable -> L6d
            if (r8 < r5) goto L3c
            monitor-exit(r0)
            return r2
        L3c:
            long r8 = r1.get(r11)     // Catch: java.lang.Throwable -> L6d
            long r8 = r8 & r6
            int r2 = (int) r8     // Catch: java.lang.Throwable -> L6d
            int r2 = r2 + r3
            if (r2 <= 0) goto L6f
            Uj.t<Xj.a$b> r5 = r11.f26469g     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r5 = r5.b(r2)     // Catch: java.lang.Throwable -> L6d
            if (r5 != 0) goto L6f
            Xj.a$b r5 = new Xj.a$b     // Catch: java.lang.Throwable -> L6d
            r5.<init>(r11, r2)     // Catch: java.lang.Throwable -> L6d
            Uj.t<Xj.a$b> r8 = r11.f26469g     // Catch: java.lang.Throwable -> L6d
            r8.c(r2, r5)     // Catch: java.lang.Throwable -> L6d
            long r8 = r1.incrementAndGet(r11)     // Catch: java.lang.Throwable -> L6d
            long r6 = r6 & r8
            int r11 = (int) r6
            if (r2 != r11) goto L65
            int r4 = r4 + r3
            monitor-exit(r0)
            r5.start()
            return r4
        L65:
            java.lang.String r11 = "Failed requirement."
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L6d
            r1.<init>(r11)     // Catch: java.lang.Throwable -> L6d
            throw r1     // Catch: java.lang.Throwable -> L6d
        L6d:
            r11 = move-exception
            goto L77
        L6f:
            java.lang.String r11 = "Failed requirement."
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L6d
            r1.<init>(r11)     // Catch: java.lang.Throwable -> L6d
            throw r1     // Catch: java.lang.Throwable -> L6d
        L77:
            monitor-exit(r0)
            throw r11
    }

    public final void b(java.lang.Runnable r8, boolean r9, boolean r10) {
            r7 = this;
            Xj.e r0 = Xj.i.f26493f
            r0.getClass()
            long r0 = java.lang.System.nanoTime()
            boolean r2 = r8 instanceof Xj.g
            if (r2 == 0) goto L14
            Xj.g r8 = (Xj.g) r8
            r8.f26485a = r0
            r8.f26486b = r9
            goto L1a
        L14:
            Xj.h r2 = new Xj.h
            r2.<init>(r8, r0, r9)
            r8 = r2
        L1a:
            boolean r9 = r8.f26486b
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Xj.a.f26461j
            if (r9 == 0) goto L28
            r1 = 2097152(0x200000, double:1.036131E-317)
            long r1 = r0.addAndGet(r7, r1)
            goto L2a
        L28:
            r1 = 0
        L2a:
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            boolean r4 = r3 instanceof Xj.a.b
            r5 = 0
            if (r4 == 0) goto L36
            Xj.a$b r3 = (Xj.a.b) r3
            goto L37
        L36:
            r3 = r5
        L37:
            if (r3 == 0) goto L42
            Xj.a r4 = r3.f26479h
            boolean r4 = kotlin.jvm.internal.l.c(r4, r7)
            if (r4 == 0) goto L42
            goto L43
        L42:
            r3 = r5
        L43:
            if (r3 != 0) goto L46
            goto L75
        L46:
            Xj.a$c r4 = r3.f26474c
            Xj.a$c r6 = Xj.a.c.TERMINATED
            if (r4 != r6) goto L4d
            goto L75
        L4d:
            boolean r6 = r8.f26486b
            if (r6 != 0) goto L56
            Xj.a$c r6 = Xj.a.c.BLOCKING
            if (r4 != r6) goto L56
            goto L75
        L56:
            r4 = 1
            r3.f26478g = r4
            Xj.k r3 = r3.f26472a
            if (r10 == 0) goto L62
            Xj.g r8 = r3.a(r8)
            goto L75
        L62:
            r3.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = Xj.k.f26495b
            java.lang.Object r8 = r10.getAndSet(r3, r8)
            Xj.g r8 = (Xj.g) r8
            if (r8 != 0) goto L71
            r8 = r5
            goto L75
        L71:
            Xj.g r8 = r3.a(r8)
        L75:
            if (r8 == 0) goto L9e
            boolean r10 = r8.f26486b
            if (r10 == 0) goto L82
            Xj.d r10 = r7.f26468f
            boolean r8 = r10.a(r8)
            goto L88
        L82:
            Xj.d r10 = r7.f26467e
            boolean r8 = r10.a(r8)
        L88:
            if (r8 == 0) goto L8b
            goto L9e
        L8b:
            java.util.concurrent.RejectedExecutionException r8 = new java.util.concurrent.RejectedExecutionException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r7 = r7.f26466d
            java.lang.String r10 = " was terminated"
            java.lang.String r7 = J3.B.a(r9, r7, r10)
            r8.<init>(r7)
            throw r8
        L9e:
            if (r9 == 0) goto Lb2
            boolean r8 = r7.j()
            if (r8 == 0) goto La7
            goto Lc3
        La7:
            boolean r8 = r7.i(r1)
            if (r8 == 0) goto Lae
            goto Lc3
        Lae:
            r7.j()
            return
        Lb2:
            boolean r8 = r7.j()
            if (r8 == 0) goto Lb9
            goto Lc3
        Lb9:
            long r8 = r0.get(r7)
            boolean r8 = r7.i(r8)
            if (r8 == 0) goto Lc4
        Lc3:
            return
        Lc4:
            r7.j()
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = Xj.a.f26462k
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof Xj.a.b
            r3 = 0
            if (r1 == 0) goto L17
            Xj.a$b r0 = (Xj.a.b) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L23
            Xj.a r1 = r0.f26479h
            boolean r1 = kotlin.jvm.internal.l.c(r1, r8)
            if (r1 == 0) goto L23
            goto L24
        L23:
            r0 = r3
        L24:
            Uj.t<Xj.a$b> r1 = r8.f26469g
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = Xj.a.f26461j     // Catch: java.lang.Throwable -> Lc3
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc3
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L78
            r1 = r2
        L36:
            Uj.t<Xj.a$b> r5 = r8.f26469g
            java.lang.Object r5 = r5.b(r1)
            kotlin.jvm.internal.l.d(r5)
            Xj.a$b r5 = (Xj.a.b) r5
            if (r5 == r0) goto L73
        L43:
            java.lang.Thread$State r6 = r5.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L54
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L43
        L54:
            Xj.k r5 = r5.f26472a
            Xj.d r6 = r8.f26468f
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = Xj.k.f26495b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            Xj.g r7 = (Xj.g) r7
            if (r7 == 0) goto L68
            r6.a(r7)
        L68:
            Xj.g r7 = r5.b()
            if (r7 != 0) goto L6f
            goto L73
        L6f:
            r6.a(r7)
            goto L68
        L73:
            if (r1 == r4) goto L78
            int r1 = r1 + 1
            goto L36
        L78:
            Xj.d r1 = r8.f26468f
            r1.b()
            Xj.d r1 = r8.f26467e
            r1.b()
        L82:
            if (r0 == 0) goto L8a
            Xj.g r1 = r0.a(r2)
            if (r1 != 0) goto Lb2
        L8a:
            Xj.d r1 = r8.f26467e
            java.lang.Object r1 = r1.d()
            Xj.g r1 = (Xj.g) r1
            if (r1 != 0) goto Lb2
            Xj.d r1 = r8.f26468f
            java.lang.Object r1 = r1.d()
            Xj.g r1 = (Xj.g) r1
            if (r1 != 0) goto Lb2
            if (r0 == 0) goto La5
            Xj.a$c r1 = Xj.a.c.TERMINATED
            r0.h(r1)
        La5:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Xj.a.f26460h
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Xj.a.f26461j
            r0.set(r8, r1)
            return
        Lb2:
            r1.run()     // Catch: java.lang.Throwable -> Lb6
            goto L82
        Lb6:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L82
        Lc3:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r2) {
            r1 = this;
            r0 = 6
            c(r1, r2, r0)
            return
    }

    public final void h(Xj.a.b r8, int r9, int r10) {
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Xj.a.f26460h
            long r3 = r0.get(r7)
            r0 = 2097151(0x1fffff, double:1.0361303E-317)
            long r0 = r0 & r3
            int r0 = (int) r0
            r1 = 2097152(0x200000, double:1.036131E-317)
            long r1 = r1 + r3
            r5 = -2097152(0xffffffffffe00000, double:NaN)
            long r1 = r1 & r5
            if (r0 != r9) goto L35
            if (r10 != 0) goto L34
            java.lang.Object r0 = r8.c()
        L1b:
            Uj.y r5 = Xj.a.l
            if (r0 != r5) goto L21
            r0 = -1
            goto L35
        L21:
            if (r0 != 0) goto L25
            r0 = 0
            goto L35
        L25:
            Xj.a$b r0 = (Xj.a.b) r0
            int r5 = r0.b()
            if (r5 == 0) goto L2f
            r0 = r5
            goto L35
        L2f:
            java.lang.Object r0 = r0.c()
            goto L1b
        L34:
            r0 = r10
        L35:
            if (r0 < 0) goto L0
            long r5 = (long) r0
            long r5 = r5 | r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = Xj.a.f26460h
            r2 = r7
            boolean r7 = r1.compareAndSet(r2, r3, r5)
            if (r7 == 0) goto L43
            return
        L43:
            r7 = r2
            goto L0
    }

    public final boolean i(long r4) {
            r3 = this;
            r0 = 2097151(0x1fffff, double:1.0361303E-317)
            long r0 = r0 & r4
            int r0 = (int) r0
            r1 = 4398044413952(0x3ffffe00000, double:2.1729226538177E-311)
            long r4 = r4 & r1
            r1 = 21
            long r4 = r4 >> r1
            int r4 = (int) r4
            int r0 = r0 - r4
            r4 = 0
            if (r0 >= 0) goto L14
            r0 = r4
        L14:
            int r5 = r3.f26463a
            if (r0 >= r5) goto L27
            int r0 = r3.a()
            r1 = 1
            if (r0 != r1) goto L24
            if (r5 <= r1) goto L24
            r3.a()
        L24:
            if (r0 <= 0) goto L27
            return r1
        L27:
            return r4
    }

    public final boolean j() {
            r13 = this;
        L0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = Xj.a.f26460h
            long r2 = r0.get(r13)
            r4 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r2
            int r1 = (int) r4
            Uj.t<Xj.a$b> r4 = r13.f26469g
            java.lang.Object r1 = r4.b(r1)
            r6 = r1
            Xj.a$b r6 = (Xj.a.b) r6
            r7 = 0
            r8 = -1
            if (r6 != 0) goto L1b
            r6 = 0
            r0 = r13
            goto L48
        L1b:
            r4 = 2097152(0x200000, double:1.036131E-317)
            long r4 = r4 + r2
            r9 = -2097152(0xffffffffffe00000, double:NaN)
            long r4 = r4 & r9
            java.lang.Object r1 = r6.c()
        L27:
            Uj.y r9 = Xj.a.l
            if (r1 != r9) goto L2d
            r10 = r8
            goto L39
        L2d:
            if (r1 != 0) goto L31
            r10 = r7
            goto L39
        L31:
            Xj.a$b r1 = (Xj.a.b) r1
            int r10 = r1.b()
            if (r10 == 0) goto L5a
        L39:
            if (r10 < 0) goto L0
            long r10 = (long) r10
            long r4 = r4 | r10
            r1 = r13
            boolean r13 = r0.compareAndSet(r1, r2, r4)
            r0 = r1
            if (r13 == 0) goto L58
            r6.g(r9)
        L48:
            if (r6 != 0) goto L4b
            return r7
        L4b:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r13 = Xj.a.b.f26471j
            boolean r13 = r13.compareAndSet(r6, r8, r7)
            if (r13 == 0) goto L58
            java.util.concurrent.locks.LockSupport.unpark(r6)
            r13 = 1
            return r13
        L58:
            r13 = r0
            goto L0
        L5a:
            r12 = r0
            r0 = r13
            r13 = r12
            java.lang.Object r1 = r1.c()
            r12 = r0
            r0 = r13
            r13 = r12
            goto L27
    }

    public final java.lang.String toString() {
            r14 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            Uj.t<Xj.a$b> r1 = r14.f26469g
            int r2 = r1.a()
            r3 = 0
            r4 = 1
            r5 = r3
            r6 = r5
            r7 = r6
            r8 = r7
            r9 = r4
        L12:
            if (r9 >= r2) goto Lb5
            java.lang.Object r10 = r1.b(r9)
            Xj.a$b r10 = (Xj.a.b) r10
            if (r10 != 0) goto L1e
            goto Lb1
        L1e:
            Xj.k r11 = r10.f26472a
            r11.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = Xj.k.f26495b
            java.lang.Object r12 = r12.get(r11)
            if (r12 == 0) goto L3a
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r12 = Xj.k.f26496c
            int r12 = r12.get(r11)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r13 = Xj.k.f26497d
            int r11 = r13.get(r11)
            int r12 = r12 - r11
            int r12 = r12 + r4
            goto L47
        L3a:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r12 = Xj.k.f26496c
            int r12 = r12.get(r11)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r13 = Xj.k.f26497d
            int r11 = r13.get(r11)
            int r12 = r12 - r11
        L47:
            Xj.a$c r10 = r10.f26474c
            int[] r11 = Xj.a.C0284a.f26470a
            int r10 = r10.ordinal()
            r10 = r11[r10]
            if (r10 == r4) goto Laf
            r11 = 2
            if (r10 == r11) goto L98
            r11 = 3
            if (r10 == r11) goto L81
            r11 = 4
            if (r10 == r11) goto L68
            r11 = 5
            if (r10 != r11) goto L62
            int r8 = r8 + 1
            goto Lb1
        L62:
            ai.n r14 = new ai.n
            r14.<init>()
            throw r14
        L68:
            int r7 = r7 + 1
            if (r12 <= 0) goto Lb1
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r12)
            r11 = 100
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r0.add(r10)
            goto Lb1
        L81:
            int r3 = r3 + 1
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r12)
            r11 = 99
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r0.add(r10)
            goto Lb1
        L98:
            int r5 = r5 + 1
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r12)
            r11 = 98
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r0.add(r10)
            goto Lb1
        Laf:
            int r6 = r6 + 1
        Lb1:
            int r9 = r9 + 1
            goto L12
        Lb5:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = Xj.a.f26461j
            long r1 = r1.get(r14)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r9 = r14.f26466d
            r4.append(r9)
            r9 = 64
            r4.append(r9)
            java.lang.String r9 = Nj.K.e(r14)
            r4.append(r9)
            java.lang.String r9 = "[Pool Size {core = "
            r4.append(r9)
            int r9 = r14.f26463a
            r4.append(r9)
            java.lang.String r10 = ", max = "
            r4.append(r10)
            int r10 = r14.f26464b
            java.lang.String r11 = "}, Worker States {CPU = "
            java.lang.String r12 = ", blocking = "
            I3.C1283d.f(r4, r10, r11, r3, r12)
            java.lang.String r3 = ", parked = "
            java.lang.String r10 = ", dormant = "
            I3.C1283d.f(r4, r5, r3, r6, r10)
            java.lang.String r3 = ", terminated = "
            java.lang.String r5 = "}, running workers queues = "
            I3.C1283d.f(r4, r7, r3, r8, r5)
            r4.append(r0)
            java.lang.String r0 = ", global CPU queue size = "
            r4.append(r0)
            Xj.d r0 = r14.f26467e
            int r0 = r0.c()
            r4.append(r0)
            java.lang.String r0 = ", global blocking queue size = "
            r4.append(r0)
            Xj.d r14 = r14.f26468f
            int r14 = r14.c()
            r4.append(r14)
            java.lang.String r14 = ", Control State {created workers= "
            r4.append(r14)
            r5 = 2097151(0x1fffff, double:1.0361303E-317)
            long r5 = r5 & r1
            int r14 = (int) r5
            r4.append(r14)
            java.lang.String r14 = ", blocking tasks = "
            r4.append(r14)
            r5 = 4398044413952(0x3ffffe00000, double:2.1729226538177E-311)
            long r5 = r5 & r1
            r14 = 21
            long r5 = r5 >> r14
            int r14 = (int) r5
            r4.append(r14)
            java.lang.String r14 = ", CPUs acquired = "
            r4.append(r14)
            r5 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r0 = r1 & r5
            r14 = 42
            long r0 = r0 >> r14
            int r14 = (int) r0
            int r9 = r9 - r14
            r4.append(r9)
            java.lang.String r14 = "}]"
            r4.append(r14)
            java.lang.String r14 = r4.toString()
            return r14
    }
}
