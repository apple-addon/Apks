package Df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f2859b;

    public c(com.google.android.material.snackbar.BaseTransientBottomBar r1, int r2) {
            r0 = this;
            r0.f2859b = r1
            r0.f2858a = r2
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            com.google.android.material.snackbar.BaseTransientBottomBar r1 = r0.f2859b
            int r0 = r0.f2858a
            r1.e(r0)
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r8) {
            r7 = this;
            com.google.android.material.snackbar.BaseTransientBottomBar r7 = r7.f2859b
            com.google.android.material.snackbar.SnackbarContentLayout r8 = r7.f55040j
            android.widget.TextView r0 = r8.f55072a
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r1)
            android.widget.TextView r0 = r8.f55072a
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r2 = 0
            android.view.ViewPropertyAnimator r0 = r0.alpha(r2)
            int r7 = r7.f55032b
            long r3 = (long) r7
            android.view.ViewPropertyAnimator r7 = r0.setDuration(r3)
            android.animation.TimeInterpolator r0 = r8.f55074c
            android.view.ViewPropertyAnimator r7 = r7.setInterpolator(r0)
            r5 = 0
            long r5 = (long) r5
            android.view.ViewPropertyAnimator r7 = r7.setStartDelay(r5)
            r7.start()
            android.widget.Button r7 = r8.f55073b
            int r7 = r7.getVisibility()
            if (r7 != 0) goto L52
            android.widget.Button r7 = r8.f55073b
            r7.setAlpha(r1)
            android.widget.Button r7 = r8.f55073b
            android.view.ViewPropertyAnimator r7 = r7.animate()
            android.view.ViewPropertyAnimator r7 = r7.alpha(r2)
            android.view.ViewPropertyAnimator r7 = r7.setDuration(r3)
            android.view.ViewPropertyAnimator r7 = r7.setInterpolator(r0)
            android.view.ViewPropertyAnimator r7 = r7.setStartDelay(r5)
            r7.start()
        L52:
            return
    }
}
