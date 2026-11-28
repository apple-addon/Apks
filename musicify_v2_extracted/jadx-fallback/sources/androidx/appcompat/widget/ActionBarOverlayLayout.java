package androidx.appcompat.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends android.view.ViewGroup implements p330q.D, p468x2.InterfaceC6770n, p468x2.InterfaceC6771o {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int[] f29538h0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final p468x2.V f29539i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final android.graphics.Rect f29540j0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final android.graphics.Rect f29541H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final android.graphics.Rect f29542L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final android.graphics.Rect f29543M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p468x2.V f29544Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p468x2.V f29545T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public p468x2.V f29546U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p468x2.V f29547V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public androidx.appcompat.widget.ActionBarOverlayLayout.d f29548W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29549a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public android.widget.OverScroller f29550a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29551b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public android.view.ViewPropertyAnimator f29552b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.widget.ContentFrameLayout f29553c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final androidx.appcompat.widget.ActionBarOverlayLayout.a f29554c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.appcompat.widget.ActionBarContainer f29555d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final androidx.appcompat.widget.ActionBarOverlayLayout.b f29556d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p330q.E f29557e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final androidx.appcompat.widget.ActionBarOverlayLayout.c f29558e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.graphics.drawable.Drawable f29559f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p468x2.C6772p f29560f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29561g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final androidx.appcompat.widget.ActionBarOverlayLayout.f f29562g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29563h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f29564j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29565k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29566x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final android.graphics.Rect f29567y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.ActionBarOverlayLayout f29568a;

        public a(androidx.appcompat.widget.ActionBarOverlayLayout r1) {
                r0 = this;
                r0.f29568a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                r1 = 0
                androidx.appcompat.widget.ActionBarOverlayLayout r0 = r0.f29568a
                r0.f29552b0 = r1
                r1 = 0
                r0.f29565k = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                r1 = 0
                androidx.appcompat.widget.ActionBarOverlayLayout r0 = r0.f29568a
                r0.f29552b0 = r1
                r1 = 0
                r0.f29565k = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.ActionBarOverlayLayout f29569a;

        public b(androidx.appcompat.widget.ActionBarOverlayLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f29569a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                androidx.appcompat.widget.ActionBarOverlayLayout r2 = r2.f29569a
                r2.q()
                androidx.appcompat.widget.ActionBarContainer r0 = r2.f29555d
                android.view.ViewPropertyAnimator r0 = r0.animate()
                r1 = 0
                android.view.ViewPropertyAnimator r0 = r0.translationY(r1)
                androidx.appcompat.widget.ActionBarOverlayLayout$a r1 = r2.f29554c0
                android.view.ViewPropertyAnimator r0 = r0.setListener(r1)
                r2.f29552b0 = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.widget.ActionBarOverlayLayout f29570a;

        public c(androidx.appcompat.widget.ActionBarOverlayLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f29570a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                androidx.appcompat.widget.ActionBarOverlayLayout r2 = r2.f29570a
                r2.q()
                androidx.appcompat.widget.ActionBarContainer r0 = r2.f29555d
                android.view.ViewPropertyAnimator r0 = r0.animate()
                androidx.appcompat.widget.ActionBarContainer r1 = r2.f29555d
                int r1 = r1.getHeight()
                int r1 = -r1
                float r1 = (float) r1
                android.view.ViewPropertyAnimator r0 = r0.translationY(r1)
                androidx.appcompat.widget.ActionBarOverlayLayout$a r1 = r2.f29554c0
                android.view.ViewPropertyAnimator r0 = r0.setListener(r1)
                r2.f29552b0 = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends android.view.ViewGroup.MarginLayoutParams {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends android.view.View {
        @Override // android.view.View
        public final int getWindowSystemUiVisibility() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    static {
            r0 = 2130968584(0x7f040008, float:1.7545826E38)
            r1 = 16842841(0x1010059, float:2.3693807E-38)
            int[] r0 = new int[]{r0, r1}
            androidx.appcompat.widget.ActionBarOverlayLayout.f29538h0 = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L18
            x2.V$c r0 = new x2.V$c
            r0.<init>()
            goto L1d
        L18:
            x2.V$b r0 = new x2.V$b
            r0.<init>()
        L1d:
            r1 = 0
            r2 = 1
            n2.b r1 = p272n2.b.a(r1, r2, r1, r2)
            r0.f(r1)
            x2.V r0 = r0.b()
            androidx.appcompat.widget.ActionBarOverlayLayout.f29539i0 = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            androidx.appcompat.widget.ActionBarOverlayLayout.f29540j0 = r0
            return
    }

    public ActionBarOverlayLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public ActionBarOverlayLayout(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r2 = 0
            r0.f29551b = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r0.f29567y = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r0.f29541H = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r0.f29542L = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r0.f29543M = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            x2.V r2 = p468x2.V.f82817b
            r0.f29544Q = r2
            r0.f29545T = r2
            r0.f29546U = r2
            r0.f29547V = r2
            androidx.appcompat.widget.ActionBarOverlayLayout$a r2 = new androidx.appcompat.widget.ActionBarOverlayLayout$a
            r2.<init>(r0)
            r0.f29554c0 = r2
            androidx.appcompat.widget.ActionBarOverlayLayout$b r2 = new androidx.appcompat.widget.ActionBarOverlayLayout$b
            r2.<init>(r0)
            r0.f29556d0 = r2
            androidx.appcompat.widget.ActionBarOverlayLayout$c r2 = new androidx.appcompat.widget.ActionBarOverlayLayout$c
            r2.<init>(r0)
            r0.f29558e0 = r2
            r0.r(r1)
            x2.p r2 = new x2.p
            r2.<init>()
            r0.f29560f0 = r2
            androidx.appcompat.widget.ActionBarOverlayLayout$f r2 = new androidx.appcompat.widget.ActionBarOverlayLayout$f
            r2.<init>(r1)
            r1 = 1
            r2.setWillNotDraw(r1)
            r0.f29562g0 = r2
            r0.addView(r2)
            return
    }

    public static boolean p(android.view.View r4, android.graphics.Rect r5, boolean r6) {
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r4 = (androidx.appcompat.widget.ActionBarOverlayLayout.e) r4
            int r0 = r4.leftMargin
            int r1 = r5.left
            r2 = 1
            if (r0 == r1) goto L11
            r4.leftMargin = r1
            r0 = r2
            goto L12
        L11:
            r0 = 0
        L12:
            int r1 = r4.topMargin
            int r3 = r5.top
            if (r1 == r3) goto L1b
            r4.topMargin = r3
            r0 = r2
        L1b:
            int r1 = r4.rightMargin
            int r3 = r5.right
            if (r1 == r3) goto L24
            r4.rightMargin = r3
            r0 = r2
        L24:
            if (r6 == 0) goto L2f
            int r6 = r4.bottomMargin
            int r5 = r5.bottom
            if (r6 == r5) goto L2f
            r4.bottomMargin = r5
            return r2
        L2f:
            return r0
    }

    @Override // p330q.D
    public final boolean a() {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            boolean r0 = r0.a()
            return r0
    }

    @Override // p330q.D
    public final void b(androidx.appcompat.view.menu.f r1, androidx.appcompat.view.menu.j.a r2) {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            r0.b(r1, r2)
            return
    }

    @Override // p330q.D
    public final boolean c() {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            boolean r0 = r0.c()
            return r0
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            boolean r0 = r1 instanceof androidx.appcompat.widget.ActionBarOverlayLayout.e
            return r0
    }

    @Override // p330q.D
    public final boolean d() {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            boolean r0 = r0.d()
            return r0
    }

    @Override // android.view.View
    public final void draw(android.graphics.Canvas r6) {
            r5 = this;
            super.draw(r6)
            android.graphics.drawable.Drawable r0 = r5.f29559f
            if (r0 == 0) goto L39
            androidx.appcompat.widget.ActionBarContainer r0 = r5.f29555d
            int r0 = r0.getVisibility()
            r1 = 0
            if (r0 != 0) goto L23
            androidx.appcompat.widget.ActionBarContainer r0 = r5.f29555d
            int r0 = r0.getBottom()
            float r0 = (float) r0
            androidx.appcompat.widget.ActionBarContainer r2 = r5.f29555d
            float r2 = r2.getTranslationY()
            float r2 = r2 + r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r0
            int r0 = (int) r2
            goto L24
        L23:
            r0 = r1
        L24:
            android.graphics.drawable.Drawable r2 = r5.f29559f
            int r3 = r5.getWidth()
            android.graphics.drawable.Drawable r4 = r5.f29559f
            int r4 = r4.getIntrinsicHeight()
            int r4 = r4 + r0
            r2.setBounds(r1, r0, r3, r4)
            android.graphics.drawable.Drawable r5 = r5.f29559f
            r5.draw(r6)
        L39:
            return
    }

    @Override // p330q.D
    public final boolean e() {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            boolean r0 = r0.e()
            return r0
    }

    @Override // p330q.D
    public final void f() {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            r0.f()
            return
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(android.graphics.Rect r1) {
            r0 = this;
            boolean r0 = super.fitSystemWindows(r1)
            return r0
    }

    @Override // p330q.D
    public final boolean g() {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            boolean r0 = r0.g()
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r1 = this;
            androidx.appcompat.widget.ActionBarOverlayLayout$e r1 = new androidx.appcompat.widget.ActionBarOverlayLayout$e
            r0 = -1
            r1.<init>(r0, r0)
            return r1
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r2) {
            r1 = this;
            androidx.appcompat.widget.ActionBarOverlayLayout$e r0 = new androidx.appcompat.widget.ActionBarOverlayLayout$e
            android.content.Context r1 = r1.getContext()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            androidx.appcompat.widget.ActionBarOverlayLayout$e r0 = new androidx.appcompat.widget.ActionBarOverlayLayout$e
            r0.<init>(r1)
            return r0
    }

    public int getActionBarHideOffset() {
            r0 = this;
            androidx.appcompat.widget.ActionBarContainer r0 = r0.f29555d
            if (r0 == 0) goto Lb
            float r0 = r0.getTranslationY()
            int r0 = (int) r0
            int r0 = -r0
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
            r1 = this;
            x2.p r1 = r1.f29560f0
            int r0 = r1.f82877a
            int r1 = r1.f82878b
            r1 = r1 | r0
            return r1
    }

    public java.lang.CharSequence getTitle() {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            java.lang.CharSequence r0 = r0.getTitle()
            return r0
    }

    @Override // p330q.D
    public final void h(int r2) {
            r1 = this;
            r1.s()
            r0 = 2
            if (r2 == r0) goto L19
            r0 = 5
            if (r2 == r0) goto L13
            r0 = 109(0x6d, float:1.53E-43)
            if (r2 == r0) goto Le
            return
        Le:
            r2 = 1
            r1.setOverlayMode(r2)
            return
        L13:
            q.E r1 = r1.f29557e
            r1.getClass()
            return
        L19:
            q.E r1 = r1.f29557e
            r1.getClass()
            return
    }

    @Override // p468x2.InterfaceC6770n
    public final void i(android.view.View r1, android.view.View r2, int r3, int r4) {
            r0 = this;
            if (r4 != 0) goto L5
            r0.onNestedScrollAccepted(r1, r2, r3)
        L5:
            return
    }

    @Override // p468x2.InterfaceC6770n
    public final void j(android.view.View r1, int r2) {
            r0 = this;
            if (r2 != 0) goto L5
            r0.onStopNestedScroll(r1)
        L5:
            return
    }

    @Override // p468x2.InterfaceC6770n
    public final void k(android.view.View r1, int r2, int r3, int[] r4, int r5) {
            r0 = this;
            return
    }

    @Override // p330q.D
    public final void l() {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            r0.m()
            return
    }

    @Override // p468x2.InterfaceC6771o
    public final void m(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int[] r7) {
            r0 = this;
            r0.n(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // p468x2.InterfaceC6770n
    public final void n(android.view.View r1, int r2, int r3, int r4, int r5, int r6) {
            r0 = this;
            if (r6 != 0) goto L5
            r0.onNestedScroll(r1, r2, r3, r4, r5)
        L5:
            return
    }

    @Override // p468x2.InterfaceC6770n
    public final boolean o(android.view.View r1, android.view.View r2, int r3, int r4) {
            r0 = this;
            if (r4 != 0) goto La
            boolean r0 = r0.onStartNestedScroll(r1, r2, r3)
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // android.view.View
    public final android.view.WindowInsets onApplyWindowInsets(android.view.WindowInsets r7) {
            r6 = this;
            r6.s()
            x2.V r7 = p468x2.V.h(r6, r7)
            android.graphics.Rect r0 = new android.graphics.Rect
            int r1 = r7.b()
            int r2 = r7.d()
            int r3 = r7.c()
            int r4 = r7.a()
            r0.<init>(r1, r2, r3, r4)
            androidx.appcompat.widget.ActionBarContainer r1 = r6.f29555d
            r2 = 0
            boolean r0 = p(r1, r0, r2)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            android.graphics.Rect r1 = r6.f29567y
            x2.E.d.a(r6, r7, r1)
            int r2 = r1.left
            int r3 = r1.top
            int r4 = r1.right
            int r5 = r1.bottom
            x2.V$k r7 = r7.f82818a
            x2.V r2 = r7.n(r2, r3, r4, r5)
            r6.f29544Q = r2
            x2.V r3 = r6.f29545T
            boolean r2 = r3.equals(r2)
            r3 = 1
            if (r2 != 0) goto L48
            x2.V r0 = r6.f29544Q
            r6.f29545T = r0
            r0 = r3
        L48:
            android.graphics.Rect r2 = r6.f29541H
            boolean r4 = r2.equals(r1)
            if (r4 != 0) goto L54
            r2.set(r1)
            goto L55
        L54:
            r3 = r0
        L55:
            if (r3 == 0) goto L5a
            r6.requestLayout()
        L5a:
            x2.V r6 = r7.a()
            x2.V$k r6 = r6.f82818a
            x2.V r6 = r6.c()
            x2.V$k r6 = r6.f82818a
            x2.V r6 = r6.b()
            android.view.WindowInsets r6 = r6.g()
            return r6
    }

    @Override // android.view.View
    public final void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            super.onConfigurationChanged(r1)
            android.content.Context r1 = r0.getContext()
            r0.r(r1)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            x2.E.c.b(r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r0 = this;
            super.onDetachedFromWindow()
            r0.q()
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
            r4 = this;
            int r5 = r4.getChildCount()
            int r6 = r4.getPaddingLeft()
            int r7 = r4.getPaddingTop()
            r8 = 0
        Ld:
            if (r8 >= r5) goto L37
            android.view.View r9 = r4.getChildAt(r8)
            int r0 = r9.getVisibility()
            r1 = 8
            if (r0 == r1) goto L34
            android.view.ViewGroup$LayoutParams r0 = r9.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r0 = (androidx.appcompat.widget.ActionBarOverlayLayout.e) r0
            int r1 = r9.getMeasuredWidth()
            int r2 = r9.getMeasuredHeight()
            int r3 = r0.leftMargin
            int r3 = r3 + r6
            int r0 = r0.topMargin
            int r0 = r0 + r7
            int r1 = r1 + r3
            int r2 = r2 + r0
            r9.layout(r3, r0, r1, r2)
        L34:
            int r8 = r8 + 1
            goto Ld
        L37:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r13, int r14) {
            r12 = this;
            r12.s()
            androidx.appcompat.widget.ActionBarContainer r1 = r12.f29555d
            r3 = 0
            r5 = 0
            r0 = r12
            r2 = r13
            r4 = r14
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            androidx.appcompat.widget.ActionBarContainer r12 = r0.f29555d
            android.view.ViewGroup$LayoutParams r12 = r12.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r12 = (androidx.appcompat.widget.ActionBarOverlayLayout.e) r12
            androidx.appcompat.widget.ActionBarContainer r13 = r0.f29555d
            int r13 = r13.getMeasuredWidth()
            int r14 = r12.leftMargin
            int r13 = r13 + r14
            int r14 = r12.rightMargin
            int r13 = r13 + r14
            r14 = 0
            int r13 = java.lang.Math.max(r14, r13)
            androidx.appcompat.widget.ActionBarContainer r1 = r0.f29555d
            int r1 = r1.getMeasuredHeight()
            int r3 = r12.topMargin
            int r1 = r1 + r3
            int r12 = r12.bottomMargin
            int r1 = r1 + r12
            int r12 = java.lang.Math.max(r14, r1)
            androidx.appcompat.widget.ActionBarContainer r1 = r0.f29555d
            int r1 = r1.getMeasuredState()
            int r1 = android.view.View.combineMeasuredStates(r14, r1)
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r3 = r0.getWindowSystemUiVisibility()
            r3 = r3 & 256(0x100, float:3.59E-43)
            r5 = 1
            if (r3 == 0) goto L4d
            r3 = r5
            goto L4e
        L4d:
            r3 = r14
        L4e:
            if (r3 == 0) goto L62
            int r6 = r0.f29549a
            boolean r7 = r0.f29563h
            if (r7 == 0) goto L74
            androidx.appcompat.widget.ActionBarContainer r7 = r0.f29555d
            android.view.View r7 = r7.getTabContainer()
            if (r7 == 0) goto L74
            int r7 = r0.f29549a
            int r6 = r6 + r7
            goto L74
        L62:
            androidx.appcompat.widget.ActionBarContainer r6 = r0.f29555d
            int r6 = r6.getVisibility()
            r7 = 8
            if (r6 == r7) goto L73
            androidx.appcompat.widget.ActionBarContainer r6 = r0.f29555d
            int r6 = r6.getMeasuredHeight()
            goto L74
        L73:
            r6 = r14
        L74:
            android.graphics.Rect r7 = r0.f29567y
            android.graphics.Rect r8 = r0.f29542L
            r8.set(r7)
            x2.V r7 = r0.f29544Q
            r0.f29546U = r7
            boolean r7 = r0.f29561g
            if (r7 != 0) goto Laa
            if (r3 != 0) goto Laa
            androidx.appcompat.widget.ActionBarOverlayLayout$f r3 = r0.f29562g0
            x2.V r7 = androidx.appcompat.widget.ActionBarOverlayLayout.f29539i0
            android.graphics.Rect r9 = r0.f29543M
            x2.E.d.a(r3, r7, r9)
            android.graphics.Rect r3 = androidx.appcompat.widget.ActionBarOverlayLayout.f29540j0
            boolean r3 = r9.equals(r3)
            if (r3 != 0) goto Laa
            int r3 = r8.top
            int r3 = r3 + r6
            r8.top = r3
            int r3 = r8.bottom
            r8.bottom = r3
            x2.V r3 = r0.f29546U
            x2.V$k r3 = r3.f82818a
            x2.V r14 = r3.n(r14, r6, r14, r14)
            r0.f29546U = r14
            goto Le3
        Laa:
            x2.V r14 = r0.f29546U
            int r14 = r14.b()
            x2.V r3 = r0.f29546U
            int r3 = r3.d()
            int r3 = r3 + r6
            x2.V r6 = r0.f29546U
            int r6 = r6.c()
            x2.V r7 = r0.f29546U
            int r7 = r7.a()
            n2.b r14 = p272n2.b.a(r14, r3, r6, r7)
            x2.V r3 = r0.f29546U
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 34
            if (r6 < r7) goto Ld5
            x2.V$c r6 = new x2.V$c
            r6.<init>(r3)
            goto Lda
        Ld5:
            x2.V$b r6 = new x2.V$b
            r6.<init>(r3)
        Lda:
            r6.f(r14)
            x2.V r14 = r6.b()
            r0.f29546U = r14
        Le3:
            androidx.appcompat.widget.ContentFrameLayout r14 = r0.f29553c
            p(r14, r8, r5)
            x2.V r14 = r0.f29547V
            x2.V r3 = r0.f29546U
            boolean r14 = r14.equals(r3)
            if (r14 != 0) goto Lfb
            x2.V r14 = r0.f29546U
            r0.f29547V = r14
            androidx.appcompat.widget.ContentFrameLayout r3 = r0.f29553c
            p468x2.E.c(r3, r14)
        Lfb:
            androidx.appcompat.widget.ContentFrameLayout r7 = r0.f29553c
            r9 = 0
            r11 = 0
            r6 = r0
            r8 = r2
            r10 = r4
            r6.measureChildWithMargins(r7, r8, r9, r10, r11)
            androidx.appcompat.widget.ContentFrameLayout r14 = r0.f29553c
            android.view.ViewGroup$LayoutParams r14 = r14.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r14 = (androidx.appcompat.widget.ActionBarOverlayLayout.e) r14
            androidx.appcompat.widget.ContentFrameLayout r3 = r0.f29553c
            int r3 = r3.getMeasuredWidth()
            int r5 = r14.leftMargin
            int r3 = r3 + r5
            int r5 = r14.rightMargin
            int r3 = r3 + r5
            int r13 = java.lang.Math.max(r13, r3)
            androidx.appcompat.widget.ContentFrameLayout r3 = r0.f29553c
            int r3 = r3.getMeasuredHeight()
            int r5 = r14.topMargin
            int r3 = r3 + r5
            int r14 = r14.bottomMargin
            int r3 = r3 + r14
            int r12 = java.lang.Math.max(r12, r3)
            androidx.appcompat.widget.ContentFrameLayout r14 = r0.f29553c
            int r14 = r14.getMeasuredState()
            int r14 = android.view.View.combineMeasuredStates(r1, r14)
            int r1 = r0.getPaddingLeft()
            int r3 = r0.getPaddingRight()
            int r3 = r3 + r1
            int r3 = r3 + r13
            int r13 = r0.getPaddingTop()
            int r1 = r0.getPaddingBottom()
            int r1 = r1 + r13
            int r1 = r1 + r12
            int r12 = r0.getSuggestedMinimumHeight()
            int r12 = java.lang.Math.max(r1, r12)
            int r13 = r0.getSuggestedMinimumWidth()
            int r13 = java.lang.Math.max(r3, r13)
            int r13 = android.view.View.resolveSizeAndState(r13, r2, r14)
            int r14 = r14 << 16
            int r12 = android.view.View.resolveSizeAndState(r12, r4, r14)
            r0.setMeasuredDimension(r13, r12)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(android.view.View r10, float r11, float r12, boolean r13) {
            r9 = this;
            boolean r10 = r9.f29564j
            if (r10 == 0) goto L3a
            if (r13 != 0) goto L7
            goto L3a
        L7:
            android.widget.OverScroller r0 = r9.f29550a0
            int r4 = (int) r12
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = 2147483647(0x7fffffff, float:NaN)
            r1 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r0.fling(r1, r2, r3, r4, r5, r6, r7, r8)
            android.widget.OverScroller r10 = r9.f29550a0
            int r10 = r10.getFinalY()
            androidx.appcompat.widget.ActionBarContainer r11 = r9.f29555d
            int r11 = r11.getHeight()
            if (r10 <= r11) goto L2e
            r9.q()
            androidx.appcompat.widget.ActionBarOverlayLayout$c r10 = r9.f29558e0
            r10.run()
            goto L36
        L2e:
            r9.q()
            androidx.appcompat.widget.ActionBarOverlayLayout$b r10 = r9.f29556d0
            r10.run()
        L36:
            r10 = 1
            r9.f29565k = r10
            return r10
        L3a:
            r9 = 0
            return r9
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(android.view.View r1, float r2, float r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(android.view.View r1, int r2, int r3, int[] r4) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(android.view.View r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            int r1 = r0.l
            int r1 = r1 + r3
            r0.l = r1
            r0.setActionBarHideOffset(r1)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(android.view.View r1, android.view.View r2, int r3) {
            r0 = this;
            x2.p r1 = r0.f29560f0
            r1.f82877a = r3
            int r1 = r0.getActionBarHideOffset()
            r0.l = r1
            r0.q()
            androidx.appcompat.widget.ActionBarOverlayLayout$d r0 = r0.f29548W
            if (r0 == 0) goto L1d
            k.y r0 = (p212k.y) r0
            o.h r1 = r0.f61716s
            if (r1 == 0) goto L1d
            r1.a()
            r1 = 0
            r0.f61716s = r1
        L1d:
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(android.view.View r1, android.view.View r2, int r3) {
            r0 = this;
            r1 = r3 & 2
            if (r1 == 0) goto L10
            androidx.appcompat.widget.ActionBarContainer r1 = r0.f29555d
            int r1 = r1.getVisibility()
            if (r1 == 0) goto Ld
            goto L10
        Ld:
            boolean r0 = r0.f29564j
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(android.view.View r4) {
            r3 = this;
            boolean r4 = r3.f29564j
            if (r4 == 0) goto L25
            boolean r4 = r3.f29565k
            if (r4 != 0) goto L25
            int r4 = r3.l
            androidx.appcompat.widget.ActionBarContainer r0 = r3.f29555d
            int r0 = r0.getHeight()
            r1 = 600(0x258, double:2.964E-321)
            if (r4 > r0) goto L1d
            r3.q()
            androidx.appcompat.widget.ActionBarOverlayLayout$b r4 = r3.f29556d0
            r3.postDelayed(r4, r1)
            goto L25
        L1d:
            r3.q()
            androidx.appcompat.widget.ActionBarOverlayLayout$c r4 = r3.f29558e0
            r3.postDelayed(r4, r1)
        L25:
            return
    }

    @Override // android.view.View
    @java.lang.Deprecated
    public final void onWindowSystemUiVisibilityChanged(int r7) {
            r6 = this;
            super.onWindowSystemUiVisibilityChanged(r7)
            r6.s()
            int r0 = r6.f29566x
            r0 = r0 ^ r7
            r6.f29566x = r7
            r1 = r7 & 4
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L13
            r1 = r3
            goto L14
        L13:
            r1 = r2
        L14:
            r7 = r7 & 256(0x100, float:3.59E-43)
            if (r7 == 0) goto L1a
            r7 = r3
            goto L1b
        L1a:
            r7 = r2
        L1b:
            androidx.appcompat.widget.ActionBarOverlayLayout$d r4 = r6.f29548W
            if (r4 == 0) goto L3d
            r5 = r7 ^ 1
            k.y r4 = (p212k.y) r4
            r4.f61712o = r5
            if (r1 != 0) goto L34
            if (r7 != 0) goto L2a
            goto L34
        L2a:
            boolean r7 = r4.f61713p
            if (r7 != 0) goto L3d
            r4.f61713p = r3
            r4.C(r3)
            goto L3d
        L34:
            boolean r7 = r4.f61713p
            if (r7 == 0) goto L3d
            r4.f61713p = r2
            r4.C(r3)
        L3d:
            r7 = r0 & 256(0x100, float:3.59E-43)
            if (r7 == 0) goto L4a
            androidx.appcompat.widget.ActionBarOverlayLayout$d r7 = r6.f29548W
            if (r7 == 0) goto L4a
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            x2.E.c.b(r6)
        L4a:
            return
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int r1) {
            r0 = this;
            super.onWindowVisibilityChanged(r1)
            r0.f29551b = r1
            androidx.appcompat.widget.ActionBarOverlayLayout$d r0 = r0.f29548W
            if (r0 == 0) goto Ld
            k.y r0 = (p212k.y) r0
            r0.f61711n = r1
        Ld:
            return
    }

    public final void q() {
            r1 = this;
            androidx.appcompat.widget.ActionBarOverlayLayout$b r0 = r1.f29556d0
            r1.removeCallbacks(r0)
            androidx.appcompat.widget.ActionBarOverlayLayout$c r0 = r1.f29558e0
            r1.removeCallbacks(r0)
            android.view.ViewPropertyAnimator r1 = r1.f29552b0
            if (r1 == 0) goto L11
            r1.cancel()
        L11:
            return
    }

    public final void r(android.content.Context r5) {
            r4 = this;
            android.content.Context r0 = r4.getContext()
            android.content.res.Resources$Theme r0 = r0.getTheme()
            int[] r1 = androidx.appcompat.widget.ActionBarOverlayLayout.f29538h0
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r1)
            r1 = 0
            int r2 = r0.getDimensionPixelSize(r1, r1)
            r4.f29549a = r2
            r2 = 1
            android.graphics.drawable.Drawable r3 = r0.getDrawable(r2)
            r4.f29559f = r3
            if (r3 != 0) goto L1f
            r1 = r2
        L1f:
            r4.setWillNotDraw(r1)
            r0.recycle()
            android.widget.OverScroller r0 = new android.widget.OverScroller
            r0.<init>(r5)
            r4.f29550a0 = r0
            return
    }

    public final void s() {
            r2 = this;
            androidx.appcompat.widget.ContentFrameLayout r0 = r2.f29553c
            if (r0 != 0) goto L49
            r0 = 2131361883(0x7f0a005b, float:1.834353E38)
            android.view.View r0 = r2.findViewById(r0)
            androidx.appcompat.widget.ContentFrameLayout r0 = (androidx.appcompat.widget.ContentFrameLayout) r0
            r2.f29553c = r0
            r0 = 2131361884(0x7f0a005c, float:1.8343533E38)
            android.view.View r0 = r2.findViewById(r0)
            androidx.appcompat.widget.ActionBarContainer r0 = (androidx.appcompat.widget.ActionBarContainer) r0
            r2.f29555d = r0
            r0 = 2131361882(0x7f0a005a, float:1.8343529E38)
            android.view.View r0 = r2.findViewById(r0)
            boolean r1 = r0 instanceof p330q.E
            if (r1 == 0) goto L28
            q.E r0 = (p330q.E) r0
            goto L32
        L28:
            boolean r1 = r0 instanceof androidx.appcompat.widget.Toolbar
            if (r1 == 0) goto L35
            androidx.appcompat.widget.Toolbar r0 = (androidx.appcompat.widget.Toolbar) r0
            q.E r0 = r0.getWrapper()
        L32:
            r2.f29557e = r0
            return
        L35:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "Can't make a decor toolbar out of "
            java.lang.String r0 = r1.concat(r0)
            r2.<init>(r0)
            throw r2
        L49:
            return
    }

    public void setActionBarHideOffset(int r3) {
            r2 = this;
            r2.q()
            androidx.appcompat.widget.ActionBarContainer r0 = r2.f29555d
            int r0 = r0.getHeight()
            r1 = 0
            int r3 = java.lang.Math.min(r3, r0)
            int r3 = java.lang.Math.max(r1, r3)
            androidx.appcompat.widget.ActionBarContainer r2 = r2.f29555d
            int r3 = -r3
            float r3 = (float) r3
            r2.setTranslationY(r3)
            return
    }

    public void setActionBarVisibilityCallback(androidx.appcompat.widget.ActionBarOverlayLayout.d r2) {
            r1 = this;
            r1.f29548W = r2
            android.os.IBinder r2 = r1.getWindowToken()
            if (r2 == 0) goto L1c
            androidx.appcompat.widget.ActionBarOverlayLayout$d r2 = r1.f29548W
            int r0 = r1.f29551b
            k.y r2 = (p212k.y) r2
            r2.f61711n = r0
            int r2 = r1.f29566x
            if (r2 == 0) goto L1c
            r1.onWindowSystemUiVisibilityChanged(r2)
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            x2.E.c.b(r1)
        L1c:
            return
    }

    public void setHasNonEmbeddedTabs(boolean r1) {
            r0 = this;
            r0.f29563h = r1
            return
    }

    public void setHideOnContentScrollEnabled(boolean r2) {
            r1 = this;
            boolean r0 = r1.f29564j
            if (r2 == r0) goto Lf
            r1.f29564j = r2
            if (r2 != 0) goto Lf
            r1.q()
            r2 = 0
            r1.setActionBarHideOffset(r2)
        Lf:
            return
    }

    public void setIcon(int r1) {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            r0.setIcon(r1)
            return
    }

    public void setIcon(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            r0.setIcon(r1)
            return
    }

    public void setLogo(int r1) {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            r0.o(r1)
            return
    }

    public void setOverlayMode(boolean r1) {
            r0 = this;
            r0.f29561g = r1
            return
    }

    public void setShowingForActionMode(boolean r1) {
            r0 = this;
            return
    }

    public void setUiOptions(int r1) {
            r0 = this;
            return
    }

    @Override // p330q.D
    public void setWindowCallback(android.view.Window.Callback r1) {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            r0.setWindowCallback(r1)
            return
    }

    @Override // p330q.D
    public void setWindowTitle(java.lang.CharSequence r1) {
            r0 = this;
            r0.s()
            q.E r0 = r0.f29557e
            r0.setWindowTitle(r1)
            return
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
            r0 = this;
            r0 = 0
            return r0
    }
}
