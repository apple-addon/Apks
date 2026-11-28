package Ye;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.appbar.CollapsingToolbarLayout f26953a;

    public c(com.google.android.material.appbar.CollapsingToolbarLayout r1) {
            r0 = this;
            r0.<init>()
            r0.f26953a = r1
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r1) {
            r0 = this;
            java.lang.Object r1 = r1.getAnimatedValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            com.google.android.material.appbar.CollapsingToolbarLayout r0 = r0.f26953a
            r0.setScrimAlpha(r1)
            return
    }
}
