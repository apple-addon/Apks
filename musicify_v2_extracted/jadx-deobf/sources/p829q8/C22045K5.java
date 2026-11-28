package p829q8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: q8.K5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22045K5 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Paint f72045a;

    public C22045K5(RadialGradient radialGradient) {
        Paint paint = new Paint(5);
        paint.setDither(true);
        paint.setShader(radialGradient);
        this.f72045a = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        C19981l.m26525g(canvas, "canvas");
        canvas.drawRect(getBounds(), this.f72045a);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f72045a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f72045a.setColorFilter(colorFilter);
    }
}
