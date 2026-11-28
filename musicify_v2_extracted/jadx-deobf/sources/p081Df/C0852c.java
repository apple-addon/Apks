package p081Df;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: renamed from: Df.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0852c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2860a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseTransientBottomBar f2861b;

    public C0852c(BaseTransientBottomBar baseTransientBottomBar, int i10) {
        this.f2861b = baseTransientBottomBar;
        this.f2860a = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f2861b.m22484e(this.f2860a);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        BaseTransientBottomBar baseTransientBottomBar = this.f2861b;
        SnackbarContentLayout snackbarContentLayout = baseTransientBottomBar.f56505j;
        snackbarContentLayout.f56540a.setAlpha(1.0f);
        ViewPropertyAnimator viewPropertyAnimatorAlpha = snackbarContentLayout.f56540a.animate().alpha(0.0f);
        long j10 = baseTransientBottomBar.f56497b;
        ViewPropertyAnimator duration = viewPropertyAnimatorAlpha.setDuration(j10);
        TimeInterpolator timeInterpolator = snackbarContentLayout.f56542c;
        long j11 = 0;
        duration.setInterpolator(timeInterpolator).setStartDelay(j11).start();
        if (snackbarContentLayout.f56541b.getVisibility() == 0) {
            snackbarContentLayout.f56541b.setAlpha(1.0f);
            snackbarContentLayout.f56541b.animate().alpha(0.0f).setDuration(j10).setInterpolator(timeInterpolator).setStartDelay(j11).start();
        }
    }
}
