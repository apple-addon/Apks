package Df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f2856b;

    public a(com.google.android.material.snackbar.BaseTransientBottomBar r1, int r2) {
            r0 = this;
            r0.f2856b = r1
            r0.f2855a = r2
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            com.google.android.material.snackbar.BaseTransientBottomBar r1 = r0.f2856b
            int r0 = r0.f2855a
            r1.e(r0)
            return
    }
}
