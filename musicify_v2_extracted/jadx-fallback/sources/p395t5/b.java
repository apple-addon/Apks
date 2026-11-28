package p395t5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t5.d.a f76065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p395t5.d f76066b;

    public b(p395t5.d r1, t5.d.a r2) {
            r0 = this;
            r0.<init>()
            r0.f76066b = r1
            r0.f76065a = r2
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r3) {
            r2 = this;
            java.lang.Object r3 = r3.getAnimatedValue()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            t5.d r0 = r2.f76066b
            r0.getClass()
            t5.d$a r2 = r2.f76065a
            p395t5.d.d(r3, r2)
            r1 = 0
            r0.a(r3, r2, r1)
            r0.invalidateSelf()
            return
    }
}
