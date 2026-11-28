package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ua.L f22350a;

    public M(Ua.L r1) {
            r0 = this;
            r0.f22350a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r2, r0)
            Ua.L r1 = r1.f22350a
            r2 = 0
            r1.f22346k = r2
            android.graphics.Bitmap r0 = r1.l
            if (r0 == 0) goto L11
            r0.recycle()
        L11:
            r1.l = r2
            return
    }
}
