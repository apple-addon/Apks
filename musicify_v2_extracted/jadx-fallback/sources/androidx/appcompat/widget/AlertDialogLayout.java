package androidx.appcompat.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AlertDialogLayout extends androidx.appcompat.widget.LinearLayoutCompat {
    public AlertDialogLayout(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public AlertDialogLayout(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static int l(android.view.View r3) {
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r3.getMinimumHeight()
            if (r0 <= 0) goto L9
            return r0
        L9:
            boolean r0 = r3 instanceof android.view.ViewGroup
            r1 = 0
            if (r0 == 0) goto L20
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            int r0 = r3.getChildCount()
            r2 = 1
            if (r0 != r2) goto L20
            android.view.View r3 = r3.getChildAt(r1)
            int r3 = l(r3)
            return r3
        L20:
            return r1
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
            r10 = this;
            int r11 = r10.getPaddingLeft()
            int r14 = r14 - r12
            int r12 = r10.getPaddingRight()
            int r12 = r14 - r12
            int r14 = r14 - r11
            int r0 = r10.getPaddingRight()
            int r14 = r14 - r0
            int r0 = r10.getMeasuredHeight()
            int r1 = r10.getChildCount()
            int r2 = r10.getGravity()
            r3 = r2 & 112(0x70, float:1.57E-43)
            r4 = 8388615(0x800007, float:1.1754953E-38)
            r2 = r2 & r4
            r4 = 16
            r5 = 2
            if (r3 == r4) goto L3a
            r4 = 80
            if (r3 == r4) goto L31
            int r13 = r10.getPaddingTop()
            goto L43
        L31:
            int r3 = r10.getPaddingTop()
            int r3 = r3 + r15
            int r3 = r3 - r13
            int r13 = r3 - r0
            goto L43
        L3a:
            int r3 = r10.getPaddingTop()
            int r15 = r15 - r13
            int r15 = r15 - r0
            int r15 = r15 / r5
            int r13 = r15 + r3
        L43:
            android.graphics.drawable.Drawable r15 = r10.getDividerDrawable()
            r0 = 0
            if (r15 != 0) goto L4c
            r15 = r0
            goto L50
        L4c:
            int r15 = r15.getIntrinsicHeight()
        L50:
            if (r0 >= r1) goto Laf
            android.view.View r3 = r10.getChildAt(r0)
            if (r3 == 0) goto Lac
            int r4 = r3.getVisibility()
            r6 = 8
            if (r4 == r6) goto Lac
            int r4 = r3.getMeasuredWidth()
            int r6 = r3.getMeasuredHeight()
            android.view.ViewGroup$LayoutParams r7 = r3.getLayoutParams()
            androidx.appcompat.widget.LinearLayoutCompat$a r7 = (androidx.appcompat.widget.LinearLayoutCompat.a) r7
            int r8 = r7.gravity
            if (r8 >= 0) goto L73
            r8 = r2
        L73:
            int r9 = r10.getLayoutDirection()
            int r8 = android.view.Gravity.getAbsoluteGravity(r8, r9)
            r8 = r8 & 7
            r9 = 1
            if (r8 == r9) goto L8d
            r9 = 5
            if (r8 == r9) goto L87
            int r8 = r7.leftMargin
            int r8 = r8 + r11
            goto L97
        L87:
            int r8 = r12 - r4
            int r9 = r7.rightMargin
        L8b:
            int r8 = r8 - r9
            goto L97
        L8d:
            int r8 = G3.f.a(r14, r4, r5, r11)
            int r9 = r7.leftMargin
            int r8 = r8 + r9
            int r9 = r7.rightMargin
            goto L8b
        L97:
            boolean r9 = r10.k(r0)
            if (r9 == 0) goto L9e
            int r13 = r13 + r15
        L9e:
            int r9 = r7.topMargin
            int r13 = r13 + r9
            int r4 = r4 + r8
            int r9 = r13 + r6
            r3.layout(r8, r13, r4, r9)
            int r3 = r7.bottomMargin
            int r6 = r6 + r3
            int r6 = r6 + r13
            r13 = r6
        Lac:
            int r0 = r0 + 1
            goto L50
        Laf:
            return
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int r17, int r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            int r6 = r0.getChildCount()
            r2 = 0
            r3 = 0
            r4 = r2
            r5 = r4
            r7 = r3
        Ld:
            r8 = 8
            if (r7 >= r6) goto L42
            android.view.View r9 = r0.getChildAt(r7)
            int r10 = r9.getVisibility()
            if (r10 != r8) goto L1c
            goto L3f
        L1c:
            int r8 = r9.getId()
            r10 = 2131364602(0x7f0a0afa, float:1.8349046E38)
            if (r8 != r10) goto L27
            r2 = r9
            goto L3f
        L27:
            r10 = 2131362198(0x7f0a0196, float:1.834417E38)
            if (r8 != r10) goto L2e
            r4 = r9
            goto L3f
        L2e:
            r10 = 2131362478(0x7f0a02ae, float:1.8344738E38)
            if (r8 == r10) goto L38
            r10 = 2131362514(0x7f0a02d2, float:1.834481E38)
            if (r8 != r10) goto L3a
        L38:
            if (r5 == 0) goto L3e
        L3a:
            super.onMeasure(r17, r18)
            return
        L3e:
            r5 = r9
        L3f:
            int r7 = r7 + 1
            goto Ld
        L42:
            int r7 = android.view.View.MeasureSpec.getMode(r18)
            int r9 = android.view.View.MeasureSpec.getSize(r18)
            int r10 = android.view.View.MeasureSpec.getMode(r1)
            int r11 = r0.getPaddingTop()
            int r12 = r0.getPaddingBottom()
            int r12 = r12 + r11
            if (r2 == 0) goto L6a
            r2.measure(r1, r3)
            int r11 = r2.getMeasuredHeight()
            int r12 = r12 + r11
            int r2 = r2.getMeasuredState()
            int r2 = android.view.View.combineMeasuredStates(r3, r2)
            goto L6b
        L6a:
            r2 = r3
        L6b:
            if (r4 == 0) goto L83
            r4.measure(r1, r3)
            int r11 = l(r4)
            int r13 = r4.getMeasuredHeight()
            int r13 = r13 - r11
            int r12 = r12 + r11
            int r14 = r4.getMeasuredState()
            int r2 = android.view.View.combineMeasuredStates(r2, r14)
            goto L85
        L83:
            r11 = r3
            r13 = r11
        L85:
            if (r5 == 0) goto La6
            if (r7 != 0) goto L8b
            r14 = r3
            goto L95
        L8b:
            int r14 = r9 - r12
            int r14 = java.lang.Math.max(r3, r14)
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r7)
        L95:
            r5.measure(r1, r14)
            int r14 = r5.getMeasuredHeight()
            int r12 = r12 + r14
            int r15 = r5.getMeasuredState()
            int r2 = android.view.View.combineMeasuredStates(r2, r15)
            goto La7
        La6:
            r14 = r3
        La7:
            int r9 = r9 - r12
            r15 = 1073741824(0x40000000, float:2.0)
            if (r4 == 0) goto Lc9
            int r12 = r12 - r11
            int r13 = java.lang.Math.min(r9, r13)
            if (r13 <= 0) goto Lb5
            int r9 = r9 - r13
            int r11 = r11 + r13
        Lb5:
            int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r11, r15)
            r4.measure(r1, r11)
            int r11 = r4.getMeasuredHeight()
            int r12 = r12 + r11
            int r4 = r4.getMeasuredState()
            int r2 = android.view.View.combineMeasuredStates(r2, r4)
        Lc9:
            if (r5 == 0) goto Le3
            if (r9 <= 0) goto Le3
            int r12 = r12 - r14
            int r14 = r14 + r9
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r7)
            r5.measure(r1, r4)
            int r4 = r5.getMeasuredHeight()
            int r12 = r12 + r4
            int r4 = r5.getMeasuredState()
            int r2 = android.view.View.combineMeasuredStates(r2, r4)
        Le3:
            r4 = r3
            r5 = r4
        Le5:
            if (r4 >= r6) goto Lfc
            android.view.View r7 = r0.getChildAt(r4)
            int r9 = r7.getVisibility()
            if (r9 == r8) goto Lf9
            int r7 = r7.getMeasuredWidth()
            int r5 = java.lang.Math.max(r5, r7)
        Lf9:
            int r4 = r4 + 1
            goto Le5
        Lfc:
            int r4 = r0.getPaddingLeft()
            int r7 = r0.getPaddingRight()
            int r7 = r7 + r4
            int r7 = r7 + r5
            int r1 = android.view.View.resolveSizeAndState(r7, r1, r2)
            r4 = r18
            int r2 = android.view.View.resolveSizeAndState(r12, r4, r3)
            r0.setMeasuredDimension(r1, r2)
            if (r10 == r15) goto L14c
            int r1 = r0.getMeasuredWidth()
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r15)
            r7 = r3
        L11e:
            if (r7 >= r6) goto L14c
            android.view.View r1 = r0.getChildAt(r7)
            int r3 = r1.getVisibility()
            if (r3 == r8) goto L145
            android.view.ViewGroup$LayoutParams r3 = r1.getLayoutParams()
            r9 = r3
            androidx.appcompat.widget.LinearLayoutCompat$a r9 = (androidx.appcompat.widget.LinearLayoutCompat.a) r9
            int r3 = r9.width
            r5 = -1
            if (r3 != r5) goto L145
            int r10 = r9.height
            int r3 = r1.getMeasuredHeight()
            r9.height = r3
            r3 = 0
            r5 = 0
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            r9.height = r10
        L145:
            int r7 = r7 + 1
            r0 = r16
            r4 = r18
            goto L11e
        L14c:
            return
    }
}
