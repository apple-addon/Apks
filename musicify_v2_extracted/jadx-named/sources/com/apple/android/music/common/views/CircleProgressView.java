package com.apple.android.music.common.views;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.CycleInterpolator;
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15493F;
import p177I6.C2282P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CircleProgressView extends View {

    /* JADX INFO: renamed from: a */
    public int f43404a;

    /* JADX INFO: renamed from: b */
    public int f43405b;

    /* JADX INFO: renamed from: c */
    public float f43406c;

    /* JADX INFO: renamed from: d */
    public final Paint f43407d;

    /* JADX INFO: renamed from: e */
    public final RectF f43408e;

    /* JADX INFO: renamed from: f */
    public float f43409f;

    /* JADX INFO: renamed from: g */
    public ObjectAnimator f43410g;

    /* JADX INFO: renamed from: h */
    public boolean f43411h;

    /* JADX INFO: renamed from: j */
    public int f43412j;

    /* JADX INFO: renamed from: k */
    public int f43413k;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.CircleProgressView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12048a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f43414a;

        public C12048a(float f10) {
            this.f43414a = f10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            CircleProgressView circleProgressView = CircleProgressView.this;
            float f10 = circleProgressView.f43406c;
            circleProgressView.f43406c = C2282P.m3637a(this.f43414a, f10, animatedFraction, f10);
            circleProgressView.invalidate();
        }
    }

    public CircleProgressView(Context context) {
        this(context, null, 0);
    }

    public Paint getPaint() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f43404a);
        paint.setStrokeWidth(getStrokeWidth());
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public final float getProgress() {
        return this.f43406c;
    }

    public float getStrokeWidth() {
        return this.f43409f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(this.f43408e, -90.0f, (int) (this.f43406c * 360.0f), false, this.f43407d);
        canvas.save();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f43406c != 0.0f) {
            try {
                string = getResources().getString(R.string.play_button_progress, Integer.valueOf(((int) this.f43406c) * 100));
            } catch (Exception unused) {
                string = getResources().getString(R.string.ax_play_button_progress_false, Integer.valueOf(((int) this.f43406c) * 100));
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            accessibilityNodeInfo.setText(string);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int i12 = this.f43412j;
        int i13 = this.f43413k;
        int i14 = this.f43405b;
        if (i14 == 0) {
            this.f43405b = getMeasuredWidth();
        }
        this.f43412j = (getMeasuredWidth() - this.f43405b) / 2;
        int measuredHeight = getMeasuredHeight();
        int i15 = this.f43405b;
        int i16 = (measuredHeight - i15) / 2;
        this.f43413k = i16;
        if (i12 == this.f43412j && i13 == i16 && i14 == i15) {
            return;
        }
        int strokeWidth = ((int) getStrokeWidth()) / 2;
        RectF rectF = this.f43408e;
        int i17 = this.f43412j;
        int i18 = this.f43413k;
        int i19 = this.f43405b;
        rectF.set(strokeWidth + i17, strokeWidth + i18, (i19 - strokeWidth) + i17, (i19 - strokeWidth) + i18);
    }

    public void setIsAnimated(boolean z10) {
        this.f43411h = z10;
    }

    public final void setProgress(float f10) {
        if (this.f43406c == f10) {
            return;
        }
        if (this.f43411h) {
            ObjectAnimator objectAnimator = this.f43410g;
            if (objectAnimator != null) {
                objectAnimator.end();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "sweepAngle", this.f43406c, f10);
            this.f43410g = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(750L);
            this.f43410g.setInterpolator(new CycleInterpolator(Math.abs(f10 - this.f43406c)));
            this.f43410g.addUpdateListener(new C12048a(f10));
            this.f43410g.start();
        } else {
            this.f43406c = Math.min(1.0f, f10);
        }
        invalidate();
    }

    public void setStrokeWith(float f10) {
        this.f43409f = f10;
    }

    public void setTintColor(int i10) {
        this.f43404a = i10;
        C15493F.m19325e(0.4f, i10);
        this.f43407d.setColor(i10);
    }

    public CircleProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43411h = true;
        this.f43412j = 0;
        this.f43413k = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38764c, i10, 0);
        this.f43409f = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, (int) getResources().getDimension(R.dimen.tune_taste_profile_progress_thickness2));
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            this.f43405b = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0) * 2;
        } else {
            this.f43405b = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        }
        this.f43404a = typedArrayObtainStyledAttributes.getColor(1, getResources().getColor(R.color.color_primary));
        typedArrayObtainStyledAttributes.recycle();
        this.f43406c = 0.0f;
        this.f43407d = getPaint();
        if (this.f43405b == 0) {
            this.f43405b = getMeasuredWidth();
        }
        this.f43408e = new RectF();
        int strokeWidth = ((int) getStrokeWidth()) / 2;
        RectF rectF = this.f43408e;
        float f10 = strokeWidth;
        float f11 = this.f43405b - strokeWidth;
        rectF.set(f10, f10, f11, f11);
        setWillNotDraw(false);
    }
}
