package p017af;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.behavior.HideBottomViewOnScrollBehavior f29073a;

    public a(com.google.android.material.behavior.HideBottomViewOnScrollBehavior r1) {
            r0 = this;
            r0.f29073a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            com.google.android.material.behavior.HideBottomViewOnScrollBehavior r0 = r0.f29073a
            r1 = 0
            r0.f54314j = r1
            return
    }
}
