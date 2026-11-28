package Vb;

/* JADX INFO: renamed from: Vb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2564b {
    public static final void a(O0.i r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, V0.C2558y r42, boolean r43, p199j7.a r44, int r45, boolean r46, p003a0.g r47, Vb.I r48, p507z1.X r49, int r50, p506z0.InterfaceC6988n r51, int r52, int r53) {
            r1 = r38
            r3 = r40
            r0 = r52
            r2 = r53
            r4 = -1349662398(0xffffffffaf8dc942, float:-2.5790753E-10)
            r5 = r51
            z0.q r4 = r5.i(r4)
            r5 = r0 & 6
            if (r5 != 0) goto L20
            boolean r5 = r4.O(r1)
            if (r5 == 0) goto L1d
            r5 = 4
            goto L1e
        L1d:
            r5 = 2
        L1e:
            r5 = r5 | r0
            goto L21
        L20:
            r5 = r0
        L21:
            r8 = r2 & 2
            if (r8 == 0) goto L2a
            r5 = r5 | 48
        L27:
            r9 = r39
            goto L3c
        L2a:
            r9 = r0 & 48
            if (r9 != 0) goto L27
            r9 = r39
            boolean r10 = r4.O(r9)
            if (r10 == 0) goto L39
            r10 = 32
            goto L3b
        L39:
            r10 = 16
        L3b:
            r5 = r5 | r10
        L3c:
            r10 = r0 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L4c
            boolean r10 = r4.O(r3)
            if (r10 == 0) goto L49
            r10 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r10 = 128(0x80, float:1.8E-43)
        L4b:
            r5 = r5 | r10
        L4c:
            r10 = r0 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L5f
            r10 = r41
            boolean r11 = r4.O(r10)
            if (r11 == 0) goto L5b
            r11 = 2048(0x800, float:2.87E-42)
            goto L5d
        L5b:
            r11 = 1024(0x400, float:1.435E-42)
        L5d:
            r5 = r5 | r11
            goto L61
        L5f:
            r10 = r41
        L61:
            r11 = r0 & 24576(0x6000, float:3.4438E-41)
            r12 = r42
            if (r11 != 0) goto L73
            boolean r11 = r4.O(r12)
            if (r11 == 0) goto L70
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L72
        L70:
            r11 = 8192(0x2000, float:1.148E-41)
        L72:
            r5 = r5 | r11
        L73:
            r11 = r2 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r11 == 0) goto L7d
            r5 = r5 | r13
        L7a:
            r13 = r43
            goto L8e
        L7d:
            r13 = r13 & r0
            if (r13 != 0) goto L7a
            r13 = r43
            boolean r14 = r4.c(r13)
            if (r14 == 0) goto L8b
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L8d
        L8b:
            r14 = 65536(0x10000, float:9.1835E-41)
        L8d:
            r5 = r5 | r14
        L8e:
            r14 = 1572864(0x180000, float:2.204052E-39)
            r5 = r5 | r14
            r14 = 12582912(0xc00000, float:1.7632415E-38)
            r14 = r14 & r0
            r15 = r45
            if (r14 != 0) goto La4
            boolean r14 = r4.e(r15)
            if (r14 == 0) goto La1
            r14 = 8388608(0x800000, float:1.1754944E-38)
            goto La3
        La1:
            r14 = 4194304(0x400000, float:5.877472E-39)
        La3:
            r5 = r5 | r14
        La4:
            r14 = r2 & 256(0x100, float:3.59E-43)
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            if (r14 == 0) goto Laf
            r5 = r5 | r16
            r6 = r46
            goto Lc2
        Laf:
            r16 = r0 & r16
            r6 = r46
            if (r16 != 0) goto Lc2
            boolean r16 = r4.c(r6)
            if (r16 == 0) goto Lbe
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc0
        Lbe:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lc0:
            r5 = r5 | r16
        Lc2:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r0 & r16
            if (r16 != 0) goto Lcc
            r16 = 268435456(0x10000000, float:2.524355E-29)
            r5 = r5 | r16
        Lcc:
            r7 = r2 & 1024(0x400, float:1.435E-42)
            if (r7 != 0) goto Lda
            r7 = r48
            boolean r17 = r4.O(r7)
            if (r17 == 0) goto Ldc
            r0 = 4
            goto Ldd
        Lda:
            r7 = r48
        Ldc:
            r0 = 2
        Ldd:
            r0 = r0 | 144(0x90, float:2.02E-43)
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r5 & r17
            r51 = r5
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r5) goto L10a
            r0 = r0 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r0 != r3) goto L10a
            boolean r0 = r4.j()
            if (r0 != 0) goto Lf8
            goto L10a
        Lf8:
            r4.I()
            r10 = r47
            r12 = r49
            r5 = r4
            r11 = r7
            r2 = r9
            r7 = r44
            r9 = r6
            r6 = r13
            r13 = r50
            goto L2eb
        L10a:
            r4.z0()
            r0 = r52 & 1
            r3 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r5 = 0
            if (r0 == 0) goto L12f
            boolean r0 = r4.g0()
            if (r0 == 0) goto L11c
            goto L12f
        L11c:
            r4.I()
            r0 = r51 & r3
            r30 = r44
            r31 = r49
            r32 = r50
            r33 = r0
            r0 = r9
            r9 = r47
        L12c:
            r3 = r6
            r10 = r13
            goto L189
        L12f:
            if (r8 == 0) goto L133
            r0 = 0
            goto L134
        L133:
            r0 = r9
        L134:
            if (r11 == 0) goto L137
            r13 = 1
        L137:
            j7.a r8 = p199j7.a.SPECIFIC_RECTANGLE
            if (r14 == 0) goto L13c
            r6 = r5
        L13c:
            a0.g r9 = p003a0.h.f28635a
            r3 = r51 & r3
            r11 = r2 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L148
            Vb.I r7 = Vb.J.a(r4)
        L148:
            if (r0 != 0) goto L162
            r11 = 966801386(0x39a037ea, float:3.0559237E-4)
            r4.P(r11)
            z0.E1 r11 = Rb.n.f17010e
            java.lang.Object r11 = r4.y(r11)
            bc.g r11 = (p036bc.g) r11
            g8.a r11 = r11.f35716t
            z1.X r11 = r11.d(r4)
            r4.Y(r5)
            goto L179
        L162:
            r11 = 966875910(0x39a15b06, float:3.077613E-4)
            r4.P(r11)
            z0.E1 r11 = Rb.n.f17010e
            java.lang.Object r11 = r4.y(r11)
            bc.g r11 = (p036bc.g) r11
            g8.a r11 = r11.f35717u
            z1.X r11 = r11.d(r4)
            r4.Y(r5)
        L179:
            if (r0 != 0) goto L17e
            r16 = 2
            goto L180
        L17e:
            r16 = 1
        L180:
            r33 = r3
            r30 = r8
            r31 = r11
            r32 = r16
            goto L12c
        L189:
            r4.Z()
            O0.e$a r6 = O0.c.a.f14351n
            S.e$l r8 = S.C2057e.f18733c
            r11 = 48
            S.z r6 = S.C2099x.a(r8, r6, r4, r11)
            long r13 = r4.f86140T
            int r8 = java.lang.Long.hashCode(r13)
            z0.J0 r13 = r4.T()
            O0.i r14 = O0.h.c(r1, r4)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r4.G()
            boolean r11 = r4.f86139S
            if (r11 == 0) goto L1b6
            r4.H(r5)
            goto L1b9
        L1b6:
            r4.r()
        L1b9:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r5, r4)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r13, r5, r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r5, r4)
            java.lang.String r11 = r30.a()
            int r5 = r33 >> 6
            r5 = r5 & 112(0x70, float:1.57E-43)
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            r6 = 458752(0x70000, float:6.42848E-40)
            r6 = r33 & r6
            r5 = r5 | r6
            int r6 = r33 << 9
            r8 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r6 & r8
            r18 = r5 | r6
            int r5 = r33 >> 21
            r19 = r5 & 14
            r14 = 0
            r16 = 0
            r5 = 0
            r6 = r7
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r13 = 0
            r20 = 2821(0xb05, float:3.953E-42)
            r17 = r4
            r2 = r6
            r4 = 1
            r21 = 48
            r6 = r41
            Sb.G1.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r34 = r9
            r35 = r10
            r5 = r17
            r6 = 1979676410(0x75ff76fa, float:6.476801E32)
            r5.P(r6)
            O0.i$a r7 = O0.i.a.f14365a
            if (r0 == 0) goto L276
            float r9 = Vb.C2566c.f23863a
            float r11 = Vb.C2566c.f23864b
            r8 = 0
            r10 = 0
            r12 = 5
            O0.i r6 = S.O0.j(r7, r8, r9, r10, r11, r12)
            r9 = r7
            long r7 = r2.f23785b
            z0.E1 r10 = Rb.n.f17010e
            java.lang.Object r10 = r5.y(r10)
            bc.g r10 = (p036bc.g) r10
            g8.a r10 = r10.f35690C
            z1.X r25 = r10.d(r5)
            int r10 = r33 >> 3
            r10 = r10 & 14
            r27 = r10 | 48
            r23 = 0
            r24 = 0
            r11 = r9
            r9 = 0
            r12 = r11
            r11 = 0
            r13 = r12
            r12 = 0
            r14 = r13
            r13 = 0
            r16 = r14
            r14 = 0
            r17 = r16
            r16 = 0
            r18 = r17
            r17 = 0
            r20 = r18
            r18 = 0
            r21 = r20
            r20 = 0
            r22 = r21
            r21 = 0
            r26 = r22
            r22 = 0
            r28 = 0
            r29 = 131064(0x1fff8, float:1.8366E-40)
            r37 = r5
            r5 = r0
            r0 = r26
            r26 = r37
            p446w0.S5.b(r5, r6, r7, r9, r11, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r19 = r5
            r5 = r26
        L274:
            r6 = 0
            goto L27a
        L276:
            r19 = r0
            r0 = r7
            goto L274
        L27a:
            r5.Y(r6)
            r6 = 1979691421(0x75ffb19d, float:6.482608E32)
            r5.P(r6)
            if (r40 == 0) goto L2ce
            r6 = 1979692110(0x75ffb44e, float:6.4828746E32)
            r5.P(r6)
            if (r19 != 0) goto L296
            float r6 = Vb.C2566c.f23865c
            O0.i r0 = S.C2062f1.f(r0, r6)
            E1.M.c(r0, r5)
        L296:
            r6 = 0
            r5.Y(r6)
            long r9 = r2.f23787d
            K1.h r15 = new K1.h
            r0 = 3
            r15.<init>(r0)
            int r0 = r33 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r7 = 234881024(0xe000000, float:1.5777218E-30)
            r7 = r33 & r7
            r17 = r0 | r7
            r11 = 0
            r14 = 0
            r0 = 0
            long r7 = r2.f23784a
            r18 = 641(0x281, float:8.98E-43)
            r13 = r6
            r6 = r32
            r21 = r2
            r16 = r5
            r4 = r31
            r5 = r32
            r2 = r0
            r0 = r13
            r13 = r3
            r3 = r40
            Xb.f.a(r2, r3, r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r17, r18)
            r37 = r16
            r16 = r5
            r5 = r37
            goto L2d6
        L2ce:
            r21 = r2
            r13 = r3
            r4 = r31
            r16 = r32
            r0 = 0
        L2d6:
            r5.Y(r0)
            r0 = 1
            r5.Y(r0)
            r12 = r4
            r9 = r13
            r13 = r16
            r2 = r19
            r11 = r21
            r7 = r30
            r10 = r34
            r6 = r35
        L2eb:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto L309
            r3 = r0
            Vb.a r0 = new Vb.a
            r4 = r41
            r5 = r42
            r8 = r45
            r14 = r52
            r15 = r53
            r36 = r3
            r3 = r40
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r3 = r36
            r3.f85921d = r0
        L309:
            return
    }
}
