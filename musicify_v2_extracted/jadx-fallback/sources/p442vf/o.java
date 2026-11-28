package p442vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p442vf.p f77728a;

    public o(p442vf.p r1) {
            r0 = this;
            r0.f77728a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            super.onAnimationEnd(r1)
            vf.p r0 = r0.f77728a
            r0.a()
            vf.b$c r1 = r0.f77738j
            if (r1 == 0) goto L11
            vf.j r0 = r0.f77710a
            r1.a(r0)
        L11:
            return
    }
}
