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
import com.apple.android.music.P0;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CircleProgressView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f42209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f42210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f42211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f42212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObjectAnimator f42213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f42214h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f42215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f42216k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f42217a;

        public a(float f10) {
            this.f42217a = f10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            CircleProgressView circleProgressView = CircleProgressView.this;
            float f10 = circleProgressView.f42209c;
            circleProgressView.f42209c = I6.P.a(this.f42217a, f10, animatedFraction, f10);
            circleProgressView.invalidate();
        }
    }

    public CircleProgressView(Context context) {
        this(context, null, 0);
    }

    public Paint getPaint() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.f42207a);
        paint.setStrokeWidth(getStrokeWidth());
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    public final float getProgress() {
        return this.f42209c;
    }

    public float getStrokeWidth() {
        return this.f42212f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(this.f42211e, -90.0f, (int) (this.f42209c * 360.0f), false, this.f42210d);
        canvas.save();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String string;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f42209c != 0.0f) {
            try {
                string = getResources().getString(R.string.play_button_progress, Integer.valueOf(((int) this.f42209c) * 100));
            } catch (Exception unused) {
                string = getResources().getString(R.string.ax_play_button_progress_false, Integer.valueOf(((int) this.f42209c) * 100));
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
        int i12 = this.f42215j;
        int i13 = this.f42216k;
        int i14 = this.f42208b;
        if (i14 == 0) {
            this.f42208b = getMeasuredWidth();
        }
        this.f42215j = (getMeasuredWidth() - this.f42208b) / 2;
        int measuredHeight = getMeasuredHeight();
        int i15 = this.f42208b;
        int i16 = (measuredHeight - i15) / 2;
        this.f42216k = i16;
        if (i12 == this.f42215j && i13 == i16 && i14 == i15) {
            return;
        }
        int strokeWidth = ((int) getStrokeWidth()) / 2;
        RectF rectF = this.f42211e;
        int i17 = this.f42215j;
        int i18 = this.f42216k;
        int i19 = this.f42208b;
        rectF.set(strokeWidth + i17, strokeWidth + i18, (i19 - strokeWidth) + i17, (i19 - strokeWidth) + i18);
    }

    public void setIsAnimated(boolean z10) {
        this.f42214h = z10;
    }

    public final void setProgress(float f10) {
        if (this.f42209c == f10) {
            return;
        }
        if (this.f42214h) {
            ObjectAnimator objectAnimator = this.f42213g;
            if (objectAnimator != null) {
                objectAnimator.end();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "sweepAngle", this.f42209c, f10);
            this.f42213g = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(750L);
            this.f42213g.setInterpolator(new CycleInterpolator(Math.abs(f10 - this.f42209c)));
            this.f42213g.addUpdateListener(new a(f10));
            this.f42213g.start();
        } else {
            this.f42209c = Math.min(1.0f, f10);
        }
        invalidate();
    }

    public void setStrokeWith(float f10) {
        this.f42212f = f10;
    }

    public void setTintColor(int i10) {
        this.f42207a = i10;
        com.apple.android.music.utils.F.e(0.4f, i10);
        this.f42210d.setColor(i10);
    }

    public CircleProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42214h = true;
        this.f42215j = 0;
        this.f42216k = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38139c, i10, 0);
        this.f42212f = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, (int) getResources().getDimension(R.dimen.tune_taste_profile_progress_thickness2));
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            this.f42208b = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0) * 2;
        } else {
            this.f42208b = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        }
        this.f42207a = typedArrayObtainStyledAttributes.getColor(1, getResources().getColor(R.color.color_primary));
        typedArrayObtainStyledAttributes.recycle();
        this.f42209c = 0.0f;
        this.f42210d = getPaint();
        if (this.f42208b == 0) {
            this.f42208b = getMeasuredWidth();
        }
        this.f42211e = new RectF();
        int strokeWidth = ((int) getStrokeWidth()) / 2;
        RectF rectF = this.f42211e;
        float f10 = strokeWidth;
        float f11 = this.f42208b - strokeWidth;
        rectF.set(f10, f10, f11, f11);
        setWillNotDraw(false);
    }
}
