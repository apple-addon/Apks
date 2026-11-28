package p424uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f76921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p424uf.d f76922b;

    public e(p424uf.d r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f76922b = r1
            r0.f76921a = r2
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r2) {
            r1 = this;
            java.lang.Object r2 = r2.getAnimatedValue()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            int[] r0 = p424uf.d.f76884l0
            uf.d r0 = r1.f76922b
            float r1 = r1.f76921a
            r0.e(r2, r1)
            return
    }
}
