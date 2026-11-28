package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.W.d f47662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zb.g f47663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Zb.g f47664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.D f47665d;

    public P(com.apple.android.music.profiles.W.d r1, Zb.g r2, Zb.g r3, com.apple.android.music.profiles.D r4) {
            r0 = this;
            r0.<init>()
            r0.f47662a = r1
            r0.f47663b = r2
            r0.f47664c = r3
            r0.f47665d = r4
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r4, java.lang.Integer r5, p506z0.InterfaceC6988n r6, java.lang.Integer r7) {
            r3 = this;
            U.d r4 = (U.InterfaceC2404d) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            java.lang.String r0 = "$this$items"
            kotlin.jvm.internal.l.g(r4, r0)
            r4 = r7 & 48
            if (r4 != 0) goto L25
            boolean r4 = r6.e(r5)
            if (r4 == 0) goto L22
            r4 = 32
            goto L24
        L22:
            r4 = 16
        L24:
            r7 = r7 | r4
        L25:
            r4 = r7 & 145(0x91, float:2.03E-43)
            r7 = 144(0x90, float:2.02E-43)
            if (r4 != r7) goto L36
            boolean r4 = r6.j()
            if (r4 != 0) goto L32
            goto L36
        L32:
            r6.I()
            goto La4
        L36:
            com.apple.android.music.profiles.W$d r4 = r3.f47662a
            java.util.List<com.apple.android.music.profiles.o0> r7 = r4.f47683d
            java.lang.Object r5 = r7.get(r5)
            com.apple.android.music.profiles.o0 r5 = (com.apple.android.music.profiles.o0) r5
            r7 = 257671858(0xf5bc2b2, float:1.08350306E-29)
            r6.P(r7)
            java.lang.String r7 = r5.f47810a
            java.lang.String r0 = "playlists"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r0)
            if (r7 == 0) goto L58
            r7 = 2132019212(0x7f14080c, float:1.9676753E38)
            java.lang.String r7 = O1.q.s(r6, r7)
            goto L5a
        L58:
            java.lang.String r7 = r5.f47811b
        L5a:
            r6.J()
            r0 = 257677680(0xf5bd970, float:1.08394106E-29)
            r6.P(r0)
            boolean r0 = r5.f47822n
            boolean r1 = r6.c(r0)
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto L73
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L7a
        L73:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            r6.t(r2)
        L7a:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            r6.J()
            if (r0 == 0) goto L88
            Zb.g r0 = r3.f47663b
            goto L8a
        L88:
            Zb.g r0 = r3.f47664c
        L8a:
            z0.E1 r1 = Rb.n.f17013h
            z0.P0 r0 = r1.b(r0)
            com.apple.android.music.profiles.O r1 = new com.apple.android.music.profiles.O
            com.apple.android.music.profiles.D r3 = r3.f47665d
            r1.<init>(r5, r7, r3, r4)
            r3 = 1927287377(0x72e01251, float:8.8763885E30)
            r4 = 1
            H0.h r3 = H0.i.c(r3, r4, r1, r6)
            r4 = 56
            p506z0.F.a(r0, r3, r6, r4)
        La4:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
