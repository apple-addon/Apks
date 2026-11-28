package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Gf.g f5411a;

    public f(Gf.g r1) {
            r0 = this;
            r0.f5411a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            Gf.g r0 = r0.f5411a
            com.google.android.material.textfield.a r0 = r0.f5446b
            r1 = 0
            r0.h(r1)
            return
    }
}
