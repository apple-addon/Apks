package p057cb;

/* JADX INFO: renamed from: cb.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3197y {
    public static final void a(java.lang.String r27, java.lang.String r28, java.lang.Comparable r29, p308oi.l r30, p308oi.l r31, p308oi.a r32, p308oi.p r33, O0.i r34, p506z0.InterfaceC6988n r35, int r36) {
            r0 = r27
            r9 = r28
            r10 = r29
            r11 = r30
            r12 = r31
            r13 = r32
            r14 = r33
            r15 = r34
            r1 = r36
            java.lang.String r2 = "name"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "handle"
            kotlin.jvm.internal.l.g(r9, r2)
            java.lang.String r2 = "onNameChange"
            kotlin.jvm.internal.l.g(r11, r2)
            java.lang.String r2 = "onHandleChange"
            kotlin.jvm.internal.l.g(r12, r2)
            java.lang.String r2 = "onPhotoClick"
            kotlin.jvm.internal.l.g(r13, r2)
            java.lang.String r2 = "onValidityChanged"
            kotlin.jvm.internal.l.g(r14, r2)
            r2 = -867895002(0xffffffffcc44f926, float:-5.163535E7)
            r3 = r35
            z0.q r6 = r3.i(r2)
            boolean r2 = r6.O(r0)
            r4 = 4
            if (r2 == 0) goto L42
            r2 = r4
            goto L43
        L42:
            r2 = 2
        L43:
            r2 = r2 | r1
            boolean r5 = r6.O(r9)
            if (r5 == 0) goto L4d
            r5 = 32
            goto L4f
        L4d:
            r5 = 16
        L4f:
            r2 = r2 | r5
            boolean r5 = r6.C(r10)
            if (r5 == 0) goto L59
            r5 = 256(0x100, float:3.59E-43)
            goto L5b
        L59:
            r5 = 128(0x80, float:1.8E-43)
        L5b:
            r2 = r2 | r5
            r5 = r1 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L6c
            boolean r5 = r6.C(r11)
            if (r5 == 0) goto L69
            r5 = 2048(0x800, float:2.87E-42)
            goto L6b
        L69:
            r5 = 1024(0x400, float:1.435E-42)
        L6b:
            r2 = r2 | r5
        L6c:
            r5 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L7c
            boolean r5 = r6.C(r12)
            if (r5 == 0) goto L79
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L7b
        L79:
            r5 = 8192(0x2000, float:1.148E-41)
        L7b:
            r2 = r2 | r5
        L7c:
            r5 = 196608(0x30000, float:2.75506E-40)
            r5 = r5 & r1
            if (r5 != 0) goto L8d
            boolean r5 = r6.C(r13)
            if (r5 == 0) goto L8a
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L8c
        L8a:
            r5 = 65536(0x10000, float:9.1835E-41)
        L8c:
            r2 = r2 | r5
        L8d:
            r5 = 1572864(0x180000, float:2.204052E-39)
            r5 = r5 & r1
            r8 = 1048576(0x100000, float:1.469368E-39)
            if (r5 != 0) goto L9f
            boolean r5 = r6.C(r14)
            if (r5 == 0) goto L9c
            r5 = r8
            goto L9e
        L9c:
            r5 = 524288(0x80000, float:7.34684E-40)
        L9e:
            r2 = r2 | r5
        L9f:
            r5 = 12582912(0xc00000, float:1.7632415E-38)
            r5 = r5 & r1
            if (r5 != 0) goto Lb0
            boolean r5 = r6.O(r15)
            if (r5 == 0) goto Lad
            r5 = 8388608(0x800000, float:1.1754944E-38)
            goto Laf
        Lad:
            r5 = 4194304(0x400000, float:5.877472E-39)
        Laf:
            r2 = r2 | r5
        Lb0:
            r5 = 4793491(0x492493, float:6.717112E-39)
            r5 = r5 & r2
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r5 != r3) goto Lc5
            boolean r3 = r6.j()
            if (r3 != 0) goto Lc0
            goto Lc5
        Lc0:
            r6.I()
            goto L257
        Lc5:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r5 = -185773522(0xfffffffff4ed522e, float:-1.5042006E32)
            r6.P(r5)
            r5 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r2
            if (r5 != r8) goto Ld5
            r19 = 1
            goto Ld7
        Ld5:
            r19 = 0
        Ld7:
            r8 = r2 & 14
            if (r8 != r4) goto Lde
            r21 = 1
            goto Le0
        Lde:
            r21 = 0
        Le0:
            r19 = r19 | r21
            r4 = r2 & 112(0x70, float:1.57E-43)
            r7 = 32
            if (r4 != r7) goto Lea
            r7 = 1
            goto Leb
        Lea:
            r7 = 0
        Leb:
            r7 = r19 | r7
            java.lang.Object r1 = r6.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != 0) goto Lf7
            if (r1 != r12) goto L100
        Lf7:
            cb.v r1 = new cb.v
            r7 = 0
            r1.<init>(r14, r0, r9, r7)
            r6.t(r1)
        L100:
            oi.p r1 = (p308oi.p) r1
            r7 = 0
            r6.Y(r7)
            p506z0.V.g(r3, r1, r6)
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r15, r1)
            O0.e$a r7 = O0.c.a.f14351n
            S.e$l r1 = S.C2057e.f18733c
            r0 = 48
            S.z r0 = S.C2099x.a(r1, r7, r6, r0)
            r1 = r8
            long r7 = r6.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r6.T()
            O0.i r3 = O0.h.c(r3, r6)
            o1.g$a r23 = p291o1.InterfaceC5563g.f66765I
            r23.getClass()
            r23 = r1
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            r6.G()
            r24 = r7
            boolean r7 = r6.f86139S
            if (r7 == 0) goto L13e
            r6.H(r1)
            goto L141
        L13e:
            r6.r()
        L141:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r1, r6)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r0, r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r24)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r6, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r6, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r0, r6)
            int r0 = r2 >> 6
            r0 = r0 & 14
            int r1 = r2 >> 12
            r1 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            b(r10, r13, r6, r0)
            O0.i$a r0 = O0.i.a.f14365a
            float r1 = p057cb.C3199z.f37190b
            O0.i r1 = S.C2062f1.f(r0, r1)
            E1.M.c(r1, r6)
            r1 = 2132017439(0x7f14011f, float:1.9673156E38)
            java.lang.String r1 = O1.q.s(r6, r1)
            b0.T0 r3 = new b0.T0
            r7 = 122(0x7a, float:1.71E-43)
            r17 = r1
            r1 = 2
            r8 = 1
            r10 = 0
            r3.<init>(r1, r8, r10, r7)
            r10 = r3
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r0, r1)
            r1 = 544193453(0x206fbbad, float:2.0306184E-19)
            r6.P(r1)
            r1 = r2 & 7168(0x1c00, float:1.0045E-41)
            r7 = 2048(0x800, float:2.87E-42)
            if (r1 != r7) goto L19f
            r7 = r8
        L19c:
            r1 = 1048576(0x100000, float:1.469368E-39)
            goto L1a1
        L19f:
            r7 = 0
            goto L19c
        L1a1:
            if (r5 != r1) goto L1a6
            r20 = r8
            goto L1a8
        L1a6:
            r20 = 0
        L1a8:
            r7 = r7 | r20
            r1 = 32
            if (r4 != r1) goto L1b0
            r1 = r8
            goto L1b1
        L1b0:
            r1 = 0
        L1b1:
            r1 = r1 | r7
            java.lang.Object r4 = r6.A()
            if (r1 != 0) goto L1ba
            if (r4 != r12) goto L1c2
        L1ba:
            cb.p r4 = new cb.p
            r4.<init>(r11, r14, r9)
            r6.t(r4)
        L1c2:
            r1 = r4
            oi.l r1 = (p308oi.l) r1
            r7 = 0
            r6.Y(r7)
            r22 = r7
            r4 = r23
            r7 = r4 | 3072(0xc00, float:4.305E-42)
            r18 = r8
            r8 = 16
            r4 = 0
            r9 = r0
            r16 = r2
            r25 = r5
            r5 = r10
            r2 = r17
            r10 = r18
            r26 = r23
            r11 = 122(0x7a, float:1.71E-43)
            r0 = r27
            c(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            float r1 = p057cb.C3199z.f37191c
            O0.i r1 = S.C2062f1.f(r9, r1)
            E1.M.c(r1, r6)
            r1 = 2132017440(0x7f140120, float:1.9673158E38)
            java.lang.String r2 = O1.q.s(r6, r1)
            b0.T0 r5 = new b0.T0
            r7 = 0
            r5.<init>(r7, r10, r7, r11)
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r9, r1)
            r1 = 544220684(0x2070260c, float:2.034138E-19)
            r6.P(r1)
            r1 = 57344(0xe000, float:8.0356E-41)
            r1 = r16 & r1
            r4 = 16384(0x4000, float:2.2959E-41)
            if (r1 != r4) goto L218
            r7 = r10
        L213:
            r4 = r25
            r1 = 1048576(0x100000, float:1.469368E-39)
            goto L21a
        L218:
            r7 = 0
            goto L213
        L21a:
            if (r4 != r1) goto L21e
            r1 = r10
            goto L21f
        L21e:
            r1 = 0
        L21f:
            r1 = r1 | r7
            r7 = r26
            r4 = 4
            if (r7 != r4) goto L227
            r7 = r10
            goto L228
        L227:
            r7 = 0
        L228:
            r1 = r1 | r7
            java.lang.Object r4 = r6.A()
            if (r1 != 0) goto L235
            if (r4 != r12) goto L232
            goto L235
        L232:
            r12 = r31
            goto L23f
        L235:
            cb.q r4 = new cb.q
            r12 = r31
            r4.<init>(r12, r14, r0)
            r6.t(r4)
        L23f:
            r1 = r4
            oi.l r1 = (p308oi.l) r1
            r7 = 0
            r6.Y(r7)
            H0.h r4 = p057cb.C3152b.f36901a
            int r7 = r16 >> 3
            r7 = r7 & 14
            r7 = r7 | 27648(0x6c00, float:3.8743E-41)
            r8 = 0
            r0 = r28
            c(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r6.Y(r10)
        L257:
            z0.S0 r10 = r6.a0()
            if (r10 == 0) goto L272
            cb.r r0 = new cb.r
            r1 = r27
            r2 = r28
            r3 = r29
            r4 = r30
            r9 = r36
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L272:
            return
    }

    public static final void b(java.lang.Comparable r37, p308oi.a r38, p506z0.InterfaceC6988n r39, int r40) {
            r0 = r37
            r8 = r38
            r9 = r40
            r1 = -698849450(0xffffffffd6586756, float:-5.9484584E13)
            r2 = r39
            z0.q r15 = r2.i(r1)
            r1 = r9 & 6
            if (r1 != 0) goto L1e
            boolean r1 = r15.C(r0)
            if (r1 == 0) goto L1b
            r1 = 4
            goto L1c
        L1b:
            r1 = 2
        L1c:
            r1 = r1 | r9
            goto L1f
        L1e:
            r1 = r9
        L1f:
            r2 = r9 & 48
            r3 = 32
            if (r2 != 0) goto L30
            boolean r2 = r15.C(r8)
            if (r2 == 0) goto L2d
            r2 = r3
            goto L2f
        L2d:
            r2 = 16
        L2f:
            r1 = r1 | r2
        L30:
            r2 = r1 & 19
            r4 = 18
            if (r2 != r4) goto L43
            boolean r2 = r15.j()
            if (r2 != 0) goto L3d
            goto L43
        L3d:
            r15.I()
            r5 = r15
            goto L1d0
        L43:
            r2 = 2131100528(0x7f060370, float:1.781344E38)
            long r4 = p411u1.a.a(r15, r2)
            V0.y r2 = new V0.y
            r2.<init>(r4)
            r4 = 2131100529(0x7f060371, float:1.7813442E38)
            long r4 = p411u1.a.a(r15, r4)
            V0.y r6 = new V0.y
            r6.<init>(r4)
            V0.y[] r2 = new V0.C2558y[]{r2, r6}
            java.util.List r2 = p042bi.o.t(r2)
            r4 = 0
            r5 = 14
            V0.S r2 = V0.AbstractC2555v.a.g(r2, r4, r4, r5)
            O0.i$a r10 = O0.i.a.f14365a
            float r4 = p057cb.C3199z.f37189a
            O0.i r4 = S.C2062f1.n(r10, r4)
            a0.g r6 = p003a0.h.f28635a
            O0.i r4 = Kf.f.f(r4, r6)
            r6 = 0
            r11 = 6
            O0.i r16 = K.C1565w.a(r4, r2, r6, r11)
            r2 = -1994178059(0xffffffff892341f5, float:-1.9651424E-33)
            r15.P(r2)
            r2 = r1 & 112(0x70, float:1.57E-43)
            r12 = 0
            if (r2 != r3) goto L8b
            r2 = 1
            goto L8c
        L8b:
            r2 = r12
        L8c:
            java.lang.Object r3 = r15.A()
            if (r2 != 0) goto L96
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto L9f
        L96:
            cb.s r3 = new cb.s
            r2 = 0
            r3.<init>(r2, r8)
            r15.t(r3)
        L9f:
            r20 = r3
            oi.a r20 = (p308oi.a) r20
            r15.Y(r12)
            r18 = 0
            r19 = 0
            r17 = 0
            r21 = 15
            O0.i r2 = K.U.c(r16, r17, r18, r19, r20, r21)
            O0.e r3 = O0.c.a.f14343e
            m1.a0 r3 = S.C2076l.d(r3, r12)
            long r6 = r15.f86140T
            int r4 = java.lang.Long.hashCode(r6)
            z0.J0 r6 = r15.T()
            O0.i r2 = O0.h.c(r2, r15)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r7 = r15.f86139S
            if (r7 == 0) goto Ld8
            r15.H(r14)
            goto Ldb
        Ld8:
            r15.r()
        Ldb:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r7, r15)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r3, r15)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r4, r6)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r4)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r13, r15)
            r2 = 1923957351(0x72ad4267, float:6.8635113E30)
            r15.P(r2)
            if (r0 == 0) goto L131
            r2 = 2132019253(0x7f140835, float:1.9676836E38)
            java.lang.String r2 = O1.q.s(r15, r2)
            r16 = r3
            m1.k$a$a r3 = p252m1.InterfaceC5453k.a.f64979a
            r17 = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.d(r10, r5)
            r1 = r1 & 14
            r17 = 1573248(0x180180, float:2.20459E-39)
            r1 = r1 | r17
            r17 = r7
            r7 = 4024(0xfb8, float:5.639E-42)
            r18 = r4
            r4 = 0
            r35 = r6
            r11 = r16
            r36 = r18
            r6 = r1
            r1 = r2
            r2 = r5
            r5 = r15
            r15 = r17
            Y5.r.b(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L138
        L131:
            r11 = r3
            r36 = r4
            r35 = r6
            r5 = r15
            r15 = r7
        L138:
            r5.Y(r12)
            O0.e$a r1 = O0.c.a.f14351n
            S.e$l r2 = S.C2057e.f18733c
            r3 = 48
            S.z r1 = S.C2099x.a(r2, r1, r5, r3)
            long r2 = r5.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r5.T()
            O0.i r4 = O0.h.c(r10, r5)
            r5.G()
            boolean r6 = r5.f86139S
            if (r6 == 0) goto L15e
            r5.H(r14)
            goto L161
        L15e:
            r5.r()
        L161:
            p506z0.H1.c(r1, r15, r5)
            p506z0.H1.c(r3, r11, r5)
            r1 = r35
            r3 = r36
            J3.C1366x.f(r2, r5, r1, r5, r3)
            p506z0.H1.c(r4, r13, r5)
            r1 = 2131232816(0x7f080830, float:1.8081752E38)
            r2 = 6
            Z0.c r10 = p411u1.c.a(r1, r5, r2)
            r1 = 2132019471(0x7f14090f, float:1.9677278E38)
            java.lang.String r11 = O1.q.s(r5, r1)
            long r12 = V0.C2558y.f23307e
            r17 = 4
            r13 = r12
            r12 = 0
            r16 = 3080(0xc08, float:4.316E-42)
            r15 = r5
            r1 = 1
            p446w0.R1.b(r10, r11, r12, r13, r15, r16, r17)
            r2 = 2132017536(0x7f140180, float:1.9673353E38)
            java.lang.String r10 = O1.q.s(r5, r2)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r5.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35720y
            z1.X r30 = r2.d(r5)
            r29 = 0
            r32 = 384(0x180, float:5.38E-43)
            r11 = 0
            r12 = r13
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r33 = 0
            r34 = 131066(0x1fffa, float:1.83663E-40)
            r31 = r5
            p446w0.S5.b(r10, r11, r12, r14, r16, r17, r18, r19, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            r5.Y(r1)
            r5.Y(r1)
        L1d0:
            z0.S0 r1 = r5.a0()
            if (r1 == 0) goto L1dd
            cb.t r2 = new cb.t
            r2.<init>(r0, r8, r9)
            r1.f85921d = r2
        L1dd:
            return
    }

    public static final void c(java.lang.String r45, p308oi.l r46, java.lang.String r47, O0.i r48, H0.h r49, p024b0.T0 r50, p506z0.InterfaceC6988n r51, int r52, int r53) {
            r7 = r52
            r0 = 16
            r1 = -1697229191(0xffffffff9ad65679, float:-8.864803E-23)
            r2 = r51
            z0.q r1 = r2.i(r1)
            r2 = r7 & 6
            if (r2 != 0) goto L1e
            r2 = r45
            boolean r3 = r1.O(r2)
            if (r3 == 0) goto L1b
            r3 = 4
            goto L1c
        L1b:
            r3 = 2
        L1c:
            r3 = r3 | r7
            goto L21
        L1e:
            r2 = r45
            r3 = r7
        L21:
            r4 = r7 & 48
            if (r4 != 0) goto L33
            r4 = r46
            boolean r5 = r1.C(r4)
            if (r5 == 0) goto L30
            r5 = 32
            goto L31
        L30:
            r5 = r0
        L31:
            r3 = r3 | r5
            goto L35
        L33:
            r4 = r46
        L35:
            r5 = r7 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L48
            r5 = r47
            boolean r6 = r1.O(r5)
            if (r6 == 0) goto L44
            r6 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r6 = 128(0x80, float:1.8E-43)
        L46:
            r3 = r3 | r6
            goto L4a
        L48:
            r5 = r47
        L4a:
            r6 = r7 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L5d
            r6 = r48
            boolean r8 = r1.O(r6)
            if (r8 == 0) goto L59
            r8 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r8 = 1024(0x400, float:1.435E-42)
        L5b:
            r3 = r3 | r8
            goto L5f
        L5d:
            r6 = r48
        L5f:
            r0 = r53 & 16
            if (r0 == 0) goto L68
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
        L65:
            r8 = r49
            goto L7a
        L68:
            r8 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L65
            r8 = r49
            boolean r9 = r1.C(r8)
            if (r9 == 0) goto L77
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L79
        L77:
            r9 = 8192(0x2000, float:1.148E-41)
        L79:
            r3 = r3 | r9
        L7a:
            r9 = 196608(0x30000, float:2.75506E-40)
            r9 = r9 & r7
            if (r9 != 0) goto L8e
            r9 = r50
            boolean r10 = r1.O(r9)
            if (r10 == 0) goto L8a
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L8c
        L8a:
            r10 = 65536(0x10000, float:9.1835E-41)
        L8c:
            r3 = r3 | r10
            goto L90
        L8e:
            r9 = r50
        L90:
            r10 = 74899(0x12493, float:1.04956E-40)
            r10 = r10 & r3
            r11 = 74898(0x12492, float:1.04954E-40)
            if (r10 != r11) goto La8
            boolean r10 = r1.j()
            if (r10 != 0) goto La0
            goto La8
        La0:
            r1.I()
            r42 = r1
            r5 = r8
            goto L1dd
        La8:
            if (r0 == 0) goto Lac
            r0 = 0
            goto Lad
        Lac:
            r0 = r8
        Lad:
            r8 = -1607157859(0xffffffffa034b79d, float:-1.5307346E-19)
            r1.P(r8)
            w0.B5 r8 = p446w0.B5.f78004a
            long r12 = V0.C2558y.f23310h
            z0.E1 r8 = Rb.n.f17009d
            java.lang.Object r10 = r1.y(r8)
            bc.a r10 = (p036bc.a) r10
            long r10 = r10.f35623J
            java.lang.Object r14 = r1.y(r8)
            bc.a r14 = (p036bc.a) r14
            long r14 = r14.f35620G
            java.lang.Object r16 = r1.y(r8)
            r49 = r0
            r0 = r16
            bc.a r0 = (p036bc.a) r0
            r51 = r3
            long r2 = r0.f35623J
            java.lang.Object r0 = r1.y(r8)
            bc.a r0 = (p036bc.a) r0
            r30 = r2
            long r2 = r0.f35614A
            java.lang.Object r0 = r1.y(r8)
            bc.a r0 = (p036bc.a) r0
            r32 = r2
            long r2 = r0.f35667z
            java.lang.Object r0 = r1.y(r8)
            bc.a r0 = (p036bc.a) r0
            r16 = r2
            long r2 = r0.f35667z
            java.lang.Object r0 = r1.y(r8)
            bc.a r0 = (p036bc.a) r0
            r18 = r2
            long r2 = r0.f35623J
            java.lang.Object r0 = r1.y(r8)
            bc.a r0 = (p036bc.a) r0
            r20 = r2
            long r2 = r0.f35667z
            java.lang.Object r0 = r1.y(r8)
            bc.a r0 = (p036bc.a) r0
            r42 = r1
            long r0 = r0.f35614A
            r43 = 2122311372(0x7e7fe6cc, float:8.5037876E37)
            r44 = 4047(0xfcf, float:5.671E-42)
            r22 = r8
            r8 = r16
            r16 = 0
            r24 = r22
            r22 = r10
            r10 = r18
            r18 = 0
            r26 = 0
            r28 = 0
            r34 = 0
            r36 = 0
            r38 = r24
            r24 = r14
            r14 = r12
            r40 = r0
            r0 = r38
            r38 = r2
            w0.u5 r12 = p446w0.B5.d(r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r43, r44)
            r1 = r42
            r2 = 0
            r3 = 246298442(0xeae374a, float:4.2947553E-30)
            java.lang.Object r3 = J3.C.d(r3, r1, r2)
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r8) goto L14f
            Q.l r3 = J3.C1344j.c(r1)
        L14f:
            r10 = r3
            Q.k r10 = (Q.k) r10
            r1.Y(r2)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r1.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.l
            z1.X r13 = r2.d(r1)
            java.lang.Object r2 = r1.y(r0)
            bc.a r2 = (p036bc.a) r2
            long r14 = r2.f35667z
            r27 = 0
            r28 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r29 = 16777214(0xfffffe, float:2.3509884E-38)
            z1.X r2 = p507z1.X.a(r13, r14, r16, r18, r19, r20, r22, r23, r24, r26, r27, r28, r29)
            V0.i0 r3 = new V0.i0
            java.lang.Object r0 = r1.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r8 = r0.f35623J
            r3.<init>(r8)
            cb.x r8 = new cb.x
            r9 = r45
            r11 = r49
            r13 = r5
            r8.<init>(r9, r10, r11, r12, r13)
            r0 = r11
            r5 = -1559532324(0xffffffffa30b6cdc, float:-7.558257E-18)
            r9 = 1
            H0.h r22 = H0.i.c(r5, r9, r8, r1)
            r5 = r51 & 14
            r8 = 100663296(0x6000000, float:2.4074124E-35)
            r5 = r5 | r8
            r8 = r51 & 112(0x70, float:1.57E-43)
            r5 = r5 | r8
            int r8 = r51 >> 3
            r8 = r8 & 896(0x380, float:1.256E-42)
            r5 = r5 | r8
            r8 = 3670016(0x380000, float:5.142788E-39)
            int r9 = r51 << 3
            r8 = r8 & r9
            r24 = r5 | r8
            r18 = 0
            r19 = 0
            r11 = 0
            r14 = 0
            r15 = 1
            r16 = 0
            r17 = 0
            r25 = 199680(0x30c00, float:2.79811E-40)
            r26 = 7832(0x1e98, float:1.0975E-41)
            r8 = r45
            r13 = r50
            r23 = r1
            r12 = r2
            r21 = r3
            r9 = r4
            r20 = r10
            r10 = r6
            p024b0.J.b(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r42 = r23
            r5 = r0
        L1dd:
            z0.S0 r9 = r42.a0()
            if (r9 == 0) goto L1f6
            cb.u r0 = new cb.u
            r1 = r45
            r2 = r46
            r3 = r47
            r4 = r48
            r6 = r50
            r8 = r53
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L1f6:
            return
    }
}
