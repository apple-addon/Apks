package androidx.swiperefreshlayout.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SwipeRefreshLayout extends android.view.ViewGroup implements p468x2.InterfaceC6768l {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final int[] f33849n0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f33850H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f33851L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f33852M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f33853Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final android.view.animation.DecelerateInterpolator f33854T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p395t5.a f33855U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f33856V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f33857W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.view.View f33858a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f33859a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f f33860b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f33861b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33862c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f33863c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33864d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p395t5.d f33865d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33866e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public p395t5.e f33867e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f33868f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public p395t5.f f33869f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p468x2.C6772p f33870g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public p395t5.g f33871g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p468x2.C6769m f33872h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public p395t5.g f33873h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f33874i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f33875j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f33876j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f33877k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout.a f33878k0;
    public boolean l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout.c f33879l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final androidx.swiperefreshlayout.widget.SwipeRefreshLayout.d f33880m0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f33881x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f33882y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.animation.Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout f33883a;

        public a(androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f33883a = r1
                return
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(android.view.animation.Animation r2) {
                r1 = this;
                androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r1.f33883a
                boolean r2 = r1.f33862c
                if (r2 == 0) goto L26
                t5.d r2 = r1.f33865d0
                r0 = 255(0xff, float:3.57E-43)
                r2.setAlpha(r0)
                t5.d r2 = r1.f33865d0
                r2.start()
                boolean r2 = r1.f33874i0
                if (r2 == 0) goto L1d
                androidx.swiperefreshlayout.widget.SwipeRefreshLayout$f r2 = r1.f33860b
                if (r2 == 0) goto L1d
                r2.a()
            L1d:
                t5.a r2 = r1.f33855U
                int r2 = r2.getTop()
                r1.f33882y = r2
                return
            L26:
                r1.f()
                return
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(android.view.animation.Animation r1) {
                r0 = this;
                return
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(android.view.animation.Animation r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.animation.Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout f33884a;

        public b(androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f33884a = r1
                return
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(android.view.animation.Animation r3) {
                r2 = this;
                androidx.swiperefreshlayout.widget.SwipeRefreshLayout r2 = r2.f33884a
                r2.getClass()
                t5.f r3 = new t5.f
                r3.<init>(r2)
                r2.f33869f0 = r3
                r0 = 150(0x96, double:7.4E-322)
                r3.setDuration(r0)
                t5.a r3 = r2.f33855U
                r0 = 0
                r3.f76064a = r0
                r3.clearAnimation()
                t5.a r3 = r2.f33855U
                t5.f r2 = r2.f33869f0
                r3.startAnimation(r2)
                return
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(android.view.animation.Animation r1) {
                r0 = this;
                return
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(android.view.animation.Animation r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends android.view.animation.Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout f33885a;

        public c(androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1) {
                r0 = this;
                r0.f33885a = r1
                r0.<init>()
                return
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float r2, android.view.animation.Transformation r3) {
                r1 = this;
                androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1 = r1.f33885a
                int r3 = r1.f33861b0
                int r0 = r1.f33859a0
                int r0 = java.lang.Math.abs(r0)
                int r3 = r3 - r0
                int r0 = r1.f33857W
                int r3 = r3 - r0
                float r3 = (float) r3
                float r3 = r3 * r2
                int r3 = (int) r3
                int r0 = r0 + r3
                t5.a r3 = r1.f33855U
                int r3 = r3.getTop()
                int r0 = r0 - r3
                r1.setTargetOffsetTopAndBottom(r0)
                t5.d r1 = r1.f33865d0
                r3 = 1065353216(0x3f800000, float:1.0)
                float r3 = r3 - r2
                t5.d$a r2 = r1.f76072a
                float r0 = r2.f76092p
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r0 == 0) goto L2b
                r2.f76092p = r3
            L2b:
                r1.invalidateSelf()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends android.view.animation.Animation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.swiperefreshlayout.widget.SwipeRefreshLayout f33886a;

        public d(androidx.swiperefreshlayout.widget.SwipeRefreshLayout r1) {
                r0 = this;
                r0.f33886a = r1
                r0.<init>()
                return
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float r1, android.view.animation.Transformation r2) {
                r0 = this;
                androidx.swiperefreshlayout.widget.SwipeRefreshLayout r0 = r0.f33886a
                r0.e(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        void a();
    }

    static {
            r0 = 16842766(0x101000e, float:2.3693597E-38)
            int[] r0 = new int[]{r0}
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f33849n0 = r0
            return
    }

    public SwipeRefreshLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public SwipeRefreshLayout(android.content.Context r7, android.util.AttributeSet r8) {
            r6 = this;
            r6.<init>(r7, r8)
            r0 = 0
            r6.f33862c = r0
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r6.f33866e = r1
            r1 = 2
            int[] r2 = new int[r1]
            r6.f33875j = r2
            int[] r1 = new int[r1]
            r6.f33877k = r1
            r1 = -1
            r6.f33853Q = r1
            r6.f33856V = r1
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a r1 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a
            r1.<init>(r6)
            r6.f33878k0 = r1
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout$c r1 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$c
            r1.<init>(r6)
            r6.f33879l0 = r1
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout$d r1 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$d
            r1.<init>(r6)
            r6.f33880m0 = r1
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r7)
            int r1 = r1.getScaledTouchSlop()
            r6.f33864d = r1
            android.content.res.Resources r1 = r6.getResources()
            r2 = 17694721(0x10e0001, float:2.6081284E-38)
            int r1 = r1.getInteger(r2)
            r6.f33881x = r1
            r6.setWillNotDraw(r0)
            android.view.animation.DecelerateInterpolator r1 = new android.view.animation.DecelerateInterpolator
            r2 = 1073741824(0x40000000, float:2.0)
            r1.<init>(r2)
            r6.f33854T = r1
            android.content.res.Resources r1 = r6.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r2 = r1.density
            r3 = 1109393408(0x42200000, float:40.0)
            float r2 = r2 * r3
            int r2 = (int) r2
            r6.f33876j0 = r2
            t5.a r2 = new t5.a
            android.content.Context r3 = r6.getContext()
            r2.<init>(r3)
            android.content.Context r3 = r2.getContext()
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            android.graphics.drawable.ShapeDrawable r4 = new android.graphics.drawable.ShapeDrawable
            android.graphics.drawable.shapes.OvalShape r5 = new android.graphics.drawable.shapes.OvalShape
            r5.<init>()
            r4.<init>(r5)
            r5 = 1082130432(0x40800000, float:4.0)
            float r3 = r3 * r5
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            x2.E.d.k(r2, r3)
            android.graphics.Paint r3 = r4.getPaint()
            r5 = -328966(0xfffffffffffafafa, float:NaN)
            r3.setColor(r5)
            r2.setBackground(r4)
            r6.f33855U = r2
            t5.d r2 = new t5.d
            android.content.Context r3 = r6.getContext()
            r2.<init>(r3)
            r6.f33865d0 = r2
            r3 = 1
            r2.c(r3)
            t5.a r2 = r6.f33855U
            t5.d r4 = r6.f33865d0
            r2.setImageDrawable(r4)
            t5.a r2 = r6.f33855U
            r4 = 8
            r2.setVisibility(r4)
            t5.a r2 = r6.f33855U
            r6.addView(r2)
            r6.setChildrenDrawingOrderEnabled(r3)
            r2 = 1115684864(0x42800000, float:64.0)
            float r1 = r1.density
            float r1 = r1 * r2
            int r1 = (int) r1
            r6.f33861b0 = r1
            float r1 = (float) r1
            r6.f33866e = r1
            x2.p r1 = new x2.p
            r1.<init>()
            r6.f33870g = r1
            x2.m r1 = new x2.m
            r1.<init>(r6)
            r6.f33872h = r1
            r6.setNestedScrollingEnabled(r3)
            int r1 = r6.f33876j0
            int r1 = -r1
            r6.f33882y = r1
            r6.f33859a0 = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r6.e(r1)
            int[] r1 = androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f33849n0
            android.content.res.TypedArray r7 = r7.obtainStyledAttributes(r8, r1)
            boolean r8 = r7.getBoolean(r0, r3)
            r6.setEnabled(r8)
            r7.recycle()
            return
    }

    private void setColorViewAlpha(int r2) {
            r1 = this;
            t5.a r0 = r1.f33855U
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            r0.setAlpha(r2)
            t5.d r1 = r1.f33865d0
            r1.setAlpha(r2)
            return
    }

    public final boolean a() {
            r2 = this;
            android.view.View r2 = r2.f33858a
            boolean r0 = r2 instanceof android.widget.ListView
            r1 = -1
            if (r0 == 0) goto Le
            android.widget.ListView r2 = (android.widget.ListView) r2
            boolean r2 = r2.canScrollList(r1)
            return r2
        Le:
            boolean r2 = r2.canScrollVertically(r1)
            return r2
    }

    public final void b() {
            r3 = this;
            android.view.View r0 = r3.f33858a
            if (r0 != 0) goto L1d
            r0 = 0
        L5:
            int r1 = r3.getChildCount()
            if (r0 >= r1) goto L1d
            android.view.View r1 = r3.getChildAt(r0)
            t5.a r2 = r3.f33855U
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L1a
            r3.f33858a = r1
            return
        L1a:
            int r0 = r0 + 1
            goto L5
        L1d:
            return
    }

    public final void c(float r5) {
            r4 = this;
            float r0 = r4.f33866e
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 <= 0) goto Lb
            r5 = 1
            r4.g(r5, r5)
            return
        Lb:
            r5 = 0
            r4.f33862c = r5
            t5.d r0 = r4.f33865d0
            t5.d$a r1 = r0.f76072a
            r2 = 0
            r1.f76082e = r2
            r1.f76083f = r2
            r0.invalidateSelf()
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout$b r0 = new androidx.swiperefreshlayout.widget.SwipeRefreshLayout$b
            r0.<init>(r4)
            int r1 = r4.f33882y
            r4.f33857W = r1
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout$d r1 = r4.f33880m0
            r1.reset()
            r2 = 200(0xc8, double:9.9E-322)
            r1.setDuration(r2)
            android.view.animation.DecelerateInterpolator r2 = r4.f33854T
            r1.setInterpolator(r2)
            t5.a r2 = r4.f33855U
            r2.f76064a = r0
            r2.clearAnimation()
            t5.a r0 = r4.f33855U
            r0.startAnimation(r1)
            t5.d r4 = r4.f33865d0
            t5.d$a r0 = r4.f76072a
            boolean r1 = r0.f76090n
            if (r1 == 0) goto L48
            r0.f76090n = r5
        L48:
            r4.invalidateSelf()
            return
    }

    public final void d(float r12) {
            r11 = this;
            t5.d r0 = r11.f33865d0
            t5.d$a r1 = r0.f76072a
            boolean r2 = r1.f76090n
            r3 = 1
            if (r2 == r3) goto Lb
            r1.f76090n = r3
        Lb:
            r0.invalidateSelf()
            float r0 = r11.f33866e
            float r0 = r12 / r0
            float r0 = java.lang.Math.abs(r0)
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = java.lang.Math.min(r1, r0)
            double r2 = (double) r0
            r4 = 4600877379321698714(0x3fd999999999999a, double:0.4)
            double r2 = r2 - r4
            r4 = 0
            double r2 = java.lang.Math.max(r2, r4)
            float r2 = (float) r2
            r3 = 1084227584(0x40a00000, float:5.0)
            float r2 = r2 * r3
            r3 = 1077936128(0x40400000, float:3.0)
            float r2 = r2 / r3
            float r3 = java.lang.Math.abs(r12)
            float r4 = r11.f33866e
            float r3 = r3 - r4
            int r4 = r11.f33863c0
            if (r4 <= 0) goto L3d
        L3b:
            float r4 = (float) r4
            goto L40
        L3d:
            int r4 = r11.f33861b0
            goto L3b
        L40:
            r5 = 1073741824(0x40000000, float:2.0)
            float r6 = r4 * r5
            float r3 = java.lang.Math.min(r3, r6)
            float r3 = r3 / r4
            r6 = 0
            float r3 = java.lang.Math.max(r6, r3)
            r7 = 1082130432(0x40800000, float:4.0)
            float r3 = r3 / r7
            double r7 = (double) r3
            r9 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r9 = java.lang.Math.pow(r7, r9)
            double r7 = r7 - r9
            float r3 = (float) r7
            float r3 = r3 * r5
            float r7 = r4 * r3
            float r7 = r7 * r5
            float r4 = r4 * r0
            float r4 = r4 + r7
            int r0 = (int) r4
            int r4 = r11.f33859a0
            int r4 = r4 + r0
            t5.a r0 = r11.f33855U
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L72
            t5.a r0 = r11.f33855U
            r7 = 0
            r0.setVisibility(r7)
        L72:
            t5.a r0 = r11.f33855U
            r0.setScaleX(r1)
            t5.a r0 = r11.f33855U
            r0.setScaleY(r1)
            float r0 = r11.f33866e
            int r12 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r0 = 0
            r7 = 300(0x12c, double:1.48E-321)
            if (r12 >= 0) goto Lbd
            t5.d r12 = r11.f33865d0
            t5.d$a r12 = r12.f76072a
            int r12 = r12.f76096t
            r9 = 76
            if (r12 <= r9) goto Lf4
            t5.g r12 = r11.f33871g0
            if (r12 == 0) goto La0
            boolean r10 = r12.hasStarted()
            if (r10 == 0) goto La0
            boolean r12 = r12.hasEnded()
            if (r12 != 0) goto La0
            goto Lf4
        La0:
            t5.d r12 = r11.f33865d0
            t5.d$a r12 = r12.f76072a
            int r12 = r12.f76096t
            t5.g r10 = new t5.g
            r10.<init>(r11, r12, r9)
            r10.setDuration(r7)
            t5.a r12 = r11.f33855U
            r12.f76064a = r0
            r12.clearAnimation()
            t5.a r12 = r11.f33855U
            r12.startAnimation(r10)
            r11.f33871g0 = r10
            goto Lf4
        Lbd:
            t5.d r12 = r11.f33865d0
            t5.d$a r12 = r12.f76072a
            int r12 = r12.f76096t
            r9 = 255(0xff, float:3.57E-43)
            if (r12 >= r9) goto Lf4
            t5.g r12 = r11.f33873h0
            if (r12 == 0) goto Ld8
            boolean r10 = r12.hasStarted()
            if (r10 == 0) goto Ld8
            boolean r12 = r12.hasEnded()
            if (r12 != 0) goto Ld8
            goto Lf4
        Ld8:
            t5.d r12 = r11.f33865d0
            t5.d$a r12 = r12.f76072a
            int r12 = r12.f76096t
            t5.g r10 = new t5.g
            r10.<init>(r11, r12, r9)
            r10.setDuration(r7)
            t5.a r12 = r11.f33855U
            r12.f76064a = r0
            r12.clearAnimation()
            t5.a r12 = r11.f33855U
            r12.startAnimation(r10)
            r11.f33873h0 = r10
        Lf4:
            r12 = 1061997773(0x3f4ccccd, float:0.8)
            float r0 = r2 * r12
            t5.d r7 = r11.f33865d0
            float r12 = java.lang.Math.min(r12, r0)
            t5.d$a r0 = r7.f76072a
            r0.f76082e = r6
            r0.f76083f = r12
            r7.invalidateSelf()
            t5.d r12 = r11.f33865d0
            float r0 = java.lang.Math.min(r1, r2)
            t5.d$a r1 = r12.f76072a
            float r6 = r1.f76092p
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L118
            r1.f76092p = r0
        L118:
            r12.invalidateSelf()
            r12 = 1053609165(0x3ecccccd, float:0.4)
            float r2 = r2 * r12
            r12 = -1098907648(0xffffffffbe800000, float:-0.25)
            float r2 = r2 + r12
            float r3 = r3 * r5
            float r3 = r3 + r2
            r12 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 * r12
            t5.d r12 = r11.f33865d0
            t5.d$a r0 = r12.f76072a
            r0.f76084g = r3
            r12.invalidateSelf()
            int r12 = r11.f33882y
            int r4 = r4 - r12
            r11.setTargetOffsetTopAndBottom(r4)
            return
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float r1, float r2, boolean r3) {
            r0 = this;
            x2.m r0 = r0.f33872h
            boolean r0 = r0.a(r1, r2, r3)
            return r0
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float r1, float r2) {
            r0 = this;
            x2.m r0 = r0.f33872h
            boolean r0 = r0.b(r1, r2)
            return r0
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int r7, int r8, int[] r9, int[] r10) {
            r6 = this;
            r3 = 0
            x2.m r0 = r6.f33872h
            r1 = r7
            r2 = r8
            r4 = r9
            r5 = r10
            boolean r6 = r0.c(r1, r2, r3, r4, r5)
            return r6
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int r9, int r10, int r11, int r12, int[] r13) {
            r8 = this;
            r6 = 0
            r7 = 0
            x2.m r0 = r8.f33872h
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            boolean r8 = r0.d(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public final void e(float r3) {
            r2 = this;
            int r0 = r2.f33857W
            int r1 = r2.f33859a0
            int r1 = r1 - r0
            float r1 = (float) r1
            float r1 = r1 * r3
            int r3 = (int) r1
            int r0 = r0 + r3
            t5.a r3 = r2.f33855U
            int r3 = r3.getTop()
            int r0 = r0 - r3
            r2.setTargetOffsetTopAndBottom(r0)
            return
    }

    public final void f() {
            r2 = this;
            t5.a r0 = r2.f33855U
            r0.clearAnimation()
            t5.d r0 = r2.f33865d0
            r0.stop()
            t5.a r0 = r2.f33855U
            r1 = 8
            r0.setVisibility(r1)
            r0 = 255(0xff, float:3.57E-43)
            r2.setColorViewAlpha(r0)
            int r0 = r2.f33859a0
            int r1 = r2.f33882y
            int r0 = r0 - r1
            r2.setTargetOffsetTopAndBottom(r0)
            t5.a r0 = r2.f33855U
            int r0 = r0.getTop()
            r2.f33882y = r0
            return
    }

    public final void g(boolean r3, boolean r4) {
            r2 = this;
            boolean r0 = r2.f33862c
            if (r0 == r3) goto L4d
            r2.f33874i0 = r4
            r2.b()
            r2.f33862c = r3
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a r4 = r2.f33878k0
            if (r3 == 0) goto L33
            int r3 = r2.f33882y
            r2.f33857W = r3
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout$c r3 = r2.f33879l0
            r3.reset()
            r0 = 200(0xc8, double:9.9E-322)
            r3.setDuration(r0)
            android.view.animation.DecelerateInterpolator r0 = r2.f33854T
            r3.setInterpolator(r0)
            if (r4 == 0) goto L28
            t5.a r0 = r2.f33855U
            r0.f76064a = r4
        L28:
            t5.a r4 = r2.f33855U
            r4.clearAnimation()
            t5.a r2 = r2.f33855U
            r2.startAnimation(r3)
            return
        L33:
            t5.f r3 = new t5.f
            r3.<init>(r2)
            r2.f33869f0 = r3
            r0 = 150(0x96, double:7.4E-322)
            r3.setDuration(r0)
            t5.a r3 = r2.f33855U
            r3.f76064a = r4
            r3.clearAnimation()
            t5.a r3 = r2.f33855U
            t5.f r2 = r2.f33869f0
            r3.startAnimation(r2)
        L4d:
            return
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int r1, int r2) {
            r0 = this;
            int r0 = r0.f33856V
            if (r0 >= 0) goto L5
            goto Le
        L5:
            int r1 = r1 + (-1)
            if (r2 != r1) goto La
            return r0
        La:
            if (r2 < r0) goto Le
            int r2 = r2 + 1
        Le:
            return r2
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
            r1 = this;
            x2.p r1 = r1.f33870g
            int r0 = r1.f82877a
            int r1 = r1.f82878b
            r1 = r1 | r0
            return r1
    }

    public int getProgressCircleDiameter() {
            r0 = this;
            int r0 = r0.f33876j0
            return r0
    }

    public int getProgressViewEndOffset() {
            r0 = this;
            int r0 = r0.f33861b0
            return r0
    }

    public int getProgressViewStartOffset() {
            r0 = this;
            int r0 = r0.f33859a0
            return r0
    }

    public final void h(float r3) {
            r2 = this;
            float r0 = r2.f33851L
            float r3 = r3 - r0
            int r1 = r2.f33864d
            float r1 = (float) r1
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 <= 0) goto L1b
            boolean r3 = r2.f33852M
            if (r3 != 0) goto L1b
            float r0 = r0 + r1
            r2.f33850H = r0
            r3 = 1
            r2.f33852M = r3
            t5.d r2 = r2.f33865d0
            r3 = 76
            r2.setAlpha(r3)
        L1b:
            return
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
            r1 = this;
            r0 = 0
            x2.m r1 = r1.f33872h
            boolean r1 = r1.f(r0)
            return r1
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
            r0 = this;
            x2.m r0 = r0.f33872h
            boolean r0 = r0.f82875d
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r0 = this;
            super.onDetachedFromWindow()
            r0.f()
            return
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
            r5 = this;
            r5.b()
            int r0 = r6.getActionMasked()
            boolean r1 = r5.isEnabled()
            r2 = 0
            if (r1 == 0) goto L81
            boolean r1 = r5.a()
            if (r1 != 0) goto L81
            boolean r1 = r5.f33862c
            if (r1 != 0) goto L81
            boolean r1 = r5.l
            if (r1 == 0) goto L1e
            goto L81
        L1e:
            if (r0 == 0) goto L5d
            r1 = 1
            r3 = -1
            if (r0 == r1) goto L58
            r4 = 2
            if (r0 == r4) goto L44
            r4 = 3
            if (r0 == r4) goto L58
            r3 = 6
            if (r0 == r3) goto L2e
            goto L7e
        L2e:
            int r0 = r6.getActionIndex()
            int r3 = r6.getPointerId(r0)
            int r4 = r5.f33853Q
            if (r3 != r4) goto L7e
            if (r0 != 0) goto L3d
            r2 = r1
        L3d:
            int r6 = r6.getPointerId(r2)
            r5.f33853Q = r6
            goto L7e
        L44:
            int r0 = r5.f33853Q
            if (r0 != r3) goto L49
            goto L81
        L49:
            int r0 = r6.findPointerIndex(r0)
            if (r0 >= 0) goto L50
            goto L81
        L50:
            float r6 = r6.getY(r0)
            r5.h(r6)
            goto L7e
        L58:
            r5.f33852M = r2
            r5.f33853Q = r3
            goto L7e
        L5d:
            t5.a r0 = r5.f33855U
            int r0 = r0.getTop()
            int r1 = r5.f33859a0
            int r1 = r1 - r0
            r5.setTargetOffsetTopAndBottom(r1)
            int r0 = r6.getPointerId(r2)
            r5.f33853Q = r0
            r5.f33852M = r2
            int r0 = r6.findPointerIndex(r0)
            if (r0 >= 0) goto L78
            goto L81
        L78:
            float r6 = r6.getY(r0)
            r5.f33851L = r6
        L7e:
            boolean r5 = r5.f33852M
            return r5
        L81:
            return r2
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
            r2 = this;
            int r3 = r2.getMeasuredWidth()
            int r4 = r2.getMeasuredHeight()
            int r5 = r2.getChildCount()
            if (r5 != 0) goto Lf
            goto L1a
        Lf:
            android.view.View r5 = r2.f33858a
            if (r5 != 0) goto L16
            r2.b()
        L16:
            android.view.View r5 = r2.f33858a
            if (r5 != 0) goto L1b
        L1a:
            return
        L1b:
            int r6 = r2.getPaddingLeft()
            int r7 = r2.getPaddingTop()
            int r0 = r2.getPaddingLeft()
            int r0 = r3 - r0
            int r1 = r2.getPaddingRight()
            int r0 = r0 - r1
            int r1 = r2.getPaddingTop()
            int r4 = r4 - r1
            int r1 = r2.getPaddingBottom()
            int r4 = r4 - r1
            int r0 = r0 + r6
            int r4 = r4 + r7
            r5.layout(r6, r7, r0, r4)
            t5.a r4 = r2.f33855U
            int r4 = r4.getMeasuredWidth()
            t5.a r5 = r2.f33855U
            int r5 = r5.getMeasuredHeight()
            t5.a r6 = r2.f33855U
            int r3 = r3 / 2
            int r4 = r4 / 2
            int r7 = r3 - r4
            int r2 = r2.f33882y
            int r3 = r3 + r4
            int r5 = r5 + r2
            r6.layout(r7, r2, r3, r5)
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r4, int r5) {
            r3 = this;
            super.onMeasure(r4, r5)
            android.view.View r4 = r3.f33858a
            if (r4 != 0) goto La
            r3.b()
        La:
            android.view.View r4 = r3.f33858a
            if (r4 != 0) goto Lf
            goto L61
        Lf:
            int r5 = r3.getMeasuredWidth()
            int r0 = r3.getPaddingLeft()
            int r5 = r5 - r0
            int r0 = r3.getPaddingRight()
            int r5 = r5 - r0
            r0 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r0)
            int r1 = r3.getMeasuredHeight()
            int r2 = r3.getPaddingTop()
            int r1 = r1 - r2
            int r2 = r3.getPaddingBottom()
            int r1 = r1 - r2
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            r4.measure(r5, r1)
            t5.a r4 = r3.f33855U
            int r5 = r3.f33876j0
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r0)
            int r1 = r3.f33876j0
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            r4.measure(r5, r0)
            r4 = -1
            r3.f33856V = r4
            r4 = 0
        L4d:
            int r5 = r3.getChildCount()
            if (r4 >= r5) goto L61
            android.view.View r5 = r3.getChildAt(r4)
            t5.a r0 = r3.f33855U
            if (r5 != r0) goto L5e
            r3.f33856V = r4
            return
        L5e:
            int r4 = r4 + 1
            goto L4d
        L61:
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(android.view.View r1, float r2, float r3, boolean r4) {
            r0 = this;
            x2.m r0 = r0.f33872h
            boolean r0 = r0.a(r2, r3, r4)
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(android.view.View r1, float r2, float r3) {
            r0 = this;
            x2.m r0 = r0.f33872h
            boolean r0 = r0.b(r2, r3)
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(android.view.View r5, int r6, int r7, int[] r8) {
            r4 = this;
            r5 = 1
            if (r7 <= 0) goto L21
            float r0 = r4.f33868f
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L21
            float r2 = (float) r7
            int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r3 <= 0) goto L17
            int r0 = (int) r0
            int r0 = r7 - r0
            r8[r5] = r0
            r4.f33868f = r1
            goto L1c
        L17:
            float r0 = r0 - r2
            r4.f33868f = r0
            r8[r5] = r7
        L1c:
            float r0 = r4.f33868f
            r4.d(r0)
        L21:
            r0 = 0
            r1 = r8[r0]
            int r6 = r6 - r1
            r1 = r8[r5]
            int r7 = r7 - r1
            r1 = 0
            int[] r2 = r4.f33875j
            boolean r4 = r4.dispatchNestedPreScroll(r6, r7, r2, r1)
            if (r4 == 0) goto L3f
            r4 = r8[r0]
            r6 = r2[r0]
            int r4 = r4 + r6
            r8[r0] = r4
            r4 = r8[r5]
            r6 = r2[r5]
            int r4 = r4 + r6
            r8[r5] = r4
        L3f:
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(android.view.View r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            int[] r5 = r0.f33877k
            r0.dispatchNestedScroll(r1, r2, r3, r4, r5)
            int[] r1 = r0.f33877k
            r2 = 1
            r1 = r1[r2]
            int r5 = r4 + r1
            if (r5 >= 0) goto L25
            boolean r1 = r0.a()
            if (r1 != 0) goto L25
            float r1 = r0.f33868f
            int r2 = java.lang.Math.abs(r5)
            float r2 = (float) r2
            float r1 = r1 + r2
            r0.f33868f = r1
            r0.d(r1)
        L25:
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(android.view.View r1, android.view.View r2, int r3) {
            r0 = this;
            x2.p r1 = r0.f33870g
            r1.f82877a = r3
            r1 = r3 & 2
            r0.startNestedScroll(r1)
            r1 = 0
            r0.f33868f = r1
            r1 = 1
            r0.l = r1
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(android.view.View r1, android.view.View r2, int r3) {
            r0 = this;
            boolean r1 = r0.isEnabled()
            if (r1 == 0) goto L10
            boolean r0 = r0.f33862c
            if (r0 != 0) goto L10
            r0 = r3 & 2
            if (r0 == 0) goto L10
            r0 = 1
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(android.view.View r3) {
            r2 = this;
            x2.p r3 = r2.f33870g
            r0 = 0
            r3.f82877a = r0
            r2.l = r0
            float r3 = r2.f33868f
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L13
            r2.c(r3)
            r2.f33868f = r0
        L13:
            r2.stopNestedScroll()
            return
    }

    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
            r5 = this;
            int r0 = r6.getActionMasked()
            boolean r1 = r5.isEnabled()
            r2 = 0
            if (r1 == 0) goto L9b
            boolean r1 = r5.a()
            if (r1 != 0) goto L9b
            boolean r1 = r5.f33862c
            if (r1 != 0) goto L9b
            boolean r1 = r5.l
            if (r1 == 0) goto L1b
            goto L9b
        L1b:
            r1 = 1
            if (r0 == 0) goto L92
            r3 = 1056964608(0x3f000000, float:0.5)
            if (r0 == r1) goto L74
            r4 = 2
            if (r0 == r4) goto L53
            r3 = 3
            if (r0 == r3) goto L9b
            r3 = 5
            if (r0 == r3) goto L45
            r3 = 6
            if (r0 == r3) goto L2f
            goto L73
        L2f:
            int r0 = r6.getActionIndex()
            int r3 = r6.getPointerId(r0)
            int r4 = r5.f33853Q
            if (r3 != r4) goto L73
            if (r0 != 0) goto L3e
            r2 = r1
        L3e:
            int r6 = r6.getPointerId(r2)
            r5.f33853Q = r6
            return r1
        L45:
            int r0 = r6.getActionIndex()
            if (r0 >= 0) goto L4c
            goto L9b
        L4c:
            int r6 = r6.getPointerId(r0)
            r5.f33853Q = r6
            return r1
        L53:
            int r0 = r5.f33853Q
            int r0 = r6.findPointerIndex(r0)
            if (r0 >= 0) goto L5c
            goto L9b
        L5c:
            float r6 = r6.getY(r0)
            r5.h(r6)
            boolean r0 = r5.f33852M
            if (r0 == 0) goto L73
            float r0 = r5.f33850H
            float r6 = r6 - r0
            float r6 = r6 * r3
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L9b
            r5.d(r6)
        L73:
            return r1
        L74:
            int r0 = r5.f33853Q
            int r0 = r6.findPointerIndex(r0)
            if (r0 >= 0) goto L7d
            goto L9b
        L7d:
            boolean r1 = r5.f33852M
            if (r1 == 0) goto L8e
            float r6 = r6.getY(r0)
            float r0 = r5.f33850H
            float r6 = r6 - r0
            float r6 = r6 * r3
            r5.f33852M = r2
            r5.c(r6)
        L8e:
            r6 = -1
            r5.f33853Q = r6
            return r2
        L92:
            int r6 = r6.getPointerId(r2)
            r5.f33853Q = r6
            r5.f33852M = r2
            return r1
        L9b:
            return r2
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean r3) {
            r2 = this;
            android.view.View r0 = r2.f33858a
            if (r0 == 0) goto Ld
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            boolean r0 = x2.E.d.h(r0)
            if (r0 != 0) goto Ld
            return
        Ld:
            super.requestDisallowInterceptTouchEvent(r3)
            return
    }

    public void setAnimationProgress(float r2) {
            r1 = this;
            t5.a r0 = r1.f33855U
            r0.setScaleX(r2)
            t5.a r1 = r1.f33855U
            r1.setScaleY(r2)
            return
    }

    @java.lang.Deprecated
    public void setColorScheme(int... r1) {
            r0 = this;
            r0.setColorSchemeResources(r1)
            return
    }

    public void setColorSchemeColors(int... r2) {
            r1 = this;
            r1.b()
            t5.d r1 = r1.f33865d0
            t5.d$a r0 = r1.f76072a
            r0.f76086i = r2
            r2 = 0
            r0.a(r2)
            r0.a(r2)
            r1.invalidateSelf()
            return
    }

    public void setColorSchemeResources(int... r5) {
            r4 = this;
            android.content.Context r0 = r4.getContext()
            int r1 = r5.length
            int[] r1 = new int[r1]
            r2 = 0
        L8:
            int r3 = r5.length
            if (r2 >= r3) goto L16
            r3 = r5[r2]
            int r3 = r0.getColor(r3)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L8
        L16:
            r4.setColorSchemeColors(r1)
            return
    }

    public void setDistanceToTriggerSync(int r1) {
            r0 = this;
            float r1 = (float) r1
            r0.f33866e = r1
            return
    }

    @Override // android.view.View
    public void setEnabled(boolean r1) {
            r0 = this;
            super.setEnabled(r1)
            if (r1 != 0) goto L8
            r0.f()
        L8:
            return
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean r1) {
            r0 = this;
            x2.m r0 = r0.f33872h
            r0.g(r1)
            return
    }

    public void setOnChildScrollUpCallback(androidx.swiperefreshlayout.widget.SwipeRefreshLayout.e r1) {
            r0 = this;
            return
    }

    public void setOnRefreshListener(androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f r1) {
            r0 = this;
            r0.f33860b = r1
            return
    }

    @java.lang.Deprecated
    public void setProgressBackgroundColor(int r1) {
            r0 = this;
            r0.setProgressBackgroundColorSchemeResource(r1)
            return
    }

    public void setProgressBackgroundColorSchemeColor(int r1) {
            r0 = this;
            t5.a r0 = r0.f33855U
            r0.setBackgroundColor(r1)
            return
    }

    public void setProgressBackgroundColorSchemeResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            int r2 = r0.getColor(r2)
            r1.setProgressBackgroundColorSchemeColor(r2)
            return
    }

    public void setRefreshing(boolean r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L44
            boolean r1 = r3.f33862c
            if (r1 == r4) goto L44
            r3.f33862c = r4
            int r4 = r3.f33861b0
            int r1 = r3.f33859a0
            int r4 = r4 + r1
            int r1 = r3.f33882y
            int r4 = r4 - r1
            r3.setTargetOffsetTopAndBottom(r4)
            r3.f33874i0 = r0
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a r4 = r3.f33878k0
            t5.a r1 = r3.f33855U
            r1.setVisibility(r0)
            t5.d r0 = r3.f33865d0
            r1 = 255(0xff, float:3.57E-43)
            r0.setAlpha(r1)
            t5.e r0 = new t5.e
            r0.<init>(r3)
            r3.f33867e0 = r0
            int r1 = r3.f33881x
            long r1 = (long) r1
            r0.setDuration(r1)
            if (r4 == 0) goto L37
            t5.a r0 = r3.f33855U
            r0.f76064a = r4
        L37:
            t5.a r4 = r3.f33855U
            r4.clearAnimation()
            t5.a r4 = r3.f33855U
            t5.e r3 = r3.f33867e0
            r4.startAnimation(r3)
            return
        L44:
            r3.g(r4, r0)
            return
    }

    public void setSize(int r3) {
            r2 = this;
            if (r3 == 0) goto L6
            r0 = 1
            if (r3 == r0) goto L6
            return
        L6:
            android.content.res.Resources r0 = r2.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            if (r3 != 0) goto L19
            r1 = 1113587712(0x42600000, float:56.0)
            float r0 = r0.density
            float r0 = r0 * r1
            int r0 = (int) r0
            r2.f33876j0 = r0
            goto L21
        L19:
            r1 = 1109393408(0x42200000, float:40.0)
            float r0 = r0.density
            float r0 = r0 * r1
            int r0 = (int) r0
            r2.f33876j0 = r0
        L21:
            t5.a r0 = r2.f33855U
            r1 = 0
            r0.setImageDrawable(r1)
            t5.d r0 = r2.f33865d0
            r0.c(r3)
            t5.a r3 = r2.f33855U
            t5.d r2 = r2.f33865d0
            r3.setImageDrawable(r2)
            return
    }

    public void setSlingshotDistance(int r1) {
            r0 = this;
            r0.f33863c0 = r1
            return
    }

    public void setTargetOffsetTopAndBottom(int r3) {
            r2 = this;
            t5.a r0 = r2.f33855U
            r0.bringToFront()
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r0.offsetTopAndBottom(r3)
            int r3 = r0.getTop()
            r2.f33882y = r3
            return
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int r2) {
            r1 = this;
            r0 = 0
            x2.m r1 = r1.f33872h
            boolean r1 = r1.h(r2, r0)
            return r1
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
            r1 = this;
            r0 = 0
            x2.m r1 = r1.f33872h
            r1.i(r0)
            return
    }
}
