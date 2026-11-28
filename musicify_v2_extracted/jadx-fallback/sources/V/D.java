package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {
    public static final void a(O0.i r39, V.Z r40, V.Q r41, S.T0 r42, O.C r43, boolean r44, K.X0 r45, S.C2057e.m r46, S.C2057e.InterfaceC0196e r47, p308oi.l r48, p506z0.InterfaceC6988n r49, int r50, int r51) {
            r1 = r39
            r3 = r40
            r6 = r41
            r4 = r42
            r0 = r44
            r7 = r46
            r8 = r47
            r12 = r48
            r13 = r50
            r14 = 1
            r15 = 0
            r2 = 708740370(0x2a3e8512, float:1.6921558E-13)
            r5 = r49
            z0.q r2 = r5.i(r2)
            r5 = r13 & 6
            if (r5 != 0) goto L2c
            boolean r5 = r2.O(r1)
            if (r5 == 0) goto L29
            r5 = 4
            goto L2a
        L29:
            r5 = 2
        L2a:
            r5 = r5 | r13
            goto L2d
        L2c:
            r5 = r13
        L2d:
            r11 = r13 & 48
            r16 = 16
            if (r11 != 0) goto L3f
            boolean r11 = r2.O(r3)
            if (r11 == 0) goto L3c
            r11 = 32
            goto L3e
        L3c:
            r11 = r16
        L3e:
            r5 = r5 | r11
        L3f:
            r11 = r13 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L58
            r11 = r13 & 512(0x200, float:7.17E-43)
            if (r11 != 0) goto L4c
            boolean r11 = r2.O(r6)
            goto L50
        L4c:
            boolean r11 = r2.C(r6)
        L50:
            if (r11 == 0) goto L55
            r11 = 256(0x100, float:3.59E-43)
            goto L57
        L55:
            r11 = 128(0x80, float:1.8E-43)
        L57:
            r5 = r5 | r11
        L58:
            r11 = r13 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L68
            boolean r11 = r2.O(r4)
            if (r11 == 0) goto L65
            r11 = 2048(0x800, float:2.87E-42)
            goto L67
        L65:
            r11 = 1024(0x400, float:1.435E-42)
        L67:
            r5 = r5 | r11
        L68:
            r11 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L78
            boolean r11 = r2.c(r15)
            if (r11 == 0) goto L75
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L77
        L75:
            r11 = 8192(0x2000, float:1.148E-41)
        L77:
            r5 = r5 | r11
        L78:
            r11 = 196608(0x30000, float:2.75506E-40)
            r18 = r13 & r11
            r19 = r11
            if (r18 != 0) goto L8d
            boolean r18 = r2.c(r14)
            if (r18 == 0) goto L89
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L8b
        L89:
            r18 = 65536(0x10000, float:9.1835E-41)
        L8b:
            r5 = r5 | r18
        L8d:
            r18 = 1572864(0x180000, float:2.204052E-39)
            r20 = r13 & r18
            r21 = r14
            r14 = r43
            if (r20 != 0) goto La4
            boolean r22 = r2.O(r14)
            if (r22 == 0) goto La0
            r22 = 1048576(0x100000, float:1.469368E-39)
            goto La2
        La0:
            r22 = 524288(0x80000, float:7.34684E-40)
        La2:
            r5 = r5 | r22
        La4:
            r22 = 12582912(0xc00000, float:1.7632415E-38)
            r23 = r13 & r22
            if (r23 != 0) goto Lb7
            boolean r23 = r2.c(r0)
            if (r23 == 0) goto Lb3
            r23 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb5
        Lb3:
            r23 = 4194304(0x400000, float:5.877472E-39)
        Lb5:
            r5 = r5 | r23
        Lb7:
            r23 = 100663296(0x6000000, float:2.4074124E-35)
            r23 = r13 & r23
            r11 = r45
            if (r23 != 0) goto Lcc
            boolean r24 = r2.O(r11)
            if (r24 == 0) goto Lc8
            r24 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lca
        Lc8:
            r24 = 33554432(0x2000000, float:9.403955E-38)
        Lca:
            r5 = r5 | r24
        Lcc:
            r24 = 805306368(0x30000000, float:4.656613E-10)
            r24 = r13 & r24
            if (r24 != 0) goto Ldf
            boolean r24 = r2.O(r7)
            if (r24 == 0) goto Ldb
            r24 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ldd
        Ldb:
            r24 = 268435456(0x10000000, float:2.524355E-29)
        Ldd:
            r5 = r5 | r24
        Ldf:
            r24 = r51 & 6
            if (r24 != 0) goto Lf1
            boolean r24 = r2.O(r8)
            if (r24 == 0) goto Lec
            r24 = 4
            goto Lee
        Lec:
            r24 = 2
        Lee:
            r24 = r51 | r24
            goto Lf3
        Lf1:
            r24 = r51
        Lf3:
            r25 = r51 & 48
            if (r25 != 0) goto L101
            boolean r25 = r2.C(r12)
            if (r25 == 0) goto Lff
            r16 = 32
        Lff:
            r24 = r24 | r16
        L101:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r9 = r5 & r16
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            r10 = 18
            if (r9 != r15) goto L114
            r9 = r24 & 19
            if (r9 == r10) goto L112
            goto L114
        L112:
            r9 = 0
            goto L116
        L114:
            r9 = r21
        L116:
            r15 = r5 & 1
            boolean r9 = r2.s(r15, r9)
            if (r9 == 0) goto L36c
            r2.z0()
            r9 = r13 & 1
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 == 0) goto L131
            boolean r9 = r2.g0()
            if (r9 == 0) goto L12e
            goto L131
        L12e:
            r2.I()
        L131:
            r2.Z()
            int r26 = r5 >> 3
            r27 = r26 & 14
            r9 = r24 & 112(0x70, float:1.57E-43)
            r9 = r27 | r9
            r28 = r10
            z0.t0 r10 = C4.f.j(r12, r2)
            r29 = r9 & 14
            r30 = r5
            r5 = r29 ^ 6
            r29 = r9
            r9 = 4
            if (r5 <= r9) goto L153
            boolean r5 = r2.O(r3)
            if (r5 != 0) goto L157
        L153:
            r5 = r29 & 6
            if (r5 != r9) goto L15a
        L157:
            r5 = r21
            goto L15b
        L15a:
            r5 = 0
        L15b:
            java.lang.Object r9 = r2.A()
            if (r5 != 0) goto L163
            if (r9 != r15) goto L18a
        L163:
            z0.a1 r5 = p506z0.C6955a1.f85997a
            V.s r9 = new V.s
            r11 = 0
            r9.<init>(r10, r11)
            z0.M r9 = C4.f.g(r9, r5)
            V.t r10 = new V.t
            r10.<init>(r9, r11, r3)
            z0.M r32 = C4.f.g(r10, r5)
            V.u r31 = new V.u
            java.lang.Class<z0.D1> r33 = p506z0.D1.class
            java.lang.String r34 = "value"
            java.lang.String r35 = "getValue()Ljava/lang/Object;"
            r36 = 0
            r31.<init>(r32, r33, r34, r35, r36)
            r9 = r31
            r2.t(r9)
        L18a:
            r5 = r9
            vi.m r5 = (p445vi.m) r5
            int r9 = r30 >> 9
            r9 = r9 & 112(0x70, float:1.57E-43)
            r9 = r27 | r9
            r10 = r9 & 14
            r10 = r10 ^ 6
            r11 = 4
            if (r10 <= r11) goto L1a0
            boolean r10 = r2.O(r3)
            if (r10 != 0) goto L1a4
        L1a0:
            r10 = r9 & 6
            if (r10 != r11) goto L1a7
        L1a4:
            r10 = r21
            goto L1a8
        L1a7:
            r10 = 0
        L1a8:
            r25 = r9 & 112(0x70, float:1.57E-43)
            r11 = r25 ^ 48
            r25 = r5
            r5 = 32
            if (r11 <= r5) goto L1b9
            r11 = 0
            boolean r17 = r2.c(r11)
            if (r17 != 0) goto L1bd
        L1b9:
            r9 = r9 & 48
            if (r9 != r5) goto L1c0
        L1bd:
            r5 = r21
            goto L1c1
        L1c0:
            r5 = 0
        L1c1:
            r5 = r5 | r10
            java.lang.Object r9 = r2.A()
            if (r5 != 0) goto L1ca
            if (r9 != r15) goto L1d2
        L1ca:
            V.d0 r9 = new V.d0
            r9.<init>(r3)
            r2.t(r9)
        L1d2:
            V.d0 r9 = (V.d0) r9
            java.lang.Object r5 = r2.A()
            if (r5 != r15) goto L1e4
            z0.S r5 = p506z0.V.f85954a
            ei.e r5 = r2.p()
            z0.e1 r5 = I.B0.f(r5, r2)
        L1e4:
            Nj.G r5 = (Nj.G) r5
            z0.E1 r10 = p312p1.C5675o0.f67965g
            java.lang.Object r10 = r2.y(r10)
            V0.I r10 = (V0.I) r10
            z0.T r11 = p312p1.C5675o0.f67979v
            java.lang.Object r11 = r2.y(r11)
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L1ff
            W.K0$a r11 = W.K0.f24423a
            goto L200
        L1ff:
            r11 = 0
        L200:
            r31 = 524272(0x7fff0, float:7.34662E-40)
            r31 = r30 & r31
            int r24 = r24 << 18
            r28 = 3670016(0x380000, float:5.142788E-39)
            r24 = r24 & r28
            r24 = r31 | r24
            int r30 = r30 >> 6
            r31 = 29360128(0x1c00000, float:7.052966E-38)
            r30 = r30 & r31
            r32 = r5
            r5 = r24 | r30
            r24 = r5 & 112(0x70, float:1.57E-43)
            r30 = r9
            r9 = r24 ^ 48
            r24 = r11
            r11 = 32
            if (r9 <= r11) goto L229
            boolean r9 = r2.O(r3)
            if (r9 != 0) goto L22d
        L229:
            r9 = r5 & 48
            if (r9 != r11) goto L230
        L22d:
            r9 = r21
            goto L231
        L230:
            r9 = 0
        L231:
            r11 = r5 & 896(0x380, float:1.256E-42)
            r11 = r11 ^ 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r11 <= r3) goto L23f
            boolean r11 = r2.O(r6)
            if (r11 != 0) goto L243
        L23f:
            r11 = r5 & 384(0x180, float:5.38E-43)
            if (r11 != r3) goto L246
        L243:
            r3 = r21
            goto L247
        L246:
            r3 = 0
        L247:
            r3 = r3 | r9
            r9 = r5 & 7168(0x1c00, float:1.0045E-41)
            r9 = r9 ^ 3072(0xc00, float:4.305E-42)
            r11 = 2048(0x800, float:2.87E-42)
            if (r9 <= r11) goto L256
            boolean r9 = r2.O(r4)
            if (r9 != 0) goto L25a
        L256:
            r9 = r5 & 3072(0xc00, float:4.305E-42)
            if (r9 != r11) goto L25d
        L25a:
            r9 = r21
            goto L25e
        L25d:
            r9 = 0
        L25e:
            r3 = r3 | r9
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r5
            r9 = r9 ^ 24576(0x6000, float:3.4438E-41)
            r11 = 16384(0x4000, float:2.2959E-41)
            if (r9 <= r11) goto L270
            r9 = 0
            boolean r17 = r2.c(r9)
            if (r17 != 0) goto L274
        L270:
            r9 = r5 & 24576(0x6000, float:3.4438E-41)
            if (r9 != r11) goto L277
        L274:
            r11 = r21
            goto L278
        L277:
            r11 = 0
        L278:
            r3 = r3 | r11
            r9 = 458752(0x70000, float:6.42848E-40)
            r9 = r9 & r5
            r9 = r9 ^ r19
            r11 = 131072(0x20000, float:1.83671E-40)
            if (r9 <= r11) goto L28a
            r9 = r21
            boolean r17 = r2.c(r9)
            if (r17 != 0) goto L28e
        L28a:
            r9 = r5 & r19
            if (r9 != r11) goto L290
        L28e:
            r11 = 1
            goto L291
        L290:
            r11 = 0
        L291:
            r3 = r3 | r11
            r9 = r5 & r28
            r9 = r9 ^ r18
            r11 = 1048576(0x100000, float:1.469368E-39)
            if (r9 <= r11) goto L2a0
            boolean r9 = r2.O(r8)
            if (r9 != 0) goto L2a4
        L2a0:
            r9 = r5 & r18
            if (r9 != r11) goto L2a6
        L2a4:
            r11 = 1
            goto L2a7
        L2a6:
            r11 = 0
        L2a7:
            r3 = r3 | r11
            r9 = r5 & r31
            r9 = r9 ^ r22
            r11 = 8388608(0x800000, float:1.1754944E-38)
            if (r9 <= r11) goto L2b6
            boolean r9 = r2.O(r7)
            if (r9 != 0) goto L2ba
        L2b6:
            r5 = r5 & r22
            if (r5 != r11) goto L2bc
        L2ba:
            r11 = 1
            goto L2bd
        L2bc:
            r11 = 0
        L2bd:
            r3 = r3 | r11
            boolean r5 = r2.O(r10)
            r3 = r3 | r5
            java.lang.Object r5 = r2.A()
            if (r3 != 0) goto L2cb
            if (r5 != r15) goto L2cd
        L2cb:
            r3 = r2
            goto L2d8
        L2cd:
            r3 = r40
            r12 = r2
            r10 = r25
            r37 = r30
            r13 = 4
            r21 = 1
            goto L2f0
        L2d8:
            V.C r2 = new V.C
            r12 = r3
            r11 = r24
            r5 = r25
            r37 = r30
            r9 = r32
            r13 = 4
            r21 = 1
            r3 = r40
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r10 = r5
            r12.t(r2)
            r5 = r2
        L2f0:
            r11 = r5
            W.V r11 = (W.V) r11
            O.D0 r4 = O.D0.Vertical
            if (r0 == 0) goto L32b
            r2 = 27281635(0x1a048e3, float:5.8879305E-38)
            r12.P(r2)
            r2 = r27 ^ 6
            if (r2 <= r13) goto L307
            boolean r2 = r12.O(r3)
            if (r2 != 0) goto L30e
        L307:
            r2 = r26 & 6
            if (r2 != r13) goto L30c
            goto L30e
        L30c:
            r21 = 0
        L30e:
            java.lang.Object r2 = r12.A()
            if (r21 != 0) goto L316
            if (r2 != r15) goto L31e
        L316:
            V.e r2 = new V.e
            r2.<init>(r3)
            r12.t(r2)
        L31e:
            V.e r2 = (V.C2514e) r2
            W.k r5 = r3.f23092n
            O0.i r2 = W.C2653m.a(r2, r5, r4)
            r9 = 0
            r12.Y(r9)
            goto L337
        L32b:
            r9 = 0
            r2 = 27577840(0x1a4cdf0, float:6.053959E-38)
            r12.P(r2)
            r12.Y(r9)
            O0.i$a r2 = O0.i.a.f14365a
        L337:
            V.X r5 = r3.f23090k
            O0.i r5 = r1.d1(r5)
            W.c r6 = r3.l
            O0.i r5 = r5.d1(r6)
            r9 = r37
            O0.i r5 = W.p0.a(r5, r10, r9, r4, r0)
            O0.i r2 = r5.d1(r2)
            W.A<V.I> r5 = r3.f23091m
            O0.i r5 = r5.f24353k
            O0.i r2 = r2.d1(r5)
            r9 = 0
            Q.l r8 = r3.f23085f
            r5 = r45
            r6 = r0
            r7 = r14
            O0.i r4 = K.r1.a(r2, r3, r4, r5, r6, r7, r8, r9)
            r2 = r3
            r8 = 0
            W.f0 r5 = r2.f23093o
            r3 = r10
            r6 = r11
            r7 = r12
            W.U.a(r3, r4, r5, r6, r7, r8)
            r3 = r7
            goto L374
        L36c:
            r38 = r3
            r3 = r2
            r2 = r38
            r3.I()
        L374:
            z0.S0 r13 = r3.a0()
            if (r13 == 0) goto L395
            V.y r0 = new V.y
            r3 = r41
            r4 = r42
            r5 = r43
            r6 = r44
            r7 = r45
            r8 = r46
            r9 = r47
            r10 = r48
            r11 = r50
            r12 = r51
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L395:
            return
    }
}
