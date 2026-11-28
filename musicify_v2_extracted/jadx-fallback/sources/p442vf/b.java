package p442vf;

import p442vf.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<S extends p442vf.c> extends android.widget.ProgressBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f77665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f77666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f77667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f77668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f77669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p442vf.a f77670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f77671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f77672h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final vf.b.a f77673j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p442vf.b.RunnableC0856b f77674k;
    public final vf.b.c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final vf.b.d f77675x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.progressindicator.LinearProgressIndicator f77676a;

        public a(com.google.android.material.progressindicator.LinearProgressIndicator r1) {
                r0 = this;
                r0.<init>()
                r0.f77676a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                com.google.android.material.progressindicator.LinearProgressIndicator r1 = r1.f77676a
                int r0 = r1.f77669e
                if (r0 <= 0) goto L9
                android.os.SystemClock.uptimeMillis()
            L9:
                r0 = 0
                r1.setVisibility(r0)
                return
        }
    }

    /* JADX INFO: renamed from: vf.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC0856b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.progressindicator.LinearProgressIndicator f77677a;

        public RunnableC0856b(com.google.android.material.progressindicator.LinearProgressIndicator r1) {
                r0 = this;
                r0.<init>()
                r0.f77677a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                com.google.android.material.progressindicator.LinearProgressIndicator r3 = r3.f77677a
                android.graphics.drawable.Drawable r0 = r3.getCurrentDrawable()
                vf.g r0 = (p442vf.g) r0
                r1 = 0
                r2 = 1
                r0.c(r1, r1, r2)
                vf.d r0 = r3.getProgressDrawable()
                if (r0 == 0) goto L1d
                vf.d r0 = r3.getProgressDrawable()
                boolean r0 = r0.isVisible()
                if (r0 != 0) goto L2e
            L1d:
                vf.j r0 = r3.getIndeterminateDrawable()
                if (r0 == 0) goto L2f
                vf.j r0 = r3.getIndeterminateDrawable()
                boolean r0 = r0.isVisible()
                if (r0 != 0) goto L2e
                goto L2f
            L2e:
                return
            L2f:
                r0 = 4
                r3.setVisibility(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends p451w5.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.progressindicator.LinearProgressIndicator f77678b;

        public c(com.google.android.material.progressindicator.LinearProgressIndicator r1) {
                r0 = this;
                r0.f77678b = r1
                r0.<init>()
                return
        }

        @Override // p451w5.c
        public final void a(android.graphics.drawable.Drawable r2) {
                r1 = this;
                com.google.android.material.progressindicator.LinearProgressIndicator r1 = r1.f77678b
                r2 = 0
                r1.setIndeterminate(r2)
                int r2 = r1.f77666b
                boolean r0 = r1.f77667c
                r1.a(r2, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends p451w5.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.progressindicator.LinearProgressIndicator f77679b;

        public d(com.google.android.material.progressindicator.LinearProgressIndicator r1) {
                r0 = this;
                r0.f77679b = r1
                r0.<init>()
                return
        }

        @Override // p451w5.c
        public final void a(android.graphics.drawable.Drawable r1) {
                r0 = this;
                com.google.android.material.progressindicator.LinearProgressIndicator r0 = r0.f77679b
                boolean r1 = r0.f77671g
                if (r1 != 0) goto Lb
                int r1 = r0.f77672h
                r0.setVisibility(r1)
            Lb:
                return
        }
    }

    public b(android.content.Context r12, android.util.AttributeSet r13, int r14) {
            r11 = this;
            r0 = 2132084189(0x7f1505dd, float:1.9808542E38)
            android.content.Context r12 = If.a.a(r12, r13, r14, r0)
            r11.<init>(r12, r13, r14)
            r12 = 0
            r11.f77671g = r12
            r0 = 4
            r11.f77672h = r0
            vf.b$a r1 = new vf.b$a
            r2 = r11
            com.google.android.material.progressindicator.LinearProgressIndicator r2 = (com.google.android.material.progressindicator.LinearProgressIndicator) r2
            r1.<init>(r2)
            r11.f77673j = r1
            vf.b$b r1 = new vf.b$b
            r1.<init>(r2)
            r11.f77674k = r1
            vf.b$c r1 = new vf.b$c
            r1.<init>(r2)
            r11.l = r1
            vf.b$d r1 = new vf.b$d
            r1.<init>(r2)
            r11.f77675x = r1
            android.content.Context r3 = r11.getContext()
            vf.q r1 = new vf.q
            r1.<init>()
            int[] r2 = new int[r12]
            r1.f77682c = r2
            android.content.res.Resources r2 = r3.getResources()
            r4 = 2131166390(0x7f0704b6, float:1.7947024E38)
            int r2 = r2.getDimensionPixelSize(r4)
            int[] r5 = We.a.f25035d
            int[] r8 = new int[r12]
            r6 = 2130969463(0x7f040377, float:1.7547609E38)
            r7 = 2132084152(0x7f1505b8, float:1.9808466E38)
            p365rf.x.a(r3, r13, r6, r7)
            r4 = r13
            p365rf.x.b(r3, r4, r5, r6, r7, r8)
            r13 = r5
            android.content.res.TypedArray r5 = r3.obtainStyledAttributes(r4, r13, r6, r7)
            r6 = 9
            int r2 = p480xf.c.c(r3, r5, r6, r2)
            r1.f77680a = r2
            r2 = 8
            int r2 = p480xf.c.c(r3, r5, r2, r12)
            int r6 = r1.f77680a
            r9 = 2
            int r6 = r6 / r9
            int r2 = java.lang.Math.min(r2, r6)
            r1.f77681b = r2
            r2 = 5
            int r2 = r5.getInt(r2, r12)
            r1.f77684e = r2
            r2 = 1
            int r6 = r5.getInt(r2, r12)
            r1.f77685f = r6
            r6 = 3
            int r6 = r5.getDimensionPixelSize(r6, r12)
            r1.f77686g = r6
            boolean r6 = r5.hasValue(r9)
            r10 = -1
            if (r6 != 0) goto L9f
            r6 = 2130968941(0x7f04016d, float:1.754655E38)
            int r6 = F2.a.f(r3, r6, r10)
            int[] r6 = new int[]{r6}
            r1.f77682c = r6
            goto Lc3
        L9f:
            android.util.TypedValue r6 = r5.peekValue(r9)
            int r6 = r6.type
            if (r6 == r2) goto Lb2
            int r6 = r5.getColor(r9, r10)
            int[] r6 = new int[]{r6}
            r1.f77682c = r6
            goto Lc3
        Lb2:
            android.content.res.Resources r6 = r3.getResources()
            int r7 = r5.getResourceId(r9, r10)
            int[] r6 = r6.getIntArray(r7)
            r1.f77682c = r6
            int r6 = r6.length
            if (r6 == 0) goto L16a
        Lc3:
            r6 = 7
            boolean r7 = r5.hasValue(r6)
            if (r7 == 0) goto Ld1
            int r6 = r5.getColor(r6, r10)
            r1.f77683d = r6
            goto Lfc
        Ld1:
            int[] r6 = r1.f77682c
            r6 = r6[r12]
            r1.f77683d = r6
            android.content.res.Resources$Theme r6 = r3.getTheme()
            r7 = 16842803(0x1010033, float:2.36937E-38)
            int[] r7 = new int[]{r7}
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7)
            r7 = 1045220557(0x3e4ccccd, float:0.2)
            float r7 = r6.getFloat(r12, r7)
            r6.recycle()
            r6 = 1132396544(0x437f0000, float:255.0)
            float r7 = r7 * r6
            int r6 = (int) r7
            int r7 = r1.f77683d
            int r6 = F2.a.d(r7, r6)
            r1.f77683d = r6
        Lfc:
            r5.recycle()
            int[] r5 = We.a.w
            int[] r8 = new int[r12]
            r6 = 2130969463(0x7f040377, float:1.7547609E38)
            r7 = 2132084152(0x7f1505b8, float:1.9808466E38)
            p365rf.x.a(r3, r4, r6, r7)
            p365rf.x.b(r3, r4, r5, r6, r7, r8)
            android.content.res.TypedArray r5 = r3.obtainStyledAttributes(r4, r5, r6, r7)
            int r6 = r5.getInt(r12, r2)
            r1.f77739h = r6
            int r6 = r5.getInt(r2, r12)
            r1.f77740i = r6
            int r6 = r5.getDimensionPixelSize(r9, r12)
            int r7 = r1.f77680a
            int r6 = java.lang.Math.min(r6, r7)
            r1.f77742k = r6
            r5.recycle()
            r1.a()
            int r5 = r1.f77740i
            if (r5 != r2) goto L137
            r5 = r2
            goto L138
        L137:
            r5 = r12
        L138:
            r1.f77741j = r5
            r11.f77665a = r1
            int[] r8 = new int[r12]
            r7 = 2132084152(0x7f1505b8, float:1.9808466E38)
            p365rf.x.a(r3, r4, r14, r7)
            r5 = r13
            r6 = r14
            p365rf.x.b(r3, r4, r5, r6, r7, r8)
            android.content.res.TypedArray r12 = r3.obtainStyledAttributes(r4, r5, r6, r7)
            r13 = 6
            r12.getInt(r13, r10)
            int r13 = r12.getInt(r0, r10)
            r14 = 1000(0x3e8, float:1.401E-42)
            int r13 = java.lang.Math.min(r13, r14)
            r11.f77669e = r13
            r12.recycle()
            vf.a r12 = new vf.a
            r12.<init>()
            r11.f77670f = r12
            r11.f77668d = r2
            return
        L16a:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "indicatorColors cannot be empty when indicatorColor is not used."
            r11.<init>(r12)
            throw r11
    }

    private p442vf.h<S> getCurrentDrawingDelegate() {
            r1 = this;
            boolean r0 = r1.isIndeterminate()
            if (r0 == 0) goto L14
            vf.j r0 = r1.getIndeterminateDrawable()
            if (r0 != 0) goto Ld
            goto L1a
        Ld:
            vf.j r1 = r1.getIndeterminateDrawable()
            vf.k r1 = r1.f77712x
            return r1
        L14:
            vf.d r0 = r1.getProgressDrawable()
            if (r0 != 0) goto L1c
        L1a:
            r1 = 0
            return r1
        L1c:
            vf.d r1 = r1.getProgressDrawable()
            vf.k r1 = r1.f77691x
            return r1
    }

    public void a(int r2, boolean r3) {
            r1 = this;
            boolean r0 = r1.isIndeterminate()
            if (r0 == 0) goto L4c
            vf.d r0 = r1.getProgressDrawable()
            if (r0 == 0) goto L5e
            r1.f77666b = r2
            r1.f77667c = r3
            r2 = 1
            r1.f77671g = r2
            vf.j r2 = r1.getIndeterminateDrawable()
            boolean r2 = r2.isVisible()
            if (r2 == 0) goto L42
            vf.a r2 = r1.f77670f
            android.content.Context r3 = r1.getContext()
            android.content.ContentResolver r3 = r3.getContentResolver()
            r2.getClass()
            java.lang.String r2 = "animator_duration_scale"
            r0 = 1065353216(0x3f800000, float:1.0)
            float r2 = android.provider.Settings.Global.getFloat(r3, r2, r0)
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L38
            goto L42
        L38:
            vf.j r1 = r1.getIndeterminateDrawable()
            vf.i<android.animation.ObjectAnimator> r1 = r1.f77713y
            r1.d()
            return
        L42:
            vf.b$c r2 = r1.l
            vf.j r1 = r1.getIndeterminateDrawable()
            r2.a(r1)
            return
        L4c:
            super.setProgress(r2)
            vf.d r2 = r1.getProgressDrawable()
            if (r2 == 0) goto L5e
            if (r3 != 0) goto L5e
            vf.d r1 = r1.getProgressDrawable()
            r1.jumpToCurrentState()
        L5e:
            return
    }

    public final boolean b() {
            r2 = this;
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            boolean r0 = r2.isAttachedToWindow()
            if (r0 == 0) goto L2c
            int r0 = r2.getWindowVisibility()
            if (r0 != 0) goto L2c
            r0 = r2
        Lf:
            int r1 = r0.getVisibility()
            if (r1 == 0) goto L16
            goto L2c
        L16:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L23
            int r2 = r2.getWindowVisibility()
            if (r2 != 0) goto L2c
            goto L27
        L23:
            boolean r1 = r0 instanceof android.view.View
            if (r1 != 0) goto L29
        L27:
            r2 = 1
            return r2
        L29:
            android.view.View r0 = (android.view.View) r0
            goto Lf
        L2c:
            r2 = 0
            return r2
    }

    @Override // android.widget.ProgressBar
    public android.graphics.drawable.Drawable getCurrentDrawable() {
            r1 = this;
            boolean r0 = r1.isIndeterminate()
            if (r0 == 0) goto Lb
            vf.j r1 = r1.getIndeterminateDrawable()
            return r1
        Lb:
            vf.d r1 = r1.getProgressDrawable()
            return r1
    }

    public int getHideAnimationBehavior() {
            r0 = this;
            S extends vf.c r0 = r0.f77665a
            int r0 = r0.f77685f
            return r0
    }

    @Override // android.widget.ProgressBar
    public /* bridge */ /* synthetic */ android.graphics.drawable.Drawable getIndeterminateDrawable() {
            r0 = this;
            vf.j r0 = r0.getIndeterminateDrawable()
            return r0
    }

    @Override // android.widget.ProgressBar
    public p442vf.j<S> getIndeterminateDrawable() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = super.getIndeterminateDrawable()
            vf.j r0 = (p442vf.j) r0
            return r0
    }

    public int[] getIndicatorColor() {
            r0 = this;
            S extends vf.c r0 = r0.f77665a
            int[] r0 = r0.f77682c
            return r0
    }

    public int getIndicatorTrackGapSize() {
            r0 = this;
            S extends vf.c r0 = r0.f77665a
            int r0 = r0.f77686g
            return r0
    }

    @Override // android.widget.ProgressBar
    public /* bridge */ /* synthetic */ android.graphics.drawable.Drawable getProgressDrawable() {
            r0 = this;
            vf.d r0 = r0.getProgressDrawable()
            return r0
    }

    @Override // android.widget.ProgressBar
    public p442vf.d<S> getProgressDrawable() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = super.getProgressDrawable()
            vf.d r0 = (p442vf.d) r0
            return r0
    }

    public int getShowAnimationBehavior() {
            r0 = this;
            S extends vf.c r0 = r0.f77665a
            int r0 = r0.f77684e
            return r0
    }

    public int getTrackColor() {
            r0 = this;
            S extends vf.c r0 = r0.f77665a
            int r0 = r0.f77683d
            return r0
    }

    public int getTrackCornerRadius() {
            r0 = this;
            S extends vf.c r0 = r0.f77665a
            int r0 = r0.f77681b
            return r0
    }

    public int getTrackThickness() {
            r0 = this;
            S extends vf.c r0 = r0.f77665a
            int r0 = r0.f77680a
            return r0
    }

    @Override // android.view.View
    public final void invalidate() {
            r1 = this;
            super.invalidate()
            android.graphics.drawable.Drawable r0 = r1.getCurrentDrawable()
            if (r0 == 0) goto L10
            android.graphics.drawable.Drawable r1 = r1.getCurrentDrawable()
            r1.invalidateSelf()
        L10:
            return
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
            r3 = this;
            super.onAttachedToWindow()
            vf.d r0 = r3.getProgressDrawable()
            if (r0 == 0) goto L1a
            vf.j r0 = r3.getIndeterminateDrawable()
            if (r0 == 0) goto L1a
            vf.j r0 = r3.getIndeterminateDrawable()
            vf.i<android.animation.ObjectAnimator> r0 = r0.f77713y
            vf.b$c r1 = r3.l
            r0.c(r1)
        L1a:
            vf.d r0 = r3.getProgressDrawable()
            vf.b$d r1 = r3.f77675x
            if (r0 == 0) goto L3e
            vf.d r0 = r3.getProgressDrawable()
            java.util.ArrayList r2 = r0.f77700f
            if (r2 != 0) goto L31
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f77700f = r2
        L31:
            java.util.ArrayList r2 = r0.f77700f
            boolean r2 = r2.contains(r1)
            if (r2 != 0) goto L3e
            java.util.ArrayList r0 = r0.f77700f
            r0.add(r1)
        L3e:
            vf.j r0 = r3.getIndeterminateDrawable()
            if (r0 == 0) goto L60
            vf.j r0 = r3.getIndeterminateDrawable()
            java.util.ArrayList r2 = r0.f77700f
            if (r2 != 0) goto L53
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f77700f = r2
        L53:
            java.util.ArrayList r2 = r0.f77700f
            boolean r2 = r2.contains(r1)
            if (r2 != 0) goto L60
            java.util.ArrayList r0 = r0.f77700f
            r0.add(r1)
        L60:
            boolean r0 = r3.b()
            if (r0 == 0) goto L71
            int r0 = r3.f77669e
            if (r0 <= 0) goto L6d
            android.os.SystemClock.uptimeMillis()
        L6d:
            r0 = 0
            r3.setVisibility(r0)
        L71:
            return
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
            r2 = this;
            vf.b$b r0 = r2.f77674k
            r2.removeCallbacks(r0)
            vf.b$a r0 = r2.f77673j
            r2.removeCallbacks(r0)
            android.graphics.drawable.Drawable r0 = r2.getCurrentDrawable()
            vf.g r0 = (p442vf.g) r0
            r1 = 0
            r0.c(r1, r1, r1)
            vf.j r0 = r2.getIndeterminateDrawable()
            vf.b$d r1 = r2.f77675x
            if (r0 == 0) goto L2c
            vf.j r0 = r2.getIndeterminateDrawable()
            r0.e(r1)
            vf.j r0 = r2.getIndeterminateDrawable()
            vf.i<android.animation.ObjectAnimator> r0 = r0.f77713y
            r0.f()
        L2c:
            vf.d r0 = r2.getProgressDrawable()
            if (r0 == 0) goto L39
            vf.d r0 = r2.getProgressDrawable()
            r0.e(r1)
        L39:
            super.onDetachedFromWindow()
            return
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(android.graphics.Canvas r6) {
            r5 = this;
            monitor-enter(r5)
            int r0 = r6.save()     // Catch: java.lang.Throwable -> L12
            int r1 = r5.getPaddingLeft()     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L14
            int r1 = r5.getPaddingTop()     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L21
            goto L14
        L12:
            r6 = move-exception
            goto L59
        L14:
            int r1 = r5.getPaddingLeft()     // Catch: java.lang.Throwable -> L12
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L12
            int r2 = r5.getPaddingTop()     // Catch: java.lang.Throwable -> L12
            float r2 = (float) r2     // Catch: java.lang.Throwable -> L12
            r6.translate(r1, r2)     // Catch: java.lang.Throwable -> L12
        L21:
            int r1 = r5.getPaddingRight()     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L2d
            int r1 = r5.getPaddingBottom()     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L4d
        L2d:
            int r1 = r5.getWidth()     // Catch: java.lang.Throwable -> L12
            int r2 = r5.getPaddingLeft()     // Catch: java.lang.Throwable -> L12
            int r3 = r5.getPaddingRight()     // Catch: java.lang.Throwable -> L12
            int r2 = r2 + r3
            int r1 = r1 - r2
            int r2 = r5.getHeight()     // Catch: java.lang.Throwable -> L12
            int r3 = r5.getPaddingTop()     // Catch: java.lang.Throwable -> L12
            int r4 = r5.getPaddingBottom()     // Catch: java.lang.Throwable -> L12
            int r3 = r3 + r4
            int r2 = r2 - r3
            r3 = 0
            r6.clipRect(r3, r3, r1, r2)     // Catch: java.lang.Throwable -> L12
        L4d:
            android.graphics.drawable.Drawable r1 = r5.getCurrentDrawable()     // Catch: java.lang.Throwable -> L12
            r1.draw(r6)     // Catch: java.lang.Throwable -> L12
            r6.restoreToCount(r0)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r5)
            return
        L59:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            throw r6
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int r3, int r4) {
            r2 = this;
            monitor-enter(r2)
            vf.h r0 = r2.getCurrentDrawingDelegate()     // Catch: java.lang.Throwable -> L25
            if (r0 != 0) goto L9
            monitor-exit(r2)
            return
        L9:
            int r1 = r2.getSuggestedMinimumWidth()     // Catch: java.lang.Throwable -> L25
            int r3 = android.view.View.getDefaultSize(r1, r3)     // Catch: java.lang.Throwable -> L25
            r1 = r0
            vf.k r1 = (p442vf.k) r1     // Catch: java.lang.Throwable -> L25
            S extends vf.c r1 = r1.f77705a     // Catch: java.lang.Throwable -> L25
            vf.q r1 = (p442vf.q) r1     // Catch: java.lang.Throwable -> L25
            int r1 = r1.f77680a     // Catch: java.lang.Throwable -> L25
            if (r1 >= 0) goto L27
            int r0 = r2.getSuggestedMinimumHeight()     // Catch: java.lang.Throwable -> L25
            int r4 = android.view.View.getDefaultSize(r0, r4)     // Catch: java.lang.Throwable -> L25
            goto L39
        L25:
            r3 = move-exception
            goto L3e
        L27:
            vf.k r0 = (p442vf.k) r0     // Catch: java.lang.Throwable -> L25
            S extends vf.c r4 = r0.f77705a     // Catch: java.lang.Throwable -> L25
            vf.q r4 = (p442vf.q) r4     // Catch: java.lang.Throwable -> L25
            int r4 = r4.f77680a     // Catch: java.lang.Throwable -> L25
            int r0 = r2.getPaddingTop()     // Catch: java.lang.Throwable -> L25
            int r4 = r4 + r0
            int r0 = r2.getPaddingBottom()     // Catch: java.lang.Throwable -> L25
            int r4 = r4 + r0
        L39:
            r2.setMeasuredDimension(r3, r4)     // Catch: java.lang.Throwable -> L25
            monitor-exit(r2)
            return
        L3e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L25
            throw r3
    }

    @Override // android.view.View
    public final void onVisibilityChanged(android.view.View r2, int r3) {
            r1 = this;
            super.onVisibilityChanged(r2, r3)
            r2 = 0
            if (r3 != 0) goto L8
            r3 = 1
            goto L9
        L8:
            r3 = r2
        L9:
            boolean r0 = r1.f77668d
            if (r0 != 0) goto Le
            return
        Le:
            android.graphics.drawable.Drawable r0 = r1.getCurrentDrawable()
            vf.g r0 = (p442vf.g) r0
            boolean r1 = r1.b()
            r0.c(r1, r2, r3)
            return
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int r2) {
            r1 = this;
            super.onWindowVisibilityChanged(r2)
            boolean r2 = r1.f77668d
            if (r2 != 0) goto L8
            return
        L8:
            android.graphics.drawable.Drawable r2 = r1.getCurrentDrawable()
            vf.g r2 = (p442vf.g) r2
            boolean r1 = r1.b()
            r0 = 0
            r2.c(r1, r0, r0)
            return
    }

    public void setAnimatorDurationScaleProvider(p442vf.a r2) {
            r1 = this;
            r1.f77670f = r2
            vf.d r0 = r1.getProgressDrawable()
            if (r0 == 0) goto Le
            vf.d r0 = r1.getProgressDrawable()
            r0.f77697c = r2
        Le:
            vf.j r0 = r1.getIndeterminateDrawable()
            if (r0 == 0) goto L1a
            vf.j r1 = r1.getIndeterminateDrawable()
            r1.f77697c = r2
        L1a:
            return
    }

    public void setHideAnimationBehavior(int r2) {
            r1 = this;
            S extends vf.c r0 = r1.f77665a
            r0.f77685f = r2
            r1.invalidate()
            return
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean r3) {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.isIndeterminate()     // Catch: java.lang.Throwable -> L28
            if (r3 != r0) goto L9
            monitor-exit(r2)
            return
        L9:
            android.graphics.drawable.Drawable r0 = r2.getCurrentDrawable()     // Catch: java.lang.Throwable -> L28
            vf.g r0 = (p442vf.g) r0     // Catch: java.lang.Throwable -> L28
            r1 = 0
            if (r0 == 0) goto L15
            r0.c(r1, r1, r1)     // Catch: java.lang.Throwable -> L28
        L15:
            super.setIndeterminate(r3)     // Catch: java.lang.Throwable -> L28
            android.graphics.drawable.Drawable r3 = r2.getCurrentDrawable()     // Catch: java.lang.Throwable -> L28
            vf.g r3 = (p442vf.g) r3     // Catch: java.lang.Throwable -> L28
            if (r3 == 0) goto L2a
            boolean r0 = r2.b()     // Catch: java.lang.Throwable -> L28
            r3.c(r0, r1, r1)     // Catch: java.lang.Throwable -> L28
            goto L2a
        L28:
            r3 = move-exception
            goto L3f
        L2a:
            boolean r0 = r3 instanceof p442vf.j     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L3b
            boolean r0 = r2.b()     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L3b
            vf.j r3 = (p442vf.j) r3     // Catch: java.lang.Throwable -> L28
            vf.i<android.animation.ObjectAnimator> r3 = r3.f77713y     // Catch: java.lang.Throwable -> L28
            r3.e()     // Catch: java.lang.Throwable -> L28
        L3b:
            r2.f77671g = r1     // Catch: java.lang.Throwable -> L28
            monitor-exit(r2)
            return
        L3f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L28
            throw r3
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(android.graphics.drawable.Drawable r3) {
            r2 = this;
            if (r3 != 0) goto L7
            r3 = 0
            super.setIndeterminateDrawable(r3)
            return
        L7:
            boolean r0 = r3 instanceof p442vf.j
            if (r0 == 0) goto L16
            r0 = r3
            vf.g r0 = (p442vf.g) r0
            r1 = 0
            r0.c(r1, r1, r1)
            super.setIndeterminateDrawable(r3)
            return
        L16:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Cannot set framework drawable as indeterminate drawable."
            r2.<init>(r3)
            throw r2
    }

    public void setIndicatorColor(int... r4) {
            r3 = this;
            int r0 = r4.length
            if (r0 != 0) goto L15
            r4 = 1
            int[] r4 = new int[r4]
            android.content.Context r0 = r3.getContext()
            r1 = 2130968941(0x7f04016d, float:1.754655E38)
            r2 = -1
            int r0 = F2.a.f(r0, r1, r2)
            r1 = 0
            r4[r1] = r0
        L15:
            int[] r0 = r3.getIndicatorColor()
            boolean r0 = java.util.Arrays.equals(r0, r4)
            if (r0 != 0) goto L2f
            S extends vf.c r0 = r3.f77665a
            r0.f77682c = r4
            vf.j r4 = r3.getIndeterminateDrawable()
            vf.i<android.animation.ObjectAnimator> r4 = r4.f77713y
            r4.b()
            r3.invalidate()
        L2f:
            return
    }

    public void setIndicatorTrackGapSize(int r3) {
            r2 = this;
            S extends vf.c r0 = r2.f77665a
            int r1 = r0.f77686g
            if (r1 == r3) goto Le
            r0.f77686g = r3
            r0.a()
            r2.invalidate()
        Le:
            return
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int r2) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.isIndeterminate()     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L9
            monitor-exit(r1)
            return
        L9:
            r0 = 0
            r1.a(r2, r0)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r1)
            return
        Lf:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            if (r2 != 0) goto L7
            r2 = 0
            super.setProgressDrawable(r2)
            return
        L7:
            boolean r0 = r2 instanceof p442vf.d
            if (r0 == 0) goto L28
            vf.d r2 = (p442vf.d) r2
            r0 = 0
            r2.c(r0, r0, r0)
            super.setProgressDrawable(r2)
            int r0 = r1.getProgress()
            float r0 = (float) r0
            int r1 = r1.getMax()
            float r1 = (float) r1
            float r0 = r0 / r1
            r1 = 1176256512(0x461c4000, float:10000.0)
            float r0 = r0 * r1
            int r1 = (int) r0
            r2.setLevel(r1)
            return
        L28:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot set framework drawable as progress drawable."
            r1.<init>(r2)
            throw r1
    }

    public void setShowAnimationBehavior(int r2) {
            r1 = this;
            S extends vf.c r0 = r1.f77665a
            r0.f77684e = r2
            r1.invalidate()
            return
    }

    public void setTrackColor(int r3) {
            r2 = this;
            S extends vf.c r0 = r2.f77665a
            int r1 = r0.f77683d
            if (r1 == r3) goto Lb
            r0.f77683d = r3
            r2.invalidate()
        Lb:
            return
    }

    public void setTrackCornerRadius(int r3) {
            r2 = this;
            S extends vf.c r0 = r2.f77665a
            int r1 = r0.f77681b
            if (r1 == r3) goto L13
            int r1 = r0.f77680a
            int r1 = r1 / 2
            int r3 = java.lang.Math.min(r3, r1)
            r0.f77681b = r3
            r2.invalidate()
        L13:
            return
    }

    public void setTrackThickness(int r3) {
            r2 = this;
            S extends vf.c r0 = r2.f77665a
            int r1 = r0.f77680a
            if (r1 == r3) goto Lb
            r0.f77680a = r3
            r2.requestLayout()
        Lb:
            return
    }

    public void setVisibilityAfterHide(int r2) {
            r1 = this;
            if (r2 == 0) goto L12
            r0 = 4
            if (r2 == r0) goto L12
            r0 = 8
            if (r2 != r0) goto La
            goto L12
        La:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View."
            r1.<init>(r2)
            throw r1
        L12:
            r1.f77672h = r2
            return
    }
}
