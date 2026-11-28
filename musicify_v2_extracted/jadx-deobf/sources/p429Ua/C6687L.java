package p429Ua;

import ai.C8537n;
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
import bi.C10083v;
import com.google.android.renderscript.Toolkit;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p984z0.C25551T;

/* JADX INFO: renamed from: Ua.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6687L extends View {

    /* JADX INFO: renamed from: H */
    public int f22607H;

    /* JADX INFO: renamed from: L */
    public int f22608L;

    /* JADX INFO: renamed from: M */
    public float f22609M;

    /* JADX INFO: renamed from: Q */
    public ValueAnimator f22610Q;

    /* JADX INFO: renamed from: T */
    public EnumC6708e f22611T;

    /* JADX INFO: renamed from: U */
    public int f22612U;

    /* JADX INFO: renamed from: V */
    public float[] f22613V;

    /* JADX INFO: renamed from: W */
    public float f22614W;

    /* JADX INFO: renamed from: a */
    public Bitmap f22615a;

    /* JADX INFO: renamed from: a0 */
    public int f22616a0;

    /* JADX INFO: renamed from: b */
    public float f22617b;

    /* JADX INFO: renamed from: b0 */
    public final Canvas f22618b0;

    /* JADX INFO: renamed from: c */
    public float f22619c;

    /* JADX INFO: renamed from: c0 */
    public Bitmap f22620c0;

    /* JADX INFO: renamed from: d */
    public float f22621d;

    /* JADX INFO: renamed from: d0 */
    public final Paint f22622d0;

    /* JADX INFO: renamed from: e */
    public float f22623e;

    /* JADX INFO: renamed from: e0 */
    public final Paint f22624e0;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f22625f;

    /* JADX INFO: renamed from: f0 */
    public final Paint f22626f0;

    /* JADX INFO: renamed from: g */
    public Bitmap f22627g;

    /* JADX INFO: renamed from: g0 */
    public final Paint f22628g0;

    /* JADX INFO: renamed from: h */
    public BitmapShader f22629h;

    /* JADX INFO: renamed from: h0 */
    public final Matrix f22630h0;

    /* JADX INFO: renamed from: j */
    public Bitmap f22631j;

    /* JADX INFO: renamed from: k */
    public BitmapShader f22632k;

    /* JADX INFO: renamed from: l */
    public Bitmap f22633l;

    /* JADX INFO: renamed from: x */
    public float f22634x;

    /* JADX INFO: renamed from: y */
    public ValueAnimator f22635y;

    /* JADX INFO: renamed from: Ua.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22636a;

        static {
            int[] iArr = new int[EnumC6708e.values().length];
            try {
                iArr[EnumC6708e.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6708e.REDUCED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6708e.STATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f22636a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6687L(Context context) {
        super(context, null);
        C19981l.m26525g(context, "context");
        this.f22619c = 1.0f;
        this.f22623e = 2.5f;
        this.f22625f = new LinkedHashMap();
        this.f22634x = 1.0f;
        this.f22607H = -16777216;
        this.f22608L = -16777216;
        this.f22609M = 1.0f;
        this.f22611T = EnumC6708e.FULL;
        this.f22616a0 = 25;
        this.f22618b0 = new Canvas();
        Paint paint = new Paint(7);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(this.f22623e);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        this.f22622d0 = paint;
        this.f22624e0 = new Paint(7);
        Paint paint2 = new Paint(7);
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.f22626f0 = paint2;
        Paint paint3 = new Paint(7);
        paint3.setStyle(style);
        this.f22628g0 = paint3;
        this.f22630h0 = new Matrix();
    }

    /* JADX INFO: renamed from: a */
    public final void m9045a(float f10) {
        if (this.f22623e == f10) {
            return;
        }
        this.f22623e = f10;
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(f10);
        this.f22622d0.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f22635y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f22635y = null;
        ValueAnimator valueAnimator2 = this.f22610Q;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.f22610Q = null;
        Bitmap bitmap = this.f22620c0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f22620c0 = null;
        Bitmap[] bitmapArr = {this.f22631j, this.f22633l};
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
        this.f22631j = null;
        this.f22633l = null;
        LinkedHashMap linkedHashMap = this.f22625f;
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
        C19981l.m26525g(canvas, "canvas");
        super.onDraw(canvas);
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        float f11 = this.f22609M;
        Paint paint = this.f22624e0;
        if (f11 < 1.0f) {
            paint.setColor(this.f22608L);
            float f12 = 255;
            paint.setAlpha((int) ((1.0f - this.f22609M) * f12));
            canvas.drawPaint(paint);
            paint.setColor(this.f22607H);
            paint.setAlpha((int) (this.f22609M * f12));
            canvas.drawPaint(paint);
            paint.setAlpha(255);
        } else {
            paint.setColor(this.f22607H);
            canvas.drawPaint(paint);
        }
        Bitmap bitmap3 = this.f22615a;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            return;
        }
        boolean z10 = (this.f22617b == 0.0f && this.f22619c == 1.0f && this.f22621d == 0.0f) ? false : true;
        long jCurrentTimeMillis = z10 ? System.currentTimeMillis() : 0L;
        float f13 = 24;
        int width = (int) ((getWidth() * 1.3f) / f13);
        int height = (int) ((getHeight() * 1.3f) / f13);
        Pair pair4 = new Pair(Integer.valueOf(width), Integer.valueOf(height));
        LinkedHashMap linkedHashMap = this.f22625f;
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
                Map.Entry entry = (Map.Entry) C10083v.m14447c0(linkedHashMap.entrySet());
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
        if (!C19981l.m26521c(this.f22627g, bitmapCreateBitmap)) {
            bm = bitmapCreateBitmap;
        }
        this.f22627g = bm;
        Canvas canvas2 = this.f22618b0;
        canvas2.setBitmap(bm);
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        float fMax = Math.max(width, height) * 1.3f;
        float height2 = fMax / bitmap3.getHeight();
        int i14 = 0;
        while (i14 < 3) {
            int iSave = canvas2.save();
            try {
                float fFloatValue = C6706c0.f22712c.get(i14).floatValue() * this.f22619c;
                float fFloatValue2 = C6706c0.f22713d.get(i14).floatValue() * this.f22617b;
                float fFloatValue3 = C6706c0.f22710a.get(i14).floatValue();
                float f14 = height;
                float fFloatValue4 = C6706c0.f22711b.get(i14).floatValue() * f14;
                if (i14 != 0) {
                    f10 = f14;
                    fFloatValue4 = ((this.f22621d * ((2 * fMax) + f10)) - fMax) + fFloatValue4;
                } else {
                    f10 = f14;
                }
                float f15 = width;
                canvas2.translate((f15 * fFloatValue3) + (f15 / 2.0f), (f10 / 2.0f) + fFloatValue4);
                canvas2.rotate(fFloatValue2);
                float f16 = height2 * fFloatValue;
                canvas2.scale(f16, f16);
                canvas2.drawBitmap(bitmap3, (-bitmap3.getWidth()) / 2.0f, (-bitmap3.getHeight()) / 2.0f, this.f22622d0);
                canvas2.restore();
                canvas2.restoreToCount(iSave);
                i14++;
                height = height;
            } catch (Throwable th2) {
                canvas2.restoreToCount(iSave);
                throw th2;
            }
        }
        float f17 = this.f22614W;
        if (f17 > 0.0f) {
            Paint paint2 = this.f22626f0;
            paint2.setColor(Color.argb((int) (f17 * 255), 0, 0, 0));
            canvas2.drawPaint(paint2);
            Paint paint3 = this.f22628g0;
            paint3.setColor(Color.argb(5, 255, 255, 255));
            canvas2.drawPaint(paint3);
        }
        int i15 = 6;
        if (this.f22611T == EnumC6708e.STATIC && this.f22613V != null) {
            Bitmap bitmapCreateBitmap4 = this.f22620c0;
            if (bitmapCreateBitmap4 == null) {
                bitmapCreateBitmap4 = Bitmap.createBitmap(bm.getWidth(), bm.getHeight(), Bitmap.Config.ARGB_8888);
                this.f22620c0 = bitmapCreateBitmap4;
            } else {
                if (bitmapCreateBitmap4.getWidth() != bm.getWidth() || bitmapCreateBitmap4.getHeight() != bm.getHeight() || bitmapCreateBitmap4.isRecycled()) {
                    bitmapCreateBitmap4 = null;
                }
                if (bitmapCreateBitmap4 == null) {
                    bitmapCreateBitmap4 = Bitmap.createBitmap(bm.getWidth(), bm.getHeight(), Bitmap.Config.ARGB_8888);
                    this.f22620c0 = bitmapCreateBitmap4;
                }
            }
            Canvas canvas3 = new Canvas(bitmapCreateBitmap4);
            canvas3.drawColor(0, PorterDuff.Mode.CLEAR);
            float[] fArr = this.f22613V;
            C19981l.m26522d(fArr);
            C25551T c25551t = C6698X.f22675a;
            C19981l.m26525g(bm, "bm");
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
        Bitmap bitmapM22596a = Toolkit.m22596a(Toolkit.f56847a, bm, this.f22616a0);
        Matrix matrix = this.f22630h0;
        matrix.reset();
        matrix.setScale(24.0f, 24.0f);
        float width3 = bitmapM22596a.getWidth();
        float height4 = bitmapM22596a.getHeight();
        matrix.preTranslate((-(width3 - (width3 / 1.3f))) / 2.0f, (-(height4 - (height4 / 1.3f))) / 2.0f);
        BitmapShader bitmapShader2 = new BitmapShader(bitmapM22596a, Shader.TileMode.CLAMP, Shader.TileMode.MIRROR);
        bitmapShader2.setLocalMatrix(matrix);
        Pair pair6 = new Pair(bitmapShader2, bitmapM22596a);
        BitmapShader bitmapShader3 = (BitmapShader) pair6.component1();
        Bitmap bitmap4 = (Bitmap) pair6.component2();
        this.f22629h = bitmapShader3;
        this.f22631j = bitmap4;
        if (!z10 || jCurrentTimeMillis <= 0) {
            i11 = 3;
        } else {
            if (System.currentTimeMillis() - jCurrentTimeMillis > 15) {
                this.f22612U++;
            } else {
                EnumC6708e enumC6708e = this.f22611T;
                EnumC6708e enumC6708e2 = EnumC6708e.FULL;
                if (enumC6708e != enumC6708e2) {
                    this.f22611T = enumC6708e2;
                }
                this.f22612U = 0;
            }
            int i20 = this.f22612U;
            if (i20 > 6) {
                EnumC6708e enumC6708e3 = this.f22611T;
                EnumC6708e enumC6708e4 = EnumC6708e.STATIC;
                if (enumC6708e3 != enumC6708e4) {
                    this.f22611T = enumC6708e4;
                }
                i11 = 3;
            } else {
                i11 = 3;
                if (i20 > 3) {
                    EnumC6708e enumC6708e5 = this.f22611T;
                    EnumC6708e enumC6708e6 = EnumC6708e.REDUCED;
                    if (enumC6708e5 != enumC6708e6) {
                        this.f22611T = enumC6708e6;
                    }
                }
            }
        }
        if (this.f22634x >= 1.0f || (bitmapShader = this.f22632k) == null) {
            i12 = i11;
            paint.setShader(this.f22629h);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            paint.setShader(bitmapShader);
            float f18 = 255;
            paint.setAlpha((int) ((1.0f - this.f22634x) * f18));
            i12 = i11;
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint.setShader(this.f22629h);
            paint.setAlpha((int) (this.f22634x * f18));
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            paint.setAlpha(255);
        }
        if (z10 || this.f22634x < 1.0f || this.f22609M < 1.0f) {
            int i21 = a.f22636a[this.f22611T.ordinal()];
            if (i21 == i10) {
                i13 = 60;
            } else {
                if (i21 != 2 && i21 != i12) {
                    throw new C8537n();
                }
                i13 = 24;
            }
            postInvalidateDelayed(1000 / ((long) i13));
        }
    }

    @Override // android.view.View
    public final void setRotation(float f10) {
        if (this.f22617b == f10) {
            return;
        }
        this.f22617b = f10;
    }

    @Override // android.view.View
    public final void setTranslationY(float f10) {
        if (this.f22621d == f10) {
            return;
        }
        this.f22621d = f10;
    }
}
