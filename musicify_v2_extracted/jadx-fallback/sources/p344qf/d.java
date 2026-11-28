package p344qf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f74322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.d f74323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.e f74324c;

    public d(com.google.android.material.floatingactionbutton.e r1, boolean r2, com.google.android.material.floatingactionbutton.d r3) {
            r0 = this;
            r0.f74324c = r1
            r0.f74322a = r2
            r0.f74323b = r3
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            com.google.android.material.floatingactionbutton.e r2 = r1.f74324c
            r0 = 0
            r2.f54841r = r0
            r0 = 0
            r2.l = r0
            com.google.android.material.floatingactionbutton.d r1 = r1.f74323b
            if (r1 == 0) goto L11
            com.google.android.material.floatingactionbutton.FloatingActionButton$a r1 = r1.f54810a
            r1.b()
        L11:
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r4) {
            r3 = this;
            com.google.android.material.floatingactionbutton.e r0 = r3.f74324c
            r1 = 0
            boolean r3 = r3.f74322a
            com.google.android.material.floatingactionbutton.FloatingActionButton r2 = r0.f54845v
            r2.b(r1, r3)
            r3 = 2
            r0.f54841r = r3
            r0.l = r4
            return
    }
}
