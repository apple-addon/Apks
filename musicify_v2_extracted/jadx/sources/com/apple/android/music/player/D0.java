package com.apple.android.music.player;

import J4.C1483x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface D0 extends p182ia.a.InterfaceC0705a, ia.a.c {
    void i(C1483x c1483x);

    @Override // p182ia.a.InterfaceC0705a
    default void onBrowserConnected(C1483x mediaBrowser) {
        kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
        C3890e c3890e = C3890e.f46359a;
        mediaBrowser.m(c3890e);
        mediaBrowser.Y(c3890e);
        C3882a c3882aI = C3890e.I(new C3882a(mediaBrowser.getPlayWhenReady()), mediaBrowser.i0());
        Qj.y0 y0Var = C3890e.f46364f;
        y0Var.getClass();
        y0Var.j(null, c3882aI);
        i(mediaBrowser);
    }
}
