package Df;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f2859b;

    public c(BaseTransientBottomBar baseTransientBottomBar, int i10) {
        this.f2859b = baseTransientBottomBar;
        this.f2858a = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f2859b.e(this.f2858a);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        BaseTransientBottomBar baseTransientBottomBar = this.f2859b;
        SnackbarContentLayout snackbarContentLayout = baseTransientBottomBar.f55040j;
        snackbarContentLayout.f55072a.setAlpha(1.0f);
        ViewPropertyAnimator viewPropertyAnimatorAlpha = snackbarContentLayout.f55072a.animate().alpha(0.0f);
        long j10 = baseTransientBottomBar.f55032b;
        ViewPropertyAnimator duration = viewPropertyAnimatorAlpha.setDuration(j10);
        TimeInterpolator timeInterpolator = snackbarContentLayout.f55074c;
        long j11 = 0;
        duration.setInterpolator(timeInterpolator).setStartDelay(j11).start();
        if (snackbarContentLayout.f55073b.getVisibility() == 0) {
            snackbarContentLayout.f55073b.setAlpha(1.0f);
            snackbarContentLayout.f55073b.animate().alpha(0.0f).setDuration(j10).setInterpolator(timeInterpolator).setStartDelay(j11).start();
        }
    }
}
