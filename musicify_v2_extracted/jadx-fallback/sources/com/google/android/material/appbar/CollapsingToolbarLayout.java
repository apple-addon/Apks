package com.google.android.material.appbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CollapsingToolbarLayout extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f54260H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.graphics.drawable.Drawable f54261L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.graphics.drawable.Drawable f54262M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f54263Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f54264T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public android.animation.ValueAnimator f54265U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public long f54266V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final android.animation.TimeInterpolator f54267W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f54268a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.animation.TimeInterpolator f54269a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54270b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f54271b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.view.ViewGroup f54272c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public com.google.android.material.appbar.CollapsingToolbarLayout.c f54273c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.view.View f54274d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f54275d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.view.View f54276e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f54277e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f54278f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public p468x2.V f54279f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f54280g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f54281g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f54282h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f54283h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f54284i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f54285j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f54286j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final android.graphics.Rect f54287k;
    public final p365rf.C6255c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p305of.a f54288x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f54289y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p468x2.InterfaceC6773q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.appbar.CollapsingToolbarLayout f54290a;

        public a(com.google.android.material.appbar.CollapsingToolbarLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f54290a = r1
                return
        }

        @Override // p468x2.InterfaceC6773q
        public final p468x2.V f(android.view.View r2, p468x2.V r3) {
                r1 = this;
                com.google.android.material.appbar.CollapsingToolbarLayout r1 = r1.f54290a
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                boolean r2 = r1.getFitsSystemWindows()
                if (r2 == 0) goto Lc
                r2 = r3
                goto Ld
            Lc:
                r2 = 0
            Ld:
                x2.V r0 = r1.f54279f0
                boolean r0 = java.util.Objects.equals(r0, r2)
                if (r0 != 0) goto L1a
                r1.f54279f0 = r2
                r1.requestLayout()
            L1a:
                x2.V$k r1 = r3.f82818a
                x2.V r1 = r1.c()
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends android.widget.FrameLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f54292b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements com.google.android.material.appbar.AppBarLayout.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.appbar.CollapsingToolbarLayout f54293a;

        public c(com.google.android.material.appbar.CollapsingToolbarLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f54293a = r1
                return
        }

        @Override // com.google.android.material.appbar.AppBarLayout.b
        public final void p(com.google.android.material.appbar.AppBarLayout r11, int r12) {
                r10 = this;
                r11 = 1
                com.google.android.material.appbar.CollapsingToolbarLayout r10 = r10.f54293a
                r10.f54275d0 = r12
                x2.V r0 = r10.f54279f0
                r1 = 0
                if (r0 == 0) goto Lf
                int r0 = r0.d()
                goto L10
            Lf:
                r0 = r1
            L10:
                int r2 = r10.getChildCount()
                r3 = r1
            L15:
                if (r3 >= r2) goto L5d
                android.view.View r4 = r10.getChildAt(r3)
                android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
                com.google.android.material.appbar.CollapsingToolbarLayout$b r5 = (com.google.android.material.appbar.CollapsingToolbarLayout.b) r5
                Ye.g r6 = com.google.android.material.appbar.CollapsingToolbarLayout.b(r4)
                int r7 = r5.f54291a
                if (r7 == r11) goto L3a
                r4 = 2
                if (r7 == r4) goto L2d
                goto L5b
            L2d:
                int r4 = -r12
                float r4 = (float) r4
                float r5 = r5.f54292b
                float r4 = r4 * r5
                int r4 = java.lang.Math.round(r4)
                r6.b(r4)
                goto L5b
            L3a:
                int r5 = -r12
                Ye.g r7 = com.google.android.material.appbar.CollapsingToolbarLayout.b(r4)
                android.view.ViewGroup$LayoutParams r8 = r4.getLayoutParams()
                com.google.android.material.appbar.CollapsingToolbarLayout$b r8 = (com.google.android.material.appbar.CollapsingToolbarLayout.b) r8
                int r9 = r10.getHeight()
                int r7 = r7.f26971b
                int r9 = r9 - r7
                int r4 = r4.getHeight()
                int r9 = r9 - r4
                int r4 = r8.bottomMargin
                int r9 = r9 - r4
                int r4 = Bd.c.f(r5, r1, r9)
                r6.b(r4)
            L5b:
                int r3 = r3 + r11
                goto L15
            L5d:
                r10.d()
                android.graphics.drawable.Drawable r11 = r10.f54262M
                if (r11 == 0) goto L6b
                if (r0 <= 0) goto L6b
                java.util.WeakHashMap<android.view.View, x2.Q> r11 = p468x2.E.f82782a
                r10.postInvalidateOnAnimation()
            L6b:
                int r11 = r10.getHeight()
                java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
                int r1 = r10.getMinimumHeight()
                int r1 = r11 - r1
                int r1 = r1 - r0
                int r0 = r10.getScrimVisibleHeightTrigger()
                int r11 = r11 - r0
                float r11 = (float) r11
                float r0 = (float) r1
                float r11 = r11 / r0
                r2 = 1065353216(0x3f800000, float:1.0)
                float r11 = java.lang.Math.min(r2, r11)
                rf.c r3 = r10.l
                r3.f74995d = r11
                r4 = 1056964608(0x3f000000, float:0.5)
                float r11 = I6.P.a(r2, r11, r4, r11)
                r3.f74997e = r11
                int r10 = r10.f54275d0
                int r10 = r10 + r1
                r3.f74999f = r10
                int r10 = java.lang.Math.abs(r12)
                float r10 = (float) r10
                float r10 = r10 / r0
                r3.p(r10)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
    }

    public CollapsingToolbarLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public CollapsingToolbarLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968907(0x7f04014b, float:1.754648E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public CollapsingToolbarLayout(android.content.Context r10, android.util.AttributeSet r11, int r12) {
            r9 = this;
            r0 = 2132083920(0x7f1504d0, float:1.9807996E38)
            android.content.Context r10 = If.a.a(r10, r11, r12, r0)
            r9.<init>(r10, r11, r12)
            r10 = 1
            r9.f54268a = r10
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r9.f54287k = r0
            r0 = -1
            r9.f54271b0 = r0
            r1 = 0
            r9.f54281g0 = r1
            r9.f54284i0 = r1
            android.content.Context r2 = r9.getContext()
            rf.c r8 = new rf.c
            r8.<init>(r9)
            r9.l = r8
            android.view.animation.DecelerateInterpolator r3 = Xe.b.f26359e
            r8.f74985W = r3
            r8.i(r1)
            r8.f74972J = r1
            of.a r3 = new of.a
            r3.<init>(r2)
            r9.f54288x = r3
            int[] r4 = We.a.f25044n
            int[] r7 = new int[r1]
            r6 = 2132083920(0x7f1504d0, float:1.9807996E38)
            p365rf.x.a(r2, r11, r12, r6)
            r3 = r11
            r5 = r12
            p365rf.x.b(r2, r3, r4, r5, r6, r7)
            android.content.res.TypedArray r11 = r2.obtainStyledAttributes(r3, r4, r5, r6)
            r12 = 4
            r3 = 8388691(0x800053, float:1.175506E-38)
            int r12 = r11.getInt(r12, r3)
            int r3 = r8.f75007j
            if (r3 == r12) goto L5b
            r8.f75007j = r12
            r8.i(r1)
        L5b:
            r12 = 8388627(0x800013, float:1.175497E-38)
            int r12 = r11.getInt(r1, r12)
            r8.l(r12)
            r12 = 5
            int r12 = r11.getDimensionPixelSize(r12, r1)
            r9.f54285j = r12
            r9.f54282h = r12
            r9.f54280g = r12
            r9.f54278f = r12
            r12 = 8
            boolean r3 = r11.hasValue(r12)
            if (r3 == 0) goto L80
            int r12 = r11.getDimensionPixelSize(r12, r1)
            r9.f54278f = r12
        L80:
            r12 = 7
            boolean r3 = r11.hasValue(r12)
            if (r3 == 0) goto L8d
            int r12 = r11.getDimensionPixelSize(r12, r1)
            r9.f54282h = r12
        L8d:
            r12 = 9
            boolean r3 = r11.hasValue(r12)
            if (r3 == 0) goto L9b
            int r12 = r11.getDimensionPixelSize(r12, r1)
            r9.f54280g = r12
        L9b:
            r12 = 6
            boolean r3 = r11.hasValue(r12)
            if (r3 == 0) goto La8
            int r12 = r11.getDimensionPixelSize(r12, r1)
            r9.f54285j = r12
        La8:
            r12 = 20
            boolean r12 = r11.getBoolean(r12, r10)
            r9.f54289y = r12
            r12 = 18
            java.lang.CharSequence r12 = r11.getText(r12)
            r9.setTitle(r12)
            r12 = 2132083501(0x7f15032d, float:1.9807146E38)
            r8.n(r12)
            r12 = 2132083469(0x7f15030d, float:1.9807081E38)
            r8.k(r12)
            r12 = 10
            boolean r3 = r11.hasValue(r12)
            if (r3 == 0) goto Ld4
            int r12 = r11.getResourceId(r12, r1)
            r8.n(r12)
        Ld4:
            boolean r12 = r11.hasValue(r10)
            if (r12 == 0) goto Le1
            int r12 = r11.getResourceId(r10, r1)
            r8.k(r12)
        Le1:
            r12 = 22
            boolean r3 = r11.hasValue(r12)
            r4 = 3
            if (r3 == 0) goto L102
            int r12 = r11.getInt(r12, r0)
            if (r12 == 0) goto Lfd
            if (r12 == r10) goto Lfa
            if (r12 == r4) goto Lf7
            android.text.TextUtils$TruncateAt r12 = android.text.TextUtils.TruncateAt.END
            goto Lff
        Lf7:
            android.text.TextUtils$TruncateAt r12 = android.text.TextUtils.TruncateAt.MARQUEE
            goto Lff
        Lfa:
            android.text.TextUtils$TruncateAt r12 = android.text.TextUtils.TruncateAt.MIDDLE
            goto Lff
        Lfd:
            android.text.TextUtils$TruncateAt r12 = android.text.TextUtils.TruncateAt.START
        Lff:
            r9.setTitleEllipsize(r12)
        L102:
            r12 = 11
            boolean r3 = r11.hasValue(r12)
            if (r3 == 0) goto L117
            android.content.res.ColorStateList r12 = p480xf.c.a(r2, r11, r12)
            android.content.res.ColorStateList r3 = r8.f75014n
            if (r3 == r12) goto L117
            r8.f75014n = r12
            r8.i(r1)
        L117:
            r12 = 2
            boolean r3 = r11.hasValue(r12)
            if (r3 == 0) goto L12b
            android.content.res.ColorStateList r12 = p480xf.c.a(r2, r11, r12)
            android.content.res.ColorStateList r3 = r8.f75016o
            if (r3 == r12) goto L12b
            r8.f75016o = r12
            r8.i(r1)
        L12b:
            r12 = 16
            int r12 = r11.getDimensionPixelSize(r12, r0)
            r9.f54271b0 = r12
            r12 = 14
            boolean r3 = r11.hasValue(r12)
            if (r3 == 0) goto L152
            int r10 = r11.getInt(r12, r10)
            int r12 = r8.f75015n0
            if (r10 == r12) goto L152
            r8.f75015n0 = r10
            android.graphics.Bitmap r10 = r8.f74973K
            if (r10 == 0) goto L14f
            r10.recycle()
            r10 = 0
            r8.f74973K = r10
        L14f:
            r8.i(r1)
        L152:
            r10 = 21
            boolean r12 = r11.hasValue(r10)
            if (r12 == 0) goto L167
            int r10 = r11.getResourceId(r10, r1)
            android.view.animation.Interpolator r10 = android.view.animation.AnimationUtils.loadInterpolator(r2, r10)
            r8.f74984V = r10
            r8.i(r1)
        L167:
            r10 = 15
            r12 = 600(0x258, float:8.41E-43)
            int r10 = r11.getInt(r10, r12)
            long r5 = (long) r10
            r9.f54266V = r5
            o3.a r10 = Xe.b.f26357c
            r12 = 2130969626(0x7f04041a, float:1.754794E38)
            android.animation.TimeInterpolator r10 = p404tf.k.d(r2, r12, r10)
            r9.f54267W = r10
            o3.c r10 = Xe.b.f26358d
            android.animation.TimeInterpolator r10 = p404tf.k.d(r2, r12, r10)
            r9.f54269a0 = r10
            android.graphics.drawable.Drawable r10 = r11.getDrawable(r4)
            r9.setContentScrim(r10)
            r10 = 17
            android.graphics.drawable.Drawable r10 = r11.getDrawable(r10)
            r9.setStatusBarScrim(r10)
            r10 = 19
            int r10 = r11.getInt(r10, r1)
            r9.setTitleCollapseMode(r10)
            r10 = 23
            int r10 = r11.getResourceId(r10, r0)
            r9.f54270b = r10
            r10 = 13
            boolean r10 = r11.getBoolean(r10, r1)
            r9.f54283h0 = r10
            r10 = 12
            boolean r10 = r11.getBoolean(r10, r1)
            r9.f54286j0 = r10
            r11.recycle()
            r9.setWillNotDraw(r1)
            com.google.android.material.appbar.CollapsingToolbarLayout$a r10 = new com.google.android.material.appbar.CollapsingToolbarLayout$a
            r10.<init>(r9)
            java.util.WeakHashMap<android.view.View, x2.Q> r11 = p468x2.E.f82782a
            x2.E.d.m(r9, r10)
            return
    }

    public static Ye.g b(android.view.View r2) {
            r0 = 2131364697(0x7f0a0b59, float:1.8349238E38)
            java.lang.Object r1 = r2.getTag(r0)
            Ye.g r1 = (Ye.g) r1
            if (r1 != 0) goto L13
            Ye.g r1 = new Ye.g
            r1.<init>(r2)
            r2.setTag(r0, r1)
        L13:
            return r1
    }

    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
            r3 = this;
            android.content.Context r0 = r3.getContext()
            r1 = 2130968957(0x7f04017d, float:1.7546582E38)
            android.util.TypedValue r1 = p480xf.b.a(r0, r1)
            if (r1 != 0) goto Le
            goto L20
        Le:
            int r2 = r1.resourceId
            if (r2 == 0) goto L17
            android.content.res.ColorStateList r0 = p235l2.a.b(r0, r2)
            goto L21
        L17:
            int r0 = r1.data
            if (r0 == 0) goto L20
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 == 0) goto L28
            int r3 = r0.getDefaultColor()
            return r3
        L28:
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131165417(0x7f0700e9, float:1.794505E38)
            float r0 = r0.getDimension(r1)
            of.a r3 = r3.f54288x
            int r1 = r3.f67421d
            int r3 = r3.a(r0, r1)
            return r3
    }

    public final void a() {
            r6 = this;
            boolean r0 = r6.f54268a
            if (r0 != 0) goto L5
            return
        L5:
            r0 = 0
            r6.f54272c = r0
            r6.f54274d = r0
            int r1 = r6.f54270b
            r2 = -1
            if (r1 == r2) goto L2f
            android.view.View r1 = r6.findViewById(r1)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r6.f54272c = r1
            if (r1 == 0) goto L2f
            android.view.ViewParent r2 = r1.getParent()
        L1d:
            if (r2 == r6) goto L2d
            if (r2 == 0) goto L2d
            boolean r3 = r2 instanceof android.view.View
            if (r3 == 0) goto L28
            r1 = r2
            android.view.View r1 = (android.view.View) r1
        L28:
            android.view.ViewParent r2 = r2.getParent()
            goto L1d
        L2d:
            r6.f54274d = r1
        L2f:
            android.view.ViewGroup r1 = r6.f54272c
            r2 = 0
            if (r1 != 0) goto L50
            int r1 = r6.getChildCount()
            r3 = r2
        L39:
            if (r3 >= r1) goto L4e
            android.view.View r4 = r6.getChildAt(r3)
            boolean r5 = r4 instanceof androidx.appcompat.widget.Toolbar
            if (r5 != 0) goto L4b
            boolean r5 = r4 instanceof android.widget.Toolbar
            if (r5 == 0) goto L48
            goto L4b
        L48:
            int r3 = r3 + 1
            goto L39
        L4b:
            r0 = r4
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
        L4e:
            r6.f54272c = r0
        L50:
            r6.c()
            r6.f54268a = r2
            return
    }

    public final void c() {
            r2 = this;
            boolean r0 = r2.f54289y
            if (r0 != 0) goto L17
            android.view.View r0 = r2.f54276e
            if (r0 == 0) goto L17
            android.view.ViewParent r0 = r0.getParent()
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L17
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.View r1 = r2.f54276e
            r0.removeView(r1)
        L17:
            boolean r0 = r2.f54289y
            if (r0 == 0) goto L3e
            android.view.ViewGroup r0 = r2.f54272c
            if (r0 == 0) goto L3e
            android.view.View r0 = r2.f54276e
            if (r0 != 0) goto L2e
            android.view.View r0 = new android.view.View
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            r2.f54276e = r0
        L2e:
            android.view.View r0 = r2.f54276e
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L3e
            android.view.ViewGroup r0 = r2.f54272c
            android.view.View r2 = r2.f54276e
            r1 = -1
            r0.addView(r2, r1, r1)
        L3e:
            return
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            boolean r0 = r1 instanceof com.google.android.material.appbar.CollapsingToolbarLayout.b
            return r0
    }

    public final void d() {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f54261L
            if (r0 != 0) goto La
            android.graphics.drawable.Drawable r0 = r2.f54262M
            if (r0 == 0) goto L9
            goto La
        L9:
            return
        La:
            int r0 = r2.getHeight()
            int r1 = r2.f54275d0
            int r0 = r0 + r1
            int r1 = r2.getScrimVisibleHeightTrigger()
            if (r0 >= r1) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            r2.setScrimsShown(r0)
            return
    }

    @Override // android.view.View
    public final void draw(android.graphics.Canvas r7) {
            r6 = this;
            super.draw(r7)
            r6.a()
            android.view.ViewGroup r0 = r6.f54272c
            if (r0 != 0) goto L20
            android.graphics.drawable.Drawable r0 = r6.f54261L
            if (r0 == 0) goto L20
            int r1 = r6.f54263Q
            if (r1 <= 0) goto L20
            android.graphics.drawable.Drawable r0 = r0.mutate()
            int r1 = r6.f54263Q
            r0.setAlpha(r1)
            android.graphics.drawable.Drawable r0 = r6.f54261L
            r0.draw(r7)
        L20:
            boolean r0 = r6.f54289y
            if (r0 == 0) goto L5c
            boolean r0 = r6.f54260H
            if (r0 == 0) goto L5c
            android.view.ViewGroup r0 = r6.f54272c
            rf.c r1 = r6.l
            if (r0 == 0) goto L59
            android.graphics.drawable.Drawable r0 = r6.f54261L
            if (r0 == 0) goto L59
            int r0 = r6.f54263Q
            if (r0 <= 0) goto L59
            int r0 = r6.f54277e0
            r2 = 1
            if (r0 != r2) goto L59
            float r0 = r1.f74991b
            float r2 = r1.f74997e
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L59
            int r0 = r7.save()
            android.graphics.drawable.Drawable r2 = r6.f54261L
            android.graphics.Rect r2 = r2.getBounds()
            android.graphics.Region$Op r3 = android.graphics.Region.Op.DIFFERENCE
            r7.clipRect(r2, r3)
            r1.d(r7)
            r7.restoreToCount(r0)
            goto L5c
        L59:
            r1.d(r7)
        L5c:
            android.graphics.drawable.Drawable r0 = r6.f54262M
            if (r0 == 0) goto L90
            int r0 = r6.f54263Q
            if (r0 <= 0) goto L90
            x2.V r0 = r6.f54279f0
            r1 = 0
            if (r0 == 0) goto L6e
            int r0 = r0.d()
            goto L6f
        L6e:
            r0 = r1
        L6f:
            if (r0 <= 0) goto L90
            android.graphics.drawable.Drawable r2 = r6.f54262M
            int r3 = r6.f54275d0
            int r3 = -r3
            int r4 = r6.getWidth()
            int r5 = r6.f54275d0
            int r0 = r0 - r5
            r2.setBounds(r1, r3, r4, r0)
            android.graphics.drawable.Drawable r0 = r6.f54262M
            android.graphics.drawable.Drawable r0 = r0.mutate()
            int r1 = r6.f54263Q
            r0.setAlpha(r1)
            android.graphics.drawable.Drawable r6 = r6.f54262M
            r6.draw(r7)
        L90:
            return
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(android.graphics.Canvas r7, android.view.View r8, long r9) {
            r6 = this;
            android.graphics.drawable.Drawable r0 = r6.f54261L
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L43
            int r3 = r6.f54263Q
            if (r3 <= 0) goto L43
            android.view.View r3 = r6.f54274d
            if (r3 == 0) goto L14
            if (r3 != r6) goto L11
            goto L14
        L11:
            if (r8 != r3) goto L43
            goto L18
        L14:
            android.view.ViewGroup r3 = r6.f54272c
            if (r8 != r3) goto L43
        L18:
            int r3 = r6.getWidth()
            int r4 = r6.getHeight()
            int r5 = r6.f54277e0
            if (r5 != r1) goto L2e
            if (r8 == 0) goto L2e
            boolean r5 = r6.f54289y
            if (r5 == 0) goto L2e
            int r4 = r8.getBottom()
        L2e:
            r0.setBounds(r2, r2, r3, r4)
            android.graphics.drawable.Drawable r0 = r6.f54261L
            android.graphics.drawable.Drawable r0 = r0.mutate()
            int r3 = r6.f54263Q
            r0.setAlpha(r3)
            android.graphics.drawable.Drawable r0 = r6.f54261L
            r0.draw(r7)
            r0 = r1
            goto L44
        L43:
            r0 = r2
        L44:
            boolean r6 = super.drawChild(r7, r8, r9)
            if (r6 != 0) goto L4e
            if (r0 == 0) goto L4d
            goto L4e
        L4d:
            return r2
        L4e:
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
            r5 = this;
            super.drawableStateChanged()
            int[] r0 = r5.getDrawableState()
            android.graphics.drawable.Drawable r1 = r5.f54262M
            r2 = 0
            if (r1 == 0) goto L17
            boolean r3 = r1.isStateful()
            if (r3 == 0) goto L17
            boolean r1 = r1.setState(r0)
            goto L18
        L17:
            r1 = r2
        L18:
            android.graphics.drawable.Drawable r3 = r5.f54261L
            if (r3 == 0) goto L27
            boolean r4 = r3.isStateful()
            if (r4 == 0) goto L27
            boolean r3 = r3.setState(r0)
            r1 = r1 | r3
        L27:
            rf.c r3 = r5.l
            if (r3 == 0) goto L46
            r3.f74980R = r0
            android.content.res.ColorStateList r0 = r3.f75016o
            if (r0 == 0) goto L37
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L41
        L37:
            android.content.res.ColorStateList r0 = r3.f75014n
            if (r0 == 0) goto L45
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L45
        L41:
            r3.i(r2)
            r2 = 1
        L45:
            r1 = r1 | r2
        L46:
            if (r1 == 0) goto L4b
            r5.invalidate()
        L4b:
            return
    }

    public final void e(boolean r11, int r12, int r13, int r14, int r15) {
            r10 = this;
            boolean r0 = r10.f54289y
            if (r0 == 0) goto Leb
            android.view.View r0 = r10.f54276e
            if (r0 == 0) goto Leb
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            boolean r0 = r0.isAttachedToWindow()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1c
            android.view.View r0 = r10.f54276e
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L1c
            r0 = r1
            goto L1d
        L1c:
            r0 = r2
        L1d:
            r10.f54260H = r0
            if (r0 != 0) goto L23
            if (r11 == 0) goto Leb
        L23:
            int r0 = r10.getLayoutDirection()
            if (r0 != r1) goto L2b
            r0 = r1
            goto L2c
        L2b:
            r0 = r2
        L2c:
            android.view.View r3 = r10.f54274d
            if (r3 == 0) goto L31
            goto L33
        L31:
            android.view.ViewGroup r3 = r10.f54272c
        L33:
            Ye.g r4 = b(r3)
            android.view.ViewGroup$LayoutParams r5 = r3.getLayoutParams()
            com.google.android.material.appbar.CollapsingToolbarLayout$b r5 = (com.google.android.material.appbar.CollapsingToolbarLayout.b) r5
            int r6 = r10.getHeight()
            int r4 = r4.f26971b
            int r6 = r6 - r4
            int r3 = r3.getHeight()
            int r6 = r6 - r3
            int r3 = r5.bottomMargin
            int r6 = r6 - r3
            android.view.View r3 = r10.f54276e
            android.graphics.Rect r4 = r10.f54287k
            p365rf.C6256d.a(r10, r3, r4)
            android.view.ViewGroup r3 = r10.f54272c
            boolean r5 = r3 instanceof androidx.appcompat.widget.Toolbar
            if (r5 == 0) goto L6c
            androidx.appcompat.widget.Toolbar r3 = (androidx.appcompat.widget.Toolbar) r3
            int r2 = r3.getTitleMarginStart()
            int r5 = r3.getTitleMarginEnd()
            int r7 = r3.getTitleMarginTop()
            int r3 = r3.getTitleMarginBottom()
            goto L86
        L6c:
            boolean r5 = r3 instanceof android.widget.Toolbar
            if (r5 == 0) goto L83
            android.widget.Toolbar r3 = (android.widget.Toolbar) r3
            int r2 = r3.getTitleMarginStart()
            int r5 = r3.getTitleMarginEnd()
            int r7 = r3.getTitleMarginTop()
            int r3 = r3.getTitleMarginBottom()
            goto L86
        L83:
            r3 = r2
            r5 = r3
            r7 = r5
        L86:
            int r8 = r4.left
            if (r0 == 0) goto L8c
            r9 = r5
            goto L8d
        L8c:
            r9 = r2
        L8d:
            int r8 = r8 + r9
            int r9 = r4.top
            int r9 = r9 + r6
            int r9 = r9 + r7
            int r7 = r4.right
            if (r0 == 0) goto L97
            goto L98
        L97:
            r2 = r5
        L98:
            int r7 = r7 - r2
            int r2 = r4.bottom
            int r2 = r2 + r6
            int r2 = r2 - r3
            rf.c r3 = r10.l
            android.graphics.Rect r5 = r3.f75003h
            int r6 = r5.left
            if (r6 != r8) goto Lb2
            int r6 = r5.top
            if (r6 != r9) goto Lb2
            int r6 = r5.right
            if (r6 != r7) goto Lb2
            int r6 = r5.bottom
            if (r6 != r2) goto Lb2
            goto Lb7
        Lb2:
            r5.set(r8, r9, r7, r2)
            r3.f74981S = r1
        Lb7:
            if (r0 == 0) goto Lbc
            int r2 = r10.f54282h
            goto Lbe
        Lbc:
            int r2 = r10.f54278f
        Lbe:
            int r4 = r4.top
            int r5 = r10.f54280g
            int r4 = r4 + r5
            int r14 = r14 - r12
            if (r0 == 0) goto Lc9
            int r12 = r10.f54278f
            goto Lcb
        Lc9:
            int r12 = r10.f54282h
        Lcb:
            int r14 = r14 - r12
            int r15 = r15 - r13
            int r10 = r10.f54285j
            int r15 = r15 - r10
            android.graphics.Rect r10 = r3.f75001g
            int r12 = r10.left
            if (r12 != r2) goto Le3
            int r12 = r10.top
            if (r12 != r4) goto Le3
            int r12 = r10.right
            if (r12 != r14) goto Le3
            int r12 = r10.bottom
            if (r12 != r15) goto Le3
            goto Le8
        Le3:
            r10.set(r2, r4, r14, r15)
            r3.f74981S = r1
        Le8:
            r3.i(r11)
        Leb:
            return
    }

    public final void f() {
            r2 = this;
            android.view.ViewGroup r0 = r2.f54272c
            if (r0 == 0) goto L2e
            boolean r0 = r2.f54289y
            if (r0 == 0) goto L2e
            rf.c r0 = r2.l
            java.lang.CharSequence r0 = r0.f74969G
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L2e
            android.view.ViewGroup r0 = r2.f54272c
            boolean r1 = r0 instanceof androidx.appcompat.widget.Toolbar
            if (r1 == 0) goto L1f
            androidx.appcompat.widget.Toolbar r0 = (androidx.appcompat.widget.Toolbar) r0
            java.lang.CharSequence r0 = r0.getTitle()
            goto L2b
        L1f:
            boolean r1 = r0 instanceof android.widget.Toolbar
            if (r1 == 0) goto L2a
            android.widget.Toolbar r0 = (android.widget.Toolbar) r0
            java.lang.CharSequence r0 = r0.getTitle()
            goto L2b
        L2a:
            r0 = 0
        L2b:
            r2.setTitle(r0)
        L2e:
            return
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r1 = this;
            com.google.android.material.appbar.CollapsingToolbarLayout$b r1 = new com.google.android.material.appbar.CollapsingToolbarLayout$b
            r0 = -1
            r1.<init>(r0, r0)
            r0 = 0
            r1.f54291a = r0
            r0 = 1056964608(0x3f000000, float:0.5)
            r1.f54292b = r0
            return r1
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final android.widget.FrameLayout.LayoutParams generateDefaultLayoutParams() {
            r1 = this;
            com.google.android.material.appbar.CollapsingToolbarLayout$b r1 = new com.google.android.material.appbar.CollapsingToolbarLayout$b
            r0 = -1
            r1.<init>(r0, r0)
            r0 = 0
            r1.f54291a = r0
            r0 = 1056964608(0x3f000000, float:0.5)
            r1.f54292b = r0
            return r1
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r1) {
            r0 = this;
            android.widget.FrameLayout$LayoutParams r0 = r0.generateLayoutParams(r1)
            return r0
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            com.google.android.material.appbar.CollapsingToolbarLayout$b r0 = new com.google.android.material.appbar.CollapsingToolbarLayout$b
            r0.<init>(r1)
            r1 = 0
            r0.f54291a = r1
            r1 = 1056964608(0x3f000000, float:0.5)
            r0.f54292b = r1
            return r0
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final android.widget.FrameLayout.LayoutParams generateLayoutParams(android.util.AttributeSet r5) {
            r4 = this;
            com.google.android.material.appbar.CollapsingToolbarLayout$b r0 = new com.google.android.material.appbar.CollapsingToolbarLayout$b
            android.content.Context r4 = r4.getContext()
            r0.<init>(r4, r5)
            r1 = 0
            r0.f54291a = r1
            r2 = 1056964608(0x3f000000, float:0.5)
            r0.f54292b = r2
            int[] r3 = We.a.f25045o
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r3)
            int r5 = r4.getInt(r1, r1)
            r0.f54291a = r5
            r5 = 1
            float r5 = r4.getFloat(r5, r2)
            r0.f54292b = r5
            r4.recycle()
            return r0
    }

    public int getCollapsedTitleGravity() {
            r0 = this;
            rf.c r0 = r0.l
            int r0 = r0.f75009k
            return r0
    }

    public float getCollapsedTitleTextSize() {
            r0 = this;
            rf.c r0 = r0.l
            float r0 = r0.f75012m
            return r0
    }

    public android.graphics.Typeface getCollapsedTitleTypeface() {
            r0 = this;
            rf.c r0 = r0.l
            android.graphics.Typeface r0 = r0.w
            if (r0 == 0) goto L7
            return r0
        L7:
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT
            return r0
    }

    public android.graphics.drawable.Drawable getContentScrim() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f54261L
            return r0
    }

    public int getExpandedTitleGravity() {
            r0 = this;
            rf.c r0 = r0.l
            int r0 = r0.f75007j
            return r0
    }

    public int getExpandedTitleMarginBottom() {
            r0 = this;
            int r0 = r0.f54285j
            return r0
    }

    public int getExpandedTitleMarginEnd() {
            r0 = this;
            int r0 = r0.f54282h
            return r0
    }

    public int getExpandedTitleMarginStart() {
            r0 = this;
            int r0 = r0.f54278f
            return r0
    }

    public int getExpandedTitleMarginTop() {
            r0 = this;
            int r0 = r0.f54280g
            return r0
    }

    public float getExpandedTitleTextSize() {
            r0 = this;
            rf.c r0 = r0.l
            float r0 = r0.l
            return r0
    }

    public android.graphics.Typeface getExpandedTitleTypeface() {
            r0 = this;
            rf.c r0 = r0.l
            android.graphics.Typeface r0 = r0.f75029z
            if (r0 == 0) goto L7
            return r0
        L7:
            android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT
            return r0
    }

    public int getHyphenationFrequency() {
            r0 = this;
            rf.c r0 = r0.l
            int r0 = r0.f75021q0
            return r0
    }

    public int getLineCount() {
            r0 = this;
            rf.c r0 = r0.l
            android.text.StaticLayout r0 = r0.f75006i0
            if (r0 == 0) goto Lb
            int r0 = r0.getLineCount()
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public float getLineSpacingAdd() {
            r0 = this;
            rf.c r0 = r0.l
            android.text.StaticLayout r0 = r0.f75006i0
            float r0 = r0.getSpacingAdd()
            return r0
    }

    public float getLineSpacingMultiplier() {
            r0 = this;
            rf.c r0 = r0.l
            android.text.StaticLayout r0 = r0.f75006i0
            float r0 = r0.getSpacingMultiplier()
            return r0
    }

    public int getMaxLines() {
            r0 = this;
            rf.c r0 = r0.l
            int r0 = r0.f75015n0
            return r0
    }

    public int getScrimAlpha() {
            r0 = this;
            int r0 = r0.f54263Q
            return r0
    }

    public long getScrimAnimationDuration() {
            r2 = this;
            long r0 = r2.f54266V
            return r0
    }

    public int getScrimVisibleHeightTrigger() {
            r2 = this;
            int r0 = r2.f54271b0
            if (r0 < 0) goto Lb
            int r1 = r2.f54281g0
            int r0 = r0 + r1
            int r2 = r2.f54284i0
            int r0 = r0 + r2
            return r0
        Lb:
            x2.V r0 = r2.f54279f0
            if (r0 == 0) goto L14
            int r0 = r0.d()
            goto L15
        L14:
            r0 = 0
        L15:
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = r2.getMinimumHeight()
            if (r1 <= 0) goto L29
            int r1 = r1 * 2
            int r1 = r1 + r0
            int r2 = r2.getHeight()
            int r2 = java.lang.Math.min(r1, r2)
            return r2
        L29:
            int r2 = r2.getHeight()
            int r2 = r2 / 3
            return r2
    }

    public android.graphics.drawable.Drawable getStatusBarScrim() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f54262M
            return r0
    }

    public java.lang.CharSequence getTitle() {
            r1 = this;
            boolean r0 = r1.f54289y
            if (r0 == 0) goto L9
            rf.c r1 = r1.l
            java.lang.CharSequence r1 = r1.f74969G
            return r1
        L9:
            r1 = 0
            return r1
    }

    public int getTitleCollapseMode() {
            r0 = this;
            int r0 = r0.f54277e0
            return r0
    }

    public android.animation.TimeInterpolator getTitlePositionInterpolator() {
            r0 = this;
            rf.c r0 = r0.l
            android.animation.TimeInterpolator r0 = r0.f74984V
            return r0
    }

    public android.text.TextUtils.TruncateAt getTitleTextEllipsize() {
            r0 = this;
            rf.c r0 = r0.l
            android.text.TextUtils$TruncateAt r0 = r0.f74968F
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r3 = this;
            super.onAttachedToWindow()
            android.view.ViewParent r0 = r3.getParent()
            boolean r1 = r0 instanceof com.google.android.material.appbar.AppBarLayout
            if (r1 == 0) goto L32
            com.google.android.material.appbar.AppBarLayout r0 = (com.google.android.material.appbar.AppBarLayout) r0
            int r1 = r3.f54277e0
            r2 = 1
            if (r1 != r2) goto L16
            r1 = 0
            r0.setLiftOnScroll(r1)
        L16:
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            boolean r1 = r0.getFitsSystemWindows()
            r3.setFitsSystemWindows(r1)
            com.google.android.material.appbar.CollapsingToolbarLayout$c r1 = r3.f54273c0
            if (r1 != 0) goto L2a
            com.google.android.material.appbar.CollapsingToolbarLayout$c r1 = new com.google.android.material.appbar.CollapsingToolbarLayout$c
            r1.<init>(r3)
            r3.f54273c0 = r1
        L2a:
            com.google.android.material.appbar.CollapsingToolbarLayout$c r1 = r3.f54273c0
            r0.a(r1)
            x2.E.c.b(r3)
        L32:
            return
    }

    @Override // android.view.View
    public final void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            super.onConfigurationChanged(r1)
            rf.c r0 = r0.l
            r0.h(r1)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r3 = this;
            android.view.ViewParent r0 = r3.getParent()
            com.google.android.material.appbar.CollapsingToolbarLayout$c r1 = r3.f54273c0
            if (r1 == 0) goto L15
            boolean r2 = r0 instanceof com.google.android.material.appbar.AppBarLayout
            if (r2 == 0) goto L15
            com.google.android.material.appbar.AppBarLayout r0 = (com.google.android.material.appbar.AppBarLayout) r0
            java.util.ArrayList r0 = r0.f54240h
            if (r0 == 0) goto L15
            r0.remove(r1)
        L15:
            super.onDetachedFromWindow()
            return
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
            r5 = this;
            super.onLayout(r6, r7, r8, r9, r10)
            x2.V r6 = r5.f54279f0
            r0 = 0
            if (r6 == 0) goto L2b
            int r6 = r6.d()
            int r1 = r5.getChildCount()
            r2 = r0
        L11:
            if (r2 >= r1) goto L2b
            android.view.View r3 = r5.getChildAt(r2)
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            boolean r4 = r3.getFitsSystemWindows()
            if (r4 != 0) goto L28
            int r4 = r3.getTop()
            if (r4 >= r6) goto L28
            r3.offsetTopAndBottom(r6)
        L28:
            int r2 = r2 + 1
            goto L11
        L2b:
            int r6 = r5.getChildCount()
            r1 = r0
        L30:
            if (r1 >= r6) goto L4b
            android.view.View r2 = r5.getChildAt(r1)
            Ye.g r2 = b(r2)
            android.view.View r3 = r2.f26970a
            int r4 = r3.getTop()
            r2.f26971b = r4
            int r3 = r3.getLeft()
            r2.f26972c = r3
            int r1 = r1 + 1
            goto L30
        L4b:
            r6 = 0
            r5.e(r6, r7, r8, r9, r10)
            r5.f()
            r5.d()
            int r6 = r5.getChildCount()
        L59:
            if (r0 >= r6) goto L69
            android.view.View r7 = r5.getChildAt(r0)
            Ye.g r7 = b(r7)
            r7.a()
            int r0 = r0 + 1
            goto L59
        L69:
            return
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r10, int r11) {
            r9 = this;
            r9.a()
            super.onMeasure(r10, r11)
            int r11 = android.view.View.MeasureSpec.getMode(r11)
            x2.V r0 = r9.f54279f0
            if (r0 == 0) goto L13
            int r0 = r0.d()
            goto L14
        L13:
            r0 = 0
        L14:
            r1 = 1073741824(0x40000000, float:2.0)
            if (r11 == 0) goto L1c
            boolean r11 = r9.f54283h0
            if (r11 == 0) goto L2c
        L1c:
            if (r0 <= 0) goto L2c
            r9.f54281g0 = r0
            int r11 = r9.getMeasuredHeight()
            int r11 = r11 + r0
            int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r11, r1)
            super.onMeasure(r10, r11)
        L2c:
            boolean r11 = r9.f54286j0
            if (r11 == 0) goto L7f
            rf.c r11 = r9.l
            int r0 = r11.f75015n0
            r2 = 1
            if (r0 <= r2) goto L7f
            r9.f()
            int r7 = r9.getMeasuredWidth()
            int r8 = r9.getMeasuredHeight()
            r5 = 0
            r6 = 0
            r4 = 1
            r3 = r9
            r3.e(r4, r5, r6, r7, r8)
            int r9 = r11.f75018p
            if (r9 <= r2) goto L80
            android.text.TextPaint r0 = r11.f74983U
            float r4 = r11.l
            r0.setTextSize(r4)
            android.graphics.Typeface r4 = r11.f75029z
            r0.setTypeface(r4)
            float r11 = r11.f75002g0
            r0.setLetterSpacing(r11)
            float r11 = r0.ascent()
            float r11 = -r11
            float r0 = r0.descent()
            float r0 = r0 + r11
            int r11 = java.lang.Math.round(r0)
            int r9 = r9 - r2
            int r9 = r9 * r11
            r3.f54284i0 = r9
            int r9 = r3.getMeasuredHeight()
            int r11 = r3.f54284i0
            int r9 = r9 + r11
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r1)
            super.onMeasure(r10, r9)
            goto L80
        L7f:
            r3 = r9
        L80:
            android.view.ViewGroup r9 = r3.f54272c
            if (r9 == 0) goto Lc4
            android.view.View r10 = r3.f54274d
            if (r10 == 0) goto La8
            if (r10 != r3) goto L8b
            goto La8
        L8b:
            android.view.ViewGroup$LayoutParams r9 = r10.getLayoutParams()
            boolean r11 = r9 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r11 == 0) goto La0
            android.view.ViewGroup$MarginLayoutParams r9 = (android.view.ViewGroup.MarginLayoutParams) r9
            int r10 = r10.getMeasuredHeight()
            int r11 = r9.topMargin
            int r10 = r10 + r11
            int r9 = r9.bottomMargin
            int r10 = r10 + r9
            goto La4
        La0:
            int r10 = r10.getMeasuredHeight()
        La4:
            r3.setMinimumHeight(r10)
            return
        La8:
            android.view.ViewGroup$LayoutParams r10 = r9.getLayoutParams()
            boolean r11 = r10 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r11 == 0) goto Lbd
            android.view.ViewGroup$MarginLayoutParams r10 = (android.view.ViewGroup.MarginLayoutParams) r10
            int r9 = r9.getMeasuredHeight()
            int r11 = r10.topMargin
            int r9 = r9 + r11
            int r10 = r10.bottomMargin
            int r9 = r9 + r10
            goto Lc1
        Lbd:
            int r9 = r9.getMeasuredHeight()
        Lc1:
            r3.setMinimumHeight(r9)
        Lc4:
            return
    }

    @Override // android.view.View
    public final void onSizeChanged(int r3, int r4, int r5, int r6) {
            r2 = this;
            super.onSizeChanged(r3, r4, r5, r6)
            android.graphics.drawable.Drawable r5 = r2.f54261L
            if (r5 == 0) goto L1c
            android.view.ViewGroup r6 = r2.f54272c
            int r0 = r2.f54277e0
            r1 = 1
            if (r0 != r1) goto L18
            if (r6 == 0) goto L18
            boolean r2 = r2.f54289y
            if (r2 == 0) goto L18
            int r4 = r6.getBottom()
        L18:
            r2 = 0
            r5.setBounds(r2, r2, r3, r4)
        L1c:
            return
    }

    public void setCollapsedTitleGravity(int r1) {
            r0 = this;
            rf.c r0 = r0.l
            r0.l(r1)
            return
    }

    public void setCollapsedTitleTextAppearance(int r1) {
            r0 = this;
            rf.c r0 = r0.l
            r0.k(r1)
            return
    }

    public void setCollapsedTitleTextColor(int r1) {
            r0 = this;
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.setCollapsedTitleTextColor(r1)
            return
    }

    public void setCollapsedTitleTextColor(android.content.res.ColorStateList r2) {
            r1 = this;
            rf.c r1 = r1.l
            android.content.res.ColorStateList r0 = r1.f75016o
            if (r0 == r2) goto Lc
            r1.f75016o = r2
            r2 = 0
            r1.i(r2)
        Lc:
            return
    }

    public void setCollapsedTitleTextSize(float r2) {
            r1 = this;
            rf.c r1 = r1.l
            float r0 = r1.f75012m
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le
            r1.f75012m = r2
            r2 = 0
            r1.i(r2)
        Le:
            return
    }

    public void setCollapsedTitleTypeface(android.graphics.Typeface r1) {
            r0 = this;
            rf.c r0 = r0.l
            boolean r1 = r0.m(r1)
            if (r1 == 0) goto Lc
            r1 = 0
            r0.i(r1)
        Lc:
            return
    }

    public void setContentScrim(android.graphics.drawable.Drawable r6) {
            r5 = this;
            android.graphics.drawable.Drawable r0 = r5.f54261L
            if (r0 == r6) goto L42
            r1 = 0
            if (r0 == 0) goto La
            r0.setCallback(r1)
        La:
            if (r6 == 0) goto L10
            android.graphics.drawable.Drawable r1 = r6.mutate()
        L10:
            r5.f54261L = r1
            if (r1 == 0) goto L3d
            int r6 = r5.getWidth()
            int r0 = r5.getHeight()
            android.view.ViewGroup r2 = r5.f54272c
            int r3 = r5.f54277e0
            r4 = 1
            if (r3 != r4) goto L2d
            if (r2 == 0) goto L2d
            boolean r3 = r5.f54289y
            if (r3 == 0) goto L2d
            int r0 = r2.getBottom()
        L2d:
            r2 = 0
            r1.setBounds(r2, r2, r6, r0)
            android.graphics.drawable.Drawable r6 = r5.f54261L
            r6.setCallback(r5)
            android.graphics.drawable.Drawable r6 = r5.f54261L
            int r0 = r5.f54263Q
            r6.setAlpha(r0)
        L3d:
            java.util.WeakHashMap<android.view.View, x2.Q> r6 = p468x2.E.f82782a
            r5.postInvalidateOnAnimation()
        L42:
            return
    }

    public void setContentScrimColor(int r2) {
            r1 = this;
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r2)
            r1.setContentScrim(r0)
            return
    }

    public void setContentScrimResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            r1.setContentScrim(r2)
            return
    }

    public void setExpandedTitleColor(int r1) {
            r0 = this;
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.setExpandedTitleTextColor(r1)
            return
    }

    public void setExpandedTitleGravity(int r2) {
            r1 = this;
            rf.c r1 = r1.l
            int r0 = r1.f75007j
            if (r0 == r2) goto Lc
            r1.f75007j = r2
            r2 = 0
            r1.i(r2)
        Lc:
            return
    }

    public void setExpandedTitleMarginBottom(int r1) {
            r0 = this;
            r0.f54285j = r1
            r0.requestLayout()
            return
    }

    public void setExpandedTitleMarginEnd(int r1) {
            r0 = this;
            r0.f54282h = r1
            r0.requestLayout()
            return
    }

    public void setExpandedTitleMarginStart(int r1) {
            r0 = this;
            r0.f54278f = r1
            r0.requestLayout()
            return
    }

    public void setExpandedTitleMarginTop(int r1) {
            r0 = this;
            r0.f54280g = r1
            r0.requestLayout()
            return
    }

    public void setExpandedTitleTextAppearance(int r1) {
            r0 = this;
            rf.c r0 = r0.l
            r0.n(r1)
            return
    }

    public void setExpandedTitleTextColor(android.content.res.ColorStateList r2) {
            r1 = this;
            rf.c r1 = r1.l
            android.content.res.ColorStateList r0 = r1.f75014n
            if (r0 == r2) goto Lc
            r1.f75014n = r2
            r2 = 0
            r1.i(r2)
        Lc:
            return
    }

    public void setExpandedTitleTextSize(float r2) {
            r1 = this;
            rf.c r1 = r1.l
            float r0 = r1.l
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le
            r1.l = r2
            r2 = 0
            r1.i(r2)
        Le:
            return
    }

    public void setExpandedTitleTypeface(android.graphics.Typeface r1) {
            r0 = this;
            rf.c r0 = r0.l
            boolean r1 = r0.o(r1)
            if (r1 == 0) goto Lc
            r1 = 0
            r0.i(r1)
        Lc:
            return
    }

    public void setExtraMultilineHeightEnabled(boolean r1) {
            r0 = this;
            r0.f54286j0 = r1
            return
    }

    public void setForceApplySystemWindowInsetTop(boolean r1) {
            r0 = this;
            r0.f54283h0 = r1
            return
    }

    public void setHyphenationFrequency(int r1) {
            r0 = this;
            rf.c r0 = r0.l
            r0.f75021q0 = r1
            return
    }

    public void setLineSpacingAdd(float r1) {
            r0 = this;
            rf.c r0 = r0.l
            r0.f75017o0 = r1
            return
    }

    public void setLineSpacingMultiplier(float r1) {
            r0 = this;
            rf.c r0 = r0.l
            r0.f75019p0 = r1
            return
    }

    public void setMaxLines(int r2) {
            r1 = this;
            rf.c r1 = r1.l
            int r0 = r1.f75015n0
            if (r2 == r0) goto L16
            r1.f75015n0 = r2
            android.graphics.Bitmap r2 = r1.f74973K
            if (r2 == 0) goto L12
            r2.recycle()
            r2 = 0
            r1.f74973K = r2
        L12:
            r2 = 0
            r1.i(r2)
        L16:
            return
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean r1) {
            r0 = this;
            rf.c r0 = r0.l
            r0.f74972J = r1
            return
    }

    public void setScrimAlpha(int r3) {
            r2 = this;
            int r0 = r2.f54263Q
            if (r3 == r0) goto L18
            android.graphics.drawable.Drawable r0 = r2.f54261L
            if (r0 == 0) goto L11
            android.view.ViewGroup r0 = r2.f54272c
            if (r0 == 0) goto L11
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r0.postInvalidateOnAnimation()
        L11:
            r2.f54263Q = r3
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            r2.postInvalidateOnAnimation()
        L18:
            return
    }

    public void setScrimAnimationDuration(long r1) {
            r0 = this;
            r0.f54266V = r1
            return
    }

    public void setScrimVisibleHeightTrigger(int r2) {
            r1 = this;
            int r0 = r1.f54271b0
            if (r0 == r2) goto L9
            r1.f54271b0 = r2
            r1.d()
        L9:
            return
    }

    public void setScrimsShown(boolean r5) {
            r4 = this;
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r0 = r4.isLaidOut()
            r1 = 0
            if (r0 == 0) goto L11
            boolean r0 = r4.isInEditMode()
            if (r0 != 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = r1
        L12:
            boolean r2 = r4.f54264T
            if (r2 == r5) goto L6d
            r2 = 255(0xff, float:3.57E-43)
            if (r0 == 0) goto L65
            if (r5 == 0) goto L1d
            r1 = r2
        L1d:
            r4.a()
            android.animation.ValueAnimator r0 = r4.f54265U
            if (r0 != 0) goto L42
            android.animation.ValueAnimator r0 = new android.animation.ValueAnimator
            r0.<init>()
            r4.f54265U = r0
            int r2 = r4.f54263Q
            if (r1 <= r2) goto L32
            android.animation.TimeInterpolator r2 = r4.f54267W
            goto L34
        L32:
            android.animation.TimeInterpolator r2 = r4.f54269a0
        L34:
            r0.setInterpolator(r2)
            android.animation.ValueAnimator r0 = r4.f54265U
            Ye.c r2 = new Ye.c
            r2.<init>(r4)
            r0.addUpdateListener(r2)
            goto L4d
        L42:
            boolean r0 = r0.isRunning()
            if (r0 == 0) goto L4d
            android.animation.ValueAnimator r0 = r4.f54265U
            r0.cancel()
        L4d:
            android.animation.ValueAnimator r0 = r4.f54265U
            long r2 = r4.f54266V
            r0.setDuration(r2)
            android.animation.ValueAnimator r0 = r4.f54265U
            int r2 = r4.f54263Q
            int[] r1 = new int[]{r2, r1}
            r0.setIntValues(r1)
            android.animation.ValueAnimator r0 = r4.f54265U
            r0.start()
            goto L6b
        L65:
            if (r5 == 0) goto L68
            r1 = r2
        L68:
            r4.setScrimAlpha(r1)
        L6b:
            r4.f54264T = r5
        L6d:
            return
    }

    public void setStaticLayoutBuilderConfigurer(com.google.android.material.appbar.CollapsingToolbarLayout.d r1) {
            r0 = this;
            rf.c r0 = r0.l
            if (r1 == 0) goto L9
            r1 = 1
            r0.i(r1)
            return
        L9:
            r0.getClass()
            return
    }

    public void setStatusBarScrim(android.graphics.drawable.Drawable r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f54262M
            if (r0 == r3) goto L4e
            r1 = 0
            if (r0 == 0) goto La
            r0.setCallback(r1)
        La:
            if (r3 == 0) goto L10
            android.graphics.drawable.Drawable r1 = r3.mutate()
        L10:
            r2.f54262M = r1
            if (r1 == 0) goto L49
            boolean r3 = r1.isStateful()
            if (r3 == 0) goto L23
            android.graphics.drawable.Drawable r3 = r2.f54262M
            int[] r0 = r2.getDrawableState()
            r3.setState(r0)
        L23:
            android.graphics.drawable.Drawable r3 = r2.f54262M
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r2.getLayoutDirection()
            r3.setLayoutDirection(r0)
            android.graphics.drawable.Drawable r3 = r2.f54262M
            int r0 = r2.getVisibility()
            r1 = 0
            if (r0 != 0) goto L39
            r0 = 1
            goto L3a
        L39:
            r0 = r1
        L3a:
            r3.setVisible(r0, r1)
            android.graphics.drawable.Drawable r3 = r2.f54262M
            r3.setCallback(r2)
            android.graphics.drawable.Drawable r3 = r2.f54262M
            int r0 = r2.f54263Q
            r3.setAlpha(r0)
        L49:
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            r2.postInvalidateOnAnimation()
        L4e:
            return
    }

    public void setStatusBarScrimColor(int r2) {
            r1 = this;
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r2)
            r1.setStatusBarScrim(r0)
            return
    }

    public void setStatusBarScrimResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            r1.setStatusBarScrim(r2)
            return
    }

    public void setTitle(java.lang.CharSequence r3) {
            r2 = this;
            rf.c r0 = r2.l
            if (r3 == 0) goto Lc
            java.lang.CharSequence r1 = r0.f74969G
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            if (r1 != 0) goto L1e
        Lc:
            r0.f74969G = r3
            r3 = 0
            r0.f74970H = r3
            android.graphics.Bitmap r1 = r0.f74973K
            if (r1 == 0) goto L1a
            r1.recycle()
            r0.f74973K = r3
        L1a:
            r3 = 0
            r0.i(r3)
        L1e:
            java.lang.CharSequence r3 = r2.getTitle()
            r2.setContentDescription(r3)
            return
    }

    public void setTitleCollapseMode(int r5) {
            r4 = this;
            r4.f54277e0 = r5
            r0 = 0
            r1 = 1
            if (r5 != r1) goto L8
            r5 = r1
            goto L9
        L8:
            r5 = r0
        L9:
            rf.c r2 = r4.l
            r2.f74993c = r5
            android.view.ViewParent r2 = r4.getParent()
            boolean r3 = r2 instanceof com.google.android.material.appbar.AppBarLayout
            if (r3 == 0) goto L1e
            com.google.android.material.appbar.AppBarLayout r2 = (com.google.android.material.appbar.AppBarLayout) r2
            int r3 = r4.f54277e0
            if (r3 != r1) goto L1e
            r2.setLiftOnScroll(r0)
        L1e:
            if (r5 == 0) goto L2b
            android.graphics.drawable.Drawable r5 = r4.f54261L
            if (r5 != 0) goto L2b
            int r5 = r4.getDefaultContentScrimColorForTitleCollapseFadeMode()
            r4.setContentScrimColor(r5)
        L2b:
            return
    }

    public void setTitleEllipsize(android.text.TextUtils.TruncateAt r1) {
            r0 = this;
            rf.c r0 = r0.l
            r0.f74968F = r1
            r1 = 0
            r0.i(r1)
            return
    }

    public void setTitleEnabled(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54289y
            if (r2 == r0) goto L13
            r1.f54289y = r2
            java.lang.CharSequence r2 = r1.getTitle()
            r1.setContentDescription(r2)
            r1.c()
            r1.requestLayout()
        L13:
            return
    }

    public void setTitlePositionInterpolator(android.animation.TimeInterpolator r1) {
            r0 = this;
            rf.c r0 = r0.l
            r0.f74984V = r1
            r1 = 0
            r0.i(r1)
            return
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
            r2 = this;
            super.setVisibility(r3)
            r0 = 0
            if (r3 != 0) goto L8
            r3 = 1
            goto L9
        L8:
            r3 = r0
        L9:
            android.graphics.drawable.Drawable r1 = r2.f54262M
            if (r1 == 0) goto L18
            boolean r1 = r1.isVisible()
            if (r1 == r3) goto L18
            android.graphics.drawable.Drawable r1 = r2.f54262M
            r1.setVisible(r3, r0)
        L18:
            android.graphics.drawable.Drawable r1 = r2.f54261L
            if (r1 == 0) goto L27
            boolean r1 = r1.isVisible()
            if (r1 == r3) goto L27
            android.graphics.drawable.Drawable r2 = r2.f54261L
            r2.setVisible(r3, r0)
        L27:
            return
    }

    @Override // android.view.View
    public final boolean verifyDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            boolean r0 = super.verifyDrawable(r2)
            if (r0 != 0) goto L11
            android.graphics.drawable.Drawable r0 = r1.f54261L
            if (r2 == r0) goto L11
            android.graphics.drawable.Drawable r1 = r1.f54262M
            if (r2 != r1) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }
}
