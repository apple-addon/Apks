package p258m7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f65113a;

    public b(android.view.View r1) {
            r0 = this;
            r0.f65113a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = 2131362097(0x7f0a0131, float:1.8343965E38)
            r0 = 0
            android.view.View r1 = r1.f65113a
            r1.setTag(r2, r0)
            return
    }
}
