package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46473a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.N f46474a;

        public a(com.apple.android.music.player.fragment.N r1) {
                r0 = this;
                r0.<init>()
                r0.f46474a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                com.apple.android.music.player.fragment.N r1 = r1.f46474a
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = r1.f46473a
                java.lang.String r0 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
                r1.m2()
                return
        }
    }

    public N(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46473a = r1
            return
    }

    @Override // v5.p.d
    public final void e(p433v5.p r2) {
            r1 = this;
            java.lang.String r2 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r2 = r1.f46473a
            r0 = 0
            r2.f46544P0 = r0
            boolean r0 = r2.f46546R0
            if (r0 == 0) goto L19
            boolean r0 = r2.f46545Q0
            if (r0 != 0) goto L19
            android.os.Handler r2 = r2.f46813V
            com.apple.android.music.player.fragment.N$a r0 = new com.apple.android.music.player.fragment.N$a
            r0.<init>(r1)
            r2.post(r0)
        L19:
            return
    }

    @Override // p433v5.s, v5.p.d
    public final void f(p433v5.p r1) {
            r0 = this;
            java.lang.String r1 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r0.f46473a
            r1 = 1
            r0.f46544P0 = r1
            return
    }
}
