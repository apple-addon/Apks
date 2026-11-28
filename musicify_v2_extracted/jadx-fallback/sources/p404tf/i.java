package p404tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f76273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p404tf.j f76275c;

    public i(p404tf.j r1, boolean r2, int r3) {
            r0 = this;
            r0.f76275c = r1
            r0.f76273a = r2
            r0.f76274b = r3
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r3) {
            r2 = this;
            tf.j r3 = r2.f76275c
            V extends android.view.View r0 = r3.f76251b
            r1 = 0
            r0.setTranslationX(r1)
            boolean r0 = r2.f76273a
            int r2 = r2.f76274b
            r3.c(r1, r2, r0)
            return
    }
}
