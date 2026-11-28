package p442vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p442vf.p f77727a;

    public n(p442vf.p r1) {
            r0 = this;
            r0.f77727a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(android.animation.Animator r3) {
            r2 = this;
            super.onAnimationRepeat(r3)
            vf.p r2 = r2.f77727a
            int r3 = r2.f77735g
            r0 = 1
            int r3 = r3 + r0
            vf.q r1 = r2.f77734f
            int[] r1 = r1.f77682c
            int r1 = r1.length
            int r3 = r3 % r1
            r2.f77735g = r3
            r2.f77736h = r0
            return
    }
}
