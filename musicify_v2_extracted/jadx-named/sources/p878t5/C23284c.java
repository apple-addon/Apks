package p878t5;

import android.animation.Animator;

/* JADX INFO: renamed from: t5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23284c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23285d.a f77811a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23285d f77812b;

    public C23284c(C23285d c23285d, C23285d.a aVar) {
        this.f77812b = c23285d;
        this.f77811a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        C23285d c23285d = this.f77812b;
        C23285d.a aVar = this.f77811a;
        c23285d.m29597a(1.0f, aVar, true);
        aVar.f77832k = aVar.f77826e;
        aVar.f77833l = aVar.f77827f;
        aVar.f77834m = aVar.f77828g;
        aVar.m29600a((aVar.f77831j + 1) % aVar.f77830i.length);
        if (!c23285d.f77821f) {
            c23285d.f77820e += 1.0f;
            return;
        }
        c23285d.f77821f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (aVar.f77835n) {
            aVar.f77835n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f77812b.f77820e = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
