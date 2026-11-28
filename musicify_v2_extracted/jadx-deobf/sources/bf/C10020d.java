package bf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import p834qf.AbstractC22805a;

/* JADX INFO: renamed from: bf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10020d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36673a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36674b;

    public /* synthetic */ C10020d(Object obj, int i10) {
        this.f36673a = i10;
        this.f36674b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f36673a) {
            case 1:
                ((AbstractC22805a) this.f36674b).mo22407c();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f36673a) {
            case 1:
                ((AbstractC22805a) this.f36674b).mo22402b();
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f36673a) {
            case 0:
                BottomAppBar bottomAppBar = (BottomAppBar) this.f36674b;
                bottomAppBar.f55799U0.onAnimationStart(animator);
                View viewM22218D = bottomAppBar.m22218D();
                FloatingActionButton floatingActionButton = viewM22218D instanceof FloatingActionButton ? (FloatingActionButton) viewM22218D : null;
                if (floatingActionButton != null) {
                    floatingActionButton.setTranslationX(bottomAppBar.getFabTranslationX());
                }
                break;
            default:
                ((AbstractC22805a) this.f36674b).onAnimationStart(animator);
                break;
        }
    }
}
