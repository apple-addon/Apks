package Df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f2857a;

    public b(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
            r0 = this;
            r0.f2857a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            com.google.android.material.snackbar.BaseTransientBottomBar r0 = r0.f2857a
            r0.f()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r9) {
            r8 = this;
            com.google.android.material.snackbar.BaseTransientBottomBar r8 = r8.f2857a
            com.google.android.material.snackbar.SnackbarContentLayout r9 = r8.f55040j
            int r0 = r8.f55033c
            int r8 = r8.f55031a
            int r0 = r0 - r8
            android.widget.TextView r1 = r9.f55072a
            r2 = 0
            r1.setAlpha(r2)
            android.widget.TextView r1 = r9.f55072a
            android.view.ViewPropertyAnimator r1 = r1.animate()
            r3 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r1 = r1.alpha(r3)
            long r4 = (long) r8
            android.view.ViewPropertyAnimator r8 = r1.setDuration(r4)
            android.animation.TimeInterpolator r1 = r9.f55074c
            android.view.ViewPropertyAnimator r8 = r8.setInterpolator(r1)
            long r6 = (long) r0
            android.view.ViewPropertyAnimator r8 = r8.setStartDelay(r6)
            r8.start()
            android.widget.Button r8 = r9.f55073b
            int r8 = r8.getVisibility()
            if (r8 != 0) goto L54
            android.widget.Button r8 = r9.f55073b
            r8.setAlpha(r2)
            android.widget.Button r8 = r9.f55073b
            android.view.ViewPropertyAnimator r8 = r8.animate()
            android.view.ViewPropertyAnimator r8 = r8.alpha(r3)
            android.view.ViewPropertyAnimator r8 = r8.setDuration(r4)
            android.view.ViewPropertyAnimator r8 = r8.setInterpolator(r1)
            android.view.ViewPropertyAnimator r8 = r8.setStartDelay(r6)
            r8.start()
        L54:
            return
    }
}
