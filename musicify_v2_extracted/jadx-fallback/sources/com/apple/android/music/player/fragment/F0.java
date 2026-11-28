package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F0 extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46447a;

    public F0(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
            r0 = this;
            r0.f46447a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r3) {
            r2 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.player.fragment.PlayerSongViewFragment r2 = r2.f46447a
            com.apple.android.music.player.E0 r3 = r2.f46691c0
            q8.la r0 = r2.f46690b0
            if (r0 == 0) goto L15
            com.apple.android.music.model.BaseContentItem r1 = r2.f46818c
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f72878Y
            r2.F1(r3, r0, r1)
            return
        L15:
            java.lang.String r2 = "songViewBinding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
    }
}
