package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {
    public static final void a(X.C2677d r22, O0.i r23, S.T0 r24, X.InterfaceC2687n r25, int r26, float r27, O0.e.b r28, O.v1 r29, boolean r30, p308oi.l r31, X.C2674a r32, P.o.a r33, K.X0 r34, H0.h r35, p506z0.InterfaceC6988n r36, int r37, int r38) {
            r1 = r22
            r0 = r37
            r2 = r38
            r3 = 1860873769(0x6eeaae29, float:3.631502E28)
            r4 = r36
            z0.q r15 = r4.i(r3)
            boolean r3 = r15.O(r1)
            if (r3 == 0) goto L17
            r3 = 4
            goto L18
        L17:
            r3 = 2
        L18:
            r3 = r3 | r0
            r6 = r2 & 2
            if (r6 == 0) goto L24
            r3 = r3 | 48
            r7 = r23
        L21:
            r8 = r24
            goto L33
        L24:
            r7 = r23
            boolean r8 = r15.O(r7)
            if (r8 == 0) goto L2f
            r8 = 32
            goto L31
        L2f:
            r8 = 16
        L31:
            r3 = r3 | r8
            goto L21
        L33:
            boolean r9 = r15.O(r8)
            if (r9 == 0) goto L3c
            r9 = 256(0x100, float:3.59E-43)
            goto L3e
        L3c:
            r9 = 128(0x80, float:1.8E-43)
        L3e:
            r3 = r3 | r9
            r9 = r25
            boolean r10 = r15.O(r9)
            if (r10 == 0) goto L4a
            r10 = 2048(0x800, float:2.87E-42)
            goto L4c
        L4a:
            r10 = 1024(0x400, float:1.435E-42)
        L4c:
            r3 = r3 | r10
            r10 = r2 & 16
            if (r10 == 0) goto L58
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
        L53:
            r11 = r26
        L55:
            r8 = r27
            goto L6b
        L58:
            r11 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L53
            r11 = r26
            boolean r12 = r15.e(r11)
            if (r12 == 0) goto L67
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L69
        L67:
            r12 = 8192(0x2000, float:1.148E-41)
        L69:
            r3 = r3 | r12
            goto L55
        L6b:
            boolean r12 = r15.d(r8)
            if (r12 == 0) goto L74
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L76
        L74:
            r12 = 65536(0x10000, float:9.1835E-41)
        L76:
            r3 = r3 | r12
            r12 = r2 & 64
            r13 = 1572864(0x180000, float:2.204052E-39)
            if (r12 == 0) goto L81
            r3 = r3 | r13
        L7e:
            r14 = r28
            goto L94
        L81:
            r14 = r0 & r13
            if (r14 != 0) goto L7e
            r14 = r28
            boolean r16 = r15.O(r14)
            if (r16 == 0) goto L90
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto L92
        L90:
            r16 = 524288(0x80000, float:7.34684E-40)
        L92:
            r3 = r3 | r16
        L94:
            r4 = r2 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto La3
            r4 = r29
            boolean r16 = r15.O(r4)
            if (r16 == 0) goto La5
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto La7
        La3:
            r4 = r29
        La5:
            r16 = 4194304(0x400000, float:5.877472E-39)
        La7:
            r3 = r3 | r16
            r16 = 905969664(0x36000000, float:1.9073486E-6)
            r3 = r3 | r16
            r16 = r13
            r13 = r2 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto Lbc
            r18 = 24582(0x6006, float:3.4447E-41)
            r5 = r31
            r19 = 24576(0x6000, float:3.4438E-41)
        Lb9:
            r0 = r18
            goto Lce
        Lbc:
            r5 = r31
            r19 = 24576(0x6000, float:3.4438E-41)
            boolean r18 = r15.C(r5)
            if (r18 == 0) goto Lc9
            r18 = 4
            goto Lcb
        Lc9:
            r18 = 2
        Lcb:
            r18 = r19 | r18
            goto Lb9
        Lce:
            r0 = r0 | 1424(0x590, float:1.995E-42)
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r36 = r3
            r3 = r36 & r18
            r18 = 1
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            r20 = 0
            if (r3 != r4) goto Lea
            r3 = r0 & 9363(0x2493, float:1.312E-41)
            r4 = 9362(0x2492, float:1.3119E-41)
            if (r3 == r4) goto Le7
            goto Lea
        Le7:
            r3 = r20
            goto Lec
        Lea:
            r3 = r18
        Lec:
            r4 = r36 & 1
            boolean r3 = r15.s(r4, r3)
            if (r3 == 0) goto L1ee
            r15.z0()
            r3 = r37 & 1
            r4 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            if (r3 == 0) goto L125
            boolean r3 = r15.g0()
            if (r3 == 0) goto L105
            goto L125
        L105:
            r15.I()
            r3 = r2 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto L10f
            r3 = r36 & r4
            goto L111
        L10f:
            r3 = r36
        L111:
            r0 = r0 & (-7281(0xffffffffffffe38f, float:NaN))
            r4 = r29
            r10 = r32
            r13 = r33
            r6 = r34
            r12 = r14
            r14 = r3
            r3 = r0
            r0 = r7
            r7 = r11
            r11 = r5
            r5 = r30
            goto L192
        L125:
            if (r6 == 0) goto L12a
            O0.i$a r3 = O0.i.a.f14365a
            goto L12b
        L12a:
            r3 = r7
        L12b:
            if (r10 == 0) goto L12f
            r11 = r20
        L12f:
            if (r12 == 0) goto L134
            O0.e$b r6 = O0.c.a.f14349k
            goto L135
        L134:
            r6 = r14
        L135:
            r7 = r2 & 128(0x80, float:1.8E-43)
            r10 = 0
            if (r7 == 0) goto L148
            r7 = r36 & 14
            r12 = 196608(0x30000, float:2.75506E-40)
            r7 = r7 | r12
            r12 = 30
            O.v1 r7 = Eg.b.c(r1, r10, r15, r7, r12)
            r4 = r36 & r4
            goto L14c
        L148:
            r7 = r29
            r4 = r36
        L14c:
            if (r13 == 0) goto L14f
            r5 = r10
        L14f:
            O.D0 r10 = O.D0.Horizontal
            r12 = r4 & 14
            r12 = r12 | 432(0x1b0, float:6.05E-43)
            r13 = r12 & 14
            r13 = r13 ^ 6
            r14 = 4
            if (r13 <= r14) goto L162
            boolean r13 = r15.O(r1)
            if (r13 != 0) goto L166
        L162:
            r12 = r12 & 6
            if (r12 != r14) goto L168
        L166:
            r20 = r18
        L168:
            java.lang.Object r12 = r15.A()
            if (r20 != 0) goto L172
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r13) goto L17a
        L172:
            X.a r12 = new X.a
            r12.<init>(r1, r10)
            r15.t(r12)
        L17a:
            r10 = r12
            X.a r10 = (X.C2674a) r10
            P.o$a r12 = P.o.a.f15244a
            K.X0 r13 = K.a1.a(r15)
            r0 = r0 & (-7281(0xffffffffffffe38f, float:NaN))
            r14 = r3
            r3 = r0
            r0 = r14
            r14 = r12
            r12 = r6
            r6 = r13
            r13 = r14
            r14 = r4
            r4 = r7
            r7 = r11
            r11 = r5
            r5 = r18
        L192:
            r15.Z()
            r17 = r3
            O.D0 r3 = O.D0.Horizontal
            int r18 = r14 >> 3
            r23 = r0
            r0 = r18 & 14
            r1 = r19
            r0 = r0 | r1
            int r1 = r14 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r1 = r14 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            int r1 = r14 >> 6
            r18 = 458752(0x70000, float:6.42848E-40)
            r18 = r1 & r18
            r0 = r0 | r18
            r0 = r0 | r16
            int r16 = r14 << 12
            r18 = 234881024(0xe000000, float:1.5777218E-30)
            r18 = r16 & r18
            r0 = r0 | r18
            r18 = 1879048192(0x70000000, float:1.5845633E29)
            r16 = r16 & r18
            r16 = r0 | r16
            int r0 = r14 >> 9
            r0 = r0 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            int r14 = r17 << 6
            r14 = r14 & 896(0x380, float:1.256E-42)
            r0 = r0 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r14
            r0 = r0 | r1
            r1 = 1769472(0x1b0000, float:2.479558E-39)
            r17 = r0 | r1
            r1 = r22
            r0 = r23
            r2 = r24
            r14 = r35
            X.C2683j.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r2 = r11
            r11 = r10
            r10 = r2
            r2 = r0
            r8 = r4
            r9 = r5
            r5 = r7
            r7 = r12
            r12 = r13
            r13 = r6
            goto L1ff
        L1ee:
            r15.I()
            r8 = r29
            r9 = r30
            r12 = r33
            r13 = r34
            r10 = r5
            r2 = r7
            r5 = r11
            r7 = r14
            r11 = r32
        L1ff:
            z0.S0 r0 = r15.a0()
            if (r0 == 0) goto L21f
            r1 = r0
            X.t r0 = new X.t
            r3 = r24
            r4 = r25
            r6 = r27
            r14 = r35
            r15 = r37
            r16 = r38
            r21 = r1
            r1 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r1 = r21
            r1.f85921d = r0
        L21f:
            return
    }
}
