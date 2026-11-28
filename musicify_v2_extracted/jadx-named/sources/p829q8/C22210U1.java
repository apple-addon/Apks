package p829q8;

import ai.InterfaceC8527d;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: q8.U1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22210U1 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Paint f72925a;

    /* JADX INFO: renamed from: b */
    public final RectF f72926b;

    /* JADX INFO: renamed from: c */
    public final float f72927c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f72928d;

    public C22210U1(float f10, float f11, float f12, float f13, int i10) {
        this.f72928d = f13;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(0);
        paint.setShadowLayer(f11, 0.0f, f12, i10);
        this.f72925a = paint;
        this.f72926b = new RectF();
        this.f72927c = f10 * 16.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        C19981l.m26525g(canvas, "canvas");
        RectF rectF = this.f72926b;
        Paint paint = this.f72925a;
        float f10 = this.f72928d;
        canvas.drawRoundRect(rectF, f10, f10, paint);
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC8527d
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        C19981l.m26525g(bounds, "bounds");
        super.onBoundsChange(bounds);
        RectF rectF = this.f72926b;
        float f10 = bounds.left;
        float f11 = this.f72927c;
        rectF.set(f10 + f11, bounds.top + f11, bounds.right - f11, bounds.bottom - f11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f72925a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f72925a.setColorFilter(colorFilter);
    }
}
