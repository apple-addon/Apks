package p916vf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: vf.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23759n extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23761p f79488a;

    public C23759n(C23761p c23761p) {
        this.f79488a = c23761p;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        C23761p c23761p = this.f79488a;
        c23761p.f79497g = (c23761p.f79497g + 1) % c23761p.f79496f.f79442c.length;
        c23761p.f79498h = true;
    }
}
