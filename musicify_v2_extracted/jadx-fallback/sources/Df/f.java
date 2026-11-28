package Df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f2862a;

    public f(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
            r0 = this;
            r0.f2862a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            com.google.android.material.snackbar.BaseTransientBottomBar r0 = r0.f2862a
            r0.f()
            return
    }
}
