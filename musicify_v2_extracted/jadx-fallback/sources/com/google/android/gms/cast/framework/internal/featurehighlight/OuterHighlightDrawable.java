package com.google.android.gms.cast.framework.internal.featurehighlight;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class OuterHighlightDrawable extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f52804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f52805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f52806c;

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r4) {
            r3 = this;
            float r0 = r3.f52805b
            r1 = 0
            float r0 = r0 + r1
            float r2 = r3.f52806c
            float r2 = r2 + r1
            float r3 = r3.f52804a
            float r1 = r1 * r3
            r3 = 0
            r4.drawCircle(r0, r2, r1, r3)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
            r0 = this;
            r0 = 0
            throw r0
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
    public void setScale(float r1) {
            r0 = this;
            r0.f52804a = r1
            r0.invalidateSelf()
            return
    }

    @androidx.annotation.Keep
    public void setTranslationX(float r1) {
            r0 = this;
            r0.f52805b = r1
            r0.invalidateSelf()
            return
    }

    @androidx.annotation.Keep
    public void setTranslationY(float r1) {
            r0 = this;
            r0.f52806c = r1
            r0.invalidateSelf()
            return
    }
}
