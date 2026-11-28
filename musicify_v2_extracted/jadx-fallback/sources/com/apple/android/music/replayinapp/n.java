package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.replayinapp.r f48531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p456wa.B0 f48532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p456wa.B0, kotlin.Unit> f48533c;

    public n(com.apple.android.music.replayinapp.r r1, p456wa.B0 r2, p308oi.l<? super p456wa.B0, kotlin.Unit> r3) {
            r0 = this;
            r0.<init>()
            r0.f48531a = r1
            r0.f48532b = r2
            r0.f48533c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(U.InterfaceC2404d r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r1 = this;
            U.d r2 = (U.InterfaceC2404d) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L20
            boolean r2 = r3.j()
            if (r2 != 0) goto L1c
            goto L20
        L1c:
            r3.I()
            goto L2c
        L20:
            com.apple.android.music.replayinapp.r r2 = r1.f48531a
            com.apple.android.music.replayinapp.r$c r2 = (com.apple.android.music.replayinapp.r.c) r2
            r4 = 0
            wa.B0 r0 = r1.f48532b
            oi.l<wa.B0, kotlin.Unit> r1 = r1.f48533c
            com.apple.android.music.replayinapp.p.a(r2, r0, r1, r3, r4)
        L2c:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
