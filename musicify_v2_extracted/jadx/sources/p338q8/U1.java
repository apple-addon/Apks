package p338q8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U1 extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f71217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f71218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f71219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f71220d;

    public U1(float f10, float f11, float f12, float f13, int i10) {
        this.f71220d = f13;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0);
        paint.setShadowLayer(f11, 0.0f, f12, i10);
        this.f71217a = paint;
        this.f71218b = new RectF();
        this.f71219c = f10 * 16.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        l.g(canvas, "canvas");
        RectF rectF = this.f71218b;
        Paint paint = this.f71217a;
        float f10 = this.f71220d;
        canvas.drawRoundRect(rectF, f10, f10, paint);
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC2824d
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        l.g(bounds, "bounds");
        super.onBoundsChange(bounds);
        RectF rectF = this.f71218b;
        float f10 = bounds.left;
        float f11 = this.f71219c;
        rectF.set(f10 + f11, bounds.top + f11, bounds.right - f11, bounds.bottom - f11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f71217a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f71217a.setColorFilter(colorFilter);
    }
}
