package com.apple.android.music.player.fragment;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnWindowFocusChangeListenerC13785j0 implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerMainFragment f48066a;

    public ViewTreeObserverOnWindowFocusChangeListenerC13785j0(PlayerMainFragment playerMainFragment) {
        this.f48066a = playerMainFragment;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z10) {
        this.f48066a.f47922d.f73395X.m17254c(!z10);
    }
}
