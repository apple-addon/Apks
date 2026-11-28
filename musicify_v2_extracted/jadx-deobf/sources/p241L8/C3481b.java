package p241L8;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.apple.android.music.R;

/* JADX INFO: renamed from: L8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3481b extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Paint f11777a;

    /* JADX INFO: renamed from: b */
    public final Paint f11778b;

    /* JADX INFO: renamed from: c */
    public final RectF f11779c;

    /* JADX INFO: renamed from: d */
    public final RectF f11780d;

    /* JADX INFO: renamed from: e */
    public final float f11781e;

    /* JADX INFO: renamed from: f */
    public boolean f11782f;

    public C3481b(Resources resources, int i10) {
        Paint paint = new Paint(1);
        this.f11777a = paint;
        paint.setColor(i10);
        Paint paint2 = new Paint(1);
        this.f11778b = paint2;
        paint2.setColor(-1);
        float dimension = resources.getDimension(R.dimen.seekbar_thumb_size);
        float dimension2 = resources.getDimension(R.dimen.seekbar_thumb_pressed_size);
        this.f11781e = (dimension - dimension2) / 2.0f;
        this.f11779c = new RectF(0.0f, 0.0f, dimension, dimension);
        this.f11780d = new RectF(0.0f, 0.0f, dimension2, dimension2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (isVisible()) {
            Rect bounds = getBounds();
            int iSave = canvas.save();
            canvas.translate(bounds.left, bounds.top);
            if (this.f11782f) {
                float f10 = this.f11781e;
                canvas.translate(f10, f10);
                canvas.drawOval(this.f11780d, this.f11778b);
            } else {
                canvas.drawOval(this.f11779c, this.f11777a);
            }
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f11779c.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) this.f11779c.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        for (int i10 : iArr) {
            if (i10 == 16842919 || i10 == 16842908) {
                this.f11782f = true;
                invalidateSelf();
                return true;
            }
        }
        if (!this.f11782f) {
            return false;
        }
        this.f11782f = false;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f11777a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f11777a.setColorFilter(colorFilter);
    }
}
