package p916vf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: vf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23760o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23761p f79489a;

    public C23760o(C23761p c23761p) {
        this.f79489a = c23761p;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        C23761p c23761p = this.f79489a;
        c23761p.mo30107a();
        AbstractC23747b.c cVar = c23761p.f79500j;
        if (cVar != null) {
            cVar.mo15404a(c23761p.f79471a);
        }
    }
}
