package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnWindowFocusChangeListenerC3913j0 implements android.view.ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46794a;

    public ViewTreeObserverOnWindowFocusChangeListenerC3913j0(com.apple.android.music.player.fragment.PlayerMainFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46794a = r1
            return
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean r1) {
            r0 = this;
            com.apple.android.music.player.fragment.PlayerMainFragment r0 = r0.f46794a
            q8.Z4 r0 = r0.f46651d
            com.apple.android.music.player.LyricsBackgroundLayerView r0 = r0.f71687X
            r1 = r1 ^ 1
            r0.c(r1)
            return
    }
}
