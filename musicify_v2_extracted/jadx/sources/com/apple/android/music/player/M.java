package com.apple.android.music.player;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LyricsBackgroundLayerView f46068a;

    public M(LyricsBackgroundLayerView lyricsBackgroundLayerView) {
        this.f46068a = lyricsBackgroundLayerView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f46068a.f46063h = null;
    }
}
