package com.apple.android.music.player.fragment;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnWindowFocusChangeListenerC13673H implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47721a;

    public ViewTreeObserverOnWindowFocusChangeListenerC13673H(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47721a = playerLyricsViewFragment;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z10) {
        String str = PlayerLyricsViewFragment.f47798o1;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47721a;
        playerLyricsViewFragment.f47814O0 = !z10;
        if (playerLyricsViewFragment.isResumed() && !playerLyricsViewFragment.isHidden() && playerLyricsViewFragment.m17446h1(3) && playerLyricsViewFragment.f47838l1 == null) {
            playerLyricsViewFragment.f47805F0.m11717k(z10);
        }
    }
}
