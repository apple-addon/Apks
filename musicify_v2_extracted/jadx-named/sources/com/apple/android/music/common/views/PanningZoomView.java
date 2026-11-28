package com.apple.android.music.common.views;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.apple.android.music.playback.C13449BR;
import java.util.LinkedList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PanningZoomView extends View implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {

    /* JADX INFO: renamed from: H */
    public float f43614H;

    /* JADX INFO: renamed from: L */
    public float f43615L;

    /* JADX INFO: renamed from: M */
    public float f43616M;

    /* JADX INFO: renamed from: Q */
    public int f43617Q;

    /* JADX INFO: renamed from: T */
    public int f43618T;

    /* JADX INFO: renamed from: U */
    public int f43619U;

    /* JADX INFO: renamed from: V */
    public int f43620V;

    /* JADX INFO: renamed from: W */
    public int f43621W;

    /* JADX INFO: renamed from: a */
    public final Context f43622a;

    /* JADX INFO: renamed from: a0 */
    public int f43623a0;

    /* JADX INFO: renamed from: b */
    public BitmapDrawable f43624b;

    /* JADX INFO: renamed from: b0 */
    public Rect f43625b0;

    /* JADX INFO: renamed from: c */
    public final Paint f43626c;

    /* JADX INFO: renamed from: c0 */
    public boolean f43627c0;

    /* JADX INFO: renamed from: d */
    public final Path f43628d;

    /* JADX INFO: renamed from: d0 */
    public int f43629d0;

    /* JADX INFO: renamed from: e */
    public final Rect f43630e;

    /* JADX INFO: renamed from: e0 */
    public final float[] f43631e0;

    /* JADX INFO: renamed from: f */
    public int f43632f;

    /* JADX INFO: renamed from: f0 */
    public final Matrix f43633f0;

    /* JADX INFO: renamed from: g */
    public int f43634g;

    /* JADX INFO: renamed from: g0 */
    public float f43635g0;

    /* JADX INFO: renamed from: h */
    public float f43636h;

    /* JADX INFO: renamed from: h0 */
    public float f43637h0;

    /* JADX INFO: renamed from: i0 */
    public float f43638i0;

    /* JADX INFO: renamed from: j */
    public float f43639j;

    /* JADX INFO: renamed from: j0 */
    public float f43640j0;

    /* JADX INFO: renamed from: k */
    public int f43641k;

    /* JADX INFO: renamed from: k0 */
    public float f43642k0;

    /* JADX INFO: renamed from: l */
    public ScaleGestureDetector f43643l;

    /* JADX INFO: renamed from: l0 */
    public int f43644l0;

    /* JADX INFO: renamed from: m0 */
    public int f43645m0;

    /* JADX INFO: renamed from: n0 */
    public AnimatorSet f43646n0;

    /* JADX INFO: renamed from: o0 */
    public final LinkedList<Animator> f43647o0;

    /* JADX INFO: renamed from: p0 */
    public final AccelerateInterpolator f43648p0;

    /* JADX INFO: renamed from: x */
    public float f43649x;

    /* JADX INFO: renamed from: y */
    public float f43650y;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.PanningZoomView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12100a extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public C12100a() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            PanningZoomView panningZoomView = PanningZoomView.this;
            if (panningZoomView.f43646n0 != null) {
                return true;
            }
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            float f10 = panningZoomView.f43642k0;
            float f11 = f10 * scaleFactor;
            panningZoomView.f43642k0 = f11;
            float f12 = panningZoomView.f43650y;
            if (f11 > f12) {
                panningZoomView.f43642k0 = f12;
                scaleFactor = f12 / f10;
            }
            float f13 = panningZoomView.f43640j0;
            float f14 = panningZoomView.f43642k0;
            float f15 = f13 * f14;
            int i10 = panningZoomView.f43644l0;
            if (f15 <= i10 || panningZoomView.f43638i0 * f14 <= panningZoomView.f43645m0) {
                panningZoomView.f43633f0.postScale(scaleFactor, scaleFactor, i10 / 2, panningZoomView.f43645m0 / 2);
            } else {
                panningZoomView.f43633f0.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            }
            panningZoomView.invalidate();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            PanningZoomView panningZoomView = PanningZoomView.this;
            panningZoomView.f43633f0.getValues(panningZoomView.f43631e0);
            float f10 = panningZoomView.f43631e0[0];
            float f11 = panningZoomView.f43614H;
            if (f10 < f11) {
                ObjectAnimator duration = ObjectAnimator.ofFloat(panningZoomView, "scaleFactor", f11).setDuration(500L);
                AccelerateInterpolator accelerateInterpolator = panningZoomView.f43648p0;
                duration.setInterpolator(accelerateInterpolator);
                duration.addUpdateListener(panningZoomView);
                duration.addListener(panningZoomView);
                LinkedList<Animator> linkedList = panningZoomView.f43647o0;
                linkedList.clear();
                linkedList.add(duration);
                float xPos = panningZoomView.getXPos();
                float f12 = panningZoomView.f43619U;
                if (xPos > f12) {
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(panningZoomView, "xPos", f12).setDuration(500L);
                    duration2.setInterpolator(accelerateInterpolator);
                    linkedList.add(duration2);
                }
                float yPos = panningZoomView.getYPos();
                float f13 = panningZoomView.f43621W;
                if (yPos > f13) {
                    ObjectAnimator duration3 = ObjectAnimator.ofFloat(panningZoomView, "yPos", f13).setDuration(500L);
                    duration3.setInterpolator(accelerateInterpolator);
                    linkedList.add(duration3);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                panningZoomView.f43646n0 = animatorSet;
                animatorSet.playTogether(linkedList);
                panningZoomView.f43646n0.start();
            }
        }
    }

    public PanningZoomView(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m16168a(boolean z10) {
        AnimatorSet animatorSet;
        Matrix matrix = this.f43633f0;
        float[] fArr = this.f43631e0;
        matrix.getValues(fArr);
        float f10 = fArr[2];
        float f11 = fArr[5];
        float f12 = fArr[0];
        if (z10 && (animatorSet = this.f43646n0) != null) {
            animatorSet.end();
        }
        if (this.f43646n0 == null || z10) {
            float f13 = this.f43632f * f12;
            float f14 = f13 + f10;
            float f15 = this.f43620V;
            if (f14 < f15) {
                fArr[2] = f15 - f13;
            }
            float f16 = this.f43634g * f12;
            float f17 = f16 + f11;
            float f18 = this.f43623a0;
            if (f17 < f18) {
                fArr[5] = f18 - f16;
            }
        }
        float f19 = this.f43619U;
        if (f10 > f19) {
            fArr[2] = f19;
        }
        float f20 = this.f43621W;
        if (f11 > f20) {
            fArr[5] = f20;
        }
        matrix.setValues(fArr);
    }

    /* JADX INFO: renamed from: b */
    public final void m16169b(Rect rect) {
        Matrix matrix = this.f43633f0;
        float[] fArr = this.f43631e0;
        matrix.getValues(fArr);
        float f10 = fArr[2];
        float f11 = fArr[5];
        float f12 = fArr[0];
        float f13 = this.f43619U - f10;
        float f14 = this.f43621W - f11;
        int i10 = (int) (f13 / f12);
        rect.left = i10;
        int i11 = (int) (f14 / f12);
        rect.top = i11;
        rect.right = i10 + ((int) (this.f43617Q / f12));
        rect.bottom = i11 + ((int) (this.f43618T / f12));
    }

    /* JADX INFO: renamed from: c */
    public final void m16170c() {
        this.f43614H = Math.max((this.f43617Q * 1.0f) / this.f43632f, (this.f43618T * 1.0f) / this.f43634g);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.f43629d0 == 1) {
            this.f43621W = (measuredHeight - this.f43618T) / 2;
            this.f43619U = (measuredWidth - this.f43617Q) / 2;
        } else {
            this.f43619U = (int) this.f43615L;
            this.f43621W = (int) this.f43616M;
        }
        this.f43620V = this.f43619U + this.f43617Q;
        this.f43623a0 = this.f43621W + this.f43618T;
        this.f43625b0 = new Rect(this.f43619U, this.f43621W, this.f43620V, this.f43623a0);
        if (this.f43627c0) {
            this.f43649x = this.f43614H;
            return;
        }
        float fMin = Math.min(Math.max((measuredWidth * 1.0f) / this.f43632f, (measuredHeight * 1.0f) / this.f43634g), this.f43614H);
        this.f43649x = fMin;
        this.f43650y = fMin * 12.0f;
    }

    /* JADX INFO: renamed from: d */
    public final void m16171d() {
        Path path = this.f43628d;
        path.reset();
        int i10 = this.f43629d0;
        if (i10 == 1) {
            path.addCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, this.f43617Q / 2, Path.Direction.CW);
        } else if (i10 == 2) {
            path.addRect(this.f43619U, this.f43621W, this.f43620V, this.f43623a0, Path.Direction.CW);
        }
    }

    public float getScaleFactor() {
        Matrix matrix = this.f43633f0;
        float[] fArr = this.f43631e0;
        matrix.getValues(fArr);
        return fArr[0];
    }

    public float getXPos() {
        Matrix matrix = this.f43633f0;
        float[] fArr = this.f43631e0;
        matrix.getValues(fArr);
        return fArr[2];
    }

    public float getYPos() {
        Matrix matrix = this.f43633f0;
        float[] fArr = this.f43631e0;
        matrix.getValues(fArr);
        return fArr[5];
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f43646n0 = null;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f43624b != null) {
            canvas.save();
            canvas.setMatrix(this.f43633f0);
            this.f43624b.draw(canvas);
            if (this.f43629d0 != 0) {
                canvas.drawARGB(C13449BR.isActivated, 255, 255, 255);
            }
            canvas.restore();
            canvas.clipPath(this.f43628d);
            Rect rect = this.f43630e;
            m16169b(rect);
            Bitmap bitmap = this.f43624b.getBitmap();
            if (bitmap.isRecycled()) {
                return;
            }
            canvas.drawBitmap(bitmap, rect, this.f43625b0, this.f43626c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f43625b0 = new Rect(this.f43619U, this.f43621W, this.f43620V, this.f43623a0);
        m16171d();
        this.f43644l0 = getMeasuredWidth();
        this.f43645m0 = getMeasuredHeight();
        if (this.f43632f <= 0 || this.f43634g <= 0) {
            return;
        }
        if (!this.f43627c0 && (this.f43617Q == 0 || this.f43618T == 0)) {
            this.f43617Q = getMeasuredWidth();
            this.f43618T = getMeasuredHeight();
        }
        if (this.f43627c0) {
            return;
        }
        float f10 = this.f43649x;
        m16170c();
        if (f10 != this.f43649x) {
            invalidate();
        }
        float fMax = Math.max(this.f43614H, Math.min(this.f43644l0 / this.f43632f, this.f43645m0 / this.f43634g));
        Matrix matrix = this.f43633f0;
        matrix.setScale(fMax, fMax);
        this.f43642k0 = 1.0f;
        float f11 = this.f43645m0 - (this.f43634g * fMax);
        float f12 = this.f43644l0 - (fMax * this.f43632f);
        float f13 = f11 / 2.0f;
        this.f43635g0 = f13;
        float f14 = f12 / 2.0f;
        this.f43637h0 = f14;
        matrix.postTranslate(f14, f13);
        this.f43640j0 = this.f43644l0 - (this.f43637h0 * 2.0f);
        this.f43638i0 = this.f43645m0 - (this.f43635g0 * 2.0f);
        m16168a(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f43627c0 || !isEnabled() || this.f43646n0 != null) {
            return false;
        }
        ScaleGestureDetector scaleGestureDetector = this.f43643l;
        if (scaleGestureDetector != null) {
            scaleGestureDetector.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f43636h = x10;
            this.f43639j = y10;
            this.f43641k = motionEvent.getPointerId(0);
            return true;
        }
        if (action == 1) {
            this.f43641k = -1;
            return true;
        }
        if (action != 2) {
            if (action == 3) {
                this.f43641k = -1;
                return true;
            }
            if (action == 6) {
                int action2 = (motionEvent.getAction() & 65280) >> 8;
                if (motionEvent.getPointerId(action2) == this.f43641k) {
                    int i10 = action2 == 0 ? 1 : 0;
                    this.f43636h = motionEvent.getX(i10);
                    this.f43639j = motionEvent.getY(i10);
                    this.f43641k = motionEvent.getPointerId(i10);
                }
            }
            return true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(this.f43641k);
        float x11 = motionEvent.getX(iFindPointerIndex);
        float y11 = motionEvent.getY(iFindPointerIndex);
        ScaleGestureDetector scaleGestureDetector2 = this.f43643l;
        if (scaleGestureDetector2 != null && !scaleGestureDetector2.isInProgress()) {
            this.f43633f0.postTranslate(x11 - this.f43636h, y11 - this.f43639j);
            m16168a(false);
            invalidate();
        }
        this.f43636h = x11;
        this.f43639j = y11;
        return true;
    }

    public void setScaleFactor(float f10) {
        Matrix matrix = this.f43633f0;
        float[] fArr = this.f43631e0;
        matrix.getValues(fArr);
        fArr[0] = f10;
        fArr[4] = f10;
        matrix.setValues(fArr);
    }

    public void setXPos(float f10) {
        Matrix matrix = this.f43633f0;
        float[] fArr = this.f43631e0;
        matrix.getValues(fArr);
        fArr[2] = f10;
        matrix.setValues(fArr);
    }

    public void setYPos(float f10) {
        Matrix matrix = this.f43633f0;
        float[] fArr = this.f43631e0;
        matrix.getValues(fArr);
        fArr[5] = f10;
        matrix.setValues(fArr);
    }

    public PanningZoomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PanningZoomView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43641k = -1;
        this.f43631e0 = new float[9];
        this.f43647o0 = new LinkedList<>();
        this.f43648p0 = new AccelerateInterpolator();
        this.f43622a = context;
        setLayerType(1, null);
        this.f43626c = new Paint();
        this.f43628d = new Path();
        this.f43630e = new Rect();
        this.f43633f0 = new Matrix();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
