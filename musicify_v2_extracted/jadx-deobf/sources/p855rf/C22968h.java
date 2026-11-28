package p855rf;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.apple.android.music.playback.C13449BR;
import p472We.C7477a;

/* JADX INFO: renamed from: rf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C22968h extends LinearLayoutCompat {

    /* JADX INFO: renamed from: M */
    public Drawable f76769M;

    /* JADX INFO: renamed from: Q */
    public final Rect f76770Q;

    /* JADX INFO: renamed from: T */
    public final Rect f76771T;

    /* JADX INFO: renamed from: U */
    public int f76772U;

    /* JADX INFO: renamed from: V */
    public final boolean f76773V;

    /* JADX INFO: renamed from: W */
    public boolean f76774W;

    public C22968h(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f76769M;
        if (drawable != null) {
            if (this.f76774W) {
                this.f76774W = false;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                boolean z10 = this.f76773V;
                Rect rect = this.f76770Q;
                if (z10) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                int i10 = this.f76772U;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Rect rect2 = this.f76771T;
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
        Drawable drawable = this.f76769M;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f76769M;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f76769M.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f76769M;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f76772U;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f76769M;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f76774W = z10 | this.f76774W;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f76774W = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f76769M;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f76769M);
            }
            this.f76769M = drawable;
            this.f76774W = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f76772U == 119) {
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
        if (this.f76772U != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f76772U = i10;
            if (i10 == 119 && this.f76769M != null) {
                this.f76769M.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f76769M;
    }

    public C22968h(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C22968h(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f76770Q = new Rect();
        this.f76771T = new Rect();
        this.f76772U = C13449BR.duration;
        this.f76773V = true;
        this.f76774W = false;
        TypedArray typedArrayM29318d = C22984x.m29318d(context, attributeSet, C7477a.f25387u, i10, 0, new int[0]);
        this.f76772U = typedArrayM29318d.getInt(1, this.f76772U);
        Drawable drawable = typedArrayM29318d.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f76773V = typedArrayM29318d.getBoolean(2, true);
        typedArrayM29318d.recycle();
    }
}
