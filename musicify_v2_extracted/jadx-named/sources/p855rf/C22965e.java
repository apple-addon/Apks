package p855rf;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import p152H1.C1865a;

/* JADX INFO: renamed from: rf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22965e extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Drawable f76758a;

    /* JADX INFO: renamed from: b */
    public final Drawable f76759b;

    /* JADX INFO: renamed from: c */
    public final float[] f76760c;

    /* JADX INFO: renamed from: d */
    public float f76761d;

    public C22965e(Drawable drawable, Drawable drawable2) {
        this.f76758a = drawable.getConstantState().newDrawable().mutate();
        Drawable drawableMutate = drawable2.getConstantState().newDrawable().mutate();
        this.f76759b = drawableMutate;
        drawableMutate.setAlpha(0);
        this.f76760c = new float[2];
    }

    /* JADX INFO: renamed from: a */
    public final void m29306a(float f10) {
        if (this.f76761d != f10) {
            this.f76761d = f10;
            float[] fArr = this.f76760c;
            C1865a.m3091g(f10, fArr);
            this.f76758a.setAlpha((int) (fArr[0] * 255.0f));
            this.f76759b.setAlpha((int) (fArr[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f76758a.draw(canvas);
        this.f76759b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.f76758a.getIntrinsicHeight(), this.f76759b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.f76758a.getIntrinsicWidth(), this.f76759b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return Math.max(this.f76758a.getMinimumHeight(), this.f76759b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return Math.max(this.f76758a.getMinimumWidth(), this.f76759b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f76758a.isStateful() || this.f76759b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        float f10 = this.f76761d;
        Drawable drawable = this.f76759b;
        Drawable drawable2 = this.f76758a;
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
        this.f76758a.setBounds(i10, i11, i12, i13);
        this.f76759b.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f76758a.setColorFilter(colorFilter);
        this.f76759b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        return this.f76758a.setState(iArr) || this.f76759b.setState(iArr);
    }
}
