package H2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final H2.d.a f6030x = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f6034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f6035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f6036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f6037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f6038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f6039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f6040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6041k;
    public android.view.VelocityTracker l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f6042m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f6043n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6044o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f6045p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6046q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final android.widget.OverScroller f6047r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final H2.d.c f6048s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public android.view.View f6049t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6050u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final android.view.ViewGroup f6051v;
    public final H2.d.b w;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.animation.Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float r2) {
                r1 = this;
                r1 = 1065353216(0x3f800000, float:1.0)
                float r2 = r2 - r1
                float r0 = r2 * r2
                float r0 = r0 * r2
                float r0 = r0 * r2
                float r0 = r0 * r2
                float r0 = r0 + r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H2.d f6052a;

        public b(H2.d r1) {
                r0 = this;
                r0.<init>()
                r0.f6052a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                H2.d r1 = r1.f6052a
                r0 = 0
                r1.o(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        public abstract int a(android.view.View r1, int r2);

        public abstract int b(android.view.View r1, int r2);

        public int c(android.view.View r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        public int d() {
                r0 = this;
                r0 = 0
                return r0
        }

        public void e(int r1, int r2) {
                r0 = this;
                return
        }

        public void f() {
                r0 = this;
                return
        }

        public void g(android.view.View r1, int r2) {
                r0 = this;
                return
        }

        public abstract void h(int r1);

        public abstract void i(android.view.View r1, int r2, int r3);

        public abstract void j(android.view.View r1, float r2, float r3);

        public abstract boolean k(android.view.View r1, int r2);
    }

    static {
            H2.d$a r0 = new H2.d$a
            r0.<init>()
            H2.d.f6030x = r0
            return
    }

    public d(android.content.Context r2, android.view.ViewGroup r3, H2.d.c r4) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f6033c = r0
            H2.d$b r0 = new H2.d$b
            r0.<init>(r1)
            r1.w = r0
            if (r3 == 0) goto L54
            if (r4 == 0) goto L4c
            r1.f6051v = r3
            r1.f6048s = r4
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r2)
            android.content.res.Resources r4 = r2.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            float r4 = r4.density
            r0 = 1101004800(0x41a00000, float:20.0)
            float r4 = r4 * r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r4 = r4 + r0
            int r4 = (int) r4
            r1.f6045p = r4
            r1.f6044o = r4
            int r4 = r3.getScaledTouchSlop()
            r1.f6032b = r4
            int r4 = r3.getScaledMaximumFlingVelocity()
            float r4 = (float) r4
            r1.f6042m = r4
            int r3 = r3.getScaledMinimumFlingVelocity()
            float r3 = (float) r3
            r1.f6043n = r3
            android.widget.OverScroller r3 = new android.widget.OverScroller
            H2.d$a r4 = H2.d.f6030x
            r3.<init>(r2, r4)
            r1.f6047r = r3
            return
        L4c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Callback may not be null"
            r1.<init>(r2)
            throw r1
        L54:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Parent view may not be null"
            r1.<init>(r2)
            throw r1
    }

    public final void a() {
            r2 = this;
            r0 = -1
            r2.f6033c = r0
            float[] r0 = r2.f6034d
            if (r0 != 0) goto L8
            goto L2d
        L8:
            r1 = 0
            java.util.Arrays.fill(r0, r1)
            float[] r0 = r2.f6035e
            java.util.Arrays.fill(r0, r1)
            float[] r0 = r2.f6036f
            java.util.Arrays.fill(r0, r1)
            float[] r0 = r2.f6037g
            java.util.Arrays.fill(r0, r1)
            int[] r0 = r2.f6038h
            r1 = 0
            java.util.Arrays.fill(r0, r1)
            int[] r0 = r2.f6039i
            java.util.Arrays.fill(r0, r1)
            int[] r0 = r2.f6040j
            java.util.Arrays.fill(r0, r1)
            r2.f6041k = r1
        L2d:
            android.view.VelocityTracker r0 = r2.l
            if (r0 == 0) goto L37
            r0.recycle()
            r0 = 0
            r2.l = r0
        L37:
            return
    }

    public final void b(android.view.View r3, int r4) {
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
            android.view.ViewGroup r1 = r2.f6051v
            if (r0 != r1) goto L16
            r2.f6049t = r3
            r2.f6033c = r4
            H2.d$c r0 = r2.f6048s
            r0.g(r3, r4)
            r3 = 1
            r2.o(r3)
            return
        L16:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view ("
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r4 = ")"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public final boolean c(float r3, float r4, int r5, int r6) {
            r2 = this;
            float r3 = java.lang.Math.abs(r3)
            float r4 = java.lang.Math.abs(r4)
            int[] r0 = r2.f6038h
            r0 = r0[r5]
            r0 = r0 & r6
            if (r0 != r6) goto L4a
            int r0 = r2.f6046q
            r0 = r0 & r6
            if (r0 == 0) goto L4a
            int[] r0 = r2.f6040j
            r0 = r0[r5]
            r0 = r0 & r6
            if (r0 == r6) goto L4a
            int[] r0 = r2.f6039i
            r0 = r0[r5]
            r0 = r0 & r6
            if (r0 == r6) goto L4a
            int r0 = r2.f6032b
            float r0 = (float) r0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 > 0) goto L2e
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 > 0) goto L2e
            goto L4a
        L2e:
            r0 = 1056964608(0x3f000000, float:0.5)
            float r4 = r4 * r0
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 >= 0) goto L3a
            H2.d$c r4 = r2.f6048s
            r4.getClass()
        L3a:
            int[] r4 = r2.f6039i
            r4 = r4[r5]
            r4 = r4 & r6
            if (r4 != 0) goto L4a
            int r2 = r2.f6032b
            float r2 = (float) r2
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 <= 0) goto L4a
            r2 = 1
            return r2
        L4a:
            r2 = 0
            return r2
    }

    public final boolean d(android.view.View r4, float r5, float r6) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            goto L45
        L4:
            H2.d$c r1 = r3.f6048s
            int r4 = r1.c(r4)
            r2 = 1
            if (r4 <= 0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r0
        L10:
            int r1 = r1.d()
            if (r1 <= 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r0
        L19:
            if (r4 == 0) goto L29
            if (r1 == 0) goto L29
            float r5 = r5 * r5
            float r6 = r6 * r6
            float r6 = r6 + r5
            int r3 = r3.f6032b
            int r3 = r3 * r3
            float r3 = (float) r3
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L45
            goto L44
        L29:
            if (r4 == 0) goto L37
            float r4 = java.lang.Math.abs(r5)
            int r3 = r3.f6032b
            float r3 = (float) r3
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 <= 0) goto L45
            goto L44
        L37:
            if (r1 == 0) goto L45
            float r4 = java.lang.Math.abs(r6)
            int r3 = r3.f6032b
            float r3 = (float) r3
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 <= 0) goto L45
        L44:
            return r2
        L45:
            return r0
    }

    public final void e(int r5) {
            r4 = this;
            float[] r0 = r4.f6034d
            if (r0 == 0) goto L2c
            int r1 = r4.f6041k
            r2 = 1
            int r2 = r2 << r5
            r3 = r1 & r2
            if (r3 == 0) goto L2c
            r3 = 0
            r0[r5] = r3
            float[] r0 = r4.f6035e
            r0[r5] = r3
            float[] r0 = r4.f6036f
            r0[r5] = r3
            float[] r0 = r4.f6037g
            r0[r5] = r3
            int[] r0 = r4.f6038h
            r3 = 0
            r0[r5] = r3
            int[] r0 = r4.f6039i
            r0[r5] = r3
            int[] r0 = r4.f6040j
            r0[r5] = r3
            int r5 = ~r2
            r5 = r5 & r1
            r4.f6041k = r5
        L2c:
            return
    }

    public final int f(int r4, int r5, int r6) {
            r3 = this;
            if (r4 != 0) goto L4
            r3 = 0
            return r3
        L4:
            android.view.ViewGroup r3 = r3.f6051v
            int r3 = r3.getWidth()
            int r0 = r3 / 2
            int r1 = java.lang.Math.abs(r4)
            float r1 = (float) r1
            float r3 = (float) r3
            float r1 = r1 / r3
            r3 = 1065353216(0x3f800000, float:1.0)
            float r1 = java.lang.Math.min(r3, r1)
            float r0 = (float) r0
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 - r2
            r2 = 1055999547(0x3ef1463b, float:0.47123894)
            float r1 = r1 * r2
            double r1 = (double) r1
            double r1 = java.lang.Math.sin(r1)
            float r1 = (float) r1
            float r1 = r1 * r0
            float r1 = r1 + r0
            int r5 = java.lang.Math.abs(r5)
            if (r5 <= 0) goto L3f
            float r3 = (float) r5
            float r1 = r1 / r3
            float r3 = java.lang.Math.abs(r1)
            r4 = 1148846080(0x447a0000, float:1000.0)
            float r3 = r3 * r4
            int r3 = java.lang.Math.round(r3)
            int r3 = r3 * 4
            goto L4b
        L3f:
            int r4 = java.lang.Math.abs(r4)
            float r4 = (float) r4
            float r5 = (float) r6
            float r4 = r4 / r5
            float r4 = r4 + r3
            r3 = 1132462080(0x43800000, float:256.0)
            float r4 = r4 * r3
            int r3 = (int) r4
        L4b:
            r4 = 600(0x258, float:8.41E-43)
            int r3 = java.lang.Math.min(r3, r4)
            return r3
    }

    public final boolean g() {
            r10 = this;
            int r0 = r10.f6031a
            r1 = 0
            r2 = 2
            if (r0 != r2) goto L5c
            android.widget.OverScroller r0 = r10.f6047r
            boolean r3 = r0.computeScrollOffset()
            int r4 = r0.getCurrX()
            int r5 = r0.getCurrY()
            android.view.View r6 = r10.f6049t
            int r6 = r6.getLeft()
            int r6 = r4 - r6
            android.view.View r7 = r10.f6049t
            int r7 = r7.getTop()
            int r7 = r5 - r7
            if (r6 == 0) goto L2d
            android.view.View r8 = r10.f6049t
            java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
            r8.offsetLeftAndRight(r6)
        L2d:
            if (r7 == 0) goto L36
            android.view.View r8 = r10.f6049t
            java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
            r8.offsetTopAndBottom(r7)
        L36:
            if (r6 != 0) goto L3a
            if (r7 == 0) goto L41
        L3a:
            H2.d$c r6 = r10.f6048s
            android.view.View r7 = r10.f6049t
            r6.i(r7, r4, r5)
        L41:
            if (r3 == 0) goto L53
            int r6 = r0.getFinalX()
            if (r4 != r6) goto L53
            int r4 = r0.getFinalY()
            if (r5 != r4) goto L53
            r0.abortAnimation()
            r3 = r1
        L53:
            if (r3 != 0) goto L5c
            H2.d$b r0 = r10.w
            android.view.ViewGroup r3 = r10.f6051v
            r3.post(r0)
        L5c:
            int r10 = r10.f6031a
            if (r10 != r2) goto L62
            r10 = 1
            return r10
        L62:
            return r1
    }

    public final android.view.View h(int r5, int r6) {
            r4 = this;
            android.view.ViewGroup r0 = r4.f6051v
            int r1 = r0.getChildCount()
            int r1 = r1 + (-1)
        L8:
            if (r1 < 0) goto L2f
            H2.d$c r2 = r4.f6048s
            r2.getClass()
            android.view.View r2 = r0.getChildAt(r1)
            int r3 = r2.getLeft()
            if (r5 < r3) goto L2c
            int r3 = r2.getRight()
            if (r5 >= r3) goto L2c
            int r3 = r2.getTop()
            if (r6 < r3) goto L2c
            int r3 = r2.getBottom()
            if (r6 >= r3) goto L2c
            return r2
        L2c:
            int r1 = r1 + (-1)
            goto L8
        L2f:
            r4 = 0
            return r4
    }

    public final boolean i(int r11, int r12, int r13, int r14) {
            r10 = this;
            android.view.View r0 = r10.f6049t
            int r2 = r0.getLeft()
            android.view.View r0 = r10.f6049t
            int r3 = r0.getTop()
            int r4 = r11 - r2
            int r5 = r12 - r3
            android.widget.OverScroller r1 = r10.f6047r
            r11 = 0
            if (r4 != 0) goto L1e
            if (r5 != 0) goto L1e
            r1.abortAnimation()
            r10.o(r11)
            return r11
        L1e:
            android.view.View r12 = r10.f6049t
            float r0 = r10.f6043n
            int r0 = (int) r0
            float r6 = r10.f6042m
            int r6 = (int) r6
            int r7 = java.lang.Math.abs(r13)
            if (r7 >= r0) goto L2e
            r13 = r11
            goto L35
        L2e:
            if (r7 <= r6) goto L35
            if (r13 <= 0) goto L34
            r13 = r6
            goto L35
        L34:
            int r13 = -r6
        L35:
            float r0 = r10.f6043n
            int r0 = (int) r0
            int r7 = java.lang.Math.abs(r14)
            if (r7 >= r0) goto L40
            r14 = r11
            goto L47
        L40:
            if (r7 <= r6) goto L47
            if (r14 <= 0) goto L46
            r14 = r6
            goto L47
        L46:
            int r14 = -r6
        L47:
            int r11 = java.lang.Math.abs(r4)
            int r0 = java.lang.Math.abs(r5)
            int r6 = java.lang.Math.abs(r13)
            int r7 = java.lang.Math.abs(r14)
            int r8 = r6 + r7
            int r9 = r11 + r0
            if (r13 == 0) goto L61
            float r11 = (float) r6
            float r6 = (float) r8
        L5f:
            float r11 = r11 / r6
            goto L64
        L61:
            float r11 = (float) r11
            float r6 = (float) r9
            goto L5f
        L64:
            if (r14 == 0) goto L6a
            float r0 = (float) r7
            float r6 = (float) r8
        L68:
            float r0 = r0 / r6
            goto L6d
        L6a:
            float r0 = (float) r0
            float r6 = (float) r9
            goto L68
        L6d:
            H2.d$c r6 = r10.f6048s
            int r12 = r6.c(r12)
            int r12 = r10.f(r4, r13, r12)
            int r13 = r6.d()
            int r13 = r10.f(r5, r14, r13)
            float r12 = (float) r12
            float r12 = r12 * r11
            float r11 = (float) r13
            float r11 = r11 * r0
            float r11 = r11 + r12
            int r6 = (int) r11
            r1.startScroll(r2, r3, r4, r5, r6)
            r11 = 2
            r10.o(r11)
            r10 = 1
            return r10
    }

    public final void j(android.view.MotionEvent r11) {
            r10 = this;
            r0 = 1
            int r1 = r11.getActionMasked()
            int r2 = r11.getActionIndex()
            if (r1 != 0) goto Le
            r10.a()
        Le:
            android.view.VelocityTracker r3 = r10.l
            if (r3 != 0) goto L18
            android.view.VelocityTracker r3 = android.view.VelocityTracker.obtain()
            r10.l = r3
        L18:
            android.view.VelocityTracker r3 = r10.l
            r3.addMovement(r11)
            H2.d$c r3 = r10.f6048s
            r4 = 0
            if (r1 == 0) goto L1ae
            if (r1 == r0) goto L1a3
            r5 = 2
            if (r1 == r5) goto Le0
            r5 = 3
            if (r1 == r5) goto Lc7
            r5 = 5
            if (r1 == r5) goto L75
            r3 = 6
            if (r1 == r3) goto L32
            goto L1d2
        L32:
            int r1 = r11.getPointerId(r2)
            int r2 = r10.f6031a
            if (r2 != r0) goto L71
            int r2 = r10.f6033c
            if (r1 != r2) goto L71
            int r2 = r11.getPointerCount()
        L42:
            r3 = -1
            if (r4 >= r2) goto L6b
            int r5 = r11.getPointerId(r4)
            int r6 = r10.f6033c
            if (r5 != r6) goto L4e
            goto L69
        L4e:
            float r6 = r11.getX(r4)
            float r7 = r11.getY(r4)
            int r6 = (int) r6
            int r7 = (int) r7
            android.view.View r6 = r10.h(r6, r7)
            android.view.View r7 = r10.f6049t
            if (r6 != r7) goto L69
            boolean r5 = r10.s(r7, r5)
            if (r5 == 0) goto L69
            int r11 = r10.f6033c
            goto L6c
        L69:
            int r4 = r4 + r0
            goto L42
        L6b:
            r11 = r3
        L6c:
            if (r11 != r3) goto L71
            r10.k()
        L71:
            r10.e(r1)
            return
        L75:
            int r1 = r11.getPointerId(r2)
            float r5 = r11.getX(r2)
            float r11 = r11.getY(r2)
            r10.m(r5, r11, r1)
            int r2 = r10.f6031a
            if (r2 != 0) goto L9e
            int r0 = (int) r5
            int r11 = (int) r11
            android.view.View r11 = r10.h(r0, r11)
            r10.s(r11, r1)
            int[] r11 = r10.f6038h
            r11 = r11[r1]
            int r10 = r10.f6046q
            r10 = r10 & r11
            if (r10 == 0) goto L1d2
            r3.f()
            return
        L9e:
            int r2 = (int) r5
            int r11 = (int) r11
            android.view.View r3 = r10.f6049t
            if (r3 != 0) goto La5
            goto Lbe
        La5:
            int r5 = r3.getLeft()
            if (r2 < r5) goto Lbe
            int r5 = r3.getRight()
            if (r2 >= r5) goto Lbe
            int r2 = r3.getTop()
            if (r11 < r2) goto Lbe
            int r2 = r3.getBottom()
            if (r11 >= r2) goto Lbe
            goto Lbf
        Lbe:
            r0 = r4
        Lbf:
            if (r0 == 0) goto L1d2
            android.view.View r11 = r10.f6049t
            r10.s(r11, r1)
            return
        Lc7:
            int r11 = r10.f6031a
            if (r11 != r0) goto Ldc
            r10.f6050u = r0
            android.view.View r11 = r10.f6049t
            r1 = 0
            r3.j(r11, r1, r1)
            r10.f6050u = r4
            int r11 = r10.f6031a
            if (r11 != r0) goto Ldc
            r10.o(r4)
        Ldc:
            r10.a()
            return
        Le0:
            int r1 = r10.f6031a
            if (r1 != r0) goto L156
            int r1 = r10.f6033c
            int r2 = r10.f6041k
            int r5 = r0 << r1
            r2 = r2 & r5
            if (r2 == 0) goto Lee
            goto Lef
        Lee:
            r0 = r4
        Lef:
            if (r0 != 0) goto Lf3
            goto L1d2
        Lf3:
            int r0 = r11.findPointerIndex(r1)
            float r1 = r11.getX(r0)
            float r0 = r11.getY(r0)
            float[] r2 = r10.f6036f
            int r4 = r10.f6033c
            r2 = r2[r4]
            float r1 = r1 - r2
            int r1 = (int) r1
            float[] r2 = r10.f6037g
            r2 = r2[r4]
            float r0 = r0 - r2
            int r0 = (int) r0
            android.view.View r2 = r10.f6049t
            int r2 = r2.getLeft()
            int r2 = r2 + r1
            android.view.View r4 = r10.f6049t
            int r4 = r4.getTop()
            int r4 = r4 + r0
            android.view.View r5 = r10.f6049t
            int r5 = r5.getLeft()
            android.view.View r6 = r10.f6049t
            int r6 = r6.getTop()
            if (r1 == 0) goto L138
            android.view.View r7 = r10.f6049t
            int r2 = r3.a(r7, r2)
            android.view.View r7 = r10.f6049t
            int r5 = r2 - r5
            java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
            r7.offsetLeftAndRight(r5)
        L138:
            if (r0 == 0) goto L149
            android.view.View r5 = r10.f6049t
            int r4 = r3.b(r5, r4)
            android.view.View r5 = r10.f6049t
            int r6 = r4 - r6
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            r5.offsetTopAndBottom(r6)
        L149:
            if (r1 != 0) goto L14d
            if (r0 == 0) goto L152
        L14d:
            android.view.View r0 = r10.f6049t
            r3.i(r0, r2, r4)
        L152:
            r10.n(r11)
            return
        L156:
            int r1 = r11.getPointerCount()
            r2 = r4
        L15b:
            if (r2 >= r1) goto L19f
            int r3 = r11.getPointerId(r2)
            int r5 = r10.f6041k
            int r6 = r0 << r3
            r5 = r5 & r6
            if (r5 == 0) goto L16a
            r5 = r0
            goto L16b
        L16a:
            r5 = r4
        L16b:
            if (r5 != 0) goto L16e
            goto L19d
        L16e:
            float r5 = r11.getX(r2)
            float r6 = r11.getY(r2)
            float[] r7 = r10.f6034d
            r7 = r7[r3]
            float r7 = r5 - r7
            float[] r8 = r10.f6035e
            r8 = r8[r3]
            float r8 = r6 - r8
            r10.l(r7, r8, r3)
            int r9 = r10.f6031a
            if (r9 != r0) goto L18a
            goto L19f
        L18a:
            int r5 = (int) r5
            int r6 = (int) r6
            android.view.View r5 = r10.h(r5, r6)
            boolean r6 = r10.d(r5, r7, r8)
            if (r6 == 0) goto L19d
            boolean r3 = r10.s(r5, r3)
            if (r3 == 0) goto L19d
            goto L19f
        L19d:
            int r2 = r2 + r0
            goto L15b
        L19f:
            r10.n(r11)
            return
        L1a3:
            int r11 = r10.f6031a
            if (r11 != r0) goto L1aa
            r10.k()
        L1aa:
            r10.a()
            return
        L1ae:
            float r0 = r11.getX()
            float r1 = r11.getY()
            int r11 = r11.getPointerId(r4)
            int r2 = (int) r0
            int r4 = (int) r1
            android.view.View r2 = r10.h(r2, r4)
            r10.m(r0, r1, r11)
            r10.s(r2, r11)
            int[] r0 = r10.f6038h
            r11 = r0[r11]
            int r10 = r10.f6046q
            r10 = r10 & r11
            if (r10 == 0) goto L1d2
            r3.f()
        L1d2:
            return
    }

    public final void k() {
            r6 = this;
            android.view.VelocityTracker r0 = r6.l
            float r1 = r6.f6042m
            r2 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r2, r1)
            android.view.VelocityTracker r0 = r6.l
            int r2 = r6.f6033c
            float r0 = r0.getXVelocity(r2)
            float r2 = r6.f6043n
            float r3 = java.lang.Math.abs(r0)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            r4 = 0
            if (r2 >= 0) goto L1e
            r0 = r4
            goto L29
        L1e:
            int r2 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r2 <= 0) goto L29
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L28
            r0 = r1
            goto L29
        L28:
            float r0 = -r1
        L29:
            android.view.VelocityTracker r2 = r6.l
            int r3 = r6.f6033c
            float r2 = r2.getYVelocity(r3)
            float r3 = r6.f6043n
            float r5 = java.lang.Math.abs(r2)
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 >= 0) goto L3d
            r1 = r4
            goto L49
        L3d:
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r3 <= 0) goto L48
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L46
            goto L49
        L46:
            float r1 = -r1
            goto L49
        L48:
            r1 = r2
        L49:
            r2 = 1
            r6.f6050u = r2
            H2.d$c r3 = r6.f6048s
            android.view.View r4 = r6.f6049t
            r3.j(r4, r0, r1)
            r0 = 0
            r6.f6050u = r0
            int r1 = r6.f6031a
            if (r1 != r2) goto L5d
            r6.o(r0)
        L5d:
            return
    }

    public final void l(float r3, float r4, int r5) {
            r2 = this;
            r0 = 1
            boolean r0 = r2.c(r3, r4, r5, r0)
            r1 = 4
            boolean r1 = r2.c(r4, r3, r5, r1)
            if (r1 == 0) goto Le
            r0 = r0 | 4
        Le:
            r1 = 2
            boolean r1 = r2.c(r3, r4, r5, r1)
            if (r1 == 0) goto L17
            r0 = r0 | 2
        L17:
            r1 = 8
            boolean r3 = r2.c(r4, r3, r5, r1)
            if (r3 == 0) goto L21
            r0 = r0 | 8
        L21:
            if (r0 == 0) goto L2f
            int[] r3 = r2.f6039i
            r4 = r3[r5]
            r4 = r4 | r0
            r3[r5] = r4
            H2.d$c r2 = r2.f6048s
            r2.e(r0, r5)
        L2f:
            return
    }

    public final void m(float r11, float r12, int r13) {
            r10 = this;
            float[] r0 = r10.f6034d
            r1 = 0
            if (r0 == 0) goto L8
            int r2 = r0.length
            if (r2 > r13) goto L50
        L8:
            int r2 = r13 + 1
            float[] r3 = new float[r2]
            float[] r4 = new float[r2]
            float[] r5 = new float[r2]
            float[] r6 = new float[r2]
            int[] r7 = new int[r2]
            int[] r8 = new int[r2]
            int[] r2 = new int[r2]
            if (r0 == 0) goto L42
            int r9 = r0.length
            java.lang.System.arraycopy(r0, r1, r3, r1, r9)
            float[] r0 = r10.f6035e
            int r9 = r0.length
            java.lang.System.arraycopy(r0, r1, r4, r1, r9)
            float[] r0 = r10.f6036f
            int r9 = r0.length
            java.lang.System.arraycopy(r0, r1, r5, r1, r9)
            float[] r0 = r10.f6037g
            int r9 = r0.length
            java.lang.System.arraycopy(r0, r1, r6, r1, r9)
            int[] r0 = r10.f6038h
            int r9 = r0.length
            java.lang.System.arraycopy(r0, r1, r7, r1, r9)
            int[] r0 = r10.f6039i
            int r9 = r0.length
            java.lang.System.arraycopy(r0, r1, r8, r1, r9)
            int[] r0 = r10.f6040j
            int r9 = r0.length
            java.lang.System.arraycopy(r0, r1, r2, r1, r9)
        L42:
            r10.f6034d = r3
            r10.f6035e = r4
            r10.f6036f = r5
            r10.f6037g = r6
            r10.f6038h = r7
            r10.f6039i = r8
            r10.f6040j = r2
        L50:
            float[] r0 = r10.f6034d
            float[] r2 = r10.f6036f
            r2[r13] = r11
            r0[r13] = r11
            float[] r0 = r10.f6035e
            float[] r2 = r10.f6037g
            r2[r13] = r12
            r0[r13] = r12
            int[] r0 = r10.f6038h
            int r11 = (int) r11
            int r12 = (int) r12
            android.view.ViewGroup r2 = r10.f6051v
            int r3 = r2.getLeft()
            int r4 = r10.f6044o
            int r3 = r3 + r4
            r4 = 1
            if (r11 >= r3) goto L71
            r1 = r4
        L71:
            int r3 = r2.getTop()
            int r5 = r10.f6044o
            int r3 = r3 + r5
            if (r12 >= r3) goto L7c
            r1 = r1 | 4
        L7c:
            int r3 = r2.getRight()
            int r5 = r10.f6044o
            int r3 = r3 - r5
            if (r11 <= r3) goto L87
            r1 = r1 | 2
        L87:
            int r11 = r2.getBottom()
            int r2 = r10.f6044o
            int r11 = r11 - r2
            if (r12 <= r11) goto L92
            r1 = r1 | 8
        L92:
            r0[r13] = r1
            int r11 = r10.f6041k
            int r12 = r4 << r13
            r11 = r11 | r12
            r10.f6041k = r11
            return
    }

    public final void n(android.view.MotionEvent r7) {
            r6 = this;
            int r0 = r7.getPointerCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L25
            int r2 = r7.getPointerId(r1)
            int r3 = r6.f6041k
            r4 = 1
            int r4 = r4 << r2
            r3 = r3 & r4
            if (r3 == 0) goto L22
            float r3 = r7.getX(r1)
            float r4 = r7.getY(r1)
            float[] r5 = r6.f6036f
            r5[r2] = r3
            float[] r3 = r6.f6037g
            r3[r2] = r4
        L22:
            int r1 = r1 + 1
            goto L5
        L25:
            return
    }

    public final void o(int r3) {
            r2 = this;
            H2.d$b r0 = r2.w
            android.view.ViewGroup r1 = r2.f6051v
            r1.removeCallbacks(r0)
            int r0 = r2.f6031a
            if (r0 == r3) goto L19
            r2.f6031a = r3
            H2.d$c r0 = r2.f6048s
            r0.h(r3)
            int r3 = r2.f6031a
            if (r3 != 0) goto L19
            r3 = 0
            r2.f6049t = r3
        L19:
            return
    }

    public final boolean p(int r4, int r5) {
            r3 = this;
            boolean r0 = r3.f6050u
            if (r0 == 0) goto L1b
            android.view.VelocityTracker r0 = r3.l
            int r1 = r3.f6033c
            float r0 = r0.getXVelocity(r1)
            int r0 = (int) r0
            android.view.VelocityTracker r1 = r3.l
            int r2 = r3.f6033c
            float r1 = r1.getYVelocity(r2)
            int r1 = (int) r1
            boolean r3 = r3.i(r4, r5, r0, r1)
            return r3
        L1b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased"
            r3.<init>(r4)
            throw r3
    }

    public final boolean q(android.view.MotionEvent r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            int r2 = r1.getActionMasked()
            int r3 = r1.getActionIndex()
            if (r2 != 0) goto L11
            r0.a()
        L11:
            android.view.VelocityTracker r4 = r0.l
            if (r4 != 0) goto L1b
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r0.l = r4
        L1b:
            android.view.VelocityTracker r4 = r0.l
            r4.addMovement(r1)
            r4 = 1
            r5 = 2
            r6 = 0
            H2.d$c r7 = r0.f6048s
            if (r2 == 0) goto Lf9
            if (r2 == r4) goto Lf5
            if (r2 == r5) goto L71
            r8 = 3
            if (r2 == r8) goto Lf5
            r8 = 5
            if (r2 == r8) goto L3f
            r5 = 6
            if (r2 == r5) goto L36
            goto L125
        L36:
            int r1 = r1.getPointerId(r3)
            r0.e(r1)
            goto L125
        L3f:
            int r2 = r1.getPointerId(r3)
            float r8 = r1.getX(r3)
            float r1 = r1.getY(r3)
            r0.m(r8, r1, r2)
            int r3 = r0.f6031a
            if (r3 != 0) goto L60
            int[] r1 = r0.f6038h
            r1 = r1[r2]
            int r2 = r0.f6046q
            r1 = r1 & r2
            if (r1 == 0) goto L125
            r7.f()
            goto L125
        L60:
            if (r3 != r5) goto L125
            int r3 = (int) r8
            int r1 = (int) r1
            android.view.View r1 = r0.h(r3, r1)
            android.view.View r3 = r0.f6049t
            if (r1 != r3) goto L125
            r0.s(r1, r2)
            goto L125
        L71:
            float[] r2 = r0.f6034d
            if (r2 == 0) goto L125
            float[] r2 = r0.f6035e
            if (r2 != 0) goto L7b
            goto L125
        L7b:
            int r2 = r1.getPointerCount()
            r3 = r6
        L80:
            if (r3 >= r2) goto Lf1
            int r5 = r1.getPointerId(r3)
            int r8 = r0.f6041k
            int r9 = r4 << r5
            r8 = r8 & r9
            if (r8 == 0) goto Lee
            float r8 = r1.getX(r3)
            float r9 = r1.getY(r3)
            float[] r10 = r0.f6034d
            r10 = r10[r5]
            float r10 = r8 - r10
            float[] r11 = r0.f6035e
            r11 = r11[r5]
            float r11 = r9 - r11
            int r8 = (int) r8
            int r9 = (int) r9
            android.view.View r8 = r0.h(r8, r9)
            if (r8 == 0) goto Lb1
            boolean r9 = r0.d(r8, r10, r11)
            if (r9 == 0) goto Lb1
            r9 = r4
            goto Lb2
        Lb1:
            r9 = r6
        Lb2:
            if (r9 == 0) goto Ldd
            int r12 = r8.getLeft()
            int r13 = (int) r10
            int r13 = r13 + r12
            int r13 = r7.a(r8, r13)
            int r14 = r8.getTop()
            int r15 = (int) r11
            int r15 = r15 + r14
            int r15 = r7.b(r8, r15)
            int r16 = r7.c(r8)
            int r17 = r7.d()
            if (r16 == 0) goto Ld6
            if (r16 <= 0) goto Ldd
            if (r13 != r12) goto Ldd
        Ld6:
            if (r17 == 0) goto Lf1
            if (r17 <= 0) goto Ldd
            if (r15 != r14) goto Ldd
            goto Lf1
        Ldd:
            r0.l(r10, r11, r5)
            int r10 = r0.f6031a
            if (r10 != r4) goto Le5
            goto Lf1
        Le5:
            if (r9 == 0) goto Lee
            boolean r5 = r0.s(r8, r5)
            if (r5 == 0) goto Lee
            goto Lf1
        Lee:
            int r3 = r3 + 1
            goto L80
        Lf1:
            r18.n(r19)
            goto L125
        Lf5:
            r0.a()
            goto L125
        Lf9:
            float r2 = r1.getX()
            float r3 = r1.getY()
            int r1 = r1.getPointerId(r6)
            r0.m(r2, r3, r1)
            int r2 = (int) r2
            int r3 = (int) r3
            android.view.View r2 = r0.h(r2, r3)
            android.view.View r3 = r0.f6049t
            if (r2 != r3) goto L119
            int r3 = r0.f6031a
            if (r3 != r5) goto L119
            r0.s(r2, r1)
        L119:
            int[] r2 = r0.f6038h
            r1 = r2[r1]
            int r2 = r0.f6046q
            r1 = r1 & r2
            if (r1 == 0) goto L125
            r7.f()
        L125:
            int r0 = r0.f6031a
            if (r0 != r4) goto L12a
            return r4
        L12a:
            return r6
    }

    public final boolean r(android.view.View r1, int r2, int r3) {
            r0 = this;
            r0.f6049t = r1
            r1 = -1
            r0.f6033c = r1
            r1 = 0
            boolean r1 = r0.i(r2, r3, r1, r1)
            if (r1 != 0) goto L17
            int r2 = r0.f6031a
            if (r2 != 0) goto L17
            android.view.View r2 = r0.f6049t
            if (r2 == 0) goto L17
            r2 = 0
            r0.f6049t = r2
        L17:
            return r1
    }

    public final boolean s(android.view.View r3, int r4) {
            r2 = this;
            android.view.View r0 = r2.f6049t
            r1 = 1
            if (r3 != r0) goto La
            int r0 = r2.f6033c
            if (r0 != r4) goto La
            return r1
        La:
            if (r3 == 0) goto L1a
            H2.d$c r0 = r2.f6048s
            boolean r0 = r0.k(r3, r4)
            if (r0 == 0) goto L1a
            r2.f6033c = r4
            r2.b(r3, r4)
            return r1
        L1a:
            r2 = 0
            return r2
    }
}
