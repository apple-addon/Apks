package com.google.android.material.floatingactionbutton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ExtendedFloatingActionButton extends com.google.android.material.button.MaterialButton implements androidx.coordinatorlayout.widget.CoordinatorLayout.b {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.b f54756n0 = null;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.c f54757o0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.d f54758p0 = null;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.e f54759q0 = null;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f54760V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f f54761W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f f54762a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.h f54763b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.g f54764c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f54765d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f54766e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f54767f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.ExtendedFloatingActionButtonBehavior f54768g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f54769h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f54770i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f54771j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public android.content.res.ColorStateList f54772k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f54773l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f54774m0;

    /* JADX INFO: compiled from: MusicApp */
    public static class ExtendedFloatingActionButtonBehavior<T extends com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton> extends androidx.coordinatorlayout.widget.CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.graphics.Rect f54775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f54776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f54777c;

        public ExtendedFloatingActionButtonBehavior() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f54776b = r0
                r0 = 1
                r1.f54777c = r0
                return
        }

        public ExtendedFloatingActionButtonBehavior(android.content.Context r2, android.util.AttributeSet r3) {
                r1 = this;
                r1.<init>(r2, r3)
                int[] r0 = We.a.f25047q
                android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0)
                r3 = 0
                boolean r3 = r2.getBoolean(r3, r3)
                r1.f54776b = r3
                r3 = 1
                boolean r3 = r2.getBoolean(r3, r3)
                r1.f54777c = r3
                r2.recycle()
                return
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final /* bridge */ /* synthetic */ boolean e(android.graphics.Rect r1, android.view.View r2) {
                r0 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = (com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) r2
                r0 = 0
                return r0
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void h(androidx.coordinatorlayout.widget.CoordinatorLayout.f r1) {
                r0 = this;
                int r0 = r1.f30466h
                if (r0 != 0) goto L8
                r0 = 80
                r1.f30466h = r0
            L8:
                return
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean i(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5) {
                r2 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r4 = (com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) r4
                boolean r0 = r5 instanceof com.google.android.material.appbar.AppBarLayout
                r1 = 0
                if (r0 == 0) goto Ld
                com.google.android.material.appbar.AppBarLayout r5 = (com.google.android.material.appbar.AppBarLayout) r5
                r2.x(r3, r5, r4)
                goto L22
            Ld:
                android.view.ViewGroup$LayoutParams r3 = r5.getLayoutParams()
                boolean r0 = r3 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
                if (r0 == 0) goto L1c
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r3 = r3.f30459a
                boolean r3 = r3 instanceof com.google.android.material.bottomsheet.BottomSheetBehavior
                goto L1d
            L1c:
                r3 = r1
            L1d:
                if (r3 == 0) goto L22
                r2.y(r5, r4)
            L22:
                return r1
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r8, android.view.View r9, int r10) {
                r7 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r9 = (com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) r9
                java.util.List r0 = r8.e(r9)
                int r1 = r0.size()
                r2 = 0
                r3 = r2
            Lc:
                if (r3 >= r1) goto L3d
                java.lang.Object r4 = r0.get(r3)
                android.view.View r4 = (android.view.View) r4
                boolean r5 = r4 instanceof com.google.android.material.appbar.AppBarLayout
                if (r5 == 0) goto L21
                com.google.android.material.appbar.AppBarLayout r4 = (com.google.android.material.appbar.AppBarLayout) r4
                boolean r4 = r7.x(r8, r4, r9)
                if (r4 == 0) goto L3a
                goto L3d
            L21:
                android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
                boolean r6 = r5 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
                if (r6 == 0) goto L30
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r5 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r5
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r5 = r5.f30459a
                boolean r5 = r5 instanceof com.google.android.material.bottomsheet.BottomSheetBehavior
                goto L31
            L30:
                r5 = r2
            L31:
                if (r5 == 0) goto L3a
                boolean r4 = r7.y(r4, r9)
                if (r4 == 0) goto L3a
                goto L3d
            L3a:
                int r3 = r3 + 1
                goto Lc
            L3d:
                r8.q(r9, r10)
                r7 = 1
                return r7
        }

        public final boolean x(androidx.coordinatorlayout.widget.CoordinatorLayout r4, com.google.android.material.appbar.AppBarLayout r5, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r6) {
                r3 = this;
                android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
                boolean r1 = r3.f54776b
                r2 = 0
                if (r1 != 0) goto L10
                boolean r1 = r3.f54777c
                if (r1 != 0) goto L10
                goto L18
            L10:
                int r0 = r0.f30464f
                int r1 = r5.getId()
                if (r0 == r1) goto L19
            L18:
                return r2
            L19:
                android.graphics.Rect r0 = r3.f54775a
                if (r0 != 0) goto L24
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                r3.f54775a = r0
            L24:
                android.graphics.Rect r0 = r3.f54775a
                p365rf.C6256d.a(r4, r5, r0)
                int r4 = r0.bottom
                int r5 = r5.getMinimumHeightForVisibleOverlappingContent()
                r0 = 1
                if (r4 > r5) goto L3d
                boolean r3 = r3.f54777c
                if (r3 == 0) goto L38
                r3 = 2
                goto L39
            L38:
                r3 = r0
            L39:
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.e(r6, r3)
                goto L45
            L3d:
                boolean r3 = r3.f54777c
                if (r3 == 0) goto L42
                r2 = 3
            L42:
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.e(r6, r2)
            L45:
                return r0
        }

        public final boolean y(android.view.View r5, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r6) {
                r4 = this;
                android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
                boolean r1 = r4.f54776b
                r2 = 0
                if (r1 != 0) goto L10
                boolean r1 = r4.f54777c
                if (r1 != 0) goto L10
                goto L18
            L10:
                int r0 = r0.f30464f
                int r1 = r5.getId()
                if (r0 == r1) goto L19
            L18:
                return r2
            L19:
                android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
                int r5 = r5.getTop()
                int r1 = r6.getHeight()
                r3 = 2
                int r1 = r1 / r3
                int r0 = r0.topMargin
                int r1 = r1 + r0
                r0 = 1
                if (r5 >= r1) goto L39
                boolean r4 = r4.f54777c
                if (r4 == 0) goto L34
                goto L35
            L34:
                r3 = r0
            L35:
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.e(r6, r3)
                goto L41
            L39:
                boolean r4 = r4.f54777c
                if (r4 == 0) goto L3e
                r2 = 3
            L3e:
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.e(r6, r2)
            L41:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton f54778a;

        public a(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r1) {
                r0 = this;
                r0.<init>()
                r0.f54778a = r1
                return
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
        public final android.view.ViewGroup.LayoutParams a() {
                r2 = this;
                android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r2.f54778a
                int r1 = r2.getCollapsedSize()
                int r2 = r2.getCollapsedSize()
                r0.<init>(r1, r2)
                return r0
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
        public final int e() {
                r0 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r0.f54778a
                int r0 = r0.getCollapsedSize()
                return r0
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
        public final int g() {
                r0 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r0.f54778a
                int r0 = r0.getCollapsedSize()
                return r0
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
        public final int getPaddingEnd() {
                r0 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r0.f54778a
                int r0 = r0.getCollapsedPadding()
                return r0
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i
        public final int getPaddingStart() {
                r0 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r0.f54778a
                int r0 = r0.getCollapsedPadding()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.util.Property<android.view.View, java.lang.Float> {
        @Override // android.util.Property
        public final java.lang.Float get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
                int r0 = r0.width
                float r0 = (float) r0
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r1, java.lang.Float r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.lang.Float r2 = (java.lang.Float) r2
                android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
                int r2 = r2.intValue()
                r0.width = r2
                r1.requestLayout()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends android.util.Property<android.view.View, java.lang.Float> {
        @Override // android.util.Property
        public final java.lang.Float get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
                int r0 = r0.height
                float r0 = (float) r0
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r1, java.lang.Float r2) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.lang.Float r2 = (java.lang.Float) r2
                android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
                int r2 = r2.intValue()
                r0.height = r2
                r1.requestLayout()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends android.util.Property<android.view.View, java.lang.Float> {
        @Override // android.util.Property
        public final java.lang.Float get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                int r0 = r1.getPaddingStart()
                float r0 = (float) r0
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r3, java.lang.Float r4) {
                r2 = this;
                android.view.View r3 = (android.view.View) r3
                java.lang.Float r4 = (java.lang.Float) r4
                int r2 = r4.intValue()
                int r4 = r3.getPaddingTop()
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                int r0 = r3.getPaddingEnd()
                int r1 = r3.getPaddingBottom()
                r3.setPaddingRelative(r2, r4, r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends android.util.Property<android.view.View, java.lang.Float> {
        @Override // android.util.Property
        public final java.lang.Float get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                int r0 = r1.getPaddingEnd()
                float r0 = (float) r0
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r3, java.lang.Float r4) {
                r2 = this;
                android.view.View r3 = (android.view.View) r3
                java.lang.Float r4 = (java.lang.Float) r4
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                int r2 = r3.getPaddingStart()
                int r0 = r3.getPaddingTop()
                int r4 = r4.intValue()
                int r1 = r3.getPaddingBottom()
                r3.setPaddingRelative(r2, r0, r4, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends p344qf.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i f54779g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f54780h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton f54781i;

        public f(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r1, p212k.i r2, com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.i r3, boolean r4) {
                r0 = this;
                r0.f54781i = r1
                r0.<init>(r1, r2)
                r0.f54779g = r3
                r0.f54780h = r4
                return
        }

        @Override // p344qf.g
        public final void b() {
                r2 = this;
                r0 = 0
                k.i r1 = r2.f74298d
                r1.f61654a = r0
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r2.f54781i
                r1 = 0
                r0.f54770i0 = r1
                r0.setHorizontallyScrolling(r1)
                android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
                if (r0 != 0) goto L14
                return
            L14:
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$i r2 = r2.f54779g
                android.view.ViewGroup$LayoutParams r1 = r2.a()
                int r1 = r1.width
                r0.width = r1
                android.view.ViewGroup$LayoutParams r2 = r2.a()
                int r2 = r2.height
                r0.height = r2
                return
        }

        @Override // p344qf.g
        public final void d() {
                r5 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r5.f54781i
                boolean r1 = r5.f54780h
                r0.f54769h0 = r1
                android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
                if (r2 != 0) goto Ld
                return
            Ld:
                if (r1 != 0) goto L17
                int r1 = r2.width
                r0.f54773l0 = r1
                int r1 = r2.height
                r0.f54774m0 = r1
            L17:
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$i r5 = r5.f54779g
                android.view.ViewGroup$LayoutParams r1 = r5.a()
                int r1 = r1.width
                r2.width = r1
                android.view.ViewGroup$LayoutParams r1 = r5.a()
                int r1 = r1.height
                r2.height = r1
                int r1 = r5.getPaddingStart()
                int r2 = r0.getPaddingTop()
                int r5 = r5.getPaddingEnd()
                int r3 = r0.getPaddingBottom()
                java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
                r0.setPaddingRelative(r1, r2, r5, r3)
                r0.requestLayout()
                return
        }

        @Override // p344qf.g
        public final boolean e() {
                r2 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r2.f54781i
                boolean r1 = r0.f54769h0
                boolean r2 = r2.f54780h
                if (r2 == r1) goto L1b
                android.graphics.drawable.Drawable r2 = r0.getIcon()
                if (r2 == 0) goto L1b
                java.lang.CharSequence r2 = r0.getText()
                boolean r2 = android.text.TextUtils.isEmpty(r2)
                if (r2 == 0) goto L19
                goto L1b
            L19:
                r2 = 0
                return r2
            L1b:
                r2 = 1
                return r2
        }

        @Override // p344qf.g
        public final int f() {
                r0 = this;
                boolean r0 = r0.f54780h
                if (r0 == 0) goto L8
                r0 = 2130837530(0x7f02001a, float:1.7280017E38)
                return r0
            L8:
                r0 = 2130837529(0x7f020019, float:1.7280015E38)
                return r0
        }

        @Override // p344qf.a, p344qf.g
        public final android.animation.AnimatorSet g() {
                r12 = this;
                r0 = 1
                r1 = 2
                r2 = 0
                Xe.h r3 = r12.f74300f
                if (r3 == 0) goto L8
                goto L1d
            L8:
                Xe.h r3 = r12.f74299e
                if (r3 != 0) goto L18
                android.content.Context r3 = r12.f74295a
                int r4 = r12.f()
                Xe.h r3 = Xe.h.b(r3, r4)
                r12.f74299e = r3
            L18:
                Xe.h r3 = r12.f74299e
                r3.getClass()
            L1d:
                java.lang.String r4 = "width"
                boolean r5 = r3.g(r4)
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r6 = r12.f54781i
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$i r7 = r12.f54779g
                if (r5 == 0) goto L45
                android.animation.PropertyValuesHolder[] r5 = r3.e(r4)
                r8 = r5[r2]
                int r9 = r6.getWidth()
                float r9 = (float) r9
                int r10 = r7.g()
                float r10 = (float) r10
                float[] r11 = new float[r1]
                r11[r2] = r9
                r11[r0] = r10
                r8.setFloatValues(r11)
                r3.h(r4, r5)
            L45:
                java.lang.String r4 = "height"
                boolean r5 = r3.g(r4)
                if (r5 == 0) goto L69
                android.animation.PropertyValuesHolder[] r5 = r3.e(r4)
                r8 = r5[r2]
                int r9 = r6.getHeight()
                float r9 = (float) r9
                int r10 = r7.e()
                float r10 = (float) r10
                float[] r11 = new float[r1]
                r11[r2] = r9
                r11[r0] = r10
                r8.setFloatValues(r11)
                r3.h(r4, r5)
            L69:
                java.lang.String r4 = "paddingStart"
                boolean r5 = r3.g(r4)
                if (r5 == 0) goto L8f
                android.animation.PropertyValuesHolder[] r5 = r3.e(r4)
                r8 = r5[r2]
                java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
                int r9 = r6.getPaddingStart()
                float r9 = (float) r9
                int r10 = r7.getPaddingStart()
                float r10 = (float) r10
                float[] r11 = new float[r1]
                r11[r2] = r9
                r11[r0] = r10
                r8.setFloatValues(r11)
                r3.h(r4, r5)
            L8f:
                java.lang.String r4 = "paddingEnd"
                boolean r5 = r3.g(r4)
                if (r5 == 0) goto Lb5
                android.animation.PropertyValuesHolder[] r5 = r3.e(r4)
                r8 = r5[r2]
                java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
                int r6 = r6.getPaddingEnd()
                float r6 = (float) r6
                int r7 = r7.getPaddingEnd()
                float r7 = (float) r7
                float[] r9 = new float[r1]
                r9[r2] = r6
                r9[r0] = r7
                r8.setFloatValues(r9)
                r3.h(r4, r5)
            Lb5:
                java.lang.String r4 = "labelOpacity"
                boolean r5 = r3.g(r4)
                if (r5 == 0) goto Ldd
                android.animation.PropertyValuesHolder[] r5 = r3.e(r4)
                r6 = 1065353216(0x3f800000, float:1.0)
                r7 = 0
                boolean r8 = r12.f54780h
                if (r8 == 0) goto Lca
                r9 = r7
                goto Lcb
            Lca:
                r9 = r6
            Lcb:
                if (r8 == 0) goto Lce
                goto Lcf
            Lce:
                r6 = r7
            Lcf:
                r7 = r5[r2]
                float[] r1 = new float[r1]
                r1[r2] = r9
                r1[r0] = r6
                r7.setFloatValues(r1)
                r3.h(r4, r5)
            Ldd:
                android.animation.AnimatorSet r12 = r12.a(r3)
                return r12
        }

        @Override // p344qf.g
        public final void onAnimationStart(android.animation.Animator r3) {
                r2 = this;
                k.i r0 = r2.f74298d
                java.lang.Object r1 = r0.f61654a
                android.animation.Animator r1 = (android.animation.Animator) r1
                if (r1 == 0) goto Lb
                r1.cancel()
            Lb:
                r0.f61654a = r3
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r3 = r2.f54781i
                boolean r2 = r2.f54780h
                r3.f54769h0 = r2
                r2 = 1
                r3.f54770i0 = r2
                r3.setHorizontallyScrolling(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g extends p344qf.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f54782g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton f54783h;

        public g(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r1, p212k.i r2) {
                r0 = this;
                r0.f54783h = r1
                r0.<init>(r1, r2)
                return
        }

        @Override // p344qf.g
        public final void b() {
                r2 = this;
                r0 = 0
                k.i r1 = r2.f74298d
                r1.f61654a = r0
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r0 = r2.f54783h
                r1 = 0
                r0.f54760V = r1
                boolean r2 = r2.f54782g
                if (r2 != 0) goto L13
                r2 = 8
                r0.setVisibility(r2)
            L13:
                return
        }

        @Override // p344qf.a, p344qf.g
        public final void c() {
                r1 = this;
                super.c()
                r0 = 1
                r1.f54782g = r0
                return
        }

        @Override // p344qf.g
        public final void d() {
                r1 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r1 = r1.f54783h
                r0 = 8
                r1.setVisibility(r0)
                return
        }

        @Override // p344qf.g
        public final boolean e() {
                r2 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b r0 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f54756n0
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r2.f54783h
                int r0 = r2.getVisibility()
                r1 = 1
                if (r0 != 0) goto L10
                int r2 = r2.f54760V
                if (r2 != r1) goto L16
                goto L15
            L10:
                int r2 = r2.f54760V
                r0 = 2
                if (r2 == r0) goto L16
            L15:
                return r1
            L16:
                r2 = 0
                return r2
        }

        @Override // p344qf.g
        public final int f() {
                r0 = this;
                r0 = 2130837531(0x7f02001b, float:1.7280019E38)
                return r0
        }

        @Override // p344qf.g
        public final void onAnimationStart(android.animation.Animator r3) {
                r2 = this;
                k.i r0 = r2.f74298d
                java.lang.Object r1 = r0.f61654a
                android.animation.Animator r1 = (android.animation.Animator) r1
                if (r1 == 0) goto Lb
                r1.cancel()
            Lb:
                r0.f61654a = r3
                r3 = 0
                r2.f54782g = r3
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r2.f54783h
                r2.setVisibility(r3)
                r3 = 1
                r2.f54760V = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h extends p344qf.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton f54784g;

        public h(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r1, p212k.i r2) {
                r0 = this;
                r0.f54784g = r1
                r0.<init>(r1, r2)
                return
        }

        @Override // p344qf.g
        public final void b() {
                r2 = this;
                r0 = 0
                k.i r1 = r2.f74298d
                r1.f61654a = r0
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r2.f54784g
                r0 = 0
                r2.f54760V = r0
                return
        }

        @Override // p344qf.g
        public final void d() {
                r1 = this;
                r0 = 0
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r1 = r1.f54784g
                r1.setVisibility(r0)
                r0 = 1065353216(0x3f800000, float:1.0)
                r1.setAlpha(r0)
                r1.setScaleY(r0)
                r1.setScaleX(r0)
                return
        }

        @Override // p344qf.g
        public final boolean e() {
                r2 = this;
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b r0 = com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f54756n0
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r2.f54784g
                int r0 = r2.getVisibility()
                r1 = 1
                if (r0 == 0) goto L11
                int r2 = r2.f54760V
                r0 = 2
                if (r2 != r0) goto L16
                goto L15
            L11:
                int r2 = r2.f54760V
                if (r2 == r1) goto L16
            L15:
                return r1
            L16:
                r2 = 0
                return r2
        }

        @Override // p344qf.g
        public final int f() {
                r0 = this;
                r0 = 2130837532(0x7f02001c, float:1.728002E38)
                return r0
        }

        @Override // p344qf.g
        public final void onAnimationStart(android.animation.Animator r3) {
                r2 = this;
                k.i r0 = r2.f74298d
                java.lang.Object r1 = r0.f61654a
                android.animation.Animator r1 = (android.animation.Animator) r1
                if (r1 == 0) goto Lb
                r1.cancel()
            Lb:
                r0.f61654a = r3
                com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r2 = r2.f54784g
                r3 = 0
                r2.setVisibility(r3)
                r3 = 2
                r2.f54760V = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface i {
        android.view.ViewGroup.LayoutParams a();

        int e();

        int g();

        int getPaddingEnd();

        int getPaddingStart();
    }

    static {
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b r0 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b
            java.lang.String r1 = "width"
            java.lang.Class<java.lang.Float> r2 = java.lang.Float.class
            r0.<init>(r2, r1)
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f54756n0 = r0
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c r0 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c
            java.lang.String r1 = "height"
            r0.<init>(r2, r1)
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f54757o0 = r0
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d r0 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d
            java.lang.String r1 = "paddingStart"
            r0.<init>(r2, r1)
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f54758p0 = r0
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$e r0 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$e
            java.lang.String r1 = "paddingEnd"
            r0.<init>(r2, r1)
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.f54759q0 = r0
            return
    }

    public ExtendedFloatingActionButton(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public ExtendedFloatingActionButton(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969163(0x7f04024b, float:1.7547E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public ExtendedFloatingActionButton(android.content.Context r20, android.util.AttributeSet r21, int r22) {
            r19 = this;
            r0 = r19
            r2 = r21
            r4 = r22
            r7 = 2132084149(0x7f1505b5, float:1.980846E38)
            r1 = r20
            android.content.Context r1 = If.a.a(r1, r2, r4, r7)
            r0.<init>(r1, r2, r4)
            r8 = 0
            r0.f54760V = r8
            k.i r1 = new k.i
            r1.<init>()
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h r9 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h
            r9.<init>(r0, r1)
            r0.f54763b0 = r9
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g r10 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g
            r10.<init>(r0, r1)
            r0.f54764c0 = r10
            r11 = 1
            r0.f54769h0 = r11
            r0.f54770i0 = r8
            r0.f54771j0 = r8
            android.content.Context r1 = r0.getContext()
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior r3 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior
            r3.<init>(r1, r2)
            r0.f54768g0 = r3
            int[] r3 = We.a.f25046p
            r5 = 2132084149(0x7f1505b5, float:1.980846E38)
            int[] r6 = new int[r8]
            android.content.res.TypedArray r3 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            r5 = 5
            Xe.h r5 = Xe.h.a(r1, r3, r5)
            r6 = 4
            Xe.h r6 = Xe.h.a(r1, r3, r6)
            r12 = 2
            Xe.h r13 = Xe.h.a(r1, r3, r12)
            r14 = 6
            Xe.h r14 = Xe.h.a(r1, r3, r14)
            r15 = -1
            int r15 = r3.getDimensionPixelSize(r8, r15)
            r0.f54765d0 = r15
            r15 = 3
            int r15 = r3.getInt(r15, r11)
            java.util.WeakHashMap<android.view.View, x2.Q> r16 = p468x2.E.f82782a
            int r7 = r0.getPaddingStart()
            r0.f54766e0 = r7
            int r7 = r0.getPaddingEnd()
            r0.f54767f0 = r7
            k.i r7 = new k.i
            r7.<init>()
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f r8 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f
            com.google.android.material.floatingactionbutton.a r12 = new com.google.android.material.floatingactionbutton.a
            r12.<init>(r0)
            com.google.android.material.floatingactionbutton.b r11 = new com.google.android.material.floatingactionbutton.b
            r11.<init>(r0, r12)
            r17 = r3
            com.google.android.material.floatingactionbutton.c r3 = new com.google.android.material.floatingactionbutton.c
            r3.<init>(r0, r11, r12)
            r18 = r3
            r3 = 1
            if (r15 == r3) goto L99
            r3 = 2
            if (r15 == r3) goto L97
            r12 = r18
        L95:
            r3 = 1
            goto L99
        L97:
            r12 = r11
            goto L95
        L99:
            r8.<init>(r0, r7, r12, r3)
            r0.f54762a0 = r8
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f r3 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a r11 = new com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a
            r11.<init>(r0)
            r12 = 0
            r3.<init>(r0, r7, r11, r12)
            r0.f54761W = r3
            r9.f74300f = r5
            r10.f74300f = r6
            r8.f74300f = r13
            r3.f74300f = r14
            r17.recycle()
            Bf.h r3 = Bf.j.f1347m
            r5 = 2132084149(0x7f1505b5, float:1.980846E38)
            Bf.j$a r1 = Bf.j.d(r1, r2, r4, r5, r3)
            Bf.j r1 = r1.a()
            r0.setShapeAppearanceModel(r1)
            android.content.res.ColorStateList r1 = r0.getTextColors()
            r0.f54772k0 = r1
            return
    }

    public static void e(com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton r4, int r5) {
            r0 = 1
            r1 = 2
            if (r5 == 0) goto L20
            if (r5 == r0) goto L1d
            if (r5 == r1) goto L1a
            r2 = 3
            if (r5 != r2) goto Le
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f r2 = r4.f54762a0
            goto L22
        Le:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Unknown strategy type: "
            java.lang.String r5 = F9.c.a(r5, r0)
            r4.<init>(r5)
            throw r4
        L1a:
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f r2 = r4.f54761W
            goto L22
        L1d:
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g r2 = r4.f54764c0
            goto L22
        L20:
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h r2 = r4.f54763b0
        L22:
            boolean r3 = r2.e()
            if (r3 == 0) goto L29
            return
        L29:
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            boolean r3 = r4.isLaidOut()
            if (r3 != 0) goto L45
            int r3 = r4.getVisibility()
            if (r3 == 0) goto L3c
            int r3 = r4.f54760V
            if (r3 != r1) goto L41
            goto L92
        L3c:
            int r3 = r4.f54760V
            if (r3 == r0) goto L41
            goto L92
        L41:
            boolean r3 = r4.f54771j0
            if (r3 == 0) goto L92
        L45:
            boolean r3 = r4.isInEditMode()
            if (r3 != 0) goto L92
            if (r5 != r1) goto L68
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            if (r5 == 0) goto L5c
            int r1 = r5.width
            r4.f54773l0 = r1
            int r5 = r5.height
            r4.f54774m0 = r5
            goto L68
        L5c:
            int r5 = r4.getWidth()
            r4.f54773l0 = r5
            int r5 = r4.getHeight()
            r4.f54774m0 = r5
        L68:
            r5 = 0
            r4.measure(r5, r5)
            android.animation.AnimatorSet r4 = r2.g()
            bf.d r5 = new bf.d
            r5.<init>(r2, r0)
            r4.addListener(r5)
            java.util.ArrayList<android.animation.Animator$AnimatorListener> r5 = r2.f74297c
            java.util.Iterator r5 = r5.iterator()
        L7e:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r5.next()
            android.animation.Animator$AnimatorListener r0 = (android.animation.Animator.AnimatorListener) r0
            r4.addListener(r0)
            goto L7e
        L8e:
            r4.start()
            return
        L92:
            r2.d()
            return
    }

    public final void f(android.content.res.ColorStateList r1) {
            r0 = this;
            super.setTextColor(r1)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public androidx.coordinatorlayout.widget.CoordinatorLayout.c<com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton> getBehavior() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior r0 = r0.f54768g0
            return r0
    }

    public int getCollapsedPadding() {
            r1 = this;
            int r0 = r1.getCollapsedSize()
            int r1 = r1.getIconSize()
            int r0 = r0 - r1
            int r0 = r0 / 2
            return r0
    }

    public int getCollapsedSize() {
            r2 = this;
            int r0 = r2.f54765d0
            if (r0 >= 0) goto L1a
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r2.getPaddingStart()
            int r1 = r2.getPaddingEnd()
            int r0 = java.lang.Math.min(r0, r1)
            int r0 = r0 * 2
            int r2 = r2.getIconSize()
            int r2 = r2 + r0
            return r2
        L1a:
            return r0
    }

    public Xe.h getExtendMotionSpec() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f r0 = r0.f54762a0
            Xe.h r0 = r0.f74300f
            return r0
    }

    public Xe.h getHideMotionSpec() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g r0 = r0.f54764c0
            Xe.h r0 = r0.f74300f
            return r0
    }

    public Xe.h getShowMotionSpec() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h r0 = r0.f54763b0
            Xe.h r0 = r0.f74300f
            return r0
    }

    public Xe.h getShrinkMotionSpec() {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f r0 = r0.f54761W
            Xe.h r0 = r0.f74300f
            return r0
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            boolean r0 = r1.f54769h0
            if (r0 == 0) goto L1f
            java.lang.CharSequence r0 = r1.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L1f
            android.graphics.drawable.Drawable r0 = r1.getIcon()
            if (r0 == 0) goto L1f
            r0 = 0
            r1.f54769h0 = r0
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f r1 = r1.f54761W
            r1.d()
        L1f:
            return
    }

    public void setAnimateShowBeforeLayout(boolean r1) {
            r0 = this;
            r0.f54771j0 = r1
            return
    }

    public void setExtendMotionSpec(Xe.h r1) {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f r0 = r0.f54762a0
            r0.f74300f = r1
            return
    }

    public void setExtendMotionSpecResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            Xe.h r2 = Xe.h.b(r0, r2)
            r1.setExtendMotionSpec(r2)
            return
    }

    public void setExtended(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54769h0
            if (r0 != r2) goto L5
            goto L12
        L5:
            if (r2 == 0) goto La
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f r1 = r1.f54762a0
            goto Lc
        La:
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f r1 = r1.f54761W
        Lc:
            boolean r2 = r1.e()
            if (r2 == 0) goto L13
        L12:
            return
        L13:
            r1.d()
            return
    }

    public void setHideMotionSpec(Xe.h r1) {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g r0 = r0.f54764c0
            r0.f74300f = r1
            return
    }

    public void setHideMotionSpecResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            Xe.h r2 = Xe.h.b(r0, r2)
            r1.setHideMotionSpec(r2)
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.setPadding(r1, r2, r3, r4)
            boolean r1 = r0.f54769h0
            if (r1 == 0) goto L19
            boolean r1 = r0.f54770i0
            if (r1 != 0) goto L19
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = r0.getPaddingStart()
            r0.f54766e0 = r1
            int r1 = r0.getPaddingEnd()
            r0.f54767f0 = r1
        L19:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPaddingRelative(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.setPaddingRelative(r1, r2, r3, r4)
            boolean r2 = r0.f54769h0
            if (r2 == 0) goto Lf
            boolean r2 = r0.f54770i0
            if (r2 != 0) goto Lf
            r0.f54766e0 = r1
            r0.f54767f0 = r3
        Lf:
            return
    }

    public void setShowMotionSpec(Xe.h r1) {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h r0 = r0.f54763b0
            r0.f74300f = r1
            return
    }

    public void setShowMotionSpecResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            Xe.h r2 = Xe.h.b(r0, r2)
            r1.setShowMotionSpec(r2)
            return
    }

    public void setShrinkMotionSpec(Xe.h r1) {
            r0 = this;
            com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f r0 = r0.f54761W
            r0.f74300f = r1
            return
    }

    public void setShrinkMotionSpecResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            Xe.h r2 = Xe.h.b(r0, r2)
            r1.setShrinkMotionSpec(r2)
            return
    }

    @Override // android.widget.TextView
    public void setTextColor(int r1) {
            r0 = this;
            super.setTextColor(r1)
            android.content.res.ColorStateList r1 = r0.getTextColors()
            r0.f54772k0 = r1
            return
    }

    @Override // android.widget.TextView
    public void setTextColor(android.content.res.ColorStateList r1) {
            r0 = this;
            super.setTextColor(r1)
            android.content.res.ColorStateList r1 = r0.getTextColors()
            r0.f54772k0 = r1
            return
    }
}
