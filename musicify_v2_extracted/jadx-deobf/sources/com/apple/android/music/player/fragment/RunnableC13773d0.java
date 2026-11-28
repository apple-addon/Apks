package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC13773d0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f48016a;

    public RunnableC13773d0(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f48016a = playerLyricsViewFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f48016a;
        playerLyricsViewFragment.f47818S0 = null;
        playerLyricsViewFragment.m17374m2();
    }
}
