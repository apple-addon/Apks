package Ze;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends android.graphics.drawable.Drawable implements rf.u.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ref.WeakReference<android.content.Context> f28332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bf.g f28333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p365rf.u f28334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.Rect f28335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ze.b f28336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f28337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f28338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28339h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f28340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f28341k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.ref.WeakReference<android.view.View> f28342x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.ref.WeakReference<android.widget.FrameLayout> f28343y;

    public a(android.content.Context r10, Ze.b.a r11) {
            r9 = this;
            r9.<init>()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r10)
            r9.f28332a = r0
            int[] r1 = p365rf.x.f75129b
            java.lang.String r2 = "Theme.MaterialComponents"
            p365rf.x.c(r10, r1, r2)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r9.f28335d = r1
            rf.u r1 = new rf.u
            r1.<init>(r9)
            r9.f28334c = r1
            android.text.TextPaint r2 = r1.f75119a
            android.graphics.Paint$Align r3 = android.graphics.Paint.Align.CENTER
            r2.setTextAlign(r3)
            Ze.b r3 = new Ze.b
            r3.<init>(r10, r11)
            r9.f28336e = r3
            Bf.g r11 = new Bf.g
            boolean r4 = r9.f()
            Ze.b$a r3 = r3.f28345b
            if (r4 == 0) goto L3e
            java.lang.Integer r4 = r3.f28378g
            int r4 = r4.intValue()
            goto L44
        L3e:
            java.lang.Integer r4 = r3.f28374e
            int r4 = r4.intValue()
        L44:
            boolean r5 = r9.f()
            if (r5 == 0) goto L51
            java.lang.Integer r5 = r3.f28379h
            int r5 = r5.intValue()
            goto L57
        L51:
            java.lang.Integer r5 = r3.f28376f
            int r5 = r5.intValue()
        L57:
            Bf.j$a r10 = Bf.j.a(r10, r4, r5)
            Bf.j r10 = r10.a()
            r11.<init>(r10)
            r9.f28333b = r11
            r9.h()
            java.lang.Object r10 = r0.get()
            android.content.Context r10 = (android.content.Context) r10
            if (r10 != 0) goto L70
            goto L95
        L70:
            xf.d r0 = new xf.d
            java.lang.Integer r4 = r3.f28372d
            int r4 = r4.intValue()
            r0.<init>(r10, r4)
            xf.d r4 = r1.f75125g
            if (r4 != r0) goto L80
            goto L95
        L80:
            r1.b(r0, r10)
            java.lang.Integer r10 = r3.f28370c
            int r10 = r10.intValue()
            r2.setColor(r10)
            r9.invalidateSelf()
            r9.j()
            r9.invalidateSelf()
        L95:
            int r10 = r3.f28382x
            r0 = -2
            r4 = 1
            if (r10 == r0) goto Laa
            double r5 = (double) r10
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r5 = r5 - r7
            r7 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r5 = java.lang.Math.pow(r7, r5)
            int r10 = (int) r5
            int r10 = r10 - r4
            r9.f28339h = r10
            goto Lae
        Laa:
            int r10 = r3.f28383y
            r9.f28339h = r10
        Lae:
            r1.f75123e = r4
            r9.j()
            r9.invalidateSelf()
            r1.f75123e = r4
            r9.h()
            r9.j()
            r9.invalidateSelf()
            int r10 = r9.getAlpha()
            r2.setAlpha(r10)
            r9.invalidateSelf()
            java.lang.Integer r10 = r3.f28368b
            int r10 = r10.intValue()
            android.content.res.ColorStateList r10 = android.content.res.ColorStateList.valueOf(r10)
            Bf.g$b r0 = r11.f1316a
            android.content.res.ColorStateList r0 = r0.f1331c
            if (r0 == r10) goto Le1
            r11.m(r10)
            r9.invalidateSelf()
        Le1:
            java.lang.Integer r10 = r3.f28370c
            int r10 = r10.intValue()
            r2.setColor(r10)
            r9.invalidateSelf()
            java.lang.ref.WeakReference<android.view.View> r10 = r9.f28342x
            if (r10 == 0) goto L10e
            java.lang.Object r10 = r10.get()
            if (r10 == 0) goto L10e
            java.lang.ref.WeakReference<android.view.View> r10 = r9.f28342x
            java.lang.Object r10 = r10.get()
            android.view.View r10 = (android.view.View) r10
            java.lang.ref.WeakReference<android.widget.FrameLayout> r11 = r9.f28343y
            if (r11 == 0) goto L10a
            java.lang.Object r11 = r11.get()
            android.widget.FrameLayout r11 = (android.widget.FrameLayout) r11
            goto L10b
        L10a:
            r11 = 0
        L10b:
            r9.i(r10, r11)
        L10e:
            r9.j()
            java.lang.Boolean r10 = r3.f28361V
            boolean r10 = r10.booleanValue()
            r11 = 0
            r9.setVisible(r10, r11)
            return
    }

    @Override // rf.u.b
    public final void a() {
            r0 = this;
            r0.invalidateSelf()
            return
    }

    public final java.lang.String b() {
            r8 = this;
            Ze.b r0 = r8.f28336e
            Ze.b$a r1 = r0.f28345b
            java.lang.String r2 = r1.f28381k
            r3 = 0
            r4 = 1
            if (r2 == 0) goto Lc
            r5 = r4
            goto Ld
        Lc:
            r5 = r3
        Ld:
            java.lang.ref.WeakReference<android.content.Context> r6 = r8.f28332a
            r7 = -2
            if (r5 == 0) goto L40
            int r8 = r1.f28382x
            if (r8 != r7) goto L17
            goto L3f
        L17:
            if (r2 == 0) goto L3f
            int r0 = r2.length()
            if (r0 <= r8) goto L3f
            java.lang.Object r0 = r6.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 != 0) goto L28
            goto L5d
        L28:
            int r8 = r8 - r4
            java.lang.String r8 = r2.substring(r3, r8)
            r1 = 2132018776(0x7f140658, float:1.9675868E38)
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "…"
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r1}
            java.lang.String r8 = java.lang.String.format(r0, r8)
            return r8
        L3f:
            return r2
        L40:
            boolean r1 = r8.g()
            if (r1 == 0) goto L8a
            int r1 = r8.f28339h
            Ze.b$a r0 = r0.f28345b
            if (r1 == r7) goto L7a
            int r1 = r8.e()
            int r2 = r8.f28339h
            if (r1 > r2) goto L55
            goto L7a
        L55:
            java.lang.Object r1 = r6.get()
            android.content.Context r1 = (android.content.Context) r1
            if (r1 != 0) goto L60
        L5d:
            java.lang.String r8 = ""
            return r8
        L60:
            java.util.Locale r0 = r0.f28355H
            r2 = 2132019002(0x7f14073a, float:1.9676327E38)
            java.lang.String r1 = r1.getString(r2)
            int r8 = r8.f28339h
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.String r2 = "+"
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r2}
            java.lang.String r8 = java.lang.String.format(r0, r1, r8)
            return r8
        L7a:
            java.util.Locale r0 = r0.f28355H
            java.text.NumberFormat r0 = java.text.NumberFormat.getInstance(r0)
            int r8 = r8.e()
            long r1 = (long) r8
            java.lang.String r8 = r0.format(r1)
            return r8
        L8a:
            r8 = 0
            return r8
    }

    public final java.lang.CharSequence c() {
            r4 = this;
            boolean r0 = r4.isVisible()
            if (r0 != 0) goto L7
            goto L64
        L7:
            Ze.b r0 = r4.f28336e
            Ze.b$a r1 = r0.f28345b
            java.lang.String r2 = r1.f28381k
            if (r2 == 0) goto L15
            java.lang.String r4 = r1.f28356L
            if (r4 == 0) goto L14
            return r4
        L14:
            return r2
        L15:
            boolean r1 = r4.g()
            Ze.b$a r0 = r0.f28345b
            if (r1 == 0) goto L66
            int r1 = r0.f28358Q
            if (r1 == 0) goto L64
            java.lang.ref.WeakReference<android.content.Context> r1 = r4.f28332a
            java.lang.Object r1 = r1.get()
            android.content.Context r1 = (android.content.Context) r1
            if (r1 != 0) goto L2c
            goto L64
        L2c:
            int r2 = r4.f28339h
            r3 = -2
            if (r2 == r3) goto L49
            int r2 = r4.e()
            int r3 = r4.f28339h
            if (r2 > r3) goto L3a
            goto L49
        L3a:
            int r4 = r0.f28359T
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r4 = r1.getString(r4, r0)
            return r4
        L49:
            android.content.res.Resources r1 = r1.getResources()
            int r0 = r0.f28358Q
            int r2 = r4.e()
            int r4 = r4.e()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r4 = r1.getQuantityString(r0, r2, r4)
            return r4
        L64:
            r4 = 0
            return r4
        L66:
            java.lang.CharSequence r4 = r0.f28357M
            return r4
    }

    public final android.widget.FrameLayout d() {
            r0 = this;
            java.lang.ref.WeakReference<android.widget.FrameLayout> r0 = r0.f28343y
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r0.get()
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r7) {
            r6 = this;
            android.graphics.Rect r0 = r6.getBounds()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L53
            int r0 = r6.getAlpha()
            if (r0 == 0) goto L53
            boolean r0 = r6.isVisible()
            if (r0 != 0) goto L17
            goto L53
        L17:
            Bf.g r0 = r6.f28333b
            r0.draw(r7)
            boolean r0 = r6.f()
            if (r0 == 0) goto L53
            java.lang.String r0 = r6.b()
            if (r0 == 0) goto L53
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            rf.u r2 = r6.f28334c
            android.text.TextPaint r3 = r2.f75119a
            r4 = 0
            int r5 = r0.length()
            r3.getTextBounds(r0, r4, r5, r1)
            float r3 = r6.f28338g
            float r4 = r1.exactCenterY()
            float r3 = r3 - r4
            float r6 = r6.f28337f
            int r1 = r1.bottom
            if (r1 > 0) goto L49
            int r1 = (int) r3
        L47:
            float r1 = (float) r1
            goto L4e
        L49:
            int r1 = java.lang.Math.round(r3)
            goto L47
        L4e:
            android.text.TextPaint r2 = r2.f75119a
            r7.drawText(r0, r6, r1, r2)
        L53:
            return
    }

    public final int e() {
            r1 = this;
            Ze.b r1 = r1.f28336e
            Ze.b$a r1 = r1.f28345b
            int r1 = r1.l
            r0 = -1
            if (r1 == r0) goto La
            return r1
        La:
            r1 = 0
            return r1
    }

    public final boolean f() {
            r1 = this;
            Ze.b r0 = r1.f28336e
            Ze.b$a r0 = r0.f28345b
            java.lang.String r0 = r0.f28381k
            if (r0 == 0) goto L9
            goto Lf
        L9:
            boolean r1 = r1.g()
            if (r1 == 0) goto L11
        Lf:
            r1 = 1
            return r1
        L11:
            r1 = 0
            return r1
    }

    public final boolean g() {
            r1 = this;
            Ze.b r1 = r1.f28336e
            Ze.b$a r1 = r1.f28345b
            java.lang.String r0 = r1.f28381k
            if (r0 == 0) goto L9
            goto L10
        L9:
            int r1 = r1.l
            r0 = -1
            if (r1 == r0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
            r0 = this;
            Ze.b r0 = r0.f28336e
            Ze.b$a r0 = r0.f28345b
            int r0 = r0.f28380j
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r0 = this;
            android.graphics.Rect r0 = r0.f28335d
            int r0 = r0.height()
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r0 = this;
            android.graphics.Rect r0 = r0.f28335d
            int r0 = r0.width()
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            r0 = -3
            return r0
    }

    public final void h() {
            r4 = this;
            java.lang.ref.WeakReference<android.content.Context> r0 = r4.f28332a
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            boolean r1 = r4.f()
            Ze.b r2 = r4.f28336e
            if (r1 == 0) goto L1c
            Ze.b$a r1 = r2.f28345b
            java.lang.Integer r1 = r1.f28378g
            int r1 = r1.intValue()
            goto L24
        L1c:
            Ze.b$a r1 = r2.f28345b
            java.lang.Integer r1 = r1.f28374e
            int r1 = r1.intValue()
        L24:
            boolean r3 = r4.f()
            if (r3 == 0) goto L33
            Ze.b$a r2 = r2.f28345b
            java.lang.Integer r2 = r2.f28379h
            int r2 = r2.intValue()
            goto L3b
        L33:
            Ze.b$a r2 = r2.f28345b
            java.lang.Integer r2 = r2.f28376f
            int r2 = r2.intValue()
        L3b:
            Bf.j$a r0 = Bf.j.a(r0, r1, r2)
            Bf.j r0 = r0.a()
            Bf.g r1 = r4.f28333b
            r1.setShapeAppearanceModel(r0)
            r4.invalidateSelf()
            return
    }

    public final void i(android.view.View r2, android.widget.FrameLayout r3) {
            r1 = this;
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f28342x = r0
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r3)
            r1.f28343y = r0
            android.view.ViewParent r2 = r2.getParent()
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r3 = 0
            r2.setClipChildren(r3)
            r2.setClipToPadding(r3)
            r1.j()
            r1.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void j() {
            r14 = this;
            java.lang.ref.WeakReference<android.content.Context> r0 = r14.f28332a
            java.lang.Object r1 = r0.get()
            android.content.Context r1 = (android.content.Context) r1
            java.lang.ref.WeakReference<android.view.View> r2 = r14.f28342x
            r3 = 0
            if (r2 == 0) goto L14
            java.lang.Object r2 = r2.get()
            android.view.View r2 = (android.view.View) r2
            goto L15
        L14:
            r2 = r3
        L15:
            if (r1 == 0) goto L2c6
            if (r2 != 0) goto L1b
            goto L2c6
        L1b:
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            android.graphics.Rect r4 = r14.f28335d
            r1.set(r4)
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            r2.getDrawingRect(r5)
            java.lang.ref.WeakReference<android.widget.FrameLayout> r6 = r14.f28343y
            if (r6 == 0) goto L37
            java.lang.Object r3 = r6.get()
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
        L37:
            if (r3 != 0) goto L3a
            goto L3d
        L3a:
            r3.offsetDescendantRectToMyCoords(r2, r5)
        L3d:
            boolean r3 = r14.f()
            Ze.b r6 = r14.f28336e
            if (r3 == 0) goto L48
            float r3 = r6.f28347d
            goto L4a
        L48:
            float r3 = r6.f28346c
        L4a:
            r14.f28340j = r3
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r8 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            r9 = 1073741824(0x40000000, float:2.0)
            if (r8 == 0) goto L59
            r14.f28341k = r3
            r14.l = r3
            goto L81
        L59:
            boolean r3 = r14.f()
            if (r3 == 0) goto L63
            float r3 = r6.f28350g
        L61:
            float r3 = r3 / r9
            goto L66
        L63:
            float r3 = r6.f28348e
            goto L61
        L66:
            int r3 = java.lang.Math.round(r3)
            float r3 = (float) r3
            r14.f28341k = r3
            boolean r3 = r14.f()
            if (r3 == 0) goto L77
            float r3 = r6.f28351h
        L75:
            float r3 = r3 / r9
            goto L7a
        L77:
            float r3 = r6.f28349f
            goto L75
        L7a:
            int r3 = java.lang.Math.round(r3)
            float r3 = (float) r3
            r14.l = r3
        L81:
            boolean r3 = r14.f()
            if (r3 == 0) goto Ld3
            java.lang.String r3 = r14.b()
            float r8 = r14.f28341k
            rf.u r10 = r14.f28334c
            boolean r11 = r10.f75123e
            if (r11 != 0) goto L96
            float r11 = r10.f75121c
            goto L9b
        L96:
            r10.a(r3)
            float r11 = r10.f75121c
        L9b:
            float r11 = r11 / r9
            Ze.b$a r12 = r6.f28345b
            java.lang.Integer r12 = r12.f28362W
            int r12 = r12.intValue()
            float r12 = (float) r12
            float r11 = r11 + r12
            float r8 = java.lang.Math.max(r8, r11)
            r14.f28341k = r8
            float r8 = r14.l
            boolean r11 = r10.f75123e
            if (r11 != 0) goto Lb5
            float r3 = r10.f75122d
            goto Lba
        Lb5:
            r10.a(r3)
            float r3 = r10.f75122d
        Lba:
            float r3 = r3 / r9
            Ze.b$a r9 = r6.f28345b
            java.lang.Integer r9 = r9.f28363X
            int r9 = r9.intValue()
            float r9 = (float) r9
            float r3 = r3 + r9
            float r3 = java.lang.Math.max(r8, r3)
            r14.l = r3
            float r8 = r14.f28341k
            float r3 = java.lang.Math.max(r8, r3)
            r14.f28341k = r3
        Ld3:
            Ze.b$a r3 = r6.f28345b
            java.lang.Integer r3 = r3.f28365Z
            int r3 = r3.intValue()
            boolean r8 = r14.f()
            Ze.b$a r9 = r6.f28345b
            r10 = 0
            if (r8 == 0) goto L112
            java.lang.Integer r3 = r9.f28369b0
            int r3 = r3.intValue()
            java.lang.Object r0 = r0.get()
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L112
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            r8 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r8
            r11 = 1050253722(0x3e99999a, float:0.3)
            float r0 = Xe.b.b(r10, r8, r11, r8, r0)
            java.lang.Integer r8 = r9.f28375e0
            int r8 = r8.intValue()
            int r8 = r3 - r8
            int r3 = Xe.b.c(r0, r3, r8)
        L112:
            int r0 = r6.f28354k
            if (r0 != 0) goto L11d
            float r8 = r14.l
            int r8 = java.lang.Math.round(r8)
            int r3 = r3 - r8
        L11d:
            java.lang.Integer r8 = r9.f28373d0
            int r8 = r8.intValue()
            int r8 = r8 + r3
            java.lang.Integer r3 = r9.f28360U
            int r3 = r3.intValue()
            r11 = 8388691(0x800053, float:1.175506E-38)
            if (r3 == r11) goto L13b
            r12 = 8388693(0x800055, float:1.1755063E-38)
            if (r3 == r12) goto L13b
            int r3 = r5.top
            int r3 = r3 + r8
            float r3 = (float) r3
            r14.f28338g = r3
            goto L141
        L13b:
            int r3 = r5.bottom
            int r3 = r3 - r8
            float r3 = (float) r3
            r14.f28338g = r3
        L141:
            boolean r3 = r14.f()
            if (r3 == 0) goto L14e
            java.lang.Integer r3 = r9.f28367a0
            int r3 = r3.intValue()
            goto L154
        L14e:
            java.lang.Integer r3 = r9.f28364Y
            int r3 = r3.intValue()
        L154:
            r8 = 1
            if (r0 != r8) goto L163
            boolean r0 = r14.f()
            if (r0 == 0) goto L160
            int r0 = r6.f28353j
            goto L162
        L160:
            int r0 = r6.f28352i
        L162:
            int r3 = r3 + r0
        L163:
            java.lang.Integer r0 = r9.f28371c0
            int r0 = r0.intValue()
            int r0 = r0 + r3
            java.lang.Integer r3 = r9.f28360U
            int r3 = r3.intValue()
            r6 = 8388659(0x800033, float:1.1755015E-38)
            if (r3 == r6) goto L193
            if (r3 == r11) goto L193
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r3 = r2.getLayoutDirection()
            if (r3 != 0) goto L188
            int r3 = r5.right
            float r3 = (float) r3
            float r5 = r14.f28341k
            float r3 = r3 + r5
            float r0 = (float) r0
            float r3 = r3 - r0
            goto L190
        L188:
            int r3 = r5.left
            float r3 = (float) r3
            float r5 = r14.f28341k
            float r3 = r3 - r5
            float r0 = (float) r0
            float r3 = r3 + r0
        L190:
            r14.f28337f = r3
            goto L1ae
        L193:
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r3 = r2.getLayoutDirection()
            if (r3 != 0) goto L1a4
            int r3 = r5.left
            float r3 = (float) r3
            float r5 = r14.f28341k
            float r3 = r3 - r5
            float r0 = (float) r0
            float r3 = r3 + r0
            goto L1ac
        L1a4:
            int r3 = r5.right
            float r3 = (float) r3
            float r5 = r14.f28341k
            float r3 = r3 + r5
            float r0 = (float) r0
            float r3 = r3 - r0
        L1ac:
            r14.f28337f = r3
        L1ae:
            java.lang.Boolean r0 = r9.f28377f0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L28e
            android.widget.FrameLayout r0 = r14.d()
            if (r0 != 0) goto L1d8
            android.view.ViewParent r0 = r2.getParent()
            boolean r0 = r0 instanceof android.view.View
            if (r0 != 0) goto L1c6
            goto L28e
        L1c6:
            float r0 = r2.getY()
            float r3 = r2.getX()
            android.view.ViewParent r2 = r2.getParent()
            android.view.View r2 = (android.view.View) r2
            r13 = r2
            r2 = r0
            r0 = r13
            goto L202
        L1d8:
            android.widget.FrameLayout r2 = r14.d()
            if (r2 == 0) goto L200
            int r2 = r2.getId()
            r3 = 2131363835(0x7f0a07fb, float:1.834749E38)
            if (r2 != r3) goto L200
            android.view.ViewParent r2 = r0.getParent()
            boolean r2 = r2 instanceof android.view.View
            if (r2 != 0) goto L1f1
            goto L28e
        L1f1:
            float r2 = r0.getY()
            float r3 = r0.getX()
            android.view.ViewParent r0 = r0.getParent()
            android.view.View r0 = (android.view.View) r0
            goto L202
        L200:
            r2 = r10
            r3 = r2
        L202:
            float r5 = r14.f28338g
            float r6 = r14.l
            float r5 = r5 - r6
            float r6 = r0.getY()
            float r6 = r6 + r5
            float r6 = r6 + r2
            float r5 = r14.f28337f
            float r8 = r14.f28341k
            float r5 = r5 - r8
            float r8 = r0.getX()
            float r8 = r8 + r5
            float r8 = r8 + r3
            android.view.ViewParent r5 = r0.getParent()
            boolean r5 = r5 instanceof android.view.View
            if (r5 == 0) goto L238
            android.view.ViewParent r5 = r0.getParent()
            android.view.View r5 = (android.view.View) r5
            float r9 = r14.f28338g
            float r11 = r14.l
            float r9 = r9 + r11
            int r5 = r5.getHeight()
            float r5 = (float) r5
            float r11 = r0.getY()
            float r5 = r5 - r11
            float r9 = r9 - r5
            float r9 = r9 + r2
            goto L239
        L238:
            r9 = r10
        L239:
            android.view.ViewParent r2 = r0.getParent()
            boolean r2 = r2 instanceof android.view.View
            if (r2 == 0) goto L259
            android.view.ViewParent r2 = r0.getParent()
            android.view.View r2 = (android.view.View) r2
            float r5 = r14.f28337f
            float r11 = r14.f28341k
            float r5 = r5 + r11
            int r2 = r2.getWidth()
            float r2 = (float) r2
            float r0 = r0.getX()
            float r2 = r2 - r0
            float r5 = r5 - r2
            float r5 = r5 + r3
            goto L25a
        L259:
            r5 = r10
        L25a:
            int r0 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r0 >= 0) goto L267
            float r0 = r14.f28338g
            float r2 = java.lang.Math.abs(r6)
            float r2 = r2 + r0
            r14.f28338g = r2
        L267:
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 >= 0) goto L274
            float r0 = r14.f28337f
            float r2 = java.lang.Math.abs(r8)
            float r2 = r2 + r0
            r14.f28337f = r2
        L274:
            int r0 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r0 <= 0) goto L281
            float r0 = r14.f28338g
            float r2 = java.lang.Math.abs(r9)
            float r0 = r0 - r2
            r14.f28338g = r0
        L281:
            int r0 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r0 <= 0) goto L28e
            float r0 = r14.f28337f
            float r2 = java.lang.Math.abs(r5)
            float r0 = r0 - r2
            r14.f28337f = r0
        L28e:
            float r0 = r14.f28337f
            float r2 = r14.f28338g
            float r3 = r14.f28341k
            float r5 = r14.l
            float r6 = r0 - r3
            int r6 = (int) r6
            float r8 = r2 - r5
            int r8 = (int) r8
            float r0 = r0 + r3
            int r0 = (int) r0
            float r2 = r2 + r5
            int r2 = (int) r2
            r4.set(r6, r8, r0, r2)
            float r0 = r14.f28340j
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            Bf.g r14 = r14.f28333b
            if (r2 == 0) goto L2bd
            Bf.g$b r2 = r14.f1316a
            Bf.j r2 = r2.f1329a
            Bf.j$a r2 = r2.g()
            r2.c(r0)
            Bf.j r0 = r2.a()
            r14.setShapeAppearanceModel(r0)
        L2bd:
            boolean r0 = r1.equals(r4)
            if (r0 != 0) goto L2c6
            r14.setBounds(r4)
        L2c6:
            return
    }

    @Override // android.graphics.drawable.Drawable, rf.u.b
    public final boolean onStateChange(int[] r1) {
            r0 = this;
            boolean r0 = super.onStateChange(r1)
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r3) {
            r2 = this;
            Ze.b r0 = r2.f28336e
            Ze.b$a r1 = r0.f28344a
            r1.f28380j = r3
            Ze.b$a r0 = r0.f28345b
            r0.f28380j = r3
            rf.u r3 = r2.f28334c
            android.text.TextPaint r3 = r3.f75119a
            int r0 = r2.getAlpha()
            r3.setAlpha(r0)
            r2.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r1) {
            r0 = this;
            return
    }
}
