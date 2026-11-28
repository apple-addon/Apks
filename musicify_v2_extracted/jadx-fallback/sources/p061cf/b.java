package p061cf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b extends p424uf.g {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int f37282m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final int f37283n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int f37284o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int f37285p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f37286q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final java.util.ArrayList f37287r0;

    public b(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f37287r0 = r2
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r0 = -2
            r2.<init>(r0, r0)
            r0 = 17
            r2.gravity = r0
            r1.setLayoutParams(r2)
            android.content.res.Resources r2 = r1.getResources()
            r0 = 2131165424(0x7f0700f0, float:1.7945065E38)
            int r0 = r2.getDimensionPixelSize(r0)
            r1.f37282m0 = r0
            r0 = 2131165425(0x7f0700f1, float:1.7945067E38)
            int r0 = r2.getDimensionPixelSize(r0)
            r1.f37283n0 = r0
            r0 = 2131165418(0x7f0700ea, float:1.7945053E38)
            int r0 = r2.getDimensionPixelSize(r0)
            r1.f37284o0 = r0
            r0 = 2131165419(0x7f0700eb, float:1.7945055E38)
            int r2 = r2.getDimensionPixelSize(r0)
            r1.f37285p0 = r2
            return
    }

    @Override // p424uf.g
    public final p061cf.a e(android.content.Context r1) {
            r0 = this;
            cf.a r0 = new cf.a
            r0.<init>(r1)
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
            r5 = this;
            r6 = 1
            int r0 = r5.getChildCount()
            int r9 = r9 - r7
            int r10 = r10 - r8
            r7 = 0
            r8 = r7
            r1 = r8
        La:
            if (r8 >= r0) goto L3c
            android.view.View r2 = r5.getChildAt(r8)
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L19
            goto L3a
        L19:
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r3 = r5.getLayoutDirection()
            if (r3 != r6) goto L2d
            int r3 = r9 - r1
            int r4 = r2.getMeasuredWidth()
            int r4 = r3 - r4
            r2.layout(r4, r7, r3, r10)
            goto L35
        L2d:
            int r3 = r2.getMeasuredWidth()
            int r3 = r3 + r1
            r2.layout(r1, r7, r3, r10)
        L35:
            int r2 = r2.getMeasuredWidth()
            int r1 = r1 + r2
        L3a:
            int r8 = r8 + r6
            goto La
        L3c:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r13, int r14) {
            r12 = this;
            androidx.appcompat.view.menu.f r0 = r12.getMenu()
            int r13 = android.view.View.MeasureSpec.getSize(r13)
            java.util.ArrayList r0 = r0.l()
            int r0 = r0.size()
            int r1 = r12.getChildCount()
            java.util.ArrayList r2 = r12.f37287r0
            r2.clear()
            int r14 = android.view.View.MeasureSpec.getSize(r14)
            r3 = 1073741824(0x40000000, float:2.0)
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r3)
            int r5 = r12.getLabelVisibilityMode()
            r6 = 0
            r7 = -1
            r8 = 1
            if (r5 != r7) goto L30
            r5 = 3
            if (r0 <= r5) goto L34
            goto L32
        L30:
            if (r5 != 0) goto L34
        L32:
            r5 = r8
            goto L35
        L34:
            r5 = r6
        L35:
            int r7 = r12.f37284o0
            r9 = 8
            if (r5 == 0) goto Lae
            boolean r5 = r12.f37286q0
            if (r5 == 0) goto Lae
            int r5 = r12.getSelectedItemPosition()
            android.view.View r5 = r12.getChildAt(r5)
            int r10 = r5.getVisibility()
            int r11 = r12.f37285p0
            if (r10 == r9) goto L60
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r10)
            r5.measure(r10, r4)
            int r10 = r5.getMeasuredWidth()
            int r11 = java.lang.Math.max(r11, r10)
        L60:
            int r5 = r5.getVisibility()
            if (r5 == r9) goto L68
            r5 = r8
            goto L69
        L68:
            r5 = r6
        L69:
            int r0 = r0 - r5
            int r5 = r12.f37283n0
            int r5 = r5 * r0
            int r5 = r13 - r5
            int r7 = java.lang.Math.min(r11, r7)
            int r5 = java.lang.Math.min(r5, r7)
            int r13 = r13 - r5
            if (r0 != 0) goto L7b
            goto L7c
        L7b:
            r8 = r0
        L7c:
            int r7 = r13 / r8
            int r8 = r12.f37282m0
            int r7 = java.lang.Math.min(r7, r8)
            int r0 = r0 * r7
            int r13 = r13 - r0
            r0 = r6
        L87:
            if (r0 >= r1) goto Ldb
            android.view.View r8 = r12.getChildAt(r0)
            int r8 = r8.getVisibility()
            if (r8 == r9) goto La3
            int r8 = r12.getSelectedItemPosition()
            if (r0 != r8) goto L9b
            r8 = r5
            goto L9c
        L9b:
            r8 = r7
        L9c:
            if (r13 <= 0) goto La4
            int r8 = r8 + 1
            int r13 = r13 + (-1)
            goto La4
        La3:
            r8 = r6
        La4:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r2.add(r8)
            int r0 = r0 + 1
            goto L87
        Lae:
            if (r0 != 0) goto Lb1
            goto Lb2
        Lb1:
            r8 = r0
        Lb2:
            int r5 = r13 / r8
            int r5 = java.lang.Math.min(r5, r7)
            int r0 = r0 * r5
            int r13 = r13 - r0
            r0 = r6
        Lbb:
            if (r0 >= r1) goto Ldb
            android.view.View r7 = r12.getChildAt(r0)
            int r7 = r7.getVisibility()
            if (r7 == r9) goto Ld0
            if (r13 <= 0) goto Lce
            int r7 = r5 + 1
            int r13 = r13 + (-1)
            goto Ld1
        Lce:
            r7 = r5
            goto Ld1
        Ld0:
            r7 = r6
        Ld1:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r2.add(r7)
            int r0 = r0 + 1
            goto Lbb
        Ldb:
            r13 = r6
        Ldc:
            if (r6 >= r1) goto L10d
            android.view.View r0 = r12.getChildAt(r6)
            int r5 = r0.getVisibility()
            if (r5 != r9) goto Le9
            goto L10a
        Le9:
            java.lang.Object r5 = r2.get(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r3)
            r0.measure(r5, r4)
            android.view.ViewGroup$LayoutParams r5 = r0.getLayoutParams()
            int r7 = r0.getMeasuredWidth()
            r5.width = r7
            int r0 = r0.getMeasuredWidth()
            int r0 = r0 + r13
            r13 = r0
        L10a:
            int r6 = r6 + 1
            goto Ldc
        L10d:
            r12.setMeasuredDimension(r13, r14)
            return
    }

    public void setItemHorizontalTranslationEnabled(boolean r1) {
            r0 = this;
            r0.f37286q0 = r1
            return
    }
}
