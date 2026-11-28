package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"ViewConstructor"})
public final class z extends android.widget.LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.textfield.TextInputLayout f5497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p330q.A f5498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.CharSequence f5499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.material.internal.CheckableImageButton f5500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.content.res.ColorStateList f5501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.graphics.PorterDuff.Mode f5502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.widget.ImageView.ScaleType f5504h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.view.View.OnLongClickListener f5505j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5506k;

    public z(com.google.android.material.textfield.TextInputLayout r11, p330q.X r12) {
            r10 = this;
            android.content.Context r0 = r11.getContext()
            r10.<init>(r0)
            r10.f5497a = r11
            r11 = 8
            r10.setVisibility(r11)
            r0 = 0
            r10.setOrientation(r0)
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r2 = -2
            r3 = -1
            r4 = 8388611(0x800003, float:1.1754948E-38)
            r1.<init>(r2, r3, r4)
            r10.setLayoutParams(r1)
            android.content.Context r1 = r10.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r4 = 2131558910(0x7f0d01fe, float:1.874315E38)
            android.view.View r1 = r1.inflate(r4, r10, r0)
            com.google.android.material.internal.CheckableImageButton r1 = (com.google.android.material.internal.CheckableImageButton) r1
            r10.f5500d = r1
            q.A r4 = new q.A
            android.content.Context r5 = r10.getContext()
            r4.<init>(r5)
            r10.f5498b = r4
            android.content.Context r5 = r10.getContext()
            boolean r5 = p480xf.c.e(r5)
            if (r5 == 0) goto L50
            android.view.ViewGroup$LayoutParams r5 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            r5.setMarginEnd(r0)
        L50:
            android.view.View$OnLongClickListener r5 = r10.f5505j
            r6 = 0
            r1.setOnClickListener(r6)
            Gf.s.d(r1, r5)
            r10.f5505j = r6
            r1.setOnLongClickListener(r6)
            Gf.s.d(r1, r6)
            android.content.res.TypedArray r5 = r12.f68786b
            r7 = 69
            boolean r8 = r5.hasValue(r7)
            if (r8 == 0) goto L75
            android.content.Context r8 = r10.getContext()
            android.content.res.ColorStateList r7 = p480xf.c.b(r8, r12, r7)
            r10.f5501e = r7
        L75:
            r7 = 70
            boolean r8 = r5.hasValue(r7)
            if (r8 == 0) goto L87
            int r7 = r5.getInt(r7, r3)
            android.graphics.PorterDuff$Mode r7 = p365rf.A.e(r7, r6)
            r10.f5502f = r7
        L87:
            r7 = 66
            boolean r8 = r5.hasValue(r7)
            r9 = 1
            if (r8 == 0) goto Lb5
            android.graphics.drawable.Drawable r7 = r12.b(r7)
            r10.b(r7)
            r7 = 65
            boolean r8 = r5.hasValue(r7)
            if (r8 == 0) goto Lac
            java.lang.CharSequence r7 = r5.getText(r7)
            java.lang.CharSequence r8 = r1.getContentDescription()
            if (r8 == r7) goto Lac
            r1.setContentDescription(r7)
        Lac:
            r7 = 64
            boolean r7 = r5.getBoolean(r7, r9)
            r1.setCheckable(r7)
        Lb5:
            android.content.res.Resources r7 = r10.getResources()
            r8 = 2131166359(0x7f070497, float:1.7946961E38)
            int r7 = r7.getDimensionPixelSize(r8)
            r8 = 67
            int r7 = r5.getDimensionPixelSize(r8, r7)
            if (r7 < 0) goto L134
            int r8 = r10.f5503g
            if (r7 == r8) goto Ld4
            r10.f5503g = r7
            r1.setMinimumWidth(r7)
            r1.setMinimumHeight(r7)
        Ld4:
            r7 = 68
            boolean r8 = r5.hasValue(r7)
            if (r8 == 0) goto Le9
            int r3 = r5.getInt(r7, r3)
            android.widget.ImageView$ScaleType r3 = Gf.s.b(r3)
            r10.f5504h = r3
            r1.setScaleType(r3)
        Le9:
            r4.setVisibility(r11)
            r11 = 2131364559(0x7f0a0acf, float:1.8348958E38)
            r4.setId(r11)
            android.widget.LinearLayout$LayoutParams r11 = new android.widget.LinearLayout$LayoutParams
            r11.<init>(r2, r2)
            r4.setLayoutParams(r11)
            java.util.WeakHashMap<android.view.View, x2.Q> r11 = p468x2.E.f82782a
            r4.setAccessibilityLiveRegion(r9)
            r11 = 60
            int r11 = r5.getResourceId(r11, r0)
            r4.setTextAppearance(r11)
            r11 = 61
            boolean r0 = r5.hasValue(r11)
            if (r0 == 0) goto L117
            android.content.res.ColorStateList r11 = r12.a(r11)
            r4.setTextColor(r11)
        L117:
            r11 = 59
            java.lang.CharSequence r11 = r5.getText(r11)
            boolean r12 = android.text.TextUtils.isEmpty(r11)
            if (r12 == 0) goto L124
            goto L125
        L124:
            r6 = r11
        L125:
            r10.f5499c = r6
            r4.setText(r11)
            r10.e()
            r10.addView(r1)
            r10.addView(r4)
            return
        L134:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "startIconSize cannot be less than 0"
            r10.<init>(r11)
            throw r10
    }

    public final int a() {
            r2 = this;
            com.google.android.material.internal.CheckableImageButton r0 = r2.f5500d
            int r1 = r0.getVisibility()
            if (r1 != 0) goto L18
            int r1 = r0.getMeasuredWidth()
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r0 = r0.getMarginEnd()
            int r0 = r0 + r1
            goto L19
        L18:
            r0 = 0
        L19:
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = r2.getPaddingStart()
            q.A r2 = r2.f5498b
            int r2 = r2.getPaddingStart()
            int r2 = r2 + r1
            int r2 = r2 + r0
            return r2
    }

    public final void b(android.graphics.drawable.Drawable r4) {
            r3 = this;
            com.google.android.material.internal.CheckableImageButton r0 = r3.f5500d
            r0.setImageDrawable(r4)
            if (r4 == 0) goto L1a
            android.content.res.ColorStateList r4 = r3.f5501e
            android.graphics.PorterDuff$Mode r1 = r3.f5502f
            com.google.android.material.textfield.TextInputLayout r2 = r3.f5497a
            Gf.s.a(r2, r0, r4, r1)
            r4 = 1
            r3.c(r4)
            android.content.res.ColorStateList r3 = r3.f5501e
            Gf.s.c(r2, r0, r3)
            return
        L1a:
            r4 = 0
            r3.c(r4)
            android.view.View$OnLongClickListener r4 = r3.f5505j
            r1 = 0
            r0.setOnClickListener(r1)
            Gf.s.d(r0, r4)
            r3.f5505j = r1
            r0.setOnLongClickListener(r1)
            Gf.s.d(r0, r1)
            java.lang.CharSequence r3 = r0.getContentDescription()
            if (r3 == 0) goto L38
            r0.setContentDescription(r1)
        L38:
            return
    }

    public final void c(boolean r4) {
            r3 = this;
            com.google.android.material.internal.CheckableImageButton r0 = r3.f5500d
            int r1 = r0.getVisibility()
            r2 = 0
            if (r1 != 0) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = r2
        Lc:
            if (r1 == r4) goto L1c
            if (r4 == 0) goto L11
            goto L13
        L11:
            r2 = 8
        L13:
            r0.setVisibility(r2)
            r3.d()
            r3.e()
        L1c:
            return
    }

    public final void d() {
            r5 = this;
            com.google.android.material.textfield.TextInputLayout r0 = r5.f5497a
            android.widget.EditText r0 = r0.f55236d
            if (r0 != 0) goto L7
            return
        L7:
            com.google.android.material.internal.CheckableImageButton r1 = r5.f5500d
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L11
            r1 = 0
            goto L17
        L11:
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = r0.getPaddingStart()
        L17:
            int r2 = r0.getCompoundPaddingTop()
            android.content.Context r3 = r5.getContext()
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131166183(0x7f0703e7, float:1.7946604E38)
            int r3 = r3.getDimensionPixelSize(r4)
            int r0 = r0.getCompoundPaddingBottom()
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            q.A r5 = r5.f5498b
            r5.setPaddingRelative(r1, r2, r3, r0)
            return
    }

    public final void e() {
            r4 = this;
            java.lang.CharSequence r0 = r4.f5499c
            r1 = 8
            r2 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r4.f5506k
            if (r0 != 0) goto Ld
            r0 = r2
            goto Le
        Ld:
            r0 = r1
        Le:
            com.google.android.material.internal.CheckableImageButton r3 = r4.f5500d
            int r3 = r3.getVisibility()
            if (r3 == 0) goto L18
            if (r0 != 0) goto L19
        L18:
            r1 = r2
        L19:
            r4.setVisibility(r1)
            q.A r1 = r4.f5498b
            r1.setVisibility(r0)
            com.google.android.material.textfield.TextInputLayout r4 = r4.f5497a
            r4.q()
            return
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            super.onMeasure(r1, r2)
            r0.d()
            return
    }
}
