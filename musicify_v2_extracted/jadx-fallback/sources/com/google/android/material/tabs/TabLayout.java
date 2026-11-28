package com.google.android.material.tabs;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@androidx.viewpager.widget.ViewPager.e
public class TabLayout extends android.widget.HorizontalScrollView {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final p448w2.d f55092B0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final p448w2.c f55093A0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public android.content.res.ColorStateList f55094H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.graphics.drawable.Drawable f55095L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f55096M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final android.graphics.PorterDuff.Mode f55097Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final float f55098T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final float f55099U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f55100V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f55101W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55102a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f55103a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<com.google.android.material.tabs.TabLayout.g> f55104b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f55105b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.material.tabs.TabLayout.g f55106c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f55107c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.tabs.TabLayout.f f55108d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f55109d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f55110e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f55111e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55112f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f55113f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f55114g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f55115g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f55116h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f55117h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f55118i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f55119j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f55120j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f55121k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f55122k0;
    public final int l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f55123l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f55124m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public com.google.android.material.tabs.a f55125n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final android.animation.TimeInterpolator f55126o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public com.google.android.material.tabs.TabLayout.c f55127p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final java.util.ArrayList<com.google.android.material.tabs.TabLayout.c> f55128q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public com.google.android.material.tabs.TabLayout.j f55129r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public android.animation.ValueAnimator f55130s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public androidx.viewpager.widget.ViewPager f55131t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public p491y5.a f55132u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public com.google.android.material.tabs.TabLayout.e f55133v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public com.google.android.material.tabs.TabLayout.h f55134w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.content.res.ColorStateList f55135x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public com.google.android.material.tabs.TabLayout.b f55136x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.content.res.ColorStateList f55137y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f55138y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f55139z0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.animation.ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.tabs.TabLayout f55140a;

