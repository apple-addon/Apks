package p442vf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f77728a;

    public o(p pVar) {
        this.f77728a = pVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        p pVar = this.f77728a;
        pVar.a();
        b.c cVar = pVar.f77738j;
        if (cVar != null) {
            cVar.a(pVar.f77710a);
        }
    }
}
