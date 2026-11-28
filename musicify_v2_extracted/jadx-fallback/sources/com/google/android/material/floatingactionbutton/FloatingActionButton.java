package com.google.android.material.floatingactionbutton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FloatingActionButton extends p365rf.C implements p325pf.a, Bf.n, androidx.coordinatorlayout.widget.CoordinatorLayout.b {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final p330q.C5735n f54785H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final p325pf.b f54786L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p344qf.f f54787M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.content.res.ColorStateList f54788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f54789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.content.res.ColorStateList f54790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f54791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.content.res.ColorStateList f54792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f54793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f54794h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f54795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f54796k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final android.graphics.Rect f54797x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final android.graphics.Rect f54798y;

    /* JADX INFO: compiled from: MusicApp */
    public static class BaseBehavior<T extends com.google.android.material.floatingactionbutton.FloatingActionButton> extends androidx.coordinatorlayout.widget.CoordinatorLayout.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.graphics.Rect f54799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f54800b;

        public BaseBehavior() {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f54800b = r0
                return
        }

        public BaseBehavior(android.content.Context r2, android.util.AttributeSet r3) {
                r1 = this;
                r1.<init>(r2, r3)
                int[] r0 = We.a.f25049s
                android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0)
                r3 = 0
                r0 = 1
                boolean r3 = r2.getBoolean(r3, r0)
                r1.f54800b = r3
                r2.recycle()
                return
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean e(android.graphics.Rect r5, android.view.View r6) {
                r4 = this;
                com.google.android.material.floatingactionbutton.FloatingActionButton r6 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r6
                int r4 = r6.getLeft()
                android.graphics.Rect r0 = r6.f54797x
                int r1 = r0.left
                int r4 = r4 + r1
                int r1 = r6.getTop()
                int r2 = r0.top
                int r1 = r1 + r2
                int r2 = r6.getRight()
                int r3 = r0.right
                int r2 = r2 - r3
                int r6 = r6.getBottom()
                int r0 = r0.bottom
                int r6 = r6 - r0
                r5.set(r4, r1, r2, r6)
                r4 = 1
                return r4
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
                com.google.android.material.floatingactionbutton.FloatingActionButton r4 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r4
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
        public final boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r9, android.view.View r10, int r11) {
                r8 = this;
                r0 = 1
                com.google.android.material.floatingactionbutton.FloatingActionButton r10 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r10
                java.util.List r1 = r9.e(r10)
                int r2 = r1.size()
                r3 = 0
                r4 = r3
            Ld:
                if (r4 >= r2) goto L3d
                java.lang.Object r5 = r1.get(r4)
                android.view.View r5 = (android.view.View) r5
                boolean r6 = r5 instanceof com.google.android.material.appbar.AppBarLayout
                if (r6 == 0) goto L22
                com.google.android.material.appbar.AppBarLayout r5 = (com.google.android.material.appbar.AppBarLayout) r5
                boolean r5 = r8.x(r9, r5, r10)
                if (r5 == 0) goto L3b
                goto L3d
            L22:
                android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
                boolean r7 = r6 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
                if (r7 == 0) goto L31
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.f30459a
                boolean r6 = r6 instanceof com.google.android.material.bottomsheet.BottomSheetBehavior
                goto L32
            L31:
                r6 = r3
            L32:
                if (r6 == 0) goto L3b
                boolean r5 = r8.y(r5, r10)
                if (r5 == 0) goto L3b
                goto L3d
            L3b:
                int r4 = r4 + r0
                goto Ld
            L3d:
                r9.q(r10, r11)
                android.graphics.Rect r8 = r10.f54797x
                if (r8 == 0) goto L9c
                int r11 = r8.centerX()
                if (r11 <= 0) goto L9c
                int r11 = r8.centerY()
                if (r11 <= 0) goto L9c
                android.view.ViewGroup$LayoutParams r11 = r10.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r11 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r11
                int r1 = r10.getRight()
                int r2 = r9.getWidth()
                int r4 = r11.rightMargin
                int r2 = r2 - r4
                if (r1 < r2) goto L66
                int r1 = r8.right
                goto L73
            L66:
                int r1 = r10.getLeft()
                int r2 = r11.leftMargin
                if (r1 > r2) goto L72
                int r1 = r8.left
                int r1 = -r1
                goto L73
            L72:
                r1 = r3
            L73:
                int r2 = r10.getBottom()
                int r9 = r9.getHeight()
                int r4 = r11.bottomMargin
                int r9 = r9 - r4
                if (r2 < r9) goto L83
                int r3 = r8.bottom
                goto L8e
            L83:
                int r9 = r10.getTop()
                int r11 = r11.topMargin
                if (r9 > r11) goto L8e
                int r8 = r8.top
                int r3 = -r8
            L8e:
                if (r3 == 0) goto L95
                java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
                r10.offsetTopAndBottom(r3)
            L95:
                if (r1 == 0) goto L9c
                java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
                r10.offsetLeftAndRight(r1)
            L9c:
                return r0
        }

        public final boolean x(androidx.coordinatorlayout.widget.CoordinatorLayout r5, com.google.android.material.appbar.AppBarLayout r6, com.google.android.material.floatingactionbutton.FloatingActionButton r7) {
                r4 = this;
                android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
                boolean r1 = r4.f54800b
                r2 = 1
                r3 = 0
                if (r1 != 0) goto Ld
                goto L1c
            Ld:
                int r0 = r0.f30464f
                int r1 = r6.getId()
                if (r0 == r1) goto L16
                goto L1c
            L16:
                int r0 = r7.getUserSetVisibility()
                if (r0 == 0) goto L1e
            L1c:
                r0 = r3
                goto L1f
            L1e:
                r0 = r2
            L1f:
                if (r0 != 0) goto L22
                return r3
            L22:
                android.graphics.Rect r0 = r4.f54799a
                if (r0 != 0) goto L2d
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                r4.f54799a = r0
            L2d:
                android.graphics.Rect r4 = r4.f54799a
                p365rf.C6256d.a(r5, r6, r4)
                int r4 = r4.bottom
                int r5 = r6.getMinimumHeightForVisibleOverlappingContent()
                r6 = 0
                if (r4 > r5) goto L3f
                r7.h(r6, r3)
                goto L42
            L3f:
                r7.m(r6, r3)
            L42:
                return r2
        }

        public final boolean y(android.view.View r4, com.google.android.material.floatingactionbutton.FloatingActionButton r5) {
                r3 = this;
                android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
                boolean r3 = r3.f54800b
                r1 = 1
                r2 = 0
                if (r3 != 0) goto Ld
                goto L1c
            Ld:
                int r3 = r0.f30464f
                int r0 = r4.getId()
                if (r3 == r0) goto L16
                goto L1c
            L16:
                int r3 = r5.getUserSetVisibility()
                if (r3 == 0) goto L1e
            L1c:
                r3 = r2
                goto L1f
            L1e:
                r3 = r1
            L1f:
                if (r3 != 0) goto L22
                return r2
            L22:
                android.view.ViewGroup$LayoutParams r3 = r5.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r3
                int r4 = r4.getTop()
                int r0 = r5.getHeight()
                int r0 = r0 / 2
                int r3 = r3.topMargin
                int r0 = r0 + r3
                r3 = 0
                if (r4 >= r0) goto L3c
                r5.h(r3, r2)
                goto L3f
            L3c:
                r5.m(r3, r2)
            L3f:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Behavior extends com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior<com.google.android.material.floatingactionbutton.FloatingActionButton> {
        public Behavior() {
                r0 = this;
                r0.<init>()
                return
        }

        public Behavior(android.content.Context r1, android.util.AttributeSet r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public void a(com.google.android.material.floatingactionbutton.FloatingActionButton r1) {
                r0 = this;
                return
        }

        public void b() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.floatingactionbutton.FloatingActionButton f54801a;

        public b(com.google.android.material.floatingactionbutton.FloatingActionButton r1) {
                r0 = this;
                r0.<init>()
                r0.f54801a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c<T extends com.google.android.material.floatingactionbutton.FloatingActionButton> implements com.google.android.material.floatingactionbutton.e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.material.bottomappbar.BottomAppBar.b f54802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.floatingactionbutton.FloatingActionButton f54803b;

        public c(com.google.android.material.floatingactionbutton.FloatingActionButton r1, com.google.android.material.bottomappbar.BottomAppBar.b r2) {
                r0 = this;
                r0.<init>()
                r0.f54803b = r1
                r0.f54802a = r2
                return
        }

        @Override // com.google.android.material.floatingactionbutton.e.f
        public final void a() {
                r5 = this;
                com.google.android.material.bottomappbar.BottomAppBar$b r0 = r5.f54802a
                r0.getClass()
                com.google.android.material.bottomappbar.BottomAppBar r0 = r0.f54359a
                int r1 = r0.f54336F0
                r2 = 1
                if (r1 == r2) goto Ld
                return
            Ld:
                com.google.android.material.floatingactionbutton.FloatingActionButton r5 = r5.f54803b
                float r1 = r5.getTranslationX()
                bf.e r2 = com.google.android.material.bottomappbar.BottomAppBar.C(r0)
                float r2 = r2.f36118e
                int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                Bf.g r3 = r0.f54331A0
                if (r2 == 0) goto L28
                bf.e r2 = com.google.android.material.bottomappbar.BottomAppBar.C(r0)
                r2.f36118e = r1
                r3.invalidateSelf()
            L28:
                float r1 = r5.getTranslationY()
                float r1 = -r1
                r2 = 0
                float r1 = java.lang.Math.max(r2, r1)
                bf.e r4 = com.google.android.material.bottomappbar.BottomAppBar.C(r0)
                float r4 = r4.f36117d
                int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r4 == 0) goto L46
                bf.e r0 = com.google.android.material.bottomappbar.BottomAppBar.C(r0)
                r0.b(r1)
                r3.invalidateSelf()
            L46:
                int r0 = r5.getVisibility()
                if (r0 != 0) goto L50
                float r2 = r5.getScaleY()
            L50:
                r3.n(r2)
                return
        }

        @Override // com.google.android.material.floatingactionbutton.e.f
        public final void b() {
                r3 = this;
                com.google.android.material.bottomappbar.BottomAppBar$b r0 = r3.f54802a
                r0.getClass()
                com.google.android.material.bottomappbar.BottomAppBar r0 = r0.f54359a
                Bf.g r1 = r0.f54331A0
                com.google.android.material.floatingactionbutton.FloatingActionButton r3 = r3.f54803b
                int r2 = r3.getVisibility()
                if (r2 != 0) goto L1b
                int r0 = r0.f54336F0
                r2 = 1
                if (r0 != r2) goto L1b
                float r3 = r3.getScaleY()
                goto L1c
            L1b:
                r3 = 0
            L1c:
                r1.n(r3)
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton.c
                if (r0 == 0) goto L12
                com.google.android.material.floatingactionbutton.FloatingActionButton$c r2 = (com.google.android.material.floatingactionbutton.FloatingActionButton.c) r2
                com.google.android.material.bottomappbar.BottomAppBar$b r2 = r2.f54802a
                com.google.android.material.bottomappbar.BottomAppBar$b r1 = r1.f54802a
                boolean r1 = r2.equals(r1)
                if (r1 == 0) goto L12
                r1 = 1
                return r1
            L12:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                com.google.android.material.bottomappbar.BottomAppBar$b r0 = r0.f54802a
                int r0 = r0.hashCode()
                return r0
        }
    }

    public FloatingActionButton(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public FloatingActionButton(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969203(0x7f040273, float:1.7547081E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public FloatingActionButton(android.content.Context r13, android.util.AttributeSet r14, int r15) {
            r12 = this;
            r0 = 2132083921(0x7f1504d1, float:1.9807998E38)
            android.content.Context r13 = If.a.a(r13, r14, r15, r0)
            r12.<init>(r13, r14, r15)
            android.graphics.Rect r13 = new android.graphics.Rect
            r13.<init>()
            r12.f54797x = r13
            android.graphics.Rect r13 = new android.graphics.Rect
            r13.<init>()
            r12.f54798y = r13
            android.content.Context r1 = r12.getContext()
            int[] r3 = We.a.f25048r
            r13 = 0
            int[] r6 = new int[r13]
            r5 = 2132083921(0x7f1504d1, float:1.9807998E38)
            r2 = r14
            r4 = r15
            android.content.res.TypedArray r14 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            r15 = 1
            android.content.res.ColorStateList r3 = p480xf.c.a(r1, r14, r15)
            r12.f54788b = r3
            r3 = 2
            r5 = -1
            int r3 = r14.getInt(r3, r5)
            r6 = 0
            android.graphics.PorterDuff$Mode r3 = p365rf.A.e(r3, r6)
            r12.f54789c = r3
            r3 = 12
            android.content.res.ColorStateList r3 = p480xf.c.a(r1, r14, r3)
            r12.f54792f = r3
            r3 = 7
            int r3 = r14.getInt(r3, r5)
            r12.f54793g = r3
            r3 = 6
            int r3 = r14.getDimensionPixelSize(r3, r13)
            r12.f54794h = r3
            r3 = 3
            int r3 = r14.getDimensionPixelSize(r3, r13)
            r5 = 4
            r6 = 0
            float r5 = r14.getDimension(r5, r6)
            r7 = 9
            float r7 = r14.getDimension(r7, r6)
            r8 = 11
            float r6 = r14.getDimension(r8, r6)
            r8 = 16
            boolean r8 = r14.getBoolean(r8, r13)
            r12.l = r8
            android.content.res.Resources r8 = r12.getResources()
            r9 = 2131166348(0x7f07048c, float:1.7946939E38)
            int r8 = r8.getDimensionPixelSize(r9)
            r9 = 10
            int r9 = r14.getDimensionPixelSize(r9, r13)
            r12.setMaxImageSize(r9)
            r9 = 15
            Xe.h r9 = Xe.h.a(r1, r14, r9)
            r10 = 8
            Xe.h r10 = Xe.h.a(r1, r14, r10)
            Bf.h r11 = Bf.j.f1347m
            Bf.j$a r0 = Bf.j.d(r1, r2, r4, r0, r11)
            Bf.j r0 = r0.a()
            r1 = 5
            boolean r1 = r14.getBoolean(r1, r13)
            boolean r13 = r14.getBoolean(r13, r15)
            r12.setEnabled(r13)
            r14.recycle()
            q.n r13 = new q.n
            r13.<init>(r12)
            r12.f54785H = r13
            r13.b(r2, r4)
            pf.b r13 = new pf.b
            r13.<init>(r12)
            r12.f54786L = r13
            com.google.android.material.floatingactionbutton.e r13 = r12.getImpl()
            r13.n(r0)
            com.google.android.material.floatingactionbutton.e r13 = r12.getImpl()
            android.content.res.ColorStateList r14 = r12.f54788b
            android.graphics.PorterDuff$Mode r15 = r12.f54789c
            android.content.res.ColorStateList r0 = r12.f54792f
            r13.g(r14, r15, r0, r3)
            com.google.android.material.floatingactionbutton.e r13 = r12.getImpl()
            r13.f54835k = r8
            com.google.android.material.floatingactionbutton.e r13 = r12.getImpl()
            float r14 = r13.f54832h
            int r14 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r14 == 0) goto Lea
            r13.f54832h = r5
            float r14 = r13.f54833i
            float r15 = r13.f54834j
            r13.k(r5, r14, r15)
        Lea:
            com.google.android.material.floatingactionbutton.e r13 = r12.getImpl()
            float r14 = r13.f54833i
            int r14 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r14 == 0) goto Lfd
            r13.f54833i = r7
            float r14 = r13.f54832h
            float r15 = r13.f54834j
            r13.k(r14, r7, r15)
        Lfd:
            com.google.android.material.floatingactionbutton.e r13 = r12.getImpl()
            float r14 = r13.f54834j
            int r14 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r14 == 0) goto L110
            r13.f54834j = r6
            float r14 = r13.f54832h
            float r15 = r13.f54833i
            r13.k(r14, r15, r6)
        L110:
            com.google.android.material.floatingactionbutton.e r13 = r12.getImpl()
            r13.f54836m = r9
            com.google.android.material.floatingactionbutton.e r13 = r12.getImpl()
            r13.f54837n = r10
            com.google.android.material.floatingactionbutton.e r13 = r12.getImpl()
            r13.f54830f = r1
            android.widget.ImageView$ScaleType r13 = android.widget.ImageView.ScaleType.MATRIX
            r12.setScaleType(r13)
            return
    }

    public static /* synthetic */ void c(com.google.android.material.floatingactionbutton.FloatingActionButton r0, android.graphics.drawable.Drawable r1) {
            super.setBackgroundDrawable(r1)
            return
    }

    private com.google.android.material.floatingactionbutton.e getImpl() {
            r2 = this;
            qf.f r0 = r2.f54787M
            if (r0 != 0) goto L10
            qf.f r0 = new qf.f
            com.google.android.material.floatingactionbutton.FloatingActionButton$b r1 = new com.google.android.material.floatingactionbutton.FloatingActionButton$b
            r1.<init>(r2)
            r0.<init>(r2, r1)
            r2.f54787M = r0
        L10:
            qf.f r2 = r2.f54787M
            return r2
    }

    @Override // p325pf.a
    public final boolean a() {
            r0 = this;
            pf.b r0 = r0.f54786L
            boolean r0 = r0.f68553b
            return r0
    }

    public final void d(android.animation.AnimatorListenerAdapter r2) {
            r1 = this;
            com.google.android.material.floatingactionbutton.e r1 = r1.getImpl()
            java.util.ArrayList<android.animation.Animator$AnimatorListener> r0 = r1.f54843t
            if (r0 != 0) goto Lf
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f54843t = r0
        Lf:
            java.util.ArrayList<android.animation.Animator$AnimatorListener> r1 = r1.f54843t
            r1.add(r2)
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
            r1 = this;
            super.drawableStateChanged()
            com.google.android.material.floatingactionbutton.e r0 = r1.getImpl()
            int[] r1 = r1.getDrawableState()
            r0.j(r1)
            return
    }

    public final void e(p039bf.d r2) {
            r1 = this;
            com.google.android.material.floatingactionbutton.e r1 = r1.getImpl()
            java.util.ArrayList<android.animation.Animator$AnimatorListener> r0 = r1.f54842s
            if (r0 != 0) goto Lf
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f54842s = r0
        Lf:
            java.util.ArrayList<android.animation.Animator$AnimatorListener> r1 = r1.f54842s
            r1.add(r2)
            return
    }

    public final void f(com.google.android.material.bottomappbar.BottomAppBar.b r3) {
            r2 = this;
            com.google.android.material.floatingactionbutton.e r0 = r2.getImpl()
            com.google.android.material.floatingactionbutton.FloatingActionButton$c r1 = new com.google.android.material.floatingactionbutton.FloatingActionButton$c
            r1.<init>(r2, r3)
            java.util.ArrayList<com.google.android.material.floatingactionbutton.e$f> r2 = r0.f54844u
            if (r2 != 0) goto L14
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f54844u = r2
        L14:
            java.util.ArrayList<com.google.android.material.floatingactionbutton.e$f> r2 = r0.f54844u
            r2.add(r1)
            return
    }

    public final int g(int r4) {
            r3 = this;
            int r0 = r3.f54794h
            if (r0 == 0) goto L5
            return r0
        L5:
            android.content.res.Resources r0 = r3.getResources()
            r1 = -1
            r2 = 1
            if (r4 == r1) goto L1f
            if (r4 == r2) goto L17
            r3 = 2131165437(0x7f0700fd, float:1.7945091E38)
            int r3 = r0.getDimensionPixelSize(r3)
            return r3
        L17:
            r3 = 2131165436(0x7f0700fc, float:1.794509E38)
            int r3 = r0.getDimensionPixelSize(r3)
            return r3
        L1f:
            android.content.res.Configuration r4 = r0.getConfiguration()
            int r4 = r4.screenWidthDp
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.screenHeightDp
            int r4 = java.lang.Math.max(r4, r0)
            r0 = 470(0x1d6, float:6.59E-43)
            if (r4 >= r0) goto L38
            int r3 = r3.g(r2)
            return r3
        L38:
            r4 = 0
            int r3 = r3.g(r4)
            return r3
    }

    @Override // android.view.View
    public android.content.res.ColorStateList getBackgroundTintList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f54788b
            return r0
    }

    @Override // android.view.View
    public android.graphics.PorterDuff.Mode getBackgroundTintMode() {
            r0 = this;
            android.graphics.PorterDuff$Mode r0 = r0.f54789c
            return r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public androidx.coordinatorlayout.widget.CoordinatorLayout.c<com.google.android.material.floatingactionbutton.FloatingActionButton> getBehavior() {
            r0 = this;
            com.google.android.material.floatingactionbutton.FloatingActionButton$Behavior r0 = new com.google.android.material.floatingactionbutton.FloatingActionButton$Behavior
            r0.<init>()
            return r0
    }

    public float getCompatElevation() {
            r0 = this;
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            float r0 = r0.e()
            return r0
    }

    public float getCompatHoveredFocusedTranslationZ() {
            r0 = this;
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            float r0 = r0.f54833i
            return r0
    }

    public float getCompatPressedTranslationZ() {
            r0 = this;
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            float r0 = r0.f54834j
            return r0
    }

    public android.graphics.drawable.Drawable getContentBackground() {
            r0 = this;
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            android.graphics.drawable.LayerDrawable r0 = r0.f54829e
            return r0
    }

    public int getCustomSize() {
            r0 = this;
            int r0 = r0.f54794h
            return r0
    }

    public int getExpandedComponentIdHint() {
            r0 = this;
            pf.b r0 = r0.f54786L
            int r0 = r0.f68554c
            return r0
    }

    public Xe.h getHideMotionSpec() {
            r0 = this;
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            Xe.h r0 = r0.f54837n
            return r0
    }

    @java.lang.Deprecated
    public int getRippleColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f54792f
            if (r0 == 0) goto L9
            int r0 = r0.getDefaultColor()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getRippleColorStateList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f54792f
            return r0
    }

    @Override // Bf.n
    public Bf.j getShapeAppearanceModel() {
            r0 = this;
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            Bf.j r0 = r0.f54825a
            r0.getClass()
            return r0
    }

    public Xe.h getShowMotionSpec() {
            r0 = this;
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            Xe.h r0 = r0.f54836m
            return r0
    }

    public int getSize() {
            r0 = this;
            int r0 = r0.f54793g
            return r0
    }

    public int getSizeDimension() {
            r1 = this;
            int r0 = r1.f54793g
            int r1 = r1.g(r0)
            return r1
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.getBackgroundTintList()
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
            r0 = this;
            android.graphics.PorterDuff$Mode r0 = r0.getBackgroundTintMode()
            return r0
    }

    public android.content.res.ColorStateList getSupportImageTintList() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f54790d
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportImageTintMode() {
            r0 = this;
            android.graphics.PorterDuff$Mode r0 = r0.f54791e
            return r0
    }

    public boolean getUseCompatPadding() {
            r0 = this;
            boolean r0 = r0.l
            return r0
    }

    public final void h(p039bf.b r7, boolean r8) {
            r6 = this;
            com.google.android.material.floatingactionbutton.e r0 = r6.getImpl()
            if (r7 != 0) goto L8
            r6 = 0
            goto Le
        L8:
            com.google.android.material.floatingactionbutton.d r1 = new com.google.android.material.floatingactionbutton.d
            r1.<init>(r6, r7)
            r6 = r1
        Le:
            com.google.android.material.floatingactionbutton.FloatingActionButton r7 = r0.f54845v
            int r7 = r7.getVisibility()
            if (r7 != 0) goto L1d
            int r7 = r0.f54841r
            r1 = 1
            if (r7 != r1) goto L23
            goto L89
        L1d:
            int r7 = r0.f54841r
            r1 = 2
            if (r7 == r1) goto L23
            goto L89
        L23:
            android.animation.Animator r7 = r0.l
            if (r7 == 0) goto L2a
            r7.cancel()
        L2a:
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            com.google.android.material.floatingactionbutton.FloatingActionButton r7 = r0.f54845v
            boolean r1 = r7.isLaidOut()
            if (r1 == 0) goto L77
            boolean r1 = r7.isInEditMode()
            if (r1 != 0) goto L77
            Xe.h r7 = r0.f54837n
            if (r7 == 0) goto L44
            r1 = 0
            android.animation.AnimatorSet r7 = r0.b(r7, r1, r1, r1)
            goto L53
        L44:
            int r4 = com.google.android.material.floatingactionbutton.e.f54815F
            int r5 = com.google.android.material.floatingactionbutton.e.f54816G
            r3 = 1053609165(0x3ecccccd, float:0.4)
            r1 = 0
            r2 = 1053609165(0x3ecccccd, float:0.4)
            android.animation.AnimatorSet r7 = r0.c(r1, r2, r3, r4, r5)
        L53:
            qf.c r1 = new qf.c
            r1.<init>(r0, r8, r6)
            r7.addListener(r1)
            java.util.ArrayList<android.animation.Animator$AnimatorListener> r6 = r0.f54843t
            if (r6 == 0) goto L73
            java.util.Iterator r6 = r6.iterator()
        L63:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L73
            java.lang.Object r8 = r6.next()
            android.animation.Animator$AnimatorListener r8 = (android.animation.Animator.AnimatorListener) r8
            r7.addListener(r8)
            goto L63
        L73:
            r7.start()
            return
        L77:
            if (r8 == 0) goto L7c
            r0 = 8
            goto L7d
        L7c:
            r0 = 4
        L7d:
            r7.b(r0, r8)
            if (r6 == 0) goto L89
            com.google.android.material.floatingactionbutton.FloatingActionButton$a r7 = r6.f54810a
            com.google.android.material.floatingactionbutton.FloatingActionButton r6 = r6.f54811b
            r7.a(r6)
        L89:
            return
    }

    public final boolean i() {
            r2 = this;
            com.google.android.material.floatingactionbutton.e r2 = r2.getImpl()
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r2.f54845v
            int r0 = r0.getVisibility()
            r1 = 1
            if (r0 != 0) goto L12
            int r2 = r2.f54841r
            if (r2 != r1) goto L18
            goto L17
        L12:
            int r2 = r2.f54841r
            r0 = 2
            if (r2 == r0) goto L18
        L17:
            return r1
        L18:
            r2 = 0
            return r2
    }

    public final boolean j() {
            r2 = this;
            com.google.android.material.floatingactionbutton.e r2 = r2.getImpl()
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r2.f54845v
            int r0 = r0.getVisibility()
            r1 = 1
            if (r0 == 0) goto L13
            int r2 = r2.f54841r
            r0 = 2
            if (r2 != r0) goto L18
            goto L17
        L13:
            int r2 = r2.f54841r
            if (r2 == r1) goto L18
        L17:
            return r1
        L18:
            r2 = 0
            return r2
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
            r0 = this;
            super.jumpDrawablesToCurrentState()
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            r0.h()
            return
    }

    public final void k(android.graphics.Rect r3) {
            r2 = this;
            int r0 = r3.left
            android.graphics.Rect r2 = r2.f54797x
            int r1 = r2.left
            int r0 = r0 + r1
            r3.left = r0
            int r0 = r3.top
            int r1 = r2.top
            int r0 = r0 + r1
            r3.top = r0
            int r0 = r3.right
            int r1 = r2.right
            int r0 = r0 - r1
            r3.right = r0
            int r0 = r3.bottom
            int r2 = r2.bottom
            int r0 = r0 - r2
            r3.bottom = r0
            return
    }

    public final void l() {
            r4 = this;
            android.graphics.drawable.Drawable r0 = r4.getDrawable()
            if (r0 != 0) goto L7
            return
        L7:
            android.content.res.ColorStateList r1 = r4.f54790d
            if (r1 != 0) goto Lf
            r0.clearColorFilter()
            return
        Lf:
            int[] r2 = r4.getDrawableState()
            r3 = 0
            int r1 = r1.getColorForState(r2, r3)
            android.graphics.PorterDuff$Mode r4 = r4.f54791e
            if (r4 != 0) goto L1e
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SRC_IN
        L1e:
            android.graphics.drawable.Drawable r0 = r0.mutate()
            android.graphics.PorterDuffColorFilter r4 = p330q.C5731j.c(r1, r4)
            r0.setColorFilter(r4)
            return
    }

    public final void m(bf.b.a r8, boolean r9) {
            r7 = this;
            com.google.android.material.floatingactionbutton.e r0 = r7.getImpl()
            if (r8 != 0) goto L8
            r7 = 0
            goto Le
        L8:
            com.google.android.material.floatingactionbutton.d r1 = new com.google.android.material.floatingactionbutton.d
            r1.<init>(r7, r8)
            r7 = r1
        Le:
            com.google.android.material.floatingactionbutton.FloatingActionButton r8 = r0.f54845v
            int r8 = r8.getVisibility()
            r1 = 1
            if (r8 == 0) goto L1e
            int r8 = r0.f54841r
            r2 = 2
            if (r8 != r2) goto L24
            goto Lc9
        L1e:
            int r8 = r0.f54841r
            if (r8 == r1) goto L24
            goto Lc9
        L24:
            android.animation.Animator r8 = r0.l
            if (r8 == 0) goto L2b
            r8.cancel()
        L2b:
            Xe.h r8 = r0.f54836m
            r2 = 0
            if (r8 != 0) goto L32
            r8 = r1
            goto L33
        L32:
            r8 = r2
        L33:
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            com.google.android.material.floatingactionbutton.FloatingActionButton r3 = r0.f54845v
            boolean r4 = r3.isLaidOut()
            if (r4 == 0) goto L44
            boolean r4 = r3.isInEditMode()
            if (r4 != 0) goto L44
            goto L45
        L44:
            r1 = r2
        L45:
            android.graphics.Matrix r4 = r0.f54823A
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto Lae
            int r1 = r3.getVisibility()
            if (r1 == 0) goto L73
            r1 = 0
            r3.setAlpha(r1)
            r2 = 1053609165(0x3ecccccd, float:0.4)
            if (r8 == 0) goto L5c
            r6 = r2
            goto L5d
        L5c:
            r6 = r1
        L5d:
            r3.setScaleY(r6)
            if (r8 == 0) goto L64
            r6 = r2
            goto L65
        L64:
            r6 = r1
        L65:
            r3.setScaleX(r6)
            if (r8 == 0) goto L6b
            r1 = r2
        L6b:
            r0.f54839p = r1
            r0.a(r1, r4)
            r3.setImageMatrix(r4)
        L73:
            Xe.h r8 = r0.f54836m
            if (r8 == 0) goto L7c
            android.animation.AnimatorSet r8 = r0.b(r8, r5, r5, r5)
            goto L8a
        L7c:
            int r4 = com.google.android.material.floatingactionbutton.e.f54813D
            int r5 = com.google.android.material.floatingactionbutton.e.f54814E
            r3 = 1065353216(0x3f800000, float:1.0)
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 1065353216(0x3f800000, float:1.0)
            android.animation.AnimatorSet r8 = r0.c(r1, r2, r3, r4, r5)
        L8a:
            qf.d r1 = new qf.d
            r1.<init>(r0, r9, r7)
            r8.addListener(r1)
            java.util.ArrayList<android.animation.Animator$AnimatorListener> r7 = r0.f54842s
            if (r7 == 0) goto Laa
            java.util.Iterator r7 = r7.iterator()
        L9a:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto Laa
            java.lang.Object r9 = r7.next()
            android.animation.Animator$AnimatorListener r9 = (android.animation.Animator.AnimatorListener) r9
            r8.addListener(r9)
            goto L9a
        Laa:
            r8.start()
            return
        Lae:
            r3.b(r2, r9)
            r3.setAlpha(r5)
            r3.setScaleY(r5)
            r3.setScaleX(r5)
            r0.f54839p = r5
            r0.a(r5, r4)
            r3.setImageMatrix(r4)
            if (r7 == 0) goto Lc9
            com.google.android.material.floatingactionbutton.FloatingActionButton$a r7 = r7.f54810a
            r7.b()
        Lc9:
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            com.google.android.material.floatingactionbutton.e r2 = r2.getImpl()
            Bf.g r0 = r2.f54826b
            com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r2.f54845v
            if (r0 == 0) goto L10
            N5.b0.k(r1, r0)
        L10:
            boolean r0 = r2 instanceof p344qf.f
            if (r0 != 0) goto L28
            android.view.ViewTreeObserver r0 = r1.getViewTreeObserver()
            qf.e r1 = r2.f54824B
            if (r1 != 0) goto L23
            qf.e r1 = new qf.e
            r1.<init>(r2)
            r2.f54824B = r1
        L23:
            qf.e r2 = r2.f54824B
            r0.addOnPreDrawListener(r2)
        L28:
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
            r2 = this;
            super.onDetachedFromWindow()
            com.google.android.material.floatingactionbutton.e r2 = r2.getImpl()
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r2.f54845v
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            qf.e r1 = r2.f54824B
            if (r1 == 0) goto L17
            r0.removeOnPreDrawListener(r1)
            r0 = 0
            r2.f54824B = r0
        L17:
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int r3, int r4) {
            r2 = this;
            int r0 = r2.getSizeDimension()
            int r1 = r2.f54796k
            int r1 = r0 - r1
            int r1 = r1 / 2
            r2.f54795j = r1
            com.google.android.material.floatingactionbutton.e r1 = r2.getImpl()
            r1.q()
            int r3 = android.view.View.resolveSize(r0, r3)
            int r4 = android.view.View.resolveSize(r0, r4)
            int r3 = java.lang.Math.min(r3, r4)
            android.graphics.Rect r4 = r2.f54797x
            int r0 = r4.left
            int r0 = r0 + r3
            int r1 = r4.right
            int r0 = r0 + r1
            int r1 = r4.top
            int r3 = r3 + r1
            int r4 = r4.bottom
            int r3 = r3 + r4
            r2.setMeasuredDimension(r0, r3)
            return
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r3) {
            r2 = this;
            boolean r0 = r3 instanceof Ef.a
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r3)
            return
        L8:
            Ef.a r3 = (Ef.a) r3
            android.os.Parcelable r0 = r3.f4542a
            super.onRestoreInstanceState(r0)
            F.b0<java.lang.String, android.os.Bundle> r3 = r3.f3387c
            java.lang.String r0 = "expandableWidgetHelper"
            java.lang.Object r3 = r3.get(r0)
            android.os.Bundle r3 = (android.os.Bundle) r3
            r3.getClass()
            pf.b r2 = r2.f54786L
            r2.getClass()
            java.lang.String r0 = "expanded"
            r1 = 0
            boolean r0 = r3.getBoolean(r0, r1)
            r2.f68553b = r0
            java.lang.String r0 = "expandedComponentIdHint"
            int r3 = r3.getInt(r0, r1)
            r2.f68554c = r3
            boolean r3 = r2.f68553b
            if (r3 == 0) goto L45
            android.view.View r2 = r2.f68552a
            android.view.ViewParent r3 = r2.getParent()
            boolean r0 = r3 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            if (r0 == 0) goto L45
            androidx.coordinatorlayout.widget.CoordinatorLayout r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r3
            r3.c(r2)
        L45:
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r5 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            if (r0 != 0) goto Lb
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
        Lb:
            Ef.a r1 = new Ef.a
            r1.<init>(r0)
            F.b0<java.lang.String, android.os.Bundle> r0 = r1.f3387c
            pf.b r5 = r5.f54786L
            r5.getClass()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "expanded"
            boolean r4 = r5.f68553b
            r2.putBoolean(r3, r4)
            java.lang.String r3 = "expandedComponentIdHint"
            int r5 = r5.f68554c
            r2.putInt(r3, r5)
            java.lang.String r5 = "expandableWidgetHelper"
            r0.put(r5, r2)
            return r1
    }

    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
            r4 = this;
            int r0 = r5.getAction()
            if (r0 != 0) goto L43
            int r0 = r4.getMeasuredWidth()
            int r1 = r4.getMeasuredHeight()
            android.graphics.Rect r2 = r4.f54798y
            r3 = 0
            r2.set(r3, r3, r0, r1)
            r4.k(r2)
            qf.f r0 = r4.f54787M
            boolean r1 = r0.f54830f
            if (r1 == 0) goto L2d
            int r1 = r0.f54835k
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r0.f54845v
            int r0 = r0.getSizeDimension()
            int r1 = r1 - r0
            int r1 = r1 / 2
            int r0 = java.lang.Math.max(r1, r3)
            goto L2e
        L2d:
            r0 = r3
        L2e:
            int r0 = -r0
            r2.inset(r0, r0)
            float r0 = r5.getX()
            int r0 = (int) r0
            float r1 = r5.getY()
            int r1 = (int) r1
            boolean r0 = r2.contains(r0, r1)
            if (r0 != 0) goto L43
            return r3
        L43:
            boolean r4 = super.onTouchEvent(r5)
            return r4
    }

    @Override // android.view.View
    public void setBackgroundColor(int r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public void setBackgroundTintList(android.content.res.ColorStateList r3) {
            r2 = this;
            android.content.res.ColorStateList r0 = r2.f54788b
            if (r0 == r3) goto L2b
            r2.f54788b = r3
            com.google.android.material.floatingactionbutton.e r2 = r2.getImpl()
            Bf.g r0 = r2.f54826b
            if (r0 == 0) goto L11
            r0.setTintList(r3)
        L11:
            qf.b r2 = r2.f54828d
            if (r2 == 0) goto L2b
            if (r3 == 0) goto L23
            int[] r0 = r2.getState()
            int r1 = r2.f74313m
            int r0 = r3.getColorForState(r0, r1)
            r2.f74313m = r0
        L23:
            r2.f74316p = r3
            r3 = 1
            r2.f74314n = r3
            r2.invalidateSelf()
        L2b:
            return
    }

    @Override // android.view.View
    public void setBackgroundTintMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            android.graphics.PorterDuff$Mode r0 = r1.f54789c
            if (r0 == r2) goto L11
            r1.f54789c = r2
            com.google.android.material.floatingactionbutton.e r1 = r1.getImpl()
            Bf.g r1 = r1.f54826b
            if (r1 == 0) goto L11
            r1.setTintMode(r2)
        L11:
            return
    }

    public void setCompatElevation(float r3) {
            r2 = this;
            com.google.android.material.floatingactionbutton.e r2 = r2.getImpl()
            float r0 = r2.f54832h
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L13
            r2.f54832h = r3
            float r0 = r2.f54833i
            float r1 = r2.f54834j
            r2.k(r3, r0, r1)
        L13:
            return
    }

    public void setCompatElevationResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            float r2 = r0.getDimension(r2)
            r1.setCompatElevation(r2)
            return
    }

    public void setCompatHoveredFocusedTranslationZ(float r3) {
            r2 = this;
            com.google.android.material.floatingactionbutton.e r2 = r2.getImpl()
            float r0 = r2.f54833i
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L13
            r2.f54833i = r3
            float r0 = r2.f54832h
            float r1 = r2.f54834j
            r2.k(r0, r3, r1)
        L13:
            return
    }

    public void setCompatHoveredFocusedTranslationZResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            float r2 = r0.getDimension(r2)
            r1.setCompatHoveredFocusedTranslationZ(r2)
            return
    }

    public void setCompatPressedTranslationZ(float r3) {
            r2 = this;
            com.google.android.material.floatingactionbutton.e r2 = r2.getImpl()
            float r0 = r2.f54834j
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L13
            r2.f54834j = r3
            float r0 = r2.f54832h
            float r1 = r2.f54833i
            r2.k(r0, r1, r3)
        L13:
            return
    }

    public void setCompatPressedTranslationZResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            float r2 = r0.getDimension(r2)
            r1.setCompatPressedTranslationZ(r2)
            return
    }

    public void setCustomSize(int r2) {
            r1 = this;
            if (r2 < 0) goto Lc
            int r0 = r1.f54794h
            if (r2 == r0) goto Lb
            r1.f54794h = r2
            r1.requestLayout()
        Lb:
            return
        Lc:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Custom size must be non-negative"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.view.View
    public void setElevation(float r1) {
            r0 = this;
            super.setElevation(r1)
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            Bf.g r0 = r0.f54826b
            if (r0 == 0) goto Le
            r0.l(r1)
        Le:
            return
    }

    public void setEnsureMinTouchTargetSize(boolean r2) {
            r1 = this;
            com.google.android.material.floatingactionbutton.e r0 = r1.getImpl()
            boolean r0 = r0.f54830f
            if (r2 == r0) goto L11
            com.google.android.material.floatingactionbutton.e r0 = r1.getImpl()
            r0.f54830f = r2
            r1.requestLayout()
        L11:
            return
    }

    public void setExpandedComponentIdHint(int r1) {
            r0 = this;
            pf.b r0 = r0.f54786L
            r0.f68554c = r1
            return
    }

    public void setHideMotionSpec(Xe.h r1) {
            r0 = this;
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            r0.f54837n = r1
            return
    }

    public void setHideMotionSpecResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            Xe.h r2 = Xe.h.b(r0, r2)
            r1.setHideMotionSpec(r2)
            return
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(android.graphics.drawable.Drawable r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.getDrawable()
            if (r0 == r3) goto L22
            super.setImageDrawable(r3)
            com.google.android.material.floatingactionbutton.e r3 = r2.getImpl()
            float r0 = r3.f54839p
            r3.f54839p = r0
            android.graphics.Matrix r1 = r3.f54823A
            r3.a(r0, r1)
            com.google.android.material.floatingactionbutton.FloatingActionButton r3 = r3.f54845v
            r3.setImageMatrix(r1)
            android.content.res.ColorStateList r3 = r2.f54790d
            if (r3 == 0) goto L22
            r2.l()
        L22:
            return
    }

    @Override // android.widget.ImageView
    public void setImageResource(int r2) {
            r1 = this;
            q.n r0 = r1.f54785H
            r0.c(r2)
            r1.l()
            return
    }

    public void setMaxImageSize(int r2) {
            r1 = this;
            r1.f54796k = r2
            com.google.android.material.floatingactionbutton.e r1 = r1.getImpl()
            int r0 = r1.f54840q
            if (r0 == r2) goto L1a
            r1.f54840q = r2
            float r2 = r1.f54839p
            r1.f54839p = r2
            android.graphics.Matrix r0 = r1.f54823A
            r1.a(r2, r0)
            com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r1.f54845v
            r1.setImageMatrix(r0)
        L1a:
            return
    }

    public void setRippleColor(int r1) {
            r0 = this;
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.setRippleColor(r1)
            return
    }

    public void setRippleColor(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f54792f
            if (r0 == r2) goto Lf
            r1.f54792f = r2
            com.google.android.material.floatingactionbutton.e r2 = r1.getImpl()
            android.content.res.ColorStateList r1 = r1.f54792f
            r2.m(r1)
        Lf:
            return
    }

    @Override // android.view.View
    public void setScaleX(float r1) {
            r0 = this;
            super.setScaleX(r1)
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            java.util.ArrayList<com.google.android.material.floatingactionbutton.e$f> r0 = r0.f54844u
            if (r0 == 0) goto L1f
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            com.google.android.material.floatingactionbutton.e$f r1 = (com.google.android.material.floatingactionbutton.e.f) r1
            r1.b()
            goto Lf
        L1f:
            return
    }

    @Override // android.view.View
    public void setScaleY(float r1) {
            r0 = this;
            super.setScaleY(r1)
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            java.util.ArrayList<com.google.android.material.floatingactionbutton.e$f> r0 = r0.f54844u
            if (r0 == 0) goto L1f
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            com.google.android.material.floatingactionbutton.e$f r1 = (com.google.android.material.floatingactionbutton.e.f) r1
            r1.b()
            goto Lf
        L1f:
            return
    }

    public void setShadowPaddingEnabled(boolean r1) {
            r0 = this;
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            r0.f54831g = r1
            r0.q()
            return
    }

    @Override // Bf.n
    public void setShapeAppearanceModel(Bf.j r1) {
            r0 = this;
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            r0.n(r1)
            return
    }

    public void setShowMotionSpec(Xe.h r1) {
            r0 = this;
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            r0.f54836m = r1
            return
    }

    public void setShowMotionSpecResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            Xe.h r2 = Xe.h.b(r0, r2)
            r1.setShowMotionSpec(r2)
            return
    }

    public void setSize(int r2) {
            r1 = this;
            r0 = 0
            r1.f54794h = r0
            int r0 = r1.f54793g
            if (r2 == r0) goto Lc
            r1.f54793g = r2
            r1.requestLayout()
        Lc:
            return
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            r0.setBackgroundTintList(r1)
            return
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            r0.setBackgroundTintMode(r1)
            return
    }

    public void setSupportImageTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f54790d
            if (r0 == r2) goto L9
            r1.f54790d = r2
            r1.l()
        L9:
            return
    }

    public void setSupportImageTintMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            android.graphics.PorterDuff$Mode r0 = r1.f54791e
            if (r0 == r2) goto L9
            r1.f54791e = r2
            r1.l()
        L9:
            return
    }

    @Override // android.view.View
    public void setTranslationX(float r1) {
            r0 = this;
            super.setTranslationX(r1)
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            r0.l()
            return
    }

    @Override // android.view.View
    public void setTranslationY(float r1) {
            r0 = this;
            super.setTranslationY(r1)
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            r0.l()
            return
    }

    @Override // android.view.View
    public void setTranslationZ(float r1) {
            r0 = this;
            super.setTranslationZ(r1)
            com.google.android.material.floatingactionbutton.e r0 = r0.getImpl()
            r0.l()
            return
    }

    public void setUseCompatPadding(boolean r2) {
            r1 = this;
            boolean r0 = r1.l
            if (r0 == r2) goto Ld
            r1.l = r2
            com.google.android.material.floatingactionbutton.e r1 = r1.getImpl()
            r1.i()
        Ld:
            return
    }

    @Override // p365rf.C, android.widget.ImageView, android.view.View
    public void setVisibility(int r1) {
            r0 = this;
            super.setVisibility(r1)
            return
    }
}
