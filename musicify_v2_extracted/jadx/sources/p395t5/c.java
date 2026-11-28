package p395t5;

import android.animation.Animator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f76067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f76068b;

    public c(d dVar, d.a aVar) {
        this.f76068b = dVar;
        this.f76067a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        d dVar = this.f76068b;
        d.a aVar = this.f76067a;
        dVar.a(1.0f, aVar, true);
        aVar.f76088k = aVar.f76082e;
        aVar.l = aVar.f76083f;
        aVar.f76089m = aVar.f76084g;
        aVar.a((aVar.f76087j + 1) % aVar.f76086i.length);
        if (!dVar.f76077f) {
            dVar.f76076e += 1.0f;
            return;
        }
        dVar.f76077f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (aVar.f76090n) {
            aVar.f76090n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f76068b.f76076e = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
