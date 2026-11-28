package p087E;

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

/* JADX INFO: renamed from: E.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0913c extends Drawable {

    /* JADX INFO: renamed from: a */
    public float f2999a;

    /* JADX INFO: renamed from: b */
    public final Paint f3000b;

    /* JADX INFO: renamed from: c */
    public final RectF f3001c;

    /* JADX INFO: renamed from: d */
    public final Rect f3002d;

    /* JADX INFO: renamed from: e */
    public float f3003e;

    /* JADX INFO: renamed from: h */
    public ColorStateList f3006h;

    /* JADX INFO: renamed from: i */
    public PorterDuffColorFilter f3007i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f3008j;

    /* JADX INFO: renamed from: f */
    public boolean f3004f = false;

    /* JADX INFO: renamed from: g */
    public boolean f3005g = true;

    /* JADX INFO: renamed from: k */
    public PorterDuff.Mode f3009k = PorterDuff.Mode.SRC_IN;

    public C0913c(ColorStateList colorStateList, float f10) {
        this.f2999a = f10;
        Paint paint = new Paint(5);
        this.f3000b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f3006h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f3006h.getDefaultColor()));
        this.f3001c = new RectF();
        this.f3002d = new Rect();
    }

    /* JADX INFO: renamed from: a */
    public final PorterDuffColorFilter m1587a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: b */
    public final void m1588b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f3001c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f3002d;
        rect2.set(rect);
        if (this.f3004f) {
            rect2.inset((int) Math.ceil(C0914d.m1589a(this.f3003e, this.f2999a, this.f3005g)), (int) Math.ceil(C0914d.m1590b(this.f3003e, this.f2999a, this.f3005g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f3000b;
        if (this.f3007i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f3007i);
            z10 = true;
        }
        RectF rectF = this.f3001c;
        float f10 = this.f2999a;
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
        outline.setRoundRect(this.f3002d, this.f2999a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f3008j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f3006h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m1588b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f3006h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f3000b;
        boolean z10 = colorForState != paint.getColor();
        if (z10) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f3008j;
        if (colorStateList2 == null || (mode = this.f3009k) == null) {
            return z10;
        }
        this.f3007i = m1587a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f3000b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f3000b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f3008j = colorStateList;
        this.f3007i = m1587a(colorStateList, this.f3009k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f3009k = mode;
        this.f3007i = m1587a(this.f3008j, mode);
        invalidateSelf();
    }
}
