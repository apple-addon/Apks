package p916vf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: vf.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23757l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23758m f79480a;

    public C23757l(C23758m c23758m) {
        this.f79480a = c23758m;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        C23758m c23758m = this.f79480a;
        c23758m.f79485f = (c23758m.f79485f + 1) % c23758m.f79484e.f79442c.length;
        c23758m.f79486g = true;
    }
}
