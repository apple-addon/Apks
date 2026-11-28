package p442vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p442vf.g f77694a;

    public f(p442vf.g r1) {
            r0 = this;
            r0.f77694a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            super.onAnimationEnd(r2)
            vf.g r1 = r1.f77694a
            p442vf.g.a(r1)
            java.util.ArrayList r2 = r1.f77700f
            if (r2 == 0) goto L24
            boolean r0 = r1.f77701g
            if (r0 != 0) goto L24
            java.util.Iterator r2 = r2.iterator()
        L14:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L24
            java.lang.Object r0 = r2.next()
            w5.c r0 = (p451w5.c) r0
            r0.a(r1)
            goto L14
        L24:
            return
    }
}
