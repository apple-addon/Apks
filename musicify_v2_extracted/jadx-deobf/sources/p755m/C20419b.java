package p755m;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.apple.android.music.R;
import p177I6.C2282P;
import p701j.C19253a;

/* JADX INFO: renamed from: m.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C20419b extends Drawable {

    /* JADX INFO: renamed from: l */
    public static final float f66254l = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a */
    public final Paint f66255a;

    /* JADX INFO: renamed from: b */
    public final float f66256b;

    /* JADX INFO: renamed from: c */
    public float f66257c;

    /* JADX INFO: renamed from: d */
    public final float f66258d;

    /* JADX INFO: renamed from: e */
    public final float f66259e;

    /* JADX INFO: renamed from: f */
    public final boolean f66260f;

    /* JADX INFO: renamed from: g */
    public final Path f66261g;

    /* JADX INFO: renamed from: h */
    public final int f66262h;

    /* JADX INFO: renamed from: i */
    public float f66263i;

    /* JADX INFO: renamed from: j */
    public final float f66264j;

    /* JADX INFO: renamed from: k */
    public final int f66265k;

    public C20419b(Context context) {
        Paint paint = new Paint();
        this.f66255a = paint;
        this.f66261g = new Path();
        this.f66265k = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, C19253a.f61525n, R.attr.drawerArrowStyle, R.style.Base_Widget_AppCompat_DrawerArrowToggle);
        int color = typedArrayObtainStyledAttributes.getColor(3, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            this.f66264j = (float) (Math.cos(f66254l) * ((double) (dimension / 2.0f)));
            invalidateSelf();
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f66260f != z10) {
            this.f66260f = z10;
            invalidateSelf();
        }
        float fRound = Math.round(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
        if (fRound != this.f66259e) {
            this.f66259e = fRound;
            invalidateSelf();
        }
        this.f66262h = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f66257c = Math.round(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
        this.f66256b = Math.round(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        this.f66258d = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public static float m26931a(float f10, float f11, float f12) {
        return C2282P.m3637a(f11, f10, f12, f10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i10 = this.f66265k;
        boolean z10 = false;
        if (i10 != 0 && (i10 == 1 || (i10 == 3 ? getLayoutDirection() == 0 : getLayoutDirection() == 1))) {
            z10 = true;
        }
        float f10 = this.f66256b;
        float fM26931a = m26931a(this.f66257c, (float) Math.sqrt(f10 * f10 * 2.0f), this.f66263i);
        float fM26931a2 = m26931a(this.f66257c, this.f66258d, this.f66263i);
        float fRound = Math.round(m26931a(0.0f, this.f66264j, this.f66263i));
        float fM26931a3 = m26931a(0.0f, f66254l, this.f66263i);
        float fM26931a4 = m26931a(z10 ? 0.0f : -180.0f, z10 ? 180.0f : 0.0f, this.f66263i);
        double d10 = fM26931a;
        double d11 = fM26931a3;
        boolean z11 = z10;
        float fRound2 = Math.round(Math.cos(d11) * d10);
        float fRound3 = Math.round(Math.sin(d11) * d10);
        Path path = this.f66261g;
        path.rewind();
        float f11 = this.f66259e;
        Paint paint = this.f66255a;
        float fM26931a5 = m26931a(paint.getStrokeWidth() + f11, -this.f66264j, this.f66263i);
        float f12 = (-fM26931a2) / 2.0f;
        path.moveTo(f12 + fRound, 0.0f);
        path.rLineTo(fM26931a2 - (fRound * 2.0f), 0.0f);
        path.moveTo(f12, fM26931a5);
        path.rLineTo(fRound2, fRound3);
        path.moveTo(f12, -fM26931a5);
        path.rLineTo(fRound2, -fRound3);
        path.close();
        canvas.save();
        float strokeWidth = paint.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f13 = this.f66259e;
        canvas.translate(bounds.centerX(), (strokeWidth * 1.5f) + f13 + ((((int) (fHeight - (f13 * 2.0f))) / 4) * 2));
        if (this.f66260f) {
            canvas.rotate(fM26931a4 * (z11 ? -1 : 1));
        } else if (z11) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f66262h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f66262h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Paint paint = this.f66255a;
        if (i10 != paint.getAlpha()) {
            paint.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f66255a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f10) {
        if (this.f66263i != f10) {
            this.f66263i = f10;
            invalidateSelf();
        }
    }
}
