package p395t5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements android.animation.Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t5.d.a f76067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p395t5.d f76068b;

    public c(p395t5.d r1, t5.d.a r2) {
            r0 = this;
            r0.<init>()
            r0.f76068b = r1
            r0.f76067a = r2
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r1) {
            r0 = this;
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(android.animation.Animator r5) {
            r4 = this;
            t5.d r0 = r4.f76068b
            r1 = 1065353216(0x3f800000, float:1.0)
            t5.d$a r4 = r4.f76067a
            r2 = 1
            r0.a(r1, r4, r2)
            float r3 = r4.f76082e
            r4.f76088k = r3
            float r3 = r4.f76083f
            r4.l = r3
            float r3 = r4.f76084g
            r4.f76089m = r3
            int r3 = r4.f76087j
            int r3 = r3 + r2
            int[] r2 = r4.f76086i
            int r2 = r2.length
            int r3 = r3 % r2
            r4.a(r3)
            boolean r2 = r0.f76077f
            if (r2 == 0) goto L39
            r1 = 0
            r0.f76077f = r1
            r5.cancel()
            r2 = 1332(0x534, double:6.58E-321)
            r5.setDuration(r2)
            r5.start()
            boolean r5 = r4.f76090n
            if (r5 == 0) goto L38
            r4.f76090n = r1
        L38:
            return
        L39:
            float r4 = r0.f76076e
            float r4 = r4 + r1
            r0.f76076e = r4
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            t5.d r0 = r0.f76068b
            r1 = 0
            r0.f76076e = r1
            return
    }
}
