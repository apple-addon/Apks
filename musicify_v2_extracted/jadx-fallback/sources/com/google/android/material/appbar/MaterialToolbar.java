package com.google.android.material.appbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialToolbar extends androidx.appcompat.widget.Toolbar {

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final android.widget.ImageView.ScaleType[] f54294E0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f54295A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f54296B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public android.widget.ImageView.ScaleType f54297C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public java.lang.Boolean f54298D0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public java.lang.Integer f54299z0;

    static {
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.MATRIX
            android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_XY
            android.widget.ImageView$ScaleType r2 = android.widget.ImageView.ScaleType.FIT_START
            android.widget.ImageView$ScaleType r3 = android.widget.ImageView.ScaleType.FIT_CENTER
            android.widget.ImageView$ScaleType r4 = android.widget.ImageView.ScaleType.FIT_END
            android.widget.ImageView$ScaleType r5 = android.widget.ImageView.ScaleType.CENTER
            android.widget.ImageView$ScaleType r6 = android.widget.ImageView.ScaleType.CENTER_CROP
            android.widget.ImageView$ScaleType r7 = android.widget.ImageView.ScaleType.CENTER_INSIDE
            android.widget.ImageView$ScaleType[] r0 = new android.widget.ImageView.ScaleType[]{r0, r1, r2, r3, r4, r5, r6, r7}
            com.google.android.material.appbar.MaterialToolbar.f54294E0 = r0
            return
    }

    public MaterialToolbar(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public MaterialToolbar(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130970105(0x7f0405f9, float:1.754891E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public MaterialToolbar(android.content.Context r7, android.util.AttributeSet r8, int r9) {
            r6 = this;
            r0 = 2132084221(0x7f1505fd, float:1.9808606E38)
            android.content.Context r7 = If.a.a(r7, r8, r9, r0)
            r6.<init>(r7, r8, r9)
            android.content.Context r0 = r6.getContext()
            int[] r2 = We.a.f25013I
            r7 = 0
            int[] r5 = new int[r7]
            r4 = 2132084221(0x7f1505fd, float:1.9808606E38)
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = p365rf.x.d(r0, r1, r2, r3, r4, r5)
            r9 = 2
            boolean r1 = r8.hasValue(r9)
            r2 = -1
            if (r1 == 0) goto L2b
            int r9 = r8.getColor(r9, r2)
            r6.setNavigationIconTint(r9)
        L2b:
            r9 = 4
            boolean r9 = r8.getBoolean(r9, r7)
            r6.f54295A0 = r9
            r9 = 3
            boolean r9 = r8.getBoolean(r9, r7)
            r6.f54296B0 = r9
            r9 = 1
            int r9 = r8.getInt(r9, r2)
            if (r9 < 0) goto L49
            android.widget.ImageView$ScaleType[] r1 = com.google.android.material.appbar.MaterialToolbar.f54294E0
            int r2 = r1.length
            if (r9 >= r2) goto L49
            r9 = r1[r9]
            r6.f54297C0 = r9
        L49:
            boolean r9 = r8.hasValue(r7)
            if (r9 == 0) goto L59
            boolean r9 = r8.getBoolean(r7, r7)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r6.f54298D0 = r9
        L59:
            r8.recycle()
            android.graphics.drawable.Drawable r8 = r6.getBackground()
            if (r8 != 0) goto L67
            android.content.res.ColorStateList r7 = android.content.res.ColorStateList.valueOf(r7)
            goto L6b
        L67:
            android.content.res.ColorStateList r7 = p284nf.a.a(r8)
        L6b:
            if (r7 == 0) goto L84
            Bf.g r8 = new Bf.g
            r8.<init>()
            r8.m(r7)
            r8.k(r0)
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            float r7 = x2.E.d.d(r6)
            r8.l(r7)
            r6.setBackground(r8)
        L84:
            return
    }

    public android.widget.ImageView.ScaleType getLogoScaleType() {
            r0 = this;
            android.widget.ImageView$ScaleType r0 = r0.f54297C0
            return r0
    }

    public java.lang.Integer getNavigationIconTint() {
            r0 = this;
            java.lang.Integer r0 = r0.f54299z0
            return r0
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void m(int r4) {
            r3 = this;
            android.view.Menu r0 = r3.getMenu()
            boolean r1 = r0 instanceof androidx.appcompat.view.menu.f
            if (r1 == 0) goto Le
            r2 = r0
            androidx.appcompat.view.menu.f r2 = (androidx.appcompat.view.menu.f) r2
            r2.y()
        Le:
            super.m(r4)
            if (r1 == 0) goto L18
            androidx.appcompat.view.menu.f r0 = (androidx.appcompat.view.menu.f) r0
            r0.x()
        L18:
            return
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r0 = this;
            super.onAttachedToWindow()
            N5.b0.l(r0)
            return
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r7, int r8, int r9, int r10, int r11) {
            r6 = this;
            super.onLayout(r7, r8, r9, r10, r11)
            boolean r7 = r6.f54295A0
            r8 = 0
            r9 = 0
            if (r7 != 0) goto Lf
            boolean r7 = r6.f54296B0
            if (r7 != 0) goto Lf
            goto Laa
        Lf:
            java.lang.CharSequence r7 = r6.getTitle()
            java.util.ArrayList r7 = p365rf.y.c(r6, r7)
            boolean r10 = r7.isEmpty()
            rf.y$a r11 = p365rf.y.f75130a
            if (r10 == 0) goto L21
            r7 = r9
            goto L27
        L21:
            java.lang.Object r7 = java.util.Collections.min(r7, r11)
            android.widget.TextView r7 = (android.widget.TextView) r7
        L27:
            java.lang.CharSequence r10 = r6.getSubtitle()
            java.util.ArrayList r10 = p365rf.y.c(r6, r10)
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto L37
            r10 = r9
            goto L3d
        L37:
            java.lang.Object r10 = java.util.Collections.max(r10, r11)
            android.widget.TextView r10 = (android.widget.TextView) r10
        L3d:
            if (r7 != 0) goto L42
            if (r10 != 0) goto L42
            goto Laa
        L42:
            int r11 = r6.getMeasuredWidth()
            int r0 = r11 / 2
            int r1 = r6.getPaddingLeft()
            int r2 = r6.getPaddingRight()
            int r11 = r11 - r2
            r2 = r8
        L52:
            int r3 = r6.getChildCount()
            if (r2 >= r3) goto L8b
            android.view.View r3 = r6.getChildAt(r2)
            int r4 = r3.getVisibility()
            r5 = 8
            if (r4 == r5) goto L88
            if (r3 == r7) goto L88
            if (r3 == r10) goto L88
            int r4 = r3.getRight()
            if (r4 >= r0) goto L78
            int r4 = r3.getRight()
            if (r4 <= r1) goto L78
            int r1 = r3.getRight()
        L78:
            int r4 = r3.getLeft()
            if (r4 <= r0) goto L88
            int r4 = r3.getLeft()
            if (r4 >= r11) goto L88
            int r11 = r3.getLeft()
        L88:
            int r2 = r2 + 1
            goto L52
        L8b:
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r0.<init>(r1, r11)
            boolean r11 = r6.f54295A0
            if (r11 == 0) goto La1
            if (r7 == 0) goto La1
            r6.x(r7, r0)
        La1:
            boolean r7 = r6.f54296B0
            if (r7 == 0) goto Laa
            if (r10 == 0) goto Laa
            r6.x(r10, r0)
        Laa:
            android.graphics.drawable.Drawable r7 = r6.getLogo()
            if (r7 != 0) goto Lb1
            goto Le0
        Lb1:
            int r10 = r6.getChildCount()
            if (r8 >= r10) goto Le0
            android.view.View r10 = r6.getChildAt(r8)
            boolean r11 = r10 instanceof android.widget.ImageView
            if (r11 == 0) goto Ldd
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            android.graphics.drawable.Drawable r11 = r10.getDrawable()
            if (r11 == 0) goto Ldd
            android.graphics.drawable.Drawable$ConstantState r0 = r11.getConstantState()
            if (r0 == 0) goto Ldd
            android.graphics.drawable.Drawable$ConstantState r11 = r11.getConstantState()
            android.graphics.drawable.Drawable$ConstantState r0 = r7.getConstantState()
            boolean r11 = r11.equals(r0)
            if (r11 == 0) goto Ldd
            r9 = r10
            goto Le0
        Ldd:
            int r8 = r8 + 1
            goto Lb1
        Le0:
            if (r9 == 0) goto Lf4
            java.lang.Boolean r7 = r6.f54298D0
            if (r7 == 0) goto Led
            boolean r7 = r7.booleanValue()
            r9.setAdjustViewBounds(r7)
        Led:
            android.widget.ImageView$ScaleType r6 = r6.f54297C0
            if (r6 == 0) goto Lf4
            r9.setScaleType(r6)
        Lf4:
            return
    }

    @Override // android.view.View
    public void setElevation(float r1) {
            r0 = this;
            super.setElevation(r1)
            N5.b0.j(r0, r1)
            return
    }

    public void setLogoAdjustViewBounds(boolean r2) {
            r1 = this;
            java.lang.Boolean r0 = r1.f54298D0
            if (r0 == 0) goto Lc
            boolean r0 = r0.booleanValue()
            if (r0 == r2) goto Lb
            goto Lc
        Lb:
            return
        Lc:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.f54298D0 = r2
            r1.requestLayout()
            return
    }

    public void setLogoScaleType(android.widget.ImageView.ScaleType r2) {
            r1 = this;
            android.widget.ImageView$ScaleType r0 = r1.f54297C0
            if (r0 == r2) goto L9
            r1.f54297C0 = r2
            r1.requestLayout()
        L9:
            return
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(android.graphics.drawable.Drawable r2) {
            r1 = this;
            if (r2 == 0) goto L13
            java.lang.Integer r0 = r1.f54299z0
            if (r0 == 0) goto L13
            android.graphics.drawable.Drawable r2 = r2.mutate()
            java.lang.Integer r0 = r1.f54299z0
            int r0 = r0.intValue()
            r2.setTint(r0)
        L13:
            super.setNavigationIcon(r2)
            return
    }

    public void setNavigationIconTint(int r1) {
            r0 = this;
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.f54299z0 = r1
            android.graphics.drawable.Drawable r1 = r0.getNavigationIcon()
            if (r1 == 0) goto Lf
            r0.setNavigationIcon(r1)
        Lf:
            return
    }

    public void setSubtitleCentered(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54296B0
            if (r0 == r2) goto L9
            r1.f54296B0 = r2
            r1.requestLayout()
        L9:
            return
    }

    public void setTitleCentered(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54295A0
            if (r0 == r2) goto L9
            r1.f54295A0 = r2
            r1.requestLayout()
        L9:
            return
    }

    public final void x(android.widget.TextView r4, android.util.Pair r5) {
            r3 = this;
            int r3 = r3.getMeasuredWidth()
            int r0 = r4.getMeasuredWidth()
            int r3 = r3 / 2
            int r1 = r0 / 2
            int r3 = r3 - r1
            int r0 = r0 + r3
            java.lang.Object r1 = r5.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = r1 - r3
            r2 = 0
            int r1 = java.lang.Math.max(r1, r2)
            java.lang.Object r5 = r5.second
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            int r5 = r0 - r5
            int r5 = java.lang.Math.max(r5, r2)
            int r5 = java.lang.Math.max(r1, r5)
            if (r5 <= 0) goto L41
            int r3 = r3 + r5
            int r0 = r0 - r5
            int r5 = r0 - r3
            r1 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r1)
            int r1 = r4.getMeasuredHeightAndState()
            r4.measure(r5, r1)
        L41:
            int r5 = r4.getTop()
            int r1 = r4.getBottom()
            r4.layout(r3, r5, r0, r1)
            return
    }
}
