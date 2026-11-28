package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3552m extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f42613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42614b;

    public C3552m(Nj.C1709l r1) {
            r0 = this;
            r0.f42614b = r1
            r0.<init>()
            r1 = 1
            r0.f42613a = r1
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r2) {
            r1 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = 0
            r1.f42613a = r2
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.removeListener(r1)
            Nj.l r2 = r1.f42614b
            boolean r0 = r2.isActive()
            if (r0 == 0) goto L1e
            boolean r1 = r1.f42613a
            if (r1 == 0) goto L1a
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r2.resumeWith(r1)
            return
        L1a:
            r1 = 0
            r2.q(r1)
        L1e:
            return
    }
}
