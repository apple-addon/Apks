package p404tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p404tf.f f76263a;

    public e(p404tf.f r1) {
            r0 = this;
            r0.f76263a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            tf.f r1 = r1.f76263a
            V extends android.view.View r2 = r1.f76251b
            r0 = 0
            r2.setTranslationY(r0)
            r1.b(r0)
            return
    }
}
