package p442vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p442vf.g f77693a;

    public e(p442vf.g r1) {
            r0 = this;
            r0.f77693a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r2) {
            r1 = this;
            super.onAnimationStart(r2)
            vf.g r1 = r1.f77693a
            java.util.ArrayList r2 = r1.f77700f
            if (r2 == 0) goto L21
            boolean r0 = r1.f77701g
            if (r0 != 0) goto L21
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r2.next()
            w5.c r0 = (p451w5.c) r0
            r0.b(r1)
            goto L11
        L21:
            return
    }
}
