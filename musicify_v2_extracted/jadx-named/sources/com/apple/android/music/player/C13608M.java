package com.apple.android.music.player;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.apple.android.music.player.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13608M extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LyricsBackgroundLayerView f47335a;

    public C13608M(LyricsBackgroundLayerView lyricsBackgroundLayerView) {
        this.f47335a = lyricsBackgroundLayerView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f47335a.f47329h = null;
    }
}
