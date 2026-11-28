package com.apple.android.music.player;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.lifecycle.C2916n;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.google.android.renderscript.Toolkit;
import java.util.HashMap;
import p202ja.C5143u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LyricsBackgroundLayerView extends View {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final float f46044b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final float f46045c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final Bitmap f46046d0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final ValueAnimator f46047H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ValueAnimator f46048L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final ValueAnimator f46049M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f46050Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f46051T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f46052U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f46053V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f46054W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f46055a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f46056a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bitmap f46057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap f46058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f46059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bitmap f46060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BitmapShader f46061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f46062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BitmapShader f46063h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f46064j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix f46065k;
    public Path l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float[] f46066x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ValueAnimator f46067y;

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        int i10 = AppleMusicApplication.a.a().getResources().getConfiguration().densityDpi;
        f46044b0 = i10 >= 420 ? 24.0f : 16.0f;
        f46045c0 = i10 >= 420 ? 72.0f : 48.0f;
        f46046d0 = Bitmap.createBitmap(new int[]{-16777216}, 1, 1, Bitmap.Config.ARGB_8888);
    }

    public LyricsBackgroundLayerView(Context context) {
        this(context, null);
    }

    public static Pair<Bitmap, Canvas> a(Bitmap bitmap, Canvas canvas, int... iArr) {
        for (int i10 : iArr) {
            Paint paint = new Paint(7);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(i10);
            canvas.drawPaint(paint);
        }
        return new Pair<>(bitmap, canvas);
    }

    public static Bitmap b(Bitmap bitmap, int i10, int i11, long j10, Context context) {
        Thread.currentThread().getName();
        float f10 = f46044b0;
        int iRound = Math.round((i10 * 1.3f) / f10);
        int iRound2 = Math.round((i11 * 1.3f) / f10);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRound, iRound2, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float fRound = Math.round(Math.max(iRound, iRound2) * 1.3f);
        float height = fRound / bitmap.getHeight();
        float f11 = iRound;
        float f12 = (-(fRound - f11)) / 2.0f;
        float f13 = iRound2;
        float f14 = (-(fRound - f13)) / 2.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -360.0f);
        valueAnimatorOfFloat.setDuration(120000L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setRepeatCount(-1);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 360.0f);
        valueAnimatorOfFloat2.setDuration(90000L);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.setRepeatCount(-1);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 360.0f);
        valueAnimatorOfFloat3.setDuration(70000L);
        valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat3.setRepeatCount(-1);
        valueAnimatorOfFloat.setCurrentPlayTime(j10);
        float fFloatValue = ((Float) valueAnimatorOfFloat.getAnimatedValue()).floatValue();
        Matrix matrix = new Matrix();
        matrix.setScale(height, height);
        float f15 = fRound / 2.0f;
        matrix.postRotate(fFloatValue, f15, f15);
        matrix.postTranslate(f12, f14);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(2.5f);
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        Paint paint = new Paint(7);
        paint.setColorFilter(colorMatrixColorFilter);
        canvas.drawBitmap(bitmap, matrix, paint);
        valueAnimatorOfFloat2.setCurrentPlayTime(j10);
        float fFloatValue2 = ((Float) valueAnimatorOfFloat2.getAnimatedValue()).floatValue();
        Matrix matrix2 = new Matrix();
        matrix2.setScale(height, height);
        matrix2.postRotate(fFloatValue2, f15, f15);
        matrix2.postTranslate(f12, f14);
        matrix2.postTranslate((-0.95f) * f11, (-0.7f) * f13);
        canvas.drawBitmap(bitmap, matrix2, paint);
        valueAnimatorOfFloat3.setCurrentPlayTime(j10);
        float fFloatValue3 = ((Float) valueAnimatorOfFloat3.getAnimatedValue()).floatValue();
        Matrix matrix3 = new Matrix();
        matrix3.setScale(height, height);
        matrix3.postRotate(fFloatValue3, f15, f15);
        matrix3.postTranslate(f12, f14);
        matrix3.postTranslate(f11 * (-0.5f), f13 * 0.7f);
        matrix3.postRotate(fFloatValue3, f11 / 2.0f, f13 / 2.0f);
        canvas.drawBitmap(bitmap, matrix3, paint);
        Pair pair = new Pair(bitmapCreateBitmap, canvas);
        Pair<Bitmap, Canvas> pairA = a((Bitmap) pair.first, (Canvas) pair.second, context.getColor(R.color.lyrics_bg_layer_black_scrim), context.getColor(R.color.lyrics_bg_layer_white_scrim));
        Toolkit toolkit = Toolkit.f55374a;
        Bitmap inputBitmap = (Bitmap) pairA.first;
        kotlin.jvm.internal.l.g(inputBitmap, "inputBitmap");
        Bitmap bitmapA = Toolkit.a(toolkit, inputBitmap, 25);
        float width = bitmapA.getWidth();
        float height2 = bitmapA.getHeight();
        Matrix matrix4 = new Matrix();
        matrix4.setScale(f10, f10);
        Matrix matrix5 = new Matrix(matrix4);
        matrix5.preTranslate((-(width - (width / 1.3f))) / 2.0f, (-(height2 - (height2 / 1.3f))) / 2.0f);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i10, i11, config);
        new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapA, matrix5, new Paint(7));
        return bitmapCreateBitmap2;
    }

    public final void c(boolean z10) {
        this.f46052U = z10;
        if (z10) {
            d();
        } else {
            e();
            invalidate();
        }
    }

    public final void d() {
        if (this.f46047H.isStarted()) {
            this.f46047H.pause();
            this.f46048L.pause();
            this.f46049M.pause();
        }
    }

    public final void e() {
        if (this.f46047H.isStarted() && this.f46047H.isPaused()) {
            this.f46047H.resume();
            this.f46048L.resume();
            this.f46049M.resume();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (!this.f46053V || this.f46067y.isStarted()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        HashMap map = this.f46059d;
        for (Pair pair : map.values()) {
            ((Bitmap) pair.first).recycle();
            ((Bitmap) pair.second).recycle();
        }
        map.clear();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmapA;
        Bitmap bitmap3 = this.f46057b;
        if (bitmap3 == null || bitmap3.isRecycled() || getWidth() == 0 || getHeight() == 0) {
            this.f46067y.cancel();
            this.f46047H.cancel();
            this.f46048L.cancel();
            this.f46049M.cancel();
            return;
        }
        BitmapShader bitmapShader = this.f46061f;
        Bitmap bitmap4 = f46046d0;
        if (bitmapShader == null || (this.f46047H.isStarted() && !this.f46047H.isPaused())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap bitmap5 = this.f46057b;
            float f10 = this.f46056a0;
            float f11 = this.f46054W;
            int iRound = Math.round((getWidth() * 1.3f) / f11);
            int iRound2 = Math.round((getHeight() * 1.3f) / f11);
            Pair pair = new Pair(Integer.valueOf(iRound), Integer.valueOf(iRound2));
            HashMap map = this.f46059d;
            if (map.containsKey(pair)) {
                Pair pair2 = (Pair) map.get(pair);
                bitmap2 = (Bitmap) pair2.first;
                bitmap = (Bitmap) pair2.second;
            } else {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRound, iRound2, config);
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iRound, iRound2, config);
                map.put(pair, new Pair(bitmapCreateBitmap, bitmapCreateBitmap2));
                bitmap = bitmapCreateBitmap2;
                bitmap2 = bitmapCreateBitmap;
            }
            if (this.f46060e != bitmap2) {
                bitmap = bitmap2;
            }
            this.f46060e = bitmap;
            Canvas canvas2 = new Canvas(this.f46060e);
            float fRound = Math.round(Math.max(iRound, iRound2) * 1.3f);
            float height = fRound / bitmap5.getHeight();
            float f12 = iRound;
            float f13 = (-(fRound - f12)) / 2.0f;
            float f14 = iRound2;
            float f15 = (-(fRound - f14)) / 2.0f;
            float fFloatValue = this.f46047H.isStarted() ? ((Float) this.f46047H.getAnimatedValue()).floatValue() : 0.0f;
            Matrix matrix = new Matrix();
            matrix.setScale(height, height);
            float f16 = fRound / 2.0f;
            matrix.postRotate(fFloatValue, f16, f16);
            matrix.postTranslate(f13, f15);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(f10);
            ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
            Paint paint = new Paint(7);
            paint.setColorFilter(colorMatrixColorFilter);
            canvas2.drawBitmap(bitmap5, matrix, paint);
            float fFloatValue2 = this.f46048L.isStarted() ? ((Float) this.f46048L.getAnimatedValue()).floatValue() : 0.0f;
            Matrix matrix2 = new Matrix();
            matrix2.setScale(height, height);
            matrix2.postRotate(fFloatValue2, f16, f16);
            matrix2.postTranslate(f13, f15);
            matrix2.postTranslate((-0.95f) * f12, (-0.7f) * f14);
            canvas2.drawBitmap(bitmap5, matrix2, paint);
            float fFloatValue3 = this.f46049M.isStarted() ? ((Float) this.f46049M.getAnimatedValue()).floatValue() : 0.0f;
            Matrix matrix3 = new Matrix();
            matrix3.setScale(height, height);
            matrix3.postRotate(fFloatValue3, f16, f16);
            matrix3.postTranslate(f13, f15);
            matrix3.postTranslate((-0.5f) * f12, 0.7f * f14);
            matrix3.postRotate(fFloatValue3, f12 / 2.0f, f14 / 2.0f);
            canvas2.drawBitmap(bitmap5, matrix3, paint);
            Pair pair3 = new Pair(this.f46060e, canvas2);
            if (this.f46050Q) {
                Bitmap bitmap6 = (Bitmap) pair3.first;
                Canvas canvas3 = (Canvas) pair3.second;
                float[] fArr = this.f46066x;
                int width = bitmap6.getWidth();
                int height2 = bitmap6.getHeight();
                float[] fArr2 = new float[72];
                int i10 = 0;
                while (true) {
                    if (i10 > 5) {
                        break;
                    }
                    int i11 = 0;
                    for (int i12 = 5; i11 <= i12; i12 = 5) {
                        int i13 = (i11 * 2) + (i10 * 12);
                        int i14 = i13 + 1;
                        fArr2[i13] = fArr[i13] * width;
                        fArr2[i14] = fArr[i14] * height2;
                        float f17 = fArr[i13];
                        float f18 = fArr2[i13];
                        float f19 = fArr[i14];
                        i11++;
                    }
                    i10++;
                }
                canvas3.drawBitmapMesh(bitmap6, 5, 5, fArr2, 0, null, 0, null);
                pair3 = new Pair(bitmap6, canvas3);
            }
            if (this.f46057b != bitmap4) {
                Pair<Bitmap, Canvas> pairA = a((Bitmap) pair3.first, (Canvas) pair3.second, getContext().getColor(R.color.lyrics_bg_layer_black_scrim), getContext().getColor(R.color.lyrics_bg_layer_white_scrim));
                Toolkit toolkit = Toolkit.f55374a;
                Bitmap inputBitmap = (Bitmap) pairA.first;
                kotlin.jvm.internal.l.g(inputBitmap, "inputBitmap");
                bitmapA = Toolkit.a(toolkit, inputBitmap, 25);
            } else {
                bitmapA = (Bitmap) pair3.first;
            }
            float width2 = bitmapA.getWidth();
            float height3 = bitmapA.getHeight();
            Matrix matrix4 = new Matrix(this.f46065k);
            matrix4.preTranslate((-(width2 - (width2 / 1.3f))) / 2.0f, (-(height3 - (height3 / 1.3f))) / 2.0f);
            Shader.TileMode tileMode = Shader.TileMode.MIRROR;
            BitmapShader bitmapShader2 = new BitmapShader(bitmapA, tileMode, tileMode);
            bitmapShader2.setLocalMatrix(matrix4);
            this.f46061f = bitmapShader2;
            if (!this.f46050Q && this.f46047H.isStarted() && !this.f46047H.isPaused()) {
                if (System.currentTimeMillis() - jCurrentTimeMillis > 15) {
                    this.f46051T++;
                } else {
                    this.f46051T = 0;
                }
                if (this.f46051T > 3) {
                    post(new N(this));
                }
            }
            this.f46062g.setShader(this.f46061f);
        }
        if (this.f46063h != null) {
            canvas.drawPath(this.l, this.f46064j);
        }
        canvas.drawPath(this.l, this.f46062g);
        if (this.f46067y.isStarted()) {
            this.f46062g.setAlpha((int) ((1.0f - ((Float) this.f46067y.getAnimatedValue()).floatValue()) * 255.0f));
            postInvalidateDelayed(42L);
            return;
        }
        if (this.f46047H.isStarted()) {
            if (this.f46047H.isPaused()) {
                return;
            }
            postInvalidateDelayed(42L);
            return;
        }
        this.f46064j.setAlpha(255);
        this.f46062g.setAlpha(255);
        Bitmap bitmap7 = this.f46058c;
        if (bitmap7 != null) {
            this.f46058c = null;
            setArtwork(bitmap7);
            return;
        }
        if (this.f46050Q || this.f46052U || this.f46057b == bitmap4) {
            return;
        }
        this.f46047H.end();
        this.f46048L.end();
        this.f46049M.end();
        this.f46047H.start();
        this.f46048L.start();
        this.f46049M.start();
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Path path = new Path();
        this.l = path;
        float f10 = this.f46055a;
        path.addRoundRect(new RectF(0.0f, 0.0f, i10, i11), new float[]{f10, f10, f10, f10, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        Bitmap bitmap = this.f46058c;
        if (bitmap != null) {
            this.f46058c = null;
            setArtwork(bitmap);
        } else {
            Bitmap bitmap2 = this.f46057b;
            if (bitmap2 != null) {
                setArtwork(bitmap2);
            }
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 != 0) {
            d();
        } else {
            e();
            invalidate();
        }
    }

    public void setArtwork(Bitmap bitmap) {
        if (this.f46067y.isStarted()) {
            Bitmap bitmap2 = this.f46058c;
            if (bitmap == bitmap2 || bitmap == null || !bitmap.sameAs(bitmap2)) {
                this.f46058c = bitmap;
                return;
            }
            return;
        }
        Bitmap bitmap3 = this.f46057b;
        if (bitmap != bitmap3 && bitmap != null && bitmap.sameAs(bitmap3)) {
            if (this.f46047H.isStarted()) {
                return;
            }
            invalidate();
            return;
        }
        this.f46067y.cancel();
        this.f46047H.cancel();
        this.f46048L.cancel();
        this.f46049M.cancel();
        this.f46057b = bitmap;
        this.f46058c = null;
        BitmapShader bitmapShader = this.f46061f;
        this.f46063h = bitmapShader;
        this.f46064j.setShader(bitmapShader);
        this.f46061f = null;
        this.f46066x = EnumC3971v0.a();
        this.f46067y.start();
        this.f46062g.setAlpha(0);
        this.f46051T = 0;
        this.f46050Q = false;
        invalidate();
    }

    public void setReducedEffects(boolean z10) {
        float f10;
        float f11;
        if (z10) {
            f10 = f46045c0;
            f11 = 3.5f;
        } else {
            f10 = f46044b0;
            f11 = 2.5f;
        }
        if (f10 == this.f46054W && f11 == this.f46056a0) {
            return;
        }
        d();
        this.f46054W = f10;
        this.f46056a0 = f11;
        this.f46065k.reset();
        Matrix matrix = this.f46065k;
        float f12 = this.f46054W;
        matrix.setScale(f12, f12);
        Bitmap bitmap = this.f46058c;
        if (bitmap != null) {
            this.f46058c = null;
            setArtwork(bitmap);
        } else {
            Bitmap bitmap2 = this.f46057b;
            if (bitmap2 != null) {
                setArtwork(bitmap2);
            }
        }
    }

    public void setSkipInvalidate(boolean z10) {
        this.f46053V = z10;
        if (z10) {
            return;
        }
        invalidate();
    }

    public void setViewLifecycleOwner(androidx.lifecycle.C c10) {
        C2916n.b(C5143u0.k(), null, 3).observe(c10, new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.player.LyricsBackgroundLayerView.2
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                float f10 = bool.booleanValue() ? 2.1f : 1.0f;
                LyricsBackgroundLayerView.this.f46047H.setDuration(Math.round(120000.0f * f10));
                LyricsBackgroundLayerView.this.f46048L.setDuration(Math.round(90000.0f * f10));
                LyricsBackgroundLayerView.this.f46049M.setDuration(Math.round(f10 * 70000.0f));
            }
        });
    }

    public LyricsBackgroundLayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LyricsBackgroundLayerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, 0);
        this.f46055a = getContext().getResources().getDimension(R.dimen.player_sheet_corner_radius);
        this.f46059d = new HashMap();
        this.f46050Q = false;
        this.f46051T = 0;
        float f10 = f46044b0;
        this.f46054W = f10;
        this.f46056a0 = 2.5f;
        Matrix matrix = new Matrix();
        this.f46065k = matrix;
        matrix.setScale(f10, f10);
        this.f46062g = new Paint(7);
        this.f46064j = new Paint(7);
        this.f46062g.setAlpha(0);
        this.f46064j.setAlpha(255);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f46067y = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.f46067y.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.3f, 1.0f));
        this.f46067y.addListener(new M(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, -360.0f);
        this.f46047H = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(120000L);
        this.f46047H.setInterpolator(new LinearInterpolator());
        this.f46047H.setRepeatCount(-1);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.f46048L = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(90000L);
        this.f46048L.setInterpolator(new LinearInterpolator());
        this.f46048L.setRepeatCount(-1);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.f46049M = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(70000L);
        this.f46049M.setInterpolator(new LinearInterpolator());
        this.f46049M.setRepeatCount(-1);
    }
}
