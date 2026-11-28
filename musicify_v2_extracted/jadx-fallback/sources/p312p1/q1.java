package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"ViewConstructor"})
public final class q1 extends android.view.View implements p291o1.p0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static java.lang.reflect.Method f68013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static java.lang.reflect.Field f68014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f68015h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f68016j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f68017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.graphics.Rect f68018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f68020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f68021e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.view.ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(android.view.View r1, android.graphics.Outline r2) {
                r0 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer"
                kotlin.jvm.internal.l.e(r1, r0)
                p1.q1 r1 = (p312p1.q1) r1
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<android.view.View, android.graphics.Matrix, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p1.q1.b f68022a = null;

        static {
                p1.q1$b r0 = new p1.q1$b
                r1 = 2
                r0.<init>(r1)
                p1.q1.b.f68022a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(android.view.View r1, android.graphics.Matrix r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                android.graphics.Matrix r2 = (android.graphics.Matrix) r2
                android.graphics.Matrix r0 = r1.getMatrix()
                r2.set(r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            p1.q1$a r0 = new p1.q1$a
            r0.<init>()
            return
    }

    public q1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    private final V0.X getManualClipPath() {
            r1 = this;
            boolean r1 = r1.getClipToOutline()
            r0 = 0
            if (r1 != 0) goto L8
            return r0
        L8:
            throw r0
    }

    private final void setInvalidated(boolean r2) {
            r1 = this;
            boolean r0 = r1.f68019c
            if (r2 != r0) goto L5
            return
        L5:
            r1.f68019c = r2
            r1 = 0
            throw r1
    }

    @Override // p291o1.p0
    public final void a(float[] r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p291o1.p0
    public final void b(U0.b r1, boolean r2) {
            r0 = this;
            r0 = 0
            if (r2 == 0) goto L4
            throw r0
        L4:
            throw r0
    }

    @Override // p291o1.p0
    public final long c(long r1, boolean r3) {
            r0 = this;
            r0 = 0
            if (r3 == 0) goto L4
            throw r0
        L4:
            throw r0
    }

    @Override // p291o1.p0
    public final void d(long r4) {
            r3 = this;
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r1
            int r4 = (int) r4
            int r5 = r3.getWidth()
            if (r0 != r5) goto L19
            int r5 = r3.getHeight()
            if (r4 != r5) goto L19
            return
        L19:
            long r1 = r3.f68021e
            float r5 = V0.l0.b(r1)
            float r0 = (float) r0
            float r5 = r5 * r0
            r3.setPivotX(r5)
            long r0 = r3.f68021e
            float r5 = V0.l0.c(r0)
            float r4 = (float) r4
            float r5 = r5 * r4
            r3.setPivotY(r5)
            r3 = 0
            throw r3
    }

    @Override // p291o1.p0
    public final void destroy() {
            r1 = this;
            r0 = 0
            r1.setInvalidated(r0)
            r1 = 0
            throw r1
    }

    @Override // android.view.View
    public final void dispatchDraw(android.graphics.Canvas r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p291o1.p0
    public final void e(V0.c0 r7) {
            r6 = this;
            int r0 = r7.f23229a
            r0 = r0 | 0
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L28
            long r1 = r7.f23219H
            r6.f68021e = r1
            float r1 = V0.l0.b(r1)
            int r2 = r6.getWidth()
            float r2 = (float) r2
            float r1 = r1 * r2
            r6.setPivotX(r1)
            long r1 = r6.f68021e
            float r1 = V0.l0.c(r1)
            int r2 = r6.getHeight()
            float r2 = (float) r2
            float r1 = r1 * r2
            r6.setPivotY(r1)
        L28:
            r1 = r0 & 1
            if (r1 == 0) goto L31
            float r1 = r7.f23230b
            r6.setScaleX(r1)
        L31:
            r1 = r0 & 2
            if (r1 == 0) goto L3a
            float r1 = r7.f23231c
            r6.setScaleY(r1)
        L3a:
            r1 = r0 & 4
            if (r1 == 0) goto L43
            float r1 = r7.f23232d
            r6.setAlpha(r1)
        L43:
            r1 = r0 & 8
            if (r1 == 0) goto L4c
            float r1 = r7.f23233e
            r6.setTranslationX(r1)
        L4c:
            r1 = r0 & 16
            if (r1 == 0) goto L55
            float r1 = r7.f23234f
            r6.setTranslationY(r1)
        L55:
            r1 = r0 & 32
            if (r1 == 0) goto L5e
            float r1 = r7.f23235g
            r6.setElevation(r1)
        L5e:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L67
            float r1 = r7.f23239x
            r6.setRotation(r1)
        L67:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L70
            float r1 = r7.f23238k
            r6.setRotationX(r1)
        L70:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L79
            float r1 = r7.l
            r6.setRotationY(r1)
        L79:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L82
            float r1 = r7.f23240y
            r6.setCameraDistancePx(r1)
        L82:
            r6.getManualClipPath()
            boolean r1 = r7.f23221M
            V0.a0$a r2 = V0.a0.f23213a
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L93
            V0.f0 r5 = r7.f23220L
            if (r5 == r2) goto L93
            r5 = r3
            goto L94
        L93:
            r5 = r4
        L94:
            r0 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r0 == 0) goto Ld3
            if (r1 == 0) goto L9f
            V0.f0 r7 = r7.f23220L
            if (r7 != r2) goto L9f
            goto La0
        L9f:
            r3 = r4
        La0:
            r6.f68017a = r3
            boolean r7 = r6.f68017a
            if (r7 == 0) goto Lcc
            android.graphics.Rect r7 = r6.f68018b
            r0 = 0
            if (r7 != 0) goto Lbb
            android.graphics.Rect r7 = new android.graphics.Rect
            int r1 = r6.getWidth()
            int r2 = r6.getHeight()
            r7.<init>(r0, r0, r1, r2)
            r6.f68018b = r7
            goto Lc9
        Lbb:
            kotlin.jvm.internal.l.d(r7)
            int r1 = r6.getWidth()
            int r2 = r6.getHeight()
            r7.set(r0, r0, r1, r2)
        Lc9:
            android.graphics.Rect r7 = r6.f68018b
            goto Lcd
        Lcc:
            r7 = 0
        Lcd:
            r6.setClipBounds(r7)
            r6.setClipToOutline(r5)
        Ld3:
            r6 = 0
            throw r6
    }

    @Override // p291o1.p0
    public final void f(V0.InterfaceC2557x r2, Y0.e r3) {
            r1 = this;
            float r3 = r1.getElevation()
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto Lb
            r3 = 1
            goto Lc
        Lb:
            r3 = 0
        Lc:
            if (r3 == 0) goto L11
            r2.i()
        L11:
            r1.getDrawingTime()
            r1 = 0
            throw r1
    }

    @Override // android.view.View
    public final void forceLayout() {
            r0 = this;
            return
    }

    @Override // p291o1.p0
    public final boolean g(long r4) {
            r3 = this;
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r1
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            boolean r5 = r3.f68017a
            if (r5 == 0) goto L36
            r5 = 0
            int r1 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r1 > 0) goto L34
            int r1 = r3.getWidth()
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L34
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r5 > 0) goto L34
            int r3 = r3.getHeight()
            float r3 = (float) r3
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L34
            goto L3c
        L34:
            r3 = 0
            return r3
        L36:
            boolean r3 = r3.getClipToOutline()
            if (r3 != 0) goto L3e
        L3c:
            r3 = 1
            return r3
        L3e:
            r3 = 0
            throw r3
    }

    public final float getCameraDistancePx() {
            r1 = this;
            float r0 = r1.getCameraDistance()
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.densityDpi
            float r1 = (float) r1
            float r0 = r0 / r1
            return r0
    }

    public final p312p1.C5690w0 getContainer() {
            r0 = this;
            r0 = 0
            return r0
    }

    public float getFrameRate() {
            r0 = this;
            float r0 = r0.f68020d
            return r0
    }

    public long getLayerId() {
            r2 = this;
            r0 = 0
            return r0
    }

    public final androidx.compose.ui.platform.a getOwnerView() {
            r0 = this;
            r0 = 0
            return r0
    }

    public long getOwnerViewId() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p291o1.p0
    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ */
    public float[] mo570getUnderlyingMatrixsQKQjiQ() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p291o1.p0
    public final void h(p308oi.p r1, p291o1.AbstractC5558d0.f r2) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p291o1.p0
    public final void i(float[] r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // android.view.View, p291o1.p0
    public final void invalidate() {
            r1 = this;
            boolean r0 = r1.f68019c
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r1.setInvalidated(r0)
            super.invalidate()
            r1 = 0
            throw r1
    }

    @Override // p291o1.p0
    public final void j(long r4) {
            r3 = this;
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            int r1 = r3.getLeft()
            r2 = 0
            if (r0 != r1) goto L23
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r0
            int r4 = (int) r4
            int r5 = r3.getTop()
            if (r4 != r5) goto L1a
            return
        L1a:
            int r5 = r3.getTop()
            int r4 = r4 - r5
            r3.offsetTopAndBottom(r4)
            throw r2
        L23:
            int r4 = r3.getLeft()
            int r0 = r0 - r4
            r3.offsetLeftAndRight(r0)
            throw r2
    }

    @Override // p291o1.p0
    public final void k() {
            r8 = this;
            boolean r0 = r8.f68019c
            if (r0 == 0) goto L72
            boolean r0 = p312p1.q1.f68016j
            if (r0 != 0) goto L72
            java.lang.Class<android.view.View> r0 = android.view.View.class
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.Class<java.lang.Class> r2 = java.lang.Class.class
            r3 = 0
            r4 = 1
            boolean r5 = p312p1.q1.f68015h     // Catch: java.lang.Throwable -> L6d
            if (r5 != 0) goto L5c
            p312p1.q1.f68015h = r4     // Catch: java.lang.Throwable -> L6d
            java.lang.String r5 = "getDeclaredMethod"
            java.lang.Class[] r6 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L6d
            java.lang.Class r6 = r6.getClass()     // Catch: java.lang.Throwable -> L6d
            java.lang.Class[] r6 = new java.lang.Class[]{r1, r6}     // Catch: java.lang.Throwable -> L6d
            java.lang.reflect.Method r5 = r2.getDeclaredMethod(r5, r6)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r6 = "updateDisplayListIfDirty"
            java.lang.Class[] r7 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L6d
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7}     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r5 = r5.invoke(r0, r6)     // Catch: java.lang.Throwable -> L6d
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch: java.lang.Throwable -> L6d
            p312p1.q1.f68013f = r5     // Catch: java.lang.Throwable -> L6d
            java.lang.String r5 = "getDeclaredField"
            java.lang.Class[] r1 = new java.lang.Class[]{r1}     // Catch: java.lang.Throwable -> L6d
            java.lang.reflect.Method r1 = r2.getDeclaredMethod(r5, r1)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r2 = "mRecreateDisplayList"
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r1.invoke(r0, r2)     // Catch: java.lang.Throwable -> L6d
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0     // Catch: java.lang.Throwable -> L6d
            p312p1.q1.f68014g = r0     // Catch: java.lang.Throwable -> L6d
            java.lang.reflect.Method r0 = p312p1.q1.f68013f     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L55
            r0.setAccessible(r4)     // Catch: java.lang.Throwable -> L6d
        L55:
            java.lang.reflect.Field r0 = p312p1.q1.f68014g     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L5c
            r0.setAccessible(r4)     // Catch: java.lang.Throwable -> L6d
        L5c:
            java.lang.reflect.Field r0 = p312p1.q1.f68014g     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L63
            r0.setBoolean(r8, r4)     // Catch: java.lang.Throwable -> L6d
        L63:
            java.lang.reflect.Method r0 = p312p1.q1.f68013f     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L6f
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L6d
            r0.invoke(r8, r1)     // Catch: java.lang.Throwable -> L6d
            goto L6f
        L6d:
            p312p1.q1.f68016j = r4
        L6f:
            r8.setInvalidated(r3)
        L72:
            return
    }

    @Override // android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    public final void setCameraDistancePx(float r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.densityDpi
            float r0 = (float) r0
            float r2 = r2 * r0
            r1.setCameraDistance(r2)
            return
    }

    public void setFrameRate(float r1) {
            r0 = this;
            r0.f68020d = r1
            return
    }

    public void setFrameRateFromParent(boolean r1) {
            r0 = this;
            return
    }
}
