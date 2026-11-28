package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46473a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerLyricsViewFragment playerLyricsViewFragment = N.this.f46473a;
            String str = PlayerLyricsViewFragment.f46527o1;
            playerLyricsViewFragment.m2();
        }
    }

    public N(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46473a = playerLyricsViewFragment;
    }

    @Override // v5.p.d
    public final void e(p433v5.p pVar) {
        String str = PlayerLyricsViewFragment.f46527o1;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46473a;
        playerLyricsViewFragment.f46544P0 = false;
        if (!playerLyricsViewFragment.f46546R0 || playerLyricsViewFragment.f46545Q0) {
            return;
        }
        playerLyricsViewFragment.f46813V.post(new a());
    }

    @Override // p433v5.s, v5.p.d
    public final void f(p433v5.p pVar) {
        String str = PlayerLyricsViewFragment.f46527o1;
        this.f46473a.f46544P0 = true;
    }
}
