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
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.google.android.renderscript.Toolkit;
import java.util.HashMap;
import kotlin.jvm.internal.C19981l;
import p712ja.C19465u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LyricsBackgroundLayerView extends View {

    /* JADX INFO: renamed from: b0 */
    public static final float f47310b0;

    /* JADX INFO: renamed from: c0 */
    public static final float f47311c0;

    /* JADX INFO: renamed from: d0 */
    public static final Bitmap f47312d0;

    /* JADX INFO: renamed from: H */
    public final ValueAnimator f47313H;

    /* JADX INFO: renamed from: L */
    public final ValueAnimator f47314L;

    /* JADX INFO: renamed from: M */
    public final ValueAnimator f47315M;

    /* JADX INFO: renamed from: Q */
    public boolean f47316Q;

    /* JADX INFO: renamed from: T */
    public int f47317T;

    /* JADX INFO: renamed from: U */
    public boolean f47318U;

    /* JADX INFO: renamed from: V */
    public boolean f47319V;

    /* JADX INFO: renamed from: W */
    public float f47320W;

    /* JADX INFO: renamed from: a */
    public final float f47321a;

    /* JADX INFO: renamed from: a0 */
    public float f47322a0;

    /* JADX INFO: renamed from: b */
    public Bitmap f47323b;

    /* JADX INFO: renamed from: c */
    public Bitmap f47324c;

    /* JADX INFO: renamed from: d */
    public final HashMap f47325d;

    /* JADX INFO: renamed from: e */
    public Bitmap f47326e;

    /* JADX INFO: renamed from: f */
    public BitmapShader f47327f;

    /* JADX INFO: renamed from: g */
    public final Paint f47328g;

    /* JADX INFO: renamed from: h */
    public BitmapShader f47329h;

    /* JADX INFO: renamed from: j */
    public final Paint f47330j;

    /* JADX INFO: renamed from: k */
    public final Matrix f47331k;

    /* JADX INFO: renamed from: l */
    public Path f47332l;

    /* JADX INFO: renamed from: x */
    public float[] f47333x;

    /* JADX INFO: renamed from: y */
    public final ValueAnimator f47334y;

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        int i10 = AppleMusicApplication.C10541a.m15193a().getResources().getConfiguration().densityDpi;
        f47310b0 = i10 >= 420 ? 24.0f : 16.0f;
        f47311c0 = i10 >= 420 ? 72.0f : 48.0f;
        f47312d0 = Bitmap.createBitmap(new int[]{-16777216}, 1, 1, Bitmap.Config.ARGB_8888);
    }

    public LyricsBackgroundLayerView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static Pair<Bitmap, Canvas> m17252a(Bitmap bitmap, Canvas canvas, int... iArr) {
        for (int i10 : iArr) {
            Paint paint = new Paint(7);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(i10);
            canvas.drawPaint(paint);
        }
        return new Pair<>(bitmap, canvas);
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m17253b(Bitmap bitmap, int i10, int i11, long j10, Context context) {
        Thread.currentThread().getName();
        float f10 = f47310b0;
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
        Pair<Bitmap, Canvas> pairM17252a = m17252a((Bitmap) pair.first, (Canvas) pair.second, context.getColor(R.color.lyrics_bg_layer_black_scrim), context.getColor(R.color.lyrics_bg_layer_white_scrim));
        Toolkit toolkit = Toolkit.f56847a;
        Bitmap inputBitmap = (Bitmap) pairM17252a.first;
        C19981l.m26525g(inputBitmap, "inputBitmap");
        Bitmap bitmapM22596a = Toolkit.m22596a(toolkit, inputBitmap, 25);
        float width = bitmapM22596a.getWidth();
        float height2 = bitmapM22596a.getHeight();
        Matrix matrix4 = new Matrix();
        matrix4.setScale(f10, f10);
        Matrix matrix5 = new Matrix(matrix4);
        matrix5.preTranslate((-(width - (width / 1.3f))) / 2.0f, (-(height2 - (height2 / 1.3f))) / 2.0f);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i10, i11, config);
        new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapM22596a, matrix5, new Paint(7));
        return bitmapCreateBitmap2;
    }

    /* JADX INFO: renamed from: c */
    public final void m17254c(boolean z10) {
        this.f47318U = z10;
        if (z10) {
            m17255d();
        } else {
            m17256e();
            invalidate();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m17255d() {
        if (this.f47313H.isStarted()) {
            this.f47313H.pause();
            this.f47314L.pause();
            this.f47315M.pause();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m17256e() {
        if (this.f47313H.isStarted() && this.f47313H.isPaused()) {
            this.f47313H.resume();
            this.f47314L.resume();
            this.f47315M.resume();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (!this.f47319V || this.f47334y.isStarted()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        HashMap map = this.f47325d;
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
        Bitmap bitmapM22596a;
        Bitmap bitmap3 = this.f47323b;
        if (bitmap3 == null || bitmap3.isRecycled() || getWidth() == 0 || getHeight() == 0) {
            this.f47334y.cancel();
            this.f47313H.cancel();
            this.f47314L.cancel();
            this.f47315M.cancel();
            return;
        }
        BitmapShader bitmapShader = this.f47327f;
        Bitmap bitmap4 = f47312d0;
        if (bitmapShader == null || (this.f47313H.isStarted() && !this.f47313H.isPaused())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Bitmap bitmap5 = this.f47323b;
            float f10 = this.f47322a0;
            float f11 = this.f47320W;
            int iRound = Math.round((getWidth() * 1.3f) / f11);
            int iRound2 = Math.round((getHeight() * 1.3f) / f11);
            Pair pair = new Pair(Integer.valueOf(iRound), Integer.valueOf(iRound2));
            HashMap map = this.f47325d;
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
            if (this.f47326e != bitmap2) {
                bitmap = bitmap2;
            }
            this.f47326e = bitmap;
            Canvas canvas2 = new Canvas(this.f47326e);
            float fRound = Math.round(Math.max(iRound, iRound2) * 1.3f);
            float height = fRound / bitmap5.getHeight();
            float f12 = iRound;
            float f13 = (-(fRound - f12)) / 2.0f;
            float f14 = iRound2;
            float f15 = (-(fRound - f14)) / 2.0f;
            float fFloatValue = this.f47313H.isStarted() ? ((Float) this.f47313H.getAnimatedValue()).floatValue() : 0.0f;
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
            float fFloatValue2 = this.f47314L.isStarted() ? ((Float) this.f47314L.getAnimatedValue()).floatValue() : 0.0f;
            Matrix matrix2 = new Matrix();
            matrix2.setScale(height, height);
            matrix2.postRotate(fFloatValue2, f16, f16);
            matrix2.postTranslate(f13, f15);
            matrix2.postTranslate((-0.95f) * f12, (-0.7f) * f14);
            canvas2.drawBitmap(bitmap5, matrix2, paint);
            float fFloatValue3 = this.f47315M.isStarted() ? ((Float) this.f47315M.getAnimatedValue()).floatValue() : 0.0f;
            Matrix matrix3 = new Matrix();
            matrix3.setScale(height, height);
            matrix3.postRotate(fFloatValue3, f16, f16);
            matrix3.postTranslate(f13, f15);
            matrix3.postTranslate((-0.5f) * f12, 0.7f * f14);
            matrix3.postRotate(fFloatValue3, f12 / 2.0f, f14 / 2.0f);
            canvas2.drawBitmap(bitmap5, matrix3, paint);
            Pair pair3 = new Pair(this.f47326e, canvas2);
            if (this.f47316Q) {
                Bitmap bitmap6 = (Bitmap) pair3.first;
                Canvas canvas3 = (Canvas) pair3.second;
                float[] fArr = this.f47333x;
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
            if (this.f47323b != bitmap4) {
                Pair<Bitmap, Canvas> pairM17252a = m17252a((Bitmap) pair3.first, (Canvas) pair3.second, getContext().getColor(R.color.lyrics_bg_layer_black_scrim), getContext().getColor(R.color.lyrics_bg_layer_white_scrim));
                Toolkit toolkit = Toolkit.f56847a;
                Bitmap inputBitmap = (Bitmap) pairM17252a.first;
                C19981l.m26525g(inputBitmap, "inputBitmap");
                bitmapM22596a = Toolkit.m22596a(toolkit, inputBitmap, 25);
            } else {
                bitmapM22596a = (Bitmap) pair3.first;
            }
            float width2 = bitmapM22596a.getWidth();
            float height3 = bitmapM22596a.getHeight();
            Matrix matrix4 = new Matrix(this.f47331k);
            matrix4.preTranslate((-(width2 - (width2 / 1.3f))) / 2.0f, (-(height3 - (height3 / 1.3f))) / 2.0f);
            Shader.TileMode tileMode = Shader.TileMode.MIRROR;
            BitmapShader bitmapShader2 = new BitmapShader(bitmapM22596a, tileMode, tileMode);
            bitmapShader2.setLocalMatrix(matrix4);
            this.f47327f = bitmapShader2;
            if (!this.f47316Q && this.f47313H.isStarted() && !this.f47313H.isPaused()) {
                if (System.currentTimeMillis() - jCurrentTimeMillis > 15) {
                    this.f47317T++;
                } else {
                    this.f47317T = 0;
                }
                if (this.f47317T > 3) {
                    post(new RunnableC13612N(this));
                }
            }
            this.f47328g.setShader(this.f47327f);
        }
        if (this.f47329h != null) {
            canvas.drawPath(this.f47332l, this.f47330j);
        }
        canvas.drawPath(this.f47332l, this.f47328g);
        if (this.f47334y.isStarted()) {
            this.f47328g.setAlpha((int) ((1.0f - ((Float) this.f47334y.getAnimatedValue()).floatValue()) * 255.0f));
            postInvalidateDelayed(42L);
            return;
        }
        if (this.f47313H.isStarted()) {
            if (this.f47313H.isPaused()) {
                return;
            }
            postInvalidateDelayed(42L);
            return;
        }
        this.f47330j.setAlpha(255);
        this.f47328g.setAlpha(255);
        Bitmap bitmap7 = this.f47324c;
        if (bitmap7 != null) {
            this.f47324c = null;
            setArtwork(bitmap7);
            return;
        }
        if (this.f47316Q || this.f47318U || this.f47323b == bitmap4) {
            return;
        }
        this.f47313H.end();
        this.f47314L.end();
        this.f47315M.end();
        this.f47313H.start();
        this.f47314L.start();
        this.f47315M.start();
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Path path = new Path();
        this.f47332l = path;
        float f10 = this.f47321a;
        path.addRoundRect(new RectF(0.0f, 0.0f, i10, i11), new float[]{f10, f10, f10, f10, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
        Bitmap bitmap = this.f47324c;
        if (bitmap != null) {
            this.f47324c = null;
            setArtwork(bitmap);
        } else {
            Bitmap bitmap2 = this.f47323b;
            if (bitmap2 != null) {
                setArtwork(bitmap2);
            }
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 != 0) {
            m17255d();
        } else {
            m17256e();
            invalidate();
        }
    }

    public void setArtwork(Bitmap bitmap) {
        if (this.f47334y.isStarted()) {
            Bitmap bitmap2 = this.f47324c;
            if (bitmap == bitmap2 || bitmap == null || !bitmap.sameAs(bitmap2)) {
                this.f47324c = bitmap;
                return;
            }
            return;
        }
        Bitmap bitmap3 = this.f47323b;
        if (bitmap != bitmap3 && bitmap != null && bitmap.sameAs(bitmap3)) {
            if (this.f47313H.isStarted()) {
                return;
            }
            invalidate();
            return;
        }
        this.f47334y.cancel();
        this.f47313H.cancel();
        this.f47314L.cancel();
        this.f47315M.cancel();
        this.f47323b = bitmap;
        this.f47324c = null;
        BitmapShader bitmapShader = this.f47327f;
        this.f47329h = bitmapShader;
        this.f47330j.setShader(bitmapShader);
        this.f47327f = null;
        this.f47333x = EnumC13888v0.m17521a();
        this.f47334y.start();
        this.f47328g.setAlpha(0);
        this.f47317T = 0;
        this.f47316Q = false;
        invalidate();
    }

    public void setReducedEffects(boolean z10) {
        float f10;
        float f11;
        if (z10) {
            f10 = f47311c0;
            f11 = 3.5f;
        } else {
            f10 = f47310b0;
            f11 = 2.5f;
        }
        if (f10 == this.f47320W && f11 == this.f47322a0) {
            return;
        }
        m17255d();
        this.f47320W = f10;
        this.f47322a0 = f11;
        this.f47331k.reset();
        Matrix matrix = this.f47331k;
        float f12 = this.f47320W;
        matrix.setScale(f12, f12);
        Bitmap bitmap = this.f47324c;
        if (bitmap != null) {
            this.f47324c = null;
            setArtwork(bitmap);
        } else {
            Bitmap bitmap2 = this.f47323b;
            if (bitmap2 != null) {
                setArtwork(bitmap2);
            }
        }
    }

    public void setSkipInvalidate(boolean z10) {
        this.f47319V = z10;
        if (z10) {
            return;
        }
        invalidate();
    }

    public void setViewLifecycleOwner(InterfaceC9131C interfaceC9131C) {
        C9180n.m12819b(C19465u0.m25829k(), null, 3).observe(interfaceC9131C, new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.player.LyricsBackgroundLayerView.2
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                float f10 = bool.booleanValue() ? 2.1f : 1.0f;
                LyricsBackgroundLayerView.this.f47313H.setDuration(Math.round(120000.0f * f10));
                LyricsBackgroundLayerView.this.f47314L.setDuration(Math.round(90000.0f * f10));
                LyricsBackgroundLayerView.this.f47315M.setDuration(Math.round(f10 * 70000.0f));
            }
        });
    }

    public LyricsBackgroundLayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LyricsBackgroundLayerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, 0);
        this.f47321a = getContext().getResources().getDimension(R.dimen.player_sheet_corner_radius);
        this.f47325d = new HashMap();
        this.f47316Q = false;
        this.f47317T = 0;
        float f10 = f47310b0;
        this.f47320W = f10;
        this.f47322a0 = 2.5f;
        Matrix matrix = new Matrix();
        this.f47331k = matrix;
        matrix.setScale(f10, f10);
        this.f47328g = new Paint(7);
        this.f47330j = new Paint(7);
        this.f47328g.setAlpha(0);
        this.f47330j.setAlpha(255);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f47334y = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.f47334y.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.3f, 1.0f));
        this.f47334y.addListener(new C13608M(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, -360.0f);
        this.f47313H = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(120000L);
        this.f47313H.setInterpolator(new LinearInterpolator());
        this.f47313H.setRepeatCount(-1);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.f47314L = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(90000L);
        this.f47314L.setInterpolator(new LinearInterpolator());
        this.f47314L.setRepeatCount(-1);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.f47315M = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(70000L);
        this.f47315M.setInterpolator(new LinearInterpolator());
        this.f47315M.setRepeatCount(-1);
    }
}
