package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class OuterHighlightDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f52804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f52805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f52806c;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawCircle(this.f52805b + 0.0f, this.f52806c + 0.0f, 0.0f * this.f52804a, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        throw null;
    }

    @Keep
    public void setScale(float f10) {
        this.f52804a = f10;
        invalidateSelf();
    }

    @Keep
    public void setTranslationX(float f10) {
        this.f52805b = f10;
        invalidateSelf();
    }

    @Keep
    public void setTranslationY(float f10) {
        this.f52806c = f10;
        invalidateSelf();
    }
}
