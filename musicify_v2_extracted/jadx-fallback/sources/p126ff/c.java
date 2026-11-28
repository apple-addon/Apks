package p126ff;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final double f58120y = 0.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.card.MaterialCardView f58121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.Rect f58122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bf.g f58123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bf.g f58124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f58125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f58126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f58127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f58128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.graphics.drawable.Drawable f58129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.graphics.drawable.Drawable f58130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.content.res.ColorStateList f58131k;
    public android.content.res.ColorStateList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bf.j f58132m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public android.content.res.ColorStateList f58133n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public android.graphics.drawable.RippleDrawable f58134o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public android.graphics.drawable.LayerDrawable f58135p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Bf.g f58136q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f58137r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f58138s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public android.animation.ValueAnimator f58139t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final android.animation.TimeInterpolator f58140u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f58141v;
    public final int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f58142x;

    static {
            r0 = 4631530004285489152(0x4046800000000000, double:45.0)
            double r0 = java.lang.Math.toRadians(r0)
            double r0 = java.lang.Math.cos(r0)
            p126ff.c.f58120y = r0
            return
    }

    public c(com.google.android.material.card.MaterialCardView r6, android.util.AttributeSet r7, int r8) {
            r5 = this;
            r5.<init>()
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r5.f58122b = r0
            r0 = 0
            r5.f58137r = r0
            r0 = 0
            r5.f58142x = r0
            r5.f58121a = r6
            Bf.g r1 = new Bf.g
            android.content.Context r2 = r6.getContext()
            r3 = 2132084133(0x7f1505a5, float:1.9808428E38)
            r1.<init>(r2, r7, r8, r3)
            r5.f58123c = r1
            android.content.Context r2 = r6.getContext()
            r1.k(r2)
            r1.p()
            Bf.g$b r1 = r1.f1316a
            Bf.j r1 = r1.f1329a
            Bf.j$a r1 = r1.g()
            android.content.Context r2 = r6.getContext()
            int[] r3 = We.a.f25039h
            r4 = 2132083087(0x7f15018f, float:1.9806306E38)
            android.content.res.TypedArray r7 = r2.obtainStyledAttributes(r7, r3, r8, r4)
            r8 = 3
            boolean r2 = r7.hasValue(r8)
            if (r2 == 0) goto L4d
            float r8 = r7.getDimension(r8, r0)
            r1.c(r8)
        L4d:
            Bf.g r8 = new Bf.g
            r8.<init>()
            r5.f58124d = r8
            Bf.j r8 = r1.a()
            r5.h(r8)
            android.content.Context r8 = r6.getContext()
            android.view.animation.LinearInterpolator r0 = Xe.b.f26355a
            r1 = 2130969622(0x7f040416, float:1.7547931E38)
            android.animation.TimeInterpolator r8 = p404tf.k.d(r8, r1, r0)
            r5.f58140u = r8
            android.content.Context r8 = r6.getContext()
            r0 = 2130969612(0x7f04040c, float:1.754791E38)
            r1 = 300(0x12c, float:4.2E-43)
            int r8 = p404tf.k.c(r8, r0, r1)
            r5.f58141v = r8
            android.content.Context r6 = r6.getContext()
            r8 = 2130969611(0x7f04040b, float:1.7547909E38)
            int r6 = p404tf.k.c(r6, r8, r1)
            r5.w = r6
            r7.recycle()
            return
    }

    public static float b(Bf.d r4, float r5) {
            boolean r0 = r4 instanceof Bf.i
            if (r0 == 0) goto Ld
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r2 = p126ff.c.f58120y
            double r0 = r0 - r2
            double r4 = (double) r5
            double r0 = r0 * r4
            float r4 = (float) r0
            return r4
        Ld:
            boolean r4 = r4 instanceof Bf.e
            if (r4 == 0) goto L15
            r4 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r4
            return r5
        L15:
            r4 = 0
            return r4
    }

    public final float a() {
            r5 = this;
            Bf.j r0 = r5.f58132m
            Bf.d r0 = r0.f1348a
            Bf.g r1 = r5.f58123c
            float r2 = r1.i()
            float r0 = b(r0, r2)
            Bf.j r2 = r5.f58132m
            Bf.d r2 = r2.f1349b
            Bf.g$b r3 = r1.f1316a
            Bf.j r3 = r3.f1329a
            Bf.c r3 = r3.f1353f
            android.graphics.RectF r4 = r1.g()
            float r3 = r3.a(r4)
            float r2 = b(r2, r3)
            float r0 = java.lang.Math.max(r0, r2)
            Bf.j r2 = r5.f58132m
            Bf.d r2 = r2.f1350c
            Bf.g$b r3 = r1.f1316a
            Bf.j r3 = r3.f1329a
            Bf.c r3 = r3.f1354g
            android.graphics.RectF r4 = r1.g()
            float r3 = r3.a(r4)
            float r2 = b(r2, r3)
            Bf.j r5 = r5.f58132m
            Bf.d r5 = r5.f1351d
            Bf.g$b r3 = r1.f1316a
            Bf.j r3 = r3.f1329a
            Bf.c r3 = r3.f1355h
            android.graphics.RectF r1 = r1.g()
            float r1 = r3.a(r1)
            float r5 = b(r5, r1)
            float r5 = java.lang.Math.max(r2, r5)
            float r5 = java.lang.Math.max(r0, r5)
            return r5
    }

    public final android.graphics.drawable.LayerDrawable c() {
            r7 = this;
            r0 = 2
            android.graphics.drawable.RippleDrawable r1 = r7.f58134o
            if (r1 != 0) goto L1a
            Bf.g r1 = new Bf.g
            Bf.j r2 = r7.f58132m
            r1.<init>(r2)
            r7.f58136q = r1
            android.graphics.drawable.RippleDrawable r1 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r2 = r7.f58131k
            Bf.g r3 = r7.f58136q
            r4 = 0
            r1.<init>(r2, r4, r3)
            r7.f58134o = r1
        L1a:
            android.graphics.drawable.LayerDrawable r1 = r7.f58135p
            if (r1 != 0) goto L3c
            android.graphics.drawable.LayerDrawable r1 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.RippleDrawable r2 = r7.f58134o
            Bf.g r3 = r7.f58124d
            android.graphics.drawable.Drawable r4 = r7.f58130j
            r5 = 3
            android.graphics.drawable.Drawable[] r5 = new android.graphics.drawable.Drawable[r5]
            r6 = 0
            r5[r6] = r2
            r2 = 1
            r5[r2] = r3
            r5[r0] = r4
            r1.<init>(r5)
            r7.f58135p = r1
            r2 = 2131363844(0x7f0a0804, float:1.8347508E38)
            r1.setId(r0, r2)
        L3c:
            android.graphics.drawable.LayerDrawable r7 = r7.f58135p
            return r7
    }

    public final p126ff.b d(android.graphics.drawable.Drawable r9) {
            r8 = this;
            com.google.android.material.card.MaterialCardView r0 = r8.f58121a
            boolean r1 = r0.getUseCompatPadding()
            if (r1 == 0) goto L3b
            float r1 = r0.getMaxCardElevation()
            r2 = 1069547520(0x3fc00000, float:1.5)
            float r1 = r1 * r2
            boolean r2 = r8.i()
            r3 = 0
            if (r2 == 0) goto L1b
            float r2 = r8.a()
            goto L1c
        L1b:
            r2 = r3
        L1c:
            float r1 = r1 + r2
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            int r1 = (int) r1
            float r0 = r0.getMaxCardElevation()
            boolean r2 = r8.i()
            if (r2 == 0) goto L31
            float r3 = r8.a()
        L31:
            float r0 = r0 + r3
            double r2 = (double) r0
            double r2 = java.lang.Math.ceil(r2)
            int r8 = (int) r2
            r4 = r8
            r5 = r1
            goto L3e
        L3b:
            r1 = 0
            r4 = r1
            r5 = r4
        L3e:
            ff.b r2 = new ff.b
            r6 = r4
            r7 = r5
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
    }

    public final void e(int r15, int r16) {
            r14 = this;
            r0 = 80
            android.graphics.drawable.LayerDrawable r1 = r14.f58135p
            if (r1 == 0) goto L9d
            com.google.android.material.card.MaterialCardView r1 = r14.f58121a
            boolean r2 = r1.getUseCompatPadding()
            if (r2 == 0) goto L43
            float r2 = r1.getMaxCardElevation()
            r3 = 1069547520(0x3fc00000, float:1.5)
            float r2 = r2 * r3
            boolean r3 = r14.i()
            r4 = 0
            if (r3 == 0) goto L21
            float r3 = r14.a()
            goto L22
        L21:
            r3 = r4
        L22:
            float r2 = r2 + r3
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 * r3
            double r5 = (double) r2
            double r5 = java.lang.Math.ceil(r5)
            int r2 = (int) r5
            float r5 = r1.getMaxCardElevation()
            boolean r6 = r14.i()
            if (r6 == 0) goto L3a
            float r4 = r14.a()
        L3a:
            float r5 = r5 + r4
            float r5 = r5 * r3
            double r3 = (double) r5
            double r3 = java.lang.Math.ceil(r3)
            int r3 = (int) r3
            goto L45
        L43:
            r2 = 0
            r3 = r2
        L45:
            int r4 = r14.f58127g
            r5 = 8388613(0x800005, float:1.175495E-38)
            r6 = r4 & r5
            if (r6 != r5) goto L57
            int r6 = r14.f58125e
            int r6 = r15 - r6
            int r7 = r14.f58126f
            int r6 = r6 - r7
            int r6 = r6 - r3
            goto L59
        L57:
            int r6 = r14.f58125e
        L59:
            r7 = r4 & 80
            if (r7 != r0) goto L61
            int r7 = r14.f58125e
        L5f:
            r13 = r7
            goto L6a
        L61:
            int r7 = r14.f58125e
            int r7 = r16 - r7
            int r8 = r14.f58126f
            int r7 = r7 - r8
            int r7 = r7 - r2
            goto L5f
        L6a:
            r7 = r4 & r5
            if (r7 != r5) goto L71
            int r15 = r14.f58125e
            goto L78
        L71:
            int r5 = r14.f58125e
            int r15 = r15 - r5
            int r5 = r14.f58126f
            int r15 = r15 - r5
            int r15 = r15 - r3
        L78:
            r3 = r4 & 80
            if (r3 != r0) goto L86
            int r0 = r14.f58125e
            int r0 = r16 - r0
            int r3 = r14.f58126f
            int r0 = r0 - r3
            int r0 = r0 - r2
        L84:
            r11 = r0
            goto L89
        L86:
            int r0 = r14.f58125e
            goto L84
        L89:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r1.getLayoutDirection()
            r1 = 1
            if (r0 != r1) goto L95
            r10 = r15
            r12 = r6
            goto L97
        L95:
            r12 = r15
            r10 = r6
        L97:
            android.graphics.drawable.LayerDrawable r8 = r14.f58135p
            r9 = 2
            r8.setLayerInset(r9, r10, r11, r12, r13)
        L9d:
            return
    }

    public final void f(boolean r5, boolean r6) {
            r4 = this;
            r0 = 0
            android.graphics.drawable.Drawable r1 = r4.f58130j
            if (r1 == 0) goto L60
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r6 == 0) goto L54
            if (r5 == 0) goto Ld
            r2 = r3
        Ld:
            if (r5 == 0) goto L13
            float r6 = r4.f58142x
            float r3 = r3 - r6
            goto L15
        L13:
            float r3 = r4.f58142x
        L15:
            android.animation.ValueAnimator r6 = r4.f58139t
            if (r6 == 0) goto L1f
            r6.cancel()
            r6 = 0
            r4.f58139t = r6
        L1f:
            float r6 = r4.f58142x
            r1 = 2
            float[] r1 = new float[r1]
            r1[r0] = r6
            r6 = 1
            r1[r6] = r2
            android.animation.ValueAnimator r6 = android.animation.ValueAnimator.ofFloat(r1)
            r4.f58139t = r6
            ff.a r0 = new ff.a
            r0.<init>(r4)
            r6.addUpdateListener(r0)
            android.animation.ValueAnimator r6 = r4.f58139t
            android.animation.TimeInterpolator r0 = r4.f58140u
            r6.setInterpolator(r0)
            android.animation.ValueAnimator r6 = r4.f58139t
            if (r5 == 0) goto L48
            int r5 = r4.f58141v
        L44:
            float r5 = (float) r5
            float r5 = r5 * r3
            long r0 = (long) r5
            goto L4b
        L48:
            int r5 = r4.w
            goto L44
        L4b:
            r6.setDuration(r0)
            android.animation.ValueAnimator r4 = r4.f58139t
            r4.start()
            return
        L54:
            if (r5 == 0) goto L58
            r0 = 255(0xff, float:3.57E-43)
        L58:
            r1.setAlpha(r0)
            if (r5 == 0) goto L5e
            r2 = r3
        L5e:
            r4.f58142x = r2
        L60:
            return
    }

    public final void g(android.graphics.drawable.Drawable r2) {
            r1 = this;
            if (r2 == 0) goto L16
            android.graphics.drawable.Drawable r2 = r2.mutate()
            r1.f58130j = r2
            android.content.res.ColorStateList r0 = r1.l
            r2.setTintList(r0)
            com.google.android.material.card.MaterialCardView r2 = r1.f58121a
            boolean r2 = r2.f54492k
            r0 = 0
            r1.f(r2, r0)
            goto L19
        L16:
            r2 = 0
            r1.f58130j = r2
        L19:
            android.graphics.drawable.LayerDrawable r2 = r1.f58135p
            if (r2 == 0) goto L25
            r0 = 2131363844(0x7f0a0804, float:1.8347508E38)
            android.graphics.drawable.Drawable r1 = r1.f58130j
            r2.setDrawableByLayerId(r0, r1)
        L25:
            return
    }

    public final void h(Bf.j r4) {
            r3 = this;
            r3.f58132m = r4
            Bf.g r0 = r3.f58123c
            r0.setShapeAppearanceModel(r4)
            Bf.g$b r1 = r0.f1316a
            Bf.j r1 = r1.f1329a
            android.graphics.RectF r2 = r0.g()
            boolean r1 = r1.f(r2)
            r1 = r1 ^ 1
            r0.f1315Y = r1
            Bf.g r0 = r3.f58124d
            if (r0 == 0) goto L1e
            r0.setShapeAppearanceModel(r4)
        L1e:
            Bf.g r3 = r3.f58136q
            if (r3 == 0) goto L25
            r3.setShapeAppearanceModel(r4)
        L25:
            return
    }

    public final boolean i() {
            r2 = this;
            com.google.android.material.card.MaterialCardView r0 = r2.f58121a
            boolean r1 = r0.getPreventCornerOverlap()
            if (r1 == 0) goto L20
            Bf.g r2 = r2.f58123c
            Bf.g$b r1 = r2.f1316a
            Bf.j r1 = r1.f1329a
            android.graphics.RectF r2 = r2.g()
            boolean r2 = r1.f(r2)
            if (r2 == 0) goto L20
            boolean r2 = r0.getUseCompatPadding()
            if (r2 == 0) goto L20
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }

    public final boolean j() {
            r1 = this;
            com.google.android.material.card.MaterialCardView r1 = r1.f58121a
            boolean r0 = r1.isClickable()
            if (r0 == 0) goto La
            r1 = 1
            return r1
        La:
            boolean r0 = r1.isDuplicateParentStateEnabled()
            if (r0 == 0) goto L1f
            android.view.ViewParent r0 = r1.getParent()
            boolean r0 = r0 instanceof android.view.View
            if (r0 == 0) goto L1f
            android.view.ViewParent r1 = r1.getParent()
            android.view.View r1 = (android.view.View) r1
            goto La
        L1f:
            boolean r1 = r1.isClickable()
            return r1
    }

    public final void k() {
            r3 = this;
            android.graphics.drawable.Drawable r0 = r3.f58129i
            boolean r1 = r3.j()
            if (r1 == 0) goto Ld
            android.graphics.drawable.LayerDrawable r1 = r3.c()
            goto Lf
        Ld:
            Bf.g r1 = r3.f58124d
        Lf:
            r3.f58129i = r1
            if (r0 == r1) goto L2e
            com.google.android.material.card.MaterialCardView r0 = r3.f58121a
            android.graphics.drawable.Drawable r2 = r0.getForeground()
            boolean r2 = r2 instanceof android.graphics.drawable.InsetDrawable
            if (r2 == 0) goto L27
            android.graphics.drawable.Drawable r3 = r0.getForeground()
            android.graphics.drawable.InsetDrawable r3 = (android.graphics.drawable.InsetDrawable) r3
            r3.setDrawable(r1)
            return
        L27:
            ff.b r3 = r3.d(r1)
            r0.setForeground(r3)
        L2e:
            return
    }

    public final void l() {
            r6 = this;
            com.google.android.material.card.MaterialCardView r0 = r6.f58121a
            boolean r1 = r0.getPreventCornerOverlap()
            if (r1 == 0) goto L1a
            Bf.g r1 = r6.f58123c
            Bf.g$b r2 = r1.f1316a
            Bf.j r2 = r2.f1329a
            android.graphics.RectF r1 = r1.g()
            boolean r1 = r2.f(r1)
            if (r1 != 0) goto L1a
            r1 = 1
            goto L1b
        L1a:
            r1 = 0
        L1b:
            r2 = 0
            if (r1 != 0) goto L27
            boolean r1 = r6.i()
            if (r1 == 0) goto L25
            goto L27
        L25:
            r1 = r2
            goto L2b
        L27:
            float r1 = r6.a()
        L2b:
            boolean r3 = r0.getPreventCornerOverlap()
            if (r3 == 0) goto L43
            boolean r3 = r0.getUseCompatPadding()
            if (r3 == 0) goto L43
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = p126ff.c.f58120y
            double r2 = r2 - r4
            float r4 = r0.getCardViewRadius()
            double r4 = (double) r4
            double r2 = r2 * r4
            float r2 = (float) r2
        L43:
            float r1 = r1 - r2
            int r1 = (int) r1
            android.graphics.Rect r6 = r6.f58122b
            int r2 = r6.left
            int r2 = r2 + r1
            int r3 = r6.top
            int r3 = r3 + r1
            int r4 = r6.right
            int r4 = r4 + r1
            int r6 = r6.bottom
            int r6 = r6 + r1
            android.graphics.Rect r1 = r0.f29966c
            r1.set(r2, r3, r4, r6)
            E.a r6 = androidx.cardview.widget.CardView.f29963g
            androidx.cardview.widget.CardView$a r0 = r0.f29968e
            r6.q(r0)
            return
    }

    public final void m() {
            r2 = this;
            boolean r0 = r2.f58137r
            com.google.android.material.card.MaterialCardView r1 = r2.f58121a
            if (r0 != 0) goto Lf
            Bf.g r0 = r2.f58123c
            ff.b r0 = r2.d(r0)
            r1.setBackgroundInternal(r0)
        Lf:
            android.graphics.drawable.Drawable r0 = r2.f58129i
            ff.b r2 = r2.d(r0)
            r1.setForeground(r2)
            return
    }
}
