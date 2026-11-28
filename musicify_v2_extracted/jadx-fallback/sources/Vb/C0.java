package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0 {
    public static final void a(O0.i r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, V0.C2558y r43, float r44, p199j7.a r45, boolean r46, boolean r47, int r48, p308oi.a r49, p506z0.InterfaceC6988n r50, int r51) {
            r1 = r38
            r2 = r39
            r0 = r40
            r3 = r41
            r4 = r46
            r5 = r49
            r6 = r51
            r7 = 1605922731(0x5fb86fab, float:2.6580058E19)
            r8 = r50
            z0.q r12 = r8.i(r7)
            r7 = r6 & 6
            if (r7 != 0) goto L26
            boolean r7 = r12.O(r1)
            if (r7 == 0) goto L23
            r7 = 4
            goto L24
        L23:
            r7 = 2
        L24:
            r7 = r7 | r6
            goto L27
        L26:
            r7 = r6
        L27:
            r8 = r6 & 48
            r9 = 16
            r10 = 32
            if (r8 != 0) goto L39
            boolean r8 = r12.O(r2)
            if (r8 == 0) goto L37
            r8 = r10
            goto L38
        L37:
            r8 = r9
        L38:
            r7 = r7 | r8
        L39:
            r8 = r6 & 384(0x180, float:5.38E-43)
            r11 = 128(0x80, float:1.8E-43)
            if (r8 != 0) goto L4a
            boolean r8 = r12.O(r0)
            if (r8 == 0) goto L48
            r8 = 256(0x100, float:3.59E-43)
            goto L49
        L48:
            r8 = r11
        L49:
            r7 = r7 | r8
        L4a:
            r8 = r6 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L5a
            boolean r8 = r12.O(r3)
            if (r8 == 0) goto L57
            r8 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r8 = 1024(0x400, float:1.435E-42)
        L59:
            r7 = r7 | r8
        L5a:
            r8 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L6d
            r8 = r42
            boolean r14 = r12.O(r8)
            if (r14 == 0) goto L69
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r14 = 8192(0x2000, float:1.148E-41)
        L6b:
            r7 = r7 | r14
            goto L6f
        L6d:
            r8 = r42
        L6f:
            r14 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 & r6
            if (r14 != 0) goto L84
            r14 = r43
            boolean r16 = r12.O(r14)
            if (r16 == 0) goto L7f
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L81
        L7f:
            r16 = 65536(0x10000, float:9.1835E-41)
        L81:
            r7 = r7 | r16
            goto L86
        L84:
            r14 = r43
        L86:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r6 & r16
            r15 = r44
            if (r16 != 0) goto L9b
            boolean r16 = r12.d(r15)
            if (r16 == 0) goto L97
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L99
        L97:
            r16 = 524288(0x80000, float:7.34684E-40)
        L99:
            r7 = r7 | r16
        L9b:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r6 & r16
            r3 = r45
            if (r16 != 0) goto Lb0
            boolean r16 = r12.O(r3)
            if (r16 == 0) goto Lac
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lae
        Lac:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lae:
            r7 = r7 | r16
        Lb0:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r16 = r6 & r16
            if (r16 != 0) goto Lc3
            boolean r16 = r12.c(r4)
            if (r16 == 0) goto Lbf
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc1
        Lbf:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lc1:
            r7 = r7 | r16
        Lc3:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r6 & r16
            r3 = r47
            if (r16 != 0) goto Ld8
            boolean r16 = r12.c(r3)
            if (r16 == 0) goto Ld4
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld6
        Ld4:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        Ld6:
            r7 = r7 | r16
        Ld8:
            r27 = r7
            r7 = r48
            boolean r16 = r12.e(r7)
            if (r16 == 0) goto Le3
            r9 = r10
        Le3:
            r10 = 6
            r9 = r9 | r10
            boolean r16 = r12.C(r5)
            if (r16 == 0) goto Led
            r11 = 256(0x100, float:3.59E-43)
        Led:
            r9 = r9 | r11
            r11 = 306783379(0x12492493, float:6.34695E-28)
            r11 = r27 & r11
            r10 = 306783378(0x12492492, float:6.3469493E-28)
            if (r11 != r10) goto L10b
            r10 = r9 & 147(0x93, float:2.06E-43)
            r11 = 146(0x92, float:2.05E-43)
            if (r10 != r11) goto L10b
            boolean r10 = r12.j()
            if (r10 != 0) goto L105
            goto L10b
        L105:
            r12.I()
            r1 = r5
            goto L441
        L10b:
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r11 = S.C2062f1.e(r1, r10)
            S.e$l r10 = S.C2057e.f18733c
            O0.e$a r13 = O0.c.a.f14350m
            r3 = 0
            S.z r10 = S.C2099x.a(r10, r13, r12, r3)
            long r3 = r12.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r12.T()
            O0.i r11 = O0.h.c(r11, r12)
            o1.g$a r19 = p291o1.InterfaceC5563g.f66765I
            r19.getClass()
            r19 = r13
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r0 = r12.f86139S
            if (r0 == 0) goto L13c
            r12.H(r13)
            goto L13f
        L13c:
            r12.r()
        L13f:
            o1.g$a$c r0 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r0, r12)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r10, r12)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r3)
            r20 = r13
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r13, r12)
            r11 = -1055266995(0xffffffffc119e74d, float:-9.61897)
            r12.P(r11)
            O0.i$a r28 = O0.i.a.f14365a
            if (r46 == 0) goto L1a0
            float r11 = Vb.D0.f23744c
            float r21 = Vb.D0.f23745d
            float r29 = r11 + r21
            r21 = r10
            long r10 = Rb.C1872a.c(r12)
            r31 = 0
            r32 = 0
            r30 = 0
            r33 = 14
            O0.i r22 = S.O0.j(r28, r29, r30, r31, r32, r33)
            r6 = r28
            r1 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r1 = E1.M.f(r12, r1)
            r23 = r13
            r13 = 6
            r14 = 0
            r7 = r9
            r35 = r19
            r2 = r21
            r8 = r22
            r5 = r23
            r25 = 6
            r9 = r1
            r1 = r20
            p446w0.C1.a(r8, r9, r10, r12, r13, r14)
        L19e:
            r8 = 0
            goto L1ac
        L1a0:
            r7 = r9
            r2 = r10
            r5 = r13
            r35 = r19
            r1 = r20
            r6 = r28
            r25 = 6
            goto L19e
        L1ac:
            r12.Y(r8)
            float r9 = Vb.D0.f23742a
            r10 = 0
            r11 = 2
            O0.i r9 = S.C2062f1.h(r6, r9, r10, r11)
            float r13 = Vb.D0.f23743b
            r14 = 1
            O0.i r9 = S.O0.h(r9, r10, r13, r14)
            O0.e$b r13 = O0.c.a.f14348j
            S.e$k r8 = S.C2057e.f18731a
            r10 = 48
            S.a1 r8 = S.Y0.a(r8, r13, r12, r10)
            long r14 = r12.f86140T
            int r13 = java.lang.Long.hashCode(r14)
            z0.J0 r14 = r12.T()
            O0.i r9 = O0.h.c(r9, r12)
            r12.G()
            boolean r15 = r12.f86139S
            if (r15 == 0) goto L1e1
            r12.H(r1)
            goto L1e4
        L1e1:
            r12.r()
        L1e4:
            p506z0.H1.c(r8, r0, r12)
            p506z0.H1.c(r14, r2, r12)
            J3.C1366x.f(r13, r12, r4, r12, r3)
            p506z0.H1.c(r9, r5, r12)
            float r8 = Vb.D0.f23744c
            r9 = r8
            O0.i r8 = S.C2062f1.n(r6, r9)
            java.lang.String r14 = r45.a()
            z0.E1 r13 = Rb.n.f17011f
            java.lang.Object r13 = r12.y(r13)
            bc.f r13 = (p036bc.f) r13
            a0.g r13 = r13.f35681f
            int r15 = r27 >> 9
            r16 = r15 & 112(0x70, float:1.57E-43)
            r16 = r16 | 6
            r10 = r15 & 7168(0x1c00, float:1.0045E-41)
            r10 = r16 | r10
            int r16 = r27 << 6
            r18 = 29360128(0x1c00000, float:7.052966E-38)
            r16 = r16 & r18
            r21 = r10 | r16
            int r10 = r7 >> 3
            r22 = r10 & 14
            r10 = 1
            r17 = 0
            r19 = 0
            r16 = r10
            r10 = 0
            r23 = r12
            r12 = r13
            r13 = 0
            r18 = r16
            r16 = 0
            r20 = r23
            r23 = 2852(0xb24, float:3.997E-42)
            r11 = r44
            r29 = r6
            r50 = r7
            r36 = r9
            r31 = r15
            r6 = r18
            r7 = 0
            r24 = 0
            r9 = r42
            r15 = r43
            r18 = r48
            Sb.G1.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r12 = r20
            r8 = 1065353216(0x3f800000, float:1.0)
            double r9 = (double) r8
            r13 = 0
            int r9 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r9 <= 0) goto L253
            goto L258
        L253:
            java.lang.String r9 = "invalid weight; must be greater than zero"
            T.a.a(r9)
        L258:
            S.x0 r9 = new S.x0
            r9.<init>(r8, r6)
            r8 = r36
            r11 = 2
            O0.i r8 = S.C2062f1.h(r9, r8, r7, r11)
            float r9 = Vb.D0.f23745d
            O0.i r7 = S.O0.h(r8, r9, r7, r11)
            S.e$c r8 = S.C2057e.f18735e
            r9 = r25
            r10 = r35
            S.z r8 = S.C2099x.a(r8, r10, r12, r9)
            long r9 = r12.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r12.T()
            O0.i r7 = O0.h.c(r7, r12)
            r12.G()
            boolean r11 = r12.f86139S
            if (r11 == 0) goto L28d
            r12.H(r1)
            goto L290
        L28d:
            r12.r()
        L290:
            p506z0.H1.c(r8, r0, r12)
            p506z0.H1.c(r10, r2, r12)
            J3.C1366x.f(r9, r12, r4, r12, r3)
            p506z0.H1.c(r7, r5, r12)
            r0 = 901004706(0x35b43da2, float:1.3428983E-6)
            r12.P(r0)
            r0 = 0
            if (r39 == 0) goto L2f4
            long r4 = Rb.C1872a.g(r0, r12, r6)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r12.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35690C
            z1.X r22 = r2.d(r12)
            int r2 = r27 >> 3
            r2 = r2 & 14
            r20 = 0
            r21 = 0
            r3 = 0
            r10 = r6
            r6 = 0
            r8 = 0
            r9 = 0
            r18 = r10
            r10 = 0
            r23 = r12
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 2
            r19 = r18
            r18 = 0
            r25 = r19
            r19 = 1
            r26 = r25
            r25 = 24960(0x6180, float:3.4976E-41)
            r30 = r26
            r26 = 110586(0x1affa, float:1.54964E-40)
            r1 = r49
            r37 = r50
            r0 = r24
            r24 = r2
            r2 = r39
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r12 = r23
            goto L2fa
        L2f4:
            r1 = r49
            r37 = r50
            r0 = r24
        L2fa:
            r12.Y(r0)
            r2 = 901017304(0x35b46ed8, float:1.3443305E-6)
            r12.P(r2)
            if (r40 == 0) goto L33f
            long r7 = Rb.C1872a.f(r12)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r12.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35716t
            z1.X r4 = r2.d(r12)
            r23 = r12
            long r11 = Rb.C1872a.d(r23)
            long r9 = Rb.C1872a.e(r23)
            int r2 = r27 >> 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            r3 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r27 & r3
            r17 = r2 | r3
            r13 = 0
            r15 = 0
            r2 = 0
            r5 = 2
            r6 = 0
            r18 = 1297(0x511, float:1.817E-42)
            r3 = r40
            r14 = r47
            r16 = r23
            Xb.f.a(r2, r3, r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r17, r18)
            r12 = r16
        L33f:
            r12.Y(r0)
            r2 = 901033438(0x35b4adde, float:1.3461647E-6)
            r12.P(r2)
            if (r41 == 0) goto L386
            r2 = 1
            r3 = 0
            long r5 = Rb.C1872a.g(r3, r12, r2)
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r12.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.w
            z1.X r22 = r3.d(r12)
            r24 = r31 & 14
            r20 = 0
            r21 = 0
            r3 = 0
            r4 = r5
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r23 = r12
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 2
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 110586(0x1affa, float:1.54964E-40)
            r2 = r41
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r12 = r23
        L386:
            r12.Y(r0)
            r2 = 1
            r12.Y(r2)
            r3 = 450437046(0x1ad91fb6, float:8.980033E-23)
            r12.P(r3)
            if (r1 == 0) goto L413
            r3 = 2132017745(0x7f140251, float:1.9673777E38)
            java.lang.String r3 = O1.q.s(r12, r3)
            r4 = 450443542(0x1ad93916, float:8.9841324E-23)
            r12.P(r4)
            java.lang.Object r4 = r12.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r5) goto L3ae
            Q.l r4 = J3.C1344j.c(r12)
        L3ae:
            Q.k r4 = (Q.k) r4
            r12.Y(r0)
            r6 = 450446930(0x1ad94652, float:8.9862705E-23)
            r12.P(r6)
            r7 = r37
            r6 = r7 & 896(0x380, float:1.256E-42)
            r7 = 256(0x100, float:3.59E-43)
            if (r6 != r7) goto L3c3
            r6 = r2
            goto L3c4
        L3c3:
            r6 = r0
        L3c4:
            java.lang.Object r7 = r12.A()
            if (r6 != 0) goto L3cc
            if (r7 != r5) goto L3d5
        L3cc:
            Vb.z0 r7 = new Vb.z0
            r6 = 0
            r7.<init>(r6, r1)
            r12.t(r7)
        L3d5:
            r33 = r7
            oi.a r33 = (p308oi.a) r33
            r12.Y(r0)
            r31 = 0
            r32 = 0
            r30 = 0
            r34 = 28
            r28 = r29
            r29 = r4
            O0.i r4 = K.U.b(r28, r29, r30, r31, r32, r33, r34)
            r6 = 450450161(0x1ad952f1, float:8.9883096E-23)
            r12.P(r6)
            boolean r6 = r12.O(r3)
            java.lang.Object r7 = r12.A()
            if (r6 != 0) goto L3fe
            if (r7 != r5) goto L407
        L3fe:
            Vb.A0 r7 = new Vb.A0
            r5 = 0
            r7.<init>(r3, r5)
            r12.t(r7)
        L407:
            oi.l r7 = (p308oi.l) r7
            r12.Y(r0)
            O0.i r28 = p447w1.v.b(r4, r0, r7)
        L410:
            r3 = r28
            goto L416
        L413:
            r28 = r29
            goto L410
        L416:
            r12.Y(r0)
            S.r1 r0 = new S.r1
            r0.<init>()
            O0.i r10 = r0.d1(r3)
            r0 = 2131231938(0x7f0804c2, float:1.8079971E38)
            r3 = 54
            b1.d r8 = p411u1.f.b(r0, r12, r3)
            r3 = 0
            long r3 = Rb.C1872a.g(r3, r12, r2)
            r15 = 0
            r9 = 0
            r14 = 48
            r13 = r12
            r11 = r3
            p446w0.R1.c(r8, r9, r10, r11, r13, r14, r15)
            r12 = r13
            r12.Y(r2)
            r12.Y(r2)
        L441:
            z0.S0 r14 = r12.a0()
            if (r14 == 0) goto L467
            Vb.B0 r0 = new Vb.B0
            r2 = r39
            r3 = r40
            r4 = r41
            r5 = r42
            r6 = r43
            r7 = r44
            r8 = r45
            r9 = r46
            r10 = r47
            r11 = r48
            r13 = r51
            r12 = r1
            r1 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.f85921d = r0
        L467:
            return
    }
}
