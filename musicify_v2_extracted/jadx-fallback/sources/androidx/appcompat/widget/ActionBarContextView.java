package androidx.appcompat.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends p330q.AbstractC5722a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public android.widget.LinearLayout f29526H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.widget.TextView f29527L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.widget.TextView f29528M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f29529Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f29530T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f29531U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f29532V;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.CharSequence f29533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.CharSequence f29534k;
    public android.view.View l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.view.View f29535x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.view.View f29536y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p289o.b f29537a;

        public a(p289o.b r1) {
                r0 = this;
                r0.<init>()
                r0.f29537a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                o.b r0 = r0.f29537a
                r0.c()
                return
        }
    }

    public ActionBarContextView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public ActionBarContextView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130968609(0x7f040021, float:1.7545876E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public ActionBarContextView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            int[] r0 = p191j.a.f59947d
            r1 = 0
            android.content.res.TypedArray r4 = r3.obtainStyledAttributes(r4, r0, r5, r1)
            boolean r5 = r4.hasValue(r1)
            if (r5 == 0) goto L1b
            int r5 = r4.getResourceId(r1, r1)
            if (r5 == 0) goto L1b
            android.graphics.drawable.Drawable r3 = Bj.a.f(r3, r5)
            goto L1f
        L1b:
            android.graphics.drawable.Drawable r3 = r4.getDrawable(r1)
        L1f:
            r2.setBackground(r3)
            r3 = 5
            int r3 = r4.getResourceId(r3, r1)
            r2.f29529Q = r3
            r3 = 4
            int r3 = r4.getResourceId(r3, r1)
            r2.f29530T = r3
            r3 = 3
            int r3 = r4.getLayoutDimension(r3, r1)
            r2.f68794e = r3
            r3 = 2
            r5 = 2131558405(0x7f0d0005, float:1.8742125E38)
            int r3 = r4.getResourceId(r3, r5)
            r2.f29532V = r3
            r4.recycle()
            return
    }

    public final void f(p289o.b r7) {
            r6 = this;
            android.view.View r0 = r6.l
            r1 = 0
            if (r0 != 0) goto L19
            android.content.Context r0 = r6.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r2 = r6.f29532V
            android.view.View r0 = r0.inflate(r2, r6, r1)
            r6.l = r0
            r6.addView(r0)
            goto L24
        L19:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L24
            android.view.View r0 = r6.l
            r6.addView(r0)
        L24:
            android.view.View r0 = r6.l
            r2 = 2131361913(0x7f0a0079, float:1.8343592E38)
            android.view.View r0 = r0.findViewById(r2)
            r6.f29535x = r0
            androidx.appcompat.widget.ActionBarContextView$a r2 = new androidx.appcompat.widget.ActionBarContextView$a
            r2.<init>(r7)
            r0.setOnClickListener(r2)
            androidx.appcompat.view.menu.f r7 = r7.e()
            androidx.appcompat.widget.a r0 = r6.f68793d
            if (r0 == 0) goto L51
            r0.b()
            androidx.appcompat.widget.a$a r0 = r0.f29797W
            if (r0 == 0) goto L51
            boolean r2 = r0.b()
            if (r2 == 0) goto L51
            p.d r0 = r0.f29490i
            r0.dismiss()
        L51:
            androidx.appcompat.widget.a r0 = new androidx.appcompat.widget.a
            android.content.Context r2 = r6.getContext()
            r0.<init>(r2)
            r6.f68793d = r0
            r2 = 1
            r0.f29804y = r2
            r0.f29790H = r2
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r3 = -2
            r4 = -1
            r0.<init>(r3, r4)
            androidx.appcompat.widget.a r3 = r6.f68793d
            android.content.Context r4 = r6.f68791b
            r7.b(r3, r4)
            androidx.appcompat.widget.a r7 = r6.f68793d
            androidx.appcompat.view.menu.k r3 = r7.f29378h
            if (r3 != 0) goto L89
            android.view.LayoutInflater r4 = r7.f29374d
            int r5 = r7.f29376f
            android.view.View r1 = r4.inflate(r5, r6, r1)
            androidx.appcompat.view.menu.k r1 = (androidx.appcompat.view.menu.k) r1
            r7.f29378h = r1
            androidx.appcompat.view.menu.f r4 = r7.f29373c
            r1.a(r4)
            r7.j(r2)
        L89:
            androidx.appcompat.view.menu.k r1 = r7.f29378h
            if (r3 == r1) goto L93
            r2 = r1
            androidx.appcompat.widget.ActionMenuView r2 = (androidx.appcompat.widget.ActionMenuView) r2
            r2.setPresenter(r7)
        L93:
            androidx.appcompat.widget.ActionMenuView r1 = (androidx.appcompat.widget.ActionMenuView) r1
            r6.f68792c = r1
            r7 = 0
            r1.setBackground(r7)
            androidx.appcompat.widget.ActionMenuView r7 = r6.f68792c
            r6.addView(r7, r0)
            return
    }

    public final void g() {
            r6 = this;
            android.widget.LinearLayout r0 = r6.f29526H
            if (r0 != 0) goto L51
            android.content.Context r0 = r6.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1 = 2131558400(0x7f0d0000, float:1.8742115E38)
            r0.inflate(r1, r6)
            int r0 = r6.getChildCount()
            int r0 = r0 + (-1)
            android.view.View r0 = r6.getChildAt(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r6.f29526H = r0
            r1 = 2131361888(0x7f0a0060, float:1.8343541E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r6.f29527L = r0
            android.widget.LinearLayout r0 = r6.f29526H
            r1 = 2131361887(0x7f0a005f, float:1.834354E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r6.f29528M = r0
            int r0 = r6.f29529Q
            if (r0 == 0) goto L44
            android.widget.TextView r1 = r6.f29527L
            android.content.Context r2 = r6.getContext()
            r1.setTextAppearance(r2, r0)
        L44:
            int r0 = r6.f29530T
            if (r0 == 0) goto L51
            android.widget.TextView r1 = r6.f29528M
            android.content.Context r2 = r6.getContext()
            r1.setTextAppearance(r2, r0)
        L51:
            android.widget.TextView r0 = r6.f29527L
            java.lang.CharSequence r1 = r6.f29533j
            r0.setText(r1)
            android.widget.TextView r0 = r6.f29528M
            java.lang.CharSequence r1 = r6.f29534k
            r0.setText(r1)
            java.lang.CharSequence r0 = r6.f29533j
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.CharSequence r1 = r6.f29534k
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            android.widget.TextView r2 = r6.f29528M
            r3 = 8
            r4 = 0
            if (r1 != 0) goto L74
            r5 = r4
            goto L75
        L74:
            r5 = r3
        L75:
            r2.setVisibility(r5)
            android.widget.LinearLayout r2 = r6.f29526H
            if (r0 == 0) goto L7e
            if (r1 != 0) goto L7f
        L7e:
            r3 = r4
        L7f:
            r2.setVisibility(r3)
            android.widget.LinearLayout r0 = r6.f29526H
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L8f
            android.widget.LinearLayout r0 = r6.f29526H
            r6.addView(r0)
        L8f:
            return
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r2 = this;
            android.view.ViewGroup$MarginLayoutParams r2 = new android.view.ViewGroup$MarginLayoutParams
            r0 = -1
            r1 = -2
            r2.<init>(r0, r1)
            return r2
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r2) {
            r1 = this;
            android.view.ViewGroup$MarginLayoutParams r0 = new android.view.ViewGroup$MarginLayoutParams
            android.content.Context r1 = r1.getContext()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p330q.AbstractC5722a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
            r0 = this;
            int r0 = super.getAnimatedVisibility()
            return r0
    }

    @Override // p330q.AbstractC5722a
    public /* bridge */ /* synthetic */ int getContentHeight() {
            r0 = this;
            int r0 = super.getContentHeight()
            return r0
    }

    public java.lang.CharSequence getSubtitle() {
            r0 = this;
            java.lang.CharSequence r0 = r0.f29534k
            return r0
    }

    public java.lang.CharSequence getTitle() {
            r0 = this;
            java.lang.CharSequence r0 = r0.f29533j
            return r0
    }

    public final void h() {
            r1 = this;
            r1.removeAllViews()
            r0 = 0
            r1.f29536y = r0
            r1.f68792c = r0
            r1.f68793d = r0
            android.view.View r1 = r1.f29535x
            if (r1 == 0) goto L11
            r1.setOnClickListener(r0)
        L11:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            androidx.appcompat.widget.a r0 = r1.f68793d
            if (r0 == 0) goto L1b
            r0.b()
            androidx.appcompat.widget.a r1 = r1.f68793d
            androidx.appcompat.widget.a$a r1 = r1.f29797W
            if (r1 == 0) goto L1b
            boolean r0 = r1.b()
            if (r0 == 0) goto L1b
            p.d r1 = r1.f29490i
            r1.dismiss()
        L1b:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
            r5 = this;
            int r6 = r5.getLayoutDirection()
            r0 = 1
            if (r6 != r0) goto L9
            r6 = r0
            goto La
        L9:
            r6 = 0
        La:
            if (r6 == 0) goto L14
            int r1 = r9 - r7
            int r2 = r5.getPaddingRight()
            int r1 = r1 - r2
            goto L18
        L14:
            int r1 = r5.getPaddingLeft()
        L18:
            int r2 = r5.getPaddingTop()
            int r10 = r10 - r8
            int r8 = r5.getPaddingTop()
            int r10 = r10 - r8
            int r8 = r5.getPaddingBottom()
            int r10 = r10 - r8
            android.view.View r8 = r5.l
            r3 = 8
            if (r8 == 0) goto L5c
            int r8 = r8.getVisibility()
            if (r8 == r3) goto L5c
            android.view.View r8 = r5.l
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            if (r6 == 0) goto L40
            int r4 = r8.rightMargin
            goto L42
        L40:
            int r4 = r8.leftMargin
        L42:
            if (r6 == 0) goto L47
            int r8 = r8.leftMargin
            goto L49
        L47:
            int r8 = r8.rightMargin
        L49:
            if (r6 == 0) goto L4d
            int r1 = r1 - r4
            goto L4e
        L4d:
            int r1 = r1 + r4
        L4e:
            android.view.View r4 = r5.l
            int r4 = p330q.AbstractC5722a.d(r1, r2, r10, r4, r6)
            int r4 = r4 + r1
            if (r6 == 0) goto L5a
            int r4 = r4 - r8
        L58:
            r1 = r4
            goto L5c
        L5a:
            int r4 = r4 + r8
            goto L58
        L5c:
            android.widget.LinearLayout r8 = r5.f29526H
            if (r8 == 0) goto L71
            android.view.View r4 = r5.f29536y
            if (r4 != 0) goto L71
            int r8 = r8.getVisibility()
            if (r8 == r3) goto L71
            android.widget.LinearLayout r8 = r5.f29526H
            int r8 = p330q.AbstractC5722a.d(r1, r2, r10, r8, r6)
            int r1 = r1 + r8
        L71:
            android.view.View r8 = r5.f29536y
            if (r8 == 0) goto L78
            p330q.AbstractC5722a.d(r1, r2, r10, r8, r6)
        L78:
            if (r6 == 0) goto L7f
            int r7 = r5.getPaddingLeft()
            goto L86
        L7f:
            int r9 = r9 - r7
            int r7 = r5.getPaddingRight()
            int r7 = r9 - r7
        L86:
            androidx.appcompat.widget.ActionMenuView r5 = r5.f68792c
            if (r5 == 0) goto L8e
            r6 = r6 ^ r0
            p330q.AbstractC5722a.d(r7, r2, r10, r5, r6)
        L8e:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r11, int r12) {
            r10 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r11)
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 != r1) goto Lf6
            int r0 = android.view.View.MeasureSpec.getMode(r12)
            if (r0 == 0) goto Le2
            int r11 = android.view.View.MeasureSpec.getSize(r11)
            int r0 = r10.f68794e
            if (r0 <= 0) goto L17
            goto L1b
        L17:
            int r0 = android.view.View.MeasureSpec.getSize(r12)
        L1b:
            int r12 = r10.getPaddingTop()
            int r2 = r10.getPaddingBottom()
            int r2 = r2 + r12
            int r12 = r10.getPaddingLeft()
            int r12 = r11 - r12
            int r3 = r10.getPaddingRight()
            int r12 = r12 - r3
            int r3 = r0 - r2
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r4)
            android.view.View r6 = r10.l
            if (r6 == 0) goto L4d
            int r12 = p330q.AbstractC5722a.c(r6, r12, r5)
            android.view.View r6 = r10.l
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
            int r7 = r6.leftMargin
            int r6 = r6.rightMargin
            int r7 = r7 + r6
            int r12 = r12 - r7
        L4d:
            androidx.appcompat.widget.ActionMenuView r6 = r10.f68792c
            if (r6 == 0) goto L5d
            android.view.ViewParent r6 = r6.getParent()
            if (r6 != r10) goto L5d
            androidx.appcompat.widget.ActionMenuView r6 = r10.f68792c
            int r12 = p330q.AbstractC5722a.c(r6, r12, r5)
        L5d:
            android.widget.LinearLayout r6 = r10.f29526H
            r7 = 0
            if (r6 == 0) goto L91
            android.view.View r8 = r10.f29536y
            if (r8 != 0) goto L91
            boolean r8 = r10.f29531U
            if (r8 == 0) goto L8d
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r7)
            android.widget.LinearLayout r8 = r10.f29526H
            r8.measure(r6, r5)
            android.widget.LinearLayout r5 = r10.f29526H
            int r5 = r5.getMeasuredWidth()
            if (r5 > r12) goto L7d
            r6 = 1
            goto L7e
        L7d:
            r6 = r7
        L7e:
            if (r6 == 0) goto L81
            int r12 = r12 - r5
        L81:
            android.widget.LinearLayout r5 = r10.f29526H
            if (r6 == 0) goto L87
            r6 = r7
            goto L89
        L87:
            r6 = 8
        L89:
            r5.setVisibility(r6)
            goto L91
        L8d:
            int r12 = p330q.AbstractC5722a.c(r6, r12, r5)
        L91:
            android.view.View r5 = r10.f29536y
            if (r5 == 0) goto Lc0
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            int r6 = r5.width
            r8 = -2
            if (r6 == r8) goto La0
            r9 = r1
            goto La1
        La0:
            r9 = r4
        La1:
            if (r6 < 0) goto La7
            int r12 = java.lang.Math.min(r6, r12)
        La7:
            int r5 = r5.height
            if (r5 == r8) goto Lac
            goto Lad
        Lac:
            r1 = r4
        Lad:
            if (r5 < 0) goto Lb3
            int r3 = java.lang.Math.min(r5, r3)
        Lb3:
            android.view.View r4 = r10.f29536y
            int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r12, r9)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r1)
            r4.measure(r12, r1)
        Lc0:
            int r12 = r10.f68794e
            if (r12 > 0) goto Lde
            int r12 = r10.getChildCount()
            r0 = r7
        Lc9:
            if (r7 >= r12) goto Lda
            android.view.View r1 = r10.getChildAt(r7)
            int r1 = r1.getMeasuredHeight()
            int r1 = r1 + r2
            if (r1 <= r0) goto Ld7
            r0 = r1
        Ld7:
            int r7 = r7 + 1
            goto Lc9
        Lda:
            r10.setMeasuredDimension(r11, r0)
            return
        Lde:
            r10.setMeasuredDimension(r11, r0)
            return
        Le2:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.Class r10 = r10.getClass()
            java.lang.String r10 = r10.getSimpleName()
            java.lang.String r12 = " can only be used with android:layout_height=\"wrap_content\""
            java.lang.String r10 = r10.concat(r12)
            r11.<init>(r10)
            throw r11
        Lf6:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.Class r10 = r10.getClass()
            java.lang.String r10 = r10.getSimpleName()
            java.lang.String r12 = " can only be used with android:layout_width=\"match_parent\" (or fill_parent)"
            java.lang.String r10 = r10.concat(r12)
            r11.<init>(r10)
            throw r11
    }

    @Override // p330q.AbstractC5722a
    public void setContentHeight(int r1) {
            r0 = this;
            r0.f68794e = r1
            return
    }

    public void setCustomView(android.view.View r2) {
            r1 = this;
            android.view.View r0 = r1.f29536y
            if (r0 == 0) goto L7
            r1.removeView(r0)
        L7:
            r1.f29536y = r2
            if (r2 == 0) goto L15
            android.widget.LinearLayout r0 = r1.f29526H
            if (r0 == 0) goto L15
            r1.removeView(r0)
            r0 = 0
            r1.f29526H = r0
        L15:
            if (r2 == 0) goto L1a
            r1.addView(r2)
        L1a:
            r1.requestLayout()
            return
    }

    public void setSubtitle(java.lang.CharSequence r1) {
            r0 = this;
            r0.f29534k = r1
            r0.g()
            return
    }

    public void setTitle(java.lang.CharSequence r1) {
            r0 = this;
            r0.f29533j = r1
            r0.g()
            p468x2.E.l(r0, r1)
            return
    }

    public void setTitleOptional(boolean r2) {
            r1 = this;
            boolean r0 = r1.f29531U
            if (r2 == r0) goto L7
            r1.requestLayout()
        L7:
            r1.f29531U = r2
            return
    }

    @Override // p330q.AbstractC5722a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int r1) {
            r0 = this;
            super.setVisibility(r1)
            return
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
            r0 = this;
            r0 = 0
            return r0
    }
}
