package com.google.android.material.chip;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Chip extends p330q.C5727f implements com.google.android.material.chip.a.InterfaceC0634a, Bf.n, p365rf.i<com.google.android.material.chip.Chip> {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.graphics.Rect f54543c0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int[] f54544d0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int[] f54545e0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f54546H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f54547L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f54548M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f54549Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.CharSequence f54550T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final com.google.android.material.chip.Chip.b f54551U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f54552V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final android.graphics.Rect f54553W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.graphics.RectF f54554a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.google.android.material.chip.Chip.a f54555b0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.material.chip.a f54556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.graphics.drawable.InsetDrawable f54557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.graphics.drawable.RippleDrawable f54558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.view.View.OnClickListener f54559h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.widget.CompoundButton.OnCheckedChangeListener f54560j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public rf.i.a<com.google.android.material.chip.Chip> f54561k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f54562x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f54563y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p426uj.AbstractC6315g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.chip.Chip f54564a;

        public a(com.google.android.material.chip.Chip r1) {
                r0 = this;
                r0.<init>()
                r0.f54564a = r1
                return
        }

        @Override // p426uj.AbstractC6315g
        public final void a(int r1) {
                r0 = this;
                return
        }

        @Override // p426uj.AbstractC6315g
        public final void b(android.graphics.Typeface r1, boolean r2) {
                r0 = this;
                com.google.android.material.chip.Chip r0 = r0.f54564a
                com.google.android.material.chip.a r1 = r0.f54556e
                boolean r2 = r1.f54605f1
                if (r2 == 0) goto Lb
                java.lang.CharSequence r1 = r1.f54608h0
                goto Lf
            Lb:
                java.lang.CharSequence r1 = r0.getText()
            Lf:
                r0.setText(r1)
                r0.requestLayout()
                r0.invalidate()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends H2.a {

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.chip.Chip f54565Q;

        public b(com.google.android.material.chip.Chip r1, com.google.android.material.chip.Chip r2) {
                r0 = this;
                r0.f54565Q = r1
                r0.<init>(r2)
                return
        }

        @Override // H2.a
        public final void l(java.util.ArrayList r2) {
                r1 = this;
                r0 = 0
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r2.add(r0)
                android.graphics.Rect r0 = com.google.android.material.chip.Chip.f54543c0
                com.google.android.material.chip.Chip r1 = r1.f54565Q
                boolean r0 = r1.d()
                if (r0 == 0) goto L26
                com.google.android.material.chip.a r0 = r1.f54556e
                if (r0 == 0) goto L26
                boolean r0 = r0.f54615n0
                if (r0 == 0) goto L26
                android.view.View$OnClickListener r1 = r1.f54559h
                if (r1 == 0) goto L26
                r1 = 1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r2.add(r1)
            L26:
                return
        }

        @Override // H2.a
        public final void o(int r5, p488y2.j r6) {
                r4 = this;
                android.view.accessibility.AccessibilityNodeInfo r0 = r6.f84798a
                r1 = 1
                java.lang.String r2 = ""
                if (r5 != r1) goto L48
                com.google.android.material.chip.Chip r4 = r4.f54565Q
                java.lang.CharSequence r5 = r4.getCloseIconContentDescription()
                if (r5 == 0) goto L13
                r0.setContentDescription(r5)
                goto L34
            L13:
                java.lang.CharSequence r5 = r4.getText()
                android.content.Context r1 = r4.getContext()
                boolean r3 = android.text.TextUtils.isEmpty(r5)
                if (r3 != 0) goto L22
                r2 = r5
            L22:
                java.lang.Object[] r5 = new java.lang.Object[]{r2}
                r2 = 2132019000(0x7f140738, float:1.9676323E38)
                java.lang.String r5 = r1.getString(r2, r5)
                java.lang.String r5 = r5.trim()
                r0.setContentDescription(r5)
            L34:
                android.graphics.Rect r5 = com.google.android.material.chip.Chip.b(r4)
                r0.setBoundsInParent(r5)
                y2.j$a r5 = y2.j.a.f84803g
                r6.b(r5)
                boolean r4 = r4.isEnabled()
                r0.setEnabled(r4)
                return
            L48:
                r0.setContentDescription(r2)
                android.graphics.Rect r4 = com.google.android.material.chip.Chip.f54543c0
                r0.setBoundsInParent(r4)
                return
        }
    }

    static {
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            com.google.android.material.chip.Chip.f54543c0 = r0
            r0 = 16842913(0x10100a1, float:2.369401E-38)
            int[] r0 = new int[]{r0}
            com.google.android.material.chip.Chip.f54544d0 = r0
            r0 = 16842911(0x101009f, float:2.3694004E-38)
            int[] r0 = new int[]{r0}
            com.google.android.material.chip.Chip.f54545e0 = r0
            return
    }

    public Chip(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public Chip(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968869(0x7f040125, float:1.7546404E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public Chip(android.content.Context r17, android.util.AttributeSet r18, int r19) {
            r16 = this;
            r0 = r16
            r2 = r18
            r4 = r19
            r1 = 2132084135(0x7f1505a7, float:1.9808432E38)
            r3 = r17
            android.content.Context r1 = If.a.a(r3, r2, r4, r1)
            r0.<init>(r1, r2, r4)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f54553W = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.f54554a0 = r1
            com.google.android.material.chip.Chip$a r1 = new com.google.android.material.chip.Chip$a
            r1.<init>(r0)
            r0.f54555b0 = r1
            android.content.Context r7 = r0.getContext()
            r8 = 1
            r9 = 8388627(0x800013, float:1.175497E-38)
            if (r2 != 0) goto L32
            goto L80
        L32:
            java.lang.String r1 = "background"
            java.lang.String r3 = "http://schemas.android.com/apk/res/android"
            r2.getAttributeValue(r3, r1)
            java.lang.String r1 = "drawableLeft"
            java.lang.String r1 = r2.getAttributeValue(r3, r1)
            if (r1 != 0) goto L37b
            java.lang.String r1 = "drawableStart"
            java.lang.String r1 = r2.getAttributeValue(r3, r1)
            if (r1 != 0) goto L373
            java.lang.String r1 = "drawableEnd"
            java.lang.String r1 = r2.getAttributeValue(r3, r1)
            java.lang.String r5 = "Please set end drawable using R.attr#closeIcon."
            if (r1 != 0) goto L36d
            java.lang.String r1 = "drawableRight"
            java.lang.String r1 = r2.getAttributeValue(r3, r1)
            if (r1 != 0) goto L367
            java.lang.String r1 = "singleLine"
            boolean r1 = r2.getAttributeBooleanValue(r3, r1, r8)
            if (r1 == 0) goto L35f
            java.lang.String r1 = "lines"
            int r1 = r2.getAttributeIntValue(r3, r1, r8)
            if (r1 != r8) goto L35f
            java.lang.String r1 = "minLines"
            int r1 = r2.getAttributeIntValue(r3, r1, r8)
            if (r1 != r8) goto L35f
            java.lang.String r1 = "maxLines"
            int r1 = r2.getAttributeIntValue(r3, r1, r8)
            if (r1 != r8) goto L35f
            java.lang.String r1 = "gravity"
            r2.getAttributeIntValue(r3, r1, r9)
        L80:
            com.google.android.material.chip.a r10 = new com.google.android.material.chip.a
            r10.<init>(r7, r2, r4)
            int[] r3 = We.a.f25041j
            r11 = 0
            int[] r6 = new int[r11]
            android.content.Context r1 = r10.f54575H0
            r5 = 2132084135(0x7f1505a7, float:1.9808432E38)
            android.content.res.TypedArray r1 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            r12 = 37
            boolean r5 = r1.hasValue(r12)
            r10.f54609h1 = r5
            r5 = 24
            android.content.Context r6 = r10.f54575H0
            android.content.res.ColorStateList r5 = p480xf.c.a(r6, r1, r5)
            android.content.res.ColorStateList r13 = r10.f54594a0
            if (r13 == r5) goto Lb0
            r10.f54594a0 = r5
            int[] r5 = r10.getState()
            r10.onStateChange(r5)
        Lb0:
            r5 = 11
            android.content.res.ColorStateList r5 = p480xf.c.a(r6, r1, r5)
            android.content.res.ColorStateList r13 = r10.f54596b0
            if (r13 == r5) goto Lc3
            r10.f54596b0 = r5
            int[] r5 = r10.getState()
            r10.onStateChange(r5)
        Lc3:
            r5 = 19
            r13 = 0
            float r5 = r1.getDimension(r5, r13)
            float r14 = r10.f54598c0
            int r14 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r14 == 0) goto Ld8
            r10.f54598c0 = r5
            r10.invalidateSelf()
            r10.C()
        Ld8:
            r5 = 12
            boolean r14 = r1.hasValue(r5)
            if (r14 == 0) goto Le7
            float r5 = r1.getDimension(r5, r13)
            r10.I(r5)
        Le7:
            r5 = 22
            android.content.res.ColorStateList r5 = p480xf.c.a(r6, r1, r5)
            r10.N(r5)
            r5 = 23
            float r5 = r1.getDimension(r5, r13)
            r10.O(r5)
            r5 = 36
            android.content.res.ColorStateList r5 = p480xf.c.a(r6, r1, r5)
            r10.X(r5)
            r5 = 5
            java.lang.CharSequence r5 = r1.getText(r5)
            if (r5 != 0) goto L10b
            java.lang.String r5 = ""
        L10b:
            java.lang.CharSequence r14 = r10.f54608h0
            boolean r14 = android.text.TextUtils.equals(r14, r5)
            rf.u r15 = r10.f54581N0
            if (r14 != 0) goto L11f
            r10.f54608h0 = r5
            r15.f75123e = r8
            r10.invalidateSelf()
            r10.C()
        L11f:
            boolean r5 = r1.hasValue(r11)
            if (r5 == 0) goto L131
            int r5 = r1.getResourceId(r11, r11)
            if (r5 == 0) goto L131
            xf.d r14 = new xf.d
            r14.<init>(r6, r5)
            goto L132
        L131:
            r14 = 0
        L132:
            float r5 = r14.f83838k
            float r5 = r1.getDimension(r8, r5)
            r14.f83838k = r5
            r15.b(r14, r6)
            r5 = 3
            int r14 = r1.getInt(r5, r11)
            if (r14 == r8) goto L154
            r15 = 2
            if (r14 == r15) goto L14f
            if (r14 == r5) goto L14a
            goto L158
        L14a:
            android.text.TextUtils$TruncateAt r5 = android.text.TextUtils.TruncateAt.END
            r10.f54603e1 = r5
            goto L158
        L14f:
            android.text.TextUtils$TruncateAt r5 = android.text.TextUtils.TruncateAt.MIDDLE
            r10.f54603e1 = r5
            goto L158
        L154:
            android.text.TextUtils$TruncateAt r5 = android.text.TextUtils.TruncateAt.START
            r10.f54603e1 = r5
        L158:
            r5 = 18
            boolean r5 = r1.getBoolean(r5, r11)
            r10.M(r5)
            java.lang.String r5 = "http://schemas.android.com/apk/res-auto"
            if (r2 == 0) goto L17e
            java.lang.String r14 = "chipIconEnabled"
            java.lang.String r14 = r2.getAttributeValue(r5, r14)
            if (r14 == 0) goto L17e
            java.lang.String r14 = "chipIconVisible"
            java.lang.String r14 = r2.getAttributeValue(r5, r14)
            if (r14 != 0) goto L17e
            r14 = 15
            boolean r14 = r1.getBoolean(r14, r11)
            r10.M(r14)
        L17e:
            r14 = 14
            android.graphics.drawable.Drawable r14 = p480xf.c.d(r6, r1, r14)
            r10.J(r14)
            r14 = 17
            boolean r15 = r1.hasValue(r14)
            if (r15 == 0) goto L196
            android.content.res.ColorStateList r14 = p480xf.c.a(r6, r1, r14)
            r10.L(r14)
        L196:
            r14 = 16
            r15 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r14 = r1.getDimension(r14, r15)
            r10.K(r14)
            r14 = 31
            boolean r14 = r1.getBoolean(r14, r11)
            r10.U(r14)
            if (r2 == 0) goto L1c5
            java.lang.String r14 = "closeIconEnabled"
            java.lang.String r14 = r2.getAttributeValue(r5, r14)
            if (r14 == 0) goto L1c5
            java.lang.String r14 = "closeIconVisible"
            java.lang.String r14 = r2.getAttributeValue(r5, r14)
            if (r14 != 0) goto L1c5
            r14 = 26
            boolean r14 = r1.getBoolean(r14, r11)
            r10.U(r14)
        L1c5:
            r14 = 25
            android.graphics.drawable.Drawable r14 = p480xf.c.d(r6, r1, r14)
            r10.P(r14)
            r14 = 30
            android.content.res.ColorStateList r14 = p480xf.c.a(r6, r1, r14)
            r10.T(r14)
            r14 = 28
            float r14 = r1.getDimension(r14, r13)
            r10.R(r14)
            r14 = 6
            boolean r14 = r1.getBoolean(r14, r11)
            r10.E(r14)
            r14 = 10
            boolean r14 = r1.getBoolean(r14, r11)
            r10.H(r14)
            if (r2 == 0) goto L20c
            java.lang.String r14 = "checkedIconEnabled"
            java.lang.String r14 = r2.getAttributeValue(r5, r14)
            if (r14 == 0) goto L20c
            java.lang.String r14 = "checkedIconVisible"
            java.lang.String r5 = r2.getAttributeValue(r5, r14)
            if (r5 != 0) goto L20c
            r5 = 8
            boolean r5 = r1.getBoolean(r5, r11)
            r10.H(r5)
        L20c:
            r5 = 7
            android.graphics.drawable.Drawable r5 = p480xf.c.d(r6, r1, r5)
            r10.F(r5)
            r5 = 9
            boolean r14 = r1.hasValue(r5)
            if (r14 == 0) goto L223
            android.content.res.ColorStateList r5 = p480xf.c.a(r6, r1, r5)
            r10.G(r5)
        L223:
            r5 = 39
            Xe.h r5 = Xe.h.a(r6, r1, r5)
            r10.f54625x0 = r5
            r5 = 33
            Xe.h r5 = Xe.h.a(r6, r1, r5)
            r10.f54626y0 = r5
            r5 = 21
            float r5 = r1.getDimension(r5, r13)
            float r6 = r10.f54627z0
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 == 0) goto L247
            r10.f54627z0 = r5
            r10.invalidateSelf()
            r10.C()
        L247:
            r5 = 35
            float r5 = r1.getDimension(r5, r13)
            r10.W(r5)
            r5 = 34
            float r5 = r1.getDimension(r5, r13)
            r10.V(r5)
            r5 = 41
            float r5 = r1.getDimension(r5, r13)
            float r6 = r10.f54570C0
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 == 0) goto L26d
            r10.f54570C0 = r5
            r10.invalidateSelf()
            r10.C()
        L26d:
            r5 = 40
            float r5 = r1.getDimension(r5, r13)
            float r6 = r10.f54571D0
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 == 0) goto L281
            r10.f54571D0 = r5
            r10.invalidateSelf()
            r10.C()
        L281:
            r5 = 29
            float r5 = r1.getDimension(r5, r13)
            r10.S(r5)
            r5 = 27
            float r5 = r1.getDimension(r5, r13)
            r10.Q(r5)
            r5 = 13
            float r5 = r1.getDimension(r5, r13)
            float r6 = r10.f54574G0
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 == 0) goto L2a7
            r10.f54574G0 = r5
            r10.invalidateSelf()
            r10.C()
        L2a7:
            r5 = 4
            r6 = 2147483647(0x7fffffff, float:NaN)
            int r5 = r1.getDimensionPixelSize(r5, r6)
            r10.f54607g1 = r5
            r1.recycle()
            int[] r6 = new int[r11]
            r5 = 2132084135(0x7f1505a7, float:1.9808432E38)
            p365rf.x.a(r7, r2, r4, r5)
            r1 = r7
            p365rf.x.b(r1, r2, r3, r4, r5, r6)
            android.content.res.TypedArray r5 = r1.obtainStyledAttributes(r2, r3, r4, r5)
            r6 = 32
            boolean r6 = r5.getBoolean(r6, r11)
            r0.f54547L = r6
            android.content.Context r6 = r0.getContext()
            r7 = 48
            float r6 = p365rf.A.c(r6, r7)
            double r6 = (double) r6
            double r6 = java.lang.Math.ceil(r6)
            float r6 = (float) r6
            r7 = 20
            float r6 = r5.getDimension(r7, r6)
            double r6 = (double) r6
            double r6 = java.lang.Math.ceil(r6)
            int r6 = (int) r6
            r0.f54549Q = r6
            r5.recycle()
            r0.setChipDrawable(r10)
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            float r5 = x2.E.d.d(r0)
            r10.l(r5)
            int[] r6 = new int[r11]
            r5 = 2132084135(0x7f1505a7, float:1.9808432E38)
            p365rf.x.a(r1, r2, r4, r5)
            p365rf.x.b(r1, r2, r3, r4, r5, r6)
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r2, r3, r4, r5)
            boolean r2 = r1.hasValue(r12)
            r1.recycle()
            com.google.android.material.chip.Chip$b r1 = new com.google.android.material.chip.Chip$b
            r1.<init>(r0, r0)
            r0.f54551U = r1
            r0.e()
            if (r2 != 0) goto L323
            if.b r1 = new if.b
            r1.<init>(r0)
            r0.setOutlineProvider(r1)
        L323:
            boolean r1 = r0.l
            r0.setChecked(r1)
            java.lang.CharSequence r1 = r10.f54608h0
            r0.setText(r1)
            android.text.TextUtils$TruncateAt r1 = r10.f54603e1
            r0.setEllipsize(r1)
            r0.h()
            com.google.android.material.chip.a r1 = r0.f54556e
            boolean r1 = r1.f54605f1
            if (r1 != 0) goto L341
            r0.setLines(r8)
            r0.setHorizontallyScrolling(r8)
        L341:
            r0.setGravity(r9)
            r0.g()
            boolean r1 = r0.f54547L
            if (r1 == 0) goto L350
            int r1 = r0.f54549Q
            r0.setMinHeight(r1)
        L350:
            int r1 = r0.getLayoutDirection()
            r0.f54548M = r1
            if.a r1 = new if.a
            r1.<init>(r0)
            super.setOnCheckedChangeListener(r1)
            return
        L35f:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Chip does not support multi-line text"
            r0.<init>(r1)
            throw r0
        L367:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>(r5)
            throw r0
        L36d:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>(r5)
            throw r0
        L373:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set start drawable using R.attr#chipIcon."
            r0.<init>(r1)
            throw r0
        L37b:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set left drawable using R.attr#chipIcon."
            r0.<init>(r1)
            throw r0
    }

    public static /* synthetic */ android.graphics.Rect b(com.google.android.material.chip.Chip r0) {
            android.graphics.Rect r0 = r0.getCloseIconTouchBoundsInt()
            return r0
    }

    private android.graphics.RectF getCloseIconTouchBounds() {
            r4 = this;
            android.graphics.RectF r0 = r4.f54554a0
            r0.setEmpty()
            boolean r1 = r4.d()
            if (r1 == 0) goto L4d
            android.view.View$OnClickListener r1 = r4.f54559h
            if (r1 == 0) goto L4d
            com.google.android.material.chip.a r4 = r4.f54556e
            android.graphics.Rect r1 = r4.getBounds()
            r0.setEmpty()
            boolean r2 = r4.a0()
            if (r2 == 0) goto L4d
            float r2 = r4.f54574G0
            float r3 = r4.f54573F0
            float r2 = r2 + r3
            float r3 = r4.f54619r0
            float r2 = r2 + r3
            float r3 = r4.f54572E0
            float r2 = r2 + r3
            float r3 = r4.f54571D0
            float r2 = r2 + r3
            int r4 = r4.getLayoutDirection()
            if (r4 != 0) goto L3b
            int r4 = r1.right
            float r4 = (float) r4
            r0.right = r4
            float r4 = r4 - r2
            r0.left = r4
            goto L43
        L3b:
            int r4 = r1.left
            float r4 = (float) r4
            r0.left = r4
            float r4 = r4 + r2
            r0.right = r4
        L43:
            int r4 = r1.top
            float r4 = (float) r4
            r0.top = r4
            int r4 = r1.bottom
            float r4 = (float) r4
            r0.bottom = r4
        L4d:
            return r0
    }

    private android.graphics.Rect getCloseIconTouchBoundsInt() {
            r4 = this;
            android.graphics.RectF r0 = r4.getCloseIconTouchBounds()
            float r1 = r0.left
            int r1 = (int) r1
            float r2 = r0.top
            int r2 = (int) r2
            float r3 = r0.right
            int r3 = (int) r3
            float r0 = r0.bottom
            int r0 = (int) r0
            android.graphics.Rect r4 = r4.f54553W
            r4.set(r1, r2, r3, r0)
            return r4
    }

    private p480xf.d getTextAppearance() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L9
            rf.u r0 = r0.f54581N0
            xf.d r0 = r0.f75125g
            return r0
        L9:
            r0 = 0
            return r0
    }

    private void setCloseIconHovered(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54563y
            if (r0 == r2) goto L9
            r1.f54563y = r2
            r1.refreshDrawableState()
        L9:
            return
    }

    private void setCloseIconPressed(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54562x
            if (r0 == r2) goto L9
            r1.f54562x = r2
            r1.refreshDrawableState()
        L9:
            return
    }

    @Override // com.google.android.material.chip.a.InterfaceC0634a
    public final void a() {
            r1 = this;
            int r0 = r1.f54549Q
            r1.c(r0)
            r1.requestLayout()
            r1.invalidateOutline()
            return
    }

    public final void c(int r11) {
            r10 = this;
            r10.f54549Q = r11
            boolean r0 = r10.f54547L
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L23
            android.graphics.drawable.InsetDrawable r11 = r10.f54557f
            if (r11 == 0) goto L1f
            if (r11 == 0) goto L54
            r10.f54557f = r1
            r10.setMinWidth(r2)
            float r11 = r10.getChipMinHeight()
            int r11 = (int) r11
            r10.setMinHeight(r11)
            r10.f()
            return
        L1f:
            r10.f()
            return
        L23:
            com.google.android.material.chip.a r0 = r10.f54556e
            float r0 = r0.f54598c0
            int r0 = (int) r0
            int r0 = r11 - r0
            int r0 = java.lang.Math.max(r2, r0)
            com.google.android.material.chip.a r3 = r10.f54556e
            int r3 = r3.getIntrinsicWidth()
            int r3 = r11 - r3
            int r3 = java.lang.Math.max(r2, r3)
            if (r3 > 0) goto L59
            if (r0 > 0) goto L59
            android.graphics.drawable.InsetDrawable r11 = r10.f54557f
            if (r11 == 0) goto L55
            if (r11 == 0) goto L54
            r10.f54557f = r1
            r10.setMinWidth(r2)
            float r11 = r10.getChipMinHeight()
            int r11 = (int) r11
            r10.setMinHeight(r11)
            r10.f()
        L54:
            return
        L55:
            r10.f()
            return
        L59:
            if (r3 <= 0) goto L5f
            int r3 = r3 / 2
            r6 = r3
            goto L60
        L5f:
            r6 = r2
        L60:
            if (r0 <= 0) goto L64
            int r2 = r0 / 2
        L64:
            r7 = r2
            android.graphics.drawable.InsetDrawable r0 = r10.f54557f
            if (r0 == 0) goto L87
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.graphics.drawable.InsetDrawable r1 = r10.f54557f
            r1.getPadding(r0)
            int r1 = r0.top
            if (r1 != r7) goto L87
            int r1 = r0.bottom
            if (r1 != r7) goto L87
            int r1 = r0.left
            if (r1 != r6) goto L87
            int r0 = r0.right
            if (r0 != r6) goto L87
            r10.f()
            return
        L87:
            int r0 = r10.getMinHeight()
            if (r0 == r11) goto L90
            r10.setMinHeight(r11)
        L90:
            int r0 = r10.getMinWidth()
            if (r0 == r11) goto L99
            r10.setMinWidth(r11)
        L99:
            android.graphics.drawable.InsetDrawable r4 = new android.graphics.drawable.InsetDrawable
            com.google.android.material.chip.a r5 = r10.f54556e
            r8 = r6
            r9 = r7
            r4.<init>(r5, r6, r7, r8, r9)
            r10.f54557f = r4
            r10.f()
            return
    }

    public final boolean d() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L12
            android.graphics.drawable.Drawable r0 = r0.f54616o0
            if (r0 == 0) goto Ld
            android.graphics.drawable.Drawable r0 = p292o2.a.b(r0)
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(android.view.MotionEvent r10) {
            r9 = this;
            boolean r0 = r9.f54552V
            if (r0 != 0) goto L9
            boolean r9 = super.dispatchHoverEvent(r10)
            return r9
        L9:
            com.google.android.material.chip.Chip$b r0 = r9.f54551U
            android.view.accessibility.AccessibilityManager r1 = r0.f6020h
            boolean r2 = r1.isEnabled()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L6c
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 != 0) goto L1c
            goto L6c
        L1c:
            int r1 = r10.getAction()
            r2 = 256(0x100, float:3.59E-43)
            r5 = 7
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r5) goto L3d
            r5 = 9
            if (r1 == r5) goto L3d
            r5 = 10
            if (r1 == r5) goto L30
            goto L6c
        L30:
            int r1 = r0.f6024y
            if (r1 == r6) goto L6c
            if (r1 != r6) goto L37
            goto L72
        L37:
            r0.f6024y = r6
            r0.q(r1, r2)
            return r3
        L3d:
            float r1 = r10.getX()
            float r5 = r10.getY()
            com.google.android.material.chip.Chip r7 = r0.f54565Q
            boolean r8 = r7.d()
            if (r8 == 0) goto L59
            android.graphics.RectF r7 = r7.getCloseIconTouchBounds()
            boolean r1 = r7.contains(r1, r5)
            if (r1 == 0) goto L59
            r1 = r3
            goto L5a
        L59:
            r1 = r4
        L5a:
            int r5 = r0.f6024y
            if (r5 != r1) goto L5f
            goto L69
        L5f:
            r0.f6024y = r1
            r7 = 128(0x80, float:1.8E-43)
            r0.q(r1, r7)
            r0.q(r5, r2)
        L69:
            if (r1 == r6) goto L6c
            goto L72
        L6c:
            boolean r9 = super.dispatchHoverEvent(r10)
            if (r9 == 0) goto L73
        L72:
            return r3
        L73:
            return r4
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(android.view.KeyEvent r10) {
            r9 = this;
            boolean r0 = r9.f54552V
            if (r0 != 0) goto L9
            boolean r9 = super.dispatchKeyEvent(r10)
            return r9
        L9:
            com.google.android.material.chip.Chip$b r0 = r9.f54551U
            r0.getClass()
            int r1 = r10.getAction()
            r2 = 0
            r3 = 1
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r3) goto L9d
            int r1 = r10.getKeyCode()
            r5 = 61
            r6 = 0
            if (r1 == r5) goto L87
            r5 = 66
            if (r1 == r5) goto L58
            switch(r1) {
                case 19: goto L2a;
                case 20: goto L2a;
                case 21: goto L2a;
                case 22: goto L2a;
                case 23: goto L58;
                default: goto L28;
            }
        L28:
            goto L9d
        L2a:
            boolean r7 = r10.hasNoModifiers()
            if (r7 == 0) goto L9d
            r7 = 19
            if (r1 == r7) goto L42
            r7 = 21
            if (r1 == r7) goto L3f
            r7 = 22
            if (r1 == r7) goto L44
            r5 = 130(0x82, float:1.82E-43)
            goto L44
        L3f:
            r5 = 17
            goto L44
        L42:
            r5 = 33
        L44:
            int r1 = r10.getRepeatCount()
            int r1 = r1 + r3
            r7 = r2
        L4a:
            if (r2 >= r1) goto L56
            boolean r8 = r0.m(r5, r6)
            if (r8 == 0) goto L56
            int r2 = r2 + 1
            r7 = r3
            goto L4a
        L56:
            r2 = r7
            goto L9d
        L58:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L9d
            int r1 = r10.getRepeatCount()
            if (r1 != 0) goto L9d
            int r1 = r0.f6023x
            if (r1 == r4) goto L85
            com.google.android.material.chip.Chip r5 = r0.f54565Q
            if (r1 != 0) goto L70
            r5.performClick()
            goto L85
        L70:
            if (r1 != r3) goto L85
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r1 = r5.f54559h
            if (r1 == 0) goto L7c
            r1.onClick(r5)
        L7c:
            boolean r1 = r5.f54552V
            if (r1 == 0) goto L85
            com.google.android.material.chip.Chip$b r1 = r5.f54551U
            r1.q(r3, r3)
        L85:
            r2 = r3
            goto L9d
        L87:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L93
            r1 = 2
            boolean r2 = r0.m(r1, r6)
            goto L9d
        L93:
            boolean r1 = r10.hasModifiers(r3)
            if (r1 == 0) goto L9d
            boolean r2 = r0.m(r3, r6)
        L9d:
            if (r2 == 0) goto La4
            int r0 = r0.f6023x
            if (r0 == r4) goto La4
            return r3
        La4:
            boolean r9 = super.dispatchKeyEvent(r10)
            return r9
    }

    @Override // p330q.C5727f, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
            r5 = this;
            super.drawableStateChanged()
            com.google.android.material.chip.a r0 = r5.f54556e
            r1 = 0
            if (r0 == 0) goto L84
            android.graphics.drawable.Drawable r0 = r0.f54616o0
            boolean r0 = com.google.android.material.chip.a.B(r0)
            if (r0 == 0) goto L84
            com.google.android.material.chip.a r0 = r5.f54556e
            boolean r2 = r5.isEnabled()
            boolean r3 = r5.f54546H
            if (r3 == 0) goto L1c
            int r2 = r2 + 1
        L1c:
            boolean r3 = r5.f54563y
            if (r3 == 0) goto L22
            int r2 = r2 + 1
        L22:
            boolean r3 = r5.f54562x
            if (r3 == 0) goto L28
            int r2 = r2 + 1
        L28:
            boolean r3 = r5.isChecked()
            if (r3 == 0) goto L30
            int r2 = r2 + 1
        L30:
            int[] r2 = new int[r2]
            boolean r3 = r5.isEnabled()
            if (r3 == 0) goto L3f
            r3 = 16842910(0x101009e, float:2.3694E-38)
            r2[r1] = r3
            r3 = 1
            goto L40
        L3f:
            r3 = r1
        L40:
            boolean r4 = r5.f54546H
            if (r4 == 0) goto L4b
            r4 = 16842908(0x101009c, float:2.3693995E-38)
            r2[r3] = r4
            int r3 = r3 + 1
        L4b:
            boolean r4 = r5.f54563y
            if (r4 == 0) goto L56
            r4 = 16843623(0x1010367, float:2.3696E-38)
            r2[r3] = r4
            int r3 = r3 + 1
        L56:
            boolean r4 = r5.f54562x
            if (r4 == 0) goto L61
            r4 = 16842919(0x10100a7, float:2.3694026E-38)
            r2[r3] = r4
            int r3 = r3 + 1
        L61:
            boolean r4 = r5.isChecked()
            if (r4 == 0) goto L6c
            r4 = 16842913(0x10100a1, float:2.369401E-38)
            r2[r3] = r4
        L6c:
            int[] r3 = r0.f54597b1
            boolean r3 = java.util.Arrays.equals(r3, r2)
            if (r3 != 0) goto L84
            r0.f54597b1 = r2
            boolean r3 = r0.a0()
            if (r3 == 0) goto L84
            int[] r1 = r0.getState()
            boolean r1 = r0.D(r1, r2)
        L84:
            if (r1 == 0) goto L89
            r5.invalidate()
        L89:
            return
    }

    public final void e() {
            r1 = this;
            boolean r0 = r1.d()
            if (r0 == 0) goto L1b
            com.google.android.material.chip.a r0 = r1.f54556e
            if (r0 == 0) goto L1b
            boolean r0 = r0.f54615n0
            if (r0 == 0) goto L1b
            android.view.View$OnClickListener r0 = r1.f54559h
            if (r0 == 0) goto L1b
            com.google.android.material.chip.Chip$b r0 = r1.f54551U
            p468x2.E.k(r1, r0)
            r0 = 1
            r1.f54552V = r0
            return
        L1b:
            r0 = 0
            p468x2.E.k(r1, r0)
            r0 = 0
            r1.f54552V = r0
            return
    }

    public final void f() {
            r4 = this;
            android.graphics.drawable.RippleDrawable r0 = new android.graphics.drawable.RippleDrawable
            com.google.android.material.chip.a r1 = r4.f54556e
            android.content.res.ColorStateList r1 = r1.f54606g0
            android.content.res.ColorStateList r1 = p500yf.a.c(r1)
            android.graphics.drawable.Drawable r2 = r4.getBackgroundDrawable()
            r3 = 0
            r0.<init>(r1, r2, r3)
            r4.f54558g = r0
            com.google.android.material.chip.a r0 = r4.f54556e
            r0.getClass()
            android.graphics.drawable.RippleDrawable r0 = r4.f54558g
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r4.setBackground(r0)
            r4.g()
            return
    }

    public final void g() {
            r5 = this;
            java.lang.CharSequence r0 = r5.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L48
            com.google.android.material.chip.a r0 = r5.f54556e
            if (r0 != 0) goto Lf
            goto L48
        Lf:
            float r1 = r0.f54574G0
            float r2 = r0.f54571D0
            float r1 = r1 + r2
            float r0 = r0.y()
            float r0 = r0 + r1
            int r0 = (int) r0
            com.google.android.material.chip.a r1 = r5.f54556e
            float r2 = r1.f54627z0
            float r3 = r1.f54570C0
            float r2 = r2 + r3
            float r1 = r1.x()
            float r1 = r1 + r2
            int r1 = (int) r1
            android.graphics.drawable.InsetDrawable r2 = r5.f54557f
            if (r2 == 0) goto L3b
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            android.graphics.drawable.InsetDrawable r3 = r5.f54557f
            r3.getPadding(r2)
            int r3 = r2.left
            int r1 = r1 + r3
            int r2 = r2.right
            int r0 = r0 + r2
        L3b:
            int r2 = r5.getPaddingTop()
            int r3 = r5.getPaddingBottom()
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            r5.setPaddingRelative(r1, r2, r0, r3)
        L48:
            return
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public java.lang.CharSequence getAccessibilityClassName() {
            r1 = this;
            java.lang.CharSequence r0 = r1.f54550T
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb
            java.lang.CharSequence r1 = r1.f54550T
            return r1
        Lb:
            com.google.android.material.chip.a r0 = r1.f54556e
            if (r0 == 0) goto L15
            boolean r0 = r0.f54621t0
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 == 0) goto L2b
            android.view.ViewParent r1 = r1.getParent()
            boolean r0 = r1 instanceof p001if.c
            if (r0 == 0) goto L31
            if.c r1 = (p001if.c) r1
            rf.b<com.google.android.material.chip.Chip> r1 = r1.f59845h
            boolean r1 = r1.f74961d
            if (r1 == 0) goto L31
            java.lang.String r1 = "android.widget.RadioButton"
            return r1
        L2b:
            boolean r1 = r1.isClickable()
            if (r1 == 0) goto L34
        L31:
            java.lang.String r1 = "android.widget.Button"
            return r1
        L34:
            java.lang.String r1 = "android.view.View"
            return r1
    }

    public android.graphics.drawable.Drawable getBackgroundDrawable() {
            r1 = this;
            android.graphics.drawable.InsetDrawable r0 = r1.f54557f
            if (r0 != 0) goto L7
            com.google.android.material.chip.a r1 = r1.f54556e
            return r1
        L7:
            return r0
    }

    public android.graphics.drawable.Drawable getCheckedIcon() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            android.graphics.drawable.Drawable r0 = r0.f54623v0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getCheckedIconTint() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            android.content.res.ColorStateList r0 = r0.f54624w0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getChipBackgroundColor() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            android.content.res.ColorStateList r0 = r0.f54596b0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getChipCornerRadius() {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            r0 = 0
            if (r1 == 0) goto Le
            float r1 = r1.z()
            float r1 = java.lang.Math.max(r0, r1)
            return r1
        Le:
            return r0
    }

    public android.graphics.drawable.Drawable getChipDrawable() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            return r0
    }

    public float getChipEndPadding() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54574G0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public android.graphics.drawable.Drawable getChipIcon() {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            r0 = 0
            if (r1 == 0) goto Le
            android.graphics.drawable.Drawable r1 = r1.f54611j0
            if (r1 == 0) goto Le
            android.graphics.drawable.Drawable r1 = p292o2.a.b(r1)
            return r1
        Le:
            return r0
    }

    public float getChipIconSize() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54613l0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getChipIconTint() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            android.content.res.ColorStateList r0 = r0.f54612k0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getChipMinHeight() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54598c0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getChipStartPadding() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54627z0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getChipStrokeColor() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            android.content.res.ColorStateList r0 = r0.f54602e0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getChipStrokeWidth() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54604f0
            return r0
        L7:
            r0 = 0
            return r0
    }

    @java.lang.Deprecated
    public java.lang.CharSequence getChipText() {
            r0 = this;
            java.lang.CharSequence r0 = r0.getText()
            return r0
    }

    public android.graphics.drawable.Drawable getCloseIcon() {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            r0 = 0
            if (r1 == 0) goto Le
            android.graphics.drawable.Drawable r1 = r1.f54616o0
            if (r1 == 0) goto Le
            android.graphics.drawable.Drawable r1 = p292o2.a.b(r1)
            return r1
        Le:
            return r0
    }

    public java.lang.CharSequence getCloseIconContentDescription() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            android.text.SpannableStringBuilder r0 = r0.f54620s0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getCloseIconEndPadding() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54573F0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getCloseIconSize() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54619r0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getCloseIconStartPadding() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54572E0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getCloseIconTint() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            android.content.res.ColorStateList r0 = r0.f54618q0
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // android.widget.TextView
    public android.text.TextUtils.TruncateAt getEllipsize() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            android.text.TextUtils$TruncateAt r0 = r0.f54603e1
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(android.graphics.Rect r4) {
            r3 = this;
            boolean r0 = r3.f54552V
            if (r0 == 0) goto L17
            com.google.android.material.chip.Chip$b r0 = r3.f54551U
            int r1 = r0.f6023x
            r2 = 1
            if (r1 == r2) goto Lf
            int r0 = r0.l
            if (r0 != r2) goto L17
        Lf:
            android.graphics.Rect r3 = r3.getCloseIconTouchBoundsInt()
            r4.set(r3)
            return
        L17:
            super.getFocusedRect(r4)
            return
    }

    public Xe.h getHideMotionSpec() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            Xe.h r0 = r0.f54626y0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getIconEndPadding() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54569B0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getIconStartPadding() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54568A0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public android.content.res.ColorStateList getRippleColor() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            android.content.res.ColorStateList r0 = r0.f54606g0
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // Bf.n
    public Bf.j getShapeAppearanceModel() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            Bf.g$b r0 = r0.f1316a
            Bf.j r0 = r0.f1329a
            return r0
    }

    public Xe.h getShowMotionSpec() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            Xe.h r0 = r0.f54625x0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getTextEndPadding() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54571D0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getTextStartPadding() {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            float r0 = r0.f54570C0
            return r0
        L7:
            r0 = 0
            return r0
    }

    public final void h() {
            r3 = this;
            android.text.TextPaint r0 = r3.getPaint()
            com.google.android.material.chip.a r1 = r3.f54556e
            if (r1 == 0) goto Le
            int[] r1 = r1.getState()
            r0.drawableState = r1
        Le:
            xf.d r1 = r3.getTextAppearance()
            if (r1 == 0) goto L1d
            android.content.Context r2 = r3.getContext()
            com.google.android.material.chip.Chip$a r3 = r3.f54555b0
            r1.e(r2, r0, r3)
        L1d:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            com.google.android.material.chip.a r0 = r1.f54556e
            N5.b0.k(r1, r0)
            return
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int r2) {
            r1 = this;
            int r2 = r2 + 2
            int[] r2 = super.onCreateDrawableState(r2)
            boolean r0 = r1.isChecked()
            if (r0 == 0) goto L11
            int[] r0 = com.google.android.material.chip.Chip.f54544d0
            android.view.View.mergeDrawableStates(r2, r0)
        L11:
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L1e
            boolean r1 = r1.f54621t0
            if (r1 == 0) goto L1e
            int[] r1 = com.google.android.material.chip.Chip.f54545e0
            android.view.View.mergeDrawableStates(r2, r1)
        L1e:
            return r2
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean r3, int r4, android.graphics.Rect r5) {
            r2 = this;
            super.onFocusChanged(r3, r4, r5)
            boolean r0 = r2.f54552V
            if (r0 == 0) goto L17
            com.google.android.material.chip.Chip$b r2 = r2.f54551U
            int r0 = r2.f6023x
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto L12
            r2.j(r0)
        L12:
            if (r3 == 0) goto L17
            r2.m(r4, r5)
        L17:
            return
    }

    @Override // android.view.View
    public final boolean onHoverEvent(android.view.MotionEvent r4) {
            r3 = this;
            int r0 = r4.getActionMasked()
            r1 = 7
            if (r0 == r1) goto L11
            r1 = 10
            if (r0 == r1) goto Lc
            goto L24
        Lc:
            r0 = 0
            r3.setCloseIconHovered(r0)
            goto L24
        L11:
            android.graphics.RectF r0 = r3.getCloseIconTouchBounds()
            float r1 = r4.getX()
            float r2 = r4.getY()
            boolean r0 = r0.contains(r1, r2)
            r3.setCloseIconHovered(r0)
        L24:
            boolean r3 = super.onHoverEvent(r4)
            return r3
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r11) {
            r10 = this;
            super.onInitializeAccessibilityNodeInfo(r11)
            java.lang.CharSequence r0 = r10.getAccessibilityClassName()
            r11.setClassName(r0)
            com.google.android.material.chip.a r0 = r10.f54556e
            r1 = 0
            if (r0 == 0) goto L15
            boolean r0 = r0.f54621t0
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = r1
        L16:
            r11.setCheckable(r0)
            boolean r0 = r10.isClickable()
            r11.setClickable(r0)
            android.view.ViewParent r0 = r10.getParent()
            boolean r0 = r0 instanceof p001if.c
            if (r0 == 0) goto L7e
            android.view.ViewParent r0 = r10.getParent()
            if.c r0 = (p001if.c) r0
            boolean r2 = r0.f75043c
            r3 = -1
            if (r2 == 0) goto L59
            r2 = r1
        L34:
            int r4 = r0.getChildCount()
            if (r1 >= r4) goto L56
            android.view.View r4 = r0.getChildAt(r1)
            boolean r5 = r4 instanceof com.google.android.material.chip.Chip
            if (r5 == 0) goto L53
            android.view.View r5 = r0.getChildAt(r1)
            int r5 = r5.getVisibility()
            if (r5 != 0) goto L53
            com.google.android.material.chip.Chip r4 = (com.google.android.material.chip.Chip) r4
            if (r4 != r10) goto L51
            goto L57
        L51:
            int r2 = r2 + 1
        L53:
            int r1 = r1 + 1
            goto L34
        L56:
            r2 = r3
        L57:
            r6 = r2
            goto L5a
        L59:
            r6 = r3
        L5a:
            r0 = 2131364191(0x7f0a095f, float:1.8348212E38)
            java.lang.Object r0 = r10.getTag(r0)
            boolean r1 = r0 instanceof java.lang.Integer
            if (r1 != 0) goto L67
        L65:
            r4 = r3
            goto L6e
        L67:
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r3 = r0.intValue()
            goto L65
        L6e:
            boolean r9 = r10.isChecked()
            r5 = 1
            r7 = 1
            r8 = 0
            y2.j$e r10 = y2.j.e.a(r4, r5, r6, r7, r8, r9)
            android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo r10 = r10.f84819a
            r11.setCollectionItemInfo(r10)
        L7e:
            return
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    @android.annotation.TargetApi(24)
    public final android.view.PointerIcon onResolvePointerIcon(android.view.MotionEvent r4, int r5) {
            r3 = this;
            android.graphics.RectF r0 = r3.getCloseIconTouchBounds()
            float r1 = r4.getX()
            float r2 = r4.getY()
            boolean r0 = r0.contains(r1, r2)
            if (r0 == 0) goto L23
            boolean r0 = r3.isEnabled()
            if (r0 == 0) goto L23
            android.content.Context r3 = r3.getContext()
            r4 = 1002(0x3ea, float:1.404E-42)
            android.view.PointerIcon r3 = android.view.PointerIcon.getSystemIcon(r3, r4)
            return r3
        L23:
            android.view.PointerIcon r3 = super.onResolvePointerIcon(r4, r5)
            return r3
    }

    @Override // android.widget.TextView, android.view.View
    @android.annotation.TargetApi(17)
    public final void onRtlPropertiesChanged(int r2) {
            r1 = this;
            super.onRtlPropertiesChanged(r2)
            int r0 = r1.f54548M
            if (r0 == r2) goto Lc
            r1.f54548M = r2
            r1.g()
        Lc:
            return
    }

    @Override // android.widget.TextView, android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L4a
            if (r0 == r3) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L45
            goto L50
        L21:
            boolean r0 = r5.f54562x
            if (r0 == 0) goto L50
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r2)
        L2a:
            r0 = r3
            goto L51
        L2c:
            boolean r0 = r5.f54562x
            if (r0 == 0) goto L45
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r0 = r5.f54559h
            if (r0 == 0) goto L3a
            r0.onClick(r5)
        L3a:
            boolean r0 = r5.f54552V
            if (r0 == 0) goto L43
            com.google.android.material.chip.Chip$b r0 = r5.f54551U
            r0.q(r3, r3)
        L43:
            r0 = r3
            goto L46
        L45:
            r0 = r2
        L46:
            r5.setCloseIconPressed(r2)
            goto L51
        L4a:
            if (r1 == 0) goto L50
            r5.setCloseIconPressed(r3)
            goto L2a
        L50:
            r0 = r2
        L51:
            if (r0 != 0) goto L5b
            boolean r5 = super.onTouchEvent(r6)
            if (r5 == 0) goto L5a
            goto L5b
        L5a:
            return r2
        L5b:
            return r3
    }

    public void setAccessibilityClassName(java.lang.CharSequence r1) {
            r0 = this;
            r0.f54550T = r1
            return
    }

    @Override // android.view.View
    public void setBackground(android.graphics.drawable.Drawable r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.getBackgroundDrawable()
            if (r2 == r0) goto Lb
            android.graphics.drawable.RippleDrawable r0 = r1.f54558g
            if (r2 == r0) goto Lb
            return
        Lb:
            super.setBackground(r2)
            return
    }

    @Override // android.view.View
    public void setBackgroundColor(int r1) {
            r0 = this;
            return
    }

    @Override // p330q.C5727f, android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.getBackgroundDrawable()
            if (r2 == r0) goto Lb
            android.graphics.drawable.RippleDrawable r0 = r1.f54558g
            if (r2 == r0) goto Lb
            return
        Lb:
            super.setBackgroundDrawable(r2)
            return
    }

    @Override // p330q.C5727f, android.view.View
    public void setBackgroundResource(int r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public void setBackgroundTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public void setBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            return
    }

    public void setCheckable(boolean r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.E(r1)
        L7:
            return
    }

    public void setCheckableResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            boolean r2 = r0.getBoolean(r2)
            r1.E(r2)
        L11:
            return
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean r2) {
            r1 = this;
            com.google.android.material.chip.a r0 = r1.f54556e
            if (r0 != 0) goto L7
            r1.l = r2
            return
        L7:
            boolean r0 = r0.f54621t0
            if (r0 == 0) goto Le
            super.setChecked(r2)
        Le:
            return
    }

    public void setCheckedIcon(android.graphics.drawable.Drawable r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.F(r1)
        L7:
            return
    }

    @java.lang.Deprecated
    public void setCheckedIconEnabled(boolean r1) {
            r0 = this;
            r0.setCheckedIconVisible(r1)
            return
    }

    @java.lang.Deprecated
    public void setCheckedIconEnabledResource(int r1) {
            r0 = this;
            r0.setCheckedIconVisible(r1)
            return
    }

    public void setCheckedIconResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto Ld
            android.content.Context r0 = r1.f54575H0
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.F(r2)
        Ld:
            return
    }

    public void setCheckedIconTint(android.content.res.ColorStateList r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.G(r1)
        L7:
            return
    }

    public void setCheckedIconTintResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto Ld
            android.content.Context r0 = r1.f54575H0
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            r1.G(r2)
        Ld:
            return
    }

    public void setCheckedIconVisible(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            boolean r2 = r0.getBoolean(r2)
            r1.H(r2)
        L11:
            return
    }

    public void setCheckedIconVisible(boolean r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.H(r1)
        L7:
            return
    }

    public void setChipBackgroundColor(android.content.res.ColorStateList r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.res.ColorStateList r0 = r1.f54596b0
            if (r0 == r2) goto L11
            r1.f54596b0 = r2
            int[] r2 = r1.getState()
            r1.onStateChange(r2)
        L11:
            return
    }

    public void setChipBackgroundColorResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L17
            android.content.Context r0 = r1.f54575H0
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            android.content.res.ColorStateList r0 = r1.f54596b0
            if (r0 == r2) goto L17
            r1.f54596b0 = r2
            int[] r2 = r1.getState()
            r1.onStateChange(r2)
        L17:
            return
    }

    @java.lang.Deprecated
    public void setChipCornerRadius(float r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.I(r1)
        L7:
            return
    }

    @java.lang.Deprecated
    public void setChipCornerRadiusResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            r1.I(r2)
        L11:
            return
    }

    public void setChipDrawable(com.google.android.material.chip.a r4) {
            r3 = this;
            com.google.android.material.chip.a r0 = r3.f54556e
            if (r0 == r4) goto L1f
            if (r0 == 0) goto Le
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r2 = 0
            r1.<init>(r2)
            r0.f54601d1 = r1
        Le:
            r3.f54556e = r4
            r0 = 0
            r4.f54605f1 = r0
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r3)
            r4.f54601d1 = r0
            int r4 = r3.f54549Q
            r3.c(r4)
        L1f:
            return
    }

    public void setChipEndPadding(float r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L12
            float r0 = r1.f54574G0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L12
            r1.f54574G0 = r2
            r1.invalidateSelf()
            r1.C()
        L12:
            return
    }

    public void setChipEndPaddingResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L1c
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            float r0 = r1.f54574G0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1c
            r1.f54574G0 = r2
            r1.invalidateSelf()
            r1.C()
        L1c:
            return
    }

    public void setChipIcon(android.graphics.drawable.Drawable r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.J(r1)
        L7:
            return
    }

    @java.lang.Deprecated
    public void setChipIconEnabled(boolean r1) {
            r0 = this;
            r0.setChipIconVisible(r1)
            return
    }

    @java.lang.Deprecated
    public void setChipIconEnabledResource(int r1) {
            r0 = this;
            r0.setChipIconVisible(r1)
            return
    }

    public void setChipIconResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto Ld
            android.content.Context r0 = r1.f54575H0
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.J(r2)
        Ld:
            return
    }

    public void setChipIconSize(float r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.K(r1)
        L7:
            return
    }

    public void setChipIconSizeResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            r1.K(r2)
        L11:
            return
    }

    public void setChipIconTint(android.content.res.ColorStateList r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.L(r1)
        L7:
            return
    }

    public void setChipIconTintResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto Ld
            android.content.Context r0 = r1.f54575H0
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            r1.L(r2)
        Ld:
            return
    }

    public void setChipIconVisible(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            boolean r2 = r0.getBoolean(r2)
            r1.M(r2)
        L11:
            return
    }

    public void setChipIconVisible(boolean r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.M(r1)
        L7:
            return
    }

    public void setChipMinHeight(float r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L12
            float r0 = r1.f54598c0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L12
            r1.f54598c0 = r2
            r1.invalidateSelf()
            r1.C()
        L12:
            return
    }

    public void setChipMinHeightResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L1c
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            float r0 = r1.f54598c0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1c
            r1.f54598c0 = r2
            r1.invalidateSelf()
            r1.C()
        L1c:
            return
    }

    public void setChipStartPadding(float r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L12
            float r0 = r1.f54627z0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L12
            r1.f54627z0 = r2
            r1.invalidateSelf()
            r1.C()
        L12:
            return
    }

    public void setChipStartPaddingResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L1c
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            float r0 = r1.f54627z0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1c
            r1.f54627z0 = r2
            r1.invalidateSelf()
            r1.C()
        L1c:
            return
    }

    public void setChipStrokeColor(android.content.res.ColorStateList r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.N(r1)
        L7:
            return
    }

    public void setChipStrokeColorResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto Ld
            android.content.Context r0 = r1.f54575H0
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            r1.N(r2)
        Ld:
            return
    }

    public void setChipStrokeWidth(float r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.O(r1)
        L7:
            return
    }

    public void setChipStrokeWidthResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            r1.O(r2)
        L11:
            return
    }

    @java.lang.Deprecated
    public void setChipText(java.lang.CharSequence r1) {
            r0 = this;
            r0.setText(r1)
            return
    }

    @java.lang.Deprecated
    public void setChipTextResource(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            java.lang.String r2 = r0.getString(r2)
            r1.setText(r2)
            return
    }

    public void setCloseIcon(android.graphics.drawable.Drawable r2) {
            r1 = this;
            com.google.android.material.chip.a r0 = r1.f54556e
            if (r0 == 0) goto L7
            r0.P(r2)
        L7:
            r1.e()
            return
    }

    public void setCloseIconContentDescription(java.lang.CharSequence r3) {
            r2 = this;
            com.google.android.material.chip.a r2 = r2.f54556e
            if (r2 == 0) goto L28
            android.text.SpannableStringBuilder r0 = r2.f54620s0
            if (r0 == r3) goto L28
            java.lang.String r0 = p430v2.a.f77185b
            java.util.Locale r0 = java.util.Locale.getDefault()
            int r0 = android.text.TextUtils.getLayoutDirectionFromLocale(r0)
            r1 = 1
            if (r0 != r1) goto L18
            v2.a r0 = p430v2.a.f77188e
            goto L1a
        L18:
            v2.a r0 = p430v2.a.f77187d
        L1a:
            r0.getClass()
            v2.c$c r1 = p430v2.c.f77206a
            android.text.SpannableStringBuilder r3 = r0.c(r3)
            r2.f54620s0 = r3
            r2.invalidateSelf()
        L28:
            return
    }

    @java.lang.Deprecated
    public void setCloseIconEnabled(boolean r1) {
            r0 = this;
            r0.setCloseIconVisible(r1)
            return
    }

    @java.lang.Deprecated
    public void setCloseIconEnabledResource(int r1) {
            r0 = this;
            r0.setCloseIconVisible(r1)
            return
    }

    public void setCloseIconEndPadding(float r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.Q(r1)
        L7:
            return
    }

    public void setCloseIconEndPaddingResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            r1.Q(r2)
        L11:
            return
    }

    public void setCloseIconResource(int r3) {
            r2 = this;
            com.google.android.material.chip.a r0 = r2.f54556e
            if (r0 == 0) goto Ld
            android.content.Context r1 = r0.f54575H0
            android.graphics.drawable.Drawable r3 = Bj.a.f(r1, r3)
            r0.P(r3)
        Ld:
            r2.e()
            return
    }

    public void setCloseIconSize(float r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.R(r1)
        L7:
            return
    }

    public void setCloseIconSizeResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            r1.R(r2)
        L11:
            return
    }

    public void setCloseIconStartPadding(float r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.S(r1)
        L7:
            return
    }

    public void setCloseIconStartPaddingResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            r1.S(r2)
        L11:
            return
    }

    public void setCloseIconTint(android.content.res.ColorStateList r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.T(r1)
        L7:
            return
    }

    public void setCloseIconTintResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto Ld
            android.content.Context r0 = r1.f54575H0
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            r1.T(r2)
        Ld:
            return
    }

    public void setCloseIconVisible(int r2) {
            r1 = this;
            android.content.res.Resources r0 = r1.getResources()
            boolean r2 = r0.getBoolean(r2)
            r1.setCloseIconVisible(r2)
            return
    }

    public void setCloseIconVisible(boolean r2) {
            r1 = this;
            com.google.android.material.chip.a r0 = r1.f54556e
            if (r0 == 0) goto L7
            r0.U(r2)
        L7:
            r1.e()
            return
    }

    @Override // p330q.C5727f, android.widget.TextView
    public final void setCompoundDrawables(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            if (r1 != 0) goto L10
            if (r3 != 0) goto L8
            super.setCompoundDrawables(r1, r2, r3, r4)
            return
        L8:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set end drawable using R.attr#closeIcon."
            r0.<init>(r1)
            throw r0
        L10:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set start drawable using R.attr#chipIcon."
            r0.<init>(r1)
            throw r0
    }

    @Override // p330q.C5727f, android.widget.TextView
    public final void setCompoundDrawablesRelative(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            if (r1 != 0) goto L10
            if (r3 != 0) goto L8
            super.setCompoundDrawablesRelative(r1, r2, r3, r4)
            return
        L8:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set end drawable using R.attr#closeIcon."
            r0.<init>(r1)
            throw r0
        L10:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set start drawable using R.attr#chipIcon."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int r1, int r2, int r3, int r4) {
            r0 = this;
            if (r1 != 0) goto L10
            if (r3 != 0) goto L8
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r2, r3, r4)
            return
        L8:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set end drawable using R.attr#closeIcon."
            r0.<init>(r1)
            throw r0
        L10:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set start drawable using R.attr#chipIcon."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            if (r1 != 0) goto L10
            if (r3 != 0) goto L8
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r2, r3, r4)
            return
        L8:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set end drawable using R.attr#closeIcon."
            r0.<init>(r1)
            throw r0
        L10:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set start drawable using R.attr#chipIcon."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int r1, int r2, int r3, int r4) {
            r0 = this;
            if (r1 != 0) goto L10
            if (r3 != 0) goto L8
            super.setCompoundDrawablesWithIntrinsicBounds(r1, r2, r3, r4)
            return
        L8:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set end drawable using R.attr#closeIcon."
            r0.<init>(r1)
            throw r0
        L10:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set start drawable using R.attr#chipIcon."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2, android.graphics.drawable.Drawable r3, android.graphics.drawable.Drawable r4) {
            r0 = this;
            if (r1 != 0) goto L10
            if (r3 != 0) goto L8
            super.setCompoundDrawablesWithIntrinsicBounds(r1, r2, r3, r4)
            return
        L8:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set right drawable using R.attr#closeIcon."
            r0.<init>(r1)
            throw r0
        L10:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Please set left drawable using R.attr#chipIcon."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.view.View
    public void setElevation(float r1) {
            r0 = this;
            super.setElevation(r1)
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto La
            r0.l(r1)
        La:
            return
    }

    @Override // android.widget.TextView
    public void setEllipsize(android.text.TextUtils.TruncateAt r2) {
            r1 = this;
            com.google.android.material.chip.a r0 = r1.f54556e
            if (r0 != 0) goto L5
            goto L12
        L5:
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.MARQUEE
            if (r2 == r0) goto L13
            super.setEllipsize(r2)
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L12
            r1.f54603e1 = r2
        L12:
            return
        L13:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Text within a chip are not allowed to scroll."
            r1.<init>(r2)
            throw r1
    }

    public void setEnsureMinTouchTargetSize(boolean r1) {
            r0 = this;
            r0.f54547L = r1
            int r1 = r0.f54549Q
            r0.c(r1)
            return
    }

    @Override // android.widget.TextView
    public void setGravity(int r2) {
            r1 = this;
            r0 = 8388627(0x800013, float:1.175497E-38)
            if (r2 == r0) goto L6
            return
        L6:
            super.setGravity(r2)
            return
    }

    public void setHideMotionSpec(Xe.h r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L6
            r0.f54626y0 = r1
        L6:
            return
    }

    public void setHideMotionSpecResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto Lc
            android.content.Context r0 = r1.f54575H0
            Xe.h r2 = Xe.h.b(r0, r2)
            r1.f54626y0 = r2
        Lc:
            return
    }

    public void setIconEndPadding(float r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.V(r1)
        L7:
            return
    }

    public void setIconEndPaddingResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            r1.V(r2)
        L11:
            return
    }

    public void setIconStartPadding(float r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L7
            r0.W(r1)
        L7:
            return
    }

    public void setIconStartPaddingResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L11
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            r1.W(r2)
        L11:
            return
    }

    @Override // p365rf.i
    public void setInternalOnCheckedChangeListener(rf.i.a<com.google.android.material.chip.Chip> r1) {
            r0 = this;
            r0.f54561k = r1
            return
    }

    @Override // android.view.View
    public void setLayoutDirection(int r2) {
            r1 = this;
            com.google.android.material.chip.a r0 = r1.f54556e
            if (r0 != 0) goto L5
            return
        L5:
            super.setLayoutDirection(r2)
            return
    }

    @Override // android.widget.TextView
    public void setLines(int r2) {
            r1 = this;
            r0 = 1
            if (r2 > r0) goto L7
            super.setLines(r2)
            return
        L7:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Chip does not support multi-line text"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.widget.TextView
    public void setMaxLines(int r2) {
            r1 = this;
            r0 = 1
            if (r2 > r0) goto L7
            super.setMaxLines(r2)
            return
        L7:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Chip does not support multi-line text"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int r1) {
            r0 = this;
            super.setMaxWidth(r1)
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L9
            r0.f54607g1 = r1
        L9:
            return
    }

    @Override // android.widget.TextView
    public void setMinLines(int r2) {
            r1 = this;
            r0 = 1
            if (r2 > r0) goto L7
            super.setMinLines(r2)
            return
        L7:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Chip does not support multi-line text"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(android.widget.CompoundButton.OnCheckedChangeListener r1) {
            r0 = this;
            r0.f54560j = r1
            return
    }

    public void setOnCloseIconClickListener(android.view.View.OnClickListener r1) {
            r0 = this;
            r0.f54559h = r1
            r0.e()
            return
    }

    public void setRippleColor(android.content.res.ColorStateList r2) {
            r1 = this;
            com.google.android.material.chip.a r0 = r1.f54556e
            if (r0 == 0) goto L7
            r0.X(r2)
        L7:
            com.google.android.material.chip.a r2 = r1.f54556e
            r2.getClass()
            r1.f()
            return
    }

    public void setRippleColorResource(int r3) {
            r2 = this;
            com.google.android.material.chip.a r0 = r2.f54556e
            if (r0 == 0) goto L15
            android.content.Context r1 = r0.f54575H0
            android.content.res.ColorStateList r3 = p235l2.a.b(r1, r3)
            r0.X(r3)
            com.google.android.material.chip.a r3 = r2.f54556e
            r3.getClass()
            r2.f()
        L15:
            return
    }

    @Override // Bf.n
    public void setShapeAppearanceModel(Bf.j r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            r0.setShapeAppearanceModel(r1)
            return
    }

    public void setShowMotionSpec(Xe.h r1) {
            r0 = this;
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto L6
            r0.f54625x0 = r1
        L6:
            return
    }

    public void setShowMotionSpecResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto Lc
            android.content.Context r0 = r1.f54575H0
            Xe.h r2 = Xe.h.b(r0, r2)
            r1.f54625x0 = r2
        Lc:
            return
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L6
            super.setSingleLine(r1)
            return
        L6:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Chip does not support multi-line text"
            r0.<init>(r1)
            throw r0
    }

    @Override // android.widget.TextView
    public final void setText(java.lang.CharSequence r2, android.widget.TextView.BufferType r3) {
            r1 = this;
            com.google.android.material.chip.a r0 = r1.f54556e
            if (r0 != 0) goto L5
            goto L2c
        L5:
            if (r2 != 0) goto L9
            java.lang.String r2 = ""
        L9:
            boolean r0 = r0.f54605f1
            if (r0 == 0) goto Lf
            r0 = 0
            goto L10
        Lf:
            r0 = r2
        L10:
            super.setText(r0, r3)
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L2c
            java.lang.CharSequence r3 = r1.f54608h0
            boolean r3 = android.text.TextUtils.equals(r3, r2)
            if (r3 != 0) goto L2c
            r1.f54608h0 = r2
            rf.u r2 = r1.f54581N0
            r3 = 1
            r2.f75123e = r3
            r1.invalidateSelf()
            r1.C()
        L2c:
            return
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int r4) {
            r3 = this;
            super.setTextAppearance(r4)
            com.google.android.material.chip.a r0 = r3.f54556e
            if (r0 == 0) goto L13
            xf.d r1 = new xf.d
            android.content.Context r2 = r0.f54575H0
            r1.<init>(r2, r4)
            rf.u r4 = r0.f54581N0
            r4.b(r1, r2)
        L13:
            r3.h()
            return
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(android.content.Context r3, int r4) {
            r2 = this;
            super.setTextAppearance(r3, r4)
            com.google.android.material.chip.a r3 = r2.f54556e
            if (r3 == 0) goto L13
            xf.d r0 = new xf.d
            android.content.Context r1 = r3.f54575H0
            r0.<init>(r1, r4)
            rf.u r3 = r3.f54581N0
            r3.b(r0, r1)
        L13:
            r2.h()
            return
    }

    public void setTextAppearance(p480xf.d r3) {
            r2 = this;
            com.google.android.material.chip.a r0 = r2.f54556e
            if (r0 == 0) goto Lb
            rf.u r1 = r0.f54581N0
            android.content.Context r0 = r0.f54575H0
            r1.b(r3, r0)
        Lb:
            r2.h()
            return
    }

    public void setTextAppearanceResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            r1.setTextAppearance(r0, r2)
            return
    }

    public void setTextEndPadding(float r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L12
            float r0 = r1.f54571D0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L12
            r1.f54571D0 = r2
            r1.invalidateSelf()
            r1.C()
        L12:
            return
    }

    public void setTextEndPaddingResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L1c
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            float r0 = r1.f54571D0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1c
            r1.f54571D0 = r2
            r1.invalidateSelf()
            r1.C()
        L1c:
            return
    }

    @Override // android.widget.TextView
    public final void setTextSize(int r3, float r4) {
            r2 = this;
            super.setTextSize(r3, r4)
            com.google.android.material.chip.a r0 = r2.f54556e
            if (r0 == 0) goto L23
            android.content.res.Resources r1 = r2.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r3 = android.util.TypedValue.applyDimension(r3, r4, r1)
            rf.u r4 = r0.f54581N0
            xf.d r1 = r4.f75125g
            if (r1 == 0) goto L23
            r1.f83838k = r3
            android.text.TextPaint r4 = r4.f75119a
            r4.setTextSize(r3)
            r0.a()
        L23:
            r2.h()
            return
    }

    public void setTextStartPadding(float r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L12
            float r0 = r1.f54570C0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L12
            r1.f54570C0 = r2
            r1.invalidateSelf()
            r1.C()
        L12:
            return
    }

    public void setTextStartPaddingResource(int r2) {
            r1 = this;
            com.google.android.material.chip.a r1 = r1.f54556e
            if (r1 == 0) goto L1c
            android.content.Context r0 = r1.f54575H0
            android.content.res.Resources r0 = r0.getResources()
            float r2 = r0.getDimension(r2)
            float r0 = r1.f54570C0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1c
            r1.f54570C0 = r2
            r1.invalidateSelf()
            r1.C()
        L1c:
            return
    }
}
