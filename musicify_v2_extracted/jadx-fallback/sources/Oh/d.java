package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p522zh.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.Executor f15085c;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Oh.d.b f15086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Oh.d f15087b;

        public a(Oh.d r1, Oh.d.b r2) {
                r0 = this;
                r0.<init>()
                r0.f15087b = r1
                r0.f15086a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                Oh.d$b r0 = r2.f15086a
                Eh.e r1 = r0.f15089b
                Oh.d r2 = r2.f15087b
                Ah.b r2 = r2.c(r0)
                r1.getClass()
                Eh.b.n(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends java.util.concurrent.atomic.AtomicReference<java.lang.Runnable> implements java.lang.Runnable, Ah.b {
        private static final long serialVersionUID = -4101336210206799084L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Eh.e f15088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Eh.e f15089b;

        public b(java.lang.Runnable r1) {
                r0 = this;
                r0.<init>(r1)
                Eh.e r1 = new Eh.e
                r1.<init>()
                r0.f15088a = r1
                Eh.e r1 = new Eh.e
                r1.<init>()
                r0.f15089b = r1
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                r0 = 0
                java.lang.Object r0 = r1.getAndSet(r0)
                if (r0 == 0) goto L17
                Eh.e r0 = r1.f15088a
                r0.getClass()
                Eh.b.a(r0)
                Eh.e r1 = r1.f15089b
                r1.getClass()
                Eh.b.a(r1)
            L17:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                java.lang.Object r0 = r0.get()
                if (r0 != 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                Eh.e r0 = r4.f15089b
                Eh.e r1 = r4.f15088a
                java.lang.Object r2 = r4.get()
                java.lang.Runnable r2 = (java.lang.Runnable) r2
                if (r2 == 0) goto L30
                r3 = 0
                r2.run()     // Catch: java.lang.Throwable -> L1c
                r4.lazySet(r3)     // Catch: java.lang.Throwable -> L2b
                Eh.b r4 = Eh.b.DISPOSED     // Catch: java.lang.Throwable -> L2b
                r1.lazySet(r4)     // Catch: java.lang.Throwable -> L2b
                r0.lazySet(r4)     // Catch: java.lang.Throwable -> L2b
                return
            L1c:
                r2 = move-exception
                r4.lazySet(r3)     // Catch: java.lang.Throwable -> L2b
                Eh.b r4 = Eh.b.DISPOSED     // Catch: java.lang.Throwable -> L2b
                r1.lazySet(r4)     // Catch: java.lang.Throwable -> L2b
                Eh.b r4 = Eh.b.DISPOSED     // Catch: java.lang.Throwable -> L2b
                r0.lazySet(r4)     // Catch: java.lang.Throwable -> L2b
                throw r2     // Catch: java.lang.Throwable -> L2b
            L2b:
                r4 = move-exception
                Vh.a.a(r4)
                throw r4
            L30:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends zh.l.b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.Executor f15090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Nh.a<java.lang.Runnable> f15091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f15092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicInteger f15093d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Ah.a f15094e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends java.util.concurrent.atomic.AtomicBoolean implements java.lang.Runnable, Ah.b {
            private static final long serialVersionUID = -2421395018820541164L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.Runnable f15095a;

            public a(java.lang.Runnable r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f15095a = r1
                    return
            }

            @Override // Ah.b
            public final void dispose() {
                    r1 = this;
                    r0 = 1
                    r1.lazySet(r0)
                    return
            }

            @Override // Ah.b
            public final boolean e() {
                    r0 = this;
                    boolean r0 = r0.get()
                    return r0
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r2 = this;
                    boolean r0 = r2.get()
                    if (r0 == 0) goto L7
                    return
                L7:
                    r0 = 1
                    java.lang.Runnable r1 = r2.f15095a     // Catch: java.lang.Throwable -> L11
                    r1.run()     // Catch: java.lang.Throwable -> L11
                    r2.lazySet(r0)
                    return
                L11:
                    r1 = move-exception
                    Vh.a.a(r1)     // Catch: java.lang.Throwable -> L16
                    throw r1     // Catch: java.lang.Throwable -> L16
                L16:
                    r1 = move-exception
                    r2.lazySet(r0)
                    throw r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public final class b implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Eh.e f15096a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.Runnable f15097b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Oh.d.c f15098c;

            public b(Oh.d.c r1, Eh.e r2, java.lang.Runnable r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f15098c = r1
                    r0.f15096a = r2
                    r0.f15097b = r3
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r2 = this;
                    Oh.d$c r0 = r2.f15098c
                    java.lang.Runnable r1 = r2.f15097b
                    Ah.b r0 = r0.b(r1)
                    Eh.e r2 = r2.f15096a
                    r2.getClass()
                    Eh.b.n(r2, r0)
                    return
            }
        }

        public c(java.util.concurrent.Executor r2) {
                r1 = this;
                r1.<init>()
                java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
                r0.<init>()
                r1.f15093d = r0
                Ah.a r0 = new Ah.a
                r0.<init>()
                r1.f15094e = r0
                r1.f15090a = r2
                Nh.a r2 = new Nh.a
                r2.<init>()
                r1.f15091b = r2
                return
        }

        @Override // zh.l.b
        public final Ah.b b(java.lang.Runnable r2) {
                r1 = this;
                boolean r0 = r1.f15092c
                if (r0 == 0) goto L7
                Eh.c r1 = Eh.c.INSTANCE
                return r1
            L7:
                Oh.d$c$a r0 = new Oh.d$c$a
                r0.<init>(r2)
                Nh.a<java.lang.Runnable> r2 = r1.f15091b
                r2.offer(r0)
                java.util.concurrent.atomic.AtomicInteger r2 = r1.f15093d
                int r2 = r2.getAndIncrement()
                if (r2 != 0) goto L2e
                java.util.concurrent.Executor r2 = r1.f15090a     // Catch: java.util.concurrent.RejectedExecutionException -> L1f
                r2.execute(r1)     // Catch: java.util.concurrent.RejectedExecutionException -> L1f
                return r0
            L1f:
                r2 = move-exception
                r0 = 1
                r1.f15092c = r0
                Nh.a<java.lang.Runnable> r1 = r1.f15091b
                r1.clear()
                Vh.a.a(r2)
                Eh.c r1 = Eh.c.INSTANCE
                return r1
            L2e:
                return r0
        }

        @Override // zh.l.b
        public final Ah.b c(java.lang.Runnable r6, long r7, java.util.concurrent.TimeUnit r9) {
                r5 = this;
                r0 = 0
                int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
                if (r0 > 0) goto Lb
                Ah.b r5 = r5.b(r6)
                return r5
            Lb:
                boolean r0 = r5.f15092c
                if (r0 == 0) goto L12
                Eh.c r5 = Eh.c.INSTANCE
                return r5
            L12:
                Eh.e r0 = new Eh.e
                r0.<init>()
                Eh.e r1 = new Eh.e
                r1.<init>(r0)
                Oh.l r2 = new Oh.l
                Oh.d$c$b r3 = new Oh.d$c$b
                r3.<init>(r5, r1, r6)
                Ah.a r6 = r5.f15094e
                r4 = 0
                r2.<init>(r3, r6, r4)
                Ah.a r6 = r5.f15094e
                r6.c(r2)
                java.util.concurrent.Executor r6 = r5.f15090a
                boolean r3 = r6 instanceof java.util.concurrent.ScheduledExecutorService
                if (r3 == 0) goto L48
                java.util.concurrent.ScheduledExecutorService r6 = (java.util.concurrent.ScheduledExecutorService) r6     // Catch: java.util.concurrent.RejectedExecutionException -> L3e
                java.util.concurrent.ScheduledFuture r6 = r6.schedule(r2, r7, r9)     // Catch: java.util.concurrent.RejectedExecutionException -> L3e
                r2.a(r6)     // Catch: java.util.concurrent.RejectedExecutionException -> L3e
                goto L56
            L3e:
                r6 = move-exception
                r7 = 1
                r5.f15092c = r7
                Vh.a.a(r6)
                Eh.c r5 = Eh.c.INSTANCE
                return r5
            L48:
                Oh.o r5 = Oh.d.C0158d.f15099a
                Ah.b r5 = r5.d(r2, r7, r9)
                Oh.c r6 = new Oh.c
                r6.<init>(r5)
                r2.a(r6)
            L56:
                Eh.b.n(r0, r2)
                return r1
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                boolean r0 = r1.f15092c
                if (r0 != 0) goto L19
                r0 = 1
                r1.f15092c = r0
                Ah.a r0 = r1.f15094e
                r0.dispose()
                java.util.concurrent.atomic.AtomicInteger r0 = r1.f15093d
                int r0 = r0.getAndIncrement()
                if (r0 != 0) goto L19
                Nh.a<java.lang.Runnable> r1 = r1.f15091b
                r1.clear()
            L19:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f15092c
                return r0
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                Nh.a<java.lang.Runnable> r0 = r3.f15091b
                r1 = 1
            L3:
                boolean r2 = r3.f15092c
                if (r2 == 0) goto Lb
                r0.clear()
                return
            Lb:
                java.lang.Object r2 = r0.poll()
                java.lang.Runnable r2 = (java.lang.Runnable) r2
                if (r2 != 0) goto L25
                boolean r2 = r3.f15092c
                if (r2 == 0) goto L1b
                r0.clear()
                return
            L1b:
                java.util.concurrent.atomic.AtomicInteger r2 = r3.f15093d
                int r1 = -r1
                int r1 = r2.addAndGet(r1)
                if (r1 != 0) goto L3
                return
            L25:
                r2.run()
                boolean r2 = r3.f15092c
                if (r2 == 0) goto Lb
                r0.clear()
                return
        }
    }

    /* JADX INFO: renamed from: Oh.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0158d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Oh.o f15099a = null;

        static {
                Oh.o r0 = Wh.a.f25060a
                Oh.d.C0158d.f15099a = r0
                return
        }
    }

    public d(java.util.concurrent.Executor r1) {
            r0 = this;
            r0.<init>()
            r0.f15085c = r1
            return
    }

    @Override // p522zh.l
    public final zh.l.b b() {
            r1 = this;
            Oh.d$c r0 = new Oh.d$c
            java.util.concurrent.Executor r1 = r1.f15085c
            r0.<init>(r1)
            return r0
    }

    @Override // p522zh.l
    public final Ah.b c(java.lang.Runnable r3) {
            r2 = this;
            java.util.concurrent.Executor r2 = r2.f15085c
            boolean r0 = r2 instanceof java.util.concurrent.ExecutorService     // Catch: java.util.concurrent.RejectedExecutionException -> L1f
            if (r0 == 0) goto L16
            Oh.k r0 = new Oh.k     // Catch: java.util.concurrent.RejectedExecutionException -> L1f
            r1 = 0
            r0.<init>(r3, r1)     // Catch: java.util.concurrent.RejectedExecutionException -> L1f
            java.util.concurrent.ExecutorService r2 = (java.util.concurrent.ExecutorService) r2     // Catch: java.util.concurrent.RejectedExecutionException -> L1f
            java.util.concurrent.Future r2 = r2.submit(r0)     // Catch: java.util.concurrent.RejectedExecutionException -> L1f
            r0.a(r2)     // Catch: java.util.concurrent.RejectedExecutionException -> L1f
            return r0
        L16:
            Oh.d$c$a r0 = new Oh.d$c$a     // Catch: java.util.concurrent.RejectedExecutionException -> L1f
            r0.<init>(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> L1f
            r2.execute(r0)     // Catch: java.util.concurrent.RejectedExecutionException -> L1f
            return r0
        L1f:
            r2 = move-exception
            Vh.a.a(r2)
            Eh.c r2 = Eh.c.INSTANCE
            return r2
    }

    @Override // p522zh.l
    public final Ah.b d(java.lang.Runnable r3, long r4, java.util.concurrent.TimeUnit r6) {
            r2 = this;
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.NANOSECONDS
            java.util.concurrent.Executor r5 = r2.f15085c
            boolean r6 = r5 instanceof java.util.concurrent.ScheduledExecutorService
            r0 = 0
            if (r6 == 0) goto L21
            Oh.k r2 = new Oh.k     // Catch: java.util.concurrent.RejectedExecutionException -> L1a
            r6 = 0
            r2.<init>(r3, r6)     // Catch: java.util.concurrent.RejectedExecutionException -> L1a
            java.util.concurrent.ScheduledExecutorService r5 = (java.util.concurrent.ScheduledExecutorService) r5     // Catch: java.util.concurrent.RejectedExecutionException -> L1a
            java.util.concurrent.ScheduledFuture r3 = r5.schedule(r2, r0, r4)     // Catch: java.util.concurrent.RejectedExecutionException -> L1a
            r2.a(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> L1a
            return r2
        L1a:
            r2 = move-exception
            Vh.a.a(r2)
            Eh.c r2 = Eh.c.INSTANCE
            return r2
        L21:
            Oh.d$b r5 = new Oh.d$b
            r5.<init>(r3)
            Oh.o r3 = Oh.d.C0158d.f15099a
            Oh.d$a r6 = new Oh.d$a
            r6.<init>(r2, r5)
            Ah.b r2 = r3.d(r6, r0, r4)
            Eh.e r3 = r5.f15088a
            r3.getClass()
            Eh.b.n(r3, r2)
            return r5
    }
}
