package p365rf;

import We.a;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class h extends LinearLayoutCompat {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Drawable f75045M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Rect f75046Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final Rect f75047T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f75048U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final boolean f75049V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f75050W;

    public h(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f75045M;
        if (drawable != null) {
            if (this.f75050W) {
                this.f75050W = false;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                boolean z10 = this.f75049V;
                Rect rect = this.f75046Q;
                if (z10) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                int i10 = this.f75048U;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Rect rect2 = this.f75047T;
                Gravity.apply(i10, intrinsicWidth, intrinsicHeight, rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public final void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f75045M;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f75045M;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f75045M.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f75045M;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f75048U;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f75045M;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f75050W = z10 | this.f75050W;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f75050W = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f75045M;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f75045M);
            }
            this.f75045M = drawable;
            this.f75050W = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f75048U == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i10) {
        if (this.f75048U != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f75048U = i10;
            if (i10 == 119 && this.f75045M != null) {
                this.f75045M.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f75045M;
    }

    public h(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public h(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f75046Q = new Rect();
        this.f75047T = new Rect();
        this.f75048U = BR.duration;
        this.f75049V = true;
        this.f75050W = false;
        TypedArray typedArrayD = x.d(context, attributeSet, a.f25051u, i10, 0, new int[0]);
        this.f75048U = typedArrayD.getInt(1, this.f75048U);
        Drawable drawable = typedArrayD.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f75049V = typedArrayD.getBoolean(2, true);
        typedArrayD.recycle();
    }
}
