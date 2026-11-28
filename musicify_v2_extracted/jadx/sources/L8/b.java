package L8;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f11642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f11643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f11644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f11645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11647f;

    public b(Resources resources, int i10) {
        Paint paint = new Paint(1);
        this.f11642a = paint;
        paint.setColor(i10);
        Paint paint2 = new Paint(1);
        this.f11643b = paint2;
        paint2.setColor(-1);
        float dimension = resources.getDimension(R.dimen.seekbar_thumb_size);
        float dimension2 = resources.getDimension(R.dimen.seekbar_thumb_pressed_size);
        this.f11646e = (dimension - dimension2) / 2.0f;
        this.f11644c = new RectF(0.0f, 0.0f, dimension, dimension);
        this.f11645d = new RectF(0.0f, 0.0f, dimension2, dimension2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (isVisible()) {
            Rect bounds = getBounds();
            int iSave = canvas.save();
            canvas.translate(bounds.left, bounds.top);
            if (this.f11647f) {
                float f10 = this.f11646e;
                canvas.translate(f10, f10);
                canvas.drawOval(this.f11645d, this.f11643b);
            } else {
                canvas.drawOval(this.f11644c, this.f11642a);
            }
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f11644c.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) this.f11644c.width();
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
                this.f11647f = true;
                invalidateSelf();
                return true;
            }
        }
        if (!this.f11647f) {
            return false;
        }
        this.f11647f = false;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f11642a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f11642a.setColorFilter(colorFilter);
    }
}
