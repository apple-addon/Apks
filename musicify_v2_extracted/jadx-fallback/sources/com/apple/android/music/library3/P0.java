package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P0 implements p308oi.q<V.InterfaceC2530v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.C3643a f44501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F7.C1124c f44502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.A0 f44503c;

    public P0(F7.C1124c r1, I.A0 r2, com.apple.android.music.library2.C3643a r3) {
            r0 = this;
            r0.<init>()
            r0.f44501a = r3
            r0.f44502b = r1
            r0.f44503c = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(V.InterfaceC2530v r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r1 = this;
            V.v r2 = (V.InterfaceC2530v) r2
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
            goto L2a
        L20:
            I.A0 r2 = r1.f44503c
            com.apple.android.music.library2.a r4 = r1.f44501a
            F7.c r1 = r1.f44502b
            r0 = 0
            com.apple.android.music.library3.C3716v0.c(r4, r1, r2, r3, r0)
        L2a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
