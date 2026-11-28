package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomTextToggleButton extends p330q.C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.CharSequence[] f42235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.utils.C4180w f42236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f42237f;

    public CustomTextToggleButton(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public CustomTextToggleButton(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public CustomTextToggleButton(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            r3.<init>(r4, r5, r6)
            r6 = 0
            r3.f42237f = r6
            android.content.res.Resources r0 = r4.getResources()
            r1 = 2131165411(0x7f0700e3, float:1.7945038E38)
            float r0 = r0.getDimension(r1)
            if (r5 == 0) goto L37
            int[] r1 = com.apple.android.music.P0.f38143g
            android.content.res.TypedArray r1 = r4.obtainStyledAttributes(r5, r1)
            r2 = 4
            float r0 = r1.getDimension(r2, r0)
            r1.recycle()
            int[] r1 = com.apple.android.music.P0.f38142f
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1)
            r1 = 1
            java.lang.CharSequence[] r1 = r4.getTextArray(r1)
            r3.f42235d = r1
            boolean r6 = r4.getBoolean(r6, r6)
            r3.f42237f = r6
            r4.recycle()
        L37:
            float r4 = r3.getTextSize()
            com.apple.android.music.utils.w r6 = new com.apple.android.music.utils.w
            r6.<init>(r0, r4)
            r3.f42236e = r6
            boolean r4 = r3.isInEditMode()
            if (r4 != 0) goto L4b
            com.apple.android.music.utils.i1.p(r3, r5)
        L4b:
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r1) {
            r0 = this;
            super.onInitializeAccessibilityNodeInfo(r1)
            boolean r0 = r0.f42237f
            if (r0 == 0) goto L14
            r0 = 0
            r1.setCheckable(r0)
            java.lang.Class<android.widget.Button> r0 = android.widget.Button.class
            java.lang.String r0 = r0.getName()
            r1.setClassName(r0)
        L14:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            if (r2 == 0) goto L7
            com.apple.android.music.utils.w r0 = r1.f42236e
            r0.c(r1)
        L7:
            super.onLayout(r2, r3, r4, r5, r6)
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int r10, int r11) {
            r9 = this;
            int r0 = android.view.View.MeasureSpec.getSize(r10)
            int r1 = android.view.View.MeasureSpec.getMode(r10)
            r2 = 1073741824(0x40000000, float:2.0)
            if (r1 == r2) goto L77
            java.lang.CharSequence r1 = r9.getTextOff()
            java.lang.CharSequence r3 = r9.getTextOn()
            java.lang.CharSequence r4 = r9.getText()
            android.text.TextPaint r5 = r9.getPaint()
            int r6 = r9.getPaddingLeft()
            int r7 = r9.getPaddingRight()
            int r7 = r7 + r6
            r6 = 0
            if (r1 == 0) goto L47
            if (r3 == 0) goto L47
            int r4 = r1.length()
            float r1 = r5.measureText(r1, r6, r4)
            int r4 = r3.length()
            float r3 = r5.measureText(r3, r6, r4)
            float r1 = java.lang.Math.max(r1, r3)
            int r1 = (int) r1
            int r7 = r7 + r1
            if (r7 >= r0) goto L77
            int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r2)
            goto L77
        L47:
            java.lang.CharSequence[] r0 = r9.f42235d
            if (r0 == 0) goto L67
            int r10 = r0.length
            r1 = r6
            r3 = r1
        L4e:
            if (r1 >= r10) goto L61
            r4 = r0[r1]
            int r8 = r4.length()
            float r4 = r5.measureText(r4, r6, r8)
            int r4 = (int) r4
            if (r4 <= r3) goto L5e
            r3 = r4
        L5e:
            int r1 = r1 + 1
            goto L4e
        L61:
            int r7 = r7 + r3
            int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r2)
            goto L77
        L67:
            if (r4 == 0) goto L77
            int r10 = r4.length()
            float r10 = r5.measureText(r4, r6, r10)
            int r10 = (int) r10
            int r7 = r7 + r10
            int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r2)
        L77:
            super.onMeasure(r10, r11)
            return
    }

    public void setAccessibilityAnnounceAsBtn(boolean r1) {
            r0 = this;
            r0.f42237f = r1
            return
    }
}
