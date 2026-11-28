package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends p522zh.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Oh.i f15139d = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.util.concurrent.ScheduledExecutorService> f15140c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends zh.l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.ScheduledExecutorService f15141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ah.a f15142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f15143c;

        public a(java.util.concurrent.ScheduledExecutorService r1) {
                r0 = this;
                r0.<init>()
                r0.f15141a = r1
                Ah.a r1 = new Ah.a
                r1.<init>()
                r0.f15142b = r1
                return
        }

        @Override // zh.l.b
        public final Ah.b c(java.lang.Runnable r4, long r5, java.util.concurrent.TimeUnit r7) {
                r3 = this;
                boolean r0 = r3.f15143c
                if (r0 == 0) goto L7
                Eh.c r3 = Eh.c.INSTANCE
                return r3
            L7:
                Oh.l r0 = new Oh.l
                Ah.a r1 = r3.f15142b
                r2 = 1
                r0.<init>(r4, r1, r2)
                Ah.a r4 = r3.f15142b
                r4.c(r0)
                r1 = 0
                int r4 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r4 > 0) goto L23
                java.util.concurrent.ScheduledExecutorService r4 = r3.f15141a     // Catch: java.util.concurrent.RejectedExecutionException -> L21
                java.util.concurrent.Future r4 = r4.submit(r0)     // Catch: java.util.concurrent.RejectedExecutionException -> L21
                goto L29
            L21:
                r4 = move-exception
                goto L2d
            L23:
                java.util.concurrent.ScheduledExecutorService r4 = r3.f15141a     // Catch: java.util.concurrent.RejectedExecutionException -> L21
                java.util.concurrent.ScheduledFuture r4 = r4.schedule(r0, r5, r7)     // Catch: java.util.concurrent.RejectedExecutionException -> L21
            L29:
                r0.a(r4)     // Catch: java.util.concurrent.RejectedExecutionException -> L21
                return r0
            L2d:
                r3.dispose()
                Vh.a.a(r4)
                Eh.c r3 = Eh.c.INSTANCE
                return r3
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                boolean r0 = r1.f15143c
                if (r0 != 0) goto Lc
                r0 = 1
                r1.f15143c = r0
                Ah.a r1 = r1.f15142b
                r1.dispose()
            Lc:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f15143c
                return r0
        }
    }

    static {
            r0 = 0
            java.util.concurrent.ScheduledExecutorService r0 = java.util.concurrent.Executors.newScheduledThreadPool(r0)
            r0.shutdown()
            java.lang.String r0 = "rx3.single-priority"
            r1 = 5
            java.lang.Integer r0 = java.lang.Integer.getInteger(r0, r1)
            int r0 = r0.intValue()
            r1 = 10
            int r0 = java.lang.Math.min(r1, r0)
            r1 = 1
            int r0 = java.lang.Math.max(r1, r0)
            Oh.i r2 = new Oh.i
            java.lang.String r3 = "RxSingleScheduler"
            r2.<init>(r3, r0, r1)
            Oh.o.f15139d = r2
            return
    }

    public o() {
            r3 = this;
            r3.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r3.f15140c = r0
            boolean r3 = Oh.n.f15138a
            java.util.concurrent.ScheduledThreadPoolExecutor r3 = new java.util.concurrent.ScheduledThreadPoolExecutor
            r1 = 1
            Oh.i r2 = Oh.o.f15139d
            r3.<init>(r1, r2)
            boolean r1 = Oh.n.f15138a
            r3.setRemoveOnCancelPolicy(r1)
            r0.lazySet(r3)
            return
    }

    @Override // p522zh.l
    public final zh.l.b b() {
            r1 = this;
            Oh.o$a r0 = new Oh.o$a
            java.util.concurrent.atomic.AtomicReference<java.util.concurrent.ScheduledExecutorService> r1 = r1.f15140c
            java.lang.Object r1 = r1.get()
            java.util.concurrent.ScheduledExecutorService r1 = (java.util.concurrent.ScheduledExecutorService) r1
            r0.<init>(r1)
            return r0
    }

    @Override // p522zh.l
    public final Ah.b d(java.lang.Runnable r4, long r5, java.util.concurrent.TimeUnit r7) {
            r3 = this;
            Oh.k r0 = new Oh.k
            r1 = 1
            r0.<init>(r4, r1)
            r1 = 0
            int r4 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            java.util.concurrent.atomic.AtomicReference<java.util.concurrent.ScheduledExecutorService> r3 = r3.f15140c
            if (r4 > 0) goto L19
            java.lang.Object r3 = r3.get()     // Catch: java.util.concurrent.RejectedExecutionException -> L27
            java.util.concurrent.ScheduledExecutorService r3 = (java.util.concurrent.ScheduledExecutorService) r3     // Catch: java.util.concurrent.RejectedExecutionException -> L27
            java.util.concurrent.Future r3 = r3.submit(r0)     // Catch: java.util.concurrent.RejectedExecutionException -> L27
            goto L23
        L19:
            java.lang.Object r3 = r3.get()     // Catch: java.util.concurrent.RejectedExecutionException -> L27
            java.util.concurrent.ScheduledExecutorService r3 = (java.util.concurrent.ScheduledExecutorService) r3     // Catch: java.util.concurrent.RejectedExecutionException -> L27
            java.util.concurrent.ScheduledFuture r3 = r3.schedule(r0, r5, r7)     // Catch: java.util.concurrent.RejectedExecutionException -> L27
        L23:
            r0.a(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> L27
            return r0
        L27:
            r3 = move-exception
            Vh.a.a(r3)
            Eh.c r3 = Eh.c.INSTANCE
            return r3
    }
}
