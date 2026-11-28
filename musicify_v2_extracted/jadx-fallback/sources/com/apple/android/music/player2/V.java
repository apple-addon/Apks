package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H.U f47302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f47304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f47306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47308h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f47309j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f47310k;
    public final /* synthetic */ p308oi.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f47311x;

    public V(com.apple.android.music.player2.FullScreenVideoViewModel r1, H.U r2, java.lang.String r3, long r4, java.lang.String r6, long r7, java.lang.String r9, java.lang.String r10, p308oi.a r11, java.lang.String r12, p308oi.a r13, p506z0.InterfaceC7000t0 r14) {
            r0 = this;
            r0.f47301a = r1
            r0.f47302b = r2
            r0.f47303c = r3
            r0.f47304d = r4
            r0.f47305e = r6
            r0.f47306f = r7
            r0.f47307g = r9
            r0.f47308h = r10
            r0.f47309j = r11
            r0.f47310k = r12
            r0.l = r13
            r0.f47311x = r14
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r20 = this;
            r0 = r20
            r6 = r21
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r1 = r22
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r9 = 3
            r1 = r1 & r9
            r2 = 2
            if (r1 != r2) goto L1f
            boolean r1 = r6.j()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            r6.I()
            goto L21b
        L1f:
            r1 = 1562767692(0x5d25f14c, float:7.473389E17)
            r6.P(r1)
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r6.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r11 = r1.f35822g
            r1 = -2027801313(0xffffffff8722351f, float:-1.2203136E-34)
            r6.P(r1)
            com.apple.android.music.player2.FullScreenVideoViewModel r10 = r0.f47301a
            boolean r1 = r10.getDisableScrubbing()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            O0.i$a r13 = O0.i.a.f14365a
            H.U r14 = r0.f47302b
            r15 = 0
            if (r1 != 0) goto L96
            java.lang.String r1 = r0.f47303c
            O0.i r1 = p252m1.D.b(r13, r1)
            H.N0 r2 = H.C1182p0.e(r15, r9)
            H.P0 r3 = H.C1182p0.f(r15, r9)
            O0.i r16 = r14.b(r1, r2, r3)
            r1 = -2027788409(0xffffffff87226787, float:-1.2217949E-34)
            r6.P(r1)
            boolean r1 = r6.C(r10)
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto L68
            if (r2 != r12) goto L70
        L68:
            com.apple.android.music.player2.P r2 = new com.apple.android.music.player2.P
            r2.<init>(r10)
            r6.t(r2)
        L70:
            r17 = r2
            oi.a r17 = (p308oi.a) r17
            r6.J()
            float r1 = com.apple.android.music.player2.H.f47262a
            float r2 = com.apple.android.music.player2.p0.f47449a
            float r1 = com.apple.android.music.player2.p0.f47450b
            r7 = r6
            r5 = 0
            r8 = 56
            long r3 = r0.f47304d
            com.apple.android.music.player2.H$a r4 = com.apple.android.music.player2.H.a(r1, r2, r3, r5, r7, r8)
            r6 = r7
            r7 = 48
            r8 = 48
            r2 = 0
            r5 = 0
            r1 = r16
            r3 = r17
            com.apple.android.music.player2.D0.a(r1, r2, r3, r4, r5, r6, r7, r8)
        L96:
            r6.J()
            boolean r1 = r10.isPauseDisplayed()
            r16 = 1
            if (r1 == 0) goto Laa
            boolean r1 = r10.isPlaybackSuppressed()
            if (r1 != 0) goto Laa
            r17 = r16
            goto Lad
        Laa:
            r1 = 0
            r17 = r1
        Lad:
            java.lang.String r1 = r0.f47305e
            O0.i r1 = p252m1.D.b(r13, r1)
            H.N0 r2 = H.C1182p0.e(r15, r9)
            H.P0 r3 = H.C1182p0.f(r15, r9)
            O0.i r18 = r14.b(r1, r2, r3)
            float r1 = com.apple.android.music.player2.H.f47262a
            float r2 = com.apple.android.music.player2.p0.f47451c
            if (r17 == 0) goto Lc9
            float r1 = com.apple.android.music.player2.p0.f47452d
        Lc7:
            r7 = r6
            goto Lcc
        Lc9:
            float r1 = com.apple.android.music.player2.p0.f47453e
            goto Lc7
        Lcc:
            long r5 = r0.f47306f
            r8 = 48
            long r3 = r0.f47304d
            com.apple.android.music.player2.H$a r3 = com.apple.android.music.player2.H.a(r1, r2, r3, r5, r7, r8)
            r6 = r7
            boolean r1 = r10.isPlaybackSuppressed()
            r5 = r1 ^ 1
            r1 = -2027715057(0xffffffff8723860f, float:-1.2302153E-34)
            r6.P(r1)
            boolean r1 = r6.C(r10)
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto Lef
            if (r2 != r12) goto Lf7
        Lef:
            com.apple.android.music.player2.Q r2 = new com.apple.android.music.player2.Q
            r2.<init>(r10)
            r6.t(r2)
        Lf7:
            r4 = r2
            oi.a r4 = (p308oi.a) r4
            r6.J()
            r7 = 0
            r2 = r17
            r1 = r18
            com.apple.android.music.player2.B.a(r1, r2, r3, r4, r5, r6, r7)
            r1 = -2027693018(0xffffffff8723dc26, float:-1.2327453E-34)
            r6.P(r1)
            boolean r1 = r10.getDisableScrubbing()
            if (r1 != 0) goto L15f
            java.lang.String r1 = r0.f47307g
            O0.i r1 = p252m1.D.b(r13, r1)
            H.N0 r2 = H.C1182p0.e(r15, r9)
            H.P0 r3 = H.C1182p0.f(r15, r9)
            O0.i r16 = r14.b(r1, r2, r3)
            r1 = -2027678741(0xffffffff872413eb, float:-1.2343842E-34)
            r6.P(r1)
            boolean r1 = r6.C(r10)
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto L135
            if (r2 != r12) goto L13d
        L135:
            com.apple.android.music.player2.S r2 = new com.apple.android.music.player2.S
            r2.<init>(r10)
            r6.t(r2)
        L13d:
            r10 = r2
            oi.a r10 = (p308oi.a) r10
            r6.J()
            float r2 = com.apple.android.music.player2.p0.f47449a
            float r1 = com.apple.android.music.player2.p0.f47450b
            r7 = r6
            long r5 = r0.f47306f
            r8 = 48
            long r3 = r0.f47304d
            com.apple.android.music.player2.H$a r4 = com.apple.android.music.player2.H.a(r1, r2, r3, r5, r7, r8)
            r6 = r7
            r7 = 24624(0x6030, float:3.4506E-41)
            r8 = 32
            r2 = 1
            r5 = 1
            r3 = r10
            r1 = r16
            com.apple.android.music.player2.D0.a(r1, r2, r3, r4, r5, r6, r7, r8)
        L15f:
            r6.J()
            java.lang.String r1 = r0.f47308h
            O0.i r10 = p252m1.D.b(r13, r1)
            r12 = r11
            r11 = 0
            r1 = r15
            r15 = 1
            r2 = r13
            r13 = r12
            r3 = r14
            r14 = r12
            r7 = r2
            r8 = r3
            O0.i r2 = S.O0.j(r10, r11, r12, r13, r14, r15)
            z0.t0 r10 = r0.f47311x
            boolean r3 = com.apple.android.music.player2.Y.b(r10)
            if (r3 == 0) goto L183
            H.N0 r3 = H.C1182p0.e(r1, r9)
            goto L18f
        L183:
            H.N0 r3 = H.C1182p0.e(r1, r9)
            H.N0 r4 = H.C1182p0.k(r1, r9)
            H.N0 r3 = r3.b(r4)
        L18f:
            java.lang.Object r4 = r10.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1a0
            H.P0 r4 = H.C1182p0.f(r1, r9)
            goto L1ac
        L1a0:
            H.P0 r4 = H.C1182p0.f(r1, r9)
            H.P0 r5 = H.C1182p0.l(r1, r9)
            H.P0 r4 = r4.b(r5)
        L1ac:
            O0.i r4 = r8.b(r2, r3, r4)
            oi.a r5 = r0.f47309j
            r2 = r1
            r1 = 0
            r11 = r2
            long r2 = r0.f47304d
            com.apple.android.music.player2.J.a(r1, r2, r4, r5, r6)
            java.lang.String r1 = r0.f47310k
            O0.i r1 = p252m1.D.b(r7, r1)
            r13 = 0
            r15 = 4
            r2 = r11
            r11 = r12
            r14 = r11
            r19 = r10
            r10 = r1
            r1 = r2
            r2 = r19
            O0.i r3 = S.O0.j(r10, r11, r12, r13, r14, r15)
            java.lang.Object r4 = r2.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L1e0
            H.N0 r4 = H.C1182p0.e(r1, r9)
            goto L1ec
        L1e0:
            H.N0 r4 = H.C1182p0.e(r1, r9)
            H.N0 r5 = H.C1182p0.k(r1, r9)
            H.N0 r4 = r4.b(r5)
        L1ec:
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L1fd
            H.P0 r1 = H.C1182p0.f(r1, r9)
            goto L209
        L1fd:
            H.P0 r2 = H.C1182p0.f(r1, r9)
            H.P0 r1 = H.C1182p0.l(r1, r9)
            H.P0 r1 = r2.b(r1)
        L209:
            O0.i r3 = r8.b(r3, r4, r1)
            oi.a r4 = r0.l
            r1 = 0
            long r7 = r0.f47304d
            r0 = r1
            r5 = r6
            r1 = r7
            com.apple.android.music.player2.w0.a(r0, r1, r3, r4, r5)
            r6.J()
        L21b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
