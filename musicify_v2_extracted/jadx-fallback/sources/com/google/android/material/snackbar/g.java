package com.google.android.material.snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f55082a;

    public g(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
            r0 = this;
            r0.<init>()
            r0.f55082a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            r0 = 1
            r1 = 0
            r2 = 2
            com.google.android.material.snackbar.BaseTransientBottomBar r6 = r6.f55082a
            com.google.android.material.snackbar.BaseTransientBottomBar$g r3 = r6.f55039i
            if (r3 != 0) goto La
            return
        La:
            android.view.ViewParent r3 = r3.getParent()
            com.google.android.material.snackbar.BaseTransientBottomBar$g r4 = r6.f55039i
            if (r3 == 0) goto L15
            r4.setVisibility(r1)
        L15:
            int r3 = r4.getAnimationMode()
            if (r3 != r0) goto L67
            float[] r3 = new float[r2]
            r3 = {x00a8: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofFloat(r3)
            android.animation.TimeInterpolator r4 = r6.f55034d
            r3.setInterpolator(r4)
            com.google.android.material.snackbar.a r4 = new com.google.android.material.snackbar.a
            r4.<init>(r6)
            r3.addUpdateListener(r4)
            float[] r4 = new float[r2]
            r4 = {x00b0: FILL_ARRAY_DATA , data: [1061997773, 1065353216} // fill-array
            android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r4)
            android.animation.TimeInterpolator r5 = r6.f55036f
            r4.setInterpolator(r5)
            com.google.android.material.snackbar.b r5 = new com.google.android.material.snackbar.b
            r5.<init>(r6)
            r4.addUpdateListener(r5)
            android.animation.AnimatorSet r5 = new android.animation.AnimatorSet
            r5.<init>()
            android.animation.Animator[] r2 = new android.animation.Animator[r2]
            r2[r1] = r3
            r2[r0] = r4
            r5.playTogether(r2)
            int r0 = r6.f55031a
            long r0 = (long) r0
            r5.setDuration(r0)
            Df.f r0 = new Df.f
            r0.<init>(r6)
            r5.addListener(r0)
            r5.start()
            return
        L67:
            int r0 = r4.getHeight()
            android.view.ViewGroup$LayoutParams r2 = r4.getLayoutParams()
            boolean r3 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r3 == 0) goto L78
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r2 = r2.bottomMargin
            int r0 = r0 + r2
        L78:
            float r2 = (float) r0
            r4.setTranslationY(r2)
            android.animation.ValueAnimator r2 = new android.animation.ValueAnimator
            r2.<init>()
            int[] r1 = new int[]{r0, r1}
            r2.setIntValues(r1)
            android.animation.TimeInterpolator r1 = r6.f55035e
            r2.setInterpolator(r1)
            int r1 = r6.f55033c
            long r3 = (long) r1
            r2.setDuration(r3)
            Df.b r1 = new Df.b
            r1.<init>(r6)
            r2.addListener(r1)
            com.google.android.material.snackbar.c r1 = new com.google.android.material.snackbar.c
            r1.<init>(r6, r0)
            r2.addUpdateListener(r1)
            r2.start()
            return
    }
}
