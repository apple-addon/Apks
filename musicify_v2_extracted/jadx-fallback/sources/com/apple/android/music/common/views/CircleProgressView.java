package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CircleProgressView extends android.view.View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f42209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.Paint f42210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.RectF f42211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f42212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.animation.ObjectAnimator f42213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f42214h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f42215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f42216k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.animation.ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f42217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.CircleProgressView f42218b;

        public a(com.apple.android.music.common.views.CircleProgressView r1, float r2) {
                r0 = this;
                r0.<init>()
                r0.f42218b = r1
                r0.f42217a = r2
                return
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(android.animation.ValueAnimator r3) {
                r2 = this;
                float r3 = r3.getAnimatedFraction()
                com.apple.android.music.common.views.CircleProgressView r0 = r2.f42218b
                float r1 = r0.f42209c
                float r2 = r2.f42217a
                float r2 = I6.P.a(r2, r1, r3, r1)
                r0.f42209c = r2
                r0.invalidate()
                return
        }
    }

    public CircleProgressView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public CircleProgressView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public CircleProgressView(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            r3.<init>(r4, r5, r6)
            r0 = 1
            r3.f42214h = r0
            r1 = 0
            r3.f42215j = r1
            r3.f42216k = r1
            int[] r2 = com.apple.android.music.P0.f38139c
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r2, r6, r1)
            android.content.res.Resources r5 = r3.getResources()
            r6 = 2131166724(0x7f070604, float:1.7947701E38)
            float r5 = r5.getDimension(r6)
            int r5 = (int) r5
            r6 = 4
            int r5 = r4.getDimensionPixelSize(r6, r5)
            float r5 = (float) r5
            r3.f42212f = r5
            r5 = 2
            boolean r6 = r4.hasValue(r5)
            if (r6 == 0) goto L34
            int r6 = r4.getDimensionPixelSize(r5, r1)
            int r6 = r6 * r5
            r3.f42208b = r6
            goto L3b
        L34:
            r6 = 3
            int r6 = r4.getDimensionPixelSize(r6, r1)
            r3.f42208b = r6
        L3b:
            android.content.res.Resources r6 = r3.getResources()
            r2 = 2131099777(0x7f060081, float:1.7811917E38)
            int r6 = r6.getColor(r2)
            int r6 = r4.getColor(r0, r6)
            r3.f42207a = r6
            r4.recycle()
            r4 = 0
            r3.f42209c = r4
            android.graphics.Paint r4 = r3.getPaint()
            r3.f42210d = r4
            int r4 = r3.f42208b
            if (r4 != 0) goto L62
            int r4 = r3.getMeasuredWidth()
            r3.f42208b = r4
        L62:
            android.graphics.RectF r4 = new android.graphics.RectF
            r4.<init>()
            r3.f42211e = r4
            float r4 = r3.getStrokeWidth()
            int r4 = (int) r4
            int r4 = r4 / r5
            android.graphics.RectF r5 = r3.f42211e
            float r6 = (float) r4
            int r0 = r3.f42208b
            int r0 = r0 - r4
            float r4 = (float) r0
            r5.set(r6, r6, r4, r4)
            r3.setWillNotDraw(r1)
            return
    }

    public android.graphics.Paint getPaint() {
            r2 = this;
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r1 = 1
            r0.setAntiAlias(r1)
            int r1 = r2.f42207a
            r0.setColor(r1)
            float r2 = r2.getStrokeWidth()
            r0.setStrokeWidth(r2)
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT
            r0.setStrokeCap(r2)
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r0.setStyle(r2)
            return r0
    }

    public final float getProgress() {
            r0 = this;
            float r0 = r0.f42209c
            return r0
    }

    public float getStrokeWidth() {
            r0 = this;
            float r0 = r0.f42212f
            return r0
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r8) {
            r7 = this;
            super.onDraw(r8)
            float r0 = r7.f42209c
            r1 = 1135869952(0x43b40000, float:360.0)
            float r0 = r0 * r1
            int r0 = (int) r0
            android.graphics.RectF r2 = r7.f42211e
            float r4 = (float) r0
            r5 = 0
            android.graphics.Paint r6 = r7.f42210d
            r3 = -1028390912(0xffffffffc2b40000, float:-90.0)
            r1 = r8
            r1.drawArc(r2, r3, r4, r5, r6)
            r1.save()
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r4) {
            r3 = this;
            super.onInitializeAccessibilityNodeInfo(r4)
            float r0 = r3.f42209c
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L44
            android.content.res.Resources r0 = r3.getResources()     // Catch: java.lang.Exception -> L23
            float r1 = r3.f42209c     // Catch: java.lang.Exception -> L23
            int r1 = (int) r1     // Catch: java.lang.Exception -> L23
            int r1 = r1 * 100
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Exception -> L23
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.Exception -> L23
            r2 = 2132019154(0x7f1407d2, float:1.9676635E38)
            java.lang.String r3 = r0.getString(r2, r1)     // Catch: java.lang.Exception -> L23
            goto L3b
        L23:
            android.content.res.Resources r0 = r3.getResources()
            float r3 = r3.f42209c
            int r3 = (int) r3
            int r3 = r3 * 100
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r1 = 2132017732(0x7f140244, float:1.967375E38)
            java.lang.String r3 = r0.getString(r1, r3)
        L3b:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L44
            r4.setText(r3)
        L44:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r6, int r7) {
            r5 = this;
            super.onMeasure(r6, r7)
            int r6 = r5.f42215j
            int r7 = r5.f42216k
            int r0 = r5.f42208b
            if (r0 != 0) goto L11
            int r1 = r5.getMeasuredWidth()
            r5.f42208b = r1
        L11:
            int r1 = r5.getMeasuredWidth()
            int r2 = r5.f42208b
            int r1 = r1 - r2
            int r1 = r1 / 2
            r5.f42215j = r1
            int r1 = r5.getMeasuredHeight()
            int r2 = r5.f42208b
            int r1 = r1 - r2
            int r1 = r1 / 2
            r5.f42216k = r1
            int r3 = r5.f42215j
            if (r6 != r3) goto L31
            if (r7 != r1) goto L31
            if (r0 == r2) goto L30
            goto L31
        L30:
            return
        L31:
            float r6 = r5.getStrokeWidth()
            int r6 = (int) r6
            int r6 = r6 / 2
            android.graphics.RectF r7 = r5.f42211e
            int r0 = r5.f42215j
            int r1 = r6 + r0
            float r1 = (float) r1
            int r2 = r5.f42216k
            int r3 = r6 + r2
            float r3 = (float) r3
            int r5 = r5.f42208b
            int r4 = r5 - r6
            int r4 = r4 + r0
            float r0 = (float) r4
            int r5 = r5 - r6
            int r5 = r5 + r2
            float r5 = (float) r5
            r7.set(r1, r3, r0, r5)
            return
    }

    public void setIsAnimated(boolean r1) {
            r0 = this;
            r0.f42214h = r1
            return
    }

    public final void setProgress(float r4) {
            r3 = this;
            float r0 = r3.f42209c
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = r3.f42214h
            if (r0 == 0) goto L4c
            android.animation.ObjectAnimator r0 = r3.f42213g
            if (r0 == 0) goto L12
            r0.end()
        L12:
            float r0 = r3.f42209c
            r1 = 2
            float[] r1 = new float[r1]
            r2 = 0
            r1[r2] = r0
            r0 = 1
            r1[r0] = r4
            java.lang.String r0 = "sweepAngle"
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r3, r0, r1)
            r3.f42213g = r0
            r1 = 750(0x2ee, double:3.705E-321)
            r0.setDuration(r1)
            android.animation.ObjectAnimator r0 = r3.f42213g
            android.view.animation.CycleInterpolator r1 = new android.view.animation.CycleInterpolator
            float r2 = r3.f42209c
            float r2 = r4 - r2
            float r2 = java.lang.Math.abs(r2)
            r1.<init>(r2)
            r0.setInterpolator(r1)
            android.animation.ObjectAnimator r0 = r3.f42213g
            com.apple.android.music.common.views.CircleProgressView$a r1 = new com.apple.android.music.common.views.CircleProgressView$a
            r1.<init>(r3, r4)
            r0.addUpdateListener(r1)
            android.animation.ObjectAnimator r4 = r3.f42213g
            r4.start()
            goto L54
        L4c:
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = java.lang.Math.min(r0, r4)
            r3.f42209c = r4
        L54:
            r3.invalidate()
            return
    }

    public void setStrokeWith(float r1) {
            r0 = this;
            r0.f42212f = r1
            return
    }

    public void setTintColor(int r2) {
            r1 = this;
            r1.f42207a = r2
            r0 = 1053609165(0x3ecccccd, float:0.4)
            com.apple.android.music.utils.F.e(r0, r2)
            android.graphics.Paint r1 = r1.f42210d
            r1.setColor(r2)
            return
    }
}
