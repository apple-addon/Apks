package com.apple.android.music.player.fragment;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46450a;

    public H(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46450a = playerLyricsViewFragment;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z10) {
        String str = PlayerLyricsViewFragment.f46527o1;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46450a;
        playerLyricsViewFragment.f46543O0 = !z10;
        if (playerLyricsViewFragment.isResumed() && !playerLyricsViewFragment.isHidden() && playerLyricsViewFragment.h1(3) && playerLyricsViewFragment.f46567l1 == null) {
            playerLyricsViewFragment.f46534F0.k(z10);
        }
    }
}
