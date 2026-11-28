package com.apple.android.music.player.fragment;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnWindowFocusChangeListenerC3913j0 implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerMainFragment f46794a;

    public ViewTreeObserverOnWindowFocusChangeListenerC3913j0(PlayerMainFragment playerMainFragment) {
        this.f46794a = playerMainFragment;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z10) {
        this.f46794a.f46651d.f71687X.c(!z10);
    }
}
