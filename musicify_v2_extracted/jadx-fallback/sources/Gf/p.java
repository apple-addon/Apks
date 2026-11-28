package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Gf.q f5431a;

    public p(Gf.q r1) {
            r0 = this;
            r0.f5431a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            Gf.q r0 = r0.f5431a
            r0.q()
            android.animation.ValueAnimator r0 = r0.f5444r
            r0.start()
            return
    }
}
