package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PanningZoomView extends android.view.View implements android.animation.ValueAnimator.AnimatorUpdateListener, android.animation.Animator.AnimatorListener {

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
    public final android.content.Context f42422a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f42423a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.graphics.drawable.BitmapDrawable f42424b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public android.graphics.Rect f42425b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.Paint f42426c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f42427c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.Path f42428d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f42429d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.Rect f42430e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final float[] f42431e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f42432f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.graphics.Matrix f42433f0;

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
    public android.view.ScaleGestureDetector l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f42443l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f42444m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public android.animation.AnimatorSet f42445n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final java.util.LinkedList<android.animation.Animator> f42446o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final android.view.animation.AccelerateInterpolator f42447p0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f42448x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f42449y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.view.ScaleGestureDetector.SimpleOnScaleGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.PanningZoomView f42450a;

        public a(com.apple.android.music.common.views.PanningZoomView r1) {
                r0 = this;
                r0.f42450a = r1
                r0.<init>()
                return
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScale(android.view.ScaleGestureDetector r6) {
                r5 = this;
                com.apple.android.music.common.views.PanningZoomView r5 = r5.f42450a
                android.animation.AnimatorSet r0 = r5.f42445n0
                if (r0 != 0) goto L4f
                float r0 = r6.getScaleFactor()
                float r1 = r5.f42442k0
                float r2 = r1 * r0
                r5.f42442k0 = r2
                float r3 = r5.f42449y
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 <= 0) goto L1a
                r5.f42442k0 = r3
                float r0 = r3 / r1
            L1a:
                float r1 = r5.f42440j0
                float r2 = r5.f42442k0
                float r1 = r1 * r2
                int r3 = r5.f42443l0
                float r4 = (float) r3
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 <= 0) goto L3f
                float r1 = r5.f42438i0
                float r1 = r1 * r2
                int r2 = r5.f42444m0
                float r2 = (float) r2
                int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r1 > 0) goto L31
                goto L3f
            L31:
                android.graphics.Matrix r1 = r5.f42433f0
                float r2 = r6.getFocusX()
                float r6 = r6.getFocusY()
                r1.postScale(r0, r0, r2, r6)
                goto L4c
            L3f:
                android.graphics.Matrix r6 = r5.f42433f0
                int r3 = r3 / 2
                float r1 = (float) r3
                int r2 = r5.f42444m0
                int r2 = r2 / 2
                float r2 = (float) r2
                r6.postScale(r0, r0, r1, r2)
            L4c:
                r5.invalidate()
            L4f:
                r5 = 1
                return r5
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public final void onScaleEnd(android.view.ScaleGestureDetector r8) {
                r7 = this;
                r8 = 1
                r0 = 0
                com.apple.android.music.common.views.PanningZoomView r7 = r7.f42450a
                android.graphics.Matrix r1 = r7.f42433f0
                float[] r2 = r7.f42431e0
                r1.getValues(r2)
                float[] r1 = r7.f42431e0
                r1 = r1[r0]
                float r2 = r7.f42414H
                int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r1 >= 0) goto L85
                float[] r1 = new float[r8]
                r1[r0] = r2
                java.lang.String r2 = "scaleFactor"
                android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r7, r2, r1)
                r2 = 500(0x1f4, double:2.47E-321)
                android.animation.ObjectAnimator r1 = r1.setDuration(r2)
                android.view.animation.AccelerateInterpolator r4 = r7.f42447p0
                r1.setInterpolator(r4)
                r1.addUpdateListener(r7)
                r1.addListener(r7)
                java.util.LinkedList<android.animation.Animator> r5 = r7.f42446o0
                r5.clear()
                r5.add(r1)
                float r1 = r7.getXPos()
                int r6 = r7.f42419U
                float r6 = (float) r6
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r1 <= 0) goto L57
                float[] r1 = new float[r8]
                r1[r0] = r6
                java.lang.String r6 = "xPos"
                android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r7, r6, r1)
                android.animation.ObjectAnimator r1 = r1.setDuration(r2)
                r1.setInterpolator(r4)
                r5.add(r1)
            L57:
                float r1 = r7.getYPos()
                int r6 = r7.f42421W
                float r6 = (float) r6
                int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r1 <= 0) goto L76
                float[] r8 = new float[r8]
                r8[r0] = r6
                java.lang.String r0 = "yPos"
                android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r7, r0, r8)
                android.animation.ObjectAnimator r8 = r8.setDuration(r2)
                r8.setInterpolator(r4)
                r5.add(r8)
            L76:
                android.animation.AnimatorSet r8 = new android.animation.AnimatorSet
                r8.<init>()
                r7.f42445n0 = r8
                r8.playTogether(r5)
                android.animation.AnimatorSet r7 = r7.f42445n0
                r7.start()
            L85:
                return
        }
    }

    public PanningZoomView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public PanningZoomView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public PanningZoomView(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r2 = -1
            r0.f42441k = r2
            r2 = 9
            float[] r2 = new float[r2]
            r0.f42431e0 = r2
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            r0.f42446o0 = r2
            android.view.animation.AccelerateInterpolator r2 = new android.view.animation.AccelerateInterpolator
            r2.<init>()
            r0.f42447p0 = r2
            r0.f42422a = r1
            r1 = 1
            r2 = 0
            r0.setLayerType(r1, r2)
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r0.f42426c = r1
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r0.f42428d = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f42430e = r1
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0.f42433f0 = r1
            return
    }

    public final void a(boolean r10) {
            r9 = this;
            android.graphics.Matrix r0 = r9.f42433f0
            float[] r1 = r9.f42431e0
            r0.getValues(r1)
            r2 = 2
            r3 = r1[r2]
            r4 = 5
            r5 = r1[r4]
            r6 = 0
            r6 = r1[r6]
            if (r10 == 0) goto L19
            android.animation.AnimatorSet r7 = r9.f42445n0
            if (r7 == 0) goto L19
            r7.end()
        L19:
            android.animation.AnimatorSet r7 = r9.f42445n0
            if (r7 == 0) goto L1f
            if (r10 == 0) goto L3f
        L1f:
            int r10 = r9.f42432f
            float r10 = (float) r10
            float r10 = r10 * r6
            float r7 = r10 + r3
            int r8 = r9.f42420V
            float r8 = (float) r8
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 >= 0) goto L2f
            float r8 = r8 - r10
            r1[r2] = r8
        L2f:
            int r10 = r9.f42434g
            float r10 = (float) r10
            float r10 = r10 * r6
            float r6 = r10 + r5
            int r7 = r9.f42423a0
            float r7 = (float) r7
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 >= 0) goto L3f
            float r7 = r7 - r10
            r1[r4] = r7
        L3f:
            int r10 = r9.f42419U
            float r10 = (float) r10
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 <= 0) goto L48
            r1[r2] = r10
        L48:
            int r9 = r9.f42421W
            float r9 = (float) r9
            int r10 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r10 <= 0) goto L51
            r1[r4] = r9
        L51:
            r0.setValues(r1)
            return
    }

    public final void b(android.graphics.Rect r5) {
            r4 = this;
            android.graphics.Matrix r0 = r4.f42433f0
            float[] r1 = r4.f42431e0
            r0.getValues(r1)
            r0 = 2
            r0 = r1[r0]
            r2 = 5
            r2 = r1[r2]
            r3 = 0
            r1 = r1[r3]
            int r3 = r4.f42419U
            float r3 = (float) r3
            float r3 = r3 - r0
            int r0 = r4.f42421W
            float r0 = (float) r0
            float r0 = r0 - r2
            float r3 = r3 / r1
            int r2 = (int) r3
            r5.left = r2
            float r0 = r0 / r1
            int r0 = (int) r0
            r5.top = r0
            int r3 = r4.f42417Q
            float r3 = (float) r3
            float r3 = r3 / r1
            int r3 = (int) r3
            int r2 = r2 + r3
            r5.right = r2
            int r4 = r4.f42418T
            float r4 = (float) r4
            float r4 = r4 / r1
            int r4 = (int) r4
            int r0 = r0 + r4
            r5.bottom = r0
            return
    }

    public final void c() {
            r8 = this;
            int r0 = r8.f42417Q
            int r1 = r8.f42418T
            float r0 = (float) r0
            r2 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 * r2
            int r3 = r8.f42432f
            float r3 = (float) r3
            float r0 = r0 / r3
            float r1 = (float) r1
            float r1 = r1 * r2
            int r3 = r8.f42434g
            float r3 = (float) r3
            float r1 = r1 / r3
            float r0 = java.lang.Math.max(r0, r1)
            r8.f42414H = r0
            int r0 = r8.getMeasuredWidth()
            int r1 = r8.getMeasuredHeight()
            int r3 = r8.f42429d0
            r4 = 1
            if (r3 != r4) goto L36
            int r3 = r8.f42418T
            int r3 = r1 - r3
            int r3 = r3 / 2
            r8.f42421W = r3
            int r3 = r8.f42417Q
            int r3 = r0 - r3
            int r3 = r3 / 2
            r8.f42419U = r3
            goto L40
        L36:
            float r3 = r8.f42415L
            int r3 = (int) r3
            r8.f42419U = r3
            float r3 = r8.f42416M
            int r3 = (int) r3
            r8.f42421W = r3
        L40:
            int r3 = r8.f42419U
            int r4 = r8.f42417Q
            int r3 = r3 + r4
            r8.f42420V = r3
            int r3 = r8.f42421W
            int r4 = r8.f42418T
            int r3 = r3 + r4
            r8.f42423a0 = r3
            android.graphics.Rect r3 = new android.graphics.Rect
            int r4 = r8.f42419U
            int r5 = r8.f42421W
            int r6 = r8.f42420V
            int r7 = r8.f42423a0
            r3.<init>(r4, r5, r6, r7)
            r8.f42425b0 = r3
            boolean r3 = r8.f42427c0
            if (r3 == 0) goto L66
            float r0 = r8.f42414H
            r8.f42448x = r0
            return
        L66:
            float r0 = (float) r0
            float r0 = r0 * r2
            int r3 = r8.f42432f
            float r3 = (float) r3
            float r0 = r0 / r3
            float r1 = (float) r1
            float r1 = r1 * r2
            int r2 = r8.f42434g
            float r2 = (float) r2
            float r1 = r1 / r2
            float r0 = java.lang.Math.max(r0, r1)
            float r1 = r8.f42414H
            float r0 = java.lang.Math.min(r0, r1)
            r8.f42448x = r0
            r1 = 1094713344(0x41400000, float:12.0)
            float r0 = r0 * r1
            r8.f42449y = r0
            return
    }

    public final void d() {
            r6 = this;
            android.graphics.Path r0 = r6.f42428d
            r0.reset()
            int r1 = r6.f42429d0
            r2 = 1
            r3 = 2
            if (r1 != r2) goto L21
            int r1 = r6.getMeasuredWidth()
            int r1 = r1 / r3
            float r1 = (float) r1
            int r2 = r6.getMeasuredHeight()
            int r2 = r2 / r3
            float r2 = (float) r2
            int r6 = r6.f42417Q
            int r6 = r6 / r3
            float r6 = (float) r6
            android.graphics.Path$Direction r3 = android.graphics.Path.Direction.CW
            r0.addCircle(r1, r2, r6, r3)
            return
        L21:
            if (r1 != r3) goto L34
            int r1 = r6.f42419U
            float r1 = (float) r1
            int r2 = r6.f42421W
            float r2 = (float) r2
            int r3 = r6.f42420V
            float r3 = (float) r3
            int r6 = r6.f42423a0
            float r4 = (float) r6
            android.graphics.Path$Direction r5 = android.graphics.Path.Direction.CW
            r0.addRect(r1, r2, r3, r4, r5)
        L34:
            return
    }

    public float getScaleFactor() {
            r1 = this;
            android.graphics.Matrix r0 = r1.f42433f0
            float[] r1 = r1.f42431e0
            r0.getValues(r1)
            r0 = 0
            r1 = r1[r0]
            return r1
    }

    public float getXPos() {
            r1 = this;
            android.graphics.Matrix r0 = r1.f42433f0
            float[] r1 = r1.f42431e0
            r0.getValues(r1)
            r0 = 2
            r1 = r1[r0]
            return r1
    }

    public float getYPos() {
            r1 = this;
            android.graphics.Matrix r0 = r1.f42433f0
            float[] r1 = r1.f42431e0
            r0.getValues(r1)
            r0 = 5
            r1 = r1[r0]
            return r1
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r1) {
            r0 = this;
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            r1 = 0
            r0.f42445n0 = r1
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(android.animation.Animator r1) {
            r0 = this;
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r1) {
            r0 = this;
            r0.invalidate()
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r4) {
            r3 = this;
            super.onDraw(r4)
            android.graphics.drawable.BitmapDrawable r0 = r3.f42424b
            if (r0 == 0) goto L3f
            r4.save()
            android.graphics.Matrix r0 = r3.f42433f0
            r4.setMatrix(r0)
            android.graphics.drawable.BitmapDrawable r0 = r3.f42424b
            r0.draw(r4)
            int r0 = r3.f42429d0
            if (r0 == 0) goto L1f
            r0 = 204(0xcc, float:2.86E-43)
            r1 = 255(0xff, float:3.57E-43)
            r4.drawARGB(r0, r1, r1, r1)
        L1f:
            r4.restore()
            android.graphics.Path r0 = r3.f42428d
            r4.clipPath(r0)
            android.graphics.Rect r0 = r3.f42430e
            r3.b(r0)
            android.graphics.drawable.BitmapDrawable r1 = r3.f42424b
            android.graphics.Bitmap r1 = r1.getBitmap()
            boolean r2 = r1.isRecycled()
            if (r2 != 0) goto L3f
            android.graphics.Rect r2 = r3.f42425b0
            android.graphics.Paint r3 = r3.f42426c
            r4.drawBitmap(r1, r0, r2, r3)
        L3f:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r4, int r5) {
            r3 = this;
            super.onMeasure(r4, r5)
            android.graphics.Rect r4 = new android.graphics.Rect
            int r5 = r3.f42419U
            int r0 = r3.f42421W
            int r1 = r3.f42420V
            int r2 = r3.f42423a0
            r4.<init>(r5, r0, r1, r2)
            r3.f42425b0 = r4
            r3.d()
            int r4 = r3.getMeasuredWidth()
            r3.f42443l0 = r4
            int r4 = r3.getMeasuredHeight()
            r3.f42444m0 = r4
            int r4 = r3.f42432f
            if (r4 <= 0) goto La5
            int r4 = r3.f42434g
            if (r4 <= 0) goto La5
            boolean r4 = r3.f42427c0
            if (r4 != 0) goto L41
            int r4 = r3.f42417Q
            if (r4 == 0) goto L35
            int r4 = r3.f42418T
            if (r4 != 0) goto L41
        L35:
            int r4 = r3.getMeasuredWidth()
            r3.f42417Q = r4
            int r4 = r3.getMeasuredHeight()
            r3.f42418T = r4
        L41:
            boolean r4 = r3.f42427c0
            if (r4 != 0) goto La5
            float r4 = r3.f42448x
            r3.c()
            float r5 = r3.f42448x
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 == 0) goto L53
            r3.invalidate()
        L53:
            int r4 = r3.f42443l0
            float r4 = (float) r4
            int r5 = r3.f42432f
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r3.f42444m0
            float r5 = (float) r5
            int r0 = r3.f42434g
            float r0 = (float) r0
            float r5 = r5 / r0
            float r0 = r3.f42414H
            float r4 = java.lang.Math.min(r4, r5)
            float r4 = java.lang.Math.max(r0, r4)
            android.graphics.Matrix r5 = r3.f42433f0
            r5.setScale(r4, r4)
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.f42442k0 = r0
            int r0 = r3.f42444m0
            float r0 = (float) r0
            int r1 = r3.f42434g
            float r1 = (float) r1
            float r1 = r1 * r4
            float r0 = r0 - r1
            int r1 = r3.f42443l0
            float r1 = (float) r1
            int r2 = r3.f42432f
            float r2 = (float) r2
            float r4 = r4 * r2
            float r1 = r1 - r4
            r4 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r4
            r3.f42435g0 = r0
            float r1 = r1 / r4
            r3.f42437h0 = r1
            r5.postTranslate(r1, r0)
            int r5 = r3.f42443l0
            float r5 = (float) r5
            float r0 = r3.f42437h0
            float r0 = r0 * r4
            float r5 = r5 - r0
            r3.f42440j0 = r5
            int r5 = r3.f42444m0
            float r5 = (float) r5
            float r0 = r3.f42435g0
            float r0 = r0 * r4
            float r5 = r5 - r0
            r3.f42438i0 = r5
            r4 = 0
            r3.a(r4)
        La5:
            return
    }

    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
            r6 = this;
            boolean r0 = r6.f42427c0
            r1 = 0
            if (r0 == 0) goto L6
            goto L11
        L6:
            boolean r0 = r6.isEnabled()
            if (r0 != 0) goto Ld
            goto L11
        Ld:
            android.animation.AnimatorSet r0 = r6.f42445n0
            if (r0 == 0) goto L12
        L11:
            return r1
        L12:
            android.view.ScaleGestureDetector r0 = r6.l
            if (r0 == 0) goto L19
            r0.onTouchEvent(r7)
        L19:
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2 = 1
            if (r0 == 0) goto L8d
            r3 = -1
            if (r0 == r2) goto L8a
            r4 = 2
            if (r0 == r4) goto L5a
            r4 = 3
            if (r0 == r4) goto L57
            r3 = 6
            if (r0 == r3) goto L2f
            goto L56
        L2f:
            int r0 = r7.getAction()
            r3 = 65280(0xff00, float:9.1477E-41)
            r0 = r0 & r3
            int r0 = r0 >> 8
            int r3 = r7.getPointerId(r0)
            int r4 = r6.f42441k
            if (r3 != r4) goto L56
            if (r0 != 0) goto L44
            r1 = r2
        L44:
            float r0 = r7.getX(r1)
            r6.f42436h = r0
            float r0 = r7.getY(r1)
            r6.f42439j = r0
            int r7 = r7.getPointerId(r1)
            r6.f42441k = r7
        L56:
            return r2
        L57:
            r6.f42441k = r3
            return r2
        L5a:
            int r0 = r6.f42441k
            int r0 = r7.findPointerIndex(r0)
            float r3 = r7.getX(r0)
            float r7 = r7.getY(r0)
            android.view.ScaleGestureDetector r0 = r6.l
            if (r0 == 0) goto L85
            boolean r0 = r0.isInProgress()
            if (r0 != 0) goto L85
            float r0 = r6.f42436h
            float r0 = r3 - r0
            float r4 = r6.f42439j
            float r4 = r7 - r4
            android.graphics.Matrix r5 = r6.f42433f0
            r5.postTranslate(r0, r4)
            r6.a(r1)
            r6.invalidate()
        L85:
            r6.f42436h = r3
            r6.f42439j = r7
            return r2
        L8a:
            r6.f42441k = r3
            return r2
        L8d:
            float r0 = r7.getX()
            float r3 = r7.getY()
            r6.f42436h = r0
            r6.f42439j = r3
            int r7 = r7.getPointerId(r1)
            r6.f42441k = r7
            return r2
    }

    public void setScaleFactor(float r3) {
            r2 = this;
            android.graphics.Matrix r0 = r2.f42433f0
            float[] r2 = r2.f42431e0
            r0.getValues(r2)
            r1 = 0
            r2[r1] = r3
            r1 = 4
            r2[r1] = r3
            r0.setValues(r2)
            return
    }

    public void setXPos(float r3) {
            r2 = this;
            android.graphics.Matrix r0 = r2.f42433f0
            float[] r2 = r2.f42431e0
            r0.getValues(r2)
            r1 = 2
            r2[r1] = r3
            r0.setValues(r2)
            return
    }

    public void setYPos(float r3) {
            r2 = this;
            android.graphics.Matrix r0 = r2.f42433f0
            float[] r2 = r2.f42431e0
            r0.getValues(r2)
            r1 = 5
            r2[r1] = r3
            r0.setValues(r2)
            return
    }
}
