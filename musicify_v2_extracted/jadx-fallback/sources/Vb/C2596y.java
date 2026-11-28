package Vb;

/* JADX INFO: renamed from: Vb.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2596y {
    public static final void a(O0.i r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, V0.C2558y r38, float r39, p199j7.a r40, boolean r41, boolean r42, int r43, boolean r44, p506z0.InterfaceC6988n r45, int r46) {
            r1 = r34
            r3 = r35
            r0 = r36
            r2 = r41
            r4 = r44
            r5 = r46
            r6 = 684221978(0x28c8661a, float:2.224874E-14)
            r7 = r45
            z0.q r12 = r7.i(r6)
            r6 = r5 & 6
            r7 = 4
            if (r6 != 0) goto L25
            boolean r6 = r12.O(r1)
            if (r6 == 0) goto L22
            r6 = r7
            goto L23
        L22:
            r6 = 2
        L23:
            r6 = r6 | r5
            goto L26
        L25:
            r6 = r5
        L26:
            r8 = r5 & 48
            r9 = 16
            r10 = 32
            if (r8 != 0) goto L38
            boolean r8 = r12.O(r3)
            if (r8 == 0) goto L36
            r8 = r10
            goto L37
        L36:
            r8 = r9
        L37:
            r6 = r6 | r8
        L38:
            r8 = r5 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L48
            boolean r8 = r12.O(r0)
            if (r8 == 0) goto L45
            r8 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r8 = 128(0x80, float:1.8E-43)
        L47:
            r6 = r6 | r8
        L48:
            r8 = r5 & 3072(0xc00, float:4.305E-42)
            r14 = r37
            if (r8 != 0) goto L5a
            boolean r8 = r12.O(r14)
            if (r8 == 0) goto L57
            r8 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r8 = 1024(0x400, float:1.435E-42)
        L59:
            r6 = r6 | r8
        L5a:
            r8 = r5 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L6d
            r8 = r38
            boolean r11 = r12.O(r8)
            if (r11 == 0) goto L69
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r11 = 8192(0x2000, float:1.148E-41)
        L6b:
            r6 = r6 | r11
            goto L6f
        L6d:
            r8 = r38
        L6f:
            r11 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 & r5
            if (r11 != 0) goto L83
            r11 = r39
            boolean r13 = r12.d(r11)
            if (r13 == 0) goto L7f
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L81
        L7f:
            r13 = 65536(0x10000, float:9.1835E-41)
        L81:
            r6 = r6 | r13
            goto L85
        L83:
            r11 = r39
        L85:
            r13 = 1572864(0x180000, float:2.204052E-39)
            r13 = r13 & r5
            if (r13 != 0) goto L9a
            r13 = r40
            boolean r16 = r12.O(r13)
            if (r16 == 0) goto L95
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L97
        L95:
            r16 = 524288(0x80000, float:7.34684E-40)
        L97:
            r6 = r6 | r16
            goto L9c
        L9a:
            r13 = r40
        L9c:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r5 & r16
            if (r16 != 0) goto Laf
            boolean r16 = r12.c(r2)
            if (r16 == 0) goto Lab
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lad
        Lab:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lad:
            r6 = r6 | r16
        Laf:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r16 = r5 & r16
            r14 = r42
            if (r16 != 0) goto Lc4
            boolean r16 = r12.c(r14)
            if (r16 == 0) goto Lc0
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc2
        Lc0:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lc2:
            r6 = r6 | r16
        Lc4:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r6 = r6 | r16
            r14 = r43
            boolean r16 = r12.e(r14)
            if (r16 == 0) goto Ld1
            goto Ld2
        Ld1:
            r7 = 2
        Ld2:
            boolean r16 = r12.c(r4)
            if (r16 == 0) goto Ld9
            r9 = r10
        Ld9:
            r16 = r7 | r9
            r7 = 306783379(0x12492493, float:6.34695E-28)
            r7 = r7 & r6
            r9 = 306783378(0x12492492, float:6.3469493E-28)
            if (r7 != r9) goto Lf7
            r7 = r16 & 19
            r9 = 18
            if (r7 != r9) goto Lf7
            boolean r7 = r12.j()
            if (r7 != 0) goto Lf1
            goto Lf7
        Lf1:
            r12.I()
            r11 = r12
            goto L37c
        Lf7:
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r9 = S.C2062f1.e(r1, r7)
            S.e$l r10 = S.C2057e.f18733c
            O0.e$a r14 = O0.c.a.f14350m
            r2 = 0
            S.z r7 = S.C2099x.a(r10, r14, r12, r2)
            long r2 = r12.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r12.T()
            O0.i r9 = O0.h.c(r9, r12)
            o1.g$a r17 = p291o1.InterfaceC5563g.f66765I
            r17.getClass()
            r17 = r14
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r15 = r12.f86139S
            if (r15 == 0) goto L128
            r12.H(r14)
            goto L12b
        L128:
            r12.r()
        L12b:
            o1.g$a$c r15 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r15, r12)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r7, r12)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r2)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r13, r12)
            r9 = -1738636613(0xffffffff985e82bb, float:-2.875883E-24)
            r12.P(r9)
            O0.i$a r24 = O0.i.a.f14365a
            if (r41 == 0) goto L19b
            z0.E1 r9 = Rb.n.f17008c
            java.lang.Object r19 = r12.y(r9)
            r0 = r19
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35817b
            float r19 = Vb.C2597z.f24105c
            float r0 = r0 + r19
            float r19 = Vb.C2597z.f24106d
            float r25 = r0 + r19
            long r19 = Rb.C1872a.c(r12)
            java.lang.Object r0 = r12.y(r9)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35817b
            r26 = 0
            r28 = 0
            r29 = 10
            r27 = r0
            O0.i r0 = S.O0.j(r24, r25, r26, r27, r28, r29)
            r9 = 2131165680(0x7f0701f0, float:1.7945584E38)
            float r9 = E1.M.f(r12, r9)
            r11 = r12
            r12 = 0
            r21 = r13
            r13 = 0
            r1 = r7
            r7 = r0
            r0 = r1
            r8 = r9
            r30 = r10
            r9 = r19
            r1 = r21
            r4 = r24
            p446w0.C1.a(r7, r8, r9, r11, r12, r13)
        L199:
            r7 = 0
            goto L1a3
        L19b:
            r0 = r7
            r30 = r10
            r11 = r12
            r1 = r13
            r4 = r24
            goto L199
        L1a3:
            r11.Y(r7)
            float r7 = Vb.C2597z.f24103a
            r8 = 0
            r9 = 2
            O0.i r7 = S.C2062f1.h(r4, r7, r8, r9)
            float r10 = Vb.C2597z.f24104b
            r12 = 1
            O0.i r7 = S.O0.h(r7, r8, r10, r12)
            O0.e$b r10 = O0.c.a.f14349k
            S.e$k r13 = S.C2057e.f18731a
            r8 = 48
            S.a1 r8 = S.Y0.a(r13, r10, r11, r8)
            long r9 = r11.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r11.T()
            O0.i r7 = O0.h.c(r7, r11)
            r11.G()
            boolean r12 = r11.f86139S
            if (r12 == 0) goto L1d8
            r11.H(r14)
            goto L1db
        L1d8:
            r11.r()
        L1db:
            p506z0.H1.c(r8, r15, r11)
            p506z0.H1.c(r10, r0, r11)
            J3.C1366x.f(r9, r11, r3, r11, r2)
            p506z0.H1.c(r7, r1, r11)
            z0.E1 r7 = Rb.n.f17008c
            java.lang.Object r7 = r11.y(r7)
            bc.l r7 = (p036bc.l) r7
            float r7 = r7.f35817b
            O0.i r7 = S.C2062f1.s(r4, r7)
            if (r44 == 0) goto L1fa
            r8 = 1065353216(0x3f800000, float:1.0)
            goto L1fb
        L1fa:
            r8 = 0
        L1fb:
            O0.i r9 = R6.b.d(r7, r8)
            r7 = 2131232384(0x7f080680, float:1.8080876E38)
            r8 = 54
            b1.d r7 = p411u1.f.b(r7, r11, r8)
            r12 = r11
            long r10 = Rb.C1872a.e(r12)
            r20 = r14
            r14 = 0
            r21 = r8
            r8 = 0
            r22 = 2
            r13 = 48
            r31 = r17
            r32 = r20
            r5 = 1
            p446w0.R1.c(r7, r8, r9, r10, r12, r13, r14)
            r11 = r12
            float r7 = Vb.C2597z.f24105c
            O0.i r7 = S.C2062f1.n(r4, r7)
            java.lang.String r13 = r40.a()
            z0.E1 r4 = Rb.n.f17011f
            java.lang.Object r4 = r11.y(r4)
            bc.f r4 = (p036bc.f) r4
            a0.g r4 = r4.f35681f
            int r8 = r6 >> 6
            r9 = r8 & 112(0x70, float:1.57E-43)
            r9 = r9 | 6
            r10 = r8 & 7168(0x1c00, float:1.0045E-41)
            r9 = r9 | r10
            int r10 = r6 << 9
            r12 = 29360128(0x1c00000, float:7.052966E-38)
            r10 = r10 & r12
            r20 = r9 | r10
            r21 = r16 & 14
            r16 = 0
            r18 = 0
            r9 = 0
            r12 = 0
            r10 = r15
            r15 = 0
            r14 = r22
            r22 = 2852(0xb24, float:3.997E-42)
            r17 = r43
            r24 = r8
            r33 = r10
            r19 = r11
            r8 = r37
            r10 = r39
            r11 = r4
            r4 = r14
            r14 = r38
            Sb.G1.a(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r11 = r19
            r7 = 1065353216(0x3f800000, float:1.0)
            double r8 = (double) r7
            r12 = 0
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 <= 0) goto L271
            goto L276
        L271:
            java.lang.String r8 = "invalid weight; must be greater than zero"
            T.a.a(r8)
        L276:
            S.x0 r8 = new S.x0
            r8.<init>(r7, r5)
            float r7 = Vb.C2597z.f24106d
            r9 = 0
            O0.i r4 = S.O0.h(r8, r7, r9, r4)
            r7 = r30
            r8 = r31
            r9 = 0
            S.z r7 = S.C2099x.a(r7, r8, r11, r9)
            long r12 = r11.f86140T
            int r8 = java.lang.Long.hashCode(r12)
            z0.J0 r10 = r11.T()
            O0.i r4 = O0.h.c(r4, r11)
            r11.G()
            boolean r12 = r11.f86139S
            if (r12 == 0) goto L2a8
            r12 = r32
            r11.H(r12)
        L2a5:
            r12 = r33
            goto L2ac
        L2a8:
            r11.r()
            goto L2a5
        L2ac:
            p506z0.H1.c(r7, r12, r11)
            p506z0.H1.c(r10, r0, r11)
            J3.C1366x.f(r8, r11, r3, r11, r2)
            p506z0.H1.c(r4, r1, r11)
            r0 = -946749551(0xffffffffc791bf91, float:-74623.13)
            r11.P(r0)
            if (r35 == 0) goto L2fe
            long r7 = Rb.C1872a.f(r11)
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r11.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35716t
            z1.X r4 = r0.d(r11)
            r19 = r11
            long r11 = Rb.C1872a.d(r19)
            r0 = r6 & 112(0x70, float:1.57E-43)
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            int r1 = r6 << 3
            r2 = 1879048192(0x70000000, float:1.5845633E29)
            r1 = r1 & r2
            r17 = r0 | r1
            r13 = 0
            r15 = 0
            r2 = 0
            r0 = r5
            r5 = 2
            r6 = 0
            r23 = r9
            r9 = 0
            r18 = 1361(0x551, float:1.907E-42)
            r3 = r35
            r14 = r42
            r1 = r0
            r16 = r19
            r0 = r23
            Xb.f.a(r2, r3, r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r17, r18)
            r11 = r16
            goto L300
        L2fe:
            r1 = r5
            r0 = r9
        L300:
            r11.Y(r0)
            r2 = -946735463(0xffffffffc791f699, float:-74733.195)
            r11.P(r2)
            r2 = 0
            if (r36 == 0) goto L356
            long r4 = Rb.C1872a.g(r2, r11, r1)
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r6 = r11.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.w
            z1.X r22 = r6.d(r11)
            r24 = r24 & 14
            r20 = 0
            r21 = 0
            r6 = r2
            r3 = 0
            r8 = r6
            r6 = 0
            r9 = r8
            r8 = 0
            r12 = r9
            r9 = 0
            r10 = 0
            r19 = r11
            r13 = r12
            r11 = 0
            r14 = r13
            r13 = 0
            r15 = r14
            r14 = 0
            r17 = r15
            r15 = 0
            r25 = r17
            r17 = 2
            r18 = 0
            r23 = r19
            r19 = 2
            r26 = r25
            r25 = 24960(0x6180, float:3.4976E-41)
            r27 = r26
            r26 = 110586(0x1affa, float:1.54964E-40)
            r2 = r36
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r11 = r23
        L356:
            r11.Y(r0)
            r11.Y(r1)
            r0 = 2131231987(0x7f0804f3, float:1.808007E38)
            r2 = 54
            b1.d r7 = p411u1.f.b(r0, r11, r2)
            r8 = 0
            long r2 = Rb.C1872a.g(r8, r11, r1)
            r8 = 0
            r9 = 0
            r13 = 48
            r14 = 4
            r12 = r11
            r10 = r2
            p446w0.R1.c(r7, r8, r9, r10, r12, r13, r14)
            r11 = r12
            r11.Y(r1)
            r11.Y(r1)
        L37c:
            z0.S0 r13 = r11.a0()
            if (r13 == 0) goto L3a1
            Vb.x r0 = new Vb.x
            r1 = r34
            r2 = r35
            r3 = r36
            r4 = r37
            r5 = r38
            r6 = r39
            r7 = r40
            r8 = r41
            r9 = r42
            r10 = r43
            r11 = r44
            r12 = r46
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L3a1:
            return
    }
}
