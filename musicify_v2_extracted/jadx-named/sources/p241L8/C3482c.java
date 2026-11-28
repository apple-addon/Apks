package p241L8;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.apple.android.music.R;

/* JADX INFO: renamed from: L8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3482c extends Drawable {

    /* JADX INFO: renamed from: a */
    public final Paint f11783a;

    public C3482c(Resources resources) {
        LinearGradient linearGradient = new LinearGradient(0.0f, resources.getDimensionPixelSize(R.dimen.shadow_height), 0.0f, 0.0f, new int[]{resources.getColor(R.color.shadow_start_color), resources.getColor(R.color.shadow_end_color)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint = new Paint(4);
        this.f11783a = paint;
        paint.setShader(linearGradient);
        paint.setStyle(Paint.Style.FILL);
        new Rect();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawRect(getBounds(), this.f11783a);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f11783a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f11783a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
    }
}
