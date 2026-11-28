package p081Df;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.view.ViewPropertyAnimator;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* JADX INFO: renamed from: Df.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0851b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseTransientBottomBar f2859a;

    public C0851b(BaseTransientBottomBar baseTransientBottomBar) {
        this.f2859a = baseTransientBottomBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f2859a.m22485f();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        BaseTransientBottomBar baseTransientBottomBar = this.f2859a;
        SnackbarContentLayout snackbarContentLayout = baseTransientBottomBar.f56505j;
        int i10 = baseTransientBottomBar.f56498c;
        int i11 = baseTransientBottomBar.f56496a;
        int i12 = i10 - i11;
        snackbarContentLayout.f56540a.setAlpha(0.0f);
        long j10 = i11;
        ViewPropertyAnimator duration = snackbarContentLayout.f56540a.animate().alpha(1.0f).setDuration(j10);
        TimeInterpolator timeInterpolator = snackbarContentLayout.f56542c;
        long j11 = i12;
        duration.setInterpolator(timeInterpolator).setStartDelay(j11).start();
        if (snackbarContentLayout.f56541b.getVisibility() == 0) {
            snackbarContentLayout.f56541b.setAlpha(0.0f);
            snackbarContentLayout.f56541b.animate().alpha(1.0f).setDuration(j10).setInterpolator(timeInterpolator).setStartDelay(j11).start();
        }
    }
}
