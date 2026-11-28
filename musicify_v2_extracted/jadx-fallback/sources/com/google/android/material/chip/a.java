package com.google.android.material.chip;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Bf.g implements android.graphics.drawable.Drawable.Callback, rf.u.b {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final int[] f54566i1 = null;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final android.graphics.drawable.ShapeDrawable f54567j1 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public float f54568A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public float f54569B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public float f54570C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public float f54571D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public float f54572E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public float f54573F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public float f54574G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final android.content.Context f54575H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public final android.graphics.Paint f54576I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public final android.graphics.Paint.FontMetrics f54577J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final android.graphics.RectF f54578K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final android.graphics.PointF f54579L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final android.graphics.Path f54580M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final p365rf.u f54581N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f54582O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public int f54583P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public int f54584Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public int f54585R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f54586S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public int f54587T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public boolean f54588U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f54589V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f54590W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public android.graphics.ColorFilter f54591X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public android.graphics.PorterDuffColorFilter f54592Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public android.content.res.ColorStateList f54593Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public android.content.res.ColorStateList f54594a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f54595a1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public android.content.res.ColorStateList f54596b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int[] f54597b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f54598c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public android.content.res.ColorStateList f54599c1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f54600d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public java.lang.ref.WeakReference<com.google.android.material.chip.a.InterfaceC0634a> f54601d1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public android.content.res.ColorStateList f54602e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public android.text.TextUtils.TruncateAt f54603e1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f54604f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public boolean f54605f1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public android.content.res.ColorStateList f54606g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f54607g1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public java.lang.CharSequence f54608h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public boolean f54609h1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f54610i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public android.graphics.drawable.Drawable f54611j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public android.content.res.ColorStateList f54612k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f54613l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f54614m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f54615n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public android.graphics.drawable.Drawable f54616o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public android.graphics.drawable.RippleDrawable f54617p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public android.content.res.ColorStateList f54618q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public float f54619r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public android.text.SpannableStringBuilder f54620s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f54621t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f54622u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public android.graphics.drawable.Drawable f54623v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public android.content.res.ColorStateList f54624w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public Xe.h f54625x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public Xe.h f54626y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public float f54627z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0634a {
        void a();
    }

    static {
            r0 = 16842910(0x101009e, float:2.3694E-38)
            int[] r0 = new int[]{r0}
            com.google.android.material.chip.a.f54566i1 = r0
            android.graphics.drawable.ShapeDrawable r0 = new android.graphics.drawable.ShapeDrawable
            android.graphics.drawable.shapes.OvalShape r1 = new android.graphics.drawable.shapes.OvalShape
            r1.<init>()
            r0.<init>(r1)
            com.google.android.material.chip.a.f54567j1 = r0
            return
    }

    public a(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r0 = 2132084135(0x7f1505a7, float:1.9808432E38)
            r1.<init>(r2, r3, r4, r0)
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1.f54600d0 = r3
            android.graphics.Paint r3 = new android.graphics.Paint
            r4 = 1
            r3.<init>(r4)
            r1.f54576I0 = r3
            android.graphics.Paint$FontMetrics r3 = new android.graphics.Paint$FontMetrics
            r3.<init>()
            r1.f54577J0 = r3
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>()
            r1.f54578K0 = r3
            android.graphics.PointF r3 = new android.graphics.PointF
            r3.<init>()
            r1.f54579L0 = r3
            android.graphics.Path r3 = new android.graphics.Path
            r3.<init>()
            r1.f54580M0 = r3
            r3 = 255(0xff, float:3.57E-43)
            r1.f54590W0 = r3
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_IN
            r1.f54595a1 = r3
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r0 = 0
            r3.<init>(r0)
            r1.f54601d1 = r3
            r1.k(r2)
            r1.f54575H0 = r2
            rf.u r3 = new rf.u
            r3.<init>(r1)
            r1.f54581N0 = r3
            java.lang.String r0 = ""
            r1.f54608h0 = r0
            android.text.TextPaint r3 = r3.f75119a
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            float r2 = r2.density
            r3.density = r2
            int[] r2 = com.google.android.material.chip.a.f54566i1
            r1.setState(r2)
            int[] r3 = r1.f54597b1
            boolean r3 = java.util.Arrays.equals(r3, r2)
            if (r3 != 0) goto L78
            r1.f54597b1 = r2
            boolean r3 = r1.a0()
            if (r3 == 0) goto L78
            int[] r3 = r1.getState()
            r1.D(r3, r2)
        L78:
            r1.f54605f1 = r4
            android.graphics.drawable.ShapeDrawable r1 = com.google.android.material.chip.a.f54567j1
            r2 = -1
            r1.setTint(r2)
            return
    }

    public static boolean A(android.content.res.ColorStateList r0) {
            if (r0 == 0) goto La
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public static boolean B(android.graphics.drawable.Drawable r0) {
            if (r0 == 0) goto La
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public static void b0(android.graphics.drawable.Drawable r1) {
            if (r1 == 0) goto L6
            r0 = 0
            r1.setCallback(r0)
        L6:
            return
    }

    public final void C() {
            r0 = this;
            java.lang.ref.WeakReference<com.google.android.material.chip.a$a> r0 = r0.f54601d1
            java.lang.Object r0 = r0.get()
            com.google.android.material.chip.a$a r0 = (com.google.android.material.chip.a.InterfaceC0634a) r0
            if (r0 == 0) goto Ld
            r0.a()
        Ld:
            return
    }

    public final boolean D(int[] r12, int[] r13) {
            r11 = this;
            boolean r0 = super.onStateChange(r12)
            android.content.res.ColorStateList r1 = r11.f54594a0
            r2 = 0
            if (r1 == 0) goto L10
            int r3 = r11.f54582O0
            int r1 = r1.getColorForState(r12, r3)
            goto L11
        L10:
            r1 = r2
        L11:
            int r1 = r11.c(r1)
            int r3 = r11.f54582O0
            r4 = 1
            if (r3 == r1) goto L1d
            r11.f54582O0 = r1
            r0 = r4
        L1d:
            android.content.res.ColorStateList r3 = r11.f54596b0
            if (r3 == 0) goto L28
            int r5 = r11.f54583P0
            int r3 = r3.getColorForState(r12, r5)
            goto L29
        L28:
            r3 = r2
        L29:
            int r3 = r11.c(r3)
            int r5 = r11.f54583P0
            if (r5 == r3) goto L34
            r11.f54583P0 = r3
            r0 = r4
        L34:
            int r1 = p272n2.a.g(r3, r1)
            int r3 = r11.f54584Q0
            if (r3 == r1) goto L3e
            r3 = r4
            goto L3f
        L3e:
            r3 = r2
        L3f:
            Bf.g$b r5 = r11.f1316a
            android.content.res.ColorStateList r5 = r5.f1331c
            if (r5 != 0) goto L47
            r5 = r4
            goto L48
        L47:
            r5 = r2
        L48:
            r3 = r3 | r5
            if (r3 == 0) goto L55
            r11.f54584Q0 = r1
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r1)
            r11.m(r0)
            r0 = r4
        L55:
            android.content.res.ColorStateList r1 = r11.f54602e0
            if (r1 == 0) goto L60
            int r3 = r11.f54585R0
            int r1 = r1.getColorForState(r12, r3)
            goto L61
        L60:
            r1 = r2
        L61:
            int r3 = r11.f54585R0
            if (r3 == r1) goto L68
            r11.f54585R0 = r1
            r0 = r4
        L68:
            android.content.res.ColorStateList r1 = r11.f54599c1
            if (r1 == 0) goto La3
            int r1 = r12.length
            r3 = 0
            r5 = r3
            r6 = r5
            r7 = r6
        L71:
            r8 = 1
            if (r5 >= r1) goto L93
            r9 = r12[r5]
            r10 = 16842910(0x101009e, float:2.3694E-38)
            if (r9 != r10) goto L7d
            r6 = r8
            goto L90
        L7d:
            r10 = 16842908(0x101009c, float:2.3693995E-38)
            if (r9 != r10) goto L84
        L82:
            r7 = r8
            goto L90
        L84:
            r10 = 16842919(0x10100a7, float:2.3694026E-38)
            if (r9 != r10) goto L8a
            goto L82
        L8a:
            r10 = 16843623(0x1010367, float:2.3696E-38)
            if (r9 != r10) goto L90
            goto L82
        L90:
            int r5 = r5 + 1
            goto L71
        L93:
            if (r6 == 0) goto L98
            if (r7 == 0) goto L98
            r3 = r8
        L98:
            if (r3 == 0) goto La3
            android.content.res.ColorStateList r1 = r11.f54599c1
            int r3 = r11.f54586S0
            int r1 = r1.getColorForState(r12, r3)
            goto La4
        La3:
            r1 = r2
        La4:
            int r3 = r11.f54586S0
            if (r3 == r1) goto Laa
            r11.f54586S0 = r1
        Laa:
            rf.u r1 = r11.f54581N0
            xf.d r1 = r1.f75125g
            if (r1 == 0) goto Lbb
            android.content.res.ColorStateList r1 = r1.f83837j
            if (r1 == 0) goto Lbb
            int r3 = r11.f54587T0
            int r1 = r1.getColorForState(r12, r3)
            goto Lbc
        Lbb:
            r1 = r2
        Lbc:
            int r3 = r11.f54587T0
            if (r3 == r1) goto Lc3
            r11.f54587T0 = r1
            r0 = r4
        Lc3:
            int[] r1 = r11.getState()
            if (r1 != 0) goto Lca
            goto Lde
        Lca:
            int r3 = r1.length
            r5 = r2
        Lcc:
            if (r5 >= r3) goto Lde
            r6 = r1[r5]
            r7 = 16842912(0x10100a0, float:2.3694006E-38)
            if (r6 != r7) goto Ldb
            boolean r1 = r11.f54621t0
            if (r1 == 0) goto Lde
            r1 = r4
            goto Ldf
        Ldb:
            int r5 = r5 + 1
            goto Lcc
        Lde:
            r1 = r2
        Ldf:
            boolean r3 = r11.f54588U0
            if (r3 == r1) goto Lfb
            android.graphics.drawable.Drawable r3 = r11.f54623v0
            if (r3 == 0) goto Lfb
            float r0 = r11.x()
            r11.f54588U0 = r1
            float r1 = r11.x()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto Lf8
            r0 = r4
            r1 = r0
            goto Lfc
        Lf8:
            r1 = r2
            r0 = r4
            goto Lfc
        Lfb:
            r1 = r2
        Lfc:
            android.content.res.ColorStateList r3 = r11.f54593Z0
            if (r3 == 0) goto L107
            int r5 = r11.f54589V0
            int r3 = r3.getColorForState(r12, r5)
            goto L108
        L107:
            r3 = r2
        L108:
            int r5 = r11.f54589V0
            if (r5 == r3) goto L129
            r11.f54589V0 = r3
            android.content.res.ColorStateList r0 = r11.f54593Z0
            android.graphics.PorterDuff$Mode r3 = r11.f54595a1
            if (r0 == 0) goto L125
            if (r3 != 0) goto L117
            goto L125
        L117:
            int[] r5 = r11.getState()
            int r0 = r0.getColorForState(r5, r2)
            android.graphics.PorterDuffColorFilter r5 = new android.graphics.PorterDuffColorFilter
            r5.<init>(r0, r3)
            goto L126
        L125:
            r5 = 0
        L126:
            r11.f54592Y0 = r5
            goto L12a
        L129:
            r4 = r0
        L12a:
            android.graphics.drawable.Drawable r0 = r11.f54611j0
            boolean r0 = B(r0)
            if (r0 == 0) goto L139
            android.graphics.drawable.Drawable r0 = r11.f54611j0
            boolean r0 = r0.setState(r12)
            r4 = r4 | r0
        L139:
            android.graphics.drawable.Drawable r0 = r11.f54623v0
            boolean r0 = B(r0)
            if (r0 == 0) goto L148
            android.graphics.drawable.Drawable r0 = r11.f54623v0
            boolean r0 = r0.setState(r12)
            r4 = r4 | r0
        L148:
            android.graphics.drawable.Drawable r0 = r11.f54616o0
            boolean r0 = B(r0)
            if (r0 == 0) goto L165
            int r0 = r12.length
            int r3 = r13.length
            int r0 = r0 + r3
            int[] r0 = new int[r0]
            int r3 = r12.length
            java.lang.System.arraycopy(r12, r2, r0, r2, r3)
            int r12 = r12.length
            int r3 = r13.length
            java.lang.System.arraycopy(r13, r2, r0, r12, r3)
            android.graphics.drawable.Drawable r12 = r11.f54616o0
            boolean r12 = r12.setState(r0)
            r4 = r4 | r12
        L165:
            android.graphics.drawable.RippleDrawable r12 = r11.f54617p0
            boolean r12 = B(r12)
            if (r12 == 0) goto L174
            android.graphics.drawable.RippleDrawable r12 = r11.f54617p0
            boolean r12 = r12.setState(r13)
            r4 = r4 | r12
        L174:
            if (r4 == 0) goto L179
            r11.invalidateSelf()
        L179:
            if (r1 == 0) goto L17e
            r11.C()
        L17e:
            return r4
    }

    public final void E(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54621t0
            if (r0 == r2) goto L21
            r1.f54621t0 = r2
            float r0 = r1.x()
            if (r2 != 0) goto L13
            boolean r2 = r1.f54588U0
            if (r2 == 0) goto L13
            r2 = 0
            r1.f54588U0 = r2
        L13:
            float r2 = r1.x()
            r1.invalidateSelf()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            r1.C()
        L21:
            return
    }

    public final void F(android.graphics.drawable.Drawable r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.f54623v0
            if (r0 == r3) goto L22
            float r0 = r2.x()
            r2.f54623v0 = r3
            float r3 = r2.x()
            android.graphics.drawable.Drawable r1 = r2.f54623v0
            b0(r1)
            android.graphics.drawable.Drawable r1 = r2.f54623v0
            r2.v(r1)
            r2.invalidateSelf()
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L22
            r2.C()
        L22:
            return
    }

    public final void G(android.content.res.ColorStateList r3) {
            r2 = this;
            android.content.res.ColorStateList r0 = r2.f54624w0
            if (r0 == r3) goto L1c
            r2.f54624w0 = r3
            boolean r0 = r2.f54622u0
            if (r0 == 0) goto L15
            android.graphics.drawable.Drawable r0 = r2.f54623v0
            if (r0 == 0) goto L15
            boolean r1 = r2.f54621t0
            if (r1 == 0) goto L15
            r0.setTintList(r3)
        L15:
            int[] r3 = r2.getState()
            r2.onStateChange(r3)
        L1c:
            return
    }

    public final void H(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54622u0
            if (r0 == r2) goto L23
            boolean r0 = r1.Y()
            r1.f54622u0 = r2
            boolean r2 = r1.Y()
            if (r0 == r2) goto L23
            if (r2 == 0) goto L18
            android.graphics.drawable.Drawable r2 = r1.f54623v0
            r1.v(r2)
            goto L1d
        L18:
            android.graphics.drawable.Drawable r2 = r1.f54623v0
            b0(r2)
        L1d:
            r1.invalidateSelf()
            r1.C()
        L23:
            return
    }

    @java.lang.Deprecated
    public final void I(float r2) {
            r1 = this;
            float r0 = r1.f54600d0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1a
            r1.f54600d0 = r2
            Bf.g$b r0 = r1.f1316a
            Bf.j r0 = r0.f1329a
            Bf.j$a r0 = r0.g()
            r0.c(r2)
            Bf.j r2 = r0.a()
            r1.setShapeAppearanceModel(r2)
        L1a:
            return
    }

    public final void J(android.graphics.drawable.Drawable r4) {
            r3 = this;
            android.graphics.drawable.Drawable r0 = r3.f54611j0
            r1 = 0
            if (r0 == 0) goto La
            android.graphics.drawable.Drawable r0 = p292o2.a.b(r0)
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 == r4) goto L35
            float r2 = r3.x()
            if (r4 == 0) goto L17
            android.graphics.drawable.Drawable r1 = r4.mutate()
        L17:
            r3.f54611j0 = r1
            float r4 = r3.x()
            b0(r0)
            boolean r0 = r3.Z()
            if (r0 == 0) goto L2b
            android.graphics.drawable.Drawable r0 = r3.f54611j0
            r3.v(r0)
        L2b:
            r3.invalidateSelf()
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L35
            r3.C()
        L35:
            return
    }

    public final void K(float r2) {
            r1 = this;
            float r0 = r1.f54613l0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1a
            float r0 = r1.x()
            r1.f54613l0 = r2
            float r2 = r1.x()
            r1.invalidateSelf()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L1a
            r1.C()
        L1a:
            return
    }

    public final void L(android.content.res.ColorStateList r2) {
            r1 = this;
            r0 = 1
            r1.f54614m0 = r0
            android.content.res.ColorStateList r0 = r1.f54612k0
            if (r0 == r2) goto L1b
            r1.f54612k0 = r2
            boolean r0 = r1.Z()
            if (r0 == 0) goto L14
            android.graphics.drawable.Drawable r0 = r1.f54611j0
            r0.setTintList(r2)
        L14:
            int[] r2 = r1.getState()
            r1.onStateChange(r2)
        L1b:
            return
    }

    public final void M(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54610i0
            if (r0 == r2) goto L23
            boolean r0 = r1.Z()
            r1.f54610i0 = r2
            boolean r2 = r1.Z()
            if (r0 == r2) goto L23
            if (r2 == 0) goto L18
            android.graphics.drawable.Drawable r2 = r1.f54611j0
            r1.v(r2)
            goto L1d
        L18:
            android.graphics.drawable.Drawable r2 = r1.f54611j0
            b0(r2)
        L1d:
            r1.invalidateSelf()
            r1.C()
        L23:
            return
    }

    public final void N(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f54602e0
            if (r0 == r2) goto L14
            r1.f54602e0 = r2
            boolean r0 = r1.f54609h1
            if (r0 == 0) goto Ld
            r1.r(r2)
        Ld:
            int[] r2 = r1.getState()
            r1.onStateChange(r2)
        L14:
            return
    }

    public final void O(float r2) {
            r1 = this;
            float r0 = r1.f54604f0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1b
            r1.f54604f0 = r2
            android.graphics.Paint r0 = r1.f54576I0
            r0.setStrokeWidth(r2)
            boolean r0 = r1.f54609h1
            if (r0 == 0) goto L18
            Bf.g$b r0 = r1.f1316a
            r0.f1338j = r2
            r1.invalidateSelf()
        L18:
            r1.invalidateSelf()
        L1b:
            return
    }

    public final void P(android.graphics.drawable.Drawable r6) {
            r5 = this;
            android.graphics.drawable.Drawable r0 = r5.f54616o0
            r1 = 0
            if (r0 == 0) goto La
            android.graphics.drawable.Drawable r0 = p292o2.a.b(r0)
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 == r6) goto L46
            float r2 = r5.y()
            if (r6 == 0) goto L17
            android.graphics.drawable.Drawable r1 = r6.mutate()
        L17:
            r5.f54616o0 = r1
            android.graphics.drawable.RippleDrawable r6 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r1 = r5.f54606g0
            android.content.res.ColorStateList r1 = p500yf.a.c(r1)
            android.graphics.drawable.Drawable r3 = r5.f54616o0
            android.graphics.drawable.ShapeDrawable r4 = com.google.android.material.chip.a.f54567j1
            r6.<init>(r1, r3, r4)
            r5.f54617p0 = r6
            float r6 = r5.y()
            b0(r0)
            boolean r0 = r5.a0()
            if (r0 == 0) goto L3c
            android.graphics.drawable.Drawable r0 = r5.f54616o0
            r5.v(r0)
        L3c:
            r5.invalidateSelf()
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 == 0) goto L46
            r5.C()
        L46:
            return
    }

    public final void Q(float r2) {
            r1 = this;
            float r0 = r1.f54573F0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L14
            r1.f54573F0 = r2
            r1.invalidateSelf()
            boolean r2 = r1.a0()
            if (r2 == 0) goto L14
            r1.C()
        L14:
            return
    }

    public final void R(float r2) {
            r1 = this;
            float r0 = r1.f54619r0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L14
            r1.f54619r0 = r2
            r1.invalidateSelf()
            boolean r2 = r1.a0()
            if (r2 == 0) goto L14
            r1.C()
        L14:
            return
    }

    public final void S(float r2) {
            r1 = this;
            float r0 = r1.f54572E0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L14
            r1.f54572E0 = r2
            r1.invalidateSelf()
            boolean r2 = r1.a0()
            if (r2 == 0) goto L14
            r1.C()
        L14:
            return
    }

    public final void T(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f54618q0
            if (r0 == r2) goto L18
            r1.f54618q0 = r2
            boolean r0 = r1.a0()
            if (r0 == 0) goto L11
            android.graphics.drawable.Drawable r0 = r1.f54616o0
            r0.setTintList(r2)
        L11:
            int[] r2 = r1.getState()
            r1.onStateChange(r2)
        L18:
            return
    }

    public final void U(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54615n0
            if (r0 == r2) goto L23
            boolean r0 = r1.a0()
            r1.f54615n0 = r2
            boolean r2 = r1.a0()
            if (r0 == r2) goto L23
            if (r2 == 0) goto L18
            android.graphics.drawable.Drawable r2 = r1.f54616o0
            r1.v(r2)
            goto L1d
        L18:
            android.graphics.drawable.Drawable r2 = r1.f54616o0
            b0(r2)
        L1d:
            r1.invalidateSelf()
            r1.C()
        L23:
            return
    }

    public final void V(float r2) {
            r1 = this;
            float r0 = r1.f54569B0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1a
            float r0 = r1.x()
            r1.f54569B0 = r2
            float r2 = r1.x()
            r1.invalidateSelf()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L1a
            r1.C()
        L1a:
            return
    }

    public final void W(float r2) {
            r1 = this;
            float r0 = r1.f54568A0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1a
            float r0 = r1.x()
            r1.f54568A0 = r2
            float r2 = r1.x()
            r1.invalidateSelf()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L1a
            r1.C()
        L1a:
            return
    }

    public final void X(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f54606g0
            if (r0 == r2) goto L10
            r1.f54606g0 = r2
            r2 = 0
            r1.f54599c1 = r2
            int[] r2 = r1.getState()
            r1.onStateChange(r2)
        L10:
            return
    }

    public final boolean Y() {
            r1 = this;
            boolean r0 = r1.f54622u0
            if (r0 == 0) goto Le
            android.graphics.drawable.Drawable r0 = r1.f54623v0
            if (r0 == 0) goto Le
            boolean r1 = r1.f54588U0
            if (r1 == 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public final boolean Z() {
            r1 = this;
            boolean r0 = r1.f54610i0
            if (r0 == 0) goto La
            android.graphics.drawable.Drawable r1 = r1.f54611j0
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // rf.u.b
    public final void a() {
            r0 = this;
            r0.C()
            r0.invalidateSelf()
            return
    }

    public final boolean a0() {
            r1 = this;
            boolean r0 = r1.f54615n0
            if (r0 == 0) goto La
            android.graphics.drawable.Drawable r1 = r1.f54616o0
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r20) {
            r19 = this;
            r0 = r19
            android.graphics.Rect r7 = r0.getBounds()
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L2ca
            int r6 = r0.f54590W0
            if (r6 != 0) goto L12
            goto L2ca
        L12:
            r8 = 255(0xff, float:3.57E-43)
            r9 = 0
            if (r6 >= r8) goto L2b
            int r1 = r7.left
            float r2 = (float) r1
            int r1 = r7.top
            float r3 = (float) r1
            int r1 = r7.right
            float r4 = (float) r1
            int r1 = r7.bottom
            float r5 = (float) r1
            r1 = r20
            int r2 = r1.saveLayerAlpha(r2, r3, r4, r5, r6)
            r10 = r2
            goto L2e
        L2b:
            r1 = r20
            r10 = r9
        L2e:
            boolean r2 = r0.f54609h1
            r3 = r2
            android.graphics.Paint r2 = r0.f54576I0
            android.graphics.RectF r11 = r0.f54578K0
            if (r3 != 0) goto L4f
            int r3 = r0.f54582O0
            r2.setColor(r3)
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r2.setStyle(r3)
            r11.set(r7)
            float r3 = r0.z()
            float r4 = r0.z()
            r1.drawRoundRect(r11, r3, r4, r2)
        L4f:
            boolean r3 = r0.f54609h1
            if (r3 != 0) goto L75
            int r3 = r0.f54583P0
            r2.setColor(r3)
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r2.setStyle(r3)
            android.graphics.ColorFilter r3 = r0.f54591X0
            if (r3 == 0) goto L62
            goto L64
        L62:
            android.graphics.PorterDuffColorFilter r3 = r0.f54592Y0
        L64:
            r2.setColorFilter(r3)
            r11.set(r7)
            float r3 = r0.z()
            float r4 = r0.z()
            r1.drawRoundRect(r11, r3, r4, r2)
        L75:
            boolean r3 = r0.f54609h1
            if (r3 == 0) goto L7c
            super.draw(r20)
        L7c:
            float r3 = r0.f54604f0
            r6 = 0
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            r12 = 1073741824(0x40000000, float:2.0)
            if (r3 <= 0) goto Lc0
            boolean r3 = r0.f54609h1
            if (r3 != 0) goto Lc0
            int r3 = r0.f54585R0
            r2.setColor(r3)
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.STROKE
            r2.setStyle(r3)
            boolean r3 = r0.f54609h1
            if (r3 != 0) goto La1
            android.graphics.ColorFilter r3 = r0.f54591X0
            if (r3 == 0) goto L9c
            goto L9e
        L9c:
            android.graphics.PorterDuffColorFilter r3 = r0.f54592Y0
        L9e:
            r2.setColorFilter(r3)
        La1:
            int r3 = r7.left
            float r3 = (float) r3
            float r4 = r0.f54604f0
            float r4 = r4 / r12
            float r3 = r3 + r4
            int r5 = r7.top
            float r5 = (float) r5
            float r5 = r5 + r4
            int r13 = r7.right
            float r13 = (float) r13
            float r13 = r13 - r4
            int r14 = r7.bottom
            float r14 = (float) r14
            float r14 = r14 - r4
            r11.set(r3, r5, r13, r14)
            float r3 = r0.f54600d0
            float r4 = r0.f54604f0
            float r4 = r4 / r12
            float r3 = r3 - r4
            r1.drawRoundRect(r11, r3, r3, r2)
        Lc0:
            int r3 = r0.f54586S0
            r2.setColor(r3)
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r2.setStyle(r3)
            r11.set(r7)
            boolean r3 = r0.f54609h1
            if (r3 != 0) goto Lde
            float r3 = r0.z()
            float r4 = r0.z()
            r1.drawRoundRect(r11, r3, r4, r2)
        Ldc:
            r13 = r0
            goto L106
        Lde:
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>(r7)
            android.graphics.Path r4 = r0.f54580M0
            Bf.g$b r5 = r0.f1316a
            Bf.j r14 = r5.f1329a
            float r15 = r5.f1337i
            Bf.g$a r5 = r0.f1309Q
            Bf.k r13 = r0.f1310T
            r16 = r3
            r18 = r4
            r17 = r5
            r13.a(r14, r15, r16, r17, r18)
            android.graphics.RectF r5 = r0.g()
            Bf.g$b r3 = r0.f1316a
            Bf.j r4 = r3.f1329a
            r3 = r18
            r0.e(r1, r2, r3, r4, r5)
            goto Ldc
        L106:
            boolean r0 = r13.Z()
            if (r0 == 0) goto L12f
            r13.w(r7, r11)
            float r0 = r11.left
            float r2 = r11.top
            r1.translate(r0, r2)
            android.graphics.drawable.Drawable r3 = r13.f54611j0
            float r4 = r11.width()
            int r4 = (int) r4
            float r5 = r11.height()
            int r5 = (int) r5
            r3.setBounds(r9, r9, r4, r5)
            android.graphics.drawable.Drawable r3 = r13.f54611j0
            r3.draw(r1)
            float r0 = -r0
            float r2 = -r2
            r1.translate(r0, r2)
        L12f:
            boolean r0 = r13.Y()
            if (r0 == 0) goto L158
            r13.w(r7, r11)
            float r0 = r11.left
            float r2 = r11.top
            r1.translate(r0, r2)
            android.graphics.drawable.Drawable r3 = r13.f54623v0
            float r4 = r11.width()
            int r4 = (int) r4
            float r5 = r11.height()
            int r5 = (int) r5
            r3.setBounds(r9, r9, r4, r5)
            android.graphics.drawable.Drawable r3 = r13.f54623v0
            r3.draw(r1)
            float r0 = -r0
            float r2 = -r2
            r1.translate(r0, r2)
        L158:
            boolean r0 = r13.f54605f1
            if (r0 == 0) goto L254
            java.lang.CharSequence r0 = r13.f54608h0
            if (r0 == 0) goto L254
            android.graphics.PointF r0 = r13.f54579L0
            r0.set(r6, r6)
            android.graphics.Paint$Align r2 = android.graphics.Paint.Align.LEFT
            java.lang.CharSequence r3 = r13.f54608h0
            rf.u r4 = r13.f54581N0
            if (r3 == 0) goto L1a1
            float r3 = r13.f54627z0
            float r5 = r13.x()
            float r5 = r5 + r3
            float r3 = r13.f54570C0
            float r5 = r5 + r3
            int r3 = r13.getLayoutDirection()
            if (r3 != 0) goto L184
            int r3 = r7.left
            float r3 = (float) r3
            float r3 = r3 + r5
            r0.x = r3
            goto L18c
        L184:
            int r2 = r7.right
            float r2 = (float) r2
            float r2 = r2 - r5
            r0.x = r2
            android.graphics.Paint$Align r2 = android.graphics.Paint.Align.RIGHT
        L18c:
            int r3 = r7.centerY()
            float r3 = (float) r3
            android.text.TextPaint r5 = r4.f75119a
            android.graphics.Paint$FontMetrics r6 = r13.f54577J0
            r5.getFontMetrics(r6)
            float r5 = r6.descent
            float r6 = r6.ascent
            float r5 = r5 + r6
            float r5 = r5 / r12
            float r3 = r3 - r5
            r0.y = r3
        L1a1:
            r11.setEmpty()
            java.lang.CharSequence r3 = r13.f54608h0
            if (r3 == 0) goto L1e5
            float r3 = r13.f54627z0
            float r5 = r13.x()
            float r5 = r5 + r3
            float r3 = r13.f54570C0
            float r5 = r5 + r3
            float r3 = r13.f54574G0
            float r6 = r13.y()
            float r6 = r6 + r3
            float r3 = r13.f54571D0
            float r6 = r6 + r3
            int r3 = r13.getLayoutDirection()
            if (r3 != 0) goto L1cf
            int r3 = r7.left
            float r3 = (float) r3
            float r3 = r3 + r5
            r11.left = r3
            int r3 = r7.right
            float r3 = (float) r3
            float r3 = r3 - r6
            r11.right = r3
            goto L1db
        L1cf:
            int r3 = r7.left
            float r3 = (float) r3
            float r3 = r3 + r6
            r11.left = r3
            int r3 = r7.right
            float r3 = (float) r3
            float r3 = r3 - r5
            r11.right = r3
        L1db:
            int r3 = r7.top
            float r3 = (float) r3
            r11.top = r3
            int r3 = r7.bottom
            float r3 = (float) r3
            r11.bottom = r3
        L1e5:
            xf.d r3 = r4.f75125g
            android.text.TextPaint r6 = r4.f75119a
            if (r3 == 0) goto L1fa
            int[] r3 = r13.getState()
            r6.drawableState = r3
            xf.d r3 = r4.f75125g
            rf.u$a r5 = r4.f75120b
            android.content.Context r14 = r13.f54575H0
            r3.e(r14, r6, r5)
        L1fa:
            r6.setTextAlign(r2)
            java.lang.CharSequence r2 = r13.f54608h0
            java.lang.String r2 = r2.toString()
            boolean r3 = r4.f75123e
            if (r3 != 0) goto L20a
            float r2 = r4.f75121c
            goto L20f
        L20a:
            r4.a(r2)
            float r2 = r4.f75121c
        L20f:
            int r2 = java.lang.Math.round(r2)
            float r3 = r11.width()
            int r3 = java.lang.Math.round(r3)
            if (r2 <= r3) goto L220
            r2 = 1
            r14 = r2
            goto L221
        L220:
            r14 = r9
        L221:
            if (r14 == 0) goto L22c
            int r2 = r1.save()
            r1.clipRect(r11)
            r15 = r2
            goto L22d
        L22c:
            r15 = r9
        L22d:
            java.lang.CharSequence r2 = r13.f54608h0
            if (r14 == 0) goto L23f
            android.text.TextUtils$TruncateAt r3 = r13.f54603e1
            if (r3 == 0) goto L23f
            float r3 = r11.width()
            android.text.TextUtils$TruncateAt r4 = r13.f54603e1
            java.lang.CharSequence r2 = android.text.TextUtils.ellipsize(r2, r6, r3, r4)
        L23f:
            int r3 = r2.length()
            float r4 = r0.x
            float r5 = r0.y
            r1 = r2
            r2 = 0
            r0 = r20
            r0.drawText(r1, r2, r3, r4, r5, r6)
            r1 = r0
            if (r14 == 0) goto L254
            r1.restoreToCount(r15)
        L254:
            boolean r0 = r13.a0()
            if (r0 == 0) goto L2c3
            r11.setEmpty()
            boolean r0 = r13.a0()
            if (r0 == 0) goto L293
            float r0 = r13.f54574G0
            float r2 = r13.f54573F0
            float r0 = r0 + r2
            int r2 = r13.getLayoutDirection()
            if (r2 != 0) goto L27a
            int r2 = r7.right
            float r2 = (float) r2
            float r2 = r2 - r0
            r11.right = r2
            float r0 = r13.f54619r0
            float r2 = r2 - r0
            r11.left = r2
            goto L285
        L27a:
            int r2 = r7.left
            float r2 = (float) r2
            float r2 = r2 + r0
            r11.left = r2
            float r0 = r13.f54619r0
            float r2 = r2 + r0
            r11.right = r2
        L285:
            float r0 = r7.exactCenterY()
            float r2 = r13.f54619r0
            float r3 = r2 / r12
            float r0 = r0 - r3
            r11.top = r0
            float r0 = r0 + r2
            r11.bottom = r0
        L293:
            float r0 = r11.left
            float r2 = r11.top
            r1.translate(r0, r2)
            android.graphics.drawable.Drawable r3 = r13.f54616o0
            float r4 = r11.width()
            int r4 = (int) r4
            float r5 = r11.height()
            int r5 = (int) r5
            r3.setBounds(r9, r9, r4, r5)
            android.graphics.drawable.RippleDrawable r3 = r13.f54617p0
            android.graphics.drawable.Drawable r4 = r13.f54616o0
            android.graphics.Rect r4 = r4.getBounds()
            r3.setBounds(r4)
            android.graphics.drawable.RippleDrawable r3 = r13.f54617p0
            r3.jumpToCurrentState()
            android.graphics.drawable.RippleDrawable r3 = r13.f54617p0
            r3.draw(r1)
            float r0 = -r0
            float r2 = -r2
            r1.translate(r0, r2)
        L2c3:
            int r0 = r13.f54590W0
            if (r0 >= r8) goto L2ca
            r1.restoreToCount(r10)
        L2ca:
            return
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
            r0 = this;
            int r0 = r0.f54590W0
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.ColorFilter getColorFilter() {
            r0 = this;
            android.graphics.ColorFilter r0 = r0.f54591X0
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r0 = this;
            float r0 = r0.f54598c0
            int r0 = (int) r0
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r4 = this;
            float r0 = r4.f54627z0
            float r1 = r4.x()
            float r1 = r1 + r0
            float r0 = r4.f54570C0
            float r1 = r1 + r0
            java.lang.CharSequence r0 = r4.f54608h0
            java.lang.String r0 = r0.toString()
            rf.u r2 = r4.f54581N0
            boolean r3 = r2.f75123e
            if (r3 != 0) goto L19
            float r0 = r2.f75121c
            goto L1e
        L19:
            r2.a(r0)
            float r0 = r2.f75121c
        L1e:
            float r0 = r0 + r1
            float r1 = r4.f54571D0
            float r0 = r0 + r1
            float r1 = r4.y()
            float r1 = r1 + r0
            float r0 = r4.f54574G0
            float r1 = r1 + r0
            int r0 = java.lang.Math.round(r1)
            int r4 = r4.f54607g1
            int r4 = java.lang.Math.min(r0, r4)
            return r4
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            r0 = -3
            return r0
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    @android.annotation.TargetApi(21)
    public final void getOutline(android.graphics.Outline r9) {
            r8 = this;
            boolean r0 = r8.f54609h1
            if (r0 == 0) goto L8
            super.getOutline(r9)
            return
        L8:
            android.graphics.Rect r0 = r8.getBounds()
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L19
            float r1 = r8.f54600d0
            r9.setRoundRect(r0, r1)
            r2 = r9
            goto L28
        L19:
            int r5 = r8.getIntrinsicWidth()
            float r0 = r8.f54598c0
            int r6 = (int) r0
            float r7 = r8.f54600d0
            r3 = 0
            r4 = 0
            r2 = r9
            r2.setRoundRect(r3, r4, r5, r6, r7)
        L28:
            int r8 = r8.f54590W0
            float r8 = (float) r8
            r9 = 1132396544(0x437f0000, float:255.0)
            float r8 = r8 / r9
            r2.setAlpha(r8)
            return
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            android.graphics.drawable.Drawable$Callback r1 = r0.getCallback()
            if (r1 == 0) goto L9
            r1.invalidateDrawable(r0)
        L9:
            return
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f54594a0
            boolean r0 = A(r0)
            if (r0 != 0) goto L51
            android.content.res.ColorStateList r0 = r1.f54596b0
            boolean r0 = A(r0)
            if (r0 != 0) goto L51
            android.content.res.ColorStateList r0 = r1.f54602e0
            boolean r0 = A(r0)
            if (r0 != 0) goto L51
            rf.u r0 = r1.f54581N0
            xf.d r0 = r0.f75125g
            if (r0 == 0) goto L29
            android.content.res.ColorStateList r0 = r0.f83837j
            if (r0 == 0) goto L29
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L29
            goto L51
        L29:
            boolean r0 = r1.f54622u0
            if (r0 == 0) goto L36
            android.graphics.drawable.Drawable r0 = r1.f54623v0
            if (r0 == 0) goto L36
            boolean r0 = r1.f54621t0
            if (r0 == 0) goto L36
            goto L51
        L36:
            android.graphics.drawable.Drawable r0 = r1.f54611j0
            boolean r0 = B(r0)
            if (r0 != 0) goto L51
            android.graphics.drawable.Drawable r0 = r1.f54623v0
            boolean r0 = B(r0)
            if (r0 != 0) goto L51
            android.content.res.ColorStateList r1 = r1.f54593Z0
            boolean r1 = A(r1)
            if (r1 == 0) goto L4f
            goto L51
        L4f:
            r1 = 0
            return r1
        L51:
            r1 = 1
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int r3) {
            r2 = this;
            boolean r0 = super.onLayoutDirectionChanged(r3)
            boolean r1 = r2.Z()
            if (r1 == 0) goto L11
            android.graphics.drawable.Drawable r1 = r2.f54611j0
            boolean r1 = r1.setLayoutDirection(r3)
            r0 = r0 | r1
        L11:
            boolean r1 = r2.Y()
            if (r1 == 0) goto L1e
            android.graphics.drawable.Drawable r1 = r2.f54623v0
            boolean r1 = r1.setLayoutDirection(r3)
            r0 = r0 | r1
        L1e:
            boolean r1 = r2.a0()
            if (r1 == 0) goto L2b
            android.graphics.drawable.Drawable r1 = r2.f54616o0
            boolean r3 = r1.setLayoutDirection(r3)
            r0 = r0 | r3
        L2b:
            if (r0 == 0) goto L30
            r2.invalidateSelf()
        L30:
            r2 = 1
            return r2
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int r3) {
            r2 = this;
            boolean r0 = super.onLevelChange(r3)
            boolean r1 = r2.Z()
            if (r1 == 0) goto L11
            android.graphics.drawable.Drawable r1 = r2.f54611j0
            boolean r1 = r1.setLevel(r3)
            r0 = r0 | r1
        L11:
            boolean r1 = r2.Y()
            if (r1 == 0) goto L1e
            android.graphics.drawable.Drawable r1 = r2.f54623v0
            boolean r1 = r1.setLevel(r3)
            r0 = r0 | r1
        L1e:
            boolean r1 = r2.a0()
            if (r1 == 0) goto L2b
            android.graphics.drawable.Drawable r1 = r2.f54616o0
            boolean r3 = r1.setLevel(r3)
            r0 = r0 | r3
        L2b:
            if (r0 == 0) goto L30
            r2.invalidateSelf()
        L30:
            return r0
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r2) {
            r1 = this;
            boolean r0 = r1.f54609h1
            if (r0 == 0) goto L7
            super.onStateChange(r2)
        L7:
            int[] r0 = r1.f54597b1
            boolean r1 = r1.D(r2, r0)
            return r1
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(android.graphics.drawable.Drawable r1, java.lang.Runnable r2, long r3) {
            r0 = this;
            android.graphics.drawable.Drawable$Callback r1 = r0.getCallback()
            if (r1 == 0) goto L9
            r1.scheduleDrawable(r0, r2, r3)
        L9:
            return
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final void setAlpha(int r2) {
            r1 = this;
            int r0 = r1.f54590W0
            if (r0 == r2) goto L9
            r1.f54590W0 = r2
            r1.invalidateSelf()
        L9:
            return
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r2) {
            r1 = this;
            android.graphics.ColorFilter r0 = r1.f54591X0
            if (r0 == r2) goto L9
            r1.f54591X0 = r2
            r1.invalidateSelf()
        L9:
            return
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final void setTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f54593Z0
            if (r0 == r2) goto Ld
            r1.f54593Z0 = r2
            int[] r2 = r1.getState()
            r1.onStateChange(r2)
        Ld:
            return
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final void setTintMode(android.graphics.PorterDuff.Mode r4) {
            r3 = this;
            android.graphics.PorterDuff$Mode r0 = r3.f54595a1
            if (r0 == r4) goto L22
            r3.f54595a1 = r4
            android.content.res.ColorStateList r0 = r3.f54593Z0
            if (r0 == 0) goto L1c
            if (r4 != 0) goto Ld
            goto L1c
        Ld:
            int[] r1 = r3.getState()
            r2 = 0
            int r0 = r0.getColorForState(r1, r2)
            android.graphics.PorterDuffColorFilter r1 = new android.graphics.PorterDuffColorFilter
            r1.<init>(r0, r4)
            goto L1d
        L1c:
            r1 = 0
        L1d:
            r3.f54592Y0 = r1
            r3.invalidateSelf()
        L22:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean r3, boolean r4) {
            r2 = this;
            boolean r0 = super.setVisible(r3, r4)
            boolean r1 = r2.Z()
            if (r1 == 0) goto L11
            android.graphics.drawable.Drawable r1 = r2.f54611j0
            boolean r1 = r1.setVisible(r3, r4)
            r0 = r0 | r1
        L11:
            boolean r1 = r2.Y()
            if (r1 == 0) goto L1e
            android.graphics.drawable.Drawable r1 = r2.f54623v0
            boolean r1 = r1.setVisible(r3, r4)
            r0 = r0 | r1
        L1e:
            boolean r1 = r2.a0()
            if (r1 == 0) goto L2b
            android.graphics.drawable.Drawable r1 = r2.f54616o0
            boolean r3 = r1.setVisible(r3, r4)
            r0 = r0 | r3
        L2b:
            if (r0 == 0) goto L30
            r2.invalidateSelf()
        L30:
            return r0
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(android.graphics.drawable.Drawable r1, java.lang.Runnable r2) {
            r0 = this;
            android.graphics.drawable.Drawable$Callback r1 = r0.getCallback()
            if (r1 == 0) goto L9
            r1.unscheduleDrawable(r0, r2)
        L9:
            return
    }

    public final void v(android.graphics.drawable.Drawable r3) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L4b
        L3:
            r3.setCallback(r2)
            int r0 = r2.getLayoutDirection()
            r3.setLayoutDirection(r0)
            int r0 = r2.getLevel()
            r3.setLevel(r0)
            boolean r0 = r2.isVisible()
            r1 = 0
            r3.setVisible(r0, r1)
            android.graphics.drawable.Drawable r0 = r2.f54616o0
            if (r3 != r0) goto L31
            boolean r0 = r3.isStateful()
            if (r0 == 0) goto L2b
            int[] r0 = r2.f54597b1
            r3.setState(r0)
        L2b:
            android.content.res.ColorStateList r2 = r2.f54618q0
            r3.setTintList(r2)
            return
        L31:
            android.graphics.drawable.Drawable r0 = r2.f54611j0
            if (r3 != r0) goto L3e
            boolean r1 = r2.f54614m0
            if (r1 == 0) goto L3e
            android.content.res.ColorStateList r1 = r2.f54612k0
            r0.setTintList(r1)
        L3e:
            boolean r0 = r3.isStateful()
            if (r0 == 0) goto L4b
            int[] r2 = r2.getState()
            r3.setState(r2)
        L4b:
            return
    }

    public final void w(android.graphics.Rect r6, android.graphics.RectF r7) {
            r5 = this;
            r7.setEmpty()
            boolean r0 = r5.Z()
            if (r0 != 0) goto L11
            boolean r0 = r5.Y()
            if (r0 == 0) goto L10
            goto L11
        L10:
            return
        L11:
            float r0 = r5.f54627z0
            float r1 = r5.f54568A0
            float r0 = r0 + r1
            boolean r1 = r5.f54588U0
            if (r1 == 0) goto L1d
            android.graphics.drawable.Drawable r1 = r5.f54623v0
            goto L1f
        L1d:
            android.graphics.drawable.Drawable r1 = r5.f54611j0
        L1f:
            float r2 = r5.f54613l0
            r3 = 0
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 > 0) goto L2d
            if (r1 == 0) goto L2d
            int r1 = r1.getIntrinsicWidth()
            float r2 = (float) r1
        L2d:
            int r1 = r5.getLayoutDirection()
            if (r1 != 0) goto L3d
            int r1 = r6.left
            float r1 = (float) r1
            float r1 = r1 + r0
            r7.left = r1
            float r1 = r1 + r2
            r7.right = r1
            goto L46
        L3d:
            int r1 = r6.right
            float r1 = (float) r1
            float r1 = r1 - r0
            r7.right = r1
            float r1 = r1 - r2
            r7.left = r1
        L46:
            boolean r0 = r5.f54588U0
            if (r0 == 0) goto L4d
            android.graphics.drawable.Drawable r0 = r5.f54623v0
            goto L4f
        L4d:
            android.graphics.drawable.Drawable r0 = r5.f54611j0
        L4f:
            float r1 = r5.f54613l0
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 > 0) goto L73
            if (r0 == 0) goto L73
            android.content.Context r5 = r5.f54575H0
            r1 = 24
            float r5 = p365rf.A.c(r5, r1)
            double r1 = (double) r5
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r5 = r0.getIntrinsicHeight()
            float r5 = (float) r5
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 > 0) goto L73
            int r5 = r0.getIntrinsicHeight()
            float r1 = (float) r5
        L73:
            float r5 = r6.exactCenterY()
            r6 = 1073741824(0x40000000, float:2.0)
            float r6 = r1 / r6
            float r5 = r5 - r6
            r7.top = r5
            float r5 = r5 + r1
            r7.bottom = r5
            return
    }

    public final float x() {
            r4 = this;
            boolean r0 = r4.Z()
            r1 = 0
            if (r0 != 0) goto Lf
            boolean r0 = r4.Y()
            if (r0 == 0) goto Le
            goto Lf
        Le:
            return r1
        Lf:
            float r0 = r4.f54568A0
            boolean r2 = r4.f54588U0
            if (r2 == 0) goto L18
            android.graphics.drawable.Drawable r2 = r4.f54623v0
            goto L1a
        L18:
            android.graphics.drawable.Drawable r2 = r4.f54611j0
        L1a:
            float r3 = r4.f54613l0
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 > 0) goto L27
            if (r2 == 0) goto L27
            int r1 = r2.getIntrinsicWidth()
            float r3 = (float) r1
        L27:
            float r3 = r3 + r0
            float r4 = r4.f54569B0
            float r3 = r3 + r4
            return r3
    }

    public final float y() {
            r2 = this;
            boolean r0 = r2.a0()
            if (r0 == 0) goto Lf
            float r0 = r2.f54572E0
            float r1 = r2.f54619r0
            float r0 = r0 + r1
            float r2 = r2.f54573F0
            float r0 = r0 + r2
            return r0
        Lf:
            r2 = 0
            return r2
    }

    public final float z() {
            r1 = this;
            boolean r0 = r1.f54609h1
            if (r0 == 0) goto L9
            float r1 = r1.i()
            return r1
        L9:
            float r1 = r1.f54600d0
            return r1
    }
}
