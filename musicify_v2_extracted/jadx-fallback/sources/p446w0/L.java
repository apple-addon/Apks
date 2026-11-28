package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {
    public static final void a(p308oi.a r30, O0.i r31, boolean r32, V0.f0 r33, p446w0.B r34, p446w0.F r35, K.M r36, S.T0 r37, Q.k r38, p308oi.q r39, p506z0.InterfaceC6988n r40, int r41, int r42) {
            r10 = r39
            r11 = r41
            r12 = r42
            r0 = 128(0x80, float:1.8E-43)
            r2 = 2
            r3 = 4
            r7 = -1310015664(0xffffffffb1eabf50, float:-6.832046E-9)
            r8 = r40
            z0.q r7 = r8.i(r7)
            r8 = r11 & 6
            r13 = r30
            if (r8 != 0) goto L24
            boolean r8 = r7.C(r13)
            if (r8 == 0) goto L21
            r8 = r3
            goto L22
        L21:
            r8 = r2
        L22:
            r8 = r8 | r11
            goto L25
        L24:
            r8 = r11
        L25:
            r2 = r2 & r12
            if (r2 == 0) goto L2d
            r8 = r8 | 48
        L2a:
            r9 = r31
            goto L3f
        L2d:
            r9 = r11 & 48
            if (r9 != 0) goto L2a
            r9 = r31
            boolean r14 = r7.O(r9)
            if (r14 == 0) goto L3c
            r14 = 32
            goto L3e
        L3c:
            r14 = 16
        L3e:
            r8 = r8 | r14
        L3f:
            r14 = r12 & 4
            if (r14 == 0) goto L48
            r8 = r8 | 384(0x180, float:5.38E-43)
        L45:
            r15 = r32
            goto L5b
        L48:
            r15 = r11 & 384(0x180, float:5.38E-43)
            if (r15 != 0) goto L45
            r15 = r32
            boolean r16 = r7.c(r15)
            if (r16 == 0) goto L57
            r16 = 256(0x100, float:3.59E-43)
            goto L59
        L57:
            r16 = r0
        L59:
            r8 = r8 | r16
        L5b:
            r16 = 16
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L77
            r5 = r12 & 8
            if (r5 != 0) goto L70
            r5 = r33
            boolean r17 = r7.O(r5)
            if (r17 == 0) goto L72
            r17 = 2048(0x800, float:2.87E-42)
            goto L74
        L70:
            r5 = r33
        L72:
            r17 = 1024(0x400, float:1.435E-42)
        L74:
            r8 = r8 | r17
            goto L79
        L77:
            r5 = r33
        L79:
            r17 = 32
            r6 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L95
            r6 = r12 & 16
            if (r6 != 0) goto L8e
            r6 = r34
            boolean r18 = r7.O(r6)
            if (r18 == 0) goto L90
            r18 = 16384(0x4000, float:2.2959E-41)
            goto L92
        L8e:
            r6 = r34
        L90:
            r18 = 8192(0x2000, float:1.148E-41)
        L92:
            r8 = r8 | r18
            goto L97
        L95:
            r6 = r34
        L97:
            r18 = 196608(0x30000, float:2.75506E-40)
            r18 = r11 & r18
            if (r18 != 0) goto Lb5
            r18 = r12 & 32
            r4 = r35
            if (r18 != 0) goto Lae
            r18 = 1
            boolean r19 = r7.O(r4)
            if (r19 == 0) goto Lb0
            r19 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lae:
            r18 = 1
        Lb0:
            r19 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r8 = r8 | r19
            goto Lb9
        Lb5:
            r4 = r35
            r18 = 1
        Lb9:
            r19 = r12 & 64
            r20 = 1572864(0x180000, float:2.204052E-39)
            if (r19 == 0) goto Lc4
            r8 = r8 | r20
            r3 = r36
            goto Ld7
        Lc4:
            r20 = r11 & r20
            r3 = r36
            if (r20 != 0) goto Ld7
            boolean r21 = r7.O(r3)
            if (r21 == 0) goto Ld3
            r21 = 1048576(0x100000, float:1.469368E-39)
            goto Ld5
        Ld3:
            r21 = 524288(0x80000, float:7.34684E-40)
        Ld5:
            r8 = r8 | r21
        Ld7:
            r0 = r0 & r12
            r21 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le3
            r8 = r8 | r21
        Lde:
            r22 = r0
            r0 = 256(0x100, float:3.59E-43)
            goto Lf7
        Le3:
            r21 = r11 & r21
            r1 = r37
            if (r21 != 0) goto Lde
            boolean r22 = r7.O(r1)
            if (r22 == 0) goto Lf2
            r22 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf4
        Lf2:
            r22 = 4194304(0x400000, float:5.877472E-39)
        Lf4:
            r8 = r8 | r22
            goto Lde
        Lf7:
            r1 = r12 & 256(0x100, float:3.59E-43)
            r0 = 100663296(0x6000000, float:2.4074124E-35)
            if (r1 == 0) goto L101
            r8 = r8 | r0
        Lfe:
            r0 = r38
            goto L113
        L101:
            r0 = r0 & r11
            if (r0 != 0) goto Lfe
            r0 = r38
            boolean r23 = r7.O(r0)
            if (r23 == 0) goto L10f
            r23 = 67108864(0x4000000, float:1.5046328E-36)
            goto L111
        L10f:
            r23 = 33554432(0x2000000, float:9.403955E-38)
        L111:
            r8 = r8 | r23
        L113:
            r23 = 805306368(0x30000000, float:4.656613E-10)
            r23 = r11 & r23
            if (r23 != 0) goto L126
            boolean r23 = r7.C(r10)
            if (r23 == 0) goto L122
            r23 = 536870912(0x20000000, float:1.0842022E-19)
            goto L124
        L122:
            r23 = 268435456(0x10000000, float:2.524355E-29)
        L124:
            r8 = r8 | r23
        L126:
            r23 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r8 & r23
            r23 = r1
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            r40 = r2
            r2 = 0
            if (r0 == r1) goto L138
            r0 = r18
            goto L139
        L138:
            r0 = r2
        L139:
            r1 = r8 & 1
            boolean r0 = r7.s(r1, r0)
            if (r0 == 0) goto L364
            r7.z0()
            r0 = r11 & 1
            r24 = -458753(0xfffffffffff8ffff, float:NaN)
            r25 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L173
            boolean r0 = r7.g0()
            if (r0 == 0) goto L155
            goto L173
        L155:
            r7.I()
            r0 = r12 & 8
            if (r0 == 0) goto L15e
            r8 = r8 & (-7169(0xffffffffffffe3ff, float:NaN))
        L15e:
            r0 = r12 & 16
            if (r0 == 0) goto L164
            r8 = r8 & r25
        L164:
            r0 = r12 & 32
            if (r0 == 0) goto L16a
            r8 = r8 & r24
        L16a:
            r0 = r37
            r22 = r3
            r16 = r5
        L170:
            r3 = r38
            goto L1c0
        L173:
            if (r40 == 0) goto L178
            O0.i$a r0 = O0.i.a.f14365a
            r9 = r0
        L178:
            if (r14 == 0) goto L17c
            r15 = r18
        L17c:
            r0 = r12 & 8
            if (r0 == 0) goto L18b
            S.T0 r0 = p446w0.C.f78010a
            y0.J r0 = p486y0.C6888h.f84546b
            V0.f0 r0 = p446w0.C6391d4.b(r0, r7)
            r8 = r8 & (-7169(0xffffffffffffe3ff, float:NaN))
            r5 = r0
        L18b:
            r0 = r12 & 16
            if (r0 == 0) goto L1a0
            S.T0 r0 = p446w0.C.f78010a
            z0.E1 r0 = p446w0.C6478q0.f79637a
            java.lang.Object r0 = r7.y(r0)
            w0.o0 r0 = (p446w0.C6464o0) r0
            w0.B r0 = p446w0.C.c(r0)
            r8 = r8 & r25
            r6 = r0
        L1a0:
            r0 = r12 & 32
            if (r0 == 0) goto L1af
            r0 = 31
            r4 = 0
            w0.F r0 = p446w0.C.b(r4, r0)
            r4 = r8 & r24
            r8 = r4
            r4 = r0
        L1af:
            if (r19 == 0) goto L1b2
            r3 = 0
        L1b2:
            if (r22 == 0) goto L1b7
            S.T0 r0 = p446w0.C.f78010a
            goto L1b9
        L1b7:
            r0 = r37
        L1b9:
            r22 = r3
            r16 = r5
            if (r23 == 0) goto L170
            r3 = 0
        L1c0:
            r7.Z()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L1dd
            r14 = 1691738187(0x64d5e04b, float:3.1562548E22)
            r7.P(r14)
            java.lang.Object r14 = r7.A()
            if (r14 != r5) goto L1d7
            Q.l r14 = J3.C1344j.c(r7)
        L1d7:
            Q.k r14 = (Q.k) r14
            r7.Y(r2)
            goto L1e7
        L1dd:
            r14 = -499617780(0xffffffffe238700c, float:-8.505687E20)
            r7.P(r14)
            r7.Y(r2)
            r14 = r3
        L1e7:
            if (r15 == 0) goto L1ec
            long r1 = r6.f77968a
            goto L1ee
        L1ec:
            long r1 = r6.f77970c
        L1ee:
            r23 = r1
            if (r15 == 0) goto L1f5
            long r1 = r6.f77969b
            goto L1f7
        L1f5:
            long r1 = r6.f77971d
        L1f7:
            r38 = r3
            if (r4 != 0) goto L210
            r3 = 1691921830(0x64d8ada6, float:3.1976075E22)
            r7.P(r3)
            r3 = 0
            r7.Y(r3)
            r29 = r0
            r28 = r6
            r25 = r8
            r19 = r14
            r0 = 0
            goto L303
        L210:
            r3 = -499611205(0xffffffffe23889bb, float:-8.5103136E20)
            r7.P(r3)
            int r3 = r8 >> 6
            r3 = r3 & 14
            r31 = r3
            int r3 = r8 >> 9
            r3 = r3 & 896(0x380, float:1.256E-42)
            r3 = r31 | r3
            r28 = r6
            java.lang.Object r6 = r7.A()
            if (r6 != r5) goto L232
            M0.q r6 = new M0.q
            r6.<init>()
            r7.t(r6)
        L232:
            M0.q r6 = (M0.q) r6
            boolean r19 = r7.O(r14)
            java.lang.Object r11 = r7.A()
            if (r19 != 0) goto L240
            if (r11 != r5) goto L249
        L240:
            w0.D r11 = new w0.D
            r12 = 0
            r11.<init>(r14, r6, r12)
            r7.t(r11)
        L249:
            oi.p r11 = (p308oi.p) r11
            p506z0.V.g(r14, r11, r7)
            java.lang.Object r6 = p042bi.v.m0(r6)
            Q.j r6 = (Q.j) r6
            if (r15 != 0) goto L259
            float r11 = r4.f78133e
            goto L270
        L259:
            boolean r11 = r6 instanceof Q.m.b
            if (r11 == 0) goto L260
            float r11 = r4.f78130b
            goto L270
        L260:
            boolean r11 = r6 instanceof Q.g
            if (r11 == 0) goto L267
            float r11 = r4.f78132d
            goto L270
        L267:
            boolean r11 = r6 instanceof Q.d
            if (r11 == 0) goto L26e
            float r11 = r4.f78131c
            goto L270
        L26e:
            float r11 = r4.f78129a
        L270:
            java.lang.Object r12 = r7.A()
            if (r12 != r5) goto L28f
            I.c r12 = new I.c
            O1.f r13 = new O1.f
            r13.<init>(r11)
            r19 = r14
            I.T0 r14 = I.i1.f6770c
            r25 = r8
            r8 = 12
            r29 = r0
            r0 = 0
            r12.<init>(r13, r14, r0, r8)
            r7.t(r12)
            goto L295
        L28f:
            r29 = r0
            r25 = r8
            r19 = r14
        L295:
            I.c r12 = (I.C1231c) r12
            O1.f r0 = new O1.f
            r0.<init>(r11)
            boolean r8 = r7.C(r12)
            boolean r13 = r7.d(r11)
            r8 = r8 | r13
            r13 = r3 & 14
            r13 = r13 ^ 6
            r14 = 4
            if (r13 <= r14) goto L2b2
            boolean r13 = r7.c(r15)
            if (r13 != 0) goto L2b6
        L2b2:
            r13 = r3 & 6
            if (r13 != r14) goto L2b9
        L2b6:
            r13 = r18
            goto L2ba
        L2b9:
            r13 = 0
        L2ba:
            r8 = r8 | r13
            r13 = r3 & 896(0x380, float:1.256E-42)
            r13 = r13 ^ 384(0x180, float:5.38E-43)
            r14 = 256(0x100, float:3.59E-43)
            if (r13 <= r14) goto L2c9
            boolean r13 = r7.O(r4)
            if (r13 != 0) goto L2cd
        L2c9:
            r3 = r3 & 384(0x180, float:5.38E-43)
            if (r3 != r14) goto L2d0
        L2cd:
            r3 = r18
            goto L2d1
        L2d0:
            r3 = 0
        L2d1:
            r3 = r3 | r8
            boolean r8 = r7.C(r6)
            r3 = r3 | r8
            java.lang.Object r8 = r7.A()
            if (r3 != 0) goto L2df
            if (r8 != r5) goto L2f8
        L2df:
            w0.E r3 = new w0.E
            r8 = 0
            r31 = r3
            r35 = r4
            r36 = r6
            r37 = r8
            r33 = r11
            r32 = r12
            r34 = r15
            r31.<init>(r32, r33, r34, r35, r36, r37)
            r8 = r31
            r7.t(r8)
        L2f8:
            oi.p r8 = (p308oi.p) r8
            p506z0.V.g(r0, r8, r7)
            I.n<T, V extends I.s> r0 = r12.f6717c
            r3 = 0
            r7.Y(r3)
        L303:
            if (r0 == 0) goto L312
            z0.C0 r0 = r0.f6803b
            java.lang.Object r0 = r0.getValue()
            O1.f r0 = (O1.f) r0
            float r0 = r0.f14397a
        L30f:
            r21 = r0
            goto L315
        L312:
            r3 = 0
            float r0 = (float) r3
            goto L30f
        L315:
            java.lang.Object r0 = r7.A()
            if (r0 != r5) goto L324
            O.p0 r0 = new O.p0
            r3 = 7
            r0.<init>(r3)
            r7.t(r0)
        L324:
            oi.l r0 = (p308oi.l) r0
            r3 = 0
            O0.i r14 = p447w1.v.b(r9, r3, r0)
            w0.K r0 = new w0.K
            r3 = r29
            r0.<init>(r1, r3, r10)
            r5 = -535639973(0xffffffffe012c85b, float:-4.2307215E19)
            r6 = r18
            H0.h r0 = H0.i.c(r5, r6, r0, r7)
            r8 = r25
            r5 = r8 & 8078(0x1f8e, float:1.132E-41)
            r6 = 234881024(0xe000000, float:1.5777218E-30)
            int r8 = r8 << 6
            r6 = r6 & r8
            r26 = r5 | r6
            r27 = 64
            r13 = r30
            r25 = r7
            r17 = r23
            r24 = r0
            r23 = r19
            r19 = r1
            p446w0.C6455m5.c(r13, r14, r15, r16, r17, r19, r21, r22, r23, r24, r25, r26, r27)
            r8 = r3
            r6 = r4
            r4 = r16
            r7 = r22
            r5 = r28
        L35f:
            r2 = r9
            r3 = r15
            r9 = r38
            goto L371
        L364:
            r25 = r7
            r25.I()
            r2 = r6
            r6 = r4
            r4 = r5
            r5 = r2
            r8 = r37
            r7 = r3
            goto L35f
        L371:
            z0.S0 r13 = r25.a0()
            if (r13 == 0) goto L384
            w0.H r0 = new w0.H
            r1 = r30
            r11 = r41
            r12 = r42
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L384:
            return
    }

    public static final void b(p308oi.a r14, O0.i r15, boolean r16, V0.f0 r17, p446w0.B r18, K.M r19, S.T0 r20, Q.k r21, H0.h r22, p506z0.InterfaceC6988n r23, int r24) {
            r0 = 399974542(0x17d7208e, float:1.3902267E-24)
            r1 = r23
            z0.q r11 = r1.i(r0)
            boolean r0 = r11.C(r14)
            if (r0 == 0) goto L11
            r0 = 4
            goto L12
        L11:
            r0 = 2
        L12:
            r0 = r24 | r0
            boolean r3 = r11.O(r15)
            if (r3 == 0) goto L1d
            r3 = 32
            goto L1f
        L1d:
            r3 = 16
        L1f:
            r0 = r0 | r3
            r0 = r0 | 384(0x180, float:5.38E-43)
            r4 = r17
            boolean r3 = r11.O(r4)
            if (r3 == 0) goto L2d
            r3 = 2048(0x800, float:2.87E-42)
            goto L2f
        L2d:
            r3 = 1024(0x400, float:1.435E-42)
        L2f:
            r0 = r0 | r3
            r5 = r18
            boolean r3 = r11.O(r5)
            if (r3 == 0) goto L3b
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L3d
        L3b:
            r3 = 8192(0x2000, float:1.148E-41)
        L3d:
            r0 = r0 | r3
            r3 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 | r3
            r6 = r19
            boolean r3 = r11.O(r6)
            if (r3 == 0) goto L4c
            r3 = 1048576(0x100000, float:1.469368E-39)
            goto L4e
        L4c:
            r3 = 524288(0x80000, float:7.34684E-40)
        L4e:
            r0 = r0 | r3
            r3 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r3 & r0
            r7 = 306783378(0x12492492, float:6.3469493E-28)
            r8 = 1
            if (r3 == r7) goto L5b
            r3 = r8
            goto L5c
        L5b:
            r3 = 0
        L5c:
            r7 = r0 & 1
            boolean r3 = r11.s(r7, r3)
            if (r3 == 0) goto L91
            r11.z0()
            r3 = r24 & 1
            if (r3 == 0) goto L78
            boolean r3 = r11.g0()
            if (r3 == 0) goto L72
            goto L78
        L72:
            r11.I()
            r3 = r16
            goto L79
        L78:
            r3 = r8
        L79:
            r11.Z()
            r7 = 2147483646(0x7ffffffe, float:NaN)
            r12 = r0 & r7
            r13 = 0
            r6 = 0
            r1 = r14
            r2 = r15
            r7 = r19
            r8 = r20
            r9 = r21
            r10 = r22
            a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto L96
        L91:
            r11.I()
            r3 = r16
        L96:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto Lb3
            w0.G r0 = new w0.G
            r1 = r14
            r2 = r15
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        Lb3:
            return
    }

    public static final void c(p308oi.a r22, O0.i r23, boolean r24, V0.f0 r25, p446w0.B r26, S.T0 r27, p308oi.q r28, p506z0.InterfaceC6988n r29, int r30, int r31) {
            r8 = r30
            r0 = 2
            r1 = 1
            r2 = 16
            r3 = -1061374109(0xffffffffc0bcb763, float:-5.897386)
            r4 = r29
            z0.q r3 = r4.i(r3)
            r4 = r8 & 6
            r9 = r22
            if (r4 != 0) goto L20
            boolean r4 = r3.C(r9)
            if (r4 == 0) goto L1d
            r4 = 4
            goto L1e
        L1d:
            r4 = r0
        L1e:
            r4 = r4 | r8
            goto L21
        L20:
            r4 = r8
        L21:
            r0 = r31 & 2
            if (r0 == 0) goto L2a
            r4 = r4 | 48
        L27:
            r5 = r23
            goto L3b
        L2a:
            r5 = r8 & 48
            if (r5 != 0) goto L27
            r5 = r23
            boolean r6 = r3.O(r5)
            if (r6 == 0) goto L39
            r6 = 32
            goto L3a
        L39:
            r6 = r2
        L3a:
            r4 = r4 | r6
        L3b:
            r6 = r4 | 384(0x180, float:5.38E-43)
            r7 = r8 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L43
            r6 = r4 | 1408(0x580, float:1.973E-42)
        L43:
            r4 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L5c
            r4 = r31 & 16
            if (r4 != 0) goto L56
            r4 = r26
            boolean r7 = r3.O(r4)
            if (r7 == 0) goto L58
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L5a
        L56:
            r4 = r26
        L58:
            r7 = 8192(0x2000, float:1.148E-41)
        L5a:
            r6 = r6 | r7
            goto L5e
        L5c:
            r4 = r26
        L5e:
            r7 = 115015680(0x6db0000, float:8.2378644E-35)
            r6 = r6 | r7
            r7 = 805306368(0x30000000, float:4.656613E-10)
            r7 = r7 & r8
            if (r7 != 0) goto L75
            r7 = r28
            boolean r10 = r3.C(r7)
            if (r10 == 0) goto L71
            r10 = 536870912(0x20000000, float:1.0842022E-19)
            goto L73
        L71:
            r10 = 268435456(0x10000000, float:2.524355E-29)
        L73:
            r6 = r6 | r10
            goto L77
        L75:
            r7 = r28
        L77:
            r10 = 306783379(0x12492493, float:6.34695E-28)
            r10 = r10 & r6
            r11 = 306783378(0x12492492, float:6.3469493E-28)
            if (r10 == r11) goto L82
            r10 = r1
            goto L83
        L82:
            r10 = 0
        L83:
            r11 = r6 & 1
            boolean r10 = r3.s(r11, r10)
            if (r10 == 0) goto Lfb
            r3.z0()
            r10 = r8 & 1
            r11 = -64513(0xffffffffffff03ff, float:NaN)
            if (r10 == 0) goto Lb0
            boolean r10 = r3.g0()
            if (r10 == 0) goto L9c
            goto Lb0
        L9c:
            r3.I()
            r0 = r6 & (-7169(0xffffffffffffe3ff, float:NaN))
            r1 = r31 & 16
            if (r1 == 0) goto La7
            r0 = r6 & r11
        La7:
            r11 = r24
            r12 = r25
            r16 = r27
            r13 = r4
            r10 = r5
            goto Ldf
        Lb0:
            if (r0 == 0) goto Lb5
            O0.i$a r0 = O0.i.a.f14365a
            goto Lb6
        Lb5:
            r0 = r5
        Lb6:
            S.T0 r5 = p446w0.C.f78010a
            y0.J r5 = p486y0.C6888h.f84546b
            V0.f0 r5 = p446w0.C6391d4.b(r5, r3)
            r10 = r6 & (-7169(0xffffffffffffe3ff, float:NaN))
            r2 = r31 & 16
            if (r2 == 0) goto Ld4
            z0.E1 r2 = p446w0.C6478q0.f79637a
            java.lang.Object r2 = r3.y(r2)
            w0.o0 r2 = (p446w0.C6464o0) r2
            w0.B r2 = p446w0.C.d(r2)
            r4 = r6 & r11
            r10 = r4
            goto Ld5
        Ld4:
            r2 = r4
        Ld5:
            S.T0 r4 = p446w0.C.f78011b
            r11 = r10
            r10 = r0
            r0 = r11
            r11 = r1
            r13 = r2
            r16 = r4
            r12 = r5
        Ldf:
            r3.Z()
            r1 = 2147483646(0x7ffffffe, float:NaN)
            r20 = r0 & r1
            r21 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r19 = r3
            r18 = r7
            a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r16
            goto L108
        Lfb:
            r19 = r3
            r19.I()
            r3 = r24
            r6 = r27
            r2 = r5
            r5 = r4
            r4 = r25
        L108:
            z0.S0 r10 = r19.a0()
            if (r10 == 0) goto L11b
            w0.I r0 = new w0.I
            r1 = r22
            r7 = r28
            r9 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L11b:
            return
    }
}
