package com.google.android.material.card;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MaterialCardView extends androidx.cardview.widget.CardView implements android.widget.Checkable, Bf.n {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final int[] f54487H = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f54488x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f54489y = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p126ff.c f54490h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f54491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f54492k;
    public boolean l;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    static {
            r0 = 16842911(0x101009f, float:2.3694004E-38)
            int[] r0 = new int[]{r0}
            com.google.android.material.card.MaterialCardView.f54488x = r0
            r0 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r0 = new int[]{r0}
            com.google.android.material.card.MaterialCardView.f54489y = r0
            r0 = 2130969907(0x7f040533, float:1.754851E38)
            int[] r0 = new int[]{r0}
            com.google.android.material.card.MaterialCardView.f54487H = r0
            return
    }

    public MaterialCardView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public MaterialCardView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969526(0x7f0403b6, float:1.7547736E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public MaterialCardView(android.content.Context r8, android.util.AttributeSet r9, int r10) {
            r7 = this;
            r0 = 2132084133(0x7f1505a5, float:1.9808428E38)
            android.content.Context r8 = If.a.a(r8, r9, r10, r0)
            r7.<init>(r8, r9, r10)
            r8 = 0
            r7.f54492k = r8
            r7.l = r8
            r0 = 1
            r7.f54491j = r0
            android.content.Context r1 = r7.getContext()
            int[] r3 = We.a.f25007C
            r5 = 2132084133(0x7f1505a5, float:1.9808428E38)
            int[] r6 = new int[r8]
            r2 = r9
            r4 = r10
            android.content.res.TypedArray r9 = p365rf.x.d(r1, r2, r3, r4, r5, r6)
            ff.c r10 = new ff.c
            r10.<init>(r7, r2, r4)
            r7.f54490h = r10
            android.content.res.ColorStateList r1 = super.getCardBackgroundColor()
            Bf.g r2 = r10.f58123c
            r2.m(r1)
            int r1 = super.getContentPaddingLeft()
            int r3 = super.getContentPaddingTop()
            int r4 = super.getContentPaddingRight()
            int r7 = super.getContentPaddingBottom()
            android.graphics.Rect r5 = r10.f58122b
            r5.set(r1, r3, r4, r7)
            r10.l()
            com.google.android.material.card.MaterialCardView r7 = r10.f58121a
            android.content.Context r1 = r7.getContext()
            r3 = 11
            android.content.res.ColorStateList r1 = p480xf.c.a(r1, r9, r3)
            r10.f58133n = r1
            if (r1 != 0) goto L62
            r1 = -1
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r10.f58133n = r1
        L62:
            r1 = 12
            int r1 = r9.getDimensionPixelSize(r1, r8)
            r10.f58128h = r1
            boolean r1 = r9.getBoolean(r8, r8)
            r10.f58138s = r1
            r7.setLongClickable(r1)
            android.content.Context r1 = r7.getContext()
            r3 = 6
            android.content.res.ColorStateList r1 = p480xf.c.a(r1, r9, r3)
            r10.l = r1
            android.content.Context r1 = r7.getContext()
            r3 = 2
            android.graphics.drawable.Drawable r1 = p480xf.c.d(r1, r9, r3)
            r10.g(r1)
            r1 = 5
            int r1 = r9.getDimensionPixelSize(r1, r8)
            r10.f58126f = r1
            r1 = 4
            int r1 = r9.getDimensionPixelSize(r1, r8)
            r10.f58125e = r1
            r1 = 3
            r3 = 8388661(0x800035, float:1.1755018E-38)
            int r1 = r9.getInteger(r1, r3)
            r10.f58127g = r1
            android.content.Context r1 = r7.getContext()
            r3 = 7
            android.content.res.ColorStateList r1 = p480xf.c.a(r1, r9, r3)
            r10.f58131k = r1
            if (r1 != 0) goto Lbc
            r1 = 2130968914(0x7f040152, float:1.7546495E38)
            int r1 = F2.a.g(r7, r1)
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r10.f58131k = r1
        Lbc:
            android.content.Context r1 = r7.getContext()
            android.content.res.ColorStateList r0 = p480xf.c.a(r1, r9, r0)
            Bf.g r1 = r10.f58124d
            if (r0 != 0) goto Lcc
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r8)
        Lcc:
            r1.m(r0)
            android.graphics.drawable.RippleDrawable r8 = r10.f58134o
            if (r8 == 0) goto Ld8
            android.content.res.ColorStateList r0 = r10.f58131k
            r8.setColor(r0)
        Ld8:
            float r8 = r7.getCardElevation()
            r2.l(r8)
            int r8 = r10.f58128h
            float r8 = (float) r8
            android.content.res.ColorStateList r0 = r10.f58133n
            Bf.g$b r3 = r1.f1316a
            r3.f1338j = r8
            r1.invalidateSelf()
            r1.r(r0)
            ff.b r8 = r10.d(r2)
            r7.setBackgroundInternal(r8)
            boolean r8 = r10.j()
            if (r8 == 0) goto Lff
            android.graphics.drawable.LayerDrawable r1 = r10.c()
        Lff:
            r10.f58129i = r1
            ff.b r8 = r10.d(r1)
            r7.setForeground(r8)
            r9.recycle()
            return
    }

    private android.graphics.RectF getBoundsAsRectF() {
            r1 = this;
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            ff.c r1 = r1.f54490h
            Bf.g r1 = r1.f58123c
            android.graphics.Rect r1 = r1.getBounds()
            r0.set(r1)
            return r0
    }

    public final void f() {
            r7 = this;
            ff.c r7 = r7.f54490h
            android.graphics.drawable.RippleDrawable r0 = r7.f58134o
            if (r0 == 0) goto L24
            android.graphics.Rect r0 = r0.getBounds()
            int r1 = r0.bottom
            android.graphics.drawable.RippleDrawable r2 = r7.f58134o
            int r3 = r0.left
            int r4 = r0.top
            int r5 = r0.right
            int r6 = r1 + (-1)
            r2.setBounds(r3, r4, r5, r6)
            android.graphics.drawable.RippleDrawable r7 = r7.f58134o
            int r2 = r0.left
            int r3 = r0.top
            int r0 = r0.right
            r7.setBounds(r2, r3, r0, r1)
        L24:
            return
    }

    @Override // androidx.cardview.widget.CardView
    public android.content.res.ColorStateList getCardBackgroundColor() {
            r0 = this;
            ff.c r0 = r0.f54490h
            Bf.g r0 = r0.f58123c
            Bf.g$b r0 = r0.f1316a
            android.content.res.ColorStateList r0 = r0.f1331c
            return r0
    }

    public android.content.res.ColorStateList getCardForegroundColor() {
            r0 = this;
            ff.c r0 = r0.f54490h
            Bf.g r0 = r0.f58124d
            Bf.g$b r0 = r0.f1316a
            android.content.res.ColorStateList r0 = r0.f1331c
            return r0
    }

    public float getCardViewRadius() {
            r0 = this;
            float r0 = super.getRadius()
            return r0
    }

    public android.graphics.drawable.Drawable getCheckedIcon() {
            r0 = this;
            ff.c r0 = r0.f54490h
            android.graphics.drawable.Drawable r0 = r0.f58130j
            return r0
    }

    public int getCheckedIconGravity() {
            r0 = this;
            ff.c r0 = r0.f54490h
            int r0 = r0.f58127g
            return r0
    }

    public int getCheckedIconMargin() {
            r0 = this;
            ff.c r0 = r0.f54490h
            int r0 = r0.f58125e
            return r0
    }

    public int getCheckedIconSize() {
            r0 = this;
            ff.c r0 = r0.f54490h
            int r0 = r0.f58126f
            return r0
    }

    public android.content.res.ColorStateList getCheckedIconTint() {
            r0 = this;
            ff.c r0 = r0.f54490h
            android.content.res.ColorStateList r0 = r0.l
            return r0
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
            r0 = this;
            ff.c r0 = r0.f54490h
            android.graphics.Rect r0 = r0.f58122b
            int r0 = r0.bottom
            return r0
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
            r0 = this;
            ff.c r0 = r0.f54490h
            android.graphics.Rect r0 = r0.f58122b
            int r0 = r0.left
            return r0
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
            r0 = this;
            ff.c r0 = r0.f54490h
            android.graphics.Rect r0 = r0.f58122b
            int r0 = r0.right
            return r0
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
            r0 = this;
            ff.c r0 = r0.f54490h
            android.graphics.Rect r0 = r0.f58122b
            int r0 = r0.top
            return r0
    }

    public float getProgress() {
            r0 = this;
            ff.c r0 = r0.f54490h
            Bf.g r0 = r0.f58123c
            Bf.g$b r0 = r0.f1316a
            float r0 = r0.f1337i
            return r0
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
            r0 = this;
            ff.c r0 = r0.f54490h
            Bf.g r0 = r0.f58123c
            float r0 = r0.i()
            return r0
    }

    public android.content.res.ColorStateList getRippleColor() {
            r0 = this;
            ff.c r0 = r0.f54490h
            android.content.res.ColorStateList r0 = r0.f58131k
            return r0
    }

    @Override // Bf.n
    public Bf.j getShapeAppearanceModel() {
            r0 = this;
            ff.c r0 = r0.f54490h
            Bf.j r0 = r0.f58132m
            return r0
    }

    @java.lang.Deprecated
    public int getStrokeColor() {
            r0 = this;
            ff.c r0 = r0.f54490h
            android.content.res.ColorStateList r0 = r0.f58133n
            if (r0 != 0) goto L8
            r0 = -1
            return r0
        L8:
            int r0 = r0.getDefaultColor()
            return r0
    }

    public android.content.res.ColorStateList getStrokeColorStateList() {
            r0 = this;
            ff.c r0 = r0.f54490h
            android.content.res.ColorStateList r0 = r0.f58133n
            return r0
    }

    public int getStrokeWidth() {
            r0 = this;
            ff.c r0 = r0.f54490h
            int r0 = r0.f58128h
            return r0
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
            r0 = this;
            boolean r0 = r0.f54492k
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            ff.c r0 = r1.f54490h
            r0.k()
            Bf.g r0 = r0.f58123c
            N5.b0.k(r1, r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int r2) {
            r1 = this;
            int r2 = r2 + 3
            int[] r2 = super.onCreateDrawableState(r2)
            ff.c r0 = r1.f54490h
            if (r0 == 0) goto L13
            boolean r0 = r0.f58138s
            if (r0 == 0) goto L13
            int[] r0 = com.google.android.material.card.MaterialCardView.f54488x
            android.view.View.mergeDrawableStates(r2, r0)
        L13:
            boolean r0 = r1.f54492k
            if (r0 == 0) goto L1c
            int[] r0 = com.google.android.material.card.MaterialCardView.f54489y
            android.view.View.mergeDrawableStates(r2, r0)
        L1c:
            boolean r1 = r1.l
            if (r1 == 0) goto L25
            int[] r1 = com.google.android.material.card.MaterialCardView.f54487H
            android.view.View.mergeDrawableStates(r2, r1)
        L25:
            return r2
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent r2) {
            r1 = this;
            super.onInitializeAccessibilityEvent(r2)
            java.lang.String r0 = "androidx.cardview.widget.CardView"
            r2.setClassName(r0)
            boolean r1 = r1.f54492k
            r2.setChecked(r1)
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r2) {
            r1 = this;
            super.onInitializeAccessibilityNodeInfo(r2)
            java.lang.String r0 = "androidx.cardview.widget.CardView"
            r2.setClassName(r0)
            ff.c r0 = r1.f54490h
            if (r0 == 0) goto L12
            boolean r0 = r0.f58138s
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            r2.setCheckable(r0)
            boolean r0 = r1.isClickable()
            r2.setClickable(r0)
            boolean r1 = r1.f54492k
            r2.setChecked(r1)
            return
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            super.onMeasure(r1, r2)
            int r1 = r0.getMeasuredWidth()
            int r2 = r0.getMeasuredHeight()
            ff.c r0 = r0.f54490h
            r0.e(r1, r2)
            return
    }

    @Override // android.view.View
    public void setBackground(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.setBackgroundDrawable(r1)
            return
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r3) {
            r2 = this;
            boolean r0 = r2.f54491j
            if (r0 == 0) goto L10
            ff.c r0 = r2.f54490h
            boolean r1 = r0.f58137r
            if (r1 != 0) goto Ld
            r1 = 1
            r0.f58137r = r1
        Ld:
            super.setBackgroundDrawable(r3)
        L10:
            return
    }

    public void setBackgroundInternal(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setBackgroundDrawable(r1)
            return
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int r1) {
            r0 = this;
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            ff.c r0 = r0.f54490h
            Bf.g r0 = r0.f58123c
            r0.m(r1)
            return
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(android.content.res.ColorStateList r1) {
            r0 = this;
            ff.c r0 = r0.f54490h
            Bf.g r0 = r0.f58123c
            r0.m(r1)
            return
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float r1) {
            r0 = this;
            super.setCardElevation(r1)
            ff.c r0 = r0.f54490h
            Bf.g r1 = r0.f58123c
            com.google.android.material.card.MaterialCardView r0 = r0.f58121a
            float r0 = r0.getCardElevation()
            r1.l(r0)
            return
    }

    public void setCardForegroundColor(android.content.res.ColorStateList r1) {
            r0 = this;
            ff.c r0 = r0.f54490h
            Bf.g r0 = r0.f58124d
            if (r1 != 0) goto Lb
            r1 = 0
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
        Lb:
            r0.m(r1)
            return
    }

    public void setCheckable(boolean r1) {
            r0 = this;
            ff.c r0 = r0.f54490h
            r0.f58138s = r1
            return
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean r2) {
            r1 = this;
            boolean r0 = r1.f54492k
            if (r0 == r2) goto L7
            r1.toggle()
        L7:
            return
    }

    public void setCheckedIcon(android.graphics.drawable.Drawable r1) {
            r0 = this;
            ff.c r0 = r0.f54490h
            r0.g(r1)
            return
    }

    public void setCheckedIconGravity(int r2) {
            r1 = this;
            ff.c r1 = r1.f54490h
            int r0 = r1.f58127g
            if (r0 == r2) goto L15
            r1.f58127g = r2
            com.google.android.material.card.MaterialCardView r2 = r1.f58121a
            int r0 = r2.getMeasuredWidth()
            int r2 = r2.getMeasuredHeight()
            r1.e(r0, r2)
        L15:
            return
    }

    public void setCheckedIconMargin(int r1) {
            r0 = this;
            ff.c r0 = r0.f54490h
            r0.f58125e = r1
            return
    }

    public void setCheckedIconMarginResource(int r2) {
            r1 = this;
            r0 = -1
            if (r2 == r0) goto Lf
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            ff.c r1 = r1.f54490h
            r1.f58125e = r2
        Lf:
            return
    }

    public void setCheckedIconResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            ff.c r1 = r1.f54490h
            r1.g(r2)
            return
    }

    public void setCheckedIconSize(int r1) {
            r0 = this;
            ff.c r0 = r0.f54490h
            r0.f58126f = r1
            return
    }

    public void setCheckedIconSizeResource(int r2) {
            r1 = this;
            if (r2 == 0) goto Le
            android.content.res.Resources r0 = r1.getResources()
            int r2 = r0.getDimensionPixelSize(r2)
            ff.c r1 = r1.f54490h
            r1.f58126f = r2
        Le:
            return
    }

    public void setCheckedIconTint(android.content.res.ColorStateList r1) {
            r0 = this;
            ff.c r0 = r0.f54490h
            r0.l = r1
            android.graphics.drawable.Drawable r0 = r0.f58130j
            if (r0 == 0) goto Lb
            r0.setTintList(r1)
        Lb:
            return
    }

    @Override // android.view.View
    public void setClickable(boolean r1) {
            r0 = this;
            super.setClickable(r1)
            ff.c r0 = r0.f54490h
            if (r0 == 0) goto La
            r0.k()
        La:
            return
    }

    public void setDragged(boolean r2) {
            r1 = this;
            boolean r0 = r1.l
            if (r0 == r2) goto Lf
            r1.l = r2
            r1.refreshDrawableState()
            r1.f()
            r1.invalidate()
        Lf:
            return
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float r1) {
            r0 = this;
            super.setMaxCardElevation(r1)
            ff.c r0 = r0.f54490h
            r0.m()
            return
    }

    public void setOnCheckedChangeListener(com.google.android.material.card.MaterialCardView.a r1) {
            r0 = this;
            return
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean r1) {
            r0 = this;
            super.setPreventCornerOverlap(r1)
            ff.c r0 = r0.f54490h
            r0.m()
            r0.l()
            return
    }

    public void setProgress(float r2) {
            r1 = this;
            ff.c r1 = r1.f54490h
            Bf.g r0 = r1.f58123c
            r0.n(r2)
            Bf.g r0 = r1.f58124d
            if (r0 == 0) goto Le
            r0.n(r2)
        Le:
            Bf.g r1 = r1.f58136q
            if (r1 == 0) goto L15
            r1.n(r2)
        L15:
            return
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float r2) {
            r1 = this;
            super.setRadius(r2)
            ff.c r1 = r1.f54490h
            Bf.j r0 = r1.f58132m
            Bf.j$a r0 = r0.g()
            r0.c(r2)
            Bf.j r2 = r0.a()
            r1.h(r2)
            android.graphics.drawable.Drawable r2 = r1.f58129i
            r2.invalidateSelf()
            boolean r2 = r1.i()
            if (r2 != 0) goto L38
            com.google.android.material.card.MaterialCardView r2 = r1.f58121a
            boolean r2 = r2.getPreventCornerOverlap()
            if (r2 == 0) goto L3b
            Bf.g r2 = r1.f58123c
            Bf.g$b r0 = r2.f1316a
            Bf.j r0 = r0.f1329a
            android.graphics.RectF r2 = r2.g()
            boolean r2 = r0.f(r2)
            if (r2 != 0) goto L3b
        L38:
            r1.l()
        L3b:
            boolean r2 = r1.i()
            if (r2 == 0) goto L44
            r1.m()
        L44:
            return
    }

    public void setRippleColor(android.content.res.ColorStateList r1) {
            r0 = this;
            ff.c r0 = r0.f54490h
            r0.f58131k = r1
            android.graphics.drawable.RippleDrawable r0 = r0.f58134o
            if (r0 == 0) goto Lb
            r0.setColor(r1)
        Lb:
            return
    }

    public void setRippleColorResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.content.res.ColorStateList r2 = p235l2.a.b(r0, r2)
            ff.c r1 = r1.f54490h
            r1.f58131k = r2
            android.graphics.drawable.RippleDrawable r1 = r1.f58134o
            if (r1 == 0) goto L13
            r1.setColor(r2)
        L13:
            return
    }

    @Override // Bf.n
    public void setShapeAppearanceModel(Bf.j r2) {
            r1 = this;
            android.graphics.RectF r0 = r1.getBoundsAsRectF()
            boolean r0 = r2.f(r0)
            r1.setClipToOutline(r0)
            ff.c r1 = r1.f54490h
            r1.h(r2)
            return
    }

    public void setStrokeColor(int r1) {
            r0 = this;
            android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r1)
            r0.setStrokeColor(r1)
            return
    }

    public void setStrokeColor(android.content.res.ColorStateList r4) {
            r3 = this;
            ff.c r0 = r3.f54490h
            android.content.res.ColorStateList r1 = r0.f58133n
            if (r1 != r4) goto L7
            goto L18
        L7:
            r0.f58133n = r4
            Bf.g r1 = r0.f58124d
            int r0 = r0.f58128h
            float r0 = (float) r0
            Bf.g$b r2 = r1.f1316a
            r2.f1338j = r0
            r1.invalidateSelf()
            r1.r(r4)
        L18:
            r3.invalidate()
            return
    }

    public void setStrokeWidth(int r4) {
            r3 = this;
            ff.c r0 = r3.f54490h
            int r1 = r0.f58128h
            if (r4 != r1) goto L7
            goto L18
        L7:
            r0.f58128h = r4
            Bf.g r1 = r0.f58124d
            float r4 = (float) r4
            android.content.res.ColorStateList r0 = r0.f58133n
            Bf.g$b r2 = r1.f1316a
            r2.f1338j = r4
            r1.invalidateSelf()
            r1.r(r0)
        L18:
            r3.invalidate()
            return
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean r1) {
            r0 = this;
            super.setUseCompatPadding(r1)
            ff.c r0 = r0.f54490h
            r0.m()
            r0.l()
            return
    }

    @Override // android.widget.Checkable
    public final void toggle() {
            r3 = this;
            ff.c r0 = r3.f54490h
            if (r0 == 0) goto L1f
            boolean r1 = r0.f58138s
            if (r1 == 0) goto L1f
            boolean r1 = r3.isEnabled()
            if (r1 == 0) goto L1f
            boolean r1 = r3.f54492k
            r2 = 1
            r1 = r1 ^ r2
            r3.f54492k = r1
            r3.refreshDrawableState()
            r3.f()
            boolean r3 = r3.f54492k
            r0.f(r3, r2)
        L1f:
            return
    }
}
