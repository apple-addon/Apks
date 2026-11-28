package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S0 implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f63730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p242la.C5382v0 f63731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f63732c;

    public S0(p242la.j2 r1, float r2, p242la.C5382v0 r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.f63730a = r2
            r0.f63731b = r3
            r0.f63732c = r4
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2095v r44, p506z0.InterfaceC6988n r45, java.lang.Integer r46) {
            r43 = this;
            r0 = r43
            r4 = r44
            S.v r4 = (S.InterfaceC2095v) r4
            r12 = r45
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            r5 = r46
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.String r6 = "$this$BoxWithConstraints"
            kotlin.jvm.internal.l.g(r4, r6)
            r6 = r5 & 6
            if (r6 != 0) goto L25
            boolean r6 = r12.O(r4)
            if (r6 == 0) goto L23
            r6 = 4
            goto L24
        L23:
            r6 = 2
        L24:
            r5 = r5 | r6
        L25:
            r5 = r5 & 19
            r6 = 18
            if (r5 != r6) goto L37
            boolean r5 = r12.j()
            if (r5 != 0) goto L32
            goto L37
        L32:
            r12.I()
            goto L31f
        L37:
            float r4 = r4.d()
            r15 = 0
            float r11 = (float) r15
            int r5 = O1.f.a(r4, r11)
            if (r5 > 0) goto L45
            goto L31f
        L45:
            r5 = 1056964608(0x3f000000, float:0.5)
            float r14 = r4 * r5
            boolean r18 = Rb.I.e(r12)
            z0.T r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r5 = r12.y(r5)
            android.content.res.Configuration r5 = (android.content.res.Configuration) r5
            int r5 = r5.screenHeightDp
            float r13 = (float) r5
            float r16 = p242la.h2.f64001b
            float r5 = r13 + r16
            r6 = 1077936128(0x40400000, float:3.0)
            float r7 = r14 * r6
            O1.f r8 = new O1.f
            r8.<init>(r7)
            O1.f r7 = new O1.f
            r7.<init>(r5)
            java.lang.Comparable r7 = com.apple.android.music.library3.librarypin.o.k(r8, r7)
            O1.f r7 = (O1.f) r7
            r8 = -253287028(0xfffffffff0e7258c, float:-5.7229143E29)
            r12.P(r8)
            float r8 = r0.f63730a
            if (r18 == 0) goto L80
            float r7 = r7.f14397a
            float r8 = p242la.C5365p0.h(r8, r7, r12)
        L80:
            r20 = r8
            r12.J()
            float r17 = r14 * r20
            float r8 = r17 * r6
            float r6 = r17 + r8
            mh.w r19 = Gj.f.m(r12)
            O0.i$a r7 = O0.i.a.f14365a
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r10 = S.C2062f1.e(r7, r9)
            O0.i r10 = S.C2062f1.i(r10, r6)
            r21 = 1
            O0.e r1 = O0.c.a.f14339a
            m1.a0 r9 = S.C2076l.d(r1, r15)
            long r22 = r12.m()
            int r22 = java.lang.Long.hashCode(r22)
            z0.J0 r3 = r12.q()
            O0.i r10 = O0.h.c(r10, r12)
            o1.g$a r24 = p291o1.InterfaceC5563g.f66765I
            r24.getClass()
            r24 = r13
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r25 = r12.k()
            r26 = 0
            if (r25 == 0) goto L326
            r12.G()
            boolean r25 = r12.g()
            if (r25 == 0) goto Ld3
            r12.H(r13)
        Ld0:
            r45 = r13
            goto Ld7
        Ld3:
            r12.r()
            goto Ld0
        Ld7:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r13, r12)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r9, r12)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r22)
            r46 = r13
            o1.g$a$b r13 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r3, r13)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r3)
            r22 = r13
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r10, r13, r12)
            la.v0 r10 = r0.f63731b
            java.lang.String r2 = r10.f64195d
            if (r2 == 0) goto L105
            boolean r27 = Gj.A.Q(r2)
            if (r27 != 0) goto L105
            goto L107
        L105:
            r2 = r26
        L107:
            r15 = -715404682(0xffffffffd55bca76, float:-1.5103913E13)
            r12.P(r15)
            boolean r15 = r12.O(r2)
            r28 = r4
            java.lang.Object r4 = r12.A()
            r29 = r13
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != 0) goto L11f
            if (r4 != r13) goto L128
        L11f:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            z0.C0 r4 = C4.f.h(r4)
            r12.t(r4)
        L128:
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r12.J()
            Y0.e r15 = V0.N.a(r12)
            r30 = r16
            Y0.e r16 = V0.N.a(r12)
            java.lang.Object r31 = r4.getValue()
            java.lang.Boolean r31 = (java.lang.Boolean) r31
            boolean r31 = r31.booleanValue()
            if (r31 == 0) goto L148
            r31 = 0
        L145:
            r32 = r5
            goto L14b
        L148:
            r31 = 1065353216(0x3f800000, float:1.0)
            goto L145
        L14b:
            I.w r5 = I.D.f6594a
            r33 = r6
            r6 = 400(0x190, float:5.6E-43)
            r34 = r7
            r35 = r8
            r7 = 0
            r8 = 2
            I.R0 r6 = I.C1251m.f(r6, r7, r5, r8)
            r5 = r9
            r9 = 3072(0xc00, float:4.305E-42)
            r7 = r10
            r10 = 20
            r8 = r7
            java.lang.String r7 = "ArtistHeaderTabletPosterAlpha"
            r36 = r5
            r44 = r14
            r5 = r31
            r14 = r8
            r8 = r12
            r12 = 1065353216(0x3f800000, float:1.0)
            z0.D1 r5 = I.C1239g.b(r5, r6, r7, r8, r9, r10)
            r6 = r5
            java.lang.String r5 = r14.f64193b
            r10 = r8
            r8 = 1073741824(0x40000000, float:2.0)
            java.lang.String r9 = r14.f64194c
            r7 = r44
            r12 = r6
            r6 = r28
            Sb.R2 r5 = Sb.V2.b(r5, r6, r7, r8, r9, r10)
            r8 = r10
            java.lang.String r6 = "ArtistHeaderTabletStillReveal"
            z0.D1 r6 = Sb.V2.c(r5, r6, r8)
            r9 = -715280686(0xffffffffd55daed2, float:-1.5233932E13)
            r8.P(r9)
            boolean r9 = r8.O(r12)
            boolean r10 = r8.O(r6)
            r9 = r9 | r10
            java.lang.Object r10 = r8.A()
            if (r9 != 0) goto L1a1
            if (r10 != r13) goto L1aa
        L1a1:
            b0.D r10 = new b0.D
            r9 = 2
            r10.<init>(r12, r9, r6)
            r8.t(r10)
        L1aa:
            r25 = r10
            oi.a r25 = (p308oi.a) r25
            r8.J()
            r6 = -715272317(0xffffffffd55dcf83, float:-1.5242708E13)
            r8.P(r6)
            boolean r6 = r8.O(r2)
            java.lang.Object r9 = r8.A()
            if (r6 != 0) goto L1c3
            if (r9 != r13) goto L1cc
        L1c3:
            Sb.J4 r9 = new Sb.J4
            r6 = 4
            r9.<init>(r4, r6)
            r8.t(r9)
        L1cc:
            r37 = r9
            oi.l r37 = (p308oi.l) r37
            r8.J()
            r10 = r18 ^ 1
            r6 = r13
            r9 = r14
            long r13 = r0.f63732c
            r0 = r9
            r9 = 0
            r38 = r45
            r39 = r46
            r45 = r4
            r42 = r6
            r12 = r8
            r44 = r15
            r8 = r17
            r40 = r22
            r41 = r29
            r4 = r33
            r15 = r35
            r17 = r2
            r29 = r5
            r22 = r11
            r5 = r24
            r2 = 1065353216(0x3f800000, float:1.0)
            r24 = r0
            r11 = r7
            r6 = r13
            r0 = r34
            r13 = 384(0x180, float:5.38E-43)
            r14 = 16
            la.D1 r5 = p242la.C5365p0.j(r5, r6, r8, r9, r10, r11, r12, r13, r14)
            r33 = r6
            r14 = r8
            r7 = r11
            r8 = r12
            O0.i r0 = S.C2062f1.e(r0, r2)
            java.lang.String r6 = "$this$totalHeight"
            kotlin.jvm.internal.l.g(r0, r6)
            O0.i r0 = S.C2062f1.f(r0, r4)
            r4 = -715233534(0xffffffffd55e6702, float:-1.5283375E13)
            r8.P(r4)
            boolean r4 = r8.O(r5)
            java.lang.Object r6 = r8.A()
            if (r4 != 0) goto L22f
            r4 = r42
            if (r6 != r4) goto L23a
            goto L231
        L22f:
            r4 = r42
        L231:
            G7.f r6 = new G7.f
            r9 = 4
            r6.<init>(r5, r9)
            r8.t(r6)
        L23a:
            oi.l r6 = (p308oi.l) r6
            r8.J()
            O0.i r0 = S0.l.c(r0, r6)
            r6 = 0
            m1.a0 r1 = S.C2076l.d(r1, r6)
            long r9 = r8.m()
            int r6 = java.lang.Long.hashCode(r9)
            z0.J0 r9 = r8.q()
            O0.i r0 = O0.h.c(r0, r8)
            z0.c r10 = r8.k()
            if (r10 == 0) goto L322
            r8.G()
            boolean r10 = r8.g()
            if (r10 == 0) goto L26f
            r10 = r38
            r8.H(r10)
        L26c:
            r10 = r39
            goto L273
        L26f:
            r8.r()
            goto L26c
        L273:
            p506z0.H1.c(r1, r10, r8)
            r1 = r36
            p506z0.H1.c(r9, r1, r8)
            r1 = r40
            F9.k.e(r6, r8, r1, r8, r3)
            r1 = r41
            p506z0.H1.c(r0, r1, r8)
            O1.f r0 = new O1.f
            r0.<init>(r15)
            float r1 = r5.f63514b
            float r1 = r1 + r30
            float r1 = r1 - r14
            O1.f r3 = new O1.f
            r3.<init>(r1)
            O1.f r1 = new O1.f
            r13 = r32
            r1.<init>(r13)
            java.lang.Comparable r1 = com.apple.android.music.library3.librarypin.o.k(r3, r1)
            java.lang.Comparable r0 = com.apple.android.music.library3.librarypin.o.k(r0, r1)
            O1.f r1 = new O1.f
            r3 = r22
            r1.<init>(r3)
            int r3 = r0.compareTo(r1)
            if (r3 >= 0) goto L2b1
            r0 = r1
        L2b1:
            O1.f r0 = (O1.f) r0
            int r1 = (r20 > r2 ? 1 : (r20 == r2 ? 0 : -1))
            if (r1 <= 0) goto L2ba
            m1.k$a$a r1 = p252m1.InterfaceC5453k.a.f64979a
            goto L2bc
        L2ba:
            m1.k$a$d r1 = p252m1.InterfaceC5453k.a.f64982d
        L2bc:
            r2 = 1180934235(0x4663a05b, float:14568.089)
            r8.P(r2)
            r2 = r45
            boolean r3 = r8.O(r2)
            java.lang.Object r6 = r8.A()
            if (r3 != 0) goto L2d0
            if (r6 != r4) goto L2da
        L2d0:
            k8.f1 r6 = new k8.f1
            r3 = r21
            r6.<init>(r2, r3)
            r8.t(r6)
        L2da:
            oi.a r6 = (p308oi.a) r6
            r8.J()
            Y0.i r2 = Y0.e.f26541y
            float r9 = r0.f14397a
            r22 = 0
            r0 = r17
            r17 = r6
            r6 = r0
            r0 = r14
            r14 = r7
            r7 = r0
            r0 = r5
            r21 = r8
            r8 = r15
            r10 = r19
            r5 = r24
            r12 = r25
            r11 = r29
            r13 = r37
            r15 = r44
            r19 = r1
            p242la.T0.i(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r5 = r14
            r14 = r7
            r7 = r5
            r5 = r10
            r8 = r21
            float r6 = p242la.C5365p0.i(r7, r14)
            float r0 = r0.f63514b
            r12 = 0
            r11 = r8
            r7 = r28
            r9 = r33
            r8 = r0
            p242la.T0.f(r5, r6, r7, r8, r9, r11, r12)
            r8 = r11
            r8.u()
            r8.u()
        L31f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L322:
            Nj.K.g()
            throw r26
        L326:
            Nj.K.g()
            throw r26
    }
}
