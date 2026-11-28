package p365rf;

import H1.a;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f75034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f75035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f75036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f75037d;

    public e(Drawable drawable, Drawable drawable2) {
        this.f75034a = drawable.getConstantState().newDrawable().mutate();
        Drawable drawableMutate = drawable2.getConstantState().newDrawable().mutate();
        this.f75035b = drawableMutate;
        drawableMutate.setAlpha(0);
        this.f75036c = new float[2];
    }

    public final void a(float f10) {
        if (this.f75037d != f10) {
            this.f75037d = f10;
            float[] fArr = this.f75036c;
            a.g(f10, fArr);
            this.f75034a.setAlpha((int) (fArr[0] * 255.0f));
            this.f75035b.setAlpha((int) (fArr[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f75034a.draw(canvas);
        this.f75035b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.f75034a.getIntrinsicHeight(), this.f75035b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.f75034a.getIntrinsicWidth(), this.f75035b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return Math.max(this.f75034a.getMinimumHeight(), this.f75035b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return Math.max(this.f75034a.getMinimumWidth(), this.f75035b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f75034a.isStateful() || this.f75035b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        float f10 = this.f75037d;
        Drawable drawable = this.f75035b;
        Drawable drawable2 = this.f75034a;
        if (f10 <= 0.5f) {
            drawable2.setAlpha(i10);
            drawable.setAlpha(0);
        } else {
            drawable2.setAlpha(0);
            drawable.setAlpha(i10);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        this.f75034a.setBounds(i10, i11, i12, i13);
        this.f75035b.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f75034a.setColorFilter(colorFilter);
        this.f75035b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        return this.f75034a.setState(iArr) || this.f75035b.setState(iArr);
    }
}
