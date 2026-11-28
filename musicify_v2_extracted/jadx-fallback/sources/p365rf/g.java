package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g extends android.view.ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f75042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f75043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f75044d;

    public g(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public g(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public g(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r1.<init>(r2, r3, r4)
            r4 = 0
            r1.f75043c = r4
            android.content.res.Resources$Theme r2 = r2.getTheme()
            int[] r0 = We.a.f25050t
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0, r4, r4)
            r3 = 1
            int r3 = r2.getDimensionPixelSize(r3, r4)
            r1.f75041a = r3
            int r3 = r2.getDimensionPixelSize(r4, r4)
            r1.f75042b = r3
            r2.recycle()
            return
    }

    public boolean a() {
            r0 = this;
            boolean r0 = r0.f75043c
            return r0
    }

    public int getItemSpacing() {
            r0 = this;
            int r0 = r0.f75042b
            return r0
    }

    public int getLineSpacing() {
            r0 = this;
            int r0 = r0.f75041a
            return r0
    }

    public int getRowCount() {
            r0 = this;
            int r0 = r0.f75044d
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
            r10 = this;
            r11 = 1
            int r13 = r10.getChildCount()
            r15 = 0
            if (r13 != 0) goto Lb
            r10.f75044d = r15
            return
        Lb:
            r10.f75044d = r11
            java.util.WeakHashMap<android.view.View, x2.Q> r13 = p468x2.E.f82782a
            int r13 = r10.getLayoutDirection()
            if (r13 != r11) goto L17
            r13 = r11
            goto L18
        L17:
            r13 = r15
        L18:
            if (r13 == 0) goto L1f
            int r0 = r10.getPaddingRight()
            goto L23
        L1f:
            int r0 = r10.getPaddingLeft()
        L23:
            if (r13 == 0) goto L2a
            int r1 = r10.getPaddingLeft()
            goto L2e
        L2a:
            int r1 = r10.getPaddingRight()
        L2e:
            int r2 = r10.getPaddingTop()
            int r14 = r14 - r12
            int r14 = r14 - r1
            r1 = r15
            r3 = r0
            r12 = r2
        L37:
            int r4 = r10.getChildCount()
            if (r1 >= r4) goto Lb1
            android.view.View r4 = r10.getChildAt(r1)
            int r5 = r4.getVisibility()
            r6 = 8
            r7 = 2131364191(0x7f0a095f, float:1.8348212E38)
            if (r5 != r6) goto L55
            r5 = -1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.setTag(r7, r5)
            goto Laf
        L55:
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            boolean r6 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L68
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            int r6 = r5.getMarginStart()
            int r5 = r5.getMarginEnd()
            goto L6a
        L68:
            r5 = r15
            r6 = r5
        L6a:
            int r8 = r3 + r6
            int r9 = r4.getMeasuredWidth()
            int r9 = r9 + r8
            boolean r8 = r10.f75043c
            if (r8 != 0) goto L80
            if (r9 <= r14) goto L80
            int r12 = r10.f75041a
            int r12 = r12 + r2
            int r2 = r10.f75044d
            int r2 = r2 + r11
            r10.f75044d = r2
            r3 = r0
        L80:
            int r2 = r10.f75044d
            int r2 = r2 - r11
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.setTag(r7, r2)
            int r2 = r3 + r6
            int r7 = r4.getMeasuredWidth()
            int r7 = r7 + r2
            int r8 = r4.getMeasuredHeight()
            int r8 = r8 + r12
            if (r13 == 0) goto La1
            int r2 = r14 - r7
            int r7 = r14 - r3
            int r7 = r7 - r6
            r4.layout(r2, r12, r7, r8)
            goto La4
        La1:
            r4.layout(r2, r12, r7, r8)
        La4:
            int r6 = r6 + r5
            int r2 = r4.getMeasuredWidth()
            int r2 = r2 + r6
            int r4 = r10.f75042b
            int r2 = r2 + r4
            int r3 = r3 + r2
            r2 = r8
        Laf:
            int r1 = r1 + r11
            goto L37
        Lb1:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r20, int r21) {
            r19 = this;
            r0 = r19
            int r1 = android.view.View.MeasureSpec.getSize(r20)
            int r2 = android.view.View.MeasureSpec.getMode(r20)
            int r3 = android.view.View.MeasureSpec.getSize(r21)
            int r4 = android.view.View.MeasureSpec.getMode(r21)
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == r6) goto L1f
            if (r2 != r5) goto L1b
            goto L1f
        L1b:
            r7 = 2147483647(0x7fffffff, float:NaN)
            goto L20
        L1f:
            r7 = r1
        L20:
            int r8 = r0.getPaddingLeft()
            int r9 = r0.getPaddingTop()
            int r10 = r0.getPaddingRight()
            int r7 = r7 - r10
            r11 = r9
            r12 = 0
            r13 = 0
        L30:
            int r14 = r0.getChildCount()
            if (r12 >= r14) goto La6
            android.view.View r14 = r0.getChildAt(r12)
            int r15 = r14.getVisibility()
            r10 = 8
            if (r15 != r10) goto L47
            r10 = r20
            r15 = r21
            goto L9f
        L47:
            r10 = r20
            r15 = r21
            r0.measureChild(r14, r10, r15)
            android.view.ViewGroup$LayoutParams r5 = r14.getLayoutParams()
            boolean r6 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L5d
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            int r6 = r5.leftMargin
            int r5 = r5.rightMargin
            goto L5f
        L5d:
            r5 = 0
            r6 = 0
        L5f:
            int r16 = r8 + r6
            int r17 = r14.getMeasuredWidth()
            r18 = r5
            int r5 = r17 + r16
            if (r5 <= r7) goto L79
            boolean r5 = r0.a()
            if (r5 != 0) goto L79
            int r8 = r0.getPaddingLeft()
            int r5 = r0.f75041a
            int r11 = r9 + r5
        L79:
            int r5 = r8 + r6
            int r9 = r14.getMeasuredWidth()
            int r9 = r9 + r5
            int r5 = r14.getMeasuredHeight()
            int r5 = r5 + r11
            if (r9 <= r13) goto L88
            r13 = r9
        L88:
            int r6 = r6 + r18
            int r9 = r14.getMeasuredWidth()
            int r9 = r9 + r6
            int r6 = r0.f75042b
            int r9 = r9 + r6
            int r9 = r9 + r8
            int r6 = r0.getChildCount()
            int r6 = r6 + (-1)
            if (r12 != r6) goto L9d
            int r13 = r13 + r18
        L9d:
            r8 = r9
            r9 = r5
        L9f:
            int r12 = r12 + 1
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L30
        La6:
            int r5 = r0.getPaddingRight()
            int r5 = r5 + r13
            int r6 = r0.getPaddingBottom()
            int r6 = r6 + r9
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == r7) goto Lba
            r8 = 1073741824(0x40000000, float:2.0)
            if (r2 == r8) goto Lc0
            r1 = r5
            goto Lc0
        Lba:
            r8 = 1073741824(0x40000000, float:2.0)
            int r1 = java.lang.Math.min(r5, r1)
        Lc0:
            if (r4 == r7) goto Lc6
            if (r4 == r8) goto Lca
            r3 = r6
            goto Lca
        Lc6:
            int r3 = java.lang.Math.min(r6, r3)
        Lca:
            r0.setMeasuredDimension(r1, r3)
            return
    }

    public void setItemSpacing(int r1) {
            r0 = this;
            r0.f75042b = r1
            return
    }

    public void setLineSpacing(int r1) {
            r0 = this;
            r0.f75041a = r1
            return
    }

    public void setSingleLine(boolean r1) {
            r0 = this;
            r0.f75043c = r1
            return
    }
}
