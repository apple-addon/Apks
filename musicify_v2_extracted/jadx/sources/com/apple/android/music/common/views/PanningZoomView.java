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
import com.apple.android.music.playback.BR;
import java.util.LinkedList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PanningZoomView extends View implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f42414H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f42415L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f42416M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f42417Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f42418T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f42419U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f42420V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f42421W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f42422a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f42423a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BitmapDrawable f42424b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Rect f42425b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f42426c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f42427c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f42428d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f42429d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f42430e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final float[] f42431e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f42432f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Matrix f42433f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42434g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f42435g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f42436h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f42437h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f42438i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f42439j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f42440j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f42441k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f42442k0;
    public ScaleGestureDetector l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f42443l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f42444m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public AnimatorSet f42445n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final LinkedList<Animator> f42446o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final AccelerateInterpolator f42447p0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f42448x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f42449y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public a() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            PanningZoomView panningZoomView = PanningZoomView.this;
            if (panningZoomView.f42445n0 != null) {
                return true;
            }
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            float f10 = panningZoomView.f42442k0;
            float f11 = f10 * scaleFactor;
            panningZoomView.f42442k0 = f11;
            float f12 = panningZoomView.f42449y;
            if (f11 > f12) {
                panningZoomView.f42442k0 = f12;
                scaleFactor = f12 / f10;
            }
            float f13 = panningZoomView.f42440j0;
            float f14 = panningZoomView.f42442k0;
            float f15 = f13 * f14;
            int i10 = panningZoomView.f42443l0;
            if (f15 <= i10 || panningZoomView.f42438i0 * f14 <= panningZoomView.f42444m0) {
                panningZoomView.f42433f0.postScale(scaleFactor, scaleFactor, i10 / 2, panningZoomView.f42444m0 / 2);
            } else {
                panningZoomView.f42433f0.postScale(scaleFactor, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            }
            panningZoomView.invalidate();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            PanningZoomView panningZoomView = PanningZoomView.this;
            panningZoomView.f42433f0.getValues(panningZoomView.f42431e0);
            float f10 = panningZoomView.f42431e0[0];
            float f11 = panningZoomView.f42414H;
            if (f10 < f11) {
                ObjectAnimator duration = ObjectAnimator.ofFloat(panningZoomView, "scaleFactor", f11).setDuration(500L);
                AccelerateInterpolator accelerateInterpolator = panningZoomView.f42447p0;
                duration.setInterpolator(accelerateInterpolator);
                duration.addUpdateListener(panningZoomView);
                duration.addListener(panningZoomView);
                LinkedList<Animator> linkedList = panningZoomView.f42446o0;
                linkedList.clear();
                linkedList.add(duration);
                float xPos = panningZoomView.getXPos();
                float f12 = panningZoomView.f42419U;
                if (xPos > f12) {
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(panningZoomView, "xPos", f12).setDuration(500L);
                    duration2.setInterpolator(accelerateInterpolator);
                    linkedList.add(duration2);
                }
                float yPos = panningZoomView.getYPos();
                float f13 = panningZoomView.f42421W;
                if (yPos > f13) {
                    ObjectAnimator duration3 = ObjectAnimator.ofFloat(panningZoomView, "yPos", f13).setDuration(500L);
                    duration3.setInterpolator(accelerateInterpolator);
                    linkedList.add(duration3);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                panningZoomView.f42445n0 = animatorSet;
                animatorSet.playTogether(linkedList);
                panningZoomView.f42445n0.start();
            }
        }
    }

    public PanningZoomView(Context context) {
        this(context, null, 0);
    }

    public final void a(boolean z10) {
        AnimatorSet animatorSet;
        Matrix matrix = this.f42433f0;
        float[] fArr = this.f42431e0;
        matrix.getValues(fArr);
        float f10 = fArr[2];
        float f11 = fArr[5];
        float f12 = fArr[0];
        if (z10 && (animatorSet = this.f42445n0) != null) {
            animatorSet.end();
        }
        if (this.f42445n0 == null || z10) {
            float f13 = this.f42432f * f12;
            float f14 = f13 + f10;
            float f15 = this.f42420V;
            if (f14 < f15) {
                fArr[2] = f15 - f13;
            }
            float f16 = this.f42434g * f12;
            float f17 = f16 + f11;
            float f18 = this.f42423a0;
            if (f17 < f18) {
                fArr[5] = f18 - f16;
            }
        }
        float f19 = this.f42419U;
        if (f10 > f19) {
            fArr[2] = f19;
        }
        float f20 = this.f42421W;
        if (f11 > f20) {
            fArr[5] = f20;
        }
        matrix.setValues(fArr);
    }

    public final void b(Rect rect) {
        Matrix matrix = this.f42433f0;
        float[] fArr = this.f42431e0;
        matrix.getValues(fArr);
        float f10 = fArr[2];
        float f11 = fArr[5];
        float f12 = fArr[0];
        float f13 = this.f42419U - f10;
        float f14 = this.f42421W - f11;
        int i10 = (int) (f13 / f12);
        rect.left = i10;
        int i11 = (int) (f14 / f12);
        rect.top = i11;
        rect.right = i10 + ((int) (this.f42417Q / f12));
        rect.bottom = i11 + ((int) (this.f42418T / f12));
    }

    public final void c() {
        this.f42414H = Math.max((this.f42417Q * 1.0f) / this.f42432f, (this.f42418T * 1.0f) / this.f42434g);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.f42429d0 == 1) {
            this.f42421W = (measuredHeight - this.f42418T) / 2;
            this.f42419U = (measuredWidth - this.f42417Q) / 2;
        } else {
            this.f42419U = (int) this.f42415L;
            this.f42421W = (int) this.f42416M;
        }
        this.f42420V = this.f42419U + this.f42417Q;
        this.f42423a0 = this.f42421W + this.f42418T;
        this.f42425b0 = new Rect(this.f42419U, this.f42421W, this.f42420V, this.f42423a0);
        if (this.f42427c0) {
            this.f42448x = this.f42414H;
            return;
        }
        float fMin = Math.min(Math.max((measuredWidth * 1.0f) / this.f42432f, (measuredHeight * 1.0f) / this.f42434g), this.f42414H);
        this.f42448x = fMin;
        this.f42449y = fMin * 12.0f;
    }

    public final void d() {
        Path path = this.f42428d;
        path.reset();
        int i10 = this.f42429d0;
        if (i10 == 1) {
            path.addCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, this.f42417Q / 2, Path.Direction.CW);
        } else if (i10 == 2) {
            path.addRect(this.f42419U, this.f42421W, this.f42420V, this.f42423a0, Path.Direction.CW);
        }
    }

    public float getScaleFactor() {
        Matrix matrix = this.f42433f0;
        float[] fArr = this.f42431e0;
        matrix.getValues(fArr);
        return fArr[0];
    }

    public float getXPos() {
        Matrix matrix = this.f42433f0;
        float[] fArr = this.f42431e0;
        matrix.getValues(fArr);
        return fArr[2];
    }

    public float getYPos() {
        Matrix matrix = this.f42433f0;
        float[] fArr = this.f42431e0;
        matrix.getValues(fArr);
        return fArr[5];
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f42445n0 = null;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f42424b != null) {
            canvas.save();
            canvas.setMatrix(this.f42433f0);
            this.f42424b.draw(canvas);
            if (this.f42429d0 != 0) {
                canvas.drawARGB(BR.isActivated, 255, 255, 255);
            }
            canvas.restore();
            canvas.clipPath(this.f42428d);
            Rect rect = this.f42430e;
            b(rect);
            Bitmap bitmap = this.f42424b.getBitmap();
            if (bitmap.isRecycled()) {
                return;
            }
            canvas.drawBitmap(bitmap, rect, this.f42425b0, this.f42426c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f42425b0 = new Rect(this.f42419U, this.f42421W, this.f42420V, this.f42423a0);
        d();
        this.f42443l0 = getMeasuredWidth();
        this.f42444m0 = getMeasuredHeight();
        if (this.f42432f <= 0 || this.f42434g <= 0) {
            return;
        }
        if (!this.f42427c0 && (this.f42417Q == 0 || this.f42418T == 0)) {
            this.f42417Q = getMeasuredWidth();
            this.f42418T = getMeasuredHeight();
        }
        if (this.f42427c0) {
            return;
        }
        float f10 = this.f42448x;
        c();
        if (f10 != this.f42448x) {
            invalidate();
        }
        float fMax = Math.max(this.f42414H, Math.min(this.f42443l0 / this.f42432f, this.f42444m0 / this.f42434g));
        Matrix matrix = this.f42433f0;
        matrix.setScale(fMax, fMax);
        this.f42442k0 = 1.0f;
        float f11 = this.f42444m0 - (this.f42434g * fMax);
        float f12 = this.f42443l0 - (fMax * this.f42432f);
        float f13 = f11 / 2.0f;
        this.f42435g0 = f13;
        float f14 = f12 / 2.0f;
        this.f42437h0 = f14;
        matrix.postTranslate(f14, f13);
        this.f42440j0 = this.f42443l0 - (this.f42437h0 * 2.0f);
        this.f42438i0 = this.f42444m0 - (this.f42435g0 * 2.0f);
        a(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f42427c0 || !isEnabled() || this.f42445n0 != null) {
            return false;
        }
        ScaleGestureDetector scaleGestureDetector = this.l;
        if (scaleGestureDetector != null) {
            scaleGestureDetector.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f42436h = x10;
            this.f42439j = y10;
            this.f42441k = motionEvent.getPointerId(0);
            return true;
        }
        if (action == 1) {
            this.f42441k = -1;
            return true;
        }
        if (action != 2) {
            if (action == 3) {
                this.f42441k = -1;
                return true;
            }
            if (action == 6) {
                int action2 = (motionEvent.getAction() & 65280) >> 8;
                if (motionEvent.getPointerId(action2) == this.f42441k) {
                    int i10 = action2 == 0 ? 1 : 0;
                    this.f42436h = motionEvent.getX(i10);
                    this.f42439j = motionEvent.getY(i10);
                    this.f42441k = motionEvent.getPointerId(i10);
                }
            }
            return true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(this.f42441k);
        float x11 = motionEvent.getX(iFindPointerIndex);
        float y11 = motionEvent.getY(iFindPointerIndex);
        ScaleGestureDetector scaleGestureDetector2 = this.l;
        if (scaleGestureDetector2 != null && !scaleGestureDetector2.isInProgress()) {
            this.f42433f0.postTranslate(x11 - this.f42436h, y11 - this.f42439j);
            a(false);
            invalidate();
        }
        this.f42436h = x11;
        this.f42439j = y11;
        return true;
    }

    public void setScaleFactor(float f10) {
        Matrix matrix = this.f42433f0;
        float[] fArr = this.f42431e0;
        matrix.getValues(fArr);
        fArr[0] = f10;
        fArr[4] = f10;
        matrix.setValues(fArr);
    }

    public void setXPos(float f10) {
        Matrix matrix = this.f42433f0;
        float[] fArr = this.f42431e0;
        matrix.getValues(fArr);
        fArr[2] = f10;
        matrix.setValues(fArr);
    }

    public void setYPos(float f10) {
        Matrix matrix = this.f42433f0;
        float[] fArr = this.f42431e0;
        matrix.getValues(fArr);
        fArr[5] = f10;
        matrix.setValues(fArr);
    }

    public PanningZoomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PanningZoomView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42441k = -1;
        this.f42431e0 = new float[9];
        this.f42446o0 = new LinkedList<>();
        this.f42447p0 = new AccelerateInterpolator();
        this.f42422a = context;
        setLayerType(1, null);
        this.f42426c = new Paint();
        this.f42428d = new Path();
        this.f42430e = new Rect();
        this.f42433f0 = new Matrix();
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
