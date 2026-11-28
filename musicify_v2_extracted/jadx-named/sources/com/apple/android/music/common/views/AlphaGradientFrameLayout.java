package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AlphaGradientFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: p0 */
    public static final int[] f43355p0 = {0, -16777216};

    /* JADX INFO: renamed from: q0 */
    public static final int[] f43356q0 = {-16777216, 0};

    /* JADX INFO: renamed from: H */
    public int f43357H;

    /* JADX INFO: renamed from: L */
    public int f43358L;

    /* JADX INFO: renamed from: M */
    public int f43359M;

    /* JADX INFO: renamed from: Q */
    public float f43360Q;

    /* JADX INFO: renamed from: T */
    public float f43361T;

    /* JADX INFO: renamed from: U */
    public boolean f43362U;

    /* JADX INFO: renamed from: V */
    public boolean f43363V;

    /* JADX INFO: renamed from: W */
    public boolean f43364W;

    /* JADX INFO: renamed from: a */
    public int[] f43365a;

    /* JADX INFO: renamed from: a0 */
    public boolean f43366a0;

    /* JADX INFO: renamed from: b */
    public int[] f43367b;

    /* JADX INFO: renamed from: b0 */
    public int f43368b0;

    /* JADX INFO: renamed from: c */
    public int[] f43369c;

    /* JADX INFO: renamed from: c0 */
    public int f43370c0;

    /* JADX INFO: renamed from: d */
    public int[] f43371d;

    /* JADX INFO: renamed from: d0 */
    public int f43372d0;

    /* JADX INFO: renamed from: e */
    public float[] f43373e;

    /* JADX INFO: renamed from: e0 */
    public int f43374e0;

    /* JADX INFO: renamed from: f */
    public float[] f43375f;

    /* JADX INFO: renamed from: f0 */
    public Paint f43376f0;

    /* JADX INFO: renamed from: g */
    public float[] f43377g;

    /* JADX INFO: renamed from: g0 */
    public Paint f43378g0;

    /* JADX INFO: renamed from: h */
    public float[] f43379h;

    /* JADX INFO: renamed from: h0 */
    public Paint f43380h0;

    /* JADX INFO: renamed from: i0 */
    public Paint f43381i0;

    /* JADX INFO: renamed from: j */
    public int f43382j;

    /* JADX INFO: renamed from: j0 */
    public Rect f43383j0;

    /* JADX INFO: renamed from: k */
    public int f43384k;

    /* JADX INFO: renamed from: k0 */
    public Rect f43385k0;

    /* JADX INFO: renamed from: l */
    public int f43386l;

    /* JADX INFO: renamed from: l0 */
    public RectF f43387l0;

    /* JADX INFO: renamed from: m0 */
    public RectF f43388m0;

    /* JADX INFO: renamed from: n0 */
    public int f43389n0;

    /* JADX INFO: renamed from: o0 */
    public Paint f43390o0;

    /* JADX INFO: renamed from: x */
    public int f43391x;

    /* JADX INFO: renamed from: y */
    public int f43392y;

    public AlphaGradientFrameLayout(Context context) {
        super(context);
        int[] iArr = f43355p0;
        this.f43365a = iArr;
        int[] iArr2 = f43356q0;
        this.f43367b = iArr2;
        this.f43369c = iArr;
        this.f43371d = iArr2;
        this.f43382j = -1;
        this.f43384k = -1;
        this.f43386l = -1;
        this.f43391x = -1;
        this.f43392y = -1;
        this.f43357H = -1;
        this.f43358L = -1;
        this.f43359M = -1;
        this.f43360Q = 0.0f;
        this.f43361T = 0.0f;
        m16109a(null, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m16109a(AttributeSet attributeSet, int i10) {
        int iApplyDimension = (int) TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C10587P0.f38762a, i10, 0);
            int i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.f43362U = (i11 & 1) == 1;
            this.f43363V = (i11 & 2) == 2;
            this.f43364W = (i11 & 4) == 4;
            this.f43366a0 = (i11 & 8) == 8;
            this.f43368b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, iApplyDimension);
            this.f43370c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, iApplyDimension);
            this.f43372d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, iApplyDimension);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, iApplyDimension);
            this.f43374e0 = dimensionPixelSize;
            if (this.f43362U && this.f43368b0 > 0) {
                this.f43389n0 |= 1;
            }
            if (this.f43364W && this.f43372d0 > 0) {
                this.f43389n0 |= 4;
            }
            if (this.f43363V && this.f43370c0 > 0) {
                this.f43389n0 |= 2;
            }
            if (this.f43366a0 && dimensionPixelSize > 0) {
                this.f43389n0 |= 8;
            }
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f43374e0 = iApplyDimension;
            this.f43372d0 = iApplyDimension;
            this.f43370c0 = iApplyDimension;
            this.f43368b0 = iApplyDimension;
        }
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        Paint paint = new Paint(1);
        this.f43376f0 = paint;
        paint.setXfermode(porterDuffXfermode);
        Paint paint2 = new Paint(1);
        this.f43378g0 = paint2;
        paint2.setXfermode(porterDuffXfermode);
        Paint paint3 = new Paint(1);
        this.f43380h0 = paint3;
        paint3.setXfermode(porterDuffXfermode);
        Paint paint4 = new Paint(1);
        this.f43381i0 = paint4;
        paint4.setXfermode(porterDuffXfermode);
        this.f43383j0 = new Rect();
        this.f43387l0 = new RectF();
        this.f43385k0 = new Rect();
        this.f43388m0 = new RectF();
    }

    /* JADX INFO: renamed from: b */
    public final void m16110b(int[] iArr, float[] fArr) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("needs >= 2 number of colors");
        }
        if (iArr.length != fArr.length) {
            throw new IllegalArgumentException("color and position arrays must be of equal length");
        }
        this.f43367b = iArr;
        this.f43375f = fArr;
        int i10 = this.f43389n0 | 2;
        this.f43389n0 = i10;
        if (i10 != 0) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m16111c(int[] iArr, float[] fArr) {
        if (getResources().getBoolean(R.bool.isrtl)) {
            if (iArr.length < 2) {
                throw new IllegalArgumentException("needs >= 2 number of colors");
            }
            if (fArr != null && iArr.length != fArr.length) {
                throw new IllegalArgumentException("color and position arrays must be of equal length");
            }
            this.f43369c = iArr;
            this.f43377g = fArr;
            int i10 = this.f43389n0 | 4;
            this.f43389n0 = i10;
            if (i10 != 0) {
                invalidate();
                return;
            }
            return;
        }
        if (iArr.length < 2) {
            throw new IllegalArgumentException("needs >= 2 number of colors");
        }
        if (fArr != null && iArr.length != fArr.length) {
            throw new IllegalArgumentException("color and position arrays must be of equal length");
        }
        this.f43371d = iArr;
        this.f43379h = fArr;
        int i11 = this.f43389n0 | 8;
        this.f43389n0 = i11;
        if (i11 != 0) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m16112d(int i10, int i11) {
        if (this.f43368b0 != i10) {
            this.f43368b0 = i10;
            this.f43389n0 |= 1;
        }
        if (this.f43372d0 != 0) {
            this.f43372d0 = 0;
            this.f43389n0 |= 4;
        }
        if (this.f43370c0 != i11) {
            this.f43370c0 = i11;
            this.f43389n0 |= 2;
        }
        if (this.f43374e0 != 0) {
            this.f43374e0 = 0;
            this.f43389n0 |= 8;
        }
        if (this.f43389n0 != 0) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        boolean z10 = this.f43362U || this.f43363V || this.f43364W || this.f43366a0;
        if (getVisibility() == 8 || width == 0 || height == 0 || !z10) {
            super.dispatchDraw(canvas);
            return;
        }
        int i10 = this.f43389n0;
        if ((i10 & 1) == 1) {
            this.f43389n0 = i10 & (-2);
            int iMin = Math.min(this.f43368b0, (getHeight() - getPaddingTop()) - getPaddingBottom());
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int i11 = iMin + paddingTop;
            this.f43383j0.set(paddingLeft, paddingTop, getWidth() - getPaddingRight(), i11);
            float f10 = paddingLeft;
            this.f43376f0.setShader(new LinearGradient(f10, paddingTop, f10, i11, this.f43365a, this.f43373e, Shader.TileMode.CLAMP));
        }
        int i12 = this.f43389n0;
        if ((i12 & 4) == 4) {
            this.f43389n0 = i12 & (-5);
            int iMin2 = Math.min(this.f43372d0, (getWidth() - getPaddingLeft()) - getPaddingRight());
            int paddingLeft2 = this.f43386l;
            if (paddingLeft2 == -1) {
                paddingLeft2 = getPaddingLeft();
            }
            int paddingTop2 = this.f43382j;
            if (paddingTop2 == -1) {
                paddingTop2 = getPaddingTop();
            }
            int i13 = this.f43391x;
            if (i13 == -1) {
                i13 = paddingLeft2 + iMin2;
            }
            int height2 = this.f43384k;
            if (height2 == -1) {
                height2 = getHeight() - getPaddingBottom();
            }
            float f11 = paddingLeft2;
            float f12 = paddingTop2;
            float f13 = i13;
            this.f43387l0.set(f11, f12, f13, height2);
            this.f43380h0.setShader(new LinearGradient(f11, f12, f13, f12, this.f43369c, this.f43377g, Shader.TileMode.CLAMP));
        }
        int i14 = this.f43389n0;
        if ((i14 & 2) == 2) {
            this.f43389n0 = i14 & (-3);
            int height3 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int iMin3 = Math.min(this.f43370c0, height3);
            int paddingLeft3 = getPaddingLeft();
            int paddingTop3 = (getPaddingTop() + height3) - iMin3;
            int i15 = iMin3 + paddingTop3;
            this.f43385k0.set(paddingLeft3, paddingTop3, getWidth() - getPaddingRight(), i15);
            float f14 = paddingLeft3;
            this.f43378g0.setShader(new LinearGradient(f14, paddingTop3, f14, i15, this.f43367b, this.f43375f, Shader.TileMode.CLAMP));
        }
        int i16 = this.f43389n0;
        if ((i16 & 8) == 8) {
            this.f43389n0 = i16 & (-9);
            int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int iMin4 = Math.min(this.f43374e0, width2);
            int paddingLeft4 = this.f43358L;
            if (paddingLeft4 == -1) {
                paddingLeft4 = (getPaddingLeft() + width2) - iMin4;
            }
            int paddingTop4 = this.f43392y;
            if (paddingTop4 == -1) {
                paddingTop4 = getPaddingTop();
            }
            int i17 = this.f43359M;
            if (i17 == -1) {
                i17 = paddingLeft4 + iMin4;
            }
            int height4 = this.f43357H;
            if (height4 == -1) {
                height4 = getHeight() - getPaddingBottom();
            }
            float f15 = paddingLeft4;
            float f16 = paddingTop4;
            float f17 = i17;
            this.f43388m0.set(f15, f16, f17, height4);
            this.f43381i0.setShader(new LinearGradient(f15, f16, f17, f16, this.f43371d, this.f43379h, Shader.TileMode.CLAMP));
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.f43390o0, 31);
        super.dispatchDraw(canvas);
        if (this.f43362U && this.f43368b0 > 0) {
            canvas.drawRect(this.f43383j0, this.f43376f0);
        }
        if (this.f43363V && this.f43370c0 > 0) {
            canvas.drawRect(this.f43385k0, this.f43378g0);
        }
        boolean z11 = this.f43386l >= this.f43391x || this.f43382j >= this.f43384k;
        if (this.f43364W && (this.f43372d0 > 0 || !z11)) {
            RectF rectF = this.f43387l0;
            float f18 = this.f43360Q;
            canvas.drawRoundRect(rectF, f18, f18, this.f43380h0);
        }
        boolean z12 = this.f43358L >= this.f43359M || this.f43392y >= this.f43357H;
        if (this.f43366a0 && (this.f43374e0 > 0 || !z12)) {
            RectF rectF2 = this.f43388m0;
            float f19 = this.f43361T;
            canvas.drawRoundRect(rectF2, f19, f19, this.f43381i0);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public int[] getBottomFadeColors() {
        return this.f43367b;
    }

    public float[] getBottomFadePositions() {
        return this.f43375f;
    }

    public int[] getEndFadeColors() {
        return getResources().getBoolean(R.bool.isrtl) ? getLeftFadeColors() : getRightFadeColors();
    }

    public float[] getEndFadePositions() {
        return getResources().getBoolean(R.bool.isrtl) ? getLeftFadePositions() : getRightFadePositions();
    }

    public Rect getFadeSizes() {
        return new Rect(this.f43372d0, this.f43368b0, this.f43374e0, this.f43370c0);
    }

    public int[] getLeftFadeColors() {
        return this.f43369c;
    }

    public float[] getLeftFadePositions() {
        return this.f43377g;
    }

    public int[] getRightFadeColors() {
        return this.f43371d;
    }

    public float[] getRightFadePositions() {
        return this.f43379h;
    }

    public int[] getTopFadeColors() {
        return this.f43365a;
    }

    public float[] getTopFadePositions() {
        return this.f43373e;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            this.f43389n0 |= 12;
        }
        if (i11 != i13) {
            this.f43389n0 |= 3;
        }
    }

    public void setCanvasLayerPaint(Paint paint) {
        this.f43390o0 = paint;
    }

    public void setEndGradientCornerRadius(float f10) {
        if (getResources().getBoolean(R.bool.isrtl)) {
            setLeftGradientCornerRadius(f10);
        } else {
            setRightGradientCornerRadius(f10);
        }
    }

    public void setFadeSizeEnd(int i10) {
        if (getResources().getBoolean(R.bool.isrtl)) {
            if (this.f43372d0 != i10) {
                this.f43372d0 = i10;
                this.f43389n0 |= 4;
            }
        } else if (this.f43374e0 != i10) {
            this.f43374e0 = i10;
            this.f43389n0 |= 8;
        }
        if (this.f43389n0 != 0) {
            invalidate();
        }
    }

    public void setLeftGradientCornerRadius(float f10) {
        if (this.f43360Q != f10) {
            this.f43360Q = f10;
            this.f43389n0 |= 4;
        }
        if (this.f43389n0 != 0) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        if (getPaddingLeft() != i10) {
            this.f43389n0 |= 4;
        }
        if (getPaddingTop() != i11) {
            this.f43389n0 |= 1;
        }
        if (getPaddingRight() != i12) {
            this.f43389n0 |= 8;
        }
        if (getPaddingBottom() != i13) {
            this.f43389n0 |= 2;
        }
        super.setPadding(i10, i11, i12, i13);
    }

    public void setRightGradientCornerRadius(float f10) {
        if (this.f43361T != f10) {
            this.f43361T = f10;
            this.f43389n0 |= 8;
        }
        if (this.f43389n0 != 0) {
            invalidate();
        }
    }

    public AlphaGradientFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int[] iArr = f43355p0;
        this.f43365a = iArr;
        int[] iArr2 = f43356q0;
        this.f43367b = iArr2;
        this.f43369c = iArr;
        this.f43371d = iArr2;
        this.f43382j = -1;
        this.f43384k = -1;
        this.f43386l = -1;
        this.f43391x = -1;
        this.f43392y = -1;
        this.f43357H = -1;
        this.f43358L = -1;
        this.f43359M = -1;
        this.f43360Q = 0.0f;
        this.f43361T = 0.0f;
        m16109a(attributeSet, 0);
    }

    public AlphaGradientFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        int[] iArr = f43355p0;
        this.f43365a = iArr;
        int[] iArr2 = f43356q0;
        this.f43367b = iArr2;
        this.f43369c = iArr;
        this.f43371d = iArr2;
        this.f43382j = -1;
        this.f43384k = -1;
        this.f43386l = -1;
        this.f43391x = -1;
        this.f43392y = -1;
        this.f43357H = -1;
        this.f43358L = -1;
        this.f43359M = -1;
        this.f43360Q = 0.0f;
        this.f43361T = 0.0f;
        m16109a(attributeSet, i10);
    }
}
