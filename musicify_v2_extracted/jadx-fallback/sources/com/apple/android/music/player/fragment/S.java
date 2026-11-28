package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements p308oi.l<java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46718a;

    public S(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46718a = r1
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Integer r4) {
            r3 = this;
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L24
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r3 = r3.f46718a
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$w r0 = r3.f46574q0
            int r1 = r4.intValue()
            androidx.databinding.j<com.apple.android.music.player.fragment.PlayerLyricsViewFragment$x> r2 = r3.f46533E0
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$x r2 = r2.f30587a
            int r2 = r2.f46626a
            r0.u1(r1, r2)
            com.apple.android.music.player.i1 r3 = r3.f46570n0
            java.util.List r4 = java.util.Collections.singletonList(r4)
            r0 = 0
            android.util.Pair[] r0 = new android.util.Pair[r0]
            r1 = -1
            java.util.List r4 = (java.util.List) r4
            r3.P(r4, r1, r0)
        L24:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
