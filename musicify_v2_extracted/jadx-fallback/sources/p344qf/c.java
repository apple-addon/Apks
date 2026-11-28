package p344qf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f74318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f74319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.d f74320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.floatingactionbutton.e f74321d;

    public c(com.google.android.material.floatingactionbutton.e r1, boolean r2, com.google.android.material.floatingactionbutton.d r3) {
            r0 = this;
            r0.f74321d = r1
            r0.f74319b = r2
            r0.f74320c = r3
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r1) {
            r0 = this;
            r1 = 1
            r0.f74318a = r1
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r3) {
            r2 = this;
            com.google.android.material.floatingactionbutton.e r3 = r2.f74321d
            r0 = 0
            r3.f54841r = r0
            r0 = 0
            r3.l = r0
            boolean r0 = r2.f74318a
            if (r0 != 0) goto L24
            boolean r0 = r2.f74319b
            if (r0 == 0) goto L13
            r1 = 8
            goto L14
        L13:
            r1 = 4
        L14:
            com.google.android.material.floatingactionbutton.FloatingActionButton r3 = r3.f54845v
            r3.b(r1, r0)
            com.google.android.material.floatingactionbutton.d r2 = r2.f74320c
            if (r2 == 0) goto L24
            com.google.android.material.floatingactionbutton.FloatingActionButton$a r3 = r2.f54810a
            com.google.android.material.floatingactionbutton.FloatingActionButton r2 = r2.f54811b
            r3.a(r2)
        L24:
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r5) {
            r4 = this;
            com.google.android.material.floatingactionbutton.e r0 = r4.f74321d
            com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r0.f54845v
            r2 = 0
            boolean r3 = r4.f74319b
            r1.b(r2, r3)
            r1 = 1
            r0.f54841r = r1
            r0.l = r5
            r4.f74318a = r2
            return
    }
}
