package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p522zh.l implements Oh.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Oh.b.C0157b f15071d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Oh.i f15072e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f15073f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Oh.b.c f15074g = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<Oh.b.C0157b> f15075c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends zh.l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Eh.d f15076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ah.a f15077b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Eh.d f15078c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Oh.b.c f15079d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f15080e;

        public a(Oh.b.c r3) {
                r2 = this;
                r2.<init>()
                r2.f15079d = r3
                Eh.d r3 = new Eh.d
                r3.<init>()
                r2.f15076a = r3
                Ah.a r0 = new Ah.a
                r0.<init>()
                r2.f15077b = r0
                Eh.d r1 = new Eh.d
                r1.<init>()
                r2.f15078c = r1
                r1.c(r3)
                r1.c(r0)
                return
        }

        @Override // zh.l.b
        public final Ah.b b(java.lang.Runnable r7) {
                r6 = this;
                boolean r0 = r6.f15080e
                if (r0 == 0) goto L7
                Eh.c r6 = Eh.c.INSTANCE
                return r6
            L7:
                Oh.b$c r0 = r6.f15079d
                java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
                Eh.d r5 = r6.f15076a
                r2 = 0
                r1 = r7
                Oh.l r6 = r0.f(r1, r2, r4, r5)
                return r6
        }

        @Override // zh.l.b
        public final Ah.b c(java.lang.Runnable r7, long r8, java.util.concurrent.TimeUnit r10) {
                r6 = this;
                boolean r0 = r6.f15080e
                if (r0 == 0) goto L7
                Eh.c r6 = Eh.c.INSTANCE
                return r6
            L7:
                Oh.b$c r0 = r6.f15079d
                Ah.a r5 = r6.f15077b
                r1 = r7
                r2 = r8
                r4 = r10
                Oh.l r6 = r0.f(r1, r2, r4, r5)
                return r6
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                boolean r0 = r1.f15080e
                if (r0 != 0) goto Lc
                r0 = 1
                r1.f15080e = r0
                Eh.d r1 = r1.f15078c
                r1.dispose()
            Lc:
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f15080e
                return r0
        }
    }

    /* JADX INFO: renamed from: Oh.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0157b implements Oh.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f15081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Oh.b.c[] f15082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f15083c;

        public C0157b(int r4, Oh.i r5) {
                r3 = this;
                r3.<init>()
                r3.f15081a = r4
                Oh.b$c[] r0 = new Oh.b.c[r4]
                r3.f15082b = r0
                r0 = 0
            La:
                if (r0 >= r4) goto L18
                Oh.b$c[] r1 = r3.f15082b
                Oh.b$c r2 = new Oh.b$c
                r2.<init>(r5)
                r1[r0] = r2
                int r0 = r0 + 1
                goto La
            L18:
                return
        }

        @Override // Oh.m
        public final void a(int r9, Lh.c.b r10) {
                r8 = this;
                Lh.c r0 = r10.f11807c
                zk.b<T>[] r1 = r10.f11806b
                zk.b<? super T>[] r10 = r10.f11805a
                r2 = 0
                int r3 = r8.f15081a
                if (r3 != 0) goto L16
            Lb:
                if (r2 >= r9) goto L15
                Oh.b$c r8 = Oh.b.f15074g
                r0.h1(r2, r10, r1, r8)
                int r2 = r2 + 1
                goto Lb
            L15:
                return
            L16:
                long r4 = r8.f15083c
                int r4 = (int) r4
                int r4 = r4 % r3
                r5 = r2
            L1b:
                if (r5 >= r9) goto L31
                Oh.b$a r6 = new Oh.b$a
                Oh.b$c[] r7 = r8.f15082b
                r7 = r7[r4]
                r6.<init>(r7)
                r0.h1(r5, r10, r1, r6)
                int r4 = r4 + 1
                if (r4 != r3) goto L2e
                r4 = r2
            L2e:
                int r5 = r5 + 1
                goto L1b
            L31:
                long r9 = (long) r4
                r8.f15083c = r9
                return
        }

        public final Oh.b.c b() {
                r5 = this;
                int r0 = r5.f15081a
                if (r0 != 0) goto L7
                Oh.b$c r5 = Oh.b.f15074g
                return r5
            L7:
                long r1 = r5.f15083c
                r3 = 1
                long r3 = r3 + r1
                r5.f15083c = r3
                long r3 = (long) r0
                long r1 = r1 % r3
                int r0 = (int) r1
                Oh.b$c[] r5 = r5.f15082b
                r5 = r5[r0]
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Oh.h {
    }

    static {
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r0 = r0.availableProcessors()
            java.lang.String r1 = "rx3.computation-threads"
            r2 = 0
            java.lang.Integer r1 = java.lang.Integer.getInteger(r1, r2)
            int r1 = r1.intValue()
            if (r1 <= 0) goto L19
            if (r1 <= r0) goto L18
            goto L19
        L18:
            r0 = r1
        L19:
            Oh.b.f15073f = r0
            Oh.b$c r0 = new Oh.b$c
            Oh.i r1 = new Oh.i
            java.lang.String r3 = "RxComputationShutdown"
            r1.<init>(r3)
            r0.<init>(r1)
            Oh.b.f15074g = r0
            r0.dispose()
            java.lang.String r0 = "rx3.computation-priority"
            r1 = 5
            java.lang.Integer r0 = java.lang.Integer.getInteger(r0, r1)
            int r0 = r0.intValue()
            r1 = 10
            int r0 = java.lang.Math.min(r1, r0)
            r1 = 1
            int r0 = java.lang.Math.max(r1, r0)
            Oh.i r3 = new Oh.i
            java.lang.String r4 = "RxComputationThreadPool"
            r3.<init>(r4, r0, r1)
            Oh.b.f15072e = r3
            Oh.b$b r0 = new Oh.b$b
            r0.<init>(r2, r3)
            Oh.b.f15071d = r0
            Oh.b$c[] r0 = r0.f15082b
            int r1 = r0.length
        L55:
            if (r2 >= r1) goto L5f
            r3 = r0[r2]
            r3.dispose()
            int r2 = r2 + 1
            goto L55
        L5f:
            return
    }

    public b() {
            r4 = this;
            r4.<init>()
            Oh.i r0 = Oh.b.f15072e
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            Oh.b$b r2 = Oh.b.f15071d
            r1.<init>(r2)
            r4.f15075c = r1
            Oh.b$b r1 = new Oh.b$b
            int r3 = Oh.b.f15073f
            r1.<init>(r3, r0)
        L15:
            java.util.concurrent.atomic.AtomicReference<Oh.b$b> r0 = r4.f15075c
            boolean r3 = r0.compareAndSet(r2, r1)
            if (r3 == 0) goto L1e
            goto L32
        L1e:
            java.lang.Object r0 = r0.get()
            if (r0 == r2) goto L15
            Oh.b$c[] r4 = r1.f15082b
            int r0 = r4.length
            r1 = 0
        L28:
            if (r1 >= r0) goto L32
            r2 = r4[r1]
            r2.dispose()
            int r1 = r1 + 1
            goto L28
        L32:
            return
    }

    @Override // Oh.m
    public final void a(int r2, Lh.c.b r3) {
            r1 = this;
            java.lang.String r0 = "number > 0 required"
            com.apple.android.music.library3.librarypin.j.i(r2, r0)
            java.util.concurrent.atomic.AtomicReference<Oh.b$b> r1 = r1.f15075c
            java.lang.Object r1 = r1.get()
            Oh.b$b r1 = (Oh.b.C0157b) r1
            r1.a(r2, r3)
            return
    }

    @Override // p522zh.l
    public final zh.l.b b() {
            r1 = this;
            Oh.b$a r0 = new Oh.b$a
            java.util.concurrent.atomic.AtomicReference<Oh.b$b> r1 = r1.f15075c
            java.lang.Object r1 = r1.get()
            Oh.b$b r1 = (Oh.b.C0157b) r1
            Oh.b$c r1 = r1.b()
            r0.<init>(r1)
            return r0
    }

    @Override // p522zh.l
    public final Ah.b d(java.lang.Runnable r1, long r2, java.util.concurrent.TimeUnit r4) {
            r0 = this;
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            java.util.concurrent.atomic.AtomicReference<Oh.b$b> r0 = r0.f15075c
            java.lang.Object r0 = r0.get()
            Oh.b$b r0 = (Oh.b.C0157b) r0
            Oh.b$c r0 = r0.b()
            r0.getClass()
            Oh.k r2 = new Oh.k
            r3 = 1
            r2.<init>(r1, r3)
            java.util.concurrent.ScheduledThreadPoolExecutor r0 = r0.f15127a
            java.util.concurrent.Future r0 = r0.submit(r2)     // Catch: java.util.concurrent.RejectedExecutionException -> L21
            r2.a(r0)     // Catch: java.util.concurrent.RejectedExecutionException -> L21
            return r2
        L21:
            r0 = move-exception
            Vh.a.a(r0)
            Eh.c r0 = Eh.c.INSTANCE
            return r0
    }

    public final Ah.b e(java.lang.Runnable r8, long r9, long r11, java.util.concurrent.TimeUnit r13) {
            r7 = this;
            java.util.concurrent.atomic.AtomicReference<Oh.b$b> r1 = r7.f15075c
            java.lang.Object r1 = r1.get()
            Oh.b$b r1 = (Oh.b.C0157b) r1
            Oh.b$c r1 = r1.b()
            r1.getClass()
            r4 = 0
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            java.util.concurrent.ScheduledThreadPoolExecutor r1 = r1.f15127a
            if (r6 > 0) goto L5a
            Oh.e r6 = new Oh.e
            r6.<init>(r8, r1)
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 > 0) goto L27
            java.util.concurrent.Future r0 = r1.submit(r6)     // Catch: java.util.concurrent.RejectedExecutionException -> L25
            goto L2b
        L25:
            r0 = move-exception
            goto L54
        L27:
            java.util.concurrent.ScheduledFuture r0 = r1.schedule(r6, r9, r13)     // Catch: java.util.concurrent.RejectedExecutionException -> L25
        L2b:
            java.util.concurrent.atomic.AtomicReference<java.util.concurrent.Future<?>> r1 = r6.f15103c     // Catch: java.util.concurrent.RejectedExecutionException -> L25
            java.lang.Object r2 = r1.get()     // Catch: java.util.concurrent.RejectedExecutionException -> L25
            java.util.concurrent.Future r2 = (java.util.concurrent.Future) r2     // Catch: java.util.concurrent.RejectedExecutionException -> L25
            java.util.concurrent.FutureTask<java.lang.Void> r3 = Oh.e.f15100f     // Catch: java.util.concurrent.RejectedExecutionException -> L25
            if (r2 != r3) goto L46
            java.lang.Thread r1 = r6.f15105e     // Catch: java.util.concurrent.RejectedExecutionException -> L25
            java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch: java.util.concurrent.RejectedExecutionException -> L25
            if (r1 == r2) goto L41
            r1 = 1
            goto L42
        L41:
            r1 = 0
        L42:
            r0.cancel(r1)     // Catch: java.util.concurrent.RejectedExecutionException -> L25
            goto L4c
        L46:
            boolean r3 = r1.compareAndSet(r2, r0)     // Catch: java.util.concurrent.RejectedExecutionException -> L25
            if (r3 == 0) goto L4d
        L4c:
            return r6
        L4d:
            java.lang.Object r3 = r1.get()     // Catch: java.util.concurrent.RejectedExecutionException -> L25
            if (r3 == r2) goto L46
            goto L2b
        L54:
            Vh.a.a(r0)
            Eh.c r0 = Eh.c.INSTANCE
            goto L73
        L5a:
            r5 = r1
            Oh.j r1 = new Oh.j
            r6 = 1
            r1.<init>(r8, r6)
            r2 = r9
            r6 = r13
            r0 = r5
            r4 = r11
            java.util.concurrent.ScheduledFuture r0 = r0.scheduleAtFixedRate(r1, r2, r4, r6)     // Catch: java.util.concurrent.RejectedExecutionException -> L6d
            r1.a(r0)     // Catch: java.util.concurrent.RejectedExecutionException -> L6d
            return r1
        L6d:
            r0 = move-exception
            Vh.a.a(r0)
            Eh.c r0 = Eh.c.INSTANCE
        L73:
            return r0
    }
}
