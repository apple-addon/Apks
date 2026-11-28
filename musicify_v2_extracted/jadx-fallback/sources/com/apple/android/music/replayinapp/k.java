package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.replayinapp.b f48519a;

    public k(com.apple.android.music.replayinapp.b r1) {
            r0 = this;
            r0.<init>()
            r0.f48519a = r1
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
            goto L2b
        L20:
            com.apple.android.music.replayinapp.b r1 = r1.f48519a
            com.apple.android.music.replayinapp.b$a r1 = (com.apple.android.music.replayinapp.b.a) r1
            java.lang.String r1 = r1.f48498a
            r2 = 0
            r4 = 0
            p456wa.y0.a(r4, r2, r1, r3)
        L2b:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
