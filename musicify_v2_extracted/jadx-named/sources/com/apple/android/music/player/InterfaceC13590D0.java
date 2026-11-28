package com.apple.android.music.player;

import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p355Qj.C4901y0;
import p692ia.C19132a;

/* JADX INFO: renamed from: com.apple.android.music.player.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC13590D0 extends C19132a.a, C19132a.c {
    /* JADX INFO: renamed from: i */
    void mo16023i(C2806x c2806x);

    @Override // p692ia.C19132a.a
    default void onBrowserConnected(C2806x mediaBrowser) {
        C19981l.m26525g(mediaBrowser, "mediaBrowser");
        C13653e c13653e = C13653e.f47630a;
        mediaBrowser.mo4120m(c13653e);
        mediaBrowser.mo4094Y(c13653e);
        C13641a c13641aM17286I = C13653e.m17286I(new C13641a(mediaBrowser.getPlayWhenReady()), mediaBrowser.mo4113i0());
        C4901y0 c4901y0 = C13653e.f47635f;
        c4901y0.getClass();
        c4901y0.m7131j(null, c13641aM17286I);
        mo16023i(mediaBrowser);
    }
}
