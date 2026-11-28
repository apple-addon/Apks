package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.apple.android.music.C10587P0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b!\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nR*\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R*\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R*\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R*\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R*\u0010#\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u000e\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R*\u0010'\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u000e\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012R*\u0010+\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u000e\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012¨\u0006,"}, m26487d2 = {"Lcom/apple/android/music/common/views/RoundedRectangleMaskingFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "value", "g", "F", "getMaskInsetTop", "()F", "setMaskInsetTop", "(F)V", "maskInsetTop", "h", "getMaskInsetBottom", "setMaskInsetBottom", "maskInsetBottom", "j", "getMaskInsetLeft", "setMaskInsetLeft", "maskInsetLeft", "k", "getMaskInsetRight", "setMaskInsetRight", "maskInsetRight", "l", "getMaskCornerRadius", "setMaskCornerRadius", "maskCornerRadius", "x", "getMaskCornerRadiusTop", "setMaskCornerRadiusTop", "maskCornerRadiusTop", "y", "getMaskCornerRadiusBottom", "setMaskCornerRadiusBottom", "maskCornerRadiusBottom", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RoundedRectangleMaskingFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: H */
    public static final int[] f43658H = {0, 0};

    /* JADX INFO: renamed from: a */
    public boolean f43659a;

    /* JADX INFO: renamed from: b */
    public boolean f43660b;

    /* JADX INFO: renamed from: c */
    public int f43661c;

    /* JADX INFO: renamed from: d */
    public final RectF f43662d;

    /* JADX INFO: renamed from: e */
    public final RectF f43663e;

    /* JADX INFO: renamed from: f */
    public final Paint f43664f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public float maskInsetTop;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public float maskInsetBottom;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float maskInsetLeft;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public float maskInsetRight;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public float maskCornerRadius;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public float maskCornerRadiusTop;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public float maskCornerRadiusBottom;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedRectangleMaskingFrameLayout(Context context) {
        super(context);
        C19981l.m26525g(context, "context");
        this.f43662d = new RectF();
        this.f43663e = new RectF();
        this.f43664f = new Paint(1);
        m16173b(null, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m16172a() {
        if (this.f43659a) {
            this.f43661c |= 1;
        }
        if (this.f43660b) {
            this.f43661c |= 2;
        }
        if (this.f43661c != 0) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m16173b(AttributeSet attributeSet, int i10) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C10587P0.f38777p, i10, 0);
            C19981l.m26524f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            setMaskInsetTop(typedArrayObtainStyledAttributes.getDimension(6, 0.0f));
            setMaskInsetBottom(typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
            setMaskInsetLeft(typedArrayObtainStyledAttributes.getDimension(4, 0.0f));
            setMaskInsetRight(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
            setMaskCornerRadius(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
            setMaskCornerRadiusTop(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
            setMaskCornerRadiusBottom(typedArrayObtainStyledAttributes.getDimension(1, 0.0f));
            m16174c();
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f43664f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX INFO: renamed from: c */
    public final void m16174c() {
        char c10;
        if (this.maskCornerRadiusTop == 0.0f && this.maskCornerRadiusBottom == 0.0f) {
            setMaskCornerRadiusTop(this.maskCornerRadius);
            setMaskCornerRadiusBottom(this.maskCornerRadius);
        }
        float f10 = this.maskCornerRadiusTop;
        if (f10 == 0.0f && this.maskCornerRadiusBottom == 0.0f) {
            c10 = 0;
        } else if (f10 > 0.0f && this.maskCornerRadiusBottom == 0.0f) {
            c10 = 1;
        } else if (f10 == 0.0f && this.maskCornerRadiusBottom > 0.0f) {
            c10 = 2;
        } else if (f10 == this.maskCornerRadiusBottom) {
            c10 = 1;
        } else {
            c10 = 3;
        }
        this.f43659a = (c10 & 1) == 1;
        this.f43660b = (c10 & 2) == 2;
        m16172a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C19981l.m26525g(canvas, "canvas");
        boolean z10 = this.f43659a || this.f43660b;
        if (getVisibility() == 8 || getWidth() == 0 || getHeight() == 0 || !z10) {
            super.dispatchDraw(canvas);
            return;
        }
        int i10 = this.f43661c;
        int i11 = i10 & 1;
        int[] iArr = f43658H;
        RectF rectF = this.f43662d;
        Paint paint = this.f43664f;
        if (i11 == 1) {
            this.f43661c = i10 & (-2);
            float height = (((getHeight() - getPaddingTop()) - getPaddingBottom()) - this.maskInsetTop) - this.maskInsetBottom;
            if (this.f43659a && this.f43660b) {
                height -= Math.max(this.maskCornerRadiusTop, this.maskCornerRadiusBottom);
            }
            float paddingLeft = getPaddingLeft() + this.maskInsetLeft;
            float paddingTop = getPaddingTop() + this.maskInsetTop;
            float f10 = paddingTop + height;
            rectF.set(paddingLeft, paddingTop, (getWidth() - getPaddingRight()) - this.maskInsetRight, f10);
            paint.setShader(new LinearGradient(paddingLeft, paddingTop, paddingLeft, f10, iArr, (float[]) null, Shader.TileMode.CLAMP));
        }
        int i12 = this.f43661c;
        int i13 = i12 & 2;
        RectF rectF2 = this.f43663e;
        if (i13 == 2) {
            this.f43661c = i12 & (-3);
            float height2 = (((getHeight() - getPaddingTop()) - getPaddingBottom()) - this.maskInsetTop) - this.maskInsetBottom;
            if (this.f43659a && this.f43660b) {
                height2 -= Math.max(this.maskCornerRadiusTop, this.maskCornerRadiusBottom);
            }
            float paddingLeft2 = getPaddingLeft() + this.maskInsetLeft;
            float height3 = (getHeight() - getPaddingBottom()) - this.maskInsetBottom;
            float f11 = height3 - height2;
            rectF2.set(paddingLeft2, f11, (getWidth() - getPaddingRight()) - this.maskInsetRight, height3);
            paint.setShader(new LinearGradient(paddingLeft2, f11, paddingLeft2, height3, iArr, (float[]) null, Shader.TileMode.CLAMP));
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.dispatchDraw(canvas);
        if (this.f43659a) {
            float f12 = this.maskCornerRadiusTop;
            canvas.drawRoundRect(rectF, f12, f12, paint);
        }
        if (this.f43660b) {
            float f13 = this.maskCornerRadiusBottom;
            canvas.drawRoundRect(rectF2, f13, f13, paint);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public final float getMaskCornerRadius() {
        return this.maskCornerRadius;
    }

    public final float getMaskCornerRadiusBottom() {
        return this.maskCornerRadiusBottom;
    }

    public final float getMaskCornerRadiusTop() {
        return this.maskCornerRadiusTop;
    }

    public final float getMaskInsetBottom() {
        return this.maskInsetBottom;
    }

    public final float getMaskInsetLeft() {
        return this.maskInsetLeft;
    }

    public final float getMaskInsetRight() {
        return this.maskInsetRight;
    }

    public final float getMaskInsetTop() {
        return this.maskInsetTop;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i11 == i13 ? i10 != i12 : true) {
            m16172a();
        }
    }

    public final void setMaskCornerRadius(float f10) {
        if (this.maskCornerRadius == f10) {
            return;
        }
        this.maskCornerRadius = f10;
        m16174c();
    }

    public final void setMaskCornerRadiusBottom(float f10) {
        if (this.maskCornerRadiusBottom == f10) {
            return;
        }
        this.maskCornerRadiusBottom = f10;
        m16174c();
    }

    public final void setMaskCornerRadiusTop(float f10) {
        if (this.maskCornerRadiusTop == f10) {
            return;
        }
        this.maskCornerRadiusTop = f10;
        m16174c();
    }

    public final void setMaskInsetBottom(float f10) {
        if (this.maskInsetBottom == f10) {
            return;
        }
        this.maskInsetBottom = f10;
        m16172a();
    }

    public final void setMaskInsetLeft(float f10) {
        if (this.maskInsetLeft == f10) {
            return;
        }
        this.maskInsetLeft = f10;
        m16172a();
    }

    public final void setMaskInsetRight(float f10) {
        if (this.maskInsetRight == f10) {
            return;
        }
        this.maskInsetRight = f10;
        m16172a();
    }

    public final void setMaskInsetTop(float f10) {
        if (this.maskInsetTop == f10) {
            return;
        }
        this.maskInsetTop = f10;
        m16172a();
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        boolean z10 = getPaddingTop() != i11;
        if (getPaddingBottom() != i13) {
            z10 = true;
        }
        if (getPaddingLeft() != i10) {
            z10 = true;
        }
        if (getPaddingRight() == i12 ? z10 : true) {
            m16172a();
        }
        super.setPadding(i10, i11, i12, i13);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedRectangleMaskingFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C19981l.m26525g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedRectangleMaskingFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
        this.f43662d = new RectF();
        this.f43663e = new RectF();
        this.f43664f = new Paint(1);
        m16173b(attributeSet, i10);
    }
}
