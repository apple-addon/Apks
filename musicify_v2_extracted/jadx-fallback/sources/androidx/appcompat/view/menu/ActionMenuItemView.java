package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends p330q.A implements androidx.appcompat.view.menu.k.a, android.view.View.OnClickListener, androidx.appcompat.widget.ActionMenuView.a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f29342H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f29343L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f29344M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f29345Q;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.appcompat.view.menu.h f29346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.CharSequence f29347h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.graphics.drawable.Drawable f29348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.appcompat.view.menu.f.b f29349k;
    public androidx.appcompat.view.menu.ActionMenuItemView.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.appcompat.view.menu.ActionMenuItemView.b f29350x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29351y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p330q.I {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.view.menu.ActionMenuItemView f29352k;

        public a(androidx.appcompat.view.menu.ActionMenuItemView r1) {
                r0 = this;
                r0.f29352k = r1
                r0.<init>(r1)
                return
        }

        @Override // p330q.I
        public final p310p.f b() {
                r0 = this;
                androidx.appcompat.view.menu.ActionMenuItemView r0 = r0.f29352k
                androidx.appcompat.view.menu.ActionMenuItemView$b r0 = r0.f29350x
                if (r0 == 0) goto L13
                androidx.appcompat.widget.a$b r0 = (androidx.appcompat.widget.a.b) r0
                androidx.appcompat.widget.a r0 = r0.f29805a
                androidx.appcompat.widget.a$a r0 = r0.f29797W
                if (r0 == 0) goto L13
                p.d r0 = r0.a()
                return r0
            L13:
                r0 = 0
                return r0
        }

        @Override // p330q.I
        public final boolean c() {
                r2 = this;
                androidx.appcompat.view.menu.ActionMenuItemView r0 = r2.f29352k
                androidx.appcompat.view.menu.f$b r1 = r0.f29349k
                if (r1 == 0) goto L1c
                androidx.appcompat.view.menu.h r0 = r0.f29346g
                boolean r0 = r1.d(r0)
                if (r0 == 0) goto L1c
                p.f r2 = r2.b()
                if (r2 == 0) goto L1c
                boolean r2 = r2.b()
                if (r2 == 0) goto L1c
                r2 = 1
                return r2
            L1c:
                r2 = 0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
    }

    public ActionMenuItemView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public ActionMenuItemView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public ActionMenuItemView(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            r3.<init>(r4, r5, r6)
            android.content.res.Resources r0 = r4.getResources()
            boolean r1 = r3.h()
            r3.f29351y = r1
            int[] r1 = p191j.a.f59946c
            r2 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1, r6, r2)
            int r5 = r4.getDimensionPixelSize(r2, r2)
            r3.f29343L = r5
            r4.recycle()
            android.util.DisplayMetrics r4 = r0.getDisplayMetrics()
            float r4 = r4.density
            r5 = 1107296256(0x42000000, float:32.0)
            float r4 = r4 * r5
            r5 = 1056964608(0x3f000000, float:0.5)
            float r4 = r4 + r5
            int r4 = (int) r4
            r3.f29345Q = r4
            r3.setOnClickListener(r3)
            r4 = -1
            r3.f29344M = r4
            r3.setSaveEnabled(r2)
            return
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean a() {
            r0 = this;
            java.lang.CharSequence r0 = r0.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r0 = r0 ^ 1
            return r0
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean b() {
            r1 = this;
            java.lang.CharSequence r0 = r1.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L14
            androidx.appcompat.view.menu.h r1 = r1.f29346g
            android.graphics.drawable.Drawable r1 = r1.getIcon()
            if (r1 != 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void c(androidx.appcompat.view.menu.h r2) {
            r1 = this;
            r1.f29346g = r2
            android.graphics.drawable.Drawable r0 = r2.getIcon()
            r1.setIcon(r0)
            java.lang.CharSequence r0 = r2.getTitleCondensed()
            r1.setTitle(r0)
            int r0 = r2.f29457a
            r1.setId(r0)
            boolean r0 = r2.isVisible()
            if (r0 == 0) goto L1d
            r0 = 0
            goto L1f
        L1d:
            r0 = 8
        L1f:
            r1.setVisibility(r0)
            boolean r0 = r2.isEnabled()
            r1.setEnabled(r0)
            boolean r2 = r2.hasSubMenu()
            if (r2 == 0) goto L3a
            androidx.appcompat.view.menu.ActionMenuItemView$a r2 = r1.l
            if (r2 != 0) goto L3a
            androidx.appcompat.view.menu.ActionMenuItemView$a r2 = new androidx.appcompat.view.menu.ActionMenuItemView$a
            r2.<init>(r1)
            r1.l = r2
        L3a:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public java.lang.CharSequence getAccessibilityClassName() {
            r0 = this;
            java.lang.Class<android.widget.Button> r0 = android.widget.Button.class
            java.lang.String r0 = r0.getName()
            return r0
    }

    @Override // androidx.appcompat.view.menu.k.a
    public androidx.appcompat.view.menu.h getItemData() {
            r0 = this;
            androidx.appcompat.view.menu.h r0 = r0.f29346g
            return r0
    }

    public final boolean h() {
            r4 = this;
            android.content.Context r4 = r4.getContext()
            android.content.res.Resources r4 = r4.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            int r0 = r4.screenWidthDp
            int r1 = r4.screenHeightDp
            r2 = 480(0x1e0, float:6.73E-43)
            if (r0 >= r2) goto L22
            r3 = 640(0x280, float:8.97E-43)
            if (r0 < r3) goto L1a
            if (r1 >= r2) goto L22
        L1a:
            int r4 = r4.orientation
            r0 = 2
            if (r4 != r0) goto L20
            goto L22
        L20:
            r4 = 0
            return r4
        L22:
            r4 = 1
            return r4
    }

    public final void i() {
            r4 = this;
            java.lang.CharSequence r0 = r4.f29347h
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 1
            r0 = r0 ^ r1
            android.graphics.drawable.Drawable r2 = r4.f29348j
            if (r2 == 0) goto L1e
            androidx.appcompat.view.menu.h r2 = r4.f29346g
            int r2 = r2.f29479y
            r3 = 4
            r2 = r2 & r3
            if (r2 != r3) goto L1d
            boolean r2 = r4.f29351y
            if (r2 != 0) goto L1e
            boolean r2 = r4.f29342H
            if (r2 == 0) goto L1d
            goto L1e
        L1d:
            r1 = 0
        L1e:
            r0 = r0 & r1
            r1 = 0
            if (r0 == 0) goto L25
            java.lang.CharSequence r2 = r4.f29347h
            goto L26
        L25:
            r2 = r1
        L26:
            r4.setText(r2)
            androidx.appcompat.view.menu.h r2 = r4.f29346g
            java.lang.CharSequence r2 = r2.f29472q
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L3f
            if (r0 == 0) goto L37
            r2 = r1
            goto L3b
        L37:
            androidx.appcompat.view.menu.h r2 = r4.f29346g
            java.lang.CharSequence r2 = r2.f29461e
        L3b:
            r4.setContentDescription(r2)
            goto L42
        L3f:
            r4.setContentDescription(r2)
        L42:
            androidx.appcompat.view.menu.h r2 = r4.f29346g
            java.lang.CharSequence r2 = r2.f29473r
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L57
            if (r0 == 0) goto L4f
            goto L53
        L4f:
            androidx.appcompat.view.menu.h r0 = r4.f29346g
            java.lang.CharSequence r1 = r0.f29461e
        L53:
            p330q.b0.a(r4, r1)
            return
        L57:
            p330q.b0.a(r4, r2)
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r1) {
            r0 = this;
            androidx.appcompat.view.menu.f$b r1 = r0.f29349k
            if (r1 == 0) goto L9
            androidx.appcompat.view.menu.h r0 = r0.f29346g
            r1.d(r0)
        L9:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            super.onConfigurationChanged(r1)
            boolean r1 = r0.h()
            r0.f29351y = r1
            r0.i()
            return
    }

    @Override // p330q.A, android.widget.TextView, android.view.View
    public final void onMeasure(int r6, int r7) {
            r5 = this;
            java.lang.CharSequence r0 = r5.getText()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1d
            int r1 = r5.f29344M
            if (r1 < 0) goto L1d
            int r2 = r5.getPaddingTop()
            int r3 = r5.getPaddingRight()
            int r4 = r5.getPaddingBottom()
            super.setPadding(r1, r2, r3, r4)
        L1d:
            super.onMeasure(r6, r7)
            int r1 = android.view.View.MeasureSpec.getMode(r6)
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            int r2 = r5.getMeasuredWidth()
            int r3 = r5.f29343L
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r4) goto L37
            int r6 = java.lang.Math.min(r6, r3)
            goto L38
        L37:
            r6 = r3
        L38:
            r4 = 1073741824(0x40000000, float:2.0)
            if (r1 == r4) goto L47
            if (r3 <= 0) goto L47
            if (r2 >= r6) goto L47
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r4)
            super.onMeasure(r6, r7)
        L47:
            if (r0 == 0) goto L6d
            android.graphics.drawable.Drawable r6 = r5.f29348j
            if (r6 == 0) goto L6d
            int r6 = r5.getMeasuredWidth()
            android.graphics.drawable.Drawable r7 = r5.f29348j
            android.graphics.Rect r7 = r7.getBounds()
            int r7 = r7.width()
            int r6 = r6 - r7
            int r6 = r6 / 2
            int r7 = r5.getPaddingTop()
            int r0 = r5.getPaddingRight()
            int r1 = r5.getPaddingBottom()
            super.setPadding(r6, r7, r0, r1)
        L6d:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r1) {
            r0 = this;
            r1 = 0
            super.onRestoreInstanceState(r1)
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r2) {
            r1 = this;
            androidx.appcompat.view.menu.h r0 = r1.f29346g
            boolean r0 = r0.hasSubMenu()
            if (r0 == 0) goto L14
            androidx.appcompat.view.menu.ActionMenuItemView$a r0 = r1.l
            if (r0 == 0) goto L14
            boolean r0 = r0.onTouch(r1, r2)
            if (r0 == 0) goto L14
            r1 = 1
            return r1
        L14:
            boolean r1 = super.onTouchEvent(r2)
            return r1
    }

    public void setCheckable(boolean r1) {
            r0 = this;
            return
    }

    public void setChecked(boolean r1) {
            r0 = this;
            return
    }

    public void setExpandedFormat(boolean r2) {
            r1 = this;
            boolean r0 = r1.f29342H
            if (r0 == r2) goto L12
            r1.f29342H = r2
            androidx.appcompat.view.menu.h r1 = r1.f29346g
            if (r1 == 0) goto L12
            androidx.appcompat.view.menu.f r1 = r1.f29469n
            r2 = 1
            r1.f29439k = r2
            r1.p(r2)
        L12:
            return
    }

    public void setIcon(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f29348j = r5
            if (r5 == 0) goto L25
            int r0 = r5.getIntrinsicWidth()
            int r1 = r5.getIntrinsicHeight()
            int r2 = r4.f29345Q
            if (r0 <= r2) goto L17
            float r3 = (float) r2
            float r0 = (float) r0
            float r3 = r3 / r0
            float r0 = (float) r1
            float r0 = r0 * r3
            int r1 = (int) r0
            r0 = r2
        L17:
            if (r1 <= r2) goto L20
            float r3 = (float) r2
            float r1 = (float) r1
            float r3 = r3 / r1
            float r0 = (float) r0
            float r0 = r0 * r3
            int r0 = (int) r0
            goto L21
        L20:
            r2 = r1
        L21:
            r1 = 0
            r5.setBounds(r1, r1, r0, r2)
        L25:
            r0 = 0
            r4.setCompoundDrawables(r5, r0, r0, r0)
            r4.i()
            return
    }

    public void setItemInvoker(androidx.appcompat.view.menu.f.b r1) {
            r0 = this;
            r0.f29349k = r1
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.f29344M = r1
            super.setPadding(r1, r2, r3, r4)
            return
    }

    public void setPopupCallback(androidx.appcompat.view.menu.ActionMenuItemView.b r1) {
            r0 = this;
            r0.f29350x = r1
            return
    }

    public void setTitle(java.lang.CharSequence r1) {
            r0 = this;
            r0.f29347h = r1
            r0.i()
            return
    }
}
