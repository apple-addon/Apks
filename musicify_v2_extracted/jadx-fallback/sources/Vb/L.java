package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L {
    public static final void a(O0.i r57, java.lang.String r58, java.lang.String r59, java.lang.Integer r60, java.lang.String r61, V0.C2558y r62, float r63, p003a0.g r64, p199j7.a r65, boolean r66, boolean r67, int r68, boolean r69, p506z0.InterfaceC6988n r70, int r71, int r72, int r73) {
            r1 = r57
            r2 = r58
            r7 = r64
            r0 = r66
            r3 = r67
            r4 = r71
            r5 = r72
            r6 = r73
            r9 = 8
            r10 = 48
            r11 = 4
            java.lang.String r12 = "artworkShape"
            kotlin.jvm.internal.l.g(r7, r12)
            r12 = -860921886(0xffffffffccaf5fe2, float:-9.194677E7)
            r13 = r70
            z0.q r15 = r13.i(r12)
            r12 = r4 & 6
            if (r12 != 0) goto L32
            boolean r12 = r15.O(r1)
            if (r12 == 0) goto L2f
            r12 = r11
            goto L30
        L2f:
            r12 = 2
        L30:
            r12 = r12 | r4
            goto L33
        L32:
            r12 = r4
        L33:
            r14 = r4 & 48
            r16 = 16
            r17 = 32
            if (r14 != 0) goto L47
            boolean r14 = r15.O(r2)
            if (r14 == 0) goto L44
            r14 = r17
            goto L46
        L44:
            r14 = r16
        L46:
            r12 = r12 | r14
        L47:
            r14 = r6 & 4
            r18 = 128(0x80, float:1.8E-43)
            r19 = 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L56
            r12 = r12 | 384(0x180, float:5.38E-43)
            r8 = r59
            r23 = 3
            goto L6e
        L56:
            r23 = 3
            r8 = r4 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L6c
            r8 = r59
            boolean r20 = r15.O(r8)
            if (r20 == 0) goto L67
            r20 = r19
            goto L69
        L67:
            r20 = r18
        L69:
            r12 = r12 | r20
            goto L6e
        L6c:
            r8 = r59
        L6e:
            r20 = r6 & 8
            if (r20 == 0) goto L77
            r12 = r12 | 3072(0xc00, float:4.305E-42)
        L74:
            r11 = r60
            goto L8a
        L77:
            r11 = r4 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L74
            r11 = r60
            boolean r22 = r15.O(r11)
            if (r22 == 0) goto L86
            r22 = 2048(0x800, float:2.87E-42)
            goto L88
        L86:
            r22 = 1024(0x400, float:1.435E-42)
        L88:
            r12 = r12 | r22
        L8a:
            r13 = r4 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9e
            r13 = r61
            boolean r22 = r15.O(r13)
            if (r22 == 0) goto L99
            r22 = 16384(0x4000, float:2.2959E-41)
            goto L9b
        L99:
            r22 = 8192(0x2000, float:1.148E-41)
        L9b:
            r12 = r12 | r22
            goto La0
        L9e:
            r13 = r61
        La0:
            r22 = 196608(0x30000, float:2.75506E-40)
            r22 = r4 & r22
            r10 = r62
            if (r22 != 0) goto Lb5
            boolean r24 = r15.O(r10)
            if (r24 == 0) goto Lb1
            r24 = 131072(0x20000, float:1.83671E-40)
            goto Lb3
        Lb1:
            r24 = 65536(0x10000, float:9.1835E-41)
        Lb3:
            r12 = r12 | r24
        Lb5:
            r24 = 1572864(0x180000, float:2.204052E-39)
            r12 = r12 | r24
            r24 = 12582912(0xc00000, float:1.7632415E-38)
            r24 = r4 & r24
            if (r24 != 0) goto Lcc
            boolean r24 = r15.O(r7)
            if (r24 == 0) goto Lc8
            r24 = 8388608(0x800000, float:1.1754944E-38)
            goto Lca
        Lc8:
            r24 = 4194304(0x400000, float:5.877472E-39)
        Lca:
            r12 = r12 | r24
        Lcc:
            r24 = 100663296(0x6000000, float:2.4074124E-35)
            r12 = r12 | r24
            r24 = 805306368(0x30000000, float:4.656613E-10)
            r24 = r4 & r24
            if (r24 != 0) goto Le3
            boolean r24 = r15.c(r0)
            if (r24 == 0) goto Ldf
            r24 = 536870912(0x20000000, float:1.0842022E-19)
            goto Le1
        Ldf:
            r24 = 268435456(0x10000000, float:2.524355E-29)
        Le1:
            r12 = r12 | r24
        Le3:
            r38 = r12
            boolean r12 = r15.c(r3)
            if (r12 == 0) goto Lee
            r21 = 4
            goto Lf0
        Lee:
            r21 = 2
        Lf0:
            r12 = r5 | r21
            r9 = r68
            boolean r24 = r15.e(r9)
            if (r24 == 0) goto Lfc
            r16 = r17
        Lfc:
            r12 = r12 | r16
            r0 = r6 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L109
            r12 = r12 | 384(0x180, float:5.38E-43)
            r16 = r0
        L106:
            r0 = r69
            goto L11b
        L109:
            r16 = r0
            r0 = r5 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L106
            r0 = r69
            boolean r17 = r15.c(r0)
            if (r17 == 0) goto L119
            r18 = r19
        L119:
            r12 = r12 | r18
        L11b:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r38 & r17
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r2) goto L13f
            r0 = r12 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r0 != r2) goto L13f
            boolean r0 = r15.j()
            if (r0 != 0) goto L132
            goto L13f
        L132:
            r15.I()
            r7 = r63
            r9 = r65
            r13 = r69
            r3 = r8
            r4 = r11
            goto L56f
        L13f:
            r0 = 0
            if (r14 == 0) goto L145
            r39 = r0
            goto L147
        L145:
            r39 = r8
        L147:
            if (r20 == 0) goto L14a
            goto L14b
        L14a:
            r0 = r11
        L14b:
            float r2 = Vb.M.f23814a
            j7.a r40 = p199j7.a.SPECIFIC_RECTANGLE
            r2 = 0
            if (r16 == 0) goto L155
            r41 = r2
            goto L157
        L155:
            r41 = r69
        L157:
            z0.E1 r8 = p312p1.C5675o0.f67966h
            java.lang.Object r8 = r15.y(r8)
            O1.c r8 = (O1.c) r8
            float r42 = r8.y1()
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.e(r1, r8)
            float r14 = Vb.M.f23814a
            O0.i r11 = S.C2062f1.f(r11, r14)
            S.e$l r14 = S.C2057e.f18733c
            O0.e$a r5 = O0.c.a.f14350m
            S.z r8 = S.C2099x.a(r14, r5, r15, r2)
            long r2 = r15.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r15.T()
            O0.i r11 = O0.h.c(r11, r15)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            r63 = r5
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r1 = r15.f86139S
            if (r1 == 0) goto L199
            r15.H(r5)
            goto L19c
        L199:
            r15.r()
        L19c:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r1, r15)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r8, r15)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r2)
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r6, r15)
            r11 = 1045624851(0x3e52f813, float:0.20602445)
            r15.P(r11)
            O0.i$a r24 = O0.i.a.f14365a
            if (r66 == 0) goto L208
            z0.E1 r11 = Rb.n.f17008c
            java.lang.Object r11 = r15.y(r11)
            bc.l r11 = (p036bc.l) r11
            float r11 = r11.f35817b
            float r16 = Vb.M.f23815b
            float r11 = r11 + r16
            float r16 = Vb.M.f23817d
            float r25 = r11 + r16
            long r16 = Rb.C1872a.c(r15)
            r27 = 0
            r28 = 0
            r26 = 0
            r29 = 14
            O0.i r11 = S.O0.j(r24, r25, r26, r27, r28, r29)
            r25 = r12
            r12 = r24
            r4 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r4 = E1.M.f(r15, r4)
            O0.i r4 = S.C2062f1.f(r11, r4)
            r19 = 2
            r11 = r14
            r14 = 0
            r18 = 0
            r55 = r16
            r17 = r15
            r15 = r55
            r13 = r4
            p446w0.C1.a(r13, r14, r15, r17, r18, r19)
            r15 = r17
        L206:
            r4 = 0
            goto L20e
        L208:
            r25 = r12
            r11 = r14
            r12 = r24
            goto L206
        L20e:
            r15.Y(r4)
            r4 = 8
            float r4 = (float) r4
            O0.i r4 = S.C2062f1.f(r12, r4)
            E1.M.c(r4, r15)
            O0.e$b r4 = O0.c.a.f14349k
            S.e$k r13 = S.C2057e.f18731a
            r14 = 48
            S.a1 r4 = S.Y0.a(r13, r4, r15, r14)
            long r9 = r15.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r15.T()
            O0.i r14 = O0.h.c(r12, r15)
            r15.G()
            boolean r7 = r15.f86139S
            if (r7 == 0) goto L23e
            r15.H(r5)
            goto L241
        L23e:
            r15.r()
        L241:
            p506z0.H1.c(r4, r1, r15)
            p506z0.H1.c(r10, r8, r15)
            J3.C1366x.f(r9, r15, r3, r15, r2)
            p506z0.H1.c(r14, r6, r15)
            z0.E1 r4 = Rb.n.f17008c
            java.lang.Object r4 = r15.y(r4)
            bc.l r4 = (p036bc.l) r4
            float r4 = r4.f35817b
            O0.i r4 = S.C2062f1.s(r12, r4)
            r7 = r67
            r34 = r15
            r9 = 0
            Sb.A3 r15 = Sb.C2330z3.d(r9, r7)
            r16 = 0
            r18 = 0
            r14 = 0
            r21 = 0
            r22 = 26
            r20 = r13
            r13 = r4
            r4 = r20
            r20 = r34
            Sb.C2330z3.c(r13, r14, r15, r16, r18, r20, r21, r22)
            float r9 = Vb.M.f23815b
            O0.i r9 = S.C2062f1.n(r12, r9)
            r10 = r3
            r3 = r9
            java.lang.String r9 = r40.a()
            int r13 = r38 >> 9
            r14 = r13 & 112(0x70, float:1.57E-43)
            r14 = r14 | 6
            r15 = r13 & 7168(0x1c00, float:1.0045E-41)
            r14 = r14 | r15
            r15 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r15
            r13 = r13 | r14
            int r14 = r38 << 6
            r15 = 29360128(0x1c00000, float:7.052966E-38)
            r14 = r14 & r15
            r16 = r13 | r14
            int r13 = r25 >> 3
            r17 = r13 & 14
            r24 = r12
            r12 = 0
            r14 = 0
            r13 = r5
            r5 = 0
            r15 = r6
            r6 = 1065353216(0x3f800000, float:1.0)
            r18 = r8
            r8 = 0
            r19 = r11
            r11 = 0
            r20 = r18
            r18 = 2852(0xb24, float:3.997E-42)
            r59 = r2
            r2 = r63
            r63 = r59
            r7 = r64
            r59 = r0
            r65 = r1
            r47 = r4
            r45 = r10
            r69 = r13
            r46 = r15
            r0 = r19
            r44 = r20
            r1 = r24
            r15 = r34
            r4 = r61
            r10 = r62
            r13 = r68
            Sb.G1.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r48 = r6
            r4 = 0
            S.z r0 = S.C2099x.a(r0, r2, r15, r4)
            long r2 = r15.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r15.T()
            O0.i r4 = O0.h.c(r1, r15)
            r15.G()
            boolean r5 = r15.f86139S
            if (r5 == 0) goto L2f8
            r5 = r69
            r15.H(r5)
        L2f5:
            r6 = r65
            goto L2fe
        L2f8:
            r5 = r69
            r15.r()
            goto L2f5
        L2fe:
            p506z0.H1.c(r0, r6, r15)
            r0 = r44
            p506z0.H1.c(r3, r0, r15)
            r7 = r63
            r3 = r45
            J3.C1366x.f(r2, r15, r3, r15, r7)
            r2 = r46
            p506z0.H1.c(r4, r2, r15)
            O0.e$b r4 = O0.c.a.f14348j
            r8 = r47
            r9 = 0
            S.a1 r4 = S.Y0.a(r8, r4, r15, r9)
            long r8 = r15.f86140T
            int r8 = java.lang.Long.hashCode(r8)
            z0.J0 r9 = r15.T()
            O0.i r10 = O0.h.c(r1, r15)
            r15.G()
            boolean r11 = r15.f86139S
            if (r11 == 0) goto L334
            r15.H(r5)
            goto L337
        L334:
            r15.r()
        L337:
            p506z0.H1.c(r4, r6, r15)
            p506z0.H1.c(r9, r0, r15)
            J3.C1366x.f(r8, r15, r3, r15, r7)
            p506z0.H1.c(r10, r2, r15)
            if (r59 == 0) goto L3b3
            r4 = -1556170803(0xffffffffa33eb7cd, float:-1.0338842E-17)
            r15.P(r4)
            java.util.Locale r4 = java.util.Locale.getDefault()
            java.text.NumberFormat r4 = java.text.NumberFormat.getInstance(r4)
            r8 = r59
            java.lang.String r13 = r4.format(r8)
            float r4 = Vb.M.f23816c
            O0.i r4 = S.C2062f1.s(r1, r4)
            m1.o r9 = p252m1.C5435b.f64951a
            S.D1 r10 = new S.D1
            r10.<init>(r9)
            O0.i r14 = r4.d1(r10)
            kotlin.jvm.internal.l.d(r13)
            long r9 = Rb.C1872a.f(r15)
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r15.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35710n
            z1.X r33 = r4.d(r15)
            K1.h r4 = new K1.h
            r11 = 3
            r4.<init>(r11)
            r32 = 0
            r35 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 1
            r31 = 0
            r36 = 24576(0x6000, float:3.4438E-41)
            r37 = 113656(0x1bbf8, float:1.59266E-40)
            r25 = r4
            r34 = r15
            r15 = r9
            p446w0.S5.b(r13, r14, r15, r17, r19, r20, r21, r22, r24, r25, r26, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            r15 = r34
            r4 = 0
            r15.Y(r4)
            goto L3c9
        L3b3:
            r8 = r59
            r4 = 0
            r11 = 3
            r9 = -1555459539(0xffffffffa349922d, float:-1.0927186E-17)
            r15.P(r9)
            float r9 = Vb.M.f23817d
            O0.i r9 = S.C2062f1.s(r1, r9)
            E1.M.c(r9, r15)
            r15.Y(r4)
        L3c9:
            r9 = -881455154(0xffffffffcb760fce, float:-1.6125902E7)
            r15.P(r9)
            r9 = 1
            if (r58 == 0) goto L464
            m1.o r10 = p252m1.C5435b.f64951a
            S.D1 r12 = new S.D1
            r12.<init>(r10)
            r10 = 1065353216(0x3f800000, float:1.0)
            double r13 = (double) r10
            r16 = 0
            int r13 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r13 <= 0) goto L3e3
            goto L3e8
        L3e3:
            java.lang.String r13 = "invalid weight; must be greater than zero"
            T.a.a(r13)
        L3e8:
            S.x0 r13 = new S.x0
            r14 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r16 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r16 <= 0) goto L3f2
            r10 = r14
        L3f2:
            r13.<init>(r10, r9)
            O0.i r10 = r12.d1(r13)
            r12 = r4
            r13 = r5
            long r4 = Rb.C1872a.f(r15)
            z0.E1 r14 = Rb.n.f17010e
            java.lang.Object r14 = r15.y(r14)
            bc.g r14 = (p036bc.g) r14
            g8.a r14 = r14.f35713q
            z1.X r22 = r14.d(r15)
            int r11 = r38 >> 3
            r24 = r11 & 14
            r20 = 0
            r21 = 0
            r11 = r6
            r14 = r7
            r6 = 0
            r16 = r8
            r8 = 0
            r17 = r9
            r9 = 0
            r45 = r3
            r3 = r10
            r10 = 0
            r19 = r11
            r18 = r12
            r11 = 0
            r23 = r13
            r13 = 0
            r25 = r14
            r14 = 0
            r34 = r15
            r26 = r16
            r15 = 0
            r27 = r17
            r17 = 0
            r28 = r18
            r18 = 0
            r29 = r19
            r19 = 2
            r30 = r25
            r25 = 24576(0x6000, float:3.4438E-41)
            r31 = r26
            r26 = 114680(0x1bff8, float:1.60701E-40)
            r44 = r0
            r53 = r2
            r49 = r23
            r0 = r28
            r50 = r29
            r52 = r30
            r43 = r31
            r23 = r34
            r51 = r45
            r2 = r58
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r15 = r23
            goto L473
        L464:
            r44 = r0
            r53 = r2
            r51 = r3
            r0 = r4
            r49 = r5
            r50 = r6
            r52 = r7
            r43 = r8
        L473:
            r15.Y(r0)
            r2 = -881439236(0xffffffffcb764dfc, float:-1.614182E7)
            r15.P(r2)
            r2 = 0
            if (r41 == 0) goto L4f1
            O0.e r4 = O0.c.a.f14339a
            m1.a0 r4 = S.C2076l.d(r4, r0)
            long r5 = r15.f86140T
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r15.T()
            O0.i r7 = O0.h.c(r1, r15)
            r15.G()
            boolean r8 = r15.f86139S
            if (r8 == 0) goto L4a3
            r13 = r49
            r15.H(r13)
        L4a0:
            r11 = r50
            goto L4a7
        L4a3:
            r15.r()
            goto L4a0
        L4a7:
            p506z0.H1.c(r4, r11, r15)
            r4 = r44
            p506z0.H1.c(r6, r4, r15)
            r10 = r51
            r14 = r52
            J3.C1366x.f(r5, r15, r10, r15, r14)
            r4 = r53
            p506z0.H1.c(r7, r4, r15)
            S.q r4 = S.C2086q.f18836a
            r5 = 2131231986(0x7f0804f2, float:1.8080068E38)
            r6 = 54
            b1.d r13 = p411u1.f.b(r5, r15, r6)
            float r5 = r13.f34823c
            float r5 = r5 * r42
            O0.i r5 = S.C2062f1.n(r1, r5)
            O0.e r6 = O0.c.a.f14344f
            O0.i r4 = r4.a(r5, r6)
            float r5 = Sb.C2157a4.f20041c
            r6 = 0
            r7 = 1
            O0.i r4 = S.D0.c(r4, r6, r5, r7)
            long r16 = Rb.C1872a.g(r2, r15, r7)
            r20 = 0
            r14 = 0
            r19 = 48
            r18 = r15
            r15 = r4
            p446w0.R1.c(r13, r14, r15, r16, r18, r19, r20)
            r15 = r18
            r15.Y(r7)
            goto L4f2
        L4f1:
            r7 = 1
        L4f2:
            r15.Y(r0)
            r15.Y(r7)
            r4 = 1020396986(0x3cd205ba, float:0.025637496)
            r15.P(r4)
            if (r39 == 0) goto L558
            if (r43 == 0) goto L507
            float r4 = Vb.M.f23816c
        L504:
            r25 = r4
            goto L50a
        L507:
            float r4 = Vb.M.f23817d
            goto L504
        L50a:
            r27 = 0
            r28 = 0
            r26 = 0
            r29 = 14
            r24 = r1
            O0.i r14 = S.O0.j(r24, r25, r26, r27, r28, r29)
            long r1 = Rb.C1872a.g(r2, r15, r7)
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r15.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35716t
            z1.X r33 = r3.d(r15)
            int r3 = r38 >> 6
            r35 = r3 & 14
            r31 = 0
            r32 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 1
            r36 = 24576(0x6000, float:3.4438E-41)
            r37 = 114680(0x1bff8, float:1.60701E-40)
            r34 = r15
            r13 = r39
            r15 = r1
            p446w0.S5.b(r13, r14, r15, r17, r19, r20, r21, r22, r24, r25, r26, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            r15 = r34
            goto L55a
        L558:
            r13 = r39
        L55a:
            r15.Y(r0)
            r15.Y(r7)
            r15.Y(r7)
            r15.Y(r7)
            r3 = r13
            r9 = r40
            r13 = r41
            r4 = r43
            r7 = r48
        L56f:
            z0.S0 r0 = r15.a0()
            if (r0 == 0) goto L597
            r1 = r0
            Vb.K r0 = new Vb.K
            r2 = r58
            r5 = r61
            r6 = r62
            r8 = r64
            r10 = r66
            r11 = r67
            r12 = r68
            r14 = r71
            r15 = r72
            r16 = r73
            r54 = r1
            r1 = r57
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r1 = r54
            r1.f85921d = r0
        L597:
            return
    }
}
