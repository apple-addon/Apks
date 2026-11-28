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
import com.apple.android.music.P0;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AlphaGradientFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int[] f42159p0 = {0, -16777216};

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final int[] f42160q0 = {-16777216, 0};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f42161H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f42162L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f42163M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f42164Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f42165T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f42166U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f42167V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f42168W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f42169a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f42170a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f42171b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f42172b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f42173c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f42174c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f42175d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f42176d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f42177e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f42178e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f42179f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Paint f42180f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f42181g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Paint f42182g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float[] f42183h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Paint f42184h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Paint f42185i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f42186j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Rect f42187j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f42188k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Rect f42189k0;
    public int l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public RectF f42190l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public RectF f42191m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f42192n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Paint f42193o0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f42194x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f42195y;

    public AlphaGradientFrameLayout(Context context) {
        super(context);
        int[] iArr = f42159p0;
        this.f42169a = iArr;
        int[] iArr2 = f42160q0;
        this.f42171b = iArr2;
        this.f42173c = iArr;
        this.f42175d = iArr2;
        this.f42186j = -1;
        this.f42188k = -1;
        this.l = -1;
        this.f42194x = -1;
        this.f42195y = -1;
        this.f42161H = -1;
        this.f42162L = -1;
        this.f42163M = -1;
        this.f42164Q = 0.0f;
        this.f42165T = 0.0f;
        a(null, 0);
    }

    public final void a(AttributeSet attributeSet, int i10) {
        int iApplyDimension = (int) TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, P0.f38137a, i10, 0);
            int i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.f42166U = (i11 & 1) == 1;
            this.f42167V = (i11 & 2) == 2;
            this.f42168W = (i11 & 4) == 4;
            this.f42170a0 = (i11 & 8) == 8;
            this.f42172b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, iApplyDimension);
            this.f42174c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, iApplyDimension);
            this.f42176d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, iApplyDimension);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, iApplyDimension);
            this.f42178e0 = dimensionPixelSize;
            if (this.f42166U && this.f42172b0 > 0) {
                this.f42192n0 |= 1;
            }
            if (this.f42168W && this.f42176d0 > 0) {
                this.f42192n0 |= 4;
            }
            if (this.f42167V && this.f42174c0 > 0) {
                this.f42192n0 |= 2;
            }
            if (this.f42170a0 && dimensionPixelSize > 0) {
                this.f42192n0 |= 8;
            }
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f42178e0 = iApplyDimension;
            this.f42176d0 = iApplyDimension;
            this.f42174c0 = iApplyDimension;
            this.f42172b0 = iApplyDimension;
        }
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        Paint paint = new Paint(1);
        this.f42180f0 = paint;
        paint.setXfermode(porterDuffXfermode);
        Paint paint2 = new Paint(1);
        this.f42182g0 = paint2;
        paint2.setXfermode(porterDuffXfermode);
        Paint paint3 = new Paint(1);
        this.f42184h0 = paint3;
        paint3.setXfermode(porterDuffXfermode);
        Paint paint4 = new Paint(1);
        this.f42185i0 = paint4;
        paint4.setXfermode(porterDuffXfermode);
        this.f42187j0 = new Rect();
        this.f42190l0 = new RectF();
        this.f42189k0 = new Rect();
        this.f42191m0 = new RectF();
    }

    public final void b(int[] iArr, float[] fArr) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("needs >= 2 number of colors");
        }
        if (iArr.length != fArr.length) {
            throw new IllegalArgumentException("color and position arrays must be of equal length");
        }
        this.f42171b = iArr;
        this.f42179f = fArr;
        int i10 = this.f42192n0 | 2;
        this.f42192n0 = i10;
        if (i10 != 0) {
            invalidate();
        }
    }

    public final void c(int[] iArr, float[] fArr) {
        if (getResources().getBoolean(R.bool.isrtl)) {
            if (iArr.length < 2) {
                throw new IllegalArgumentException("needs >= 2 number of colors");
            }
            if (fArr != null && iArr.length != fArr.length) {
                throw new IllegalArgumentException("color and position arrays must be of equal length");
            }
            this.f42173c = iArr;
            this.f42181g = fArr;
            int i10 = this.f42192n0 | 4;
            this.f42192n0 = i10;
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
        this.f42175d = iArr;
        this.f42183h = fArr;
        int i11 = this.f42192n0 | 8;
        this.f42192n0 = i11;
        if (i11 != 0) {
            invalidate();
        }
    }

    public final void d(int i10, int i11) {
        if (this.f42172b0 != i10) {
            this.f42172b0 = i10;
            this.f42192n0 |= 1;
        }
        if (this.f42176d0 != 0) {
            this.f42176d0 = 0;
            this.f42192n0 |= 4;
        }
        if (this.f42174c0 != i11) {
            this.f42174c0 = i11;
            this.f42192n0 |= 2;
        }
        if (this.f42178e0 != 0) {
            this.f42178e0 = 0;
            this.f42192n0 |= 8;
        }
        if (this.f42192n0 != 0) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        boolean z10 = this.f42166U || this.f42167V || this.f42168W || this.f42170a0;
        if (getVisibility() == 8 || width == 0 || height == 0 || !z10) {
            super.dispatchDraw(canvas);
            return;
        }
        int i10 = this.f42192n0;
        if ((i10 & 1) == 1) {
            this.f42192n0 = i10 & (-2);
            int iMin = Math.min(this.f42172b0, (getHeight() - getPaddingTop()) - getPaddingBottom());
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int i11 = iMin + paddingTop;
            this.f42187j0.set(paddingLeft, paddingTop, getWidth() - getPaddingRight(), i11);
            float f10 = paddingLeft;
            this.f42180f0.setShader(new LinearGradient(f10, paddingTop, f10, i11, this.f42169a, this.f42177e, Shader.TileMode.CLAMP));
        }
        int i12 = this.f42192n0;
        if ((i12 & 4) == 4) {
            this.f42192n0 = i12 & (-5);
            int iMin2 = Math.min(this.f42176d0, (getWidth() - getPaddingLeft()) - getPaddingRight());
            int paddingLeft2 = this.l;
            if (paddingLeft2 == -1) {
                paddingLeft2 = getPaddingLeft();
            }
            int paddingTop2 = this.f42186j;
            if (paddingTop2 == -1) {
                paddingTop2 = getPaddingTop();
            }
            int i13 = this.f42194x;
            if (i13 == -1) {
                i13 = paddingLeft2 + iMin2;
            }
            int height2 = this.f42188k;
            if (height2 == -1) {
                height2 = getHeight() - getPaddingBottom();
            }
            float f11 = paddingLeft2;
            float f12 = paddingTop2;
            float f13 = i13;
            this.f42190l0.set(f11, f12, f13, height2);
            this.f42184h0.setShader(new LinearGradient(f11, f12, f13, f12, this.f42173c, this.f42181g, Shader.TileMode.CLAMP));
        }
        int i14 = this.f42192n0;
        if ((i14 & 2) == 2) {
            this.f42192n0 = i14 & (-3);
            int height3 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int iMin3 = Math.min(this.f42174c0, height3);
            int paddingLeft3 = getPaddingLeft();
            int paddingTop3 = (getPaddingTop() + height3) - iMin3;
            int i15 = iMin3 + paddingTop3;
            this.f42189k0.set(paddingLeft3, paddingTop3, getWidth() - getPaddingRight(), i15);
            float f14 = paddingLeft3;
            this.f42182g0.setShader(new LinearGradient(f14, paddingTop3, f14, i15, this.f42171b, this.f42179f, Shader.TileMode.CLAMP));
        }
        int i16 = this.f42192n0;
        if ((i16 & 8) == 8) {
            this.f42192n0 = i16 & (-9);
            int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int iMin4 = Math.min(this.f42178e0, width2);
            int paddingLeft4 = this.f42162L;
            if (paddingLeft4 == -1) {
                paddingLeft4 = (getPaddingLeft() + width2) - iMin4;
            }
            int paddingTop4 = this.f42195y;
            if (paddingTop4 == -1) {
                paddingTop4 = getPaddingTop();
            }
            int i17 = this.f42163M;
            if (i17 == -1) {
                i17 = paddingLeft4 + iMin4;
            }
            int height4 = this.f42161H;
            if (height4 == -1) {
                height4 = getHeight() - getPaddingBottom();
            }
            float f15 = paddingLeft4;
            float f16 = paddingTop4;
            float f17 = i17;
            this.f42191m0.set(f15, f16, f17, height4);
            this.f42185i0.setShader(new LinearGradient(f15, f16, f17, f16, this.f42175d, this.f42183h, Shader.TileMode.CLAMP));
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.f42193o0, 31);
        super.dispatchDraw(canvas);
        if (this.f42166U && this.f42172b0 > 0) {
            canvas.drawRect(this.f42187j0, this.f42180f0);
        }
        if (this.f42167V && this.f42174c0 > 0) {
            canvas.drawRect(this.f42189k0, this.f42182g0);
        }
        boolean z11 = this.l >= this.f42194x || this.f42186j >= this.f42188k;
        if (this.f42168W && (this.f42176d0 > 0 || !z11)) {
            RectF rectF = this.f42190l0;
            float f18 = this.f42164Q;
            canvas.drawRoundRect(rectF, f18, f18, this.f42184h0);
        }
        boolean z12 = this.f42162L >= this.f42163M || this.f42195y >= this.f42161H;
        if (this.f42170a0 && (this.f42178e0 > 0 || !z12)) {
            RectF rectF2 = this.f42191m0;
            float f19 = this.f42165T;
            canvas.drawRoundRect(rectF2, f19, f19, this.f42185i0);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public int[] getBottomFadeColors() {
        return this.f42171b;
    }

    public float[] getBottomFadePositions() {
        return this.f42179f;
    }

    public int[] getEndFadeColors() {
        return getResources().getBoolean(R.bool.isrtl) ? getLeftFadeColors() : getRightFadeColors();
    }

    public float[] getEndFadePositions() {
        return getResources().getBoolean(R.bool.isrtl) ? getLeftFadePositions() : getRightFadePositions();
    }

    public Rect getFadeSizes() {
        return new Rect(this.f42176d0, this.f42172b0, this.f42178e0, this.f42174c0);
    }

    public int[] getLeftFadeColors() {
        return this.f42173c;
    }

    public float[] getLeftFadePositions() {
        return this.f42181g;
    }

    public int[] getRightFadeColors() {
        return this.f42175d;
    }

    public float[] getRightFadePositions() {
        return this.f42183h;
    }

    public int[] getTopFadeColors() {
        return this.f42169a;
    }

    public float[] getTopFadePositions() {
        return this.f42177e;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            this.f42192n0 |= 12;
        }
        if (i11 != i13) {
            this.f42192n0 |= 3;
        }
    }

    public void setCanvasLayerPaint(Paint paint) {
        this.f42193o0 = paint;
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
            if (this.f42176d0 != i10) {
                this.f42176d0 = i10;
                this.f42192n0 |= 4;
            }
        } else if (this.f42178e0 != i10) {
            this.f42178e0 = i10;
            this.f42192n0 |= 8;
        }
        if (this.f42192n0 != 0) {
            invalidate();
        }
    }

    public void setLeftGradientCornerRadius(float f10) {
        if (this.f42164Q != f10) {
            this.f42164Q = f10;
            this.f42192n0 |= 4;
        }
        if (this.f42192n0 != 0) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        if (getPaddingLeft() != i10) {
            this.f42192n0 |= 4;
        }
        if (getPaddingTop() != i11) {
            this.f42192n0 |= 1;
        }
        if (getPaddingRight() != i12) {
            this.f42192n0 |= 8;
        }
        if (getPaddingBottom() != i13) {
            this.f42192n0 |= 2;
        }
        super.setPadding(i10, i11, i12, i13);
    }

    public void setRightGradientCornerRadius(float f10) {
        if (this.f42165T != f10) {
            this.f42165T = f10;
            this.f42192n0 |= 8;
        }
        if (this.f42192n0 != 0) {
            invalidate();
        }
    }

    public AlphaGradientFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int[] iArr = f42159p0;
        this.f42169a = iArr;
        int[] iArr2 = f42160q0;
        this.f42171b = iArr2;
        this.f42173c = iArr;
        this.f42175d = iArr2;
        this.f42186j = -1;
        this.f42188k = -1;
        this.l = -1;
        this.f42194x = -1;
        this.f42195y = -1;
        this.f42161H = -1;
        this.f42162L = -1;
        this.f42163M = -1;
        this.f42164Q = 0.0f;
        this.f42165T = 0.0f;
        a(attributeSet, 0);
    }

    public AlphaGradientFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        int[] iArr = f42159p0;
        this.f42169a = iArr;
        int[] iArr2 = f42160q0;
        this.f42171b = iArr2;
        this.f42173c = iArr;
        this.f42175d = iArr2;
        this.f42186j = -1;
        this.f42188k = -1;
        this.l = -1;
        this.f42194x = -1;
        this.f42195y = -1;
        this.f42161H = -1;
        this.f42162L = -1;
        this.f42163M = -1;
        this.f42164Q = 0.0f;
        this.f42165T = 0.0f;
        a(attributeSet, i10);
    }
}
