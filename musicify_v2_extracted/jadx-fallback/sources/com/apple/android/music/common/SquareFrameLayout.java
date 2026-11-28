package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SquareFrameLayout extends android.widget.FrameLayout {
    public SquareFrameLayout(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public SquareFrameLayout(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public SquareFrameLayout(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r5, int r6) {
            r4 = this;
            int r0 = android.view.View.MeasureSpec.getSize(r6)
            int r1 = android.view.View.MeasureSpec.getMode(r6)
            int r2 = android.view.View.MeasureSpec.getSize(r5)
            android.view.View.MeasureSpec.getMode(r5)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != 0) goto L18
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r3)
            goto L2f
        L18:
            if (r1 != r3) goto L23
            int r6 = java.lang.Math.min(r2, r0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r3)
            goto L2f
        L23:
            r3 = 1073741824(0x40000000, float:2.0)
            if (r1 != r3) goto L2f
            int r6 = java.lang.Math.max(r2, r0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r3)
        L2f:
            super.onMeasure(r5, r6)
            return
    }
}
