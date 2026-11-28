package p338q8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K5 extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f70337a;

    public K5(RadialGradient radialGradient) {
        Paint paint = new Paint(5);
        paint.setDither(true);
        paint.setShader(radialGradient);
        this.f70337a = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        l.g(canvas, "canvas");
        canvas.drawRect(getBounds(), this.f70337a);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f70337a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f70337a.setColorFilter(colorFilter);
    }
}
