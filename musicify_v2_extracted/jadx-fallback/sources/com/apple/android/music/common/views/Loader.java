package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Loader extends android.widget.RelativeLayout {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f42361y = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.widget.ProgressBar f42362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f42365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f42366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f42367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f42368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.widget.ProgressBar f42369h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f42370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.animation.AnimatorSet f42371k;
    public final android.os.Handler l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f42372x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.Loader f42373a;

        public a(com.apple.android.music.common.views.Loader r1) {
                r0 = this;
                r0.<init>()
                r0.f42373a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                com.apple.android.music.common.views.Loader r3 = r3.f42373a
                r0 = 0
                r3.f42372x = r0
                android.widget.ProgressBar r1 = r3.f42362a
                if (r1 != 0) goto Lc
                r3.d()
            Lc:
                android.animation.AnimatorSet r1 = r3.f42371k
                if (r1 == 0) goto L16
                r1.end()
                r1 = 0
                r3.f42371k = r1
            L16:
                r1 = 1065353216(0x3f800000, float:1.0)
                r3.setAlpha(r1)
                int r1 = r3.getVisibility()
                r2 = 8
                if (r1 != r2) goto L26
                r3.setVisibility(r0)
            L26:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.Loader f42374a;

        public b(com.apple.android.music.common.views.Loader r1) {
                r0 = this;
                r0.<init>()
                r0.f42374a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                com.apple.android.music.common.views.Loader r0 = r0.f42374a
                r0.c()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.Loader f42375a;

        public c(com.apple.android.music.common.views.Loader r1) {
                r0 = this;
                r0.<init>()
                r0.f42375a = r1
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                int r1 = com.apple.android.music.common.views.Loader.f42361y
                com.apple.android.music.common.views.Loader r0 = r0.f42375a
                r0.a()
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                int r1 = com.apple.android.music.common.views.Loader.f42361y
                com.apple.android.music.common.views.Loader r0 = r0.f42375a
                r0.a()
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
    }

    public Loader(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public Loader(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public Loader(android.content.Context r5, android.util.AttributeSet r6, int r7) {
            r4 = this;
            r4.<init>(r5, r6, r7)
            r7 = 1
            r4.f42365d = r7
            android.content.res.Resources r0 = r5.getResources()
            r1 = 17170445(0x106000d, float:2.461195E-38)
            int r0 = r0.getColor(r1)
            android.content.res.Resources r1 = r4.getResources()
            r2 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r1 = r1.getColor(r2)
            r2 = 2131560359(0x7f0d07a7, float:1.8746088E38)
            if (r6 == 0) goto L4d
            int[] r3 = com.apple.android.music.P0.f38145i
            android.content.res.TypedArray r6 = r5.obtainStyledAttributes(r6, r3)
            r3 = 0
            int r0 = r6.getColor(r3, r0)
            r4.f42363b = r0
            r0 = 2
            int r0 = r6.getColor(r0, r1)
            r4.f42364c = r0
            r0 = 4
            java.lang.String r0 = r6.getString(r0)
            r4.f42366e = r0
            r0 = 5
            int r0 = r6.getResourceId(r0, r2)
            r4.f42367f = r0
            boolean r0 = r6.getBoolean(r7, r3)
            r4.f42370j = r0
            r6.recycle()
            goto L51
        L4d:
            r4.f42363b = r0
            r4.f42367f = r2
        L51:
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            int r6 = r4.f42367f
            r5.inflate(r6, r4, r7)
            r5 = 2131363619(0x7f0a0723, float:1.8347052E38)
            android.view.View r5 = r4.findViewById(r5)
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            int r6 = r4.f42363b
            r5.setBackgroundColor(r6)
            r4.d()
            r5 = 2131363622(0x7f0a0726, float:1.8347058E38)
            android.view.View r5 = r4.findViewById(r5)
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r4.f42368g = r5
            java.lang.String r6 = r4.f42366e
            if (r6 == 0) goto L7e
            r5.setText(r6)
            goto L83
        L7e:
            r6 = 8
            r5.setVisibility(r6)
        L83:
            android.os.Handler r5 = new android.os.Handler
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            r5.<init>(r6)
            r4.l = r5
            return
    }

    private android.animation.Animator.AnimatorListener getAnimationListener() {
            r1 = this;
            com.apple.android.music.common.views.Loader$c r0 = new com.apple.android.music.common.views.Loader$c
            r0.<init>(r1)
            return r0
    }

    public final void a() {
            r1 = this;
            r0 = 0
            r1.f42371k = r0
            int r0 = r1.getVisibility()
            if (r0 != 0) goto Le
            r0 = 8
            r1.setVisibility(r0)
        Le:
            return
    }

    public final void b() {
            r2 = this;
            android.os.Handler r0 = r2.l
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            r0 = 0
            r2.f42372x = r0
            android.os.Handler r0 = r2.l
            com.apple.android.music.common.views.Loader$b r1 = new com.apple.android.music.common.views.Loader$b
            r1.<init>(r2)
            r0.post(r1)
            return
    }

    public final void c() {
            r4 = this;
            android.animation.AnimatorSet r0 = r4.f42371k
            if (r0 == 0) goto La
            r0.end()
            r0 = 0
            r4.f42371k = r0
        La:
            boolean r0 = r4.f42365d
            if (r0 == 0) goto L4f
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            r4.f42371k = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1 = 1
            float[] r1 = new float[r1]
            r2 = 0
            r3 = 0
            r1[r3] = r2
            java.lang.String r2 = "alpha"
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r4, r2, r1)
            r0.add(r1)
            android.animation.AnimatorSet r1 = r4.f42371k
            r1.playTogether(r0)
            android.animation.AnimatorSet r0 = r4.f42371k
            r1 = 400(0x190, double:1.976E-321)
            r0.setDuration(r1)
            android.animation.AnimatorSet r0 = r4.f42371k
            android.view.animation.DecelerateInterpolator r1 = new android.view.animation.DecelerateInterpolator
            r1.<init>()
            r0.setInterpolator(r1)
            android.animation.AnimatorSet r0 = r4.f42371k
            android.animation.Animator$AnimatorListener r1 = r4.getAnimationListener()
            r0.addListener(r1)
            android.animation.AnimatorSet r4 = r4.f42371k
            r4.start()
            return
        L4f:
            r4.a()
            return
    }

    public final void d() {
            r3 = this;
            r0 = 2131363618(0x7f0a0722, float:1.834705E38)
            android.view.View r0 = r3.findViewById(r0)
            android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
            r3.f42362a = r0
            boolean r1 = r3.f42370j
            if (r1 == 0) goto L24
            r1 = 8
            r0.setVisibility(r1)
            r0 = 2131363438(0x7f0a066e, float:1.8346685E38)
            android.view.View r0 = r3.findViewById(r0)
            android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
            r3.f42369h = r0
            r3 = 0
            r0.setVisibility(r3)
            return
        L24:
            r1 = -16842919(0xfffffffffefeff59, float:-1.6947488E38)
            int[] r1 = new int[]{r1}
            int[][] r1 = new int[][]{r1}
            int r3 = r3.f42364c
            int[] r3 = new int[]{r3}
            android.content.res.ColorStateList r2 = new android.content.res.ColorStateList
            r2.<init>(r1, r3)
            r0.setIndeterminateTintList(r2)
            return
    }

    public final void e(boolean r5) {
            r4 = this;
            boolean r0 = r4.f42372x
            if (r0 == 0) goto L5
            return
        L5:
            if (r5 == 0) goto La
            r5 = 1500(0x5dc, float:2.102E-42)
            goto Lb
        La:
            r5 = 0
        Lb:
            android.os.Handler r0 = r4.l
            r1 = 0
            r0.removeCallbacksAndMessages(r1)
            android.os.Handler r0 = r4.l
            com.apple.android.music.common.views.Loader$a r1 = new com.apple.android.music.common.views.Loader$a
            r1.<init>(r4)
            long r2 = (long) r5
            r0.postDelayed(r1, r2)
            r5 = 1
            r4.f42372x = r5
            return
    }

    @Override // android.view.View
    public final boolean isShown() {
            r1 = this;
            boolean r0 = r1.f42372x
            if (r0 != 0) goto Ld
            boolean r1 = super.isShown()
            if (r1 == 0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            int r0 = r1.getVisibility()
            if (r0 != 0) goto Le
            r0 = 8
            r1.setVisibility(r0)
        Le:
            android.os.Handler r1 = r1.l
            r0 = 0
            r1.removeCallbacksAndMessages(r0)
            return
    }

    @Override // android.view.View
    public void setBackgroundColor(int r1) {
            r0 = this;
            r0.f42363b = r1
            r1 = 2131363619(0x7f0a0723, float:1.8347052E38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            int r0 = r0.f42363b
            r1.setBackgroundColor(r0)
            return
    }

    public void setEnableFadeOutAnimation(boolean r1) {
            r0 = this;
            r0.f42365d = r1
            return
    }

    public void setIsIndeterminate(boolean r1) {
            r0 = this;
            android.widget.ProgressBar r0 = r0.f42369h
            r0.setIndeterminate(r1)
            return
    }

    public void setLoaderSize(int r2) {
            r1 = this;
            android.widget.ProgressBar r0 = r1.f42369h
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            r0.width = r2
            android.widget.ProgressBar r1 = r1.f42369h
            r1.setLayoutParams(r0)
            return
    }

    public void setLoaderText(java.lang.String r3) {
            r2 = this;
            if (r3 == 0) goto L1c
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L1c
            com.apple.android.music.common.views.CustomTextView r0 = r2.f42368g
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L16
            com.apple.android.music.common.views.CustomTextView r0 = r2.f42368g
            r1 = 0
            r0.setVisibility(r1)
        L16:
            com.apple.android.music.common.views.CustomTextView r2 = r2.f42368g
            r2.setText(r3)
            return
        L1c:
            com.apple.android.music.common.views.CustomTextView r2 = r2.f42368g
            r3 = 8
            r2.setVisibility(r3)
            return
    }

    public void setLoaderTextColor(int r1) {
            r0 = this;
            com.apple.android.music.common.views.CustomTextView r0 = r0.f42368g
            r0.setTextColor(r1)
            return
    }

    public void setPrimaryColor(int r1) {
            r0 = this;
            r0.f42364c = r1
            r0.d()
            return
    }

    public void setProgress(int r3) {
            r2 = this;
            if (r3 <= 0) goto L1b
            android.widget.ProgressBar r0 = r2.f42369h
            boolean r1 = r0 instanceof com.google.android.material.progressindicator.LinearProgressIndicator
            if (r1 == 0) goto L1b
            int r0 = r0.getProgress()
            android.widget.ProgressBar r2 = r2.f42369h
            com.google.android.material.progressindicator.LinearProgressIndicator r2 = (com.google.android.material.progressindicator.LinearProgressIndicator) r2
            if (r0 <= 0) goto L16
            if (r0 > r3) goto L16
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            r2.a(r3, r0)
            return
        L1b:
            android.widget.ProgressBar r2 = r2.f42369h
            r2.setProgress(r3)
            return
    }
}
