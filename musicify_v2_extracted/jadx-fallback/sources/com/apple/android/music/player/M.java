package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.LyricsBackgroundLayerView f46068a;

    public M(com.apple.android.music.player.LyricsBackgroundLayerView r1) {
            r0 = this;
            r0.f46068a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            com.apple.android.music.player.LyricsBackgroundLayerView r0 = r0.f46068a
            r1 = 0
            r0.f46063h = r1
            return
    }
}
