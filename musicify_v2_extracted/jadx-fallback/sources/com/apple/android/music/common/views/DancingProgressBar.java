package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DancingProgressBar extends android.view.View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Handler f42256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.Paint f42257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.common.views.DancingProgressBar.a[] f42260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f42261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.Random f42263h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f42264j;

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f42266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f42267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.animation.ValueAnimator f42268d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.DancingProgressBar f42269e;

        /* JADX INFO: renamed from: com.apple.android.music.common.views.DancingProgressBar$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0509a implements android.animation.Animator.AnimatorListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.views.DancingProgressBar.a f42270a;

            public C0509a(com.apple.android.music.common.views.DancingProgressBar.a r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f42270a = r1
                    return
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(android.animation.Animator r1) {
                    r0 = this;
                    return
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(android.animation.Animator r1) {
                    r0 = this;
                    return
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(android.animation.Animator r4) {
                    r3 = this;
                    com.apple.android.music.common.views.DancingProgressBar$a r4 = r3.f42270a
                    boolean r0 = r4.f42266b
                    if (r0 == 0) goto L30
                    boolean r0 = r4.f42267c
                    com.apple.android.music.common.views.DancingProgressBar r1 = r4.f42269e
                    if (r0 == 0) goto L25
                    java.util.Random r3 = r1.f42263h
                    float r3 = r3.nextFloat()
                    int r0 = r1.f42258c
                    float r2 = (float) r0
                    int r1 = r1.f42259d
                    float r1 = (float) r1
                    float r1 = r1 * r3
                    float r1 = r1 + r2
                    int r3 = (int) r1
                    android.animation.ValueAnimator r1 = r4.f42268d
                    int[] r3 = new int[]{r0, r3}
                    r1.setIntValues(r3)
                    goto L30
                L25:
                    android.os.Handler r0 = r1.f42256a
                    com.apple.android.music.common.views.P r1 = new com.apple.android.music.common.views.P
                    r2 = 0
                    r1.<init>(r3, r2)
                    r0.post(r1)
                L30:
                    boolean r3 = r4.f42266b
                    r3 = r3 ^ 1
                    r4.f42266b = r3
                    return
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(android.animation.Animator r1) {
                    r0 = this;
                    return
            }
        }

        public a(com.apple.android.music.common.views.DancingProgressBar r3) {
                r2 = this;
                r2.<init>()
                r2.f42269e = r3
                android.animation.ValueAnimator r3 = new android.animation.ValueAnimator
                r3.<init>()
                r2.f42268d = r3
                r0 = 270(0x10e, double:1.334E-321)
                r3.setDuration(r0)
                android.view.animation.LinearInterpolator r0 = new android.view.animation.LinearInterpolator
                r0.<init>()
                r3.setInterpolator(r0)
                r0 = 2
                r3.setRepeatMode(r0)
                r0 = -1
                r3.setRepeatCount(r0)
                com.apple.android.music.common.views.DancingProgressBar$a$a r0 = new com.apple.android.music.common.views.DancingProgressBar$a$a
                r0.<init>(r2)
                r3.addListener(r0)
                com.apple.android.music.common.views.O r0 = new com.apple.android.music.common.views.O
                r0.<init>(r2)
                r3.addUpdateListener(r0)
                return
        }
    }

    public DancingProgressBar(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public DancingProgressBar(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public DancingProgressBar(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r2.<init>(r3)
            r0.f42256a = r2
            java.util.Random r2 = new java.util.Random
            r2.<init>()
            r0.f42263h = r2
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r0.f42257b = r2
            r3 = 2131099777(0x7f060081, float:1.7811917E38)
            int r1 = r1.getColor(r3)
            r2.setColor(r1)
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r2.setStyle(r1)
            r1 = 4
            com.apple.android.music.common.views.DancingProgressBar$a[] r1 = new com.apple.android.music.common.views.DancingProgressBar.a[r1]
            r0.f42260e = r1
            r1 = 0
        L31:
            com.apple.android.music.common.views.DancingProgressBar$a[] r2 = r0.f42260e
            int r3 = r2.length
            if (r1 >= r3) goto L47
            com.apple.android.music.common.views.DancingProgressBar$a r3 = new com.apple.android.music.common.views.DancingProgressBar$a
            r3.<init>(r0)
            r2[r1] = r3
            com.apple.android.music.common.views.DancingProgressBar$a[] r2 = r0.f42260e
            r2 = r2[r1]
            r2.getClass()
            int r1 = r1 + 1
            goto L31
        L47:
            return
    }

    public final void a() {
            r5 = this;
            com.apple.android.music.common.views.DancingProgressBar$a[] r5 = r5.f42260e
            int r0 = r5.length
            r1 = 0
            r2 = r1
        L5:
            if (r2 >= r0) goto L1d
            r3 = r5[r2]
            r3.f42267c = r1
            r3.f42266b = r1
            r3.f42265a = r1
            android.animation.ValueAnimator r3 = r3.f42268d
            boolean r4 = r3.isRunning()
            if (r4 == 0) goto L1a
            r3.cancel()
        L1a:
            int r2 = r2 + 1
            goto L5
        L1d:
            return
    }

    public final void b() {
            r9 = this;
            r0 = 1
            r9.f42264j = r0
            com.apple.android.music.common.views.DancingProgressBar$a[] r9 = r9.f42260e
            int r1 = r9.length
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L38
            r4 = r9[r3]
            r4.f42267c = r0
            r4.f42266b = r2
            com.apple.android.music.common.views.DancingProgressBar r5 = r4.f42269e
            java.util.Random r6 = r5.f42263h
            float r6 = r6.nextFloat()
            int r7 = r5.f42258c
            float r8 = (float) r7
            int r5 = r5.f42259d
            float r5 = (float) r5
            float r5 = r5 * r6
            float r5 = r5 + r8
            int r5 = (int) r5
            android.animation.ValueAnimator r6 = r4.f42268d
            int[] r5 = new int[]{r7, r5}
            r6.setIntValues(r5)
            android.animation.ValueAnimator r4 = r4.f42268d
            boolean r5 = r4.isRunning()
            if (r5 != 0) goto L35
            r4.start()
        L35:
            int r3 = r3 + 1
            goto L8
        L38:
            return
    }

    public final void c() {
            r6 = this;
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131165406(0x7f0700de, float:1.7945028E38)
            int r0 = r0.getDimensionPixelSize(r1)
            r6.f42262g = r0
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131165407(0x7f0700df, float:1.794503E38)
            int r0 = r0.getDimensionPixelSize(r1)
            r6.f42261f = r0
            int r0 = r6.getHeight()
            float r0 = (float) r0
            r1 = 1036831949(0x3dcccccd, float:0.1)
            float r0 = r0 * r1
            int r0 = (int) r0
            r6.f42258c = r0
            int r0 = r6.getHeight()
            int r1 = r6.f42258c
            int r0 = r0 - r1
            r6.f42259d = r0
            com.apple.android.music.common.views.DancingProgressBar$a[] r6 = r6.f42260e
            int r0 = r6.length
            r1 = 0
            r2 = r1
        L3c:
            if (r2 >= r0) goto L52
            r3 = r6[r2]
            boolean r4 = r3.f42267c
            if (r4 != 0) goto L4f
            r3.f42267c = r1
            com.apple.android.music.common.views.DancingProgressBar r4 = r3.f42269e
            int r5 = r4.f42258c
            r3.f42265a = r5
            r4.postInvalidate()
        L4f:
            int r2 = r2 + 1
            goto L3c
        L52:
            return
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            boolean r0 = r1.f42264j
            if (r0 == 0) goto Ld
            r1.c()
            r1.b()
        Ld:
            return
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
            r0 = this;
            super.onDetachedFromWindow()
            r0.a()
            r0.clearAnimation()
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r14) {
            r13 = this;
            com.apple.android.music.common.views.DancingProgressBar$a[] r0 = r13.f42260e
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L5:
            if (r2 >= r1) goto L2b
            r4 = r0[r2]
            int r5 = r13.getHeight()
            int r4 = r4.f42265a
            int r5 = r5 - r4
            int r4 = r13.f42261f
            int r4 = r4 + r3
            int r6 = r13.getHeight()
            float r8 = (float) r3
            float r9 = (float) r5
            float r10 = (float) r4
            float r11 = (float) r6
            android.graphics.Paint r12 = r13.f42257b
            r7 = r14
            r7.drawRect(r8, r9, r10, r11, r12)
            int r14 = r13.f42261f
            int r4 = r13.f42262g
            int r14 = r14 + r4
            int r3 = r3 + r14
            int r2 = r2 + 1
            r14 = r7
            goto L5
        L2b:
            r7 = r14
            super.onDraw(r7)
            return
    }

    @Override // android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            if (r1 == 0) goto L8
            r0.c()
        L8:
            return
    }

    public void setBarColor(int r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f42257b
            r0.setColor(r1)
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r0.setStyle(r1)
            return
    }
}
