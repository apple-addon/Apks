package p522zh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f87520a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f87521b = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Ah.b, java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Runnable f87522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final zh.l.b f87523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.Thread f87524c;

        public a(java.lang.Runnable r1, zh.l.b r2) {
                r0 = this;
                r0.<init>()
                r0.f87522a = r1
                r0.f87523b = r2
                return
        }

        @Override // Ah.b
        public final void dispose() {
                r2 = this;
                java.lang.Thread r0 = r2.f87524c
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                if (r0 != r1) goto L1d
                zh.l$b r0 = r2.f87523b
                boolean r1 = r0 instanceof Oh.h
                if (r1 == 0) goto L1d
                Oh.h r0 = (Oh.h) r0
                boolean r2 = r0.f15128b
                if (r2 != 0) goto L1c
                r2 = 1
                r0.f15128b = r2
                java.util.concurrent.ScheduledThreadPoolExecutor r2 = r0.f15127a
                r2.shutdown()
            L1c:
                return
            L1d:
                zh.l$b r2 = r2.f87523b
                r2.dispose()
                return
        }

        @Override // Ah.b
        public final boolean e() {
                r0 = this;
                zh.l$b r0 = r0.f87523b
                boolean r0 = r0.e()
                return r0
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r2.f87524c = r0
                r0 = 0
                java.lang.Runnable r1 = r2.f87522a     // Catch: java.lang.Throwable -> L12
                r1.run()     // Catch: java.lang.Throwable -> L12
                r2.dispose()
                r2.f87524c = r0
                return
            L12:
                r1 = move-exception
                Vh.a.a(r1)     // Catch: java.lang.Throwable -> L17
                throw r1     // Catch: java.lang.Throwable -> L17
            L17:
                r1 = move-exception
                r2.dispose()
                r2.f87524c = r0
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b implements Ah.b {

        /* JADX INFO: compiled from: MusicApp */
        public final class a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.Runnable f87525a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Eh.e f87526b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final long f87527c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f87528d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public long f87529e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public long f87530f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ zh.l.b f87531g;

            public a(zh.l.b r1, long r2, java.lang.Runnable r4, long r5, Eh.e r7, long r8) {
                    r0 = this;
                    r0.<init>()
                    r0.f87531g = r1
                    r0.f87525a = r4
                    r0.f87526b = r7
                    r0.f87527c = r8
                    r0.f87529e = r5
                    r0.f87530f = r2
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r15 = this;
                    java.lang.Runnable r0 = r15.f87525a
                    r0.run()
                    Eh.e r0 = r15.f87526b
                    boolean r1 = r0.e()
                    if (r1 != 0) goto L4d
                    java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS
                    zh.l$b r2 = r15.f87531g
                    r2.getClass()
                    long r3 = zh.l.b.a(r1)
                    long r5 = p522zh.l.f87521b
                    long r7 = r3 + r5
                    long r9 = r15.f87529e
                    int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                    r11 = 1
                    long r13 = r15.f87527c
                    if (r7 < 0) goto L37
                    long r9 = r9 + r13
                    long r9 = r9 + r5
                    int r5 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
                    if (r5 < 0) goto L2d
                    goto L37
                L2d:
                    long r5 = r15.f87530f
                    long r7 = r15.f87528d
                    long r7 = r7 + r11
                    r15.f87528d = r7
                    long r7 = r7 * r13
                    long r7 = r7 + r5
                    goto L43
                L37:
                    long r7 = r3 + r13
                    long r5 = r15.f87528d
                    long r5 = r5 + r11
                    r15.f87528d = r5
                    long r13 = r13 * r5
                    long r5 = r7 - r13
                    r15.f87530f = r5
                L43:
                    r15.f87529e = r3
                    long r7 = r7 - r3
                    Ah.b r15 = r2.c(r15, r7, r1)
                    Eh.b.n(r0, r15)
                L4d:
                    return
            }
        }

        public static long a(java.util.concurrent.TimeUnit r3) {
                boolean r0 = p522zh.l.f87520a
                if (r0 != 0) goto Lf
                long r0 = java.lang.System.currentTimeMillis()
                java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
                long r0 = r3.convert(r0, r2)
                return r0
            Lf:
                long r0 = java.lang.System.nanoTime()
                java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
                long r0 = r3.convert(r0, r2)
                return r0
        }

        public Ah.b b(java.lang.Runnable r4) {
                r3 = this;
                r0 = 0
                java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
                Ah.b r3 = r3.c(r4, r0, r2)
                return r3
        }

        public abstract Ah.b c(java.lang.Runnable r1, long r2, java.util.concurrent.TimeUnit r4);

        public final Ah.b d(java.lang.Runnable r15, long r16, long r18, java.util.concurrent.TimeUnit r20) {
                r14 = this;
                r0 = r16
                r2 = r20
                Eh.e r3 = new Eh.e
                r3.<init>()
                Eh.e r11 = new Eh.e
                r11.<init>(r3)
                r4 = r18
                long r12 = r2.toNanos(r4)
                java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.NANOSECONDS
                long r9 = a(r4)
                long r4 = r2.toNanos(r0)
                long r6 = r4 + r9
                zh.l$b$a r4 = new zh.l$b$a
                r5 = r14
                r8 = r15
                r4.<init>(r5, r6, r8, r9, r11, r12)
                Ah.b r14 = r14.c(r4, r0, r2)
                Eh.c r15 = Eh.c.INSTANCE
                if (r14 != r15) goto L30
                return r14
            L30:
                Eh.b.n(r3, r14)
                return r11
        }
    }

    static {
            java.lang.String r0 = "rx3.scheduler.use-nanotime"
            boolean r0 = java.lang.Boolean.getBoolean(r0)
            p522zh.l.f87520a = r0
            java.lang.String r0 = "rx3.scheduler.drift-tolerance"
            r1 = 15
            java.lang.Long r0 = java.lang.Long.getLong(r0, r1)
            long r0 = r0.longValue()
            java.lang.String r2 = "rx3.scheduler.drift-tolerance-unit"
            java.lang.String r3 = "minutes"
            java.lang.String r2 = java.lang.System.getProperty(r2, r3)
            java.lang.String r3 = "seconds"
            boolean r3 = r3.equalsIgnoreCase(r2)
            if (r3 == 0) goto L2b
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
            long r0 = r2.toNanos(r0)
            goto L40
        L2b:
            java.lang.String r3 = "milliseconds"
            boolean r2 = r3.equalsIgnoreCase(r2)
            if (r2 == 0) goto L3a
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r0 = r2.toNanos(r0)
            goto L40
        L3a:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MINUTES
            long r0 = r2.toNanos(r0)
        L40:
            p522zh.l.f87521b = r0
            return
    }

    public l() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract zh.l.b b();

    public Ah.b c(java.lang.Runnable r4) {
            r3 = this;
            r0 = 0
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            Ah.b r3 = r3.d(r4, r0, r2)
            return r3
    }

    public Ah.b d(java.lang.Runnable r3, long r4, java.util.concurrent.TimeUnit r6) {
            r2 = this;
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.NANOSECONDS
            zh.l$b r2 = r2.b()
            zh.l$a r5 = new zh.l$a
            r5.<init>(r3, r2)
            r0 = 0
            r2.c(r5, r0, r4)
            return r5
    }
}
