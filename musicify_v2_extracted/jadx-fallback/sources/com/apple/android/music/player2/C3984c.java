package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3984c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47376a;

    public C3984c(com.apple.android.music.player2.FullScreenVideoActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f47376a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r3 = this;
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r5 = r5 & 3
            r0 = 2
            if (r5 != r0) goto L18
            boolean r5 = r4.j()
            if (r5 != 0) goto L14
            goto L18
        L14:
            r4.I()
            goto L63
        L18:
            r5 = -838425546(0xffffffffce06a436, float:-5.647272E8)
            r4.P(r5)
            com.apple.android.music.player2.FullScreenVideoActivity r3 = r3.f47376a
            boolean r5 = r4.C(r3)
            java.lang.Object r0 = r4.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != 0) goto L2e
            if (r0 != r1) goto L37
        L2e:
            Ba.J r0 = new Ba.J
            r5 = 5
            r0.<init>(r3, r5)
            r4.t(r0)
        L37:
            oi.a r0 = (p308oi.a) r0
            r4.J()
            r5 = -838405404(0xffffffffce06f2e4, float:-5.6601626E8)
            r4.P(r5)
            boolean r5 = r4.C(r3)
            java.lang.Object r2 = r4.A()
            if (r5 != 0) goto L4e
            if (r2 != r1) goto L57
        L4e:
            Ba.K r2 = new Ba.K
            r5 = 3
            r2.<init>(r3, r5)
            r4.t(r2)
        L57:
            oi.a r2 = (p308oi.a) r2
            r4.J()
            r3 = 0
            com.apple.android.music.player2.Y.a(r0, r2, r4, r3)
            com.apple.android.music.player2.C4004v.b(r4, r3)
        L63:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
