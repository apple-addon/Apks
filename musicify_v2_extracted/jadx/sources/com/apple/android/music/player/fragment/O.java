package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46524a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerLyricsViewFragment playerLyricsViewFragment = O.this.f46524a;
            String str = PlayerLyricsViewFragment.f46527o1;
            playerLyricsViewFragment.m2();
        }
    }

    public O(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46524a = playerLyricsViewFragment;
    }

    @Override // v5.p.d
    public final void e(p433v5.p pVar) {
        String str = PlayerLyricsViewFragment.f46527o1;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46524a;
        playerLyricsViewFragment.f46545Q0 = false;
        if (!playerLyricsViewFragment.f46546R0 || playerLyricsViewFragment.f46544P0) {
            return;
        }
        playerLyricsViewFragment.f46813V.post(new a());
    }

    @Override // p433v5.s, v5.p.d
    public final void f(p433v5.p pVar) {
        String str = PlayerLyricsViewFragment.f46527o1;
        this.f46524a.f46545Q0 = true;
    }
}
