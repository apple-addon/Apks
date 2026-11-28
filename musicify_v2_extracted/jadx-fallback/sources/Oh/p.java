package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends p522zh.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f15144c = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Runnable f15145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Oh.p.c f15146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f15147c;

        public a(java.lang.Runnable r1, Oh.p.c r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f15145a = r1
                r0.f15146b = r2
                r0.f15147c = r3
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r5 = this;
                Oh.p$c r0 = r5.f15146b
                boolean r0 = r0.f15155d
                if (r0 != 0) goto L33
                Oh.p$c r0 = r5.f15146b
                java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
                r0.getClass()
                long r0 = zh.l.b.a(r1)
                long r2 = r5.f15147c
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 <= 0) goto L28
                long r2 = r2 - r0
                java.lang.Thread.sleep(r2)     // Catch: java.lang.InterruptedException -> L1c
                goto L28
            L1c:
                r5 = move-exception
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
                Vh.a.a(r5)
                return
            L28:
                Oh.p$c r0 = r5.f15146b
                boolean r0 = r0.f15155d
                if (r0 != 0) goto L33
                java.lang.Runnable r5 = r5.f15145a
                r5.run()
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements java.lang.Comparable<Oh.p.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Runnable f15148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f15149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f15150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f15151d;

        public b(java.lang.Runnable r1, java.lang.Long r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f15148a = r1
                long r1 = r2.longValue()
                r0.f15149b = r1
                r0.f15150c = r3
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(Oh.p.b r5) {
                r4 = this;
                Oh.p$b r5 = (Oh.p.b) r5
                long r0 = r5.f15149b
                long r2 = r4.f15149b
                int r0 = java.lang.Long.compare(r2, r0)
                if (r0 != 0) goto L15
                int r4 = r4.f15150c
                int r5 = r5.f15150c
                int r4 = java.lang.Integer.compare(r4, r5)
                return r4
            L15:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends zh.l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.concurrent.PriorityBlockingQueue<Oh.p.b> f15152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicInteger f15153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.concurrent.atomic.AtomicInteger f15154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f15155d;

        /* JADX INFO: compiled from: MusicApp */
        public final class a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Oh.p.b f15156a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Oh.p.c f15157b;

            public a(Oh.p.c r1, Oh.p.b r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f15157b = r1
                    r0.f15156a = r2
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r2 = this;
                    Oh.p$b r0 = r2.f15156a
                    r1 = 1
                    r0.f15151d = r1
                    Oh.p$c r0 = r2.f15157b
                    java.util.concurrent.PriorityBlockingQueue<Oh.p$b> r0 = r0.f15152a
                    Oh.p$b r2 = r2.f15156a
                    r0.remove(r2)
                    return
            }
        }

        public c() {
                r1 = this;
                r1.<init>()
                java.util.concurrent.PriorityBlockingQueue r0 = new java.util.concurrent.PriorityBlockingQueue
                r0.<init>()
                r1.f15152a = r0
                java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
                r0.<init>()
                r1.f15153b = r0
                java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
                r0.<init>()
                r1.f15154c = r0
                return
        }

        @Override // zh.l.b
        public final Ah.b b(java.lang.Runnable r3) {
                r2 = this;
                java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
                long r0 = zh.l.b.a(r0)
                Ah.b r2 = r2.f(r3, r0)
                return r2
        }

        @Override // zh.l.b
        public final Ah.b c(java.lang.Runnable r3, long r4, java.util.concurrent.TimeUnit r6) {
                r2 = this;
                java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
                long r0 = zh.l.b.a(r0)
                long r4 = r6.toMillis(r4)
                long r4 = r4 + r0
                Oh.p$a r6 = new Oh.p$a
                r6.<init>(r3, r2, r4)
                Ah.b r2 = r2.f(r6, r4)
                return r2
        }

        @Override // Ah.b
        public final void dispose() {
                r1 = this;
                r0 = 1
                r1.f15155d = r0
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                boolean r0 = r0.f15155d
                return r0
        }

        public final Ah.b f(java.lang.Runnable r2, long r3) {
                r1 = this;
                boolean r0 = r1.f15155d
                if (r0 == 0) goto L7
                Eh.c r1 = Eh.c.INSTANCE
                return r1
            L7:
                Oh.p$b r0 = new Oh.p$b
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                java.util.concurrent.atomic.AtomicInteger r4 = r1.f15154c
                int r4 = r4.incrementAndGet()
                r0.<init>(r2, r3, r4)
                java.util.concurrent.PriorityBlockingQueue<Oh.p$b> r2 = r1.f15152a
                r2.add(r0)
                java.util.concurrent.atomic.AtomicInteger r2 = r1.f15153b
                int r2 = r2.getAndIncrement()
                if (r2 != 0) goto L50
                r2 = 1
            L24:
                boolean r3 = r1.f15155d
                if (r3 == 0) goto L30
                java.util.concurrent.PriorityBlockingQueue<Oh.p$b> r1 = r1.f15152a
                r1.clear()
                Eh.c r1 = Eh.c.INSTANCE
                return r1
            L30:
                java.util.concurrent.PriorityBlockingQueue<Oh.p$b> r3 = r1.f15152a
                java.lang.Object r3 = r3.poll()
                Oh.p$b r3 = (Oh.p.b) r3
                if (r3 != 0) goto L46
                java.util.concurrent.atomic.AtomicInteger r3 = r1.f15153b
                int r2 = -r2
                int r2 = r3.addAndGet(r2)
                if (r2 != 0) goto L24
                Eh.c r1 = Eh.c.INSTANCE
                return r1
            L46:
                boolean r4 = r3.f15151d
                if (r4 != 0) goto L24
                java.lang.Runnable r3 = r3.f15148a
                r3.run()
                goto L24
            L50:
                Oh.p$c$a r2 = new Oh.p$c$a
                r2.<init>(r1, r0)
                Ah.e r1 = new Ah.e
                r1.<init>(r2)
                return r1
        }
    }

    static {
            Oh.p r0 = new Oh.p
            r0.<init>()
            return
    }

    @Override // p522zh.l
    public final zh.l.b b() {
            r0 = this;
            Oh.p$c r0 = new Oh.p$c
            r0.<init>()
            return r0
    }

    @Override // p522zh.l
    public final Ah.b c(java.lang.Runnable r1) {
            r0 = this;
            r1.run()
            Eh.c r0 = Eh.c.INSTANCE
            return r0
    }

    @Override // p522zh.l
    public final Ah.b d(java.lang.Runnable r1, long r2, java.util.concurrent.TimeUnit r4) {
            r0 = this;
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS
            r2 = 0
            r0.sleep(r2)     // Catch: java.lang.InterruptedException -> Lb
            r1.run()     // Catch: java.lang.InterruptedException -> Lb
            goto L16
        Lb:
            r0 = move-exception
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
            Vh.a.a(r0)
        L16:
            Eh.c r0 = Eh.c.INSTANCE
            return r0
    }
}
