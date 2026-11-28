package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.o0 f47658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.D f47660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles.W.d f47661d;

    public O(com.apple.android.music.profiles.o0 r1, java.lang.String r2, com.apple.android.music.profiles.D r3, com.apple.android.music.profiles.W.d r4) {
            r0 = this;
            r0.<init>()
            r0.f47658a = r1
            r0.f47659b = r2
            r0.f47660c = r3
            r0.f47661d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r20 = this;
            r0 = r20
            r15 = r21
            z0.n r15 = (p506z0.InterfaceC6988n) r15
            r1 = r22
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r15.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r15.I()
            goto Lbc
        L1f:
            com.apple.android.music.profiles.o0 r1 = r0.f47658a
            r2 = 1494421757(0x591310fd, float:2.5872188E15)
            r15.P(r2)
            com.apple.android.music.profiles.D r2 = r0.f47660c
            boolean r3 = r15.O(r2)
            com.apple.android.music.profiles.W$d r4 = r0.f47661d
            boolean r5 = r15.C(r4)
            r3 = r3 | r5
            boolean r5 = r15.C(r1)
            r3 = r3 | r5
            java.lang.Object r5 = r15.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L43
            if (r5 != r6) goto L4b
        L43:
            com.apple.android.music.profiles.L r5 = new com.apple.android.music.profiles.L
            r5.<init>(r2, r4, r1)
            r15.t(r5)
        L4b:
            r11 = r5
            oi.a r11 = (p308oi.a) r11
            r15.J()
            r3 = 1494426189(0x5913224d, float:2.5884085E15)
            r15.P(r3)
            boolean r3 = r15.O(r2)
            java.lang.Object r4 = r15.A()
            if (r3 != 0) goto L63
            if (r4 != r6) goto L6b
        L63:
            com.apple.android.music.profiles.M r4 = new com.apple.android.music.profiles.M
            r4.<init>(r2)
            r15.t(r4)
        L6b:
            r12 = r4
            oi.q r12 = (p308oi.q) r12
            r15.J()
            r3 = 1494432217(0x591339d9, float:2.5900266E15)
            r15.P(r3)
            boolean r3 = r15.O(r2)
            java.lang.Object r4 = r15.A()
            if (r3 != 0) goto L83
            if (r4 != r6) goto L8b
        L83:
            com.apple.android.music.profiles.N r4 = new com.apple.android.music.profiles.N
            r4.<init>(r2)
            r15.t(r4)
        L8b:
            r13 = r4
            oi.p r13 = (p308oi.p) r13
            r15.J()
            r17 = 0
            r18 = 2317(0x90d, float:3.247E-42)
            r2 = 0
            java.lang.String r0 = r0.f47659b
            r3 = r0
            r0 = r2
            r4 = r3
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r1.f47812c
            r5 = r4
            W8.c r4 = r1.f47813d
            r6 = r5
            int r5 = r1.f47814e
            r7 = r6
            boolean r6 = r1.f47820k
            r8 = r7
            r7 = 0
            r9 = r8
            boolean r8 = r1.f47821m
            r10 = r9
            java.lang.String r9 = r1.f47810a
            r14 = r10
            r10 = 0
            boolean r1 = r1.l
            r16 = 0
            r19 = r14
            r14 = r1
            r1 = r19
            Sb.I4.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
        Lbc:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
