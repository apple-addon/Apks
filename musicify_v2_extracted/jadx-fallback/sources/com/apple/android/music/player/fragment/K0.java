package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K0 extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46464a;

    public K0(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46464a = r1
            return
    }

    @Override // v5.p.d
    public final void e(p433v5.p r3) {
            r2 = this;
            java.lang.String r0 = "transition"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            r3.y(r2)
            com.apple.android.music.player.fragment.PlayerSongViewFragment r2 = r2.f46464a
            r3 = 0
            r2.f46696h0 = r3
            boolean r3 = r2.f46698j0
            if (r3 == 0) goto L22
            boolean r3 = r2.f46697i0
            if (r3 != 0) goto L22
            android.os.Handler r3 = r2.f46813V
            com.apple.android.music.collection.mediaapi.fragment.f r0 = new com.apple.android.music.collection.mediaapi.fragment.f
            r1 = 1
            r0.<init>(r2, r1)
            r3.post(r0)
        L22:
            return
    }

    @Override // p433v5.s, v5.p.d
    public final void f(p433v5.p r2) {
            r1 = this;
            java.lang.String r0 = "transition"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            com.apple.android.music.player.fragment.PlayerSongViewFragment r1 = r1.f46464a
            r2 = 1
            r1.f46696h0 = r2
            return
    }
}
