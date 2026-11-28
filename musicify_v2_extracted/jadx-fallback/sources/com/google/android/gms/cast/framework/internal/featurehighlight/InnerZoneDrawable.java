package com.google.android.gms.cast.framework.internal.featurehighlight;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class InnerZoneDrawable extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f52802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f52803b;

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r4) {
            r3 = this;
            float r0 = r3.f52803b
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 0
            if (r0 > 0) goto Lf
            float r3 = r3.f52802a
            float r3 = r3 * r1
            r4.drawCircle(r1, r1, r3, r2)
            return
        Lf:
            throw r2
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            r0 = -3
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @androidx.annotation.Keep
    public void setPulseAlpha(float r1) {
            r0 = this;
            r0.f52803b = r1
            r0.invalidateSelf()
            return
    }

    @androidx.annotation.Keep
    public void setPulseScale(float r1) {
            r0 = this;
            r0.invalidateSelf()
            return
    }

    @androidx.annotation.Keep
    public void setScale(float r1) {
            r0 = this;
            r0.f52802a = r1
            r0.invalidateSelf()
            return
    }
}
