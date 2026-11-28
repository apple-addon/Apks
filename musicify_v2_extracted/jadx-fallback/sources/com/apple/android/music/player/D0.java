package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface D0 extends p182ia.a.InterfaceC0705a, ia.a.c {
    void i(J4.C1483x r1);

    @Override // p182ia.a.InterfaceC0705a
    default void onBrowserConnected(J4.C1483x r4) {
            r3 = this;
            java.lang.String r0 = "mediaBrowser"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.player.e r0 = com.apple.android.music.player.C3890e.f46359a
            r4.m(r0)
            r4.Y(r0)
            com.apple.android.music.player.a r0 = new com.apple.android.music.player.a
            boolean r1 = r4.getPlayWhenReady()
            r0.<init>(r1)
            z3.y r1 = r4.i0()
            com.apple.android.music.player.a r0 = com.apple.android.music.player.C3890e.I(r0, r1)
            Qj.y0 r1 = com.apple.android.music.player.C3890e.f46364f
            r1.getClass()
            r2 = 0
            r1.j(r2, r0)
            r3.i(r4)
            return
    }
}
