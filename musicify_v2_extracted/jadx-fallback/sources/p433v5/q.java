package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F.C1093a f77367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p433v5.p f77368b;

    public q(p433v5.p r1, F.C1093a r2) {
            r0 = this;
            r0.f77368b = r1
            r0.f77367a = r2
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            F.a r0 = r1.f77367a
            r0.remove(r2)
            v5.p r1 = r1.f77368b
            java.util.ArrayList<android.animation.Animator> r1 = r1.f77334L
            r1.remove(r2)
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            v5.p r0 = r0.f77368b
            java.util.ArrayList<android.animation.Animator> r0 = r0.f77334L
            r0.add(r1)
            return
    }
}
