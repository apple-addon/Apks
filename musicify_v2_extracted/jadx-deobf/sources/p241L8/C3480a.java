package p241L8;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.Gravity;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: L8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3480a extends Drawable {

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ int f11760q = 0;

    /* JADX INFO: renamed from: a */
    public Bitmap f11761a;

    /* JADX INFO: renamed from: b */
    public final int f11762b;

    /* JADX INFO: renamed from: c */
    public int f11763c;

    /* JADX INFO: renamed from: d */
    public int f11764d;

    /* JADX INFO: renamed from: e */
    public BitmapShader f11765e;

    /* JADX INFO: renamed from: f */
    public final Matrix f11766f;

    /* JADX INFO: renamed from: g */
    public final Paint f11767g;

    /* JADX INFO: renamed from: h */
    public final Paint f11768h;

    /* JADX INFO: renamed from: i */
    public final float f11769i;

    /* JADX INFO: renamed from: j */
    public float f11770j;

    /* JADX INFO: renamed from: k */
    public boolean f11771k;

    /* JADX INFO: renamed from: l */
    public final float f11772l;

    /* JADX INFO: renamed from: m */
    public boolean f11773m;

    /* JADX INFO: renamed from: n */
    public final Rect f11774n;

    /* JADX INFO: renamed from: o */
    public final RectF f11775o;

    /* JADX INFO: renamed from: p */
    public final RectF f11776p;

    public C3480a(Bitmap bitmap, Resources resources, boolean z10) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f11765e = new BitmapShader(bitmap, tileMode, tileMode);
        this.f11766f = new Matrix();
        this.f11767g = new Paint(3);
        Paint paint = new Paint(1);
        this.f11768h = paint;
        Paint paint2 = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(resources.getColor(R.color.rounded_image_stroke_color));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(resources.getColor(R.color.artwork_background_color));
        this.f11762b = resources.getDisplayMetrics().densityDpi;
        paint.setStrokeWidth(resources.getDimension(R.dimen.image_border_stroke_width));
        this.f11772l = paint.getStrokeWidth() / 2.0f;
        float dimension = resources.getDimension(R.dimen.corner_radius_s);
        this.f11769i = dimension;
        this.f11771k = z10;
        if (z10) {
            this.f11770j = Math.min(this.f11763c, this.f11764d) / 2.0f;
        } else {
            this.f11770j = dimension;
        }
        m5407a(bitmap);
        this.f11773m = true;
        this.f11774n = new Rect();
        this.f11775o = new RectF();
        this.f11776p = new RectF();
        SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public final void m5407a(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f11761a = bitmap;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.f11765e = bitmapShader;
        this.f11767g.setShader(bitmapShader);
        int i10 = this.f11762b;
        this.f11763c = bitmap.getScaledWidth(i10);
        this.f11764d = bitmap.getScaledHeight(i10);
        SystemClock.uptimeMillis();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.f11761a;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        setAlpha(255);
        boolean z10 = this.f11773m;
        RectF rectF = this.f11776p;
        RectF rectF2 = this.f11775o;
        if (z10) {
            Rect bounds = getBounds();
            boolean z11 = this.f11771k;
            Rect rect = this.f11774n;
            if (z11) {
                int iMin = Math.min(this.f11763c, this.f11764d);
                Gravity.apply(C13449BR.duration, iMin, iMin, bounds, rect);
                int iMin2 = Math.min(rect.width(), rect.height());
                rect.inset(Math.max(0, (rect.width() - iMin2) / 2), Math.max(0, (rect.height() - iMin2) / 2));
                this.f11770j = iMin2 * 0.5f;
            } else {
                Gravity.apply(C13449BR.duration, this.f11763c, this.f11764d, bounds, rect);
            }
            rectF2.set(rect);
            rectF.set(rect);
            float f10 = this.f11772l;
            rectF.inset(f10, f10);
            this.f11773m = false;
        }
        Matrix matrix = this.f11766f;
        matrix.setTranslate(rectF2.left, rectF2.top);
        matrix.preScale(rectF2.width() / this.f11761a.getWidth(), rectF2.height() / this.f11761a.getHeight());
        this.f11765e.setLocalMatrix(matrix);
        Paint paint = this.f11767g;
        paint.setShader(this.f11765e);
        float f11 = this.f11770j;
        canvas.drawRoundRect(rectF2, f11, f11, paint);
        float f12 = this.f11770j;
        canvas.drawRoundRect(rectF, f12, f12, this.f11768h);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f11767g.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f11764d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f11763c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f11773m = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Paint paint = this.f11767g;
        if (i10 != paint.getAlpha()) {
            paint.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f11767g.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z10) {
        this.f11767g.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z10) {
        this.f11767g.setFilterBitmap(z10);
        invalidateSelf();
    }
}
