package p250m;

import I6.P;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.apple.android.music.R;
import p191j.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable {
    public static final float l = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f64607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f64608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f64609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f64610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f64611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f64612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f64613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f64614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f64615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f64616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f64617k;

    public b(Context context) {
        Paint paint = new Paint();
        this.f64607a = paint;
        this.f64613g = new Path();
        this.f64617k = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, a.f59956n, R.attr.drawerArrowStyle, R.style.Base_Widget_AppCompat_DrawerArrowToggle);
        int color = typedArrayObtainStyledAttributes.getColor(3, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            this.f64616j = (float) (Math.cos(l) * ((double) (dimension / 2.0f)));
            invalidateSelf();
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f64612f != z10) {
            this.f64612f = z10;
            invalidateSelf();
        }
        float fRound = Math.round(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
        if (fRound != this.f64611e) {
            this.f64611e = fRound;
            invalidateSelf();
        }
        this.f64614h = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f64609c = Math.round(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
        this.f64608b = Math.round(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        this.f64610d = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float a(float f10, float f11, float f12) {
        return P.a(f11, f10, f12, f10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i10 = this.f64617k;
        boolean z10 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? getLayoutDirection() == 0 : getLayoutDirection() == 1))) {
            z10 = true;
        }
        float f10 = this.f64608b;
        float fA = a(this.f64609c, (float) Math.sqrt(f10 * f10 * 2.0f), this.f64615i);
        float fA2 = a(this.f64609c, this.f64610d, this.f64615i);
        float fRound = Math.round(a(0.0f, this.f64616j, this.f64615i));
        float fA3 = a(0.0f, l, this.f64615i);
        float fA4 = a(z10 ? 0.0f : -180.0f, z10 ? 180.0f : 0.0f, this.f64615i);
        double d10 = fA;
        double d11 = fA3;
        boolean z11 = z10;
        float fRound2 = Math.round(Math.cos(d11) * d10);
        float fRound3 = Math.round(Math.sin(d11) * d10);
        Path path = this.f64613g;
        path.rewind();
        float f11 = this.f64611e;
        Paint paint = this.f64607a;
        float fA5 = a(paint.getStrokeWidth() + f11, -this.f64616j, this.f64615i);
        float f12 = (-fA2) / 2.0f;
        path.moveTo(f12 + fRound, 0.0f);
        path.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        path.moveTo(f12, fA5);
        path.rLineTo(fRound2, fRound3);
        path.moveTo(f12, -fA5);
        path.rLineTo(fRound2, -fRound3);
        path.close();
        canvas.save();
        float strokeWidth = paint.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f13 = this.f64611e;
        canvas.translate(bounds.centerX(), (strokeWidth * 1.5f) + f13 + ((((int) (fHeight - (f13 * 2.0f))) / 4) * 2));
        if (this.f64612f) {
            canvas.rotate(fA4 * (z11 ? -1 : 1));
        } else if (z11) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f64614h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f64614h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Paint paint = this.f64607a;
        if (i10 != paint.getAlpha()) {
            paint.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f64607a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f10) {
        if (this.f64615i != f10) {
            this.f64615i = f10;
            invalidateSelf();
        }
    }
}
