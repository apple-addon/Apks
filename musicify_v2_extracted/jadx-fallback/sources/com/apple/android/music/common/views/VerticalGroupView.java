package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class VerticalGroupView extends android.view.ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42482a;

    public VerticalGroupView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public VerticalGroupView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public VerticalGroupView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            int[] r0 = com.apple.android.music.P0.f38154s
            r1 = 0
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0, r5, r1)
            android.content.res.Resources r4 = r2.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            r5 = 1
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = android.util.TypedValue.applyDimension(r5, r0, r4)
            int r4 = java.lang.Math.round(r4)
            int r4 = r3.getDimensionPixelSize(r1, r4)
            r2.f42482a = r4
            r3.recycle()
            return
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r1 = this;
            android.view.ViewGroup$MarginLayoutParams r1 = new android.view.ViewGroup$MarginLayoutParams
            r0 = -2
            r1.<init>(r0, r0)
            return r1
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r2) {
            r1 = this;
            android.view.ViewGroup$MarginLayoutParams r0 = new android.view.ViewGroup$MarginLayoutParams
            android.content.Context r1 = r1.getContext()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
            r2 = this;
            int r3 = r2.getPaddingLeft()
            int r4 = r2.getPaddingTop()
            int r5 = r2.getChildCount()
            r6 = 0
        Ld:
            if (r6 >= r5) goto L4b
            android.view.View r7 = r2.getChildAt(r6)
            int r0 = r7.getVisibility()
            r1 = 8
            if (r0 == r1) goto L48
            int r0 = r7.getMeasuredWidth()
            int r1 = r7.getMeasuredHeight()
            com.apple.android.music.utils.f1.k(r7, r3, r4, r0, r1)
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            boolean r0 = r0 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L3f
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r7 = r7.getHeight()
            int r1 = r0.topMargin
            int r7 = r7 + r1
            int r0 = r0.bottomMargin
            int r7 = r7 + r0
            goto L43
        L3f:
            int r7 = r7.getHeight()
        L43:
            int r0 = r2.f42482a
            int r7 = r7 + r0
            int r7 = r7 + r4
            r4 = r7
        L48:
            int r6 = r6 + 1
            goto Ld
        L4b:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r11, int r12) {
            r10 = this;
            int r0 = r10.getChildCount()
            r1 = 0
            r7 = r1
            r8 = r7
        L7:
            int r9 = r10.f42482a
            if (r1 >= r0) goto L7b
            android.view.View r3 = r10.getChildAt(r1)
            int r2 = r3.getVisibility()
            r4 = 8
            if (r2 == r4) goto L72
            android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
            boolean r2 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r2 == 0) goto L27
            r5 = 0
            r2 = r10
            r4 = r11
            r6 = r12
            r2.measureChildWithMargins(r3, r4, r5, r6, r7)
            goto L2d
        L27:
            r2 = r10
            r4 = r11
            r6 = r12
            r2.measureChild(r3, r4, r6)
        L2d:
            int r10 = com.apple.android.music.utils.f1.f51264a
            android.view.ViewGroup$LayoutParams r10 = r3.getLayoutParams()
            boolean r10 = r10 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L48
            android.view.ViewGroup$LayoutParams r10 = r3.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r10 = (android.view.ViewGroup.MarginLayoutParams) r10
            int r11 = r3.getMeasuredWidth()
            int r12 = r10.leftMargin
            int r11 = r11 + r12
            int r10 = r10.rightMargin
            int r11 = r11 + r10
            goto L4c
        L48:
            int r11 = r3.getMeasuredWidth()
        L4c:
            int r10 = java.lang.Math.max(r8, r11)
            android.view.ViewGroup$LayoutParams r11 = r3.getLayoutParams()
            boolean r11 = r11 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r11 == 0) goto L69
            android.view.ViewGroup$LayoutParams r11 = r3.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r11 = (android.view.ViewGroup.MarginLayoutParams) r11
            int r12 = r3.getMeasuredHeight()
            int r3 = r11.topMargin
            int r12 = r12 + r3
            int r11 = r11.bottomMargin
            int r12 = r12 + r11
            goto L6d
        L69:
            int r12 = r3.getMeasuredHeight()
        L6d:
            int r12 = r12 + r9
            int r12 = r12 + r7
            r8 = r10
            r7 = r12
            goto L75
        L72:
            r2 = r10
            r4 = r11
            r6 = r12
        L75:
            int r1 = r1 + 1
            r10 = r2
            r11 = r4
            r12 = r6
            goto L7
        L7b:
            r2 = r10
            if (r7 <= 0) goto L7f
            int r7 = r7 - r9
        L7f:
            int r10 = r2.getPaddingLeft()
            int r10 = r10 + r8
            int r11 = r2.getPaddingRight()
            int r11 = r11 + r10
            int r10 = r2.getPaddingTop()
            int r10 = r10 + r7
            int r12 = r2.getPaddingBottom()
            int r12 = r12 + r10
            r2.setMeasuredDimension(r11, r12)
            return
    }
}
