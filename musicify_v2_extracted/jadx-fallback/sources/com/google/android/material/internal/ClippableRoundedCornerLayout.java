package com.google.android.material.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ClippableRoundedCornerLayout extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.graphics.Path f54892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f54893b;

    public ClippableRoundedCornerLayout(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public ClippableRoundedCornerLayout(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public ClippableRoundedCornerLayout(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public final void a(float r2, float r3, float r4, float r5, float r6) {
            r1 = this;
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>(r2, r3, r4, r5)
            android.graphics.Path r2 = r1.f54892a
            if (r2 != 0) goto L10
            android.graphics.Path r2 = new android.graphics.Path
            r2.<init>()
            r1.f54892a = r2
        L10:
            r1.f54893b = r6
            android.graphics.Path r2 = r1.f54892a
            r2.reset()
            android.graphics.Path r2 = r1.f54892a
            android.graphics.Path$Direction r3 = android.graphics.Path.Direction.CW
            r2.addRoundRect(r0, r6, r6, r3)
            android.graphics.Path r2 = r1.f54892a
            r2.close()
            r1.invalidate()
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r3) {
            r2 = this;
            android.graphics.Path r0 = r2.f54892a
            if (r0 != 0) goto L8
            super.dispatchDraw(r3)
            return
        L8:
            int r0 = r3.save()
            android.graphics.Path r1 = r2.f54892a
            r3.clipPath(r1)
            super.dispatchDraw(r3)
            r3.restoreToCount(r0)
            return
    }

    public float getCornerRadius() {
            r0 = this;
            float r0 = r0.f54893b
            return r0
    }
}
