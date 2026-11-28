package Cg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f2159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.ArrayBlockingQueue f2164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.concurrent.ThreadPoolExecutor f2165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ed.h<p501yg.F> f2166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Re.C3 f2167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2169k;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p443vg.C f2170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ve.l<p443vg.C> f2171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Cg.e f2172c;

        public a(Cg.e r1, p443vg.C r2, Ve.l r3) {
                r0 = this;
                r0.<init>()
                r0.f2172c = r1
                r0.f2170a = r2
                r0.f2171b = r3
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r6 = this;
                vg.C r0 = r6.f2170a
                Ve.l<vg.C> r1 = r6.f2171b
                Cg.e r6 = r6.f2172c
                r6.b(r0, r1)
                Re.C3 r0 = r6.f2167i
                java.lang.Object r0 = r0.f17211b
                java.util.concurrent.atomic.AtomicInteger r0 = (java.util.concurrent.atomic.AtomicInteger) r0
                r1 = 0
                r0.set(r1)
                double r0 = r6.f2159a
                r2 = 4678479150791524352(0x40ed4c0000000000, double:60000.0)
                double r2 = r2 / r0
                int r0 = r6.a()
                double r0 = (double) r0
                double r4 = r6.f2160b
                double r0 = java.lang.Math.pow(r4, r0)
                double r0 = r0 * r2
                r2 = 4704985352480227328(0x414b774000000000, double:3600000.0)
                double r0 = java.lang.Math.min(r2, r0)
                java.util.Locale r6 = java.util.Locale.US
                r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
                double r2 = r0 / r2
                java.lang.Double r2 = java.lang.Double.valueOf(r2)
                java.lang.Object[] r2 = new java.lang.Object[]{r2}
                java.lang.String r3 = "%.2f"
                java.lang.String.format(r6, r3, r2)
                java.lang.String r6 = "FirebaseCrashlytics"
                r2 = 3
                android.util.Log.isLoggable(r6, r2)
                long r0 = (long) r0
                java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> L50
            L50:
                return
        }
    }

    public e(Ed.h<p501yg.F> r8, Dg.d r9, Re.C3 r10) {
            r7 = this;
            double r0 = r9.f2870d
            int r2 = r9.f2872f
            long r2 = (long) r2
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r4
            r7.<init>()
            r7.f2159a = r0
            double r4 = r9.f2871e
            r7.f2160b = r4
            r7.f2161c = r2
            r7.f2166h = r8
            r7.f2167i = r10
            long r8 = android.os.SystemClock.elapsedRealtime()
            r7.f2162d = r8
            int r8 = (int) r0
            r7.f2163e = r8
            java.util.concurrent.ArrayBlockingQueue r6 = new java.util.concurrent.ArrayBlockingQueue
            r6.<init>(r8)
            r7.f2164f = r6
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            r2 = 1
            r3 = 0
            r1 = 1
            r0.<init>(r1, r2, r3, r5, r6)
            r7.f2165g = r0
            r8 = 0
            r7.f2168j = r8
            r8 = 0
            r7.f2169k = r8
            return
    }

    public final int a() {
            r4 = this;
            long r0 = r4.f2169k
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Le
            long r0 = java.lang.System.currentTimeMillis()
            r4.f2169k = r0
        Le:
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r4.f2169k
            long r0 = r0 - r2
            long r2 = r4.f2161c
            long r0 = r0 / r2
            int r0 = (int) r0
            java.util.concurrent.ArrayBlockingQueue r1 = r4.f2164f
            int r1 = r1.size()
            int r2 = r4.f2163e
            if (r1 != r2) goto L2d
            int r1 = r4.f2168j
            int r1 = r1 + r0
            r0 = 100
            int r0 = java.lang.Math.min(r0, r1)
            goto L35
        L2d:
            int r1 = r4.f2168j
            int r1 = r1 - r0
            r0 = 0
            int r0 = java.lang.Math.max(r0, r1)
        L35:
            int r1 = r4.f2168j
            if (r1 == r0) goto L41
            r4.f2168j = r0
            long r1 = java.lang.System.currentTimeMillis()
            r4.f2169k = r1
        L41:
            return r0
    }

    public final void b(p443vg.C r6, Ve.l<p443vg.C> r7) {
            r5 = this;
            r6.getClass()
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r5.f2162d
            long r0 = r0 - r2
            r2 = 2000(0x7d0, double:9.88E-321)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L18
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            yg.F r1 = r6.a()
            Ed.a r2 = new Ed.a
            Ed.e r3 = Ed.e.HIGHEST
            r4 = 0
            r2.<init>(r4, r1, r3, r4)
            Cg.c r1 = new Cg.c
            r1.<init>(r5, r7, r0, r6)
            Ed.h<yg.F> r5 = r5.f2166h
            Hd.x r5 = (Hd.x) r5
            r5.a(r2, r1)
            return
    }
}
