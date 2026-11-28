package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D {
    public static final void a(O0.i r47, java.lang.String r48, java.lang.String r49, java.lang.String r50, java.lang.String r51, V0.C2558y r52, float r53, p003a0.g r54, p199j7.a r55, boolean r56, int r57, p308oi.a<kotlin.Unit> r58, java.lang.String r59, boolean r60, boolean r61, p506z0.InterfaceC6988n r62, int r63, int r64, int r65) {
            r1 = r47
            r2 = r48
            r0 = r49
            r3 = r56
            r4 = r58
            r5 = r63
            r6 = r64
            r7 = r65
            r8 = -274462603(0xffffffffefa40875, float:-1.0153153E29)
            r9 = r62
            z0.q r13 = r9.i(r8)
            r8 = r5 & 6
            if (r8 != 0) goto L28
            boolean r8 = r13.O(r1)
            if (r8 == 0) goto L25
            r8 = 4
            goto L26
        L25:
            r8 = 2
        L26:
            r8 = r8 | r5
            goto L29
        L28:
            r8 = r5
        L29:
            r11 = r5 & 48
            if (r11 != 0) goto L39
            boolean r11 = r13.O(r2)
            if (r11 == 0) goto L36
            r11 = 32
            goto L38
        L36:
            r11 = 16
        L38:
            r8 = r8 | r11
        L39:
            r11 = r5 & 384(0x180, float:5.38E-43)
            r16 = 256(0x100, float:3.59E-43)
            if (r11 != 0) goto L4b
            boolean r11 = r13.O(r0)
            if (r11 == 0) goto L48
            r11 = r16
            goto L4a
        L48:
            r11 = 128(0x80, float:1.8E-43)
        L4a:
            r8 = r8 | r11
        L4b:
            r11 = r7 & 8
            r17 = 1024(0x400, float:1.435E-42)
            r18 = 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L58
            r8 = r8 | 3072(0xc00, float:4.305E-42)
        L55:
            r10 = r50
            goto L6b
        L58:
            r10 = r5 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L55
            r10 = r50
            boolean r19 = r13.O(r10)
            if (r19 == 0) goto L67
            r19 = r18
            goto L69
        L67:
            r19 = r17
        L69:
            r8 = r8 | r19
        L6b:
            r12 = r5 & 24576(0x6000, float:3.4438E-41)
            r20 = 16384(0x4000, float:2.2959E-41)
            r21 = 8192(0x2000, float:1.148E-41)
            if (r12 != 0) goto L83
            r12 = r51
            boolean r22 = r13.O(r12)
            if (r22 == 0) goto L7e
            r22 = r20
            goto L80
        L7e:
            r22 = r21
        L80:
            r8 = r8 | r22
            goto L85
        L83:
            r12 = r51
        L85:
            r22 = 196608(0x30000, float:2.75506E-40)
            r22 = r5 & r22
            r10 = r52
            if (r22 != 0) goto L9a
            boolean r22 = r13.O(r10)
            if (r22 == 0) goto L96
            r22 = 131072(0x20000, float:1.83671E-40)
            goto L98
        L96:
            r22 = 65536(0x10000, float:9.1835E-41)
        L98:
            r8 = r8 | r22
        L9a:
            r22 = 1572864(0x180000, float:2.204052E-39)
            r8 = r8 | r22
            r22 = 12582912(0xc00000, float:1.7632415E-38)
            r22 = r5 & r22
            if (r22 != 0) goto Lba
            r14 = r7 & 128(0x80, float:1.8E-43)
            if (r14 != 0) goto Lb3
            r14 = r54
            boolean r23 = r13.O(r14)
            if (r23 == 0) goto Lb5
            r23 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb7
        Lb3:
            r14 = r54
        Lb5:
            r23 = 4194304(0x400000, float:5.877472E-39)
        Lb7:
            r8 = r8 | r23
            goto Lbc
        Lba:
            r14 = r54
        Lbc:
            r23 = 100663296(0x6000000, float:2.4074124E-35)
            r8 = r8 | r23
            r23 = 805306368(0x30000000, float:4.656613E-10)
            r23 = r5 & r23
            if (r23 != 0) goto Ld3
            boolean r23 = r13.c(r3)
            if (r23 == 0) goto Lcf
            r23 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld1
        Lcf:
            r23 = 268435456(0x10000000, float:2.524355E-29)
        Ld1:
            r8 = r8 | r23
        Ld3:
            r10 = r57
            boolean r23 = r13.e(r10)
            if (r23 == 0) goto Lde
            r23 = 4
            goto Le0
        Lde:
            r23 = 2
        Le0:
            r23 = r6 | r23
            boolean r24 = r13.C(r4)
            if (r24 == 0) goto Leb
            r19 = 32
            goto Led
        Leb:
            r19 = 16
        Led:
            r15 = r23 | r19
            r9 = r7 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto Lf8
            r15 = r15 | 384(0x180, float:5.38E-43)
            r0 = r59
            goto L105
        Lf8:
            r0 = r59
            boolean r23 = r13.O(r0)
            if (r23 == 0) goto L101
            goto L103
        L101:
            r16 = 128(0x80, float:1.8E-43)
        L103:
            r15 = r15 | r16
        L105:
            r0 = r7 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L110
            r15 = r15 | 3072(0xc00, float:4.305E-42)
            r16 = r0
        L10d:
            r0 = r60
            goto L122
        L110:
            r16 = r0
            r0 = r6 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L10d
            r0 = r60
            boolean r23 = r13.c(r0)
            if (r23 == 0) goto L120
            r17 = r18
        L120:
            r15 = r15 | r17
        L122:
            r0 = r7 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L12d
            r15 = r15 | 24576(0x6000, float:3.4438E-41)
            r17 = r0
            r0 = r61
            goto L13c
        L12d:
            r17 = r0
            r0 = r61
            boolean r18 = r13.c(r0)
            if (r18 == 0) goto L138
            goto L13a
        L138:
            r20 = r21
        L13a:
            r15 = r15 | r20
        L13c:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r8 & r18
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r2) goto L168
            r0 = r15 & 9363(0x2493, float:1.312E-41)
            r2 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r2) goto L168
            boolean r0 = r13.j()
            if (r0 != 0) goto L153
            goto L168
        L153:
            r13.I()
            r7 = r53
            r9 = r55
            r15 = r61
            r6 = r4
            r30 = r13
            r8 = r14
            r4 = r50
            r13 = r59
            r14 = r60
            goto L5f6
        L168:
            r13.z0()
            r0 = r5 & 1
            r62 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r2 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            if (r0 == 0) goto L196
            boolean r0 = r13.g0()
            if (r0 == 0) goto L17c
            goto L196
        L17c:
            r13.I()
            r0 = r7 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L185
            r8 = r8 & r62
        L185:
            r0 = r50
            r34 = r55
            r25 = r59
            r35 = r60
            r36 = r61
            r37 = r8
            r16 = r14
            r8 = r53
            goto L1ce
        L196:
            if (r11 == 0) goto L19a
            r11 = 0
            goto L19c
        L19a:
            r11 = r50
        L19c:
            r0 = r7 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1a9
            r0 = 4
            float r0 = (float) r0
            a0.g r0 = p003a0.h.a(r0)
            r8 = r8 & r62
            r14 = r0
        L1a9:
            j7.a r0 = p199j7.a.SPECIFIC_RECTANGLE
            if (r9 == 0) goto L1af
            r9 = 0
            goto L1b1
        L1af:
            r9 = r59
        L1b1:
            if (r16 == 0) goto L1b6
            r16 = r5
            goto L1b8
        L1b6:
            r16 = r60
        L1b8:
            if (r17 == 0) goto L1c9
            r34 = r0
            r36 = r5
        L1be:
            r37 = r8
            r25 = r9
            r0 = r11
            r35 = r16
            r8 = r2
            r16 = r14
            goto L1ce
        L1c9:
            r36 = r61
            r34 = r0
            goto L1be
        L1ce:
            r13.Z()
            O0.i r9 = S.C2062f1.e(r1, r2)
            S.e$l r11 = S.C2057e.f18733c
            O0.e$a r14 = O0.c.a.f14350m
            S.z r2 = S.C2099x.a(r11, r14, r13, r5)
            long r5 = r13.f86140T
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r13.T()
            O0.i r9 = O0.h.c(r9, r13)
            o1.g$a r17 = p291o1.InterfaceC5563g.f66765I
            r17.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            r50 = r0
            boolean r0 = r13.f86139S
            if (r0 == 0) goto L1ff
            r13.H(r10)
            goto L202
        L1ff:
            r13.r()
        L202:
            o1.g$a$c r0 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r0, r13)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r2, r13)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r5)
            r53 = r10
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r10, r13)
            r9 = 929847520(0x376c58e0, float:1.4087389E-5)
            r13.P(r9)
            O0.i$a r26 = O0.i.a.f14365a
            if (r3 == 0) goto L270
            float r9 = Vb.E.f23746a
            float r17 = Vb.E.f23747b
            float r27 = r9 + r17
            r9 = r11
            long r11 = Rb.C1872a.c(r13)
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r13.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35817b
            r28 = 0
            r30 = 0
            r31 = 10
            r29 = r1
            O0.i r1 = S.O0.j(r26, r27, r28, r29, r30, r31)
            r39 = r26
            r3 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r3 = E1.M.f(r13, r3)
            O0.i r1 = S.C2062f1.f(r1, r3)
            r3 = r15
            r15 = 2
            r17 = r10
            r10 = 0
            r18 = r14
            r14 = 0
            r4 = r53
            r40 = r3
            r3 = r9
            r7 = r17
            r9 = r1
            r1 = r18
            p446w0.C1.a(r9, r10, r11, r13, r14, r15)
        L26e:
            r9 = 0
            goto L27a
        L270:
            r4 = r53
            r7 = r10
            r3 = r11
            r1 = r14
            r40 = r15
            r39 = r26
            goto L26e
        L27a:
            r13.Y(r9)
            r9 = 8
            float r9 = (float) r9
            r10 = r39
            O0.i r11 = S.C2062f1.f(r10, r9)
            E1.M.c(r11, r13)
            O0.e$b r11 = O0.c.a.f14349k
            S.e$k r12 = S.C2057e.f18731a
            r14 = 48
            S.a1 r11 = S.Y0.a(r12, r11, r13, r14)
            long r14 = r13.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r13.T()
            r54 = r8
            O0.i r8 = O0.h.c(r10, r13)
            r13.G()
            r17 = r9
            boolean r9 = r13.f86139S
            if (r9 == 0) goto L2b0
            r13.H(r4)
            goto L2b3
        L2b0:
            r13.r()
        L2b3:
            p506z0.H1.c(r11, r0, r13)
            p506z0.H1.c(r15, r2, r13)
            J3.C1366x.f(r14, r13, r6, r13, r5)
            p506z0.H1.c(r8, r7, r13)
            float r8 = Vb.E.f23746a
            O0.i r9 = S.C2062f1.n(r10, r8)
            java.lang.String r15 = r34.a()
            int r8 = r37 >> 9
            r11 = r8 & 112(0x70, float:1.57E-43)
            r14 = 196614(0x30006, float:2.75515E-40)
            r11 = r11 | r14
            r14 = r8 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r14 = r14 & r8
            r11 = r11 | r14
            int r14 = r37 << 6
            r18 = 29360128(0x1c00000, float:7.052966E-38)
            r14 = r14 & r18
            r22 = r11 | r14
            r23 = r40 & 14
            r18 = 0
            r20 = 0
            r11 = 0
            r14 = 1
            r19 = r17
            r17 = 0
            r24 = 2820(0xb04, float:3.952E-42)
            r55 = r8
            r8 = r10
            r42 = r12
            r21 = r13
            r13 = r16
            r41 = r19
            r10 = r51
            r16 = r52
            r12 = r54
            r19 = r57
            Sb.G1.a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r39 = r12
            r43 = r13
            r13 = r21
            float r9 = Vb.E.f23747b
            O0.i r9 = S.C2062f1.s(r8, r9)
            E1.M.c(r9, r13)
            r9 = 1065353216(0x3f800000, float:1.0)
            double r10 = (double) r9
            r14 = 0
            int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r10 <= 0) goto L31e
            goto L323
        L31e:
            java.lang.String r10 = "invalid weight; must be greater than zero"
            T.a.a(r10)
        L323:
            S.x0 r10 = new S.x0
            r11 = 1
            r10.<init>(r9, r11)
            r9 = 0
            S.z r1 = S.C2099x.a(r3, r1, r13, r9)
            long r14 = r13.f86140T
            int r3 = java.lang.Long.hashCode(r14)
            z0.J0 r9 = r13.T()
            O0.i r10 = O0.h.c(r10, r13)
            r13.G()
            boolean r12 = r13.f86139S
            if (r12 == 0) goto L347
            r13.H(r4)
            goto L34a
        L347:
            r13.r()
        L34a:
            p506z0.H1.c(r1, r0, r13)
            p506z0.H1.c(r9, r2, r13)
            J3.C1366x.f(r3, r13, r6, r13, r5)
            p506z0.H1.c(r10, r7, r13)
            r1 = 1781092684(0x6a29514c, float:5.1173094E25)
            r13.P(r1)
            r9 = 0
            if (r25 != 0) goto L36a
            if (r35 == 0) goto L363
            goto L36a
        L363:
            r1 = r9
            r0 = r11
            r42 = r25
            r9 = 0
            goto L423
        L36a:
            O0.e$b r1 = O0.c.a.f14348j
            r12 = r42
            r3 = 0
            S.a1 r1 = S.Y0.a(r12, r1, r13, r3)
            long r14 = r13.f86140T
            int r3 = java.lang.Long.hashCode(r14)
            z0.J0 r12 = r13.T()
            O0.i r14 = O0.h.c(r8, r13)
            r13.G()
            boolean r15 = r13.f86139S
            if (r15 == 0) goto L38c
            r13.H(r4)
            goto L38f
        L38c:
            r13.r()
        L38f:
            p506z0.H1.c(r1, r0, r13)
            p506z0.H1.c(r12, r2, r13)
            J3.C1366x.f(r3, r13, r6, r13, r5)
            p506z0.H1.c(r14, r7, r13)
            r0 = 542718565(0x20593a65, float:1.8399936E-19)
            r13.P(r0)
            if (r35 == 0) goto L3ca
            r0 = 2132019102(0x7f14079e, float:1.967653E38)
            java.lang.String r0 = O1.q.s(r13, r0)
            r30 = r13
            r12 = 0
            r14 = 0
            r1 = r9
            r9 = 0
            r3 = r11
            r11 = 0
            r17 = 0
            r10 = r0
            r0 = r3
            r16 = r30
            Sb.C2261p3.a(r9, r10, r11, r12, r14, r16, r17)
            r13 = r16
            float r3 = Vb.E.f23748c
            O0.i r3 = S.C2062f1.s(r8, r3)
            E1.M.c(r3, r13)
        L3c8:
            r9 = 0
            goto L3cd
        L3ca:
            r1 = r9
            r0 = r11
            goto L3c8
        L3cd:
            r13.Y(r9)
            r3 = 542727239(0x20595c47, float:1.8411147E-19)
            r13.P(r3)
            if (r25 == 0) goto L41a
            long r11 = Rb.C1872a.g(r1, r13, r0)
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r13.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35690C
            z1.X r29 = r3.d(r13)
            int r3 = r40 >> 6
            r31 = r3 & 14
            r27 = 0
            r28 = 0
            r10 = 0
            r30 = r13
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 2
            r9 = r25
            r25 = 0
            r26 = 1
            r32 = 24960(0x6180, float:3.4976E-41)
            r33 = 110586(0x1affa, float:1.54964E-40)
            p446w0.S5.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r42 = r9
            r13 = r30
        L418:
            r9 = 0
            goto L41d
        L41a:
            r42 = r25
            goto L418
        L41d:
            r13.Y(r9)
            r13.Y(r0)
        L423:
            r13.Y(r9)
            r3 = 1781119231(0x6a29b8ff, float:5.129552E25)
            r13.P(r3)
            if (r48 == 0) goto L479
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r13.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35713q
            z1.X r4 = r3.d(r13)
            r26 = r8
            long r7 = Rb.C1872a.f(r13)
            long r11 = Rb.C1872a.d(r13)
            r38 = r9
            long r9 = Rb.C1872a.e(r13)
            r3 = r37 & 112(0x70, float:1.57E-43)
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            int r5 = r40 << 15
            r6 = 1879048192(0x70000000, float:1.5845633E29)
            r5 = r5 & r6
            r17 = r3 | r5
            r30 = r13
            r13 = 0
            r15 = 0
            r5 = r1
            r2 = 0
            r18 = r5
            r5 = 2
            r6 = 0
            r19 = r18
            r18 = 1297(0x511, float:1.817E-42)
            r3 = r48
            r27 = r55
            r16 = r30
            r14 = r36
            r1 = r38
            r36 = r26
            Xb.f.a(r2, r3, r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r17, r18)
            r38 = r14
            r13 = r16
            goto L480
        L479:
            r27 = r55
            r1 = r9
            r38 = r36
            r36 = r8
        L480:
            r13.Y(r1)
            r2 = 1781135333(0x6a29f7e5, float:5.136978E25)
            r13.P(r2)
            if (r49 == 0) goto L4cd
            r2 = 0
            long r4 = Rb.C1872a.g(r2, r13, r0)
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r6 = r13.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.f35716t
            z1.X r22 = r6.d(r13)
            int r6 = r37 >> 6
            r24 = r6 & 14
            r20 = 0
            r21 = 0
            r18 = r2
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r30 = r13
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 2
            r44 = r18
            r18 = 0
            r19 = 2
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 110586(0x1affa, float:1.54964E-40)
            r2 = r49
            r23 = r30
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r13 = r23
        L4cd:
            r13.Y(r1)
            r2 = 1781147654(0x6a2a2806, float:5.14266E25)
            r13.P(r2)
            if (r50 == 0) goto L518
            r2 = 0
            long r11 = Rb.C1872a.h(r2, r13, r0)
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r13.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.w
            z1.X r29 = r4.d(r13)
            r31 = r27 & 14
            r27 = 0
            r28 = 0
            r10 = 0
            r30 = r13
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 2
            r25 = 0
            r26 = 1
            r32 = 24960(0x6180, float:3.4976E-41)
            r33 = 110586(0x1affa, float:1.54964E-40)
            r9 = r50
            p446w0.S5.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r4 = r9
            r13 = r30
            goto L51c
        L518:
            r4 = r50
            r2 = 0
        L51c:
            r13.Y(r1)
            r13.Y(r0)
            r5 = 2132017745(0x7f140251, float:1.9673777E38)
            java.lang.String r5 = O1.q.s(r13, r5)
            r6 = 1106790310(0x41f847a6, float:31.034985)
            r13.P(r6)
            r6 = r58
            if (r6 == 0) goto L5a7
            r7 = 1106794430(0x41f857be, float:31.042843)
            r13.P(r7)
            java.lang.Object r7 = r13.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r8) goto L545
            Q.l r7 = J3.C1344j.c(r13)
        L545:
            r27 = r7
            Q.k r27 = (Q.k) r27
            r13.Y(r1)
            r7 = 1106798089(0x41f86609, float:31.049822)
            r13.P(r7)
            r7 = r40 & 112(0x70, float:1.57E-43)
            r9 = 32
            if (r7 != r9) goto L55a
            r7 = r0
            goto L55b
        L55a:
            r7 = r1
        L55b:
            java.lang.Object r9 = r13.A()
            if (r7 != 0) goto L563
            if (r9 != r8) goto L56c
        L563:
            Vb.A r9 = new Vb.A
            r7 = 0
            r9.<init>(r7, r6)
            r13.t(r9)
        L56c:
            r31 = r9
            oi.a r31 = (p308oi.a) r31
            r13.Y(r1)
            r29 = 0
            r30 = 0
            r28 = 0
            r32 = 28
            r26 = r36
            O0.i r7 = K.U.b(r26, r27, r28, r29, r30, r31, r32)
            r9 = 1106801925(0x41f87505, float:31.057138)
            r13.P(r9)
            boolean r9 = r13.O(r5)
            java.lang.Object r10 = r13.A()
            if (r9 != 0) goto L593
            if (r10 != r8) goto L59c
        L593:
            Vb.B r10 = new Vb.B
            r8 = 0
            r10.<init>(r5, r8)
            r13.t(r10)
        L59c:
            oi.l r10 = (p308oi.l) r10
            r13.Y(r1)
            O0.i r5 = p447w1.v.b(r7, r1, r10)
            r11 = r5
            goto L5ab
        L5a7:
            r26 = r36
            r11 = r26
        L5ab:
            r13.Y(r1)
            r1 = 2131231938(0x7f0804c2, float:1.8079971E38)
            r5 = 54
            b1.d r9 = p411u1.f.b(r1, r13, r5)
            long r1 = Rb.C1872a.g(r2, r13, r0)
            r16 = 0
            r10 = 0
            r15 = 48
            r14 = r13
            r8 = r26
            r12 = r1
            p446w0.R1.c(r9, r10, r11, r12, r14, r15, r16)
            r13 = r14
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r13.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35817b
            O0.i r1 = S.C2062f1.s(r8, r1)
            E1.M.c(r1, r13)
            r13.Y(r0)
            r13.Y(r0)
            r0 = r41
            O0.i r0 = S.C2062f1.f(r8, r0)
            E1.M.c(r0, r13)
            r30 = r13
            r9 = r34
            r14 = r35
            r15 = r38
            r7 = r39
            r13 = r42
            r8 = r43
        L5f6:
            z0.S0 r0 = r30.a0()
            if (r0 == 0) goto L61d
            r1 = r0
            Vb.C r0 = new Vb.C
            r2 = r48
            r3 = r49
            r5 = r51
            r10 = r56
            r11 = r57
            r16 = r63
            r17 = r64
            r18 = r65
            r46 = r1
            r12 = r6
            r1 = r47
            r6 = r52
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r1 = r46
            r1.f85921d = r0
        L61d:
            return
    }
}
