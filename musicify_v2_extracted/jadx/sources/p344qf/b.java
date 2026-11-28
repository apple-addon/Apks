package p344qf;

import Bf.c;
import Bf.j;
import Bf.k;
import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f74303b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f74309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f74310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f74311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f74312k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f74313m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public j f74315o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f74316p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f74302a = k.a.f1381a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f74304c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f74305d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f74306e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f74307f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f74308g = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f74314n = true;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Drawable.ConstantState {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return b.this;
        }
    }

    public b(j jVar) {
        this.f74315o = jVar;
        Paint paint = new Paint(1);
        this.f74303b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10 = this.f74314n;
        Paint paint = this.f74303b;
        Rect rect = this.f74305d;
        if (z10) {
            copyBounds(rect);
            float fHeight = this.f74309h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{p272n2.a.g(this.f74310i, this.f74313m), p272n2.a.g(this.f74311j, this.f74313m), p272n2.a.g(p272n2.a.i(this.f74311j, 0), this.f74313m), p272n2.a.g(p272n2.a.i(this.l, 0), this.f74313m), p272n2.a.g(this.l, this.f74313m), p272n2.a.g(this.f74312k, this.f74313m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f74314n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f74306e;
        rectF.set(rect);
        c cVar = this.f74315o.f1352e;
        RectF rectF2 = this.f74307f;
        rectF2.set(getBounds());
        float fMin = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        j jVar = this.f74315o;
        rectF2.set(getBounds());
        if (jVar.f(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f74308g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f74309h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public final void getOutline(Outline outline) {
        j jVar = this.f74315o;
        RectF rectF = this.f74307f;
        rectF.set(getBounds());
        if (jVar.f(rectF)) {
            c cVar = this.f74315o.f1352e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.f74305d;
        copyBounds(rect);
        RectF rectF2 = this.f74306e;
        rectF2.set(rect);
        j jVar2 = this.f74315o;
        Path path = this.f74304c;
        this.f74302a.a(jVar2, 1.0f, rectF2, null, path);
        p284nf.a.C0780a.a(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        j jVar = this.f74315o;
        RectF rectF = this.f74307f;
        rectF.set(getBounds());
        if (!jVar.f(rectF)) {
            return true;
        }
        int iRound = Math.round(this.f74309h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f74316p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f74314n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f74316p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f74313m)) != this.f74313m) {
            this.f74314n = true;
            this.f74313m = colorForState;
        }
        if (this.f74314n) {
            invalidateSelf();
        }
        return this.f74314n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f74303b.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f74303b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
