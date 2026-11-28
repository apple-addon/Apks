package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.replayinapp.b f48518a;

    public j(com.apple.android.music.replayinapp.b r1) {
            r0 = this;
            r0.<init>()
            r0.f48518a = r1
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
            com.apple.android.music.replayinapp.b r1 = r1.f48518a
            com.apple.android.music.replayinapp.b$b r1 = (com.apple.android.music.replayinapp.b.C0565b) r1
            java.util.List<com.apple.android.music.mediaapi.models.Error> r1 = r1.f48499a
            r2 = 0
            r4 = 384(0x180, float:5.38E-43)
            p456wa.y0.b(r2, r1, r3, r4)
        L2c:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
