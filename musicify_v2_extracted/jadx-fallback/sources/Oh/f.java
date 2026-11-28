package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends p522zh.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Oh.i f15106d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Oh.i f15107e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f15108f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.concurrent.TimeUnit f15109g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Oh.f.c f15110h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f15111i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Oh.f.a f15112j = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Oh.f.a> f15113c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f15114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.ConcurrentLinkedQueue<Oh.f.c> f15115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ah.a f15116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.concurrent.ScheduledExecutorService f15117d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.concurrent.ScheduledFuture f15118e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Oh.i f15119f;

        public a(long r8, java.util.concurrent.TimeUnit r10, Oh.i r11) {
                r7 = this;
                r7.<init>()
                if (r10 == 0) goto Lb
                long r8 = r10.toNanos(r8)
            L9:
                r2 = r8
                goto Le
            Lb:
                r8 = 0
                goto L9
            Le:
                r7.f15114a = r2
                java.util.concurrent.ConcurrentLinkedQueue r8 = new java.util.concurrent.ConcurrentLinkedQueue
                r8.<init>()
                r7.f15115b = r8
                Ah.a r8 = new Ah.a
                r8.<init>()
                r7.f15116c = r8
                r7.f15119f = r11
                if (r10 == 0) goto L32
                r8 = 1
                Oh.i r9 = Oh.f.f15107e
                java.util.concurrent.ScheduledExecutorService r0 = java.util.concurrent.Executors.newScheduledThreadPool(r8, r9)
                java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.NANOSECONDS
                r4 = r2
                r1 = r7
                java.util.concurrent.ScheduledFuture r7 = r0.scheduleWithFixedDelay(r1, r2, r4, r6)
                goto L35
            L32:
                r1 = r7
                r0 = 0
                r7 = r0
            L35:
                r1.f15117d = r0
                r1.f15118e = r7
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r7 = this;
                java.util.concurrent.ConcurrentLinkedQueue<Oh.f$c> r0 = r7.f15115b
                boolean r1 = r0.isEmpty()
                if (r1 != 0) goto L2e
                long r1 = java.lang.System.nanoTime()
                java.util.Iterator r3 = r0.iterator()
            L10:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L2e
                java.lang.Object r4 = r3.next()
                Oh.f$c r4 = (Oh.f.c) r4
                long r5 = r4.f15124c
                int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r5 > 0) goto L2e
                boolean r5 = r0.remove(r4)
                if (r5 == 0) goto L10
                Ah.a r5 = r7.f15116c
                r5.a(r4)
                goto L10
            L2e:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends zh.l.b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ah.a f15120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Oh.f.a f15121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Oh.f.c f15122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicBoolean f15123d;

        public b(Oh.f.a r3) {
                r2 = this;
                r2.<init>()
                java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
                r0.<init>()
                r2.f15123d = r0
                r2.f15121b = r3
                Ah.a r0 = new Ah.a
                r0.<init>()
                r2.f15120a = r0
                Ah.a r0 = r3.f15116c
                boolean r0 = r0.f492b
                if (r0 == 0) goto L1c
                Oh.f$c r3 = Oh.f.f15110h
                goto L3d
            L1c:
                java.util.concurrent.ConcurrentLinkedQueue<Oh.f$c> r0 = r3.f15115b
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L30
                java.util.concurrent.ConcurrentLinkedQueue<Oh.f$c> r0 = r3.f15115b
                java.lang.Object r0 = r0.poll()
                Oh.f$c r0 = (Oh.f.c) r0
                if (r0 == 0) goto L1c
            L2e:
                r3 = r0
                goto L3d
            L30:
                Oh.f$c r0 = new Oh.f$c
                Oh.i r1 = r3.f15119f
                r0.<init>(r1)
                Ah.a r3 = r3.f15116c
                r3.c(r0)
                goto L2e
            L3d:
                r2.f15122c = r3
                return
        }

        @Override // zh.l.b
        public final Ah.b c(java.lang.Runnable r7, long r8, java.util.concurrent.TimeUnit r10) {
                r6 = this;
                Ah.a r0 = r6.f15120a
                boolean r0 = r0.f492b
                if (r0 == 0) goto L9
                Eh.c r6 = Eh.c.INSTANCE
                return r6
            L9:
                Oh.f$c r0 = r6.f15122c
                Ah.a r5 = r6.f15120a
                r1 = r7
                r2 = r8
                r4 = r10
                Oh.l r6 = r0.f(r1, r2, r4, r5)
                return r6
        }

        @Override // Ah.b
        public final void dispose() {
                r7 = this;
                java.util.concurrent.atomic.AtomicBoolean r0 = r7.f15123d
                r1 = 0
                r2 = 1
                boolean r0 = r0.compareAndSet(r1, r2)
                if (r0 == 0) goto L35
                Ah.a r0 = r7.f15120a
                r0.dispose()
                boolean r0 = Oh.f.f15111i
                if (r0 == 0) goto L1f
                java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.NANOSECONDS
                Oh.f$c r1 = r7.f15122c
                r3 = 0
                r6 = 0
                r2 = r7
                r1.f(r2, r3, r5, r6)
                return
            L1f:
                r2 = r7
                Oh.f$a r7 = r2.f15121b
                r7.getClass()
                long r0 = java.lang.System.nanoTime()
                long r3 = r7.f15114a
                long r0 = r0 + r3
                Oh.f$c r2 = r2.f15122c
                r2.f15124c = r0
                java.util.concurrent.ConcurrentLinkedQueue<Oh.f$c> r7 = r7.f15115b
                r7.offer(r2)
            L35:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.f15123d
                boolean r0 = r0.get()
                return r0
        }

        @Override // java.lang.Runnable
        public final void run() {
                r5 = this;
                Oh.f$a r0 = r5.f15121b
                r0.getClass()
                long r1 = java.lang.System.nanoTime()
                long r3 = r0.f15114a
                long r1 = r1 + r3
                Oh.f$c r5 = r5.f15122c
                r5.f15124c = r1
                java.util.concurrent.ConcurrentLinkedQueue<Oh.f$c> r0 = r0.f15115b
                r0.offer(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Oh.h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f15124c;

        public c(Oh.i r3) {
                r2 = this;
                r2.<init>(r3)
                r0 = 0
                r2.f15124c = r0
                return
        }
    }

    static {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            Oh.f.f15109g = r0
            java.lang.String r0 = "rx3.io-keep-alive-time"
            r1 = 60
            java.lang.Long r0 = java.lang.Long.getLong(r0, r1)
            long r0 = r0.longValue()
            Oh.f.f15108f = r0
            Oh.f$c r0 = new Oh.f$c
            Oh.i r1 = new Oh.i
            java.lang.String r2 = "RxCachedThreadSchedulerShutdown"
            r1.<init>(r2)
            r0.<init>(r1)
            Oh.f.f15110h = r0
            r0.dispose()
            java.lang.String r0 = "rx3.io-priority"
            r1 = 5
            java.lang.Integer r0 = java.lang.Integer.getInteger(r0, r1)
            int r0 = r0.intValue()
            r1 = 10
            int r0 = java.lang.Math.min(r1, r0)
            r1 = 1
            int r0 = java.lang.Math.max(r1, r0)
            Oh.i r2 = new Oh.i
            java.lang.String r3 = "RxCachedThreadScheduler"
            r4 = 0
            r2.<init>(r3, r0, r4)
            Oh.f.f15106d = r2
            Oh.i r3 = new Oh.i
            java.lang.String r5 = "RxCachedWorkerPoolEvictor"
            r3.<init>(r5, r0, r4)
            Oh.f.f15107e = r3
            java.lang.String r0 = "rx3.io-scheduled-release"
            boolean r0 = java.lang.Boolean.getBoolean(r0)
            Oh.f.f15111i = r0
            Oh.f$a r0 = new Oh.f$a
            r3 = 0
            r5 = 0
            r0.<init>(r3, r5, r2)
            Oh.f.f15112j = r0
            Ah.a r2 = r0.f15116c
            r2.dispose()
            java.util.concurrent.ScheduledFuture r2 = r0.f15118e
            if (r2 == 0) goto L6a
            r2.cancel(r1)
        L6a:
            java.util.concurrent.ScheduledExecutorService r0 = r0.f15117d
            if (r0 == 0) goto L71
            r0.shutdownNow()
        L71:
            return
    }

    public f() {
            r6 = this;
            r6.<init>()
            Oh.i r0 = Oh.f.f15106d
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            Oh.f$a r2 = Oh.f.f15112j
            r1.<init>(r2)
            r6.f15113c = r1
            Oh.f$a r1 = new Oh.f$a
            java.util.concurrent.TimeUnit r3 = Oh.f.f15109g
            long r4 = Oh.f.f15108f
            r1.<init>(r4, r3, r0)
        L17:
            java.util.concurrent.atomic.AtomicReference<Oh.f$a> r0 = r6.f15113c
            boolean r3 = r0.compareAndSet(r2, r1)
            if (r3 == 0) goto L20
            goto L3a
        L20:
            java.lang.Object r0 = r0.get()
            if (r0 == r2) goto L17
            Ah.a r6 = r1.f15116c
            r6.dispose()
            java.util.concurrent.ScheduledFuture r6 = r1.f15118e
            if (r6 == 0) goto L33
            r0 = 1
            r6.cancel(r0)
        L33:
            java.util.concurrent.ScheduledExecutorService r6 = r1.f15117d
            if (r6 == 0) goto L3a
            r6.shutdownNow()
        L3a:
            return
    }

    @Override // p522zh.l
    public final zh.l.b b() {
            r1 = this;
            Oh.f$b r0 = new Oh.f$b
            java.util.concurrent.atomic.AtomicReference<Oh.f$a> r1 = r1.f15113c
            java.lang.Object r1 = r1.get()
            Oh.f$a r1 = (Oh.f.a) r1
            r0.<init>(r1)
            return r0
    }
}
