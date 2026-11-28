package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3981a0 implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6998s0 f47370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f47371c;

    public C3981a0(com.apple.android.music.player2.FullScreenVideoViewModel r1, p506z0.InterfaceC6998s0 r2, p506z0.InterfaceC7000t0<java.lang.Boolean> r3) {
            r0 = this;
            r0.<init>()
            r0.f47369a = r1
            r0.f47370b = r2
            r0.f47371c = r3
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r4 = this;
            z0.s0 r0 = r4.f47370b
            long r1 = r0.m()
            com.apple.android.music.player2.FullScreenVideoViewModel r3 = r4.f47369a
            r3.notifyPlaybackPosition(r1)
            z0.t0<java.lang.Boolean> r4 = r4.f47371c
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r4.setValue(r1)
            r4 = 1
            r3.setArePlayerControlsVisible(r4)
            J4.x r4 = r3.getMediaBrowser()
            if (r4 == 0) goto L23
            long r0 = r0.m()
            r4.seekTo(r0)
        L23:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
