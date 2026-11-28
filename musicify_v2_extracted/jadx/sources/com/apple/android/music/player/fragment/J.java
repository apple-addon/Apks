package com.apple.android.music.player.fragment;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46460a;

    public J(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46460a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46460a;
        if (playerLyricsViewFragment.f46551W0 != null) {
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(playerLyricsViewFragment.f46551W0);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
