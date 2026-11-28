package p039bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomappbar.BottomAppBar f36103a;

    public a(com.google.android.material.bottomappbar.BottomAppBar r1) {
            r0 = this;
            r0.f36103a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            com.google.android.material.bottomappbar.BottomAppBar r0 = r0.f36103a
            int r1 = com.google.android.material.bottomappbar.BottomAppBar.f54330W0
            r1 = 0
            r0.f54332B0 = r1
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            int r0 = com.google.android.material.bottomappbar.BottomAppBar.f54330W0
            return
    }
}
