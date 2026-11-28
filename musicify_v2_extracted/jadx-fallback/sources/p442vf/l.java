package p442vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p442vf.m f77719a;

    public l(p442vf.m r1) {
            r0 = this;
            r0.f77719a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(android.animation.Animator r3) {
            r2 = this;
            super.onAnimationRepeat(r3)
            vf.m r2 = r2.f77719a
            int r3 = r2.f77724f
            r0 = 1
            int r3 = r3 + r0
            vf.q r1 = r2.f77723e
            int[] r1 = r1.f77682c
            int r1 = r1.length
            int r3 = r3 % r1
            r2.f77724f = r3
            r2.f77725g = r0
            return
    }
}