        public a(com.google.android.material.tabs.TabLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f55140a = r1
                return
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(android.animation.ValueAnimator r2) {
                r1 = this;
                java.lang.Object r2 = r2.getAnimatedValue()
                java.lang.Integer r2 = (java.lang.Integer) r2
                int r2 = r2.intValue()
                r0 = 0
                com.google.android.material.tabs.TabLayout r1 = r1.f55140a
                r1.scrollTo(r2, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements androidx.viewpager.widget.ViewPager.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f55141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.tabs.TabLayout f55142b;

        public b(com.google.android.material.tabs.TabLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f55142b = r1
                return
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void a(androidx.viewpager.widget.ViewPager r3, p491y5.a r4) {
                r2 = this;
                com.google.android.material.tabs.TabLayout r0 = r2.f55142b
                androidx.viewpager.widget.ViewPager r1 = r0.f55131t0
                if (r1 != r3) goto Lb
                boolean r2 = r2.f55141a
                r0.m(r4, r2)
            Lb:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public interface c<T extends com.google.android.material.tabs.TabLayout.g> {
        void a(T r1);

        void b(T r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d extends com.google.android.material.tabs.TabLayout.c<com.google.android.material.tabs.TabLayout.g> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends android.database.DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.tabs.TabLayout f55143a;

        public e(com.google.android.material.tabs.TabLayout r1) {
                r0 = this;
                r0.f55143a = r1
                r0.<init>()
                return
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
                r0 = this;
                com.google.android.material.tabs.TabLayout r0 = r0.f55143a
                r0.j()
                return
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
                r0 = this;
                com.google.android.material.tabs.TabLayout r0 = r0.f55143a
                r0.j()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends android.widget.LinearLayout {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int f55144c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.animation.ValueAnimator f55145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.tabs.TabLayout f55146b;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.animation.ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ android.view.View f55147a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ android.view.View f55148b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.google.android.material.tabs.TabLayout.f f55149c;

            public a(com.google.android.material.tabs.TabLayout.f r1, android.view.View r2, android.view.View r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f55149c = r1
                    r0.f55147a = r2
                    r0.f55148b = r3
                    return
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator r3) {
                    r2 = this;
                    float r3 = r3.getAnimatedFraction()
                    com.google.android.material.tabs.TabLayout$f r0 = r2.f55149c
                    android.view.View r1 = r2.f55147a
                    android.view.View r2 = r2.f55148b
                    r0.c(r1, r2, r3)
                    return
            }
        }

        public f(com.google.android.material.tabs.TabLayout r1, android.content.Context r2) {
                r0 = this;
                r0.f55146b = r1
                r0.<init>(r2)
                r1 = 0
                r0.setWillNotDraw(r1)
                return
        }

        public final void a(int r6) {
                r5 = this;
                com.google.android.material.tabs.TabLayout r0 = r5.f55146b
                int r1 = r0.f55139z0
                if (r1 == 0) goto L20
                android.graphics.drawable.Drawable r1 = r0.getTabSelectedIndicator()
                android.graphics.Rect r1 = r1.getBounds()
                int r1 = r1.left
                r2 = -1
                if (r1 != r2) goto L1f
                android.graphics.drawable.Drawable r1 = r0.getTabSelectedIndicator()
                android.graphics.Rect r1 = r1.getBounds()
                int r1 = r1.right
                if (r1 == r2) goto L20
            L1f:
                return
            L20:
                android.view.View r5 = r5.getChildAt(r6)
                com.google.android.material.tabs.a r1 = r0.f55125n0
                android.graphics.drawable.Drawable r2 = r0.f55095L
                r1.getClass()
                android.graphics.RectF r5 = com.google.android.material.tabs.a.a(r0, r5)
                float r1 = r5.left
                int r1 = (int) r1
                android.graphics.Rect r3 = r2.getBounds()
                int r3 = r3.top
                float r5 = r5.right
                int r5 = (int) r5
                android.graphics.Rect r4 = r2.getBounds()
                int r4 = r4.bottom
                r2.setBounds(r1, r3, r5, r4)
                r0.f55102a = r6
                return
        }

        public final void b(int r5) {
                r4 = this;
                com.google.android.material.tabs.TabLayout r0 = r4.f55146b
                android.graphics.drawable.Drawable r1 = r0.f55095L
                android.graphics.Rect r1 = r1.getBounds()
                android.graphics.drawable.Drawable r0 = r0.f55095L
                int r2 = r1.left
                r3 = 0
                int r1 = r1.right
                r0.setBounds(r2, r3, r1, r5)
                r4.requestLayout()
                return
        }

        public final void c(android.view.View r7, android.view.View r8, float r9) {
                r6 = this;
                com.google.android.material.tabs.TabLayout r1 = r6.f55146b
                if (r7 == 0) goto L15
                int r0 = r7.getWidth()
                if (r0 <= 0) goto L15
                com.google.android.material.tabs.a r0 = r1.f55125n0
                android.graphics.drawable.Drawable r5 = r1.f55095L
                r2 = r7
                r3 = r8
                r4 = r9
                r0.b(r1, r2, r3, r4, r5)
                goto L29
            L15:
                android.graphics.drawable.Drawable r7 = r1.f55095L
                android.graphics.Rect r8 = r7.getBounds()
                int r8 = r8.top
                android.graphics.drawable.Drawable r9 = r1.f55095L
                android.graphics.Rect r9 = r9.getBounds()
                int r9 = r9.bottom
                r0 = -1
                r7.setBounds(r0, r8, r0, r9)
            L29:
                java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
                r6.postInvalidateOnAnimation()
                return
        }

        public final void d(int r4, int r5, boolean r6) {
                r3 = this;
                com.google.android.material.tabs.TabLayout r0 = r3.f55146b
                int r1 = r0.f55102a
                if (r1 != r4) goto L7
                return
            L7:
                int r1 = r0.getSelectedTabPosition()
                android.view.View r1 = r3.getChildAt(r1)
                android.view.View r2 = r3.getChildAt(r4)
                if (r2 != 0) goto L1d
                int r4 = r0.getSelectedTabPosition()
                r3.a(r4)
                return
            L1d:
                r0.f55102a = r4
                com.google.android.material.tabs.TabLayout$f$a r4 = new com.google.android.material.tabs.TabLayout$f$a
                r4.<init>(r3, r1, r2)
                if (r6 == 0) goto L46
                android.animation.ValueAnimator r6 = new android.animation.ValueAnimator
                r6.<init>()
                r3.f55145a = r6
                android.animation.TimeInterpolator r3 = r0.f55126o0
                r6.setInterpolator(r3)
                long r0 = (long) r5
                r6.setDuration(r0)
                r3 = 2
                float[] r3 = new float[r3]
                r3 = {x0052: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
                r6.setFloatValues(r3)
                r6.addUpdateListener(r4)
                r6.start()
                return
            L46:
                android.animation.ValueAnimator r5 = r3.f55145a
                r5.removeAllUpdateListeners()
                android.animation.ValueAnimator r3 = r3.f55145a
                r3.addUpdateListener(r4)
                return
        }

        @Override // android.view.View
        public final void draw(android.graphics.Canvas r7) {
                r6 = this;
                com.google.android.material.tabs.TabLayout r0 = r6.f55146b
                android.graphics.drawable.Drawable r1 = r0.f55095L
                android.graphics.Rect r1 = r1.getBounds()
                int r1 = r1.height()
                if (r1 >= 0) goto L14
                android.graphics.drawable.Drawable r1 = r0.f55095L
                int r1 = r1.getIntrinsicHeight()
            L14:
                int r2 = r0.f55115g0
                if (r2 == 0) goto L38
                r3 = 1
                r4 = 2
                if (r2 == r3) goto L29
                r3 = 0
                if (r2 == r4) goto L42
                r1 = 3
                if (r2 == r1) goto L24
                r1 = r3
                goto L42
            L24:
                int r1 = r6.getHeight()
                goto L42
            L29:
                int r2 = r6.getHeight()
                int r2 = r2 - r1
                int r3 = r2 / 2
                int r2 = r6.getHeight()
                int r2 = r2 + r1
                int r1 = r2 / 2
                goto L42
            L38:
                int r2 = r6.getHeight()
                int r3 = r2 - r1
                int r1 = r6.getHeight()
            L42:
                android.graphics.drawable.Drawable r2 = r0.f55095L
                android.graphics.Rect r2 = r2.getBounds()
                int r2 = r2.width()
                if (r2 <= 0) goto L62
                android.graphics.drawable.Drawable r2 = r0.f55095L
                android.graphics.Rect r2 = r2.getBounds()
                android.graphics.drawable.Drawable r4 = r0.f55095L
                int r5 = r2.left
                int r2 = r2.right
                r4.setBounds(r5, r3, r2, r1)
                android.graphics.drawable.Drawable r0 = r0.f55095L
                r0.draw(r7)
            L62:
                super.draw(r7)
                return
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
                r0 = this;
                super.onLayout(r1, r2, r3, r4, r5)
                android.animation.ValueAnimator r1 = r0.f55145a
                r2 = -1
                com.google.android.material.tabs.TabLayout r3 = r0.f55146b
                if (r1 == 0) goto L19
                boolean r1 = r1.isRunning()
                if (r1 == 0) goto L19
                r1 = 0
                int r3 = r3.getSelectedTabPosition()
                r0.d(r3, r2, r1)
                return
            L19:
                int r1 = r3.f55102a
                if (r1 != r2) goto L23
                int r1 = r3.getSelectedTabPosition()
                r3.f55102a = r1
            L23:
                int r1 = r3.f55102a
                r0.a(r1)
                return
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int r10, int r11) {
                r9 = this;
                super.onMeasure(r10, r11)
                int r0 = android.view.View.MeasureSpec.getMode(r10)
                r1 = 1073741824(0x40000000, float:2.0)
                if (r0 == r1) goto Ld
                goto L7b
            Ld:
                com.google.android.material.tabs.TabLayout r0 = r9.f55146b
                int r1 = r0.f55111e0
                r2 = 2
                r3 = 1
                if (r1 == r3) goto L19
                int r1 = r0.f55117h0
                if (r1 != r2) goto L7b
            L19:
                int r1 = r9.getChildCount()
                r4 = 0
                r5 = r4
                r6 = r5
            L20:
                if (r5 >= r1) goto L37
                android.view.View r7 = r9.getChildAt(r5)
                int r8 = r7.getVisibility()
                if (r8 != 0) goto L34
                int r7 = r7.getMeasuredWidth()
                int r6 = java.lang.Math.max(r6, r7)
            L34:
                int r5 = r5 + 1
                goto L20
            L37:
                if (r6 > 0) goto L3a
                goto L7b
            L3a:
                android.content.Context r5 = r9.getContext()
                r7 = 16
                float r5 = p365rf.A.c(r5, r7)
                int r5 = (int) r5
                int r7 = r6 * r1
                int r8 = r9.getMeasuredWidth()
                int r5 = r5 * r2
                int r8 = r8 - r5
                if (r7 > r8) goto L71
                r0 = r4
            L50:
                if (r4 >= r1) goto L6f
                android.view.View r2 = r9.getChildAt(r4)
                android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
                android.widget.LinearLayout$LayoutParams r2 = (android.widget.LinearLayout.LayoutParams) r2
                int r5 = r2.width
                r7 = 0
                if (r5 != r6) goto L67
                float r5 = r2.weight
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 == 0) goto L6c
            L67:
                r2.width = r6
                r2.weight = r7
                r0 = r3
            L6c:
                int r4 = r4 + 1
                goto L50
            L6f:
                r3 = r0
                goto L76
            L71:
                r0.f55111e0 = r4
                r0.p(r4)
            L76:
                if (r3 == 0) goto L7b
                super.onMeasure(r10, r11)
            L7b:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.graphics.drawable.Drawable f55150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.CharSequence f55151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.CharSequence f55152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f55153d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.view.View f55154e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.google.android.material.tabs.TabLayout f55155f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public com.google.android.material.tabs.TabLayout.i f55156g;

        public g() {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f55153d = r0
                return
        }

        public final void a(android.graphics.drawable.Drawable r4) {
                r3 = this;
                r3.f55150a = r4
                com.google.android.material.tabs.TabLayout r4 = r3.f55155f
                int r0 = r4.f55111e0
                r1 = 1
                if (r0 == r1) goto Le
                int r0 = r4.f55117h0
                r2 = 2
                if (r0 != r2) goto L11
            Le:
                r4.p(r1)
            L11:
                com.google.android.material.tabs.TabLayout$i r3 = r3.f55156g
                if (r3 == 0) goto L18
                r3.d()
            L18:
                return
        }

        public final void b(java.lang.CharSequence r2) {
                r1 = this;
                java.lang.CharSequence r0 = r1.f55152c
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 == 0) goto L13
                boolean r0 = android.text.TextUtils.isEmpty(r2)
                if (r0 != 0) goto L13
                com.google.android.material.tabs.TabLayout$i r0 = r1.f55156g
                r0.setContentDescription(r2)
            L13:
                r1.f55151b = r2
                com.google.android.material.tabs.TabLayout$i r1 = r1.f55156g
                if (r1 == 0) goto L1c
                r1.d()
            L1c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h implements androidx.viewpager.widget.ViewPager.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<com.google.android.material.tabs.TabLayout> f55157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f55158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f55159c;

        public h(com.google.android.material.tabs.TabLayout r2) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f55157a = r0
                return
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void a(float r7, int r8, int r9) {
                r6 = this;
                java.lang.ref.WeakReference<com.google.android.material.tabs.TabLayout> r9 = r6.f55157a
                java.lang.Object r9 = r9.get()
                r0 = r9
                com.google.android.material.tabs.TabLayout r0 = (com.google.android.material.tabs.TabLayout) r0
                if (r0 == 0) goto L29
                int r9 = r6.f55159c
                r1 = 0
                r2 = 2
                r3 = 1
                if (r9 != r2) goto L1a
                int r4 = r6.f55158b
                if (r4 != r3) goto L17
                goto L1a
            L17:
                r4 = r3
                r3 = r1
                goto L1b
            L1a:
                r4 = r3
            L1b:
                if (r9 != r2) goto L23
                int r6 = r6.f55158b
                if (r6 == 0) goto L22
                goto L23
            L22:
                r4 = r1
            L23:
                r5 = 0
                r2 = r7
                r1 = r8
                r0.n(r1, r2, r3, r4, r5)
            L29:
                return
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void b(int r2) {
                r1 = this;
                int r0 = r1.f55159c
                r1.f55158b = r0
                r1.f55159c = r2
                java.lang.ref.WeakReference<com.google.android.material.tabs.TabLayout> r2 = r1.f55157a
                java.lang.Object r2 = r2.get()
                com.google.android.material.tabs.TabLayout r2 = (com.google.android.material.tabs.TabLayout) r2
                if (r2 == 0) goto L14
                int r1 = r1.f55159c
                r2.f55139z0 = r1
            L14:
                return
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void c(int r4) {
                r3 = this;
                java.lang.ref.WeakReference<com.google.android.material.tabs.TabLayout> r0 = r3.f55157a
                java.lang.Object r0 = r0.get()
                com.google.android.material.tabs.TabLayout r0 = (com.google.android.material.tabs.TabLayout) r0
                if (r0 == 0) goto L2c
                int r1 = r0.getSelectedTabPosition()
                if (r1 == r4) goto L2c
                int r1 = r0.getTabCount()
                if (r4 >= r1) goto L2c
                int r1 = r3.f55159c
                if (r1 == 0) goto L24
                r2 = 2
                if (r1 != r2) goto L22
                int r3 = r3.f55158b
                if (r3 != 0) goto L22
                goto L24
            L22:
                r3 = 0
                goto L25
            L24:
                r3 = 1
            L25:
                com.google.android.material.tabs.TabLayout$g r4 = r0.h(r4)
                r0.l(r4, r3)
            L2c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class i extends android.widget.LinearLayout {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final /* synthetic */ int f55160x = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.google.android.material.tabs.TabLayout.g f55161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.widget.TextView f55162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.widget.ImageView f55163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public android.view.View f55164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Ze.a f55165e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public android.view.View f55166f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public android.widget.TextView f55167g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public android.widget.ImageView f55168h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public android.graphics.drawable.Drawable f55169j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f55170k;
        public final /* synthetic */ com.google.android.material.tabs.TabLayout l;

        public i(com.google.android.material.tabs.TabLayout r4, android.content.Context r5) {
                r3 = this;
                r3.l = r4
                r3.<init>(r5)
                r0 = 2
                r3.f55170k = r0
                r3.e(r5)
                int r5 = r4.f55110e
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                int r0 = r4.f55112f
                int r1 = r4.f55114g
                int r2 = r4.f55116h
                r3.setPaddingRelative(r5, r0, r1, r2)
                r5 = 17
                r3.setGravity(r5)
                boolean r4 = r4.f55118i0
                r5 = 1
                r4 = r4 ^ r5
                r3.setOrientation(r4)
                r3.setClickable(r5)
                android.content.Context r4 = r3.getContext()
                r5 = 1002(0x3ea, float:1.404E-42)
                android.view.PointerIcon r4 = android.view.PointerIcon.getSystemIcon(r4, r5)
                x2.E.f.a(r3, r4)
                return
        }

        private Ze.a getBadge() {
                r0 = this;
                Ze.a r0 = r0.f55165e
                return r0
        }

        private Ze.a getOrCreateBadge() {
                r3 = this;
                Ze.a r0 = r3.f55165e
                if (r0 != 0) goto L10
                android.content.Context r0 = r3.getContext()
                Ze.a r1 = new Ze.a
                r2 = 0
                r1.<init>(r0, r2)
                r3.f55165e = r1
            L10:
                r3.b()
                Ze.a r3 = r3.f55165e
                if (r3 == 0) goto L18
                return r3
            L18:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "Unable to create badge"
                r3.<init>(r0)
                throw r3
        }

        public final void a() {
                r4 = this;
                Ze.a r0 = r4.f55165e
                if (r0 == 0) goto L3a
                r0 = 1
                r4.setClipChildren(r0)
                r4.setClipToPadding(r0)
                android.view.ViewParent r1 = r4.getParent()
                android.view.ViewGroup r1 = (android.view.ViewGroup) r1
                if (r1 == 0) goto L19
                r1.setClipChildren(r0)
                r1.setClipToPadding(r0)
            L19:
                android.view.View r0 = r4.f55164d
                if (r0 == 0) goto L3a
                Ze.a r1 = r4.f55165e
                r2 = 0
                if (r1 != 0) goto L23
                goto L38
            L23:
                android.widget.FrameLayout r3 = r1.d()
                if (r3 == 0) goto L31
                android.widget.FrameLayout r0 = r1.d()
                r0.setForeground(r2)
                goto L38
            L31:
                android.view.ViewOverlay r0 = r0.getOverlay()
                r0.remove(r1)
            L38:
                r4.f55164d = r2
            L3a:
                return
        }

        public final void b() {
                r4 = this;
                Ze.a r0 = r4.f55165e
                if (r0 == 0) goto Lc3
                android.view.View r0 = r4.f55166f
                if (r0 == 0) goto Lc
                r4.a()
                return
            Lc:
                android.widget.ImageView r0 = r4.f55163c
                r1 = 0
                r2 = 0
                if (r0 == 0) goto L69
                com.google.android.material.tabs.TabLayout$g r3 = r4.f55161a
                if (r3 == 0) goto L69
                android.graphics.drawable.Drawable r3 = r3.f55150a
                if (r3 == 0) goto L69
                android.view.View r3 = r4.f55164d
                if (r3 == r0) goto L65
                r4.a()
                android.widget.ImageView r0 = r4.f55163c
                Ze.a r3 = r4.f55165e
                if (r3 == 0) goto Lbb
                if (r0 == 0) goto Lbb
                r4.setClipChildren(r2)
                r4.setClipToPadding(r2)
                android.view.ViewParent r3 = r4.getParent()
                android.view.ViewGroup r3 = (android.view.ViewGroup) r3
                if (r3 == 0) goto L3d
                r3.setClipChildren(r2)
                r3.setClipToPadding(r2)
            L3d:
                Ze.a r2 = r4.f55165e
                android.graphics.Rect r3 = new android.graphics.Rect
                r3.<init>()
                r0.getDrawingRect(r3)
                r2.setBounds(r3)
                r2.i(r0, r1)
                android.widget.FrameLayout r1 = r2.d()
                if (r1 == 0) goto L5b
                android.widget.FrameLayout r1 = r2.d()
                r1.setForeground(r2)
                goto L62
            L5b:
                android.view.ViewOverlay r1 = r0.getOverlay()
                r1.add(r2)
            L62:
                r4.f55164d = r0
                return
            L65:
                r4.c(r0)
                return
            L69:
                android.widget.TextView r0 = r4.f55162b
                if (r0 == 0) goto Lc0
                com.google.android.material.tabs.TabLayout$g r3 = r4.f55161a
                if (r3 == 0) goto Lc0
                android.view.View r3 = r4.f55164d
                if (r3 == r0) goto Lbc
                r4.a()
                android.widget.TextView r0 = r4.f55162b
                Ze.a r3 = r4.f55165e
                if (r3 == 0) goto Lbb
                if (r0 == 0) goto Lbb
                r4.setClipChildren(r2)
                r4.setClipToPadding(r2)
                android.view.ViewParent r3 = r4.getParent()
                android.view.ViewGroup r3 = (android.view.ViewGroup) r3
                if (r3 == 0) goto L94
                r3.setClipChildren(r2)
                r3.setClipToPadding(r2)
            L94:
                Ze.a r2 = r4.f55165e
                android.graphics.Rect r3 = new android.graphics.Rect
                r3.<init>()
                r0.getDrawingRect(r3)
                r2.setBounds(r3)
                r2.i(r0, r1)
                android.widget.FrameLayout r1 = r2.d()
                if (r1 == 0) goto Lb2
                android.widget.FrameLayout r1 = r2.d()
                r1.setForeground(r2)
                goto Lb9
            Lb2:
                android.view.ViewOverlay r1 = r0.getOverlay()
                r1.add(r2)
            Lb9:
                r4.f55164d = r0
            Lbb:
                return
            Lbc:
                r4.c(r0)
                return
            Lc0:
                r4.a()
            Lc3:
                return
        }

        public final void c(android.view.View r2) {
                r1 = this;
                Ze.a r0 = r1.f55165e
                if (r0 == 0) goto L17
                android.view.View r1 = r1.f55164d
                if (r2 != r1) goto L17
                android.graphics.Rect r1 = new android.graphics.Rect
                r1.<init>()
                r2.getDrawingRect(r1)
                r0.setBounds(r1)
                r1 = 0
                r0.i(r2, r1)
            L17:
                return
        }

        public final void d() {
                r3 = this;
                r3.f()
                com.google.android.material.tabs.TabLayout$g r0 = r3.f55161a
                if (r0 == 0) goto L20
                com.google.android.material.tabs.TabLayout r1 = r0.f55155f
                if (r1 == 0) goto L18
                int r1 = r1.getSelectedTabPosition()
                r2 = -1
                if (r1 == r2) goto L20
                int r0 = r0.f55153d
                if (r1 != r0) goto L20
                r0 = 1
                goto L21
            L18:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Tab not attached to a TabLayout"
                r3.<init>(r0)
                throw r3
            L20:
                r0 = 0
            L21:
                r3.setSelected(r0)
                return
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void drawableStateChanged() {
                r2 = this;
                super.drawableStateChanged()
                int[] r0 = r2.getDrawableState()
                android.graphics.drawable.Drawable r1 = r2.f55169j
                if (r1 == 0) goto L18
                boolean r1 = r1.isStateful()
                if (r1 == 0) goto L18
                android.graphics.drawable.Drawable r1 = r2.f55169j
                boolean r0 = r1.setState(r0)
                goto L19
            L18:
                r0 = 0
            L19:
                if (r0 == 0) goto L23
                r2.invalidate()
                com.google.android.material.tabs.TabLayout r2 = r2.l
                r2.invalidate()
            L23:
                return
        }

        public final void e(android.content.Context r7) {
                r6 = this;
                com.google.android.material.tabs.TabLayout r0 = r6.l
                int r1 = r0.f55100V
                r2 = 0
                if (r1 == 0) goto L1f
                android.graphics.drawable.Drawable r7 = Bj.a.f(r7, r1)
                r6.f55169j = r7
                if (r7 == 0) goto L21
                boolean r7 = r7.isStateful()
                if (r7 == 0) goto L21
                android.graphics.drawable.Drawable r7 = r6.f55169j
                int[] r1 = r6.getDrawableState()
                r7.setState(r1)
                goto L21
            L1f:
                r6.f55169j = r2
            L21:
                android.graphics.drawable.GradientDrawable r7 = new android.graphics.drawable.GradientDrawable
                r7.<init>()
                r1 = 0
                r7.setColor(r1)
                android.content.res.ColorStateList r1 = r0.f55094H
                if (r1 == 0) goto L52
                android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
                r1.<init>()
                r3 = 925353388(0x3727c5ac, float:1.0E-5)
                r1.setCornerRadius(r3)
                r3 = -1
                r1.setColor(r3)
                android.content.res.ColorStateList r3 = r0.f55094H
                android.content.res.ColorStateList r3 = p500yf.a.a(r3)
                android.graphics.drawable.RippleDrawable r4 = new android.graphics.drawable.RippleDrawable
                boolean r5 = r0.f55124m0
                if (r5 == 0) goto L4a
                r7 = r2
            L4a:
                if (r5 == 0) goto L4d
                goto L4e
            L4d:
                r2 = r1
            L4e:
                r4.<init>(r3, r7, r2)
                r7 = r4
            L52:
                java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
                r6.setBackground(r7)
                r0.invalidate()
                return
        }

        public final void f() {
                r5 = this;
                com.google.android.material.tabs.TabLayout$g r0 = r5.f55161a
                r1 = 0
                if (r0 == 0) goto L8
                android.view.View r2 = r0.f55154e
                goto L9
            L8:
                r2 = r1
            L9:
                if (r2 == 0) goto L62
                android.view.ViewParent r3 = r2.getParent()
                if (r3 == r5) goto L2c
                if (r3 == 0) goto L18
                android.view.ViewGroup r3 = (android.view.ViewGroup) r3
                r3.removeView(r2)
            L18:
                android.view.View r3 = r5.f55166f
                if (r3 == 0) goto L29
                android.view.ViewParent r3 = r3.getParent()
                if (r3 == 0) goto L29
                android.view.ViewGroup r3 = (android.view.ViewGroup) r3
                android.view.View r4 = r5.f55166f
                r3.removeView(r4)
            L29:
                r5.addView(r2)
            L2c:
                r5.f55166f = r2
                android.widget.TextView r3 = r5.f55162b
                r4 = 8
                if (r3 == 0) goto L37
                r3.setVisibility(r4)
            L37:
                android.widget.ImageView r3 = r5.f55163c
                if (r3 == 0) goto L43
                r3.setVisibility(r4)
                android.widget.ImageView r3 = r5.f55163c
                r3.setImageDrawable(r1)
            L43:
                r1 = 16908308(0x1020014, float:2.3877285E-38)
                android.view.View r1 = r2.findViewById(r1)
                android.widget.TextView r1 = (android.widget.TextView) r1
                r5.f55167g = r1
                if (r1 == 0) goto L56
                int r1 = r1.getMaxLines()
                r5.f55170k = r1
            L56:
                r1 = 16908294(0x1020006, float:2.3877246E-38)
                android.view.View r1 = r2.findViewById(r1)
                android.widget.ImageView r1 = (android.widget.ImageView) r1
                r5.f55168h = r1
                goto L6f
            L62:
                android.view.View r2 = r5.f55166f
                if (r2 == 0) goto L6b
                r5.removeView(r2)
                r5.f55166f = r1
            L6b:
                r5.f55167g = r1
                r5.f55168h = r1
            L6f:
                android.view.View r1 = r5.f55166f
                r2 = 0
                if (r1 != 0) goto L100
                android.widget.ImageView r1 = r5.f55163c
                if (r1 != 0) goto L8e
                android.content.Context r1 = r5.getContext()
                android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
                r3 = 2131558900(0x7f0d01f4, float:1.8743129E38)
                android.view.View r1 = r1.inflate(r3, r5, r2)
                android.widget.ImageView r1 = (android.widget.ImageView) r1
                r5.f55163c = r1
                r5.addView(r1, r2)
            L8e:
                android.widget.TextView r1 = r5.f55162b
                if (r1 != 0) goto Lb0
                android.content.Context r1 = r5.getContext()
                android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
                r3 = 2131558901(0x7f0d01f5, float:1.874313E38)
                android.view.View r1 = r1.inflate(r3, r5, r2)
                android.widget.TextView r1 = (android.widget.TextView) r1
                r5.f55162b = r1
                r5.addView(r1)
                android.widget.TextView r1 = r5.f55162b
                int r1 = r1.getMaxLines()
                r5.f55170k = r1
            Lb0:
                android.widget.TextView r1 = r5.f55162b
                com.google.android.material.tabs.TabLayout r2 = r5.l
                int r3 = r2.f55119j
                r1.setTextAppearance(r3)
                boolean r1 = r5.isSelected()
                if (r1 == 0) goto Lca
                int r1 = r2.l
                r3 = -1
                if (r1 == r3) goto Lca
                android.widget.TextView r3 = r5.f55162b
                r3.setTextAppearance(r1)
                goto Ld1
            Lca:
                android.widget.TextView r1 = r5.f55162b
                int r3 = r2.f55121k
                r1.setTextAppearance(r3)
            Ld1:
                android.content.res.ColorStateList r1 = r2.f55135x
                if (r1 == 0) goto Lda
                android.widget.TextView r2 = r5.f55162b
                r2.setTextColor(r1)
            Lda:
                android.widget.TextView r1 = r5.f55162b
                android.widget.ImageView r2 = r5.f55163c
                r3 = 1
                r5.g(r1, r2, r3)
                r5.b()
                android.widget.ImageView r1 = r5.f55163c
                if (r1 != 0) goto Lea
                goto Lf2
            Lea:
                com.google.android.material.tabs.b r2 = new com.google.android.material.tabs.b
                r2.<init>(r5, r1)
                r1.addOnLayoutChangeListener(r2)
            Lf2:
                android.widget.TextView r1 = r5.f55162b
                if (r1 != 0) goto Lf7
                goto L10d
            Lf7:
                com.google.android.material.tabs.b r2 = new com.google.android.material.tabs.b
                r2.<init>(r5, r1)
                r1.addOnLayoutChangeListener(r2)
                goto L10d
            L100:
                android.widget.TextView r1 = r5.f55167g
                if (r1 != 0) goto L108
                android.widget.ImageView r3 = r5.f55168h
                if (r3 == 0) goto L10d
            L108:
                android.widget.ImageView r3 = r5.f55168h
                r5.g(r1, r3, r2)
            L10d:
                if (r0 == 0) goto L11c
                java.lang.CharSequence r1 = r0.f55152c
                boolean r1 = android.text.TextUtils.isEmpty(r1)
                if (r1 != 0) goto L11c
                java.lang.CharSequence r0 = r0.f55152c
                r5.setContentDescription(r0)
            L11c:
                return
        }

        public final void g(android.widget.TextView r9, android.widget.ImageView r10, boolean r11) {
                r8 = this;
                com.google.android.material.tabs.TabLayout$g r0 = r8.f55161a
                r1 = 0
                if (r0 == 0) goto Le
                android.graphics.drawable.Drawable r0 = r0.f55150a
                if (r0 == 0) goto Le
                android.graphics.drawable.Drawable r0 = r0.mutate()
                goto Lf
            Le:
                r0 = r1
            Lf:
                com.google.android.material.tabs.TabLayout r2 = r8.l
                if (r0 == 0) goto L1f
                android.content.res.ColorStateList r3 = r2.f55137y
                r0.setTintList(r3)
                android.graphics.PorterDuff$Mode r3 = r2.f55097Q
                if (r3 == 0) goto L1f
                r0.setTintMode(r3)
            L1f:
                com.google.android.material.tabs.TabLayout$g r3 = r8.f55161a
                if (r3 == 0) goto L26
                java.lang.CharSequence r3 = r3.f55151b
                goto L27
            L26:
                r3 = r1
            L27:
                r4 = 8
                r5 = 0
                if (r10 == 0) goto L3e
                if (r0 == 0) goto L38
                r10.setImageDrawable(r0)
                r10.setVisibility(r5)
                r8.setVisibility(r5)
                goto L3e
            L38:
                r10.setVisibility(r4)
                r10.setImageDrawable(r1)
            L3e:
                boolean r0 = android.text.TextUtils.isEmpty(r3)
                if (r9 == 0) goto L64
                if (r0 != 0) goto L4d
                com.google.android.material.tabs.TabLayout$g r6 = r8.f55161a
                r6.getClass()
                r6 = 1
                goto L4e
            L4d:
                r6 = r5
            L4e:
                if (r0 != 0) goto L52
                r7 = r3
                goto L53
            L52:
                r7 = r1
            L53:
                r9.setText(r7)
                if (r6 == 0) goto L5a
                r7 = r5
                goto L5b
            L5a:
                r7 = r4
            L5b:
                r9.setVisibility(r7)
                if (r0 != 0) goto L65
                r8.setVisibility(r5)
                goto L65
            L64:
                r6 = r5
            L65:
                if (r11 == 0) goto La7
                if (r10 == 0) goto La7
                android.view.ViewGroup$LayoutParams r9 = r10.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r9 = (android.view.ViewGroup.MarginLayoutParams) r9
                if (r6 == 0) goto L81
                int r11 = r10.getVisibility()
                if (r11 != 0) goto L81
                android.content.Context r11 = r8.getContext()
                float r11 = p365rf.A.c(r11, r4)
                int r11 = (int) r11
                goto L82
            L81:
                r11 = r5
            L82:
                boolean r2 = r2.f55118i0
                if (r2 == 0) goto L98
                int r2 = r9.getMarginEnd()
                if (r11 == r2) goto La7
                r9.setMarginEnd(r11)
                r9.bottomMargin = r5
                r10.setLayoutParams(r9)
                r10.requestLayout()
                goto La7
            L98:
                int r2 = r9.bottomMargin
                if (r11 == r2) goto La7
                r9.bottomMargin = r11
                r9.setMarginEnd(r5)
                r10.setLayoutParams(r9)
                r10.requestLayout()
            La7:
                com.google.android.material.tabs.TabLayout$g r9 = r8.f55161a
                if (r9 == 0) goto Lad
                java.lang.CharSequence r1 = r9.f55152c
            Lad:
                if (r0 != 0) goto Lb0
                goto Lb1
            Lb0:
                r3 = r1
            Lb1:
                p330q.b0.a(r8, r3)
                return
        }

        public int getContentHeight() {
                r8 = this;
                android.widget.TextView r0 = r8.f55162b
                android.widget.ImageView r1 = r8.f55163c
                android.view.View r8 = r8.f55166f
                r2 = 3
                android.view.View[] r3 = new android.view.View[r2]
                r4 = 0
                r3[r4] = r0
                r0 = 1
                r3[r0] = r1
                r1 = 2
                r3[r1] = r8
                r8 = r4
                r1 = r8
                r5 = r1
            L15:
                if (r4 >= r2) goto L42
                r6 = r3[r4]
                if (r6 == 0) goto L40
                int r7 = r6.getVisibility()
                if (r7 != 0) goto L40
                if (r5 == 0) goto L2c
                int r7 = r6.getTop()
                int r1 = java.lang.Math.min(r1, r7)
                goto L30
            L2c:
                int r1 = r6.getTop()
            L30:
                if (r5 == 0) goto L3b
                int r5 = r6.getBottom()
                int r8 = java.lang.Math.max(r8, r5)
                goto L3f
            L3b:
                int r8 = r6.getBottom()
            L3f:
                r5 = r0
            L40:
                int r4 = r4 + r0
                goto L15
            L42:
                int r8 = r8 - r1
                return r8
        }

        public int getContentWidth() {
                r8 = this;
                android.widget.TextView r0 = r8.f55162b
                android.widget.ImageView r1 = r8.f55163c
                android.view.View r8 = r8.f55166f
                r2 = 3
                android.view.View[] r3 = new android.view.View[r2]
                r4 = 0
                r3[r4] = r0
                r0 = 1
                r3[r0] = r1
                r1 = 2
                r3[r1] = r8
                r8 = r4
                r1 = r8
                r5 = r1
            L15:
                if (r4 >= r2) goto L42
                r6 = r3[r4]
                if (r6 == 0) goto L40
                int r7 = r6.getVisibility()
                if (r7 != 0) goto L40
                if (r5 == 0) goto L2c
                int r7 = r6.getLeft()
                int r1 = java.lang.Math.min(r1, r7)
                goto L30
            L2c:
                int r1 = r6.getLeft()
            L30:
                if (r5 == 0) goto L3b
                int r5 = r6.getRight()
                int r8 = java.lang.Math.max(r8, r5)
                goto L3f
            L3b:
                int r8 = r6.getRight()
            L3f:
                r5 = r0
            L40:
                int r4 = r4 + r0
                goto L15
            L42:
                int r8 = r8 - r1
                return r8
        }

        public com.google.android.material.tabs.TabLayout.g getTab() {
                r0 = this;
                com.google.android.material.tabs.TabLayout$g r0 = r0.f55161a
                return r0
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r8) {
                r7 = this;
                super.onInitializeAccessibilityNodeInfo(r8)
                Ze.a r0 = r7.f55165e
                if (r0 == 0) goto L16
                boolean r0 = r0.isVisible()
                if (r0 == 0) goto L16
                Ze.a r0 = r7.f55165e
                java.lang.CharSequence r0 = r0.c()
                r8.setContentDescription(r0)
            L16:
                com.google.android.material.tabs.TabLayout$g r0 = r7.f55161a
                int r3 = r0.f55153d
                boolean r6 = r7.isSelected()
                r2 = 1
                r4 = 1
                r1 = 0
                r5 = 0
                y2.j$e r0 = y2.j.e.a(r1, r2, r3, r4, r5, r6)
                android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo r0 = r0.f84819a
                r8.setCollectionItemInfo(r0)
                boolean r0 = r7.isSelected()
                if (r0 == 0) goto L3e
                r0 = 0
                r8.setClickable(r0)
                y2.j$a r0 = y2.j.a.f84803g
                java.lang.Object r0 = r0.f84814a
                android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r0
                r8.removeAction(r0)
            L3e:
                android.content.res.Resources r7 = r7.getResources()
                r0 = 2132018624(0x7f1405c0, float:1.967556E38)
                java.lang.String r7 = r7.getString(r0)
                android.os.Bundle r8 = r8.getExtras()
                java.lang.String r0 = "AccessibilityNodeInfo.roleDescription"
                r8.putCharSequence(r0, r7)
                return
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int r8, int r9) {
                r7 = this;
                int r0 = android.view.View.MeasureSpec.getSize(r8)
                int r1 = android.view.View.MeasureSpec.getMode(r8)
                com.google.android.material.tabs.TabLayout r2 = r7.l
                int r3 = r2.getTabMaxWidth()
                if (r3 <= 0) goto L1c
                if (r1 == 0) goto L14
                if (r0 <= r3) goto L1c
            L14:
                int r8 = r2.f55101W
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r0)
            L1c:
                super.onMeasure(r8, r9)
                android.widget.TextView r0 = r7.f55162b
                if (r0 == 0) goto L9b
                float r0 = r2.f55098T
                int r1 = r7.f55170k
                android.widget.ImageView r3 = r7.f55163c
                r4 = 1
                if (r3 == 0) goto L34
                int r3 = r3.getVisibility()
                if (r3 != 0) goto L34
                r1 = r4
                goto L40
            L34:
                android.widget.TextView r3 = r7.f55162b
                if (r3 == 0) goto L40
                int r3 = r3.getLineCount()
                if (r3 <= r4) goto L40
                float r0 = r2.f55099U
            L40:
                android.widget.TextView r3 = r7.f55162b
                float r3 = r3.getTextSize()
                android.widget.TextView r5 = r7.f55162b
                int r5 = r5.getLineCount()
                android.widget.TextView r6 = r7.f55162b
                int r6 = r6.getMaxLines()
                int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r3 != 0) goto L5a
                if (r6 < 0) goto L9b
                if (r1 == r6) goto L9b
            L5a:
                int r2 = r2.f55117h0
                r6 = 0
                if (r2 != r4) goto L8e
                if (r3 <= 0) goto L8e
                if (r5 != r4) goto L8e
                android.widget.TextView r2 = r7.f55162b
                android.text.Layout r2 = r2.getLayout()
                if (r2 == 0) goto L8d
                float r3 = r2.getLineWidth(r6)
                android.text.TextPaint r2 = r2.getPaint()
                float r2 = r2.getTextSize()
                float r2 = r0 / r2
                float r2 = r2 * r3
                int r3 = r7.getMeasuredWidth()
                int r4 = r7.getPaddingLeft()
                int r3 = r3 - r4
                int r4 = r7.getPaddingRight()
                int r3 = r3 - r4
                float r3 = (float) r3
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 <= 0) goto L8e
            L8d:
                return
            L8e:
                android.widget.TextView r2 = r7.f55162b
                r2.setTextSize(r6, r0)
                android.widget.TextView r0 = r7.f55162b
                r0.setMaxLines(r1)
                super.onMeasure(r8, r9)
            L9b:
                return
        }

        @Override // android.view.View
        public final boolean performClick() {
                r2 = this;
                boolean r0 = super.performClick()
                com.google.android.material.tabs.TabLayout$g r1 = r2.f55161a
                if (r1 == 0) goto L21
                if (r0 != 0) goto Le
                r0 = 0
                r2.playSoundEffect(r0)
            Le:
                com.google.android.material.tabs.TabLayout$g r2 = r2.f55161a
                com.google.android.material.tabs.TabLayout r0 = r2.f55155f
                if (r0 == 0) goto L19
                r1 = 1
                r0.l(r2, r1)
                return r1
            L19:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Tab not attached to a TabLayout"
                r2.<init>(r0)
                throw r2
            L21:
                return r0
        }

        @Override // android.view.View
        public void setSelected(boolean r2) {
                r1 = this;
                r1.isSelected()
                super.setSelected(r2)
                android.widget.TextView r0 = r1.f55162b
                if (r0 == 0) goto Ld
                r0.setSelected(r2)
            Ld:
                android.widget.ImageView r0 = r1.f55163c
                if (r0 == 0) goto L14
                r0.setSelected(r2)
            L14:
                android.view.View r1 = r1.f55166f
                if (r1 == 0) goto L1b
                r1.setSelected(r2)
            L1b:
                return
        }

        public void setTab(com.google.android.material.tabs.TabLayout.g r2) {
                r1 = this;
                com.google.android.material.tabs.TabLayout$g r0 = r1.f55161a
                if (r2 == r0) goto L9
                r1.f55161a = r2
                r1.d()
            L9:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j implements com.google.android.material.tabs.TabLayout.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.viewpager.widget.ViewPager f55171a;

        public j(androidx.viewpager.widget.ViewPager r1) {
                r0 = this;
                r0.<init>()
                r0.f55171a = r1
                return
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void a(com.google.android.material.tabs.TabLayout.g r1) {
                r0 = this;
                int r1 = r1.f55153d
                androidx.viewpager.widget.ViewPager r0 = r0.f55171a
                r0.setCurrentItem(r1)
                return
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void b(com.google.android.material.tabs.TabLayout.g r1) {
                r0 = this;
                return
        }
    }

    static {
            w2.d r0 = new w2.d
            r1 = 16
            r0.<init>(r1)
            com.google.android.material.tabs.TabLayout.f55092B0 = r0
            return
    }

    public TabLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public TabLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969974(0x7f040576, float:1.7548645E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public TabLayout(android.content.Context r13, android.util.AttributeSet r14, int r15) {
            r12 = this;
            r0 = 2132083925(0x7f1504d5, float:1.9808006E38)
            android.content.Context r13 = If.a.a(r13, r14, r15, r0)
            r12.<init>(r13, r14, r15)
            r13 = -1
            r12.f55102a = r13
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r12.f55104b = r0
            r12.l = r13
            r0 = 0
            r12.f55096M = r0
            r1 = 2147483647(0x7fffffff, float:NaN)
            r12.f55101W = r1
            r12.f55122k0 = r13
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r12.f55128q0 = r1
            w2.c r1 = new w2.c
            r2 = 12
            r1.<init>(r2)
            r12.f55093A0 = r1
            android.content.Context r3 = r12.getContext()
            r12.setHorizontalScrollBarEnabled(r0)
            com.google.android.material.tabs.TabLayout$f r1 = new com.google.android.material.tabs.TabLayout$f
            r1.<init>(r12, r3)
            r12.f55108d = r1
            android.widget.FrameLayout$LayoutParams r4 = new android.widget.FrameLayout$LayoutParams
            r5 = -2
            r4.<init>(r5, r13)
            super.addView(r1, r0, r4)
            int[] r5 = We.a.f25027W
            r9 = 24
            int[] r8 = new int[]{r9}
            r7 = 2132083925(0x7f1504d5, float:1.9808006E38)
            r4 = r14
            r6 = r15
            android.content.res.TypedArray r14 = p365rf.x.d(r3, r4, r5, r6, r7, r8)
            android.graphics.drawable.Drawable r15 = r12.getBackground()
            android.content.res.ColorStateList r15 = p284nf.a.a(r15)
            if (r15 == 0) goto L79
            Bf.g r4 = new Bf.g
            r4.<init>()
            r4.m(r15)
            r4.k(r3)
            java.util.WeakHashMap<android.view.View, x2.Q> r15 = p468x2.E.f82782a
            float r15 = x2.E.d.d(r12)
            r4.l(r15)
            r12.setBackground(r4)
        L79:
            r15 = 5
            android.graphics.drawable.Drawable r15 = p480xf.c.d(r3, r14, r15)
            r12.setSelectedTabIndicator(r15)
            r15 = 8
            int r15 = r14.getColor(r15, r0)
            r12.setSelectedTabIndicatorColor(r15)
            r15 = 11
            int r15 = r14.getDimensionPixelSize(r15, r13)
            r1.b(r15)
            r15 = 10
            int r15 = r14.getInt(r15, r0)
            r12.setSelectedTabIndicatorGravity(r15)
            r15 = 7
            int r15 = r14.getInt(r15, r0)
            r12.setTabIndicatorAnimationMode(r15)
            r15 = 9
            r1 = 1
            boolean r15 = r14.getBoolean(r15, r1)
            r12.setTabIndicatorFullWidth(r15)
            r15 = 16
            int r15 = r14.getDimensionPixelSize(r15, r0)
            r12.f55116h = r15
            r12.f55114g = r15
            r12.f55112f = r15
            r12.f55110e = r15
            r4 = 19
            int r4 = r14.getDimensionPixelSize(r4, r15)
            r12.f55110e = r4
            r4 = 20
            int r4 = r14.getDimensionPixelSize(r4, r15)
            r12.f55112f = r4
            r4 = 18
            int r4 = r14.getDimensionPixelSize(r4, r15)
            r12.f55114g = r4
            r4 = 17
            int r15 = r14.getDimensionPixelSize(r4, r15)
            r12.f55116h = r15
            r15 = 2130969323(0x7f0402eb, float:1.7547325E38)
            boolean r15 = p480xf.b.b(r15, r3, r0)
            if (r15 == 0) goto Leb
            r15 = 2130970022(0x7f0405a6, float:1.7548742E38)
            r12.f55119j = r15
            goto Lf0
        Leb:
            r15 = 2130969991(0x7f040587, float:1.754868E38)
            r12.f55119j = r15
        Lf0:
            r15 = 2132083511(0x7f150337, float:1.9807166E38)
            int r15 = r14.getResourceId(r9, r15)
            r12.f55121k = r15
            int[] r4 = p191j.a.f59966y
            android.content.res.TypedArray r5 = r3.obtainStyledAttributes(r15, r4)
            int r6 = r5.getDimensionPixelSize(r0, r0)     // Catch: java.lang.Throwable -> L21c
            float r6 = (float) r6     // Catch: java.lang.Throwable -> L21c
            r12.f55098T = r6     // Catch: java.lang.Throwable -> L21c
            r7 = 3
            android.content.res.ColorStateList r8 = p480xf.c.a(r3, r5, r7)     // Catch: java.lang.Throwable -> L21c
            r12.f55135x = r8     // Catch: java.lang.Throwable -> L21c
            r5.recycle()
            r5 = 22
            boolean r8 = r14.hasValue(r5)
            if (r8 == 0) goto L11e
            int r15 = r14.getResourceId(r5, r15)
            r12.l = r15
        L11e:
            int r15 = r12.l
            int[] r5 = android.widget.HorizontalScrollView.EMPTY_STATE_SET
            int[] r8 = android.widget.HorizontalScrollView.SELECTED_STATE_SET
            r9 = 2
            if (r15 == r13) goto L169
            android.content.res.TypedArray r15 = r3.obtainStyledAttributes(r15, r4)
            int r4 = (int) r6
            r15.getDimensionPixelSize(r0, r4)     // Catch: java.lang.Throwable -> L15e
            android.content.res.ColorStateList r4 = p480xf.c.a(r3, r15, r7)     // Catch: java.lang.Throwable -> L15e
            if (r4 == 0) goto L161
            android.content.res.ColorStateList r6 = r12.f55135x     // Catch: java.lang.Throwable -> L15e
            int r6 = r6.getDefaultColor()     // Catch: java.lang.Throwable -> L15e
            r10 = 16842913(0x10100a1, float:2.369401E-38)
            int[] r10 = new int[]{r10}     // Catch: java.lang.Throwable -> L15e
            int r11 = r4.getDefaultColor()     // Catch: java.lang.Throwable -> L15e
            int r4 = r4.getColorForState(r10, r11)     // Catch: java.lang.Throwable -> L15e
            int[][] r10 = new int[r9][]     // Catch: java.lang.Throwable -> L15e
            int[] r11 = new int[r9]     // Catch: java.lang.Throwable -> L15e
            r10[r0] = r8     // Catch: java.lang.Throwable -> L15e
            r11[r0] = r4     // Catch: java.lang.Throwable -> L15e
            r10[r1] = r5     // Catch: java.lang.Throwable -> L15e
            r11[r1] = r6     // Catch: java.lang.Throwable -> L15e
            android.content.res.ColorStateList r4 = new android.content.res.ColorStateList     // Catch: java.lang.Throwable -> L15e
            r4.<init>(r10, r11)     // Catch: java.lang.Throwable -> L15e
            r12.f55135x = r4     // Catch: java.lang.Throwable -> L15e
            goto L161
        L15e:
            r0 = move-exception
            r12 = r0
            goto L165
        L161:
            r15.recycle()
            goto L169
        L165:
            r15.recycle()
            throw r12
        L169:
            r15 = 25
            boolean r4 = r14.hasValue(r15)
            if (r4 == 0) goto L177
            android.content.res.ColorStateList r15 = p480xf.c.a(r3, r14, r15)
            r12.f55135x = r15
        L177:
            r15 = 23
            boolean r4 = r14.hasValue(r15)
            if (r4 == 0) goto L198
            int r15 = r14.getColor(r15, r0)
            android.content.res.ColorStateList r4 = r12.f55135x
            int r4 = r4.getDefaultColor()
            int[][] r5 = new int[][]{r8, r5}
            int[] r15 = new int[]{r15, r4}
            android.content.res.ColorStateList r4 = new android.content.res.ColorStateList
            r4.<init>(r5, r15)
            r12.f55135x = r4
        L198:
            android.content.res.ColorStateList r15 = p480xf.c.a(r3, r14, r7)
            r12.f55137y = r15
            r15 = 4
            int r15 = r14.getInt(r15, r13)
            r4 = 0
            android.graphics.PorterDuff$Mode r15 = p365rf.A.e(r15, r4)
            r12.f55097Q = r15
            r15 = 21
            android.content.res.ColorStateList r15 = p480xf.c.a(r3, r14, r15)
            r12.f55094H = r15
            r15 = 6
            r4 = 300(0x12c, float:4.2E-43)
            int r15 = r14.getInt(r15, r4)
            r12.f55113f0 = r15
            o3.b r15 = Xe.b.f26356b
            r4 = 2130969620(0x7f040414, float:1.7547927E38)
            android.animation.TimeInterpolator r15 = p404tf.k.d(r3, r4, r15)
            r12.f55126o0 = r15
            r15 = 14
            int r15 = r14.getDimensionPixelSize(r15, r13)
            r12.f55103a0 = r15
            r15 = 13
            int r13 = r14.getDimensionPixelSize(r15, r13)
            r12.f55105b0 = r13
            int r13 = r14.getResourceId(r0, r0)
            r12.f55100V = r13
            int r13 = r14.getDimensionPixelSize(r1, r0)
            r12.f55109d0 = r13
            r13 = 15
            int r13 = r14.getInt(r13, r1)
            r12.f55117h0 = r13
            int r13 = r14.getInt(r9, r0)
            r12.f55111e0 = r13
            boolean r13 = r14.getBoolean(r2, r0)
            r12.f55118i0 = r13
            r13 = 26
            boolean r13 = r14.getBoolean(r13, r0)
            r12.f55124m0 = r13
            r14.recycle()
            android.content.res.Resources r13 = r12.getResources()
            r14 = 2131165463(0x7f070117, float:1.7945144E38)
            int r14 = r13.getDimensionPixelSize(r14)
            float r14 = (float) r14
            r12.f55099U = r14
            r14 = 2131165461(0x7f070115, float:1.794514E38)
            int r13 = r13.getDimensionPixelSize(r14)
            r12.f55107c0 = r13
            r12.e()
            return
        L21c:
            r0 = move-exception
            r12 = r0
            r5.recycle()
            throw r12
    }

    private int getDefaultHeight() {
            r5 = this;
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$g> r0 = r5.f55104b
            int r1 = r0.size()
            r2 = 0
        L7:
            if (r2 >= r1) goto L27
            java.lang.Object r3 = r0.get(r2)
            com.google.android.material.tabs.TabLayout$g r3 = (com.google.android.material.tabs.TabLayout.g) r3
            if (r3 == 0) goto L24
            android.graphics.drawable.Drawable r4 = r3.f55150a
            if (r4 == 0) goto L24
            java.lang.CharSequence r3 = r3.f55151b
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L24
            boolean r5 = r5.f55118i0
            if (r5 != 0) goto L27
            r5 = 72
            return r5
        L24:
            int r2 = r2 + 1
            goto L7
        L27:
            r5 = 48
            return r5
    }

    private int getTabMinWidth() {
            r2 = this;
            r0 = -1
            int r1 = r2.f55103a0
            if (r1 == r0) goto L6
            return r1
        L6:
            int r0 = r2.f55117h0
            if (r0 == 0) goto L10
            r1 = 2
            if (r0 != r1) goto Le
            goto L10
        Le:
            r2 = 0
            return r2
        L10:
            int r2 = r2.f55107c0
            return r2
    }

    private int getTabScrollRange() {
            r2 = this;
            com.google.android.material.tabs.TabLayout$f r0 = r2.f55108d
            int r0 = r0.getWidth()
            int r1 = r2.getWidth()
            int r0 = r0 - r1
            int r1 = r2.getPaddingLeft()
            int r0 = r0 - r1
            int r2 = r2.getPaddingRight()
            int r0 = r0 - r2
            r2 = 0
            int r2 = java.lang.Math.max(r2, r0)
            return r2
    }

    private void setSelectedTabView(int r7) {
            r6 = this;
            com.google.android.material.tabs.TabLayout$f r6 = r6.f55108d
            int r0 = r6.getChildCount()
            if (r7 >= r0) goto L4c
            r1 = 0
            r2 = r1
        La:
            if (r2 >= r0) goto L4c
            android.view.View r3 = r6.getChildAt(r2)
            r4 = 1
            if (r2 != r7) goto L19
            boolean r5 = r3.isSelected()
            if (r5 == 0) goto L21
        L19:
            if (r2 == r7) goto L3a
            boolean r5 = r3.isSelected()
            if (r5 == 0) goto L3a
        L21:
            if (r2 != r7) goto L25
            r5 = r4
            goto L26
        L25:
            r5 = r1
        L26:
            r3.setSelected(r5)
            if (r2 != r7) goto L2c
            goto L2d
        L2c:
            r4 = r1
        L2d:
            r3.setActivated(r4)
            boolean r4 = r3 instanceof com.google.android.material.tabs.TabLayout.i
            if (r4 == 0) goto L49
            com.google.android.material.tabs.TabLayout$i r3 = (com.google.android.material.tabs.TabLayout.i) r3
            r3.f()
            goto L49
        L3a:
            if (r2 != r7) goto L3e
            r5 = r4
            goto L3f
        L3e:
            r5 = r1
        L3f:
            r3.setSelected(r5)
            if (r2 != r7) goto L45
            goto L46
        L45:
            r4 = r1
        L46:
            r3.setActivated(r4)
        L49:
            int r2 = r2 + 1
            goto La
        L4c:
            return
    }

    @java.lang.Deprecated
    public final void a(com.google.android.material.tabs.TabLayout.c r2) {
            r1 = this;
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$c> r1 = r1.f55128q0
            boolean r0 = r1.contains(r2)
            if (r0 != 0) goto Lb
            r1.add(r2)
        Lb:
            return
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(android.view.View r1) {
            r0 = this;
            r0.c(r1)
            return
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(android.view.View r1, int r2) {
            r0 = this;
            r0.c(r1)
            return
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(android.view.View r1, int r2, android.view.ViewGroup.LayoutParams r3) {
            r0 = this;
            r0.c(r1)
            return
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(android.view.View r1, android.view.ViewGroup.LayoutParams r2) {
            r0 = this;
            r0.c(r1)
            return
    }

    public final void b(com.google.android.material.tabs.TabLayout.g r9, boolean r10) {
            r8 = this;
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$g> r0 = r8.f55104b
            int r1 = r0.size()
            com.google.android.material.tabs.TabLayout r2 = r9.f55155f
            if (r2 != r8) goto L70
            r9.f55153d = r1
            r0.add(r1, r9)
            int r2 = r0.size()
            r3 = 1
            int r1 = r1 + r3
            r4 = -1
            r5 = r4
        L17:
            if (r1 >= r2) goto L31
            java.lang.Object r6 = r0.get(r1)
            com.google.android.material.tabs.TabLayout$g r6 = (com.google.android.material.tabs.TabLayout.g) r6
            int r6 = r6.f55153d
            int r7 = r8.f55102a
            if (r6 != r7) goto L26
            r5 = r1
        L26:
            java.lang.Object r6 = r0.get(r1)
            com.google.android.material.tabs.TabLayout$g r6 = (com.google.android.material.tabs.TabLayout.g) r6
            r6.f55153d = r1
            int r1 = r1 + 1
            goto L17
        L31:
            r8.f55102a = r5
            com.google.android.material.tabs.TabLayout$i r0 = r9.f55156g
            r1 = 0
            r0.setSelected(r1)
            r0.setActivated(r1)
            int r2 = r9.f55153d
            android.widget.LinearLayout$LayoutParams r5 = new android.widget.LinearLayout$LayoutParams
            r6 = -2
            r5.<init>(r6, r4)
            int r4 = r8.f55117h0
            if (r4 != r3) goto L53
            int r4 = r8.f55111e0
            if (r4 != 0) goto L53
            r5.width = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r5.weight = r1
            goto L58
        L53:
            r5.width = r6
            r1 = 0
            r5.weight = r1
        L58:
            com.google.android.material.tabs.TabLayout$f r8 = r8.f55108d
            r8.addView(r0, r2, r5)
            if (r10 == 0) goto L6f
            com.google.android.material.tabs.TabLayout r8 = r9.f55155f
            if (r8 == 0) goto L67
            r8.l(r9, r3)
            return
        L67:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Tab not attached to a TabLayout"
            r8.<init>(r9)
            throw r8
        L6f:
            return
        L70:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Tab belongs to a different TabLayout."
            r8.<init>(r9)
            throw r8
    }

    public final void c(android.view.View r6) {
            r5 = this;
            boolean r0 = r6 instanceof Ff.c
            if (r0 == 0) goto L57
            Ff.c r6 = (Ff.c) r6
            com.google.android.material.tabs.TabLayout$g r0 = r5.i()
            java.lang.CharSequence r1 = r6.f4403a
            if (r1 == 0) goto L11
            r0.b(r1)
        L11:
            android.graphics.drawable.Drawable r1 = r6.f4404b
            if (r1 == 0) goto L18
            r0.a(r1)
        L18:
            int r1 = r6.f4405c
            if (r1 == 0) goto L36
            com.google.android.material.tabs.TabLayout$i r2 = r0.f55156g
            android.content.Context r2 = r2.getContext()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            com.google.android.material.tabs.TabLayout$i r3 = r0.f55156g
            r4 = 0
            android.view.View r1 = r2.inflate(r1, r3, r4)
            r0.f55154e = r1
            com.google.android.material.tabs.TabLayout$i r1 = r0.f55156g
            if (r1 == 0) goto L36
            r1.d()
        L36:
            java.lang.CharSequence r1 = r6.getContentDescription()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L4d
            java.lang.CharSequence r6 = r6.getContentDescription()
            r0.f55152c = r6
            com.google.android.material.tabs.TabLayout$i r6 = r0.f55156g
            if (r6 == 0) goto L4d
            r6.d()
        L4d:
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$g> r6 = r5.f55104b
            boolean r6 = r6.isEmpty()
            r5.b(r0, r6)
            return
        L57:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Only TabItem instances can be added to TabLayout"
            r5.<init>(r6)
            throw r5
    }

    public final void d(int r9) {
            r8 = this;
            r0 = 1
            r1 = -1
            if (r9 != r1) goto L5
            return
        L5:
            android.os.IBinder r1 = r8.getWindowToken()
            if (r1 == 0) goto L60
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            boolean r1 = r8.isLaidOut()
            if (r1 == 0) goto L60
            com.google.android.material.tabs.TabLayout$f r1 = r8.f55108d
            int r2 = r1.getChildCount()
            r3 = 0
        L1a:
            if (r3 >= r2) goto L29
            android.view.View r4 = r1.getChildAt(r3)
            int r4 = r4.getWidth()
            if (r4 > 0) goto L27
            goto L60
        L27:
            int r3 = r3 + r0
            goto L1a
        L29:
            int r2 = r8.getScrollX()
            r3 = 0
            int r3 = r8.f(r3, r9)
            if (r2 == r3) goto L45
            r8.g()
            android.animation.ValueAnimator r4 = r8.f55130s0
            int[] r2 = new int[]{r2, r3}
            r4.setIntValues(r2)
            android.animation.ValueAnimator r2 = r8.f55130s0
            r2.start()
        L45:
            android.animation.ValueAnimator r2 = r1.f55145a
            if (r2 == 0) goto L5a
            boolean r2 = r2.isRunning()
            if (r2 == 0) goto L5a
            com.google.android.material.tabs.TabLayout r2 = r1.f55146b
            int r2 = r2.f55102a
            if (r2 == r9) goto L5a
            android.animation.ValueAnimator r2 = r1.f55145a
            r2.cancel()
        L5a:
            int r8 = r8.f55113f0
            r1.d(r9, r8, r0)
            return
        L60:
            r4 = 0
            r5 = 1
            r6 = 1
            r7 = 1
            r2 = r8
            r3 = r9
            r2.n(r3, r4, r5, r6, r7)
            return
    }

    public final void e() {
            r4 = this;
            int r0 = r4.f55117h0
            r1 = 2
            r2 = 0
            if (r0 == 0) goto Lb
            if (r0 != r1) goto L9
            goto Lb
        L9:
            r0 = r2
            goto L14
        Lb:
            int r0 = r4.f55109d0
            int r3 = r4.f55110e
            int r0 = r0 - r3
            int r0 = java.lang.Math.max(r2, r0)
        L14:
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            com.google.android.material.tabs.TabLayout$f r3 = r4.f55108d
            r3.setPaddingRelative(r0, r2, r2, r2)
            int r0 = r4.f55117h0
            r2 = 1
            if (r0 == 0) goto L29
            if (r0 == r2) goto L25
            if (r0 == r1) goto L25
            goto L3c
        L25:
            r3.setGravity(r2)
            goto L3c
        L29:
            int r0 = r4.f55111e0
            if (r0 == 0) goto L36
            if (r0 == r2) goto L32
            if (r0 == r1) goto L36
            goto L3c
        L32:
            r3.setGravity(r2)
            goto L3c
        L36:
            r0 = 8388611(0x800003, float:1.1754948E-38)
            r3.setGravity(r0)
        L3c:
            r4.p(r2)
            return
    }

    public final int f(float r6, int r7) {
            r5 = this;
            int r0 = r5.f55117h0
            r1 = 0
            r2 = 2
            if (r0 == 0) goto La
            if (r0 != r2) goto L9
            goto La
        L9:
            return r1
        La:
            com.google.android.material.tabs.TabLayout$f r0 = r5.f55108d
            android.view.View r3 = r0.getChildAt(r7)
            if (r3 != 0) goto L13
            return r1
        L13:
            int r7 = r7 + 1
            int r4 = r0.getChildCount()
            if (r7 >= r4) goto L20
            android.view.View r7 = r0.getChildAt(r7)
            goto L21
        L20:
            r7 = 0
        L21:
            int r0 = r3.getWidth()
            if (r7 == 0) goto L2b
            int r1 = r7.getWidth()
        L2b:
            int r7 = r3.getLeft()
            int r3 = r0 / 2
            int r3 = r3 + r7
            int r7 = r5.getWidth()
            int r7 = r7 / r2
            int r3 = r3 - r7
            int r0 = r0 + r1
            float r7 = (float) r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r7 = r7 * r0
            float r7 = r7 * r6
            int r6 = (int) r7
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            int r5 = r5.getLayoutDirection()
            if (r5 != 0) goto L49
            int r3 = r3 + r6
            return r3
        L49:
            int r3 = r3 - r6
            return r3
    }

    public final void g() {
            r3 = this;
            android.animation.ValueAnimator r0 = r3.f55130s0
            if (r0 != 0) goto L22
            android.animation.ValueAnimator r0 = new android.animation.ValueAnimator
            r0.<init>()
            r3.f55130s0 = r0
            android.animation.TimeInterpolator r1 = r3.f55126o0
            r0.setInterpolator(r1)
            android.animation.ValueAnimator r0 = r3.f55130s0
            int r1 = r3.f55113f0
            long r1 = (long) r1
            r0.setDuration(r1)
            android.animation.ValueAnimator r0 = r3.f55130s0
            com.google.android.material.tabs.TabLayout$a r1 = new com.google.android.material.tabs.TabLayout$a
            r1.<init>(r3)
            r0.addUpdateListener(r1)
        L22:
            return
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r1) {
            r0 = this;
            android.widget.FrameLayout$LayoutParams r0 = r0.generateDefaultLayoutParams()
            return r0
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final android.widget.FrameLayout.LayoutParams generateLayoutParams(android.util.AttributeSet r1) {
            r0 = this;
            android.widget.FrameLayout$LayoutParams r0 = r0.generateDefaultLayoutParams()
            return r0
    }

    public int getSelectedTabPosition() {
            r0 = this;
            com.google.android.material.tabs.TabLayout$g r0 = r0.f55106c
            if (r0 == 0) goto L7
            int r0 = r0.f55153d
            return r0
        L7:
            r0 = -1
            return r0
    }

    public int getTabCount() {
            r0 = this;
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$g> r0 = r0.f55104b
            int r0 = r0.size()
            return r0
    }

    public int getTabGravity() {
            r0 = this;
            int r0 = r0.f55111e0
            return r0
    }

    public android.content.res.ColorStateList getTabIconTint() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f55137y
            return r0
    }

    public int getTabIndicatorAnimationMode() {
            r0 = this;
            int r0 = r0.f55123l0
            return r0
    }

    public int getTabIndicatorGravity() {
            r0 = this;
            int r0 = r0.f55115g0
            return r0
    }

    public int getTabMaxWidth() {
            r0 = this;
            int r0 = r0.f55101W
            return r0
    }

    public int getTabMode() {
            r0 = this;
            int r0 = r0.f55117h0
            return r0
    }

    public android.content.res.ColorStateList getTabRippleColor() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f55094H
            return r0
    }

    public android.graphics.drawable.Drawable getTabSelectedIndicator() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f55095L
            return r0
    }

    public android.content.res.ColorStateList getTabTextColors() {
            r0 = this;
            android.content.res.ColorStateList r0 = r0.f55135x
            return r0
    }

    public final com.google.android.material.tabs.TabLayout.g h(int r2) {
            r1 = this;
            if (r2 < 0) goto L12
            int r0 = r1.getTabCount()
            if (r2 < r0) goto L9
            goto L12
        L9:
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$g> r1 = r1.f55104b
            java.lang.Object r1 = r1.get(r2)
            com.google.android.material.tabs.TabLayout$g r1 = (com.google.android.material.tabs.TabLayout.g) r1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final com.google.android.material.tabs.TabLayout.g i() {
            r3 = this;
            w2.d r0 = com.google.android.material.tabs.TabLayout.f55092B0
            java.lang.Object r0 = r0.a()
            com.google.android.material.tabs.TabLayout$g r0 = (com.google.android.material.tabs.TabLayout.g) r0
            if (r0 != 0) goto Lf
            com.google.android.material.tabs.TabLayout$g r0 = new com.google.android.material.tabs.TabLayout$g
            r0.<init>()
        Lf:
            r0.f55155f = r3
            w2.c r1 = r3.f55093A0
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r1.a()
            com.google.android.material.tabs.TabLayout$i r1 = (com.google.android.material.tabs.TabLayout.i) r1
            goto L1d
        L1c:
            r1 = 0
        L1d:
            if (r1 != 0) goto L28
            com.google.android.material.tabs.TabLayout$i r1 = new com.google.android.material.tabs.TabLayout$i
            android.content.Context r2 = r3.getContext()
            r1.<init>(r3, r2)
        L28:
            r1.setTab(r0)
            r2 = 1
            r1.setFocusable(r2)
            int r3 = r3.getTabMinWidth()
            r1.setMinimumWidth(r3)
            java.lang.CharSequence r3 = r0.f55152c
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L44
            java.lang.CharSequence r3 = r0.f55151b
            r1.setContentDescription(r3)
            goto L49
        L44:
            java.lang.CharSequence r3 = r0.f55152c
            r1.setContentDescription(r3)
        L49:
            r0.f55156g = r1
            return r0
    }

    public final void j() {
            r5 = this;
            r5.k()
            y5.a r0 = r5.f55132u0
            if (r0 == 0) goto L40
            int r0 = r0.c()
            r1 = 0
            r2 = r1
        Ld:
            if (r2 >= r0) goto L22
            com.google.android.material.tabs.TabLayout$g r3 = r5.i()
            y5.a r4 = r5.f55132u0
            java.lang.String r4 = r4.e(r2)
            r3.b(r4)
            r5.b(r3, r1)
            int r2 = r2 + 1
            goto Ld
        L22:
            androidx.viewpager.widget.ViewPager r1 = r5.f55131t0
            if (r1 == 0) goto L40
            if (r0 <= 0) goto L40
            int r0 = r1.getCurrentItem()
            int r1 = r5.getSelectedTabPosition()
            if (r0 == r1) goto L40
            int r1 = r5.getTabCount()
            if (r0 >= r1) goto L40
            com.google.android.material.tabs.TabLayout$g r0 = r5.h(r0)
            r1 = 1
            r5.l(r0, r1)
        L40:
            return
    }

    public final void k() {
            r4 = this;
            com.google.android.material.tabs.TabLayout$f r0 = r4.f55108d
            int r1 = r0.getChildCount()
            int r1 = r1 + (-1)
        L8:
            r2 = 0
            if (r1 < 0) goto L28
            android.view.View r3 = r0.getChildAt(r1)
            com.google.android.material.tabs.TabLayout$i r3 = (com.google.android.material.tabs.TabLayout.i) r3
            r0.removeViewAt(r1)
            if (r3 == 0) goto L22
            r3.setTab(r2)
            r2 = 0
            r3.setSelected(r2)
            w2.c r2 = r4.f55093A0
            r2.b(r3)
        L22:
            r4.requestLayout()
            int r1 = r1 + (-1)
            goto L8
        L28:
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$g> r0 = r4.f55104b
            java.util.Iterator r0 = r0.iterator()
        L2e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L52
            java.lang.Object r1 = r0.next()
            com.google.android.material.tabs.TabLayout$g r1 = (com.google.android.material.tabs.TabLayout.g) r1
            r0.remove()
            r1.f55155f = r2
            r1.f55156g = r2
            r1.f55150a = r2
            r1.f55151b = r2
            r1.f55152c = r2
            r3 = -1
            r1.f55153d = r3
            r1.f55154e = r2
            w2.d r3 = com.google.android.material.tabs.TabLayout.f55092B0
            r3.b(r1)
            goto L2e
        L52:
            r4.f55106c = r2
            return
    }

    public final void l(com.google.android.material.tabs.TabLayout.g r11, boolean r12) {
            r10 = this;
            com.google.android.material.tabs.TabLayout$g r0 = r10.f55106c
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$c> r1 = r10.f55128q0
            if (r0 != r11) goto L22
            if (r0 == 0) goto L7c
            int r12 = r1.size()
            int r12 = r12 + (-1)
        Le:
            if (r12 < 0) goto L1c
            java.lang.Object r0 = r1.get(r12)
            com.google.android.material.tabs.TabLayout$c r0 = (com.google.android.material.tabs.TabLayout.c) r0
            r0.b(r11)
            int r12 = r12 + (-1)
            goto Le
        L1c:
            int r11 = r11.f55153d
            r10.d(r11)
            return
        L22:
            r2 = -1
            if (r11 == 0) goto L29
            int r3 = r11.f55153d
            r5 = r3
            goto L2a
        L29:
            r5 = r2
        L2a:
            if (r12 == 0) goto L49
            if (r0 == 0) goto L35
            int r12 = r0.f55153d
            if (r12 != r2) goto L33
            goto L35
        L33:
            r4 = r10
            goto L40
        L35:
            if (r5 == r2) goto L33
            r6 = 0
            r7 = 1
            r8 = 1
            r9 = 1
            r4 = r10
            r4.n(r5, r6, r7, r8, r9)
            goto L43
        L40:
            r4.d(r5)
        L43:
            if (r5 == r2) goto L4a
            r4.setSelectedTabView(r5)
            goto L4a
        L49:
            r4 = r10
        L4a:
            r4.f55106c = r11
            if (r0 == 0) goto L66
            com.google.android.material.tabs.TabLayout r10 = r0.f55155f
            if (r10 == 0) goto L66
            int r10 = r1.size()
            int r10 = r10 + (-1)
        L58:
            if (r10 < 0) goto L66
            java.lang.Object r12 = r1.get(r10)
            com.google.android.material.tabs.TabLayout$c r12 = (com.google.android.material.tabs.TabLayout.c) r12
            r12.getClass()
            int r10 = r10 + (-1)
            goto L58
        L66:
            if (r11 == 0) goto L7c
            int r10 = r1.size()
            int r10 = r10 + (-1)
        L6e:
            if (r10 < 0) goto L7c
            java.lang.Object r12 = r1.get(r10)
            com.google.android.material.tabs.TabLayout$c r12 = (com.google.android.material.tabs.TabLayout.c) r12
            r12.a(r11)
            int r10 = r10 + (-1)
            goto L6e
        L7c:
            return
    }

    public final void m(p491y5.a r3, boolean r4) {
            r2 = this;
            y5.a r0 = r2.f55132u0
            if (r0 == 0) goto Ld
            com.google.android.material.tabs.TabLayout$e r1 = r2.f55133v0
            if (r1 == 0) goto Ld
            android.database.DataSetObservable r0 = r0.f84874a
            r0.unregisterObserver(r1)
        Ld:
            r2.f55132u0 = r3
            if (r4 == 0) goto L25
            if (r3 == 0) goto L25
            com.google.android.material.tabs.TabLayout$e r4 = r2.f55133v0
            if (r4 != 0) goto L1e
            com.google.android.material.tabs.TabLayout$e r4 = new com.google.android.material.tabs.TabLayout$e
            r4.<init>(r2)
            r2.f55133v0 = r4
        L1e:
            com.google.android.material.tabs.TabLayout$e r4 = r2.f55133v0
            android.database.DataSetObservable r3 = r3.f84874a
            r3.registerObserver(r4)
        L25:
            r2.j()
            return
    }

    public final void n(int r6, float r7, boolean r8, boolean r9, boolean r10) {
            r5 = this;
            r0 = 1
            float r1 = (float) r6
            float r1 = r1 + r7
            int r2 = java.lang.Math.round(r1)
            if (r2 < 0) goto L9e
            com.google.android.material.tabs.TabLayout$f r3 = r5.f55108d
            int r4 = r3.getChildCount()
            if (r2 < r4) goto L13
            goto L9e
        L13:
            if (r9 == 0) goto L39
            int r9 = java.lang.Math.round(r1)
            com.google.android.material.tabs.TabLayout r1 = r3.f55146b
            r1.f55102a = r9
            android.animation.ValueAnimator r9 = r3.f55145a
            if (r9 == 0) goto L2c
            boolean r9 = r9.isRunning()
            if (r9 == 0) goto L2c
            android.animation.ValueAnimator r9 = r3.f55145a
            r9.cancel()
        L2c:
            android.view.View r9 = r3.getChildAt(r6)
            int r1 = r6 + 1
            android.view.View r1 = r3.getChildAt(r1)
            r3.c(r9, r1, r7)
        L39:
            android.animation.ValueAnimator r9 = r5.f55130s0
            if (r9 == 0) goto L48
            boolean r9 = r9.isRunning()
            if (r9 == 0) goto L48
            android.animation.ValueAnimator r9 = r5.f55130s0
            r9.cancel()
        L48:
            int r7 = r5.f(r7, r6)
            int r9 = r5.getScrollX()
            int r1 = r5.getSelectedTabPosition()
            r3 = 0
            if (r6 >= r1) goto L59
            if (r7 >= r9) goto L67
        L59:
            int r1 = r5.getSelectedTabPosition()
            if (r6 <= r1) goto L61
            if (r7 <= r9) goto L67
        L61:
            int r1 = r5.getSelectedTabPosition()
            if (r6 != r1) goto L69
        L67:
            r1 = r0
            goto L6a
        L69:
            r1 = r3
        L6a:
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            int r4 = r5.getLayoutDirection()
            if (r4 != r0) goto L8b
            int r1 = r5.getSelectedTabPosition()
            if (r6 >= r1) goto L7a
            if (r7 <= r9) goto L88
        L7a:
            int r1 = r5.getSelectedTabPosition()
            if (r6 <= r1) goto L82
            if (r7 >= r9) goto L88
        L82:
            int r9 = r5.getSelectedTabPosition()
            if (r6 != r9) goto L8a
        L88:
            r1 = r0
            goto L8b
        L8a:
            r1 = r3
        L8b:
            if (r1 != 0) goto L93
            int r9 = r5.f55139z0
            if (r9 == r0) goto L93
            if (r10 == 0) goto L99
        L93:
            if (r6 >= 0) goto L96
            r7 = r3
        L96:
            r5.scrollTo(r7, r3)
        L99:
            if (r8 == 0) goto L9e
            r5.setSelectedTabView(r2)
        L9e:
            return
    }

    public final void o(androidx.viewpager.widget.ViewPager r9, boolean r10) {
            r8 = this;
            androidx.viewpager.widget.ViewPager r0 = r8.f55131t0
            if (r0 == 0) goto L1c
            com.google.android.material.tabs.TabLayout$h r1 = r8.f55134w0
            if (r1 == 0) goto Lf
            java.util.ArrayList r0 = r0.f33932w0
            if (r0 == 0) goto Lf
            r0.remove(r1)
        Lf:
            com.google.android.material.tabs.TabLayout$b r0 = r8.f55136x0
            if (r0 == 0) goto L1c
            androidx.viewpager.widget.ViewPager r1 = r8.f55131t0
            java.util.ArrayList r1 = r1.f33936y0
            if (r1 == 0) goto L1c
            r1.remove(r0)
        L1c:
            com.google.android.material.tabs.TabLayout$j r0 = r8.f55129r0
            r1 = 0
            if (r0 == 0) goto L28
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$c> r2 = r8.f55128q0
            r2.remove(r0)
            r8.f55129r0 = r1
        L28:
            r0 = 0
            if (r9 == 0) goto L81
            r8.f55131t0 = r9
            com.google.android.material.tabs.TabLayout$h r1 = r8.f55134w0
            if (r1 != 0) goto L38
            com.google.android.material.tabs.TabLayout$h r1 = new com.google.android.material.tabs.TabLayout$h
            r1.<init>(r8)
            r8.f55134w0 = r1
        L38:
            com.google.android.material.tabs.TabLayout$h r1 = r8.f55134w0
            r1.f55159c = r0
            r1.f55158b = r0
            r9.b(r1)
            com.google.android.material.tabs.TabLayout$j r0 = new com.google.android.material.tabs.TabLayout$j
            r0.<init>(r9)
            r8.f55129r0 = r0
            r8.a(r0)
            y5.a r0 = r9.getAdapter()
            r1 = 1
            if (r0 == 0) goto L55
            r8.m(r0, r1)
        L55:
            com.google.android.material.tabs.TabLayout$b r0 = r8.f55136x0
            if (r0 != 0) goto L60
            com.google.android.material.tabs.TabLayout$b r0 = new com.google.android.material.tabs.TabLayout$b
            r0.<init>(r8)
            r8.f55136x0 = r0
        L60:
            com.google.android.material.tabs.TabLayout$b r0 = r8.f55136x0
            r0.f55141a = r1
            java.util.ArrayList r1 = r9.f33936y0
            if (r1 != 0) goto L6f
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r9.f33936y0 = r1
        L6f:
            java.util.ArrayList r1 = r9.f33936y0
            r1.add(r0)
            int r3 = r9.getCurrentItem()
            r4 = 0
            r5 = 1
            r6 = 1
            r7 = 1
            r2 = r8
            r2.n(r3, r4, r5, r6, r7)
            goto L87
        L81:
            r2 = r8
            r2.f55131t0 = r1
            r2.m(r1, r0)
        L87:
            r2.f55138y0 = r10
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            N5.b0.l(r2)
            androidx.viewpager.widget.ViewPager r0 = r2.f55131t0
            if (r0 != 0) goto L18
            android.view.ViewParent r0 = r2.getParent()
            boolean r1 = r0 instanceof androidx.viewpager.widget.ViewPager
            if (r1 == 0) goto L18
            androidx.viewpager.widget.ViewPager r0 = (androidx.viewpager.widget.ViewPager) r0
            r1 = 1
            r2.o(r0, r1)
        L18:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            boolean r0 = r1.f55138y0
            if (r0 == 0) goto Le
            r0 = 0
            r1.setupWithViewPager(r0)
            r0 = 0
            r1.f55138y0 = r0
        Le:
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r8) {
            r7 = this;
            r0 = 0
        L1:
            com.google.android.material.tabs.TabLayout$f r1 = r7.f55108d
            int r2 = r1.getChildCount()
            if (r0 >= r2) goto L32
            android.view.View r1 = r1.getChildAt(r0)
            boolean r2 = r1 instanceof com.google.android.material.tabs.TabLayout.i
            if (r2 == 0) goto L2f
            com.google.android.material.tabs.TabLayout$i r1 = (com.google.android.material.tabs.TabLayout.i) r1
            android.graphics.drawable.Drawable r2 = r1.f55169j
            if (r2 == 0) goto L2f
            int r3 = r1.getLeft()
            int r4 = r1.getTop()
            int r5 = r1.getRight()
            int r6 = r1.getBottom()
            r2.setBounds(r3, r4, r5, r6)
            android.graphics.drawable.Drawable r1 = r1.f55169j
            r1.draw(r8)
        L2f:
            int r0 = r0 + 1
            goto L1
        L32:
            super.onDraw(r8)
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r2) {
            r1 = this;
            super.onInitializeAccessibilityNodeInfo(r2)
            int r1 = r1.getTabCount()
            r0 = 1
            y2.j$d r1 = y2.j.d.a(r0, r1, r0)
            android.view.accessibility.AccessibilityNodeInfo$CollectionInfo r1 = r1.f84818a
            r2.setCollectionInfo(r1)
            return
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r3) {
            r2 = this;
            int r0 = r2.getTabMode()
            if (r0 == 0) goto Ld
            int r0 = r2.getTabMode()
            r1 = 2
            if (r0 != r1) goto L15
        Ld:
            boolean r2 = super.onInterceptTouchEvent(r3)
            if (r2 == 0) goto L15
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r7, int r8) {
            r6 = this;
            android.content.Context r0 = r6.getContext()
            int r1 = r6.getDefaultHeight()
            float r0 = p365rf.A.c(r0, r1)
            int r0 = java.lang.Math.round(r0)
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 1
            if (r1 == r2) goto L2e
            if (r1 == 0) goto L1f
            goto L41
        L1f:
            int r8 = r6.getPaddingTop()
            int r8 = r8 + r0
            int r0 = r6.getPaddingBottom()
            int r0 = r0 + r8
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L41
        L2e:
            int r1 = r6.getChildCount()
            if (r1 != r5) goto L41
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            if (r1 < r0) goto L41
            android.view.View r1 = r6.getChildAt(r3)
            r1.setMinimumHeight(r0)
        L41:
            int r0 = android.view.View.MeasureSpec.getSize(r7)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            if (r1 == 0) goto L5f
            int r1 = r6.f55105b0
            if (r1 <= 0) goto L50
            goto L5d
        L50:
            float r0 = (float) r0
            android.content.Context r1 = r6.getContext()
            r2 = 56
            float r1 = p365rf.A.c(r1, r2)
            float r0 = r0 - r1
            int r1 = (int) r0
        L5d:
            r6.f55101W = r1
        L5f:
            super.onMeasure(r7, r8)
            int r7 = r6.getChildCount()
            if (r7 != r5) goto Laa
            android.view.View r7 = r6.getChildAt(r3)
            int r0 = r6.f55117h0
            if (r0 == 0) goto L82
            if (r0 == r5) goto L76
            r1 = 2
            if (r0 == r1) goto L82
            goto Laa
        L76:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 == r1) goto L81
            goto L8c
        L81:
            return
        L82:
            int r0 = r7.getMeasuredWidth()
            int r1 = r6.getMeasuredWidth()
            if (r0 >= r1) goto Laa
        L8c:
            int r0 = r6.getPaddingTop()
            int r1 = r6.getPaddingBottom()
            int r1 = r1 + r0
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            int r0 = r0.height
            int r8 = android.view.ViewGroup.getChildMeasureSpec(r8, r1, r0)
            int r6 = r6.getMeasuredWidth()
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r4)
            r7.measure(r6, r8)
        Laa:
            return
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(android.view.MotionEvent r3) {
            r2 = this;
            int r0 = r3.getActionMasked()
            r1 = 8
            if (r0 != r1) goto L18
            int r0 = r2.getTabMode()
            if (r0 == 0) goto L18
            int r0 = r2.getTabMode()
            r1 = 2
            if (r0 != r1) goto L16
            goto L18
        L16:
            r2 = 0
            return r2
        L18:
            boolean r2 = super.onTouchEvent(r3)
            return r2
    }

    public final void p(boolean r7) {
            r6 = this;
            r0 = 0
            r1 = r0
        L2:
            com.google.android.material.tabs.TabLayout$f r2 = r6.f55108d
            int r3 = r2.getChildCount()
            if (r1 >= r3) goto L39
            android.view.View r2 = r2.getChildAt(r1)
            int r3 = r6.getTabMinWidth()
            r2.setMinimumWidth(r3)
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r3 = (android.widget.LinearLayout.LayoutParams) r3
            int r4 = r6.f55117h0
            r5 = 1
            if (r4 != r5) goto L2b
            int r4 = r6.f55111e0
            if (r4 != 0) goto L2b
            r3.width = r0
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.weight = r4
            goto L31
        L2b:
            r4 = -2
            r3.width = r4
            r4 = 0
            r3.weight = r4
        L31:
            if (r7 == 0) goto L36
            r2.requestLayout()
        L36:
            int r1 = r1 + 1
            goto L2
        L39:
            return
    }

    @Override // android.view.View
    public void setElevation(float r1) {
            r0 = this;
            super.setElevation(r1)
            N5.b0.j(r0, r1)
            return
    }

    public void setInlineLabel(boolean r6) {
            r5 = this;
            boolean r0 = r5.f55118i0
            if (r0 == r6) goto L3f
            r5.f55118i0 = r6
            r6 = 0
            r0 = r6
        L8:
            com.google.android.material.tabs.TabLayout$f r1 = r5.f55108d
            int r2 = r1.getChildCount()
            if (r0 >= r2) goto L3c
            android.view.View r1 = r1.getChildAt(r0)
            boolean r2 = r1 instanceof com.google.android.material.tabs.TabLayout.i
            if (r2 == 0) goto L39
            com.google.android.material.tabs.TabLayout$i r1 = (com.google.android.material.tabs.TabLayout.i) r1
            com.google.android.material.tabs.TabLayout r2 = r1.l
            boolean r2 = r2.f55118i0
            r3 = 1
            r2 = r2 ^ r3
            r1.setOrientation(r2)
            android.widget.TextView r2 = r1.f55167g
            if (r2 != 0) goto L34
            android.widget.ImageView r4 = r1.f55168h
            if (r4 == 0) goto L2c
            goto L34
        L2c:
            android.widget.TextView r2 = r1.f55162b
            android.widget.ImageView r4 = r1.f55163c
            r1.g(r2, r4, r3)
            goto L39
        L34:
            android.widget.ImageView r3 = r1.f55168h
            r1.g(r2, r3, r6)
        L39:
            int r0 = r0 + 1
            goto L8
        L3c:
            r5.e()
        L3f:
            return
    }

    public void setInlineLabelResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            boolean r2 = r0.getBoolean(r2)
            r1.setInlineLabel(r2)
            return
    }

    @java.lang.Deprecated
    public void setOnTabSelectedListener(com.google.android.material.tabs.TabLayout.c r3) {
            r2 = this;
            com.google.android.material.tabs.TabLayout$c r0 = r2.f55127p0
            if (r0 == 0) goto L9
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$c> r1 = r2.f55128q0
            r1.remove(r0)
        L9:
            r2.f55127p0 = r3
            if (r3 == 0) goto L10
            r2.a(r3)
        L10:
            return
    }

    @java.lang.Deprecated
    public void setOnTabSelectedListener(com.google.android.material.tabs.TabLayout.d r1) {
            r0 = this;
            r0.setOnTabSelectedListener(r1)
            return
    }

    public void setScrollAnimatorListener(android.animation.Animator.AnimatorListener r1) {
            r0 = this;
            r0.g()
            android.animation.ValueAnimator r0 = r0.f55130s0
            r0.addListener(r1)
            return
    }

    public void setSelectedTabIndicator(int r2) {
            r1 = this;
            if (r2 == 0) goto Le
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.setSelectedTabIndicator(r2)
            return
        Le:
            r2 = 0
            r1.setSelectedTabIndicator(r2)
            return
    }

    public void setSelectedTabIndicator(android.graphics.drawable.Drawable r2) {
            r1 = this;
            if (r2 != 0) goto L7
            android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable
            r2.<init>()
        L7:
            android.graphics.drawable.Drawable r2 = r2.mutate()
            r1.f55095L = r2
            int r0 = r1.f55096M
            if (r0 == 0) goto L15
            r2.setTint(r0)
            goto L19
        L15:
            r0 = 0
            r2.setTintList(r0)
        L19:
            int r2 = r1.f55122k0
            r0 = -1
            if (r2 != r0) goto L24
            android.graphics.drawable.Drawable r2 = r1.f55095L
            int r2 = r2.getIntrinsicHeight()
        L24:
            com.google.android.material.tabs.TabLayout$f r1 = r1.f55108d
            r1.b(r2)
            return
    }

    public void setSelectedTabIndicatorColor(int r2) {
            r1 = this;
            r1.f55096M = r2
            android.graphics.drawable.Drawable r0 = r1.f55095L
            if (r2 == 0) goto La
            r0.setTint(r2)
            goto Le
        La:
            r2 = 0
            r0.setTintList(r2)
        Le:
            r2 = 0
            r1.p(r2)
            return
    }

    public void setSelectedTabIndicatorGravity(int r2) {
            r1 = this;
            int r0 = r1.f55115g0
            if (r0 == r2) goto Ld
            r1.f55115g0 = r2
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            com.google.android.material.tabs.TabLayout$f r1 = r1.f55108d
            r1.postInvalidateOnAnimation()
        Ld:
            return
    }

    @java.lang.Deprecated
    public void setSelectedTabIndicatorHeight(int r1) {
            r0 = this;
            r0.f55122k0 = r1
            com.google.android.material.tabs.TabLayout$f r0 = r0.f55108d
            r0.b(r1)
            return
    }

    public void setTabGravity(int r2) {
            r1 = this;
            int r0 = r1.f55111e0
            if (r0 == r2) goto L9
            r1.f55111e0 = r2
            r1.e()
        L9:
            return
    }

    public void setTabIconTint(android.content.res.ColorStateList r3) {
            r2 = this;
            android.content.res.ColorStateList r0 = r2.f55137y
            if (r0 == r3) goto L1f
            r2.f55137y = r3
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$g> r2 = r2.f55104b
            int r3 = r2.size()
            r0 = 0
        Ld:
            if (r0 >= r3) goto L1f
            java.lang.Object r1 = r2.get(r0)
            com.google.android.material.tabs.TabLayout$g r1 = (com.google.android.material.tabs.TabLayout.g) r1
            com.google.android.material.tabs.TabLayout$i r1 = r1.f55156g
            if (r1 == 0) goto L1c
            r1.d()
        L1c:
            int r0 = r0 + 1
            goto Ld
        L1f:
            return
    }

    public void setTabIconTintResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            r1.setTabIconTint(r2)
            return
    }

    public void setTabIndicatorAnimationMode(int r2) {
            r1 = this;
            r1.f55123l0 = r2
            if (r2 == 0) goto L31
            r0 = 1
            if (r2 == r0) goto L29
            r0 = 2
            if (r2 != r0) goto L12
            Ff.b r2 = new Ff.b
            r2.<init>()
            r1.f55125n0 = r2
            return
        L12:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r2 = " is not a valid TabIndicatorAnimationMode"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r1.<init>(r2)
            throw r1
        L29:
            Ff.a r2 = new Ff.a
            r2.<init>()
            r1.f55125n0 = r2
            return
        L31:
            com.google.android.material.tabs.a r2 = new com.google.android.material.tabs.a
            r2.<init>()
            r1.f55125n0 = r2
            return
    }

    public void setTabIndicatorFullWidth(boolean r1) {
            r0 = this;
            r0.f55120j0 = r1
            int r1 = com.google.android.material.tabs.TabLayout.f.f55144c
            com.google.android.material.tabs.TabLayout$f r0 = r0.f55108d
            com.google.android.material.tabs.TabLayout r1 = r0.f55146b
            int r1 = r1.getSelectedTabPosition()
            r0.a(r1)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r0.postInvalidateOnAnimation()
            return
    }

    public void setTabMode(int r2) {
            r1 = this;
            int r0 = r1.f55117h0
            if (r2 == r0) goto L9
            r1.f55117h0 = r2
            r1.e()
        L9:
            return
    }

    public void setTabRippleColor(android.content.res.ColorStateList r4) {
            r3 = this;
            android.content.res.ColorStateList r0 = r3.f55094H
            if (r0 == r4) goto L25
            r3.f55094H = r4
            r4 = 0
        L7:
            com.google.android.material.tabs.TabLayout$f r0 = r3.f55108d
            int r1 = r0.getChildCount()
            if (r4 >= r1) goto L25
            android.view.View r0 = r0.getChildAt(r4)
            boolean r1 = r0 instanceof com.google.android.material.tabs.TabLayout.i
            if (r1 == 0) goto L22
            com.google.android.material.tabs.TabLayout$i r0 = (com.google.android.material.tabs.TabLayout.i) r0
            android.content.Context r1 = r3.getContext()
            int r2 = com.google.android.material.tabs.TabLayout.i.f55160x
            r0.e(r1)
        L22:
            int r4 = r4 + 1
            goto L7
        L25:
            return
    }

    public void setTabRippleColorResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            r1.setTabRippleColor(r2)
            return
    }

    public void setTabTextColors(android.content.res.ColorStateList r3) {
            r2 = this;
            android.content.res.ColorStateList r0 = r2.f55135x
            if (r0 == r3) goto L1f
            r2.f55135x = r3
            java.util.ArrayList<com.google.android.material.tabs.TabLayout$g> r2 = r2.f55104b
            int r3 = r2.size()
            r0 = 0
        Ld:
            if (r0 >= r3) goto L1f
            java.lang.Object r1 = r2.get(r0)
            com.google.android.material.tabs.TabLayout$g r1 = (com.google.android.material.tabs.TabLayout.g) r1
            com.google.android.material.tabs.TabLayout$i r1 = r1.f55156g
            if (r1 == 0) goto L1c
            r1.d()
        L1c:
            int r0 = r0 + 1
            goto Ld
        L1f:
            return
    }

    @java.lang.Deprecated
    public void setTabsFromPagerAdapter(p491y5.a r2) {
            r1 = this;
            r0 = 0
            r1.m(r2, r0)
            return
    }

    public void setUnboundedRipple(boolean r4) {
            r3 = this;
            boolean r0 = r3.f55124m0
            if (r0 == r4) goto L25
            r3.f55124m0 = r4
            r4 = 0
        L7:
            com.google.android.material.tabs.TabLayout$f r0 = r3.f55108d
            int r1 = r0.getChildCount()
            if (r4 >= r1) goto L25
            android.view.View r0 = r0.getChildAt(r4)
            boolean r1 = r0 instanceof com.google.android.material.tabs.TabLayout.i
            if (r1 == 0) goto L22
            com.google.android.material.tabs.TabLayout$i r0 = (com.google.android.material.tabs.TabLayout.i) r0
            android.content.Context r1 = r3.getContext()
            int r2 = com.google.android.material.tabs.TabLayout.i.f55160x
            r0.e(r1)
        L22:
            int r4 = r4 + 1
            goto L7
        L25:
            return
    }

    public void setUnboundedRippleResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            boolean r2 = r0.getBoolean(r2)
            r1.setUnboundedRipple(r2)
            return
    }

    public void setupWithViewPager(androidx.viewpager.widget.ViewPager r2) {
            r1 = this;
            r0 = 0
            r1.o(r2, r0)
            return
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
            r0 = this;
            int r0 = r0.getTabScrollRange()
            if (r0 <= 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }
}
