package p442vf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f77727a;

    public n(p pVar) {
        this.f77727a = pVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        p pVar = this.f77727a;
        pVar.f77735g = (pVar.f77735g + 1) % pVar.f77734f.f77682c.length;
        pVar.f77736h = true;
    }
}
