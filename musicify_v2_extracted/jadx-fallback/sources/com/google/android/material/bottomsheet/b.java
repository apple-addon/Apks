package com.google.android.material.bottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b extends p212k.r {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f54437H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p404tf.d f54438L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final com.google.android.material.bottomsheet.b.a f54439M;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> f54440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.widget.FrameLayout f54441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.coordinatorlayout.widget.CoordinatorLayout f54442h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.widget.FrameLayout f54443j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f54444k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f54445x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.google.android.material.bottomsheet.b.C0632b f54446y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.google.android.material.bottomsheet.BottomSheetBehavior.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.bottomsheet.b f54447a;

        public a(com.google.android.material.bottomsheet.b r1) {
                r0 = this;
                r0.f54447a = r1
                r0.<init>()
                return
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void b(android.view.View r1, float r2) {
                r0 = this;
                return
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void c(android.view.View r1, int r2) {
                r0 = this;
                r1 = 5
                if (r2 != r1) goto L8
                com.google.android.material.bottomsheet.b r0 = r0.f54447a
                r0.cancel()
            L8:
                return
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0632b extends com.google.android.material.bottomsheet.BottomSheetBehavior.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Boolean f54448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p468x2.V f54449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.view.Window f54450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f54451d;

        public C0632b(android.view.View r1, p468x2.V r2) {
                r0 = this;
                r0.<init>()
                r0.f54449b = r2
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r1)
                Bf.g r2 = r2.f54403j
                if (r2 == 0) goto L12
                Bf.g$b r2 = r2.f1316a
                android.content.res.ColorStateList r2 = r2.f1331c
                goto L18
            L12:
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                android.content.res.ColorStateList r2 = x2.E.d.b(r1)
            L18:
                if (r2 == 0) goto L29
                int r1 = r2.getDefaultColor()
                boolean r1 = F2.a.i(r1)
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.f54448a = r1
                return
            L29:
                android.graphics.drawable.Drawable r1 = r1.getBackground()
                android.content.res.ColorStateList r1 = p284nf.a.a(r1)
                r2 = 0
                if (r1 == 0) goto L3d
                int r1 = r1.getDefaultColor()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                goto L3e
            L3d:
                r1 = r2
            L3e:
                if (r1 == 0) goto L4f
                int r1 = r1.intValue()
                boolean r1 = F2.a.i(r1)
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.f54448a = r1
                return
            L4f:
                r0.f54448a = r2
                return
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void a(android.view.View r1) {
                r0 = this;
                r0.d(r1)
                return
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void b(android.view.View r1, float r2) {
                r0 = this;
                r0.d(r1)
                return
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void c(android.view.View r1, int r2) {
                r0 = this;
                r0.d(r1)
                return
        }

        public final void d(android.view.View r9) {
                r8 = this;
                int r0 = r9.getTop()
                x2.V r1 = r8.f54449b
                int r2 = r1.d()
                r3 = 8
                r4 = 8192(0x2000, float:1.148E-41)
                r5 = 35
                r6 = 0
                if (r0 >= r2) goto L6a
                android.view.Window r0 = r8.f54450c
                if (r0 == 0) goto L51
                java.lang.Boolean r2 = r8.f54448a
                if (r2 != 0) goto L1e
                boolean r8 = r8.f54451d
                goto L22
            L1e:
                boolean r8 = r2.booleanValue()
            L22:
                android.view.View r2 = r0.getDecorView()
                x2.v r7 = new x2.v
                r7.<init>(r2)
                int r2 = android.os.Build.VERSION.SDK_INT
                if (r2 < r5) goto L35
                x2.W$c r2 = new x2.W$c
                r2.<init>(r0, r7)
                goto L3a
            L35:
                x2.W$a r2 = new x2.W$a
                r2.<init>(r0, r7)
            L3a:
                android.view.Window r0 = r2.f82837c
                android.view.WindowInsetsController r5 = r2.f82835a
                if (r8 == 0) goto L49
                if (r0 == 0) goto L45
                r2.d(r4)
            L45:
                r5.setSystemBarsAppearance(r3, r3)
                goto L51
            L49:
                if (r0 == 0) goto L4e
                r2.e(r4)
            L4e:
                r5.setSystemBarsAppearance(r6, r3)
            L51:
                int r8 = r9.getPaddingLeft()
                int r0 = r1.d()
                int r1 = r9.getTop()
                int r0 = r0 - r1
                int r1 = r9.getPaddingRight()
                int r2 = r9.getPaddingBottom()
                r9.setPadding(r8, r0, r1, r2)
                return
            L6a:
                int r0 = r9.getTop()
                if (r0 == 0) goto Lb4
                android.view.Window r0 = r8.f54450c
                if (r0 == 0) goto La5
                boolean r8 = r8.f54451d
                android.view.View r1 = r0.getDecorView()
                x2.v r2 = new x2.v
                r2.<init>(r1)
                int r1 = android.os.Build.VERSION.SDK_INT
                if (r1 < r5) goto L89
                x2.W$c r1 = new x2.W$c
                r1.<init>(r0, r2)
                goto L8e
            L89:
                x2.W$a r1 = new x2.W$a
                r1.<init>(r0, r2)
            L8e:
                android.view.Window r0 = r1.f82837c
                android.view.WindowInsetsController r2 = r1.f82835a
                if (r8 == 0) goto L9d
                if (r0 == 0) goto L99
                r1.d(r4)
            L99:
                r2.setSystemBarsAppearance(r3, r3)
                goto La5
            L9d:
                if (r0 == 0) goto La2
                r1.e(r4)
            La2:
                r2.setSystemBarsAppearance(r6, r3)
            La5:
                int r8 = r9.getPaddingLeft()
                int r0 = r9.getPaddingRight()
                int r1 = r9.getPaddingBottom()
                r9.setPadding(r8, r6, r0, r1)
            Lb4:
                return
        }

        public final void e(android.view.Window r4) {
                r3 = this;
                android.view.Window r0 = r3.f54450c
                if (r0 != r4) goto L5
                goto L29
            L5:
                r3.f54450c = r4
                if (r4 == 0) goto L29
                android.view.View r0 = r4.getDecorView()
                x2.v r1 = new x2.v
                r1.<init>(r0)
                int r0 = android.os.Build.VERSION.SDK_INT
                r2 = 35
                if (r0 < r2) goto L1e
                x2.W$c r0 = new x2.W$c
                r0.<init>(r4, r1)
                goto L23
            L1e:
                x2.W$a r0 = new x2.W$a
                r0.<init>(r4, r1)
            L23:
                boolean r4 = r0.b()
                r3.f54451d = r4
            L29:
                return
        }
    }

    public b(android.content.Context r4, int r5) {
            r3 = this;
            r0 = 1
            if (r5 != 0) goto L1b
            android.util.TypedValue r5 = new android.util.TypedValue
            r5.<init>()
            android.content.res.Resources$Theme r1 = r4.getTheme()
            r2 = 2130968729(0x7f040099, float:1.754612E38)
            boolean r1 = r1.resolveAttribute(r2, r5, r0)
            if (r1 == 0) goto L18
            int r5 = r5.resourceId
            goto L1b
        L18:
            r5 = 2132083604(0x7f150394, float:1.9807355E38)
        L1b:
            r3.<init>(r4, r5)
            r3.f54444k = r0
            r3.l = r0
            com.google.android.material.bottomsheet.b$a r4 = new com.google.android.material.bottomsheet.b$a
            r4.<init>(r3)
            r3.f54439M = r4
            k.f r4 = r3.c()
            r4.n(r0)
            android.content.Context r4 = r3.getContext()
            android.content.res.Resources$Theme r4 = r4.getTheme()
            r5 = 2130969119(0x7f04021f, float:1.754691E38)
            int[] r5 = new int[]{r5}
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5)
            r5 = 0
            boolean r4 = r4.getBoolean(r5, r5)
            r3.f54437H = r4
            return
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
            r1 = this;
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r1.f54440f
            if (r0 != 0) goto L7
            r1.e()
        L7:
            super.cancel()
            return
    }

    public final void e() {
            r3 = this;
            android.widget.FrameLayout r0 = r3.f54441g
            if (r0 != 0) goto L49
            android.content.Context r0 = r3.getContext()
            r1 = 2131558897(0x7f0d01f1, float:1.8743123E38)
            r2 = 0
            android.view.View r0 = android.view.View.inflate(r0, r1, r2)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r3.f54441g = r0
            r1 = 2131362492(0x7f0a02bc, float:1.8344766E38)
            android.view.View r0 = r0.findViewById(r1)
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
            r3.f54442h = r0
            android.widget.FrameLayout r0 = r3.f54441g
            r1 = 2131362542(0x7f0a02ee, float:1.8344868E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r3.f54443j = r0
            com.google.android.material.bottomsheet.BottomSheetBehavior r0 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r0)
            r3.f54440f = r0
            com.google.android.material.bottomsheet.b$a r1 = r3.f54439M
            r0.x(r1)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r3.f54440f
            boolean r1 = r3.f54444k
            r0.K(r1)
            tf.d r0 = new tf.d
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r1 = r3.f54440f
            android.widget.FrameLayout r2 = r3.f54443j
            r0.<init>(r1, r2)
            r3.f54438L = r0
        L49:
            return
    }

    public final android.widget.FrameLayout f(android.view.View r4, int r5, android.view.ViewGroup.LayoutParams r6) {
            r3 = this;
            r3.e()
            android.widget.FrameLayout r0 = r3.f54441g
            r1 = 2131362492(0x7f0a02bc, float:1.8344766E38)
            android.view.View r0 = r0.findViewById(r1)
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
            if (r5 == 0) goto L1b
            if (r4 != 0) goto L1b
            android.view.LayoutInflater r4 = r3.getLayoutInflater()
            r1 = 0
            android.view.View r4 = r4.inflate(r5, r0, r1)
        L1b:
            boolean r5 = r3.f54437H
            if (r5 == 0) goto L2b
            android.widget.FrameLayout r5 = r3.f54443j
            com.google.android.material.bottomsheet.a r1 = new com.google.android.material.bottomsheet.a
            r1.<init>(r3)
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            x2.E.d.m(r5, r1)
        L2b:
            android.widget.FrameLayout r5 = r3.f54443j
            r5.removeAllViews()
            if (r6 != 0) goto L38
            android.widget.FrameLayout r5 = r3.f54443j
            r5.addView(r4)
            goto L3d
        L38:
            android.widget.FrameLayout r5 = r3.f54443j
            r5.addView(r4, r6)
        L3d:
            r4 = 2131364619(0x7f0a0b0b, float:1.834908E38)
            android.view.View r4 = r0.findViewById(r4)
            df.e r5 = new df.e
            r5.<init>(r3)
            r4.setOnClickListener(r5)
            android.widget.FrameLayout r4 = r3.f54443j
            df.f r5 = new df.f
            r5.<init>(r3)
            p468x2.E.k(r4, r5)
            android.widget.FrameLayout r4 = r3.f54443j
            df.g r5 = new df.g
            r5.<init>()
            r4.setOnTouchListener(r5)
            android.widget.FrameLayout r3 = r3.f54441g
            return r3
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
            r6 = this;
            super.onAttachedToWindow()
            android.view.Window r0 = r6.getWindow()
            r1 = 0
            if (r0 == 0) goto L3b
            boolean r2 = r6.f54437H
            r3 = 1
            if (r2 == 0) goto L1d
            int r2 = r0.getNavigationBarColor()
            int r2 = android.graphics.Color.alpha(r2)
            r4 = 255(0xff, float:3.57E-43)
            if (r2 >= r4) goto L1d
            r2 = r3
            goto L1e
        L1d:
            r2 = r1
        L1e:
            android.widget.FrameLayout r4 = r6.f54441g
            if (r4 == 0) goto L27
            r5 = r2 ^ 1
            r4.setFitsSystemWindows(r5)
        L27:
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = r6.f54442h
            if (r4 == 0) goto L30
            r5 = r2 ^ 1
            r4.setFitsSystemWindows(r5)
        L30:
            r2 = r2 ^ r3
            p468x2.T.a(r0, r2)
            com.google.android.material.bottomsheet.b$b r2 = r6.f54446y
            if (r2 == 0) goto L3b
            r2.e(r0)
        L3b:
            tf.d r0 = r6.f54438L
            if (r0 != 0) goto L40
            goto L51
        L40:
            boolean r6 = r6.f54444k
            if (r6 == 0) goto L48
            r0.a(r1)
            return
        L48:
            tf.d$a r6 = r0.f76257a
            if (r6 == 0) goto L51
            android.view.View r0 = r0.f76259c
            r6.c(r0)
        L51:
            return
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public final void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L16
            r1 = 0
            r0.setStatusBarColor(r1)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.addFlags(r1)
            r1 = -1
            r0.setLayout(r1, r1)
        L16:
            return
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
            r2 = this;
            com.google.android.material.bottomsheet.b$b r0 = r2.f54446y
            if (r0 == 0) goto L8
            r1 = 0
            r0.e(r1)
        L8:
            tf.d r2 = r2.f54438L
            if (r2 == 0) goto L15
            tf.d$a r0 = r2.f76257a
            if (r0 == 0) goto L15
            android.view.View r2 = r2.f76259c
            r0.c(r2)
        L15:
            return
    }

    @Override // p089e.m, android.app.Dialog
    public final void onStart() {
            r2 = this;
            super.onStart()
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r2 = r2.f54440f
            if (r2 == 0) goto L10
            int r0 = r2.f54409n0
            r1 = 5
            if (r0 != r1) goto L10
            r0 = 4
            r2.M(r0)
        L10:
            return
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean r2) {
            r1 = this;
            super.setCancelable(r2)
            boolean r0 = r1.f54444k
            if (r0 == r2) goto L2d
            r1.f54444k = r2
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r1.f54440f
            if (r0 == 0) goto L10
            r0.K(r2)
        L10:
            android.view.Window r2 = r1.getWindow()
            if (r2 == 0) goto L2d
            tf.d r2 = r1.f54438L
            if (r2 != 0) goto L1b
            goto L2d
        L1b:
            boolean r1 = r1.f54444k
            if (r1 == 0) goto L24
            r1 = 0
            r2.a(r1)
            return
        L24:
            tf.d$a r1 = r2.f76257a
            if (r1 == 0) goto L2d
            android.view.View r2 = r2.f76259c
            r1.c(r2)
        L2d:
            return
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean r3) {
            r2 = this;
            super.setCanceledOnTouchOutside(r3)
            r0 = 1
            if (r3 == 0) goto Lc
            boolean r1 = r2.f54444k
            if (r1 != 0) goto Lc
            r2.f54444k = r0
        Lc:
            r2.l = r3
            r2.f54445x = r0
            return
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public void setContentView(int r2) {
            r1 = this;
            r0 = 0
            android.widget.FrameLayout r2 = r1.f(r0, r2, r0)
            super.setContentView(r2)
            return
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public void setContentView(android.view.View r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            android.widget.FrameLayout r3 = r2.f(r3, r0, r1)
            super.setContentView(r3)
            return
    }

    @Override // p212k.r, p089e.m, android.app.Dialog
    public void setContentView(android.view.View r2, android.view.ViewGroup.LayoutParams r3) {
            r1 = this;
            r0 = 0
            android.widget.FrameLayout r2 = r1.f(r2, r0, r3)
            super.setContentView(r2)
            return
    }
}
