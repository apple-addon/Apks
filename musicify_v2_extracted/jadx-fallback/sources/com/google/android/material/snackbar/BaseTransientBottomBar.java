package com.google.android.material.snackbar;

import com.google.android.material.snackbar.BaseTransientBottomBar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseTransientBottomBar<B extends com.google.android.material.snackbar.BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final android.os.Handler f55026A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f55027B = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p293o3.b f55028x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final android.view.animation.LinearInterpolator f55029y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final p293o3.c f55030z = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.animation.TimeInterpolator f55034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.animation.TimeInterpolator f55035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.animation.TimeInterpolator f55036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.view.ViewGroup f55037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.content.Context f55038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.material.snackbar.BaseTransientBottomBar.g f55039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.material.snackbar.SnackbarContentLayout f55040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f55041k;
    public com.google.android.material.snackbar.BaseTransientBottomBar.d l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.material.snackbar.BaseTransientBottomBar.b f55042m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f55043n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f55044o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f55045p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f55046q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f55047r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f55048s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f55049t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public java.util.ArrayList f55050u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final android.view.accessibility.AccessibilityManager f55051v;
    public final com.google.android.material.snackbar.BaseTransientBottomBar.c w;

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends com.google.android.material.behavior.SwipeDismissBehavior<android.view.View> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final com.google.android.material.snackbar.BaseTransientBottomBar.f f55052k;

        public Behavior() {
                r4 = this;
                r4.<init>()
                com.google.android.material.snackbar.BaseTransientBottomBar$f r0 = new com.google.android.material.snackbar.BaseTransientBottomBar$f
                r0.<init>()
                r1 = 0
                r2 = 1036831949(0x3dcccccd, float:0.1)
                float r2 = java.lang.Math.max(r1, r2)
                r3 = 1065353216(0x3f800000, float:1.0)
                float r2 = java.lang.Math.min(r2, r3)
                r4.f54321g = r2
                r2 = 1058642330(0x3f19999a, float:0.6)
                float r1 = java.lang.Math.max(r1, r2)
                float r1 = java.lang.Math.min(r1, r3)
                r4.f54322h = r1
                r1 = 0
                r4.f54319e = r1
                r4.f55052k = r0
                return
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout r4, android.view.View r5, android.view.MotionEvent r6) {
                r3 = this;
                com.google.android.material.snackbar.BaseTransientBottomBar$f r0 = r3.f55052k
                r0.getClass()
                int r1 = r6.getActionMasked()
                if (r1 == 0) goto L1c
                r2 = 1
                if (r1 == r2) goto L12
                r2 = 3
                if (r1 == r2) goto L12
                goto L35
            L12:
                com.google.android.material.snackbar.h r1 = com.google.android.material.snackbar.h.b()
                com.google.android.material.snackbar.BaseTransientBottomBar$c r0 = r0.f55057a
                r1.e(r0)
                goto L35
            L1c:
                float r1 = r6.getX()
                int r1 = (int) r1
                float r2 = r6.getY()
                int r2 = (int) r2
                boolean r1 = r4.l(r5, r1, r2)
                if (r1 == 0) goto L35
                com.google.android.material.snackbar.h r1 = com.google.android.material.snackbar.h.b()
                com.google.android.material.snackbar.BaseTransientBottomBar$c r0 = r0.f55057a
                r1.d(r0)
            L35:
                boolean r3 = super.l(r4, r5, r6)
                return r3
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public final boolean x(android.view.View r1) {
                r0 = this;
                com.google.android.material.snackbar.BaseTransientBottomBar$f r0 = r0.f55052k
                r0.getClass()
                boolean r0 = r1 instanceof com.google.android.material.snackbar.BaseTransientBottomBar.g
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(android.os.Message r8) {
                r7 = this;
                r7 = 2
                int r0 = r8.what
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L97
                if (r0 == r2) goto La
                return r1
            La:
                java.lang.Object r0 = r8.obj
                com.google.android.material.snackbar.BaseTransientBottomBar r0 = (com.google.android.material.snackbar.BaseTransientBottomBar) r0
                int r8 = r8.arg1
                android.view.accessibility.AccessibilityManager r3 = r0.f55051v
                if (r3 != 0) goto L15
                goto L21
            L15:
                java.util.List r3 = r3.getEnabledAccessibilityServiceList(r2)
                if (r3 == 0) goto L93
                boolean r3 = r3.isEmpty()
                if (r3 == 0) goto L93
            L21:
                com.google.android.material.snackbar.BaseTransientBottomBar$g r3 = r0.f55039i
                int r4 = r3.getVisibility()
                if (r4 != 0) goto L93
                int r4 = r3.getAnimationMode()
                if (r4 != r2) goto L57
                float[] r7 = new float[r7]
                r7 = {x0110: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
                android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofFloat(r7)
                android.animation.TimeInterpolator r1 = r0.f55034d
                r7.setInterpolator(r1)
                com.google.android.material.snackbar.a r1 = new com.google.android.material.snackbar.a
                r1.<init>(r0)
                r7.addUpdateListener(r1)
                int r1 = r0.f55032b
                long r3 = (long) r1
                r7.setDuration(r3)
                Df.a r1 = new Df.a
                r1.<init>(r0, r8)
                r7.addListener(r1)
                r7.start()
                return r2
            L57:
                android.animation.ValueAnimator r7 = new android.animation.ValueAnimator
                r7.<init>()
                int r4 = r3.getHeight()
                android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
                boolean r5 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
                if (r5 == 0) goto L6d
                android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
                int r3 = r3.bottomMargin
                int r4 = r4 + r3
            L6d:
                int[] r1 = new int[]{r1, r4}
                r7.setIntValues(r1)
                android.animation.TimeInterpolator r1 = r0.f55035e
                r7.setInterpolator(r1)
                int r1 = r0.f55033c
                long r3 = (long) r1
                r7.setDuration(r3)
                Df.c r1 = new Df.c
                r1.<init>(r0, r8)
                r7.addListener(r1)
                com.google.android.material.snackbar.d r8 = new com.google.android.material.snackbar.d
                r8.<init>(r0)
                r7.addUpdateListener(r8)
                r7.start()
                return r2
            L93:
                r0.e(r8)
                return r2
            L97:
                java.lang.Object r8 = r8.obj
                com.google.android.material.snackbar.BaseTransientBottomBar r8 = (com.google.android.material.snackbar.BaseTransientBottomBar) r8
                com.google.android.material.snackbar.BaseTransientBottomBar$g r0 = r8.f55039i
                android.view.ViewParent r3 = r0.getParent()
                if (r3 != 0) goto L101
                android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
                boolean r4 = r3 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
                if (r4 == 0) goto Lcf
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
                com.google.android.material.snackbar.BaseTransientBottomBar$Behavior r4 = new com.google.android.material.snackbar.BaseTransientBottomBar$Behavior
                r4.<init>()
                com.google.android.material.snackbar.BaseTransientBottomBar$f r5 = r4.f55052k
                r5.getClass()
                com.google.android.material.snackbar.BaseTransientBottomBar$c r6 = r8.w
                r5.f55057a = r6
                com.google.android.material.snackbar.f r5 = new com.google.android.material.snackbar.f
                r5.<init>(r8)
                r4.f54316b = r5
                r3.b(r4)
                android.view.View r4 = r8.d()
                if (r4 != 0) goto Lcf
                r4 = 80
                r3.f30465g = r4
            Lcf:
                r0.l = r2
                android.view.ViewGroup r3 = r8.f55037g
                r3.addView(r0)
                r0.l = r1
                android.view.View r4 = r8.d()
                if (r4 != 0) goto Ldf
                goto Lf8
            Ldf:
                int[] r1 = new int[r7]
                android.view.View r4 = r8.d()
                r4.getLocationOnScreen(r1)
                r1 = r1[r2]
                int[] r7 = new int[r7]
                r3.getLocationOnScreen(r7)
                r7 = r7[r2]
                int r3 = r3.getHeight()
                int r3 = r3 + r7
                int r1 = r3 - r1
            Lf8:
                r8.f55046q = r1
                r8.j()
                r7 = 4
                r0.setVisibility(r7)
            L101:
                java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
                boolean r7 = r0.isLaidOut()
                if (r7 == 0) goto L10d
                r8.i()
                return r2
            L10d:
                r8.f55049t = r2
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f55053a;

        public b(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
                r0 = this;
                r0.<init>()
                r0.f55053a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                com.google.android.material.snackbar.BaseTransientBottomBar r4 = r4.f55053a
                com.google.android.material.snackbar.BaseTransientBottomBar$g r0 = r4.f55039i
                if (r0 == 0) goto L54
                android.content.Context r0 = r4.f55038h
                java.lang.String r1 = "window"
                java.lang.Object r0 = r0.getSystemService(r1)
                android.view.WindowManager r0 = (android.view.WindowManager) r0
                android.view.WindowMetrics r0 = r0.getCurrentWindowMetrics()
                android.graphics.Rect r0 = r0.getBounds()
                int r0 = r0.height()
                r1 = 2
                int[] r1 = new int[r1]
                com.google.android.material.snackbar.BaseTransientBottomBar$g r2 = r4.f55039i
                r2.getLocationInWindow(r1)
                r3 = 1
                r1 = r1[r3]
                int r3 = r2.getHeight()
                int r3 = r3 + r1
                int r0 = r0 - r3
                float r1 = r2.getTranslationY()
                int r1 = (int) r1
                int r0 = r0 + r1
                int r1 = r4.f55047r
                if (r0 < r1) goto L3a
                r4.f55048s = r1
                return
            L3a:
                android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
                boolean r3 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
                if (r3 != 0) goto L45
                o3.b r4 = com.google.android.material.snackbar.BaseTransientBottomBar.f55028x
                return
            L45:
                int r3 = r4.f55047r
                r4.f55048s = r3
                android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
                int r4 = r1.bottomMargin
                int r3 = r3 - r0
                int r3 = r3 + r4
                r1.bottomMargin = r3
                r2.requestLayout()
            L54:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements com.google.android.material.snackbar.h.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f55054a;

        public c(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
                r0 = this;
                r0.<init>()
                r0.f55054a = r1
                return
        }

        @Override // com.google.android.material.snackbar.h.b
        public final void a() {
                r2 = this;
                android.os.Handler r0 = com.google.android.material.snackbar.BaseTransientBottomBar.f55026A
                r1 = 0
                com.google.android.material.snackbar.BaseTransientBottomBar r2 = r2.f55054a
                android.os.Message r2 = r0.obtainMessage(r1, r2)
                r0.sendMessage(r2)
                return
        }

        @Override // com.google.android.material.snackbar.h.b
        public final void b(int r4) {
                r3 = this;
                android.os.Handler r0 = com.google.android.material.snackbar.BaseTransientBottomBar.f55026A
                com.google.android.material.snackbar.BaseTransientBottomBar r3 = r3.f55054a
                r1 = 1
                r2 = 0
                android.os.Message r3 = r0.obtainMessage(r1, r4, r2, r3)
                r0.sendMessage(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements android.view.View.OnAttachStateChangeListener, android.view.ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<com.google.android.material.snackbar.BaseTransientBottomBar> f55055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.ref.WeakReference<android.view.View> f55056b;

        public d(com.google.android.material.snackbar.BaseTransientBottomBar r2, android.view.View r3) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f55055a = r0
                java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
                r2.<init>(r3)
                r1.f55056b = r2
                return
        }

        public final void a() {
                r2 = this;
                java.lang.ref.WeakReference<android.view.View> r0 = r2.f55056b
                java.lang.Object r1 = r0.get()
                if (r1 == 0) goto L20
                java.lang.Object r1 = r0.get()
                android.view.View r1 = (android.view.View) r1
                r1.removeOnAttachStateChangeListener(r2)
                java.lang.Object r1 = r0.get()
                android.view.View r1 = (android.view.View) r1
                if (r1 == 0) goto L20
                android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
                r1.removeOnGlobalLayoutListener(r2)
            L20:
                r0.clear()
                java.lang.ref.WeakReference<com.google.android.material.snackbar.BaseTransientBottomBar> r2 = r2.f55055a
                r2.clear()
                return
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
                r2 = this;
                java.lang.ref.WeakReference<com.google.android.material.snackbar.BaseTransientBottomBar> r0 = r2.f55055a
                java.lang.Object r1 = r0.get()
                if (r1 != 0) goto Lc
                r2.a()
                return
            Lc:
                java.lang.Object r2 = r0.get()
                com.google.android.material.snackbar.BaseTransientBottomBar r2 = (com.google.android.material.snackbar.BaseTransientBottomBar) r2
                o3.b r0 = com.google.android.material.snackbar.BaseTransientBottomBar.f55028x
                r2.getClass()
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r2) {
                r1 = this;
                java.lang.ref.WeakReference<com.google.android.material.snackbar.BaseTransientBottomBar> r0 = r1.f55055a
                java.lang.Object r0 = r0.get()
                if (r0 != 0) goto Lc
                r1.a()
                return
            Lc:
                if (r2 == 0) goto L15
                android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
                r2.addOnGlobalLayoutListener(r1)
            L15:
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r2) {
                r1 = this;
                java.lang.ref.WeakReference<com.google.android.material.snackbar.BaseTransientBottomBar> r0 = r1.f55055a
                java.lang.Object r0 = r0.get()
                if (r0 != 0) goto Lc
                r1.a()
                return
            Lc:
                if (r2 == 0) goto L15
                android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
                r2.removeOnGlobalLayoutListener(r1)
            L15:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<B> {
        public e() {
                r0 = this;
                r0.<init>()
                return
        }

        public void a(com.google.android.material.snackbar.BaseTransientBottomBar r1, int r2) {
                r0 = this;
                return
        }

        public void b(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.google.android.material.snackbar.BaseTransientBottomBar.c f55057a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends android.widget.FrameLayout {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final com.google.android.material.snackbar.BaseTransientBottomBar.g.a f55058x = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.google.android.material.snackbar.BaseTransientBottomBar<?> f55059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bf.j f55060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f55061c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f55062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f55063e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f55064f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f55065g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public android.content.res.ColorStateList f55066h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public android.graphics.PorterDuff.Mode f55067j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public android.graphics.Rect f55068k;
        public boolean l;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.view.View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @android.annotation.SuppressLint({"ClickableViewAccessibility"})
            public final boolean onTouch(android.view.View r1, android.view.MotionEvent r2) {
                    r0 = this;
                    r0 = 1
                    return r0
            }
        }

        static {
                com.google.android.material.snackbar.BaseTransientBottomBar$g$a r0 = new com.google.android.material.snackbar.BaseTransientBottomBar$g$a
                r0.<init>()
                com.google.android.material.snackbar.BaseTransientBottomBar.g.f55058x = r0
                return
        }

        public g(android.content.Context r5, android.util.AttributeSet r6) {
                r4 = this;
                r0 = 0
                android.content.Context r5 = If.a.a(r5, r6, r0, r0)
                r4.<init>(r5, r6)
                android.content.Context r5 = r4.getContext()
                int[] r1 = We.a.f25025U
                android.content.res.TypedArray r1 = r5.obtainStyledAttributes(r6, r1)
                r2 = 6
                boolean r3 = r1.hasValue(r2)
                if (r3 == 0) goto L23
                int r2 = r1.getDimensionPixelSize(r2, r0)
                float r2 = (float) r2
                java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
                x2.E.d.k(r4, r2)
            L23:
                r2 = 2
                int r2 = r1.getInt(r2, r0)
                r4.f55061c = r2
                r2 = 8
                boolean r2 = r1.hasValue(r2)
                if (r2 != 0) goto L3a
                r2 = 9
                boolean r2 = r1.hasValue(r2)
                if (r2 == 0) goto L44
            L3a:
                Bf.j$a r6 = Bf.j.c(r5, r6, r0, r0)
                Bf.j r6 = r6.a()
                r4.f55060b = r6
            L44:
                r6 = 3
                r2 = 1065353216(0x3f800000, float:1.0)
                float r6 = r1.getFloat(r6, r2)
                r4.f55062d = r6
                r6 = 4
                android.content.res.ColorStateList r5 = p480xf.c.a(r5, r1, r6)
                r4.setBackgroundTintList(r5)
                r5 = 5
                r6 = -1
                int r5 = r1.getInt(r5, r6)
                android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_IN
                android.graphics.PorterDuff$Mode r5 = p365rf.A.e(r5, r3)
                r4.setBackgroundTintMode(r5)
                r5 = 1
                float r2 = r1.getFloat(r5, r2)
                r4.f55063e = r2
                int r2 = r1.getDimensionPixelSize(r0, r6)
                r4.f55064f = r2
                r2 = 7
                int r6 = r1.getDimensionPixelSize(r2, r6)
                r4.f55065g = r6
                r1.recycle()
                com.google.android.material.snackbar.BaseTransientBottomBar$g$a r6 = com.google.android.material.snackbar.BaseTransientBottomBar.g.f55058x
                r4.setOnTouchListener(r6)
                r4.setFocusable(r5)
                android.graphics.drawable.Drawable r5 = r4.getBackground()
                if (r5 != 0) goto Lda
                float r5 = r4.getBackgroundOverlayColorAlpha()
                r6 = 2130968955(0x7f04017b, float:1.7546578E38)
                int r6 = F2.a.g(r4, r6)
                r1 = 2130968932(0x7f040164, float:1.7546532E38)
                int r1 = F2.a.g(r4, r1)
                int r5 = F2.a.j(r5, r6, r1)
                Bf.j r6 = r4.f55060b
                if (r6 == 0) goto Lb2
                o3.b r0 = com.google.android.material.snackbar.BaseTransientBottomBar.f55028x
                Bf.g r0 = new Bf.g
                r0.<init>(r6)
                android.content.res.ColorStateList r5 = android.content.res.ColorStateList.valueOf(r5)
                r0.m(r5)
                goto Lce
            Lb2:
                android.content.res.Resources r6 = r4.getResources()
                o3.b r1 = com.google.android.material.snackbar.BaseTransientBottomBar.f55028x
                r1 = 2131166406(0x7f0704c6, float:1.7947056E38)
                float r6 = r6.getDimension(r1)
                android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
                r1.<init>()
                r1.setShape(r0)
                r1.setCornerRadius(r6)
                r1.setColor(r5)
                r0 = r1
            Lce:
                android.content.res.ColorStateList r5 = r4.f55066h
                if (r5 == 0) goto Ld5
                r0.setTintList(r5)
            Ld5:
                java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
                r4.setBackground(r0)
            Lda:
                return
        }

        public static /* synthetic */ void a(com.google.android.material.snackbar.BaseTransientBottomBar.g r0, com.google.android.material.snackbar.BaseTransientBottomBar r1) {
                r0.setBaseTransientBottomBar(r1)
                return
        }

        private void setBaseTransientBottomBar(com.google.android.material.snackbar.BaseTransientBottomBar<?> r1) {
                r0 = this;
                r0.f55059a = r1
                return
        }

        public float getActionTextColorAlpha() {
                r0 = this;
                float r0 = r0.f55063e
                return r0
        }

        public int getAnimationMode() {
                r0 = this;
                int r0 = r0.f55061c
                return r0
        }

        public float getBackgroundOverlayColorAlpha() {
                r0 = this;
                float r0 = r0.f55062d
                return r0
        }

        public int getMaxInlineActionWidth() {
                r0 = this;
                int r0 = r0.f55065g
                return r0
        }

        public int getMaxWidth() {
                r0 = this;
                int r0 = r0.f55064f
                return r0
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
                r2 = this;
                super.onAttachedToWindow()
                com.google.android.material.snackbar.BaseTransientBottomBar<?> r0 = r2.f55059a
                if (r0 == 0) goto L1a
                com.google.android.material.snackbar.BaseTransientBottomBar$g r1 = r0.f55039i
                android.view.WindowInsets r1 = r1.getRootWindowInsets()
                if (r1 == 0) goto L1a
                android.graphics.Insets r1 = r1.getMandatorySystemGestureInsets()
                int r1 = r1.bottom
                r0.f55047r = r1
                r0.j()
            L1a:
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                x2.E.c.b(r2)
                return
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onDetachedFromWindow() {
                r5 = this;
                super.onDetachedFromWindow()
                com.google.android.material.snackbar.BaseTransientBottomBar<?> r5 = r5.f55059a
                if (r5 == 0) goto L3c
                com.google.android.material.snackbar.h r0 = com.google.android.material.snackbar.h.b()
                com.google.android.material.snackbar.BaseTransientBottomBar$c r1 = r5.w
                java.lang.Object r2 = r0.f55084a
                monitor-enter(r2)
                boolean r3 = r0.c(r1)     // Catch: java.lang.Throwable -> L39
                r4 = 1
                if (r3 != 0) goto L2b
                com.google.android.material.snackbar.h$c r0 = r0.f55087d     // Catch: java.lang.Throwable -> L39
                r3 = 0
                if (r0 == 0) goto L26
                java.lang.ref.WeakReference<com.google.android.material.snackbar.h$b> r0 = r0.f55089a     // Catch: java.lang.Throwable -> L39
                java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L39
                if (r0 != r1) goto L26
                r0 = r4
                goto L27
            L26:
                r0 = r3
            L27:
                if (r0 == 0) goto L2a
                goto L2b
            L2a:
                r4 = r3
            L2b:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L39
                if (r4 == 0) goto L3c
                android.os.Handler r0 = com.google.android.material.snackbar.BaseTransientBottomBar.f55026A
                com.google.android.material.snackbar.e r1 = new com.google.android.material.snackbar.e
                r1.<init>(r5)
                r0.post(r1)
                return
            L39:
                r5 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L39
                throw r5
            L3c:
                return
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
                r0 = this;
                super.onLayout(r1, r2, r3, r4, r5)
                com.google.android.material.snackbar.BaseTransientBottomBar<?> r0 = r0.f55059a
                if (r0 == 0) goto L11
                boolean r1 = r0.f55049t
                if (r1 == 0) goto L11
                r0.i()
                r1 = 0
                r0.f55049t = r1
            L11:
                return
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int r2, int r3) {
                r1 = this;
                super.onMeasure(r2, r3)
                int r2 = r1.f55064f
                if (r2 <= 0) goto L16
                int r0 = r1.getMeasuredWidth()
                if (r0 <= r2) goto L16
                r0 = 1073741824(0x40000000, float:2.0)
                int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
                super.onMeasure(r2, r3)
            L16:
                return
        }

        public void setAnimationMode(int r1) {
                r0 = this;
                r0.f55061c = r1
                return
        }

        @Override // android.view.View
        public void setBackground(android.graphics.drawable.Drawable r1) {
                r0 = this;
                r0.setBackgroundDrawable(r1)
                return
        }

        @Override // android.view.View
        public void setBackgroundDrawable(android.graphics.drawable.Drawable r2) {
                r1 = this;
                if (r2 == 0) goto L14
                android.content.res.ColorStateList r0 = r1.f55066h
                if (r0 == 0) goto L14
                android.graphics.drawable.Drawable r2 = r2.mutate()
                android.content.res.ColorStateList r0 = r1.f55066h
                r2.setTintList(r0)
                android.graphics.PorterDuff$Mode r0 = r1.f55067j
                r2.setTintMode(r0)
            L14:
                super.setBackgroundDrawable(r2)
                return
        }

        @Override // android.view.View
        public void setBackgroundTintList(android.content.res.ColorStateList r2) {
                r1 = this;
                r1.f55066h = r2
                android.graphics.drawable.Drawable r0 = r1.getBackground()
                if (r0 == 0) goto L21
                android.graphics.drawable.Drawable r0 = r1.getBackground()
                android.graphics.drawable.Drawable r0 = r0.mutate()
                r0.setTintList(r2)
                android.graphics.PorterDuff$Mode r2 = r1.f55067j
                r0.setTintMode(r2)
                android.graphics.drawable.Drawable r2 = r1.getBackground()
                if (r0 == r2) goto L21
                super.setBackgroundDrawable(r0)
            L21:
                return
        }

        @Override // android.view.View
        public void setBackgroundTintMode(android.graphics.PorterDuff.Mode r2) {
                r1 = this;
                r1.f55067j = r2
                android.graphics.drawable.Drawable r0 = r1.getBackground()
                if (r0 == 0) goto L1c
                android.graphics.drawable.Drawable r0 = r1.getBackground()
                android.graphics.drawable.Drawable r0 = r0.mutate()
                r0.setTintMode(r2)
                android.graphics.drawable.Drawable r2 = r1.getBackground()
                if (r0 == r2) goto L1c
                super.setBackgroundDrawable(r0)
            L1c:
                return
        }

        @Override // android.view.View
        public void setLayoutParams(android.view.ViewGroup.LayoutParams r5) {
                r4 = this;
                super.setLayoutParams(r5)
                boolean r0 = r4.l
                if (r0 != 0) goto L25
                boolean r0 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
                if (r0 == 0) goto L25
                android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
                android.graphics.Rect r0 = new android.graphics.Rect
                int r1 = r5.leftMargin
                int r2 = r5.topMargin
                int r3 = r5.rightMargin
                int r5 = r5.bottomMargin
                r0.<init>(r1, r2, r3, r5)
                r4.f55068k = r0
                com.google.android.material.snackbar.BaseTransientBottomBar<?> r4 = r4.f55059a
                if (r4 == 0) goto L25
                o3.b r5 = com.google.android.material.snackbar.BaseTransientBottomBar.f55028x
                r4.j()
            L25:
                return
        }

        @Override // android.view.View
        public void setOnClickListener(android.view.View.OnClickListener r2) {
                r1 = this;
                if (r2 == 0) goto L4
                r0 = 0
                goto L6
            L4:
                com.google.android.material.snackbar.BaseTransientBottomBar$g$a r0 = com.google.android.material.snackbar.BaseTransientBottomBar.g.f55058x
            L6:
                r1.setOnTouchListener(r0)
                super.setOnClickListener(r2)
                return
        }
    }

    static {
            o3.b r0 = Xe.b.f26356b
            com.google.android.material.snackbar.BaseTransientBottomBar.f55028x = r0
            android.view.animation.LinearInterpolator r0 = Xe.b.f26355a
            com.google.android.material.snackbar.BaseTransientBottomBar.f55029y = r0
            o3.c r0 = Xe.b.f26358d
            com.google.android.material.snackbar.BaseTransientBottomBar.f55030z = r0
            r0 = 2130969869(0x7f04050d, float:1.7548432E38)
            int[] r0 = new int[]{r0}
            com.google.android.material.snackbar.BaseTransientBottomBar.f55027B = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            com.google.android.material.snackbar.BaseTransientBottomBar$a r2 = new com.google.android.material.snackbar.BaseTransientBottomBar$a
            r2.<init>()
            r0.<init>(r1, r2)
            com.google.android.material.snackbar.BaseTransientBottomBar.f55026A = r0
            return
    }

    public BaseTransientBottomBar(android.content.Context r5, android.view.ViewGroup r6, com.google.android.material.snackbar.SnackbarContentLayout r7, com.google.android.material.snackbar.SnackbarContentLayout r8) {
            r4 = this;
            r4.<init>()
            com.google.android.material.snackbar.BaseTransientBottomBar$b r0 = new com.google.android.material.snackbar.BaseTransientBottomBar$b
            r0.<init>(r4)
            r4.f55042m = r0
            com.google.android.material.snackbar.BaseTransientBottomBar$c r0 = new com.google.android.material.snackbar.BaseTransientBottomBar$c
            r0.<init>(r4)
            r4.w = r0
            if (r7 == 0) goto Ldb
            if (r8 == 0) goto Ld3
            r4.f55037g = r6
            r4.f55040j = r8
            r4.f55038h = r5
            int[] r8 = p365rf.x.f75128a
            java.lang.String r0 = "Theme.AppCompat"
            p365rf.x.c(r5, r8, r0)
            android.view.LayoutInflater r8 = android.view.LayoutInflater.from(r5)
            int[] r0 = com.google.android.material.snackbar.BaseTransientBottomBar.f55027B
            android.content.res.TypedArray r0 = r5.obtainStyledAttributes(r0)
            r1 = 0
            r2 = -1
            int r3 = r0.getResourceId(r1, r2)
            r0.recycle()
            if (r3 == r2) goto L3b
            r0 = 2131559528(0x7f0d0468, float:1.8744403E38)
            goto L3e
        L3b:
            r0 = 2131558898(0x7f0d01f2, float:1.8743125E38)
        L3e:
            android.view.View r6 = r8.inflate(r0, r6, r1)
            com.google.android.material.snackbar.BaseTransientBottomBar$g r6 = (com.google.android.material.snackbar.BaseTransientBottomBar.g) r6
            r4.f55039i = r6
            com.google.android.material.snackbar.BaseTransientBottomBar.g.a(r6, r4)
            float r8 = r6.getActionTextColorAlpha()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 == 0) goto L69
            android.widget.Button r0 = r7.f55073b
            int r0 = r0.getCurrentTextColor()
            r1 = 2130968955(0x7f04017b, float:1.7546578E38)
            int r1 = F2.a.g(r7, r1)
            int r8 = F2.a.j(r8, r1, r0)
            android.widget.Button r0 = r7.f55073b
            r0.setTextColor(r8)
        L69:
            int r8 = r6.getMaxInlineActionWidth()
            r7.setMaxInlineActionWidth(r8)
            r6.addView(r7)
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            r7 = 1
            r6.setAccessibilityLiveRegion(r7)
            r6.setImportantForAccessibility(r7)
            r6.setFitsSystemWindows(r7)
            Df.d r7 = new Df.d
            r7.<init>(r4)
            x2.E.d.m(r6, r7)
            Df.e r7 = new Df.e
            r7.<init>(r4)
            p468x2.E.k(r6, r7)
            java.lang.String r6 = "accessibility"
            java.lang.Object r6 = r5.getSystemService(r6)
            android.view.accessibility.AccessibilityManager r6 = (android.view.accessibility.AccessibilityManager) r6
            r4.f55051v = r6
            r6 = 2130969604(0x7f040404, float:1.7547895E38)
            r7 = 250(0xfa, float:3.5E-43)
            int r7 = p404tf.k.c(r5, r6, r7)
            r4.f55033c = r7
            r7 = 150(0x96, float:2.1E-43)
            int r6 = p404tf.k.c(r5, r6, r7)
            r4.f55031a = r6
            r6 = 2130969607(0x7f040407, float:1.75479E38)
            r7 = 75
            int r6 = p404tf.k.c(r5, r6, r7)
            r4.f55032b = r6
            android.view.animation.LinearInterpolator r6 = com.google.android.material.snackbar.BaseTransientBottomBar.f55029y
            r7 = 2130969620(0x7f040414, float:1.7547927E38)
            android.animation.TimeInterpolator r6 = p404tf.k.d(r5, r7, r6)
            r4.f55034d = r6
            o3.c r6 = com.google.android.material.snackbar.BaseTransientBottomBar.f55030z
            android.animation.TimeInterpolator r6 = p404tf.k.d(r5, r7, r6)
            r4.f55036f = r6
            o3.b r6 = com.google.android.material.snackbar.BaseTransientBottomBar.f55028x
            android.animation.TimeInterpolator r5 = p404tf.k.d(r5, r7, r6)
            r4.f55035e = r5
            return
        Ld3:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Transient bottom bar must have non-null callback"
            r4.<init>(r5)
            throw r4
        Ldb:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Transient bottom bar must have non-null content"
            r4.<init>(r5)
            throw r4
    }

    public final void a(com.google.android.material.snackbar.Snackbar.a r2) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            java.util.ArrayList r0 = r1.f55050u
            if (r0 != 0) goto Le
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f55050u = r0
        Le:
            java.util.ArrayList r1 = r1.f55050u
            r1.add(r2)
            return
    }

    public void b() {
            r1 = this;
            r0 = 3
            r1.c(r0)
            return
    }

    public final void c(int r4) {
            r3 = this;
            com.google.android.material.snackbar.h r0 = com.google.android.material.snackbar.h.b()
            com.google.android.material.snackbar.BaseTransientBottomBar$c r3 = r3.w
            java.lang.Object r1 = r0.f55084a
            monitor-enter(r1)
            boolean r2 = r0.c(r3)     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L17
            com.google.android.material.snackbar.h$c r3 = r0.f55086c     // Catch: java.lang.Throwable -> L15
            r0.a(r3, r4)     // Catch: java.lang.Throwable -> L15
            goto L2d
        L15:
            r3 = move-exception
            goto L2f
        L17:
            com.google.android.material.snackbar.h$c r2 = r0.f55087d     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L25
            java.lang.ref.WeakReference<com.google.android.material.snackbar.h$b> r2 = r2.f55089a     // Catch: java.lang.Throwable -> L15
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L15
            if (r2 != r3) goto L25
            r3 = 1
            goto L26
        L25:
            r3 = 0
        L26:
            if (r3 == 0) goto L2d
            com.google.android.material.snackbar.h$c r3 = r0.f55087d     // Catch: java.lang.Throwable -> L15
            r0.a(r3, r4)     // Catch: java.lang.Throwable -> L15
        L2d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            return
        L2f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r3
    }

    public final android.view.View d() {
            r0 = this;
            com.google.android.material.snackbar.BaseTransientBottomBar$d r0 = r0.l
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            java.lang.ref.WeakReference<android.view.View> r0 = r0.f55056b
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            return r0
    }

    public final void e(int r5) {
            r4 = this;
            com.google.android.material.snackbar.h r0 = com.google.android.material.snackbar.h.b()
            com.google.android.material.snackbar.BaseTransientBottomBar$c r1 = r4.w
            java.lang.Object r2 = r0.f55084a
            monitor-enter(r2)
            boolean r1 = r0.c(r1)     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L2f
            r1 = 0
            r0.f55086c = r1     // Catch: java.lang.Throwable -> L2d
            com.google.android.material.snackbar.h$c r3 = r0.f55087d     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L2f
            if (r3 == 0) goto L2f
            r0.f55086c = r3     // Catch: java.lang.Throwable -> L2d
            r0.f55087d = r1     // Catch: java.lang.Throwable -> L2d
            java.lang.ref.WeakReference<com.google.android.material.snackbar.h$b> r3 = r3.f55089a     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L2d
            com.google.android.material.snackbar.h$b r3 = (com.google.android.material.snackbar.h.b) r3     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L2a
            r3.a()     // Catch: java.lang.Throwable -> L2d
            goto L2f
        L2a:
            r0.f55086c = r1     // Catch: java.lang.Throwable -> L2d
            goto L2f
        L2d:
            r4 = move-exception
            goto L5c
        L2f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2d
            java.util.ArrayList r0 = r4.f55050u
            if (r0 == 0) goto L4a
            int r0 = r0.size()
            int r0 = r0 + (-1)
        L3a:
            if (r0 < 0) goto L4a
            java.util.ArrayList r1 = r4.f55050u
            java.lang.Object r1 = r1.get(r0)
            com.google.android.material.snackbar.BaseTransientBottomBar$e r1 = (com.google.android.material.snackbar.BaseTransientBottomBar.e) r1
            r1.a(r4, r5)
            int r0 = r0 + (-1)
            goto L3a
        L4a:
            com.google.android.material.snackbar.BaseTransientBottomBar$g r5 = r4.f55039i
            android.view.ViewParent r5 = r5.getParent()
            boolean r0 = r5 instanceof android.view.ViewGroup
            if (r0 == 0) goto L5b
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            com.google.android.material.snackbar.BaseTransientBottomBar$g r4 = r4.f55039i
            r5.removeView(r4)
        L5b:
            return
        L5c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2d
            throw r4
    }

    public final void f() {
            r3 = this;
            com.google.android.material.snackbar.h r0 = com.google.android.material.snackbar.h.b()
            com.google.android.material.snackbar.BaseTransientBottomBar$c r1 = r3.w
            java.lang.Object r2 = r0.f55084a
            monitor-enter(r2)
            boolean r1 = r0.c(r1)     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L17
            com.google.android.material.snackbar.h$c r1 = r0.f55086c     // Catch: java.lang.Throwable -> L15
            r0.f(r1)     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r3 = move-exception
            goto L33
        L17:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            java.util.ArrayList r0 = r3.f55050u
            if (r0 == 0) goto L32
            int r0 = r0.size()
            int r0 = r0 + (-1)
        L22:
            if (r0 < 0) goto L32
            java.util.ArrayList r1 = r3.f55050u
            java.lang.Object r1 = r1.get(r0)
            com.google.android.material.snackbar.BaseTransientBottomBar$e r1 = (com.google.android.material.snackbar.BaseTransientBottomBar.e) r1
            r1.b(r3)
            int r0 = r0 + (-1)
            goto L22
        L32:
            return
        L33:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r3
    }

    public final void g(int r2) {
            r1 = this;
            android.view.ViewGroup r0 = r1.f55037g
            android.view.View r0 = r0.findViewById(r2)
            if (r0 == 0) goto Lc
            r1.h(r0)
            return
        Lc:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unable to find anchor view with id: "
            java.lang.String r2 = F9.c.a(r2, r0)
            r1.<init>(r2)
            throw r1
    }

    public final void h(android.view.View r3) {
            r2 = this;
            com.google.android.material.snackbar.BaseTransientBottomBar$d r0 = r2.l
            if (r0 == 0) goto L7
            r0.a()
        L7:
            if (r3 != 0) goto Lb
            r3 = 0
            goto L23
        Lb:
            com.google.android.material.snackbar.BaseTransientBottomBar$d r0 = new com.google.android.material.snackbar.BaseTransientBottomBar$d
            r0.<init>(r2, r3)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            boolean r1 = r3.isAttachedToWindow()
            if (r1 == 0) goto L1f
            android.view.ViewTreeObserver r1 = r3.getViewTreeObserver()
            r1.addOnGlobalLayoutListener(r0)
        L1f:
            r3.addOnAttachStateChangeListener(r0)
            r3 = r0
        L23:
            r2.l = r3
            return
    }

    public final void i() {
            r3 = this;
            r0 = 0
            r1 = 1
            android.view.accessibility.AccessibilityManager r2 = r3.f55051v
            if (r2 != 0) goto L7
            goto L15
        L7:
            java.util.List r2 = r2.getEnabledAccessibilityServiceList(r1)
            if (r2 == 0) goto L14
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L14
            goto L15
        L14:
            r1 = r0
        L15:
            com.google.android.material.snackbar.BaseTransientBottomBar$g r2 = r3.f55039i
            if (r1 == 0) goto L22
            com.google.android.material.snackbar.g r0 = new com.google.android.material.snackbar.g
            r0.<init>(r3)
            r2.post(r0)
            return
        L22:
            android.view.ViewParent r1 = r2.getParent()
            if (r1 == 0) goto L2b
            r2.setVisibility(r0)
        L2b:
            r3.f()
            return
    }

    public final void j() {
            r7 = this;
            com.google.android.material.snackbar.BaseTransientBottomBar$g r0 = r7.f55039i
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            boolean r2 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r2 != 0) goto Lc
            goto L7c
        Lc:
            android.graphics.Rect r2 = r0.f55068k
            if (r2 != 0) goto L12
            goto L7c
        L12:
            android.view.ViewParent r2 = r0.getParent()
            if (r2 != 0) goto L19
            goto L7c
        L19:
            android.view.View r2 = r7.d()
            if (r2 == 0) goto L22
            int r2 = r7.f55046q
            goto L24
        L22:
            int r2 = r7.f55043n
        L24:
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            android.graphics.Rect r3 = r0.f55068k
            int r4 = r3.bottom
            int r4 = r4 + r2
            int r2 = r3.left
            int r5 = r7.f55044o
            int r2 = r2 + r5
            int r5 = r3.right
            int r6 = r7.f55045p
            int r5 = r5 + r6
            int r3 = r3.top
            int r6 = r1.bottomMargin
            if (r6 != r4) goto L4a
            int r6 = r1.leftMargin
            if (r6 != r2) goto L4a
            int r6 = r1.rightMargin
            if (r6 != r5) goto L4a
            int r6 = r1.topMargin
            if (r6 == r3) goto L48
            goto L4a
        L48:
            r6 = 0
            goto L4b
        L4a:
            r6 = 1
        L4b:
            if (r6 == 0) goto L58
            r1.bottomMargin = r4
            r1.leftMargin = r2
            r1.rightMargin = r5
            r1.topMargin = r3
            r0.requestLayout()
        L58:
            if (r6 != 0) goto L60
            int r1 = r7.f55048s
            int r2 = r7.f55047r
            if (r1 == r2) goto L7c
        L60:
            int r1 = r7.f55047r
            if (r1 <= 0) goto L7c
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            boolean r2 = r1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r2 == 0) goto L7c
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r1
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r1 = r1.f30459a
            boolean r1 = r1 instanceof com.google.android.material.behavior.SwipeDismissBehavior
            if (r1 == 0) goto L7c
            com.google.android.material.snackbar.BaseTransientBottomBar$b r7 = r7.f55042m
            r0.removeCallbacks(r7)
            r0.post(r7)
        L7c:
            return
    }
}
