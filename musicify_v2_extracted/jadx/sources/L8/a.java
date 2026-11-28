package L8;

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
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f11626q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f11627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BitmapShader f11631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f11632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f11633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f11634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f11635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f11636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11637k;
    public final float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11638m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f11639n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final RectF f11640o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final RectF f11641p;

    public a(Bitmap bitmap, Resources resources, boolean z10) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f11631e = new BitmapShader(bitmap, tileMode, tileMode);
        this.f11632f = new Matrix();
        this.f11633g = new Paint(3);
        Paint paint = new Paint(1);
        this.f11634h = paint;
        Paint paint2 = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(resources.getColor(R.color.rounded_image_stroke_color));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(resources.getColor(R.color.artwork_background_color));
        this.f11628b = resources.getDisplayMetrics().densityDpi;
        paint.setStrokeWidth(resources.getDimension(R.dimen.image_border_stroke_width));
        this.l = paint.getStrokeWidth() / 2.0f;
        float dimension = resources.getDimension(R.dimen.corner_radius_s);
        this.f11635i = dimension;
        this.f11637k = z10;
        if (z10) {
            this.f11636j = Math.min(this.f11629c, this.f11630d) / 2.0f;
        } else {
            this.f11636j = dimension;
        }
        a(bitmap);
        this.f11638m = true;
        this.f11639n = new Rect();
        this.f11640o = new RectF();
        this.f11641p = new RectF();
        SystemClock.uptimeMillis();
    }

    public final void a(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f11627a = bitmap;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.f11631e = bitmapShader;
        this.f11633g.setShader(bitmapShader);
        int i10 = this.f11628b;
        this.f11629c = bitmap.getScaledWidth(i10);
        this.f11630d = bitmap.getScaledHeight(i10);
        SystemClock.uptimeMillis();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.f11627a;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        setAlpha(255);
        boolean z10 = this.f11638m;
        RectF rectF = this.f11641p;
        RectF rectF2 = this.f11640o;
        if (z10) {
            Rect bounds = getBounds();
            boolean z11 = this.f11637k;
            Rect rect = this.f11639n;
            if (z11) {
                int iMin = Math.min(this.f11629c, this.f11630d);
                Gravity.apply(BR.duration, iMin, iMin, bounds, rect);
                int iMin2 = Math.min(rect.width(), rect.height());
                rect.inset(Math.max(0, (rect.width() - iMin2) / 2), Math.max(0, (rect.height() - iMin2) / 2));
                this.f11636j = iMin2 * 0.5f;
            } else {
                Gravity.apply(BR.duration, this.f11629c, this.f11630d, bounds, rect);
            }
            rectF2.set(rect);
            rectF.set(rect);
            float f10 = this.l;
            rectF.inset(f10, f10);
            this.f11638m = false;
        }
        Matrix matrix = this.f11632f;
        matrix.setTranslate(rectF2.left, rectF2.top);
        matrix.preScale(rectF2.width() / this.f11627a.getWidth(), rectF2.height() / this.f11627a.getHeight());
        this.f11631e.setLocalMatrix(matrix);
        Paint paint = this.f11633g;
        paint.setShader(this.f11631e);
        float f11 = this.f11636j;
        canvas.drawRoundRect(rectF2, f11, f11, paint);
        float f12 = this.f11636j;
        canvas.drawRoundRect(rectF, f12, f12, this.f11634h);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f11633g.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f11630d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f11629c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f11638m = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        Paint paint = this.f11633g;
        if (i10 != paint.getAlpha()) {
            paint.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f11633g.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z10) {
        this.f11633g.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z10) {
        this.f11633g.setFilterBitmap(z10);
        invalidateSelf();
    }
}
