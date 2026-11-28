package com.apple.android.music.player.fragment;

import android.view.View;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnAttachStateChangeListenerC13677J implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47731a;

    public ViewOnAttachStateChangeListenerC13677J(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47731a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47731a;
        if (playerLyricsViewFragment.f47822W0 != null) {
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(playerLyricsViewFragment.f47822W0);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
