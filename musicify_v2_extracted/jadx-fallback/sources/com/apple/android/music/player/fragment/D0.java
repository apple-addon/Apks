package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.animation.ObjectAnimator f46441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46442b;

    public D0(android.animation.ObjectAnimator r1, com.apple.android.music.player.fragment.PlayerSongViewFragment r2) {
            r0 = this;
            r0.f46441a = r1
            r0.f46442b = r2
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r2, r0)
            android.animation.ObjectAnimator r2 = r1.f46441a
            r2.removeListener(r1)
            java.lang.String r2 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            com.apple.android.music.player.fragment.PlayerSongViewFragment r1 = r1.f46442b
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r1 = r1.Q1()
            r2 = 1
            r1.enablePlayerBackgroundAnimation(r2)
            return
    }
}
