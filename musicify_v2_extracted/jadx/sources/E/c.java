package E;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f2997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f2998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3000e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f3003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f3004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f3005j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3001f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3002g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f3006k = PorterDuff.Mode.SRC_IN;

    public c(ColorStateList colorStateList, float f10) {
        this.f2996a = f10;
        Paint paint = new Paint(5);
        this.f2997b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f3003h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f3003h.getDefaultColor()));
        this.f2998c = new RectF();
        this.f2999d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f2998c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f2999d;
        rect2.set(rect);
        if (this.f3001f) {
            rect2.inset((int) Math.ceil(d.a(this.f3000e, this.f2996a, this.f3002g)), (int) Math.ceil(d.b(this.f3000e, this.f2996a, this.f3002g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f2997b;
        if (this.f3004i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f3004i);
            z10 = true;
        }
        RectF rectF = this.f2998c;
        float f10 = this.f2996a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f2999d, this.f2996a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f3005j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f3003h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f3003h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f2997b;
        boolean z10 = colorForState != paint.getColor();
        if (z10) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f3005j;
        if (colorStateList2 == null || (mode = this.f3006k) == null) {
            return z10;
        }
        this.f3004i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f2997b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f2997b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f3005j = colorStateList;
        this.f3004i = a(colorStateList, this.f3006k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f3006k = mode;
        this.f3004i = a(this.f3005j, mode);
        invalidateSelf();
    }
}
