package com.google.android.material.timepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class ClockHandView extends android.view.View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.animation.ValueAnimator f55325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f55326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f55327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f55329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.Paint f55330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.RectF f55331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f55332h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f55333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f55334k;
    public double l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f55335x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f55336y;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(float r1);
    }

    public ClockHandView(android.content.Context r7, android.util.AttributeSet r8) {
            r6 = this;
            r0 = 2130969528(0x7f0403b8, float:1.754774E38)
            r6.<init>(r7, r8, r0)
            android.animation.ValueAnimator r1 = new android.animation.ValueAnimator
            r1.<init>()
            r6.f55325a = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r6.f55327c = r1
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r6.f55330f = r1
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r6.f55331g = r2
            r2 = 1
            r6.f55336y = r2
            int[] r3 = We.a.f25043m
            r4 = 2132084213(0x7f1505f5, float:1.980859E38)
            android.content.res.TypedArray r8 = r7.obtainStyledAttributes(r8, r3, r0, r4)
            r0 = 2130969604(0x7f040404, float:1.7547895E38)
            r3 = 200(0xc8, float:2.8E-43)
            p404tf.k.c(r7, r0, r3)
            o3.b r0 = Xe.b.f26356b
            r3 = 2130969620(0x7f040414, float:1.7547927E38)
            p404tf.k.d(r7, r3, r0)
            r0 = 0
            int r3 = r8.getDimensionPixelSize(r2, r0)
            r6.f55335x = r3
            r3 = 2
            int r4 = r8.getDimensionPixelSize(r3, r0)
            r6.f55328d = r4
            android.content.res.Resources r4 = r6.getResources()
            r5 = 2131166160(0x7f0703d0, float:1.7946558E38)
            int r5 = r4.getDimensionPixelSize(r5)
            r6.f55332h = r5
            r5 = 2131166158(0x7f0703ce, float:1.7946553E38)
            int r4 = r4.getDimensionPixelSize(r5)
            float r4 = (float) r4
            r6.f55329e = r4
            int r0 = r8.getColor(r0, r0)
            r1.setAntiAlias(r2)
            r1.setColor(r0)
            r0 = 0
            r6.b(r0)
            android.view.ViewConfiguration r7 = android.view.ViewConfiguration.get(r7)
            r7.getScaledTouchSlop()
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            r6.setImportantForAccessibility(r3)
            r8.recycle()
            return
    }

    public final int a(int r2) {
            r1 = this;
            r0 = 2
            int r1 = r1.f55335x
            if (r2 != r0) goto Le
            float r1 = (float) r1
            r2 = 1059648963(0x3f28f5c3, float:0.66)
            float r1 = r1 * r2
            int r1 = java.lang.Math.round(r1)
        Le:
            return r1
    }

    public final void b(float r7) {
            r6 = this;
            android.animation.ValueAnimator r0 = r6.f55325a
            if (r0 == 0) goto L7
            r0.cancel()
        L7:
            r0 = 1135869952(0x43b40000, float:360.0)
            float r7 = r7 % r0
            r6.f55333j = r7
            r0 = 1119092736(0x42b40000, float:90.0)
            float r0 = r7 - r0
            double r0 = (double) r0
            double r0 = java.lang.Math.toRadians(r0)
            r6.l = r0
            int r0 = r6.getHeight()
            int r0 = r0 / 2
            int r1 = r6.getWidth()
            int r1 = r1 / 2
            int r2 = r6.f55336y
            int r2 = r6.a(r2)
            float r1 = (float) r1
            float r2 = (float) r2
            double r3 = r6.l
            double r3 = java.lang.Math.cos(r3)
            float r3 = (float) r3
            float r3 = r3 * r2
            float r3 = r3 + r1
            float r0 = (float) r0
            double r4 = r6.l
            double r4 = java.lang.Math.sin(r4)
            float r1 = (float) r4
            float r2 = r2 * r1
            float r2 = r2 + r0
            int r0 = r6.f55328d
            float r0 = (float) r0
            float r1 = r3 - r0
            float r4 = r2 - r0
            float r3 = r3 + r0
            float r2 = r2 + r0
            android.graphics.RectF r0 = r6.f55331g
            r0.set(r1, r4, r3, r2)
            java.util.ArrayList r0 = r6.f55327c
            java.util.Iterator r0 = r0.iterator()
        L52:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L62
            java.lang.Object r1 = r0.next()
            com.google.android.material.timepicker.ClockHandView$a r1 = (com.google.android.material.timepicker.ClockHandView.a) r1
            r1.a(r7)
            goto L52
        L62:
            r6.invalidate()
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r14) {
            r13 = this;
            super.onDraw(r14)
            int r0 = r13.getHeight()
            int r0 = r0 / 2
            int r1 = r13.getWidth()
            int r1 = r1 / 2
            int r2 = r13.f55336y
            int r2 = r13.a(r2)
            float r4 = (float) r1
            float r3 = (float) r2
            double r5 = r13.l
            double r5 = java.lang.Math.cos(r5)
            float r5 = (float) r5
            float r5 = r5 * r3
            float r5 = r5 + r4
            r6 = r5
            float r5 = (float) r0
            double r7 = r13.l
            double r7 = java.lang.Math.sin(r7)
            float r7 = (float) r7
            float r3 = r3 * r7
            float r3 = r3 + r5
            android.graphics.Paint r8 = r13.f55330f
            r7 = 0
            r8.setStrokeWidth(r7)
            int r7 = r13.f55328d
            float r9 = (float) r7
            r14.drawCircle(r6, r3, r9, r8)
            double r9 = r13.l
            double r9 = java.lang.Math.sin(r9)
            double r11 = r13.l
            double r11 = java.lang.Math.cos(r11)
            int r2 = r2 - r7
            float r2 = (float) r2
            double r2 = (double) r2
            double r11 = r11 * r2
            int r6 = (int) r11
            int r1 = r1 + r6
            float r6 = (float) r1
            double r2 = r2 * r9
            int r1 = (int) r2
            int r0 = r0 + r1
            float r7 = (float) r0
            int r0 = r13.f55332h
            float r0 = (float) r0
            r8.setStrokeWidth(r0)
            r3 = r14
            r3.drawLine(r4, r5, r6, r7, r8)
            float r13 = r13.f55329e
            r3.drawCircle(r4, r5, r13, r8)
            return
    }

    @Override // android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            android.animation.ValueAnimator r1 = r0.f55325a
            boolean r1 = r1.isRunning()
            if (r1 != 0) goto L10
            float r1 = r0.f55333j
            r0.b(r1)
        L10:
            return
    }

    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
            r9 = this;
            int r0 = r10.getActionMasked()
            float r1 = r10.getX()
            float r10 = r10.getY()
            r2 = 2
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L49
            if (r0 == r3) goto L18
            if (r0 == r2) goto L18
            r0 = r4
            r5 = r0
            goto L4d
        L18:
            boolean r0 = r9.f55334k
            boolean r5 = r9.f55326b
            if (r5 == 0) goto L47
            int r5 = r9.getWidth()
            int r5 = r5 / r2
            int r6 = r9.getHeight()
            int r6 = r6 / r2
            float r5 = (float) r5
            float r6 = (float) r6
            float r5 = p242la.C5335f0.p(r5, r6, r1, r10)
            int r6 = r9.a(r2)
            android.content.Context r7 = r9.getContext()
            r8 = 12
            float r7 = p365rf.A.c(r7, r8)
            float r6 = (float) r6
            float r6 = r6 + r7
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 > 0) goto L44
            r5 = r2
            goto L45
        L44:
            r5 = r3
        L45:
            r9.f55336y = r5
        L47:
            r5 = r4
            goto L4d
        L49:
            r9.f55334k = r4
            r5 = r3
            r0 = r4
        L4d:
            boolean r6 = r9.f55334k
            int r7 = r9.getWidth()
            int r7 = r7 / r2
            int r8 = r9.getHeight()
            int r8 = r8 / r2
            float r2 = (float) r7
            float r1 = r1 - r2
            double r1 = (double) r1
            float r7 = (float) r8
            float r10 = r10 - r7
            double r7 = (double) r10
            double r1 = java.lang.Math.atan2(r7, r1)
            double r1 = java.lang.Math.toDegrees(r1)
            int r10 = (int) r1
            int r1 = r10 + 90
            if (r1 >= 0) goto L6e
            int r1 = r10 + 450
        L6e:
            float r10 = r9.f55333j
            float r1 = (float) r1
            int r10 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r10 == 0) goto L77
            r10 = r3
            goto L78
        L77:
            r10 = r4
        L78:
            if (r5 == 0) goto L7e
            if (r10 == 0) goto L7e
        L7c:
            r4 = r3
            goto L86
        L7e:
            if (r10 != 0) goto L82
            if (r0 == 0) goto L86
        L82:
            r9.b(r1)
            goto L7c
        L86:
            r10 = r6 | r4
            r9.f55334k = r10
            return r3
    }
}
