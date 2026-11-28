package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AspectRatioFrameLayout extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f42196a;

    public AspectRatioFrameLayout(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public AspectRatioFrameLayout(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r7, int r8) {
            r6 = this;
            super.onMeasure(r7, r8)
            float r7 = r6.f42196a
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto Lb
            goto L28
        Lb:
            int r7 = r6.getMeasuredWidth()
            int r0 = r6.getMeasuredHeight()
            float r1 = (float) r7
            float r2 = (float) r0
            float r3 = r1 / r2
            float r4 = r6.f42196a
            float r4 = r4 / r3
            r3 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 - r3
            float r3 = java.lang.Math.abs(r4)
            r5 = 1008981770(0x3c23d70a, float:0.01)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L29
        L28:
            return
        L29:
            int r8 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r8 <= 0) goto L32
            float r8 = r6.f42196a
            float r1 = r1 / r8
            int r0 = (int) r1
            goto L36
        L32:
            float r7 = r6.f42196a
            float r2 = r2 * r7
            int r7 = (int) r2
        L36:
            r8 = 1073741824(0x40000000, float:2.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r8)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r8)
            super.onMeasure(r7, r8)
            return
    }

    public void setAspectRatio(float r2) {
            r1 = this;
            float r0 = r1.f42196a
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb
            r1.f42196a = r2
            r1.requestLayout()
        Lb:
            return
    }
}
