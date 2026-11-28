package Ua;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.view.View;
import com.google.android.renderscript.Toolkit;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L extends View {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f22321H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f22322L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f22323M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public ValueAnimator f22324Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public EnumC2454e f22325T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f22326U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float[] f22327V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f22328W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f22329a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f22330a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f22331b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Canvas f22332b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22333c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Bitmap f22334c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22335d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Paint f22336d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f22337e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Paint f22338e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f22339f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Paint f22340f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f22341g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Paint f22342g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BitmapShader f22343h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Matrix f22344h0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Bitmap f22345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public BitmapShader f22346k;
    public Bitmap l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f22347x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ValueAnimator f22348y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22349a;

        static {
            int[] iArr = new int[EnumC2454e.values().length];
            try {
                iArr[EnumC2454e.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2454e.REDUCED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2454e.STATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f22349a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(Context context) {
        super(context, null);
        kotlin.jvm.internal.l.g(context, "context");
        this.f22333c = 1.0f;
        this.f22337e = 2.5f;
        this.f22339f = new LinkedHashMap();
        this.f22347x = 1.0f;
        this.f22321H = -16777216;
        this.f22322L = -16777216;
        this.f22323M = 1.0f;
        this.f22325T = EnumC2454e.FULL;
        this.f22330a0 = 25;
        this.f22332b0 = new Canvas();
        Paint paint = new Paint(7);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(this.f22337e);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        this.f22336d0 = paint;
        this.f22338e0 = new Paint(7);
        Paint paint2 = new Paint(7);
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.f22340f0 = paint2;
        Paint paint3 = new Paint(7);
        paint3.setStyle(style);
        this.f22342g0 = paint3;
        this.f22344h0 = new Matrix();
    }

    public final void a(float f10) {
        if (this.f22337e == f10) {
            return;
        }
        this.f22337e = f10;
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(f10);
        this.f22336d0.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f22348y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f22348y = null;
        ValueAnimator valueAnimator2 = this.f22324Q;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.f22324Q = null;
        Bitmap bitmap = this.f22334c0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f22334c0 = null;
        Bitmap[] bitmapArr = {this.f22345j, this.l};
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i10 = 0; i10 < 2; i10++) {
            Bitmap bitmap2 = bitmapArr[i10];
            if (bitmap2 != null) {
                linkedHashSet.add(bitmap2);
            }
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((Bitmap) it.next()).recycle();
        }
        this.f22345j = null;
        this.l = null;
        LinkedHashMap linkedHashMap = this.f22339f;
        for (Pair pair : linkedHashMap.values()) {
            Bitmap bitmap3 = (Bitmap) pair.component1();
            Bitmap bitmap4 = (Bitmap) pair.component2();
            bitmap3.recycle();
            bitmap4.recycle();
        }
        linkedHashMap.clear();
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0254  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i10;
        Bitmap bm;
        Bitmap bitmapCreateBitmap;
        Pair pair;
        Pair pair2;
        Bitmap bitmap;
        Pair pair3;
        Bitmap bitmap2;
        int i11;
        int i12;
        int i13;
        BitmapShader bitmapShader;
        float f10;
        kotlin.jvm.internal.l.g(canvas, "canvas");
        super.onDraw(canvas);
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        float f11 = this.f22323M;
        Paint paint = this.f22338e0;
        if (f11 < 1.0f) {
            paint.setColor(this.f22322L);
            float f12 = 255;
            paint.setAlpha((int) ((1.0f - this.f22323M) * f12));
            canvas.drawPaint(paint);
            paint.setColor(this.f22321H);
            paint.setAlpha((int) (this.f22323M * f12));
            canvas.drawPaint(paint);
            paint.setAlpha(255);
        } else {
            paint.setColor(this.f22321H);
            canvas.drawPaint(paint);
        }
        Bitmap bitmap3 = this.f22329a;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            return;
        }
        boolean z10 = (this.f22331b == 0.0f && this.f22333c == 1.0f && this.f22335d == 0.0f) ? false : true;
        long jCurrentTimeMillis = z10 ? System.currentTimeMillis() : 0L;
        float f13 = 24;
        int width = (int) ((getWidth() * 1.3f) / f13);
        int height = (int) ((getHeight() * 1.3f) / f13);
        Pair pair4 = new Pair(Integer.valueOf(width), Integer.valueOf(height));
        LinkedHashMap linkedHashMap = this.f22339f;
        if (linkedHashMap.containsKey(pair4)) {
            Pair pair5 = (Pair) linkedHashMap.get(pair4);
            if (pair5 == null || (bitmapCreateBitmap = (Bitmap) pair5.getFirst()) == null) {
                bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            }
            if (pair5 == null || (bm = (Bitmap) pair5.getSecond()) == null) {
                bm = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            }
            i10 = 1;
        } else {
            i10 = 1;
            if (linkedHashMap.size() >= 20) {
                Map.Entry entry = (Map.Entry) p042bi.v.c0(linkedHashMap.entrySet());
                if (entry != null && (pair3 = (Pair) entry.getValue()) != null && (bitmap2 = (Bitmap) pair3.getFirst()) != null) {
                    bitmap2.recycle();
                }
                if (entry != null && (pair2 = (Pair) entry.getValue()) != null && (bitmap = (Bitmap) pair2.getSecond()) != null) {
                    bitmap.recycle();
                }
                if (entry != null && (pair = (Pair) entry.getKey()) != null) {
                }
            }
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, config);
            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(width, height, config);
            linkedHashMap.put(pair4, new Pair(bitmapCreateBitmap2, bitmapCreateBitmap3));
            bm = bitmapCreateBitmap3;
            bitmapCreateBitmap = bitmapCreateBitmap2;
        }
        if (!kotlin.jvm.internal.l.c(this.f22341g, bitmapCreateBitmap)) {
            bm = bitmapCreateBitmap;
        }
        this.f22341g = bm;
        Canvas canvas2 = this.f22332b0;
        canvas2.setBitmap(bm);
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        float fMax = Math.max(width, height) * 1.3f;
        float height2 = fMax / bitmap3.getHeight();
        int i14 = 0;
        while (i14 < 3) {
            int iSave = canvas2.save();
            try {
                float fFloatValue = c0.f22424c.get(i14).floatValue() * this.f22333c;
                float fFloatValue2 = c0.f22425d.get(i14).floatValue() * this.f22331b;
                float fFloatValue3 = c0.f22422a.get(i14).floatValue();
                float f14 = height;
                float fFloatValue4 = c0.f22423b.get(i14).floatValue() * f14;
                if (i14 != 0) {
                    f10 = f14;
                    fFloatValue4 = ((this.f22335d * ((2 * fMax) + f10)) - fMax) + fFloatValue4;
                } else {
                    f10 = f14;
                }
                float f15 = width;
                canvas2.translate((f15 * fFloatValue3) + (f15 / 2.0f), (f10 / 2.0f) + fFloatValue4);
                canvas2.rotate(fFloatValue2);
                float f16 = height2 * fFloatValue;
                canvas2.scale(f16, f16);
                canvas2.drawBitmap(bitmap3, (-bitmap3.getWidth()) / 2.0f, (-bitmap3.getHeight()) / 2.0f, this.f22336d0);
                canvas2.restore();
                canvas2.restoreToCount(iSave);
                i14++;
                height = height;
            } catch (Throwable th2) {
                canvas2.restoreToCount(iSave);
                throw th2;
            }
        }
        float f17 = this.f22328W;
        if (f17 > 0.0f) {
            Paint paint2 = this.f22340f0;
            paint2.setColor(Color.argb((int) (f17 * 255), 0, 0, 0));
            canvas2.drawPaint(paint2);
            Paint paint3 = this.f22342g0;
            paint3.setColor(Color.argb(5, 255, 255, 255));
            canvas2.drawPaint(paint3);
        }
        int i15 = 6;
        if (this.f22325T == EnumC2454e.STATIC && this.f22327V != null) {
            Bitmap bitmapCreateBitmap4 = this.f22334c0;
            if (bitmapCreateBitmap4 == null) {
                bitmapCreateBitmap4 = Bitmap.createBitmap(bm.getWidth(), bm.getHeight(), Bitmap.Config.ARGB_8888);
                this.f22334c0 = bitmapCreateBitmap4;
            } else {
                if (bitmapCreateBitmap4.getWidth() != bm.getWidth() || bitmapCreateBitmap4.getHeight() != bm.getHeight() || bitmapCreateBitmap4.isRecycled()) {
                    bitmapCreateBitmap4 = null;
                }
                if (bitmapCreateBitmap4 == null) {
                    bitmapCreateBitmap4 = Bitmap.createBitmap(bm.getWidth(), bm.getHeight(), Bitmap.Config.ARGB_8888);
                    this.f22334c0 = bitmapCreateBitmap4;
                }
            }
            Canvas canvas3 = new Canvas(bitmapCreateBitmap4);
            canvas3.drawColor(0, PorterDuff.Mode.CLEAR);
            float[] fArr = this.f22327V;
            kotlin.jvm.internal.l.d(fArr);
            p506z0.T t9 = X.f22387a;
            kotlin.jvm.internal.l.g(bm, "bm");
            int width2 = bm.getWidth();
            int height3 = bm.getHeight();
            float[] fArr2 = new float[72];
            int i16 = 0;
            while (i16 < i15) {
                int i17 = 0;
                while (i17 < i15) {
                    int i18 = (i17 * 2) + (i16 * 12);
                    int i19 = i18 + 1;
                    fArr2[i18] = fArr[i18] * width2;
                    fArr2[i19] = fArr[i19] * height3;
                    i17++;
                    i15 = 6;
                }
                i16++;
                i15 = 6;
            }
            canvas3.drawBitmapMesh(bm, 5, 5, fArr2, 0, null, 0, null);
            new android.util.Pair(bm, canvas3);
            bm = bitmapCreateBitmap4;
        }
        Bitmap bitmapA = Toolkit.a(Toolkit.f55374a, bm, this.f22330a0);
        Matrix matrix = this.f22344h0;
        matrix.reset();
        matrix.setScale(24.0f, 24.0f);
        float width3 = bitmapA.getWidth();
        float height4 = bitmapA.getHeight();
        matrix.preTranslate((-(width3 - (width3 / 1.3f))) / 2.0f, (-(height4 - (height4 / 1.3f))) / 2.0f);
        BitmapShader bitmapShader2 = new BitmapShader(bitmapA, Shader.TileMode.CLAMP, Shader.TileMode.MIRROR);
        bitmapShader2.setLocalMatrix(matrix);
        Pair pair6 = new Pair(bitmapShader2, bitmapA);
        BitmapShader bitmapShader3 = (BitmapShader) pair6.component1();
        Bitmap bitmap4 = (Bitmap) pair6.component2();
        this.f22343h = bitmapShader3;
        this.f22345j = bitmap4;
        if (!z10 || jCurrentTimeMillis <= 0) {
            i11 = 3;
        } else {
            if (System.currentTimeMillis() - jCurrentTimeMillis > 15) {
                this.f22326U++;
            } else {
                EnumC2454e enumC2454e = this.f22325T;
                EnumC2454e enumC2454e2 = EnumC2454e.FULL;
                if (enumC2454e != enumC2454e2) {
                    this.f22325T = enumC2454e2;
                }
                this.f22326U = 0;
            }
            int i20 = this.f22326U;
            if (i20 > 6) {
                EnumC2454e enumC2454e3 = this.f22325T;
                EnumC2454e enumC2454e4 = EnumC2454e.STATIC;
                if (enumC2454e3 != enumC2454e4) {
                    this.f22325T = enumC2454e4;
                }
                i11 = 3;
            } else {
                i11 = 3;
                if (i20 > 3) {
                    EnumC2454e enumC2454e5 = this.f22325T;
                    EnumC2454e enumC2454e6 = EnumC2454e.REDUCED;
                    if (enumC2454e5 != enumC2454e6) {
                        this.f22325T = enumC2454e6;
                    }
                }
            }
        }
        if (this.f22347x >= 1.0f || (bitmapShader = this.f22346k) == null) {
            i12 = i11;
            paint.setShader(this.f22343h);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            paint.setShader(bitmapShader);
            float f18 = 255;
            paint.setAlpha((int) ((1.0f - this.f22347x) * f18));
            i12 = i11;
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint.setShader(this.f22343h);
            paint.setAlpha((int) (this.f22347x * f18));
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint.setAlpha(255);
        }
        if (z10 || this.f22347x < 1.0f || this.f22323M < 1.0f) {
            int i21 = a.f22349a[this.f22325T.ordinal()];
            if (i21 == i10) {
                i13 = 60;
            } else {
                if (i21 != 2 && i21 != i12) {
                    throw new p020ai.n();
                }
                i13 = 24;
            }
            postInvalidateDelayed(1000 / ((long) i13));
        }
    }

    @Override // android.view.View
    public final void setRotation(float f10) {
        if (this.f22331b == f10) {
            return;
        }
        this.f22331b = f10;
    }

    @Override // android.view.View
    public final void setTranslationY(float f10) {
        if (this.f22335d == f10) {
            return;
        }
        this.f22335d = f10;
    }
}
