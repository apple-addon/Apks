package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3901d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46744a;

    public RunnableC3901d0(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46744a = playerLyricsViewFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46744a;
        playerLyricsViewFragment.f46547S0 = null;
        playerLyricsViewFragment.m2();
    }
}
