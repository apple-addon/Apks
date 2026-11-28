package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N1 extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.View f38807b;

    public N1(android.view.View r1, com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2) {
            r0 = this;
            r0.f38806a = r2
            r0.f38807b = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = r1.f38806a
            r0 = 0
            r2.f38918L = r0
            android.view.View r1 = r1.f38807b
            r2 = 4
            r1.setVisibility(r2)
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r2) {
            r1 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = r1.f38806a
            Hh.i r2 = r1.f38922U
            if (r2 == 0) goto L1b
            boolean r2 = r2.e()
            if (r2 != 0) goto L1b
            Hh.i r2 = r1.f38922U
            if (r2 == 0) goto L18
            Eh.b.a(r2)
        L18:
            r2 = 0
            r1.f38922U = r2
        L1b:
            return
    }
}
