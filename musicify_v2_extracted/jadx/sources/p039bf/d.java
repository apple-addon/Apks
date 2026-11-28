package p039bf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import p344qf.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36113b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f36112a = i10;
        this.f36113b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f36112a) {
            case 1:
                ((a) this.f36113b).c();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f36112a) {
            case 1:
                ((a) this.f36113b).b();
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f36112a) {
            case 0:
                BottomAppBar bottomAppBar = (BottomAppBar) this.f36113b;
                bottomAppBar.f54351U0.onAnimationStart(animator);
                View viewD = bottomAppBar.D();
                FloatingActionButton floatingActionButton = viewD instanceof FloatingActionButton ? (FloatingActionButton) viewD : null;
                if (floatingActionButton != null) {
                    floatingActionButton.setTranslationX(bottomAppBar.getFabTranslationX());
                }
                break;
            default:
                ((a) this.f36113b).onAnimationStart(animator);
                break;
        }
    }
}
