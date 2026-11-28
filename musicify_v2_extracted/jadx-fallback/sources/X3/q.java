package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X3.C2712f f25745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f25746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public X3.q.a f25747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.view.Surface f25749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f25750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f25751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f25752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25754j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f25755k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f25756m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f25757n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f25758o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f25759p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f25760q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f25761r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f25762s;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements android.hardware.display.DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.Choreographer f25763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.hardware.display.DisplayManager f25764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile long f25765c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile long f25766d;

        public a(android.view.Choreographer r1, android.hardware.display.DisplayManager r2) {
                r0 = this;
                r0.<init>()
                r0.f25763a = r1
                r0.f25764b = r2
                r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r0.f25765c = r1
                r0.f25766d = r1
                return
        }

        public abstract void a();

        public abstract void b();

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int r1) {
                r0 = this;
                return
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends X3.q.a implements android.view.Choreographer.FrameCallback {
        @Override // X3.q.a
        public final void a() {
                r4 = this;
                r0 = 0
                android.os.Handler r0 = C3.d0.p(r0)
                android.hardware.display.DisplayManager r1 = r4.f25764b
                r1.registerDisplayListener(r4, r0)
                android.view.Choreographer r0 = r4.f25763a
                r0.postFrameCallback(r4)
                android.hardware.display.DisplayManager r0 = r4.f25764b
                r1 = 0
                android.view.Display r0 = r0.getDisplay(r1)
                if (r0 == 0) goto L25
                float r0 = r0.getRefreshRate()
                double r0 = (double) r0
                r2 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
                double r2 = r2 / r0
                long r0 = (long) r2
                goto L2f
            L25:
                java.lang.String r0 = "Unable to query display refresh rate"
                C3.C1005x.g(r0)
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            L2f:
                r4.f25766d = r0
                return
        }

        @Override // X3.q.a
        public final void b() {
                r2 = this;
                android.hardware.display.DisplayManager r0 = r2.f25764b
                r0.unregisterDisplayListener(r2)
                android.view.Choreographer r0 = r2.f25763a
                r0.removeFrameCallback(r2)
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2.f25765c = r0
                r2.f25766d = r0
                return
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long r3) {
                r2 = this;
                r2.f25765c = r3
                android.view.Choreographer r3 = r2.f25763a
                r0 = 500(0x1f4, double:2.47E-321)
                r3.postFrameCallbackDelayed(r2, r0)
                return
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int r5) {
                r4 = this;
                if (r5 != 0) goto L29
                android.view.Choreographer r5 = r4.f25763a
                r5.postFrameCallback(r4)
                android.hardware.display.DisplayManager r5 = r4.f25764b
                r0 = 0
                android.view.Display r5 = r5.getDisplay(r0)
                if (r5 == 0) goto L1d
                float r5 = r5.getRefreshRate()
                double r0 = (double) r5
                r2 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
                double r2 = r2 / r0
                long r0 = (long) r2
                goto L27
            L1d:
                java.lang.String r5 = "Unable to query display refresh rate"
                C3.C1005x.g(r5)
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            L27:
                r4.f25766d = r0
            L29:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends X3.q.a implements android.view.Choreographer$VsyncCallback {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.os.Handler f25767e;

        public c(android.view.Choreographer r1, android.hardware.display.DisplayManager r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r1 = 0
                android.os.Handler r1 = C3.d0.p(r1)
                r0.f25767e = r1
                return
        }

        @Override // X3.q.a
        public final void a() {
                r2 = this;
                r0 = 0
                android.os.Handler r0 = C3.d0.p(r0)
                android.hardware.display.DisplayManager r1 = r2.f25764b
                r1.registerDisplayListener(r2, r0)
                android.view.Choreographer r0 = r2.f25763a
                X3.r.a(r0, r2)
                return
        }

        @Override // X3.q.a
        public final void b() {
                r2 = this;
                android.hardware.display.DisplayManager r0 = r2.f25764b
                r0.unregisterDisplayListener(r2)
                android.os.Handler r0 = r2.f25767e
                r1 = 0
                r0.removeCallbacksAndMessages(r1)
                android.view.Choreographer r0 = r2.f25763a
                X3.v.a(r0, r2)
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2.f25765c = r0
                r2.f25766d = r0
                return
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int r1) {
                r0 = this;
                if (r1 != 0) goto L7
                android.view.Choreographer r1 = r0.f25763a
                X3.r.a(r1, r0)
            L7:
                return
        }

        public final void onVsync(android.view.Choreographer.FrameData r7) {
                r6 = this;
                long r0 = X3.s.a(r7)
                r6.f25765c = r0
                android.view.Choreographer$FrameTimeline[] r7 = X3.t.a(r7)
                int r0 = r7.length
                r1 = 2
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                if (r0 < r1) goto L2d
                r0 = 1
                r0 = r7[r0]
                long r0 = X3.u.a(r0)
                r4 = 0
                r7 = r7[r4]
                long r4 = X3.u.a(r7)
                long r0 = r0 - r4
                r4 = 0
                int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r7 != 0) goto L29
                goto L2a
            L29:
                r2 = r0
            L2a:
                r6.f25766d = r2
                goto L2f
            L2d:
                r6.f25766d = r2
            L2f:
                android.os.Handler r7 = r6.f25767e
                X3.x r0 = new X3.x
                r1 = 0
                r0.<init>(r6, r1)
                r1 = 500(0x1f4, double:2.47E-321)
                r7.postDelayed(r0, r1)
                return
        }
    }

    public q(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            r2.f25746b = r3
            X3.f r3 = new X3.f
            r3.<init>()
            X3.f$a r0 = new X3.f$a
            r0.<init>()
            r3.f25592a = r0
            X3.f$a r0 = new X3.f$a
            r0.<init>()
            r3.f25593b = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f25595d = r0
            r2.f25745a = r3
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.f25750f = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.f25753i = r3
            r3 = 0
            r2.f25754j = r3
            return
    }

    public final void a() {
            r3 = this;
            android.view.Surface r0 = r3.f25749e
            if (r0 == 0) goto L27
            int r1 = r3.f25754j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r2) goto L27
            float r1 = r3.f25752h
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 == 0) goto L27
            boolean r0 = r0.isValid()
            if (r0 != 0) goto L18
            goto L27
        L18:
            r3.f25752h = r2
            android.view.Surface r3 = r3.f25749e
            r0 = 0
            r3.setFrameRate(r2, r0)     // Catch: java.lang.IllegalStateException -> L21
            return
        L21:
            r3 = move-exception
            java.lang.String r0 = "Failed to call Surface.setFrameRate"
            C3.C1005x.e(r0, r3)
        L27:
            return
    }

    public final void b() {
            r4 = this;
            r0 = 0
            r4.f25756m = r0
            r2 = -1
            r4.f25760q = r2
            r4.f25757n = r2
            r4.f25755k = r0
            r4.l = r0
            return
    }

    public final void c() {
            r8 = this;
            android.view.Surface r0 = r8.f25749e
            if (r0 != 0) goto L6
            goto L89
        L6:
            X3.f r0 = r8.f25745a
            X3.f$a r1 = r0.f25592a
            boolean r1 = r1.a()
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 == 0) goto L33
            X3.f$a r1 = r0.f25592a
            boolean r1 = r1.a()
            if (r1 == 0) goto L31
            X3.f$a r1 = r0.f25592a
            long r3 = r1.f25601e
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L25
            goto L28
        L25:
            long r5 = r1.f25602f
            long r5 = r5 / r3
        L28:
            double r3 = (double) r5
            r5 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            double r5 = r5 / r3
            float r1 = (float) r5
            goto L35
        L31:
            r1 = r2
            goto L35
        L33:
            float r1 = r8.f25750f
        L35:
            float r3 = r8.f25751g
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 != 0) goto L3c
            goto L89
        L3c:
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 == 0) goto L7a
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L7a
            X3.f$a r2 = r0.f25592a
            boolean r2 = r2.a()
            if (r2 == 0) goto L6b
            X3.f$a r2 = r0.f25592a
            boolean r2 = r2.a()
            if (r2 == 0) goto L59
            X3.f$a r0 = r0.f25592a
            long r2 = r0.f25602f
            goto L5e
        L59:
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L5e:
            r4 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L6b
            r0 = 1036831949(0x3dcccccd, float:0.1)
            goto L6d
        L6b:
            r0 = 1065353216(0x3f800000, float:1.0)
        L6d:
            float r2 = r8.f25751g
            float r2 = r1 - r2
            float r2 = java.lang.Math.abs(r2)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L89
            goto L83
        L7a:
            if (r4 == 0) goto L7d
            goto L83
        L7d:
            int r0 = r0.f25596e
            r2 = 30
            if (r0 < r2) goto L89
        L83:
            r8.f25751g = r1
            r0 = 0
            r8.d(r0)
        L89:
            return
    }

    public final void d(boolean r4) {
            r3 = this;
            android.view.Surface r0 = r3.f25749e
            if (r0 == 0) goto L41
            int r1 = r3.f25754j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r2) goto L41
            boolean r0 = r0.isValid()
            if (r0 != 0) goto L11
            goto L41
        L11:
            boolean r0 = r3.f25748d
            r1 = 0
            if (r0 == 0) goto L22
            float r0 = r3.f25751g
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L22
            float r2 = r3.f25753i
            float r0 = r0 * r2
            goto L23
        L22:
            r0 = r1
        L23:
            if (r4 != 0) goto L2c
            float r4 = r3.f25752h
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L2c
            goto L41
        L2c:
            r3.f25752h = r0
            android.view.Surface r3 = r3.f25749e
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 != 0) goto L36
            r4 = 0
            goto L37
        L36:
            r4 = 1
        L37:
            r3.setFrameRate(r0, r4)     // Catch: java.lang.IllegalStateException -> L3b
            return
        L3b:
            r3 = move-exception
            java.lang.String r4 = "Failed to call Surface.setFrameRate"
            C3.C1005x.e(r4, r3)
        L41:
            return
    }
}
