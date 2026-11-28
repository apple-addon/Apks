package X;

/* JADX INFO: renamed from: X.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2683j {
    public static final void a(O0.i r48, X.C2677d r49, S.T0 r50, O.D0 r51, O.v1 r52, boolean r53, K.X0 r54, int r55, float r56, X.InterfaceC2687n r57, X.C2674a r58, p308oi.l r59, O0.e.b r60, P.o.a r61, H0.h r62, p506z0.InterfaceC6988n r63, int r64, int r65) {
            r1 = r48
            r3 = r49
            r5 = r50
            r0 = r52
            r14 = r53
            r8 = r55
            r6 = r56
            r7 = r57
            r15 = r58
            r2 = r59
            r10 = r60
            r9 = r64
            r11 = r65
            r16 = 234881024(0xe000000, float:1.5777218E-30)
            r17 = 29360128(0x1c00000, float:7.052966E-38)
            r18 = 3670016(0x380000, float:5.142788E-39)
            r19 = 1879048192(0x70000000, float:1.5845633E29)
            r20 = 1
            O0.e$a r13 = O0.c.a.f14351n
            r4 = -572816025(0xffffffffdddb8567, float:-1.9772703E18)
            r12 = r63
            z0.q r4 = r12.i(r4)
            r12 = r9 & 6
            r63 = r12
            if (r63 != 0) goto L43
            boolean r24 = r4.O(r1)
            if (r24 == 0) goto L3e
            r24 = 4
            goto L40
        L3e:
            r24 = 2
        L40:
            r24 = r9 | r24
            goto L45
        L43:
            r24 = r9
        L45:
            r25 = r9 & 48
            r26 = 16
            if (r25 != 0) goto L58
            boolean r25 = r4.O(r3)
            if (r25 == 0) goto L54
            r25 = 32
            goto L56
        L54:
            r25 = r26
        L56:
            r24 = r24 | r25
        L58:
            r12 = r9 & 384(0x180, float:5.38E-43)
            r27 = 128(0x80, float:1.8E-43)
            r28 = r12
            if (r28 != 0) goto L6d
            boolean r28 = r4.O(r5)
            if (r28 == 0) goto L69
            r28 = 256(0x100, float:3.59E-43)
            goto L6b
        L69:
            r28 = r27
        L6b:
            r24 = r24 | r28
        L6d:
            r12 = r9 & 3072(0xc00, float:4.305E-42)
            r29 = 1024(0x400, float:1.435E-42)
            r30 = r12
            if (r30 != 0) goto L83
            r12 = 0
            boolean r31 = r4.c(r12)
            if (r31 == 0) goto L7f
            r12 = 2048(0x800, float:2.87E-42)
            goto L81
        L7f:
            r12 = r29
        L81:
            r24 = r24 | r12
        L83:
            r12 = r9 & 24576(0x6000, float:3.4438E-41)
            r31 = 8192(0x2000, float:1.148E-41)
            if (r12 != 0) goto L9a
            int r12 = r51.ordinal()
            boolean r12 = r4.e(r12)
            if (r12 == 0) goto L96
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r12 = r31
        L98:
            r24 = r24 | r12
        L9a:
            r12 = 196608(0x30000, float:2.75506E-40)
            r32 = r64 & r12
            r33 = 65536(0x10000, float:9.1835E-41)
            if (r32 != 0) goto Laf
            boolean r32 = r4.O(r0)
            if (r32 == 0) goto Lab
            r32 = 131072(0x20000, float:1.83671E-40)
            goto Lad
        Lab:
            r32 = r33
        Lad:
            r24 = r24 | r32
        Laf:
            r32 = 1572864(0x180000, float:2.204052E-39)
            r34 = r64 & r32
            r35 = 524288(0x80000, float:7.34684E-40)
            r36 = r12
            if (r34 != 0) goto Lc6
            boolean r34 = r4.c(r14)
            if (r34 == 0) goto Lc2
            r34 = 1048576(0x100000, float:1.469368E-39)
            goto Lc4
        Lc2:
            r34 = r35
        Lc4:
            r24 = r24 | r34
        Lc6:
            r34 = 12582912(0xc00000, float:1.7632415E-38)
            r37 = r64 & r34
            r9 = r54
            if (r37 != 0) goto Ldb
            boolean r38 = r4.O(r9)
            if (r38 == 0) goto Ld7
            r38 = 8388608(0x800000, float:1.1754944E-38)
            goto Ld9
        Ld7:
            r38 = 4194304(0x400000, float:5.877472E-39)
        Ld9:
            r24 = r24 | r38
        Ldb:
            r38 = 100663296(0x6000000, float:2.4074124E-35)
            r39 = r64 & r38
            if (r39 != 0) goto Lee
            boolean r39 = r4.e(r8)
            if (r39 == 0) goto Lea
            r39 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lec
        Lea:
            r39 = 33554432(0x2000000, float:9.403955E-38)
        Lec:
            r24 = r24 | r39
        Lee:
            r39 = 805306368(0x30000000, float:4.656613E-10)
            r40 = r64 & r39
            if (r40 != 0) goto L101
            boolean r40 = r4.d(r6)
            if (r40 == 0) goto Lfd
            r40 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lff
        Lfd:
            r40 = 268435456(0x10000000, float:2.524355E-29)
        Lff:
            r24 = r24 | r40
        L101:
            r40 = r11 & 6
            if (r40 != 0) goto L113
            boolean r40 = r4.O(r7)
            if (r40 == 0) goto L10e
            r40 = 4
            goto L110
        L10e:
            r40 = 2
        L110:
            r40 = r11 | r40
            goto L115
        L113:
            r40 = r11
        L115:
            r41 = r11 & 48
            if (r41 != 0) goto L123
            boolean r41 = r4.C(r15)
            if (r41 == 0) goto L121
            r26 = 32
        L121:
            r40 = r40 | r26
        L123:
            r12 = r11 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L131
            boolean r12 = r4.C(r2)
            if (r12 == 0) goto L12f
            r27 = 256(0x100, float:3.59E-43)
        L12f:
            r40 = r40 | r27
        L131:
            r12 = r11 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L13f
            boolean r12 = r4.O(r13)
            if (r12 == 0) goto L13d
            r29 = 2048(0x800, float:2.87E-42)
        L13d:
            r40 = r40 | r29
        L13f:
            r12 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L14d
            boolean r12 = r4.O(r10)
            if (r12 == 0) goto L14b
            r31 = 16384(0x4000, float:2.2959E-41)
        L14b:
            r40 = r40 | r31
        L14d:
            r12 = r11 & r36
            if (r12 != 0) goto L15e
            r12 = r61
            boolean r27 = r4.O(r12)
            if (r27 == 0) goto L15b
            r33 = 131072(0x20000, float:1.83671E-40)
        L15b:
            r40 = r40 | r33
            goto L160
        L15e:
            r12 = r61
        L160:
            r27 = r11 & r32
            r9 = r62
            if (r27 != 0) goto L170
            boolean r27 = r4.C(r9)
            if (r27 == 0) goto L16e
            r35 = 1048576(0x100000, float:1.469368E-39)
        L16e:
            r40 = r40 | r35
        L170:
            r11 = r40
            r27 = 306783379(0x12492493, float:6.34695E-28)
            r15 = r24 & r27
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r15 != r14) goto L188
            r14 = 599187(0x92493, float:8.3964E-40)
            r14 = r14 & r11
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r14 == r15) goto L186
            goto L188
        L186:
            r14 = 0
            goto L18a
        L188:
            r14 = r20
        L18a:
            r15 = r24 & 1
            boolean r14 = r4.s(r15, r14)
            if (r14 == 0) goto L4f0
            if (r8 < 0) goto L195
            goto L1a6
        L195:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "beyondViewportPageCount should be greater than or equal to 0, you selected "
            r14.<init>(r15)
            r14.append(r8)
            java.lang.String r14 = r14.toString()
            R.d.a(r14)
        L1a6:
            r14 = r24 & 112(0x70, float:1.57E-43)
            r15 = 32
            if (r14 != r15) goto L1af
            r27 = r20
            goto L1b1
        L1af:
            r27 = 0
        L1b1:
            java.lang.Object r15 = r4.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r27 != 0) goto L1be
            if (r15 != r1) goto L1bc
            goto L1be
        L1bc:
            r0 = 3
            goto L1c7
        L1be:
            F7.c r15 = new F7.c
            r0 = 3
            r15.<init>(r3, r0)
            r4.t(r15)
        L1c7:
            oi.a r15 = (p308oi.a) r15
            int r0 = r24 >> 3
            r21 = r0 & 14
            int r27 = r11 >> 15
            r29 = r27 & 112(0x70, float:1.57E-43)
            r29 = r21 | r29
            r31 = r0
            r0 = r11 & 896(0x380, float:1.256E-42)
            r0 = r29 | r0
            r29 = r0
            z0.t0 r0 = C4.f.j(r9, r4)
            z0.t0 r9 = C4.f.j(r2, r4)
            r33 = r29 & 14
            r2 = r33 ^ 6
            r33 = r11
            r11 = 4
            if (r2 <= r11) goto L1f2
            boolean r2 = r4.O(r3)
            if (r2 != 0) goto L1f6
        L1f2:
            r2 = r29 & 6
            if (r2 != r11) goto L1f9
        L1f6:
            r2 = r20
            goto L1fa
        L1f9:
            r2 = 0
        L1fa:
            boolean r11 = r4.O(r0)
            r2 = r2 | r11
            boolean r11 = r4.O(r9)
            r2 = r2 | r11
            boolean r11 = r4.O(r15)
            r2 = r2 | r11
            java.lang.Object r11 = r4.A()
            if (r2 != 0) goto L211
            if (r11 != r1) goto L238
        L211:
            z0.a1 r2 = p506z0.C6955a1.f85997a
            X.f r11 = new X.f
            r8 = 0
            r11.<init>(r0, r9, r15, r8)
            z0.M r0 = C4.f.g(r11, r2)
            X.g r9 = new X.g
            r9.<init>(r0, r8, r3)
            z0.M r42 = C4.f.g(r9, r2)
            X.i r41 = new X.i
            java.lang.Class<z0.D1> r43 = p506z0.D1.class
            java.lang.String r44 = "value"
            java.lang.String r45 = "getValue()Ljava/lang/Object;"
            r46 = 0
            r41.<init>(r42, r43, r44, r45, r46)
            r11 = r41
            r4.t(r11)
        L238:
            r8 = r11
            vi.m r8 = (p445vi.m) r8
            java.lang.Object r0 = r4.A()
            if (r0 != r1) goto L24b
            z0.S r0 = p506z0.V.f85954a
            ei.e r0 = r4.p()
            z0.e1 r0 = I.B0.f(r0, r4)
        L24b:
            Nj.G r0 = (Nj.G) r0
            r15 = 32
            if (r14 != r15) goto L254
            r2 = r20
            goto L255
        L254:
            r2 = 0
        L255:
            java.lang.Object r9 = r4.A()
            if (r2 != 0) goto L25d
            if (r9 != r1) goto L266
        L25d:
            I.A0 r9 = new I.A0
            r2 = 2
            r9.<init>(r3, r2)
            r4.t(r9)
        L266:
            oi.a r9 = (p308oi.a) r9
            r2 = 65520(0xfff0, float:9.1813E-41)
            r2 = r24 & r2
            int r11 = r24 >> 9
            r15 = 458752(0x70000, float:6.42848E-40)
            r23 = r11 & r15
            r2 = r2 | r23
            r11 = r11 & r18
            r2 = r2 | r11
            int r11 = r33 << 21
            r11 = r11 & r17
            r2 = r2 | r11
            int r11 = r33 << 15
            r23 = r11 & r16
            r2 = r2 | r23
            r11 = r11 & r19
            r2 = r2 | r11
            r11 = r2 & 112(0x70, float:1.57E-43)
            r11 = r11 ^ 48
            r23 = r15
            r15 = 32
            if (r11 <= r15) goto L296
            boolean r11 = r4.O(r3)
            if (r11 != 0) goto L29a
        L296:
            r11 = r2 & 48
            if (r11 != r15) goto L29d
        L29a:
            r11 = r20
            goto L29e
        L29d:
            r11 = 0
        L29e:
            r15 = r2 & 896(0x380, float:1.256E-42)
            r15 = r15 ^ 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r15 <= r3) goto L2ac
            boolean r15 = r4.O(r5)
            if (r15 != 0) goto L2b0
        L2ac:
            r15 = r2 & 384(0x180, float:5.38E-43)
            if (r15 != r3) goto L2b3
        L2b0:
            r3 = r20
            goto L2b4
        L2b3:
            r3 = 0
        L2b4:
            r3 = r3 | r11
            r11 = r2 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 ^ 3072(0xc00, float:4.305E-42)
            r15 = 2048(0x800, float:2.87E-42)
            if (r11 <= r15) goto L2c4
            r11 = 0
            boolean r22 = r4.c(r11)
            if (r22 != 0) goto L2c8
        L2c4:
            r11 = r2 & 3072(0xc00, float:4.305E-42)
            if (r11 != r15) goto L2cb
        L2c8:
            r11 = r20
            goto L2cc
        L2cb:
            r11 = 0
        L2cc:
            r3 = r3 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r2
            r11 = r11 ^ 24576(0x6000, float:3.4438E-41)
            r15 = 16384(0x4000, float:2.2959E-41)
            if (r11 <= r15) goto L2e1
            int r11 = r51.ordinal()
            boolean r11 = r4.e(r11)
            if (r11 != 0) goto L2e5
        L2e1:
            r11 = r2 & 24576(0x6000, float:3.4438E-41)
            if (r11 != r15) goto L2e8
        L2e5:
            r11 = r20
            goto L2e9
        L2e8:
            r11 = 0
        L2e9:
            r3 = r3 | r11
            r11 = r2 & r16
            r11 = r11 ^ r38
            r15 = 67108864(0x4000000, float:1.5046328E-36)
            if (r11 <= r15) goto L2f8
            boolean r11 = r4.O(r13)
            if (r11 != 0) goto L2fc
        L2f8:
            r11 = r2 & r38
            if (r11 != r15) goto L2ff
        L2fc:
            r11 = r20
            goto L300
        L2ff:
            r11 = 0
        L300:
            r3 = r3 | r11
            r11 = r2 & r19
            r11 = r11 ^ r39
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            if (r11 <= r13) goto L30f
            boolean r11 = r4.O(r10)
            if (r11 != 0) goto L313
        L30f:
            r11 = r2 & r39
            if (r11 != r13) goto L316
        L313:
            r11 = r20
            goto L317
        L316:
            r11 = 0
        L317:
            r3 = r3 | r11
            r11 = r2 & r18
            r11 = r11 ^ r32
            r13 = 1048576(0x100000, float:1.469368E-39)
            if (r11 <= r13) goto L326
            boolean r11 = r4.d(r6)
            if (r11 != 0) goto L32a
        L326:
            r11 = r2 & r32
            if (r11 != r13) goto L32d
        L32a:
            r11 = r20
            goto L32e
        L32d:
            r11 = 0
        L32e:
            r3 = r3 | r11
            r11 = r2 & r17
            r11 = r11 ^ r34
            r13 = 8388608(0x800000, float:1.1754944E-38)
            if (r11 <= r13) goto L33d
            boolean r11 = r4.O(r7)
            if (r11 != 0) goto L341
        L33d:
            r11 = r2 & r34
            if (r11 != r13) goto L344
        L341:
            r11 = r20
            goto L345
        L344:
            r11 = 0
        L345:
            r3 = r3 | r11
            r11 = r27 & 14
            r11 = r11 ^ 6
            r13 = 4
            if (r11 <= r13) goto L353
            boolean r11 = r4.O(r12)
            if (r11 != 0) goto L357
        L353:
            r11 = r27 & 6
            if (r11 != r13) goto L35a
        L357:
            r11 = r20
            goto L35b
        L35a:
            r11 = 0
        L35b:
            r3 = r3 | r11
            boolean r11 = r4.O(r9)
            r3 = r3 | r11
            r11 = r2 & r23
            r11 = r11 ^ r36
            r15 = 131072(0x20000, float:1.83671E-40)
            if (r11 <= r15) goto L372
            r11 = r55
            boolean r16 = r4.e(r11)
            if (r16 != 0) goto L378
            goto L374
        L372:
            r11 = r55
        L374:
            r2 = r2 & r36
            if (r2 != r15) goto L37b
        L378:
            r2 = r20
            goto L37c
        L37b:
            r2 = 0
        L37c:
            r2 = r2 | r3
            boolean r3 = r4.O(r0)
            r2 = r2 | r3
            java.lang.Object r3 = r4.A()
            if (r2 != 0) goto L396
            if (r3 != r1) goto L38b
            goto L396
        L38b:
            r2 = r13
            r13 = r0
            r0 = r2
            r2 = r3
            r15 = r4
            r10 = r8
            r3 = r49
            r4 = r51
            goto L3a7
        L396:
            X.I r2 = new X.I
            r3 = r13
            r13 = r0
            r0 = r3
            r3 = r49
            r15 = r4
            r4 = r51
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r10 = r8
            r15.t(r2)
        L3a7:
            r12 = r2
            W.V r12 = (W.V) r12
            O.D0 r2 = O.D0.Vertical
            if (r4 != r2) goto L3b1
            r5 = r20
            goto L3b2
        L3b1:
            r5 = 0
        L3b2:
            r6 = r21 ^ 6
            if (r6 <= r0) goto L3bc
            boolean r6 = r15.O(r3)
            if (r6 != 0) goto L3c0
        L3bc:
            r6 = r31 & 6
            if (r6 != r0) goto L3c3
        L3c0:
            r6 = r20
            goto L3c4
        L3c3:
            r6 = 0
        L3c4:
            boolean r7 = r15.c(r5)
            r6 = r6 | r7
            java.lang.Object r7 = r15.A()
            if (r6 != 0) goto L3d1
            if (r7 != r1) goto L3d9
        L3d1:
            X.k r7 = new X.k
            r7.<init>(r3, r5)
            r15.t(r7)
        L3d9:
            W.o0 r7 = (W.o0) r7
            r5 = 32
            if (r14 != r5) goto L3e2
            r6 = r20
            goto L3e3
        L3e2:
            r6 = 0
        L3e3:
            r8 = r24 & r23
            r9 = 131072(0x20000, float:1.83671E-40)
            if (r8 != r9) goto L3ec
            r8 = r20
            goto L3ed
        L3ec:
            r8 = 0
        L3ed:
            r6 = r6 | r8
            java.lang.Object r8 = r15.A()
            if (r6 != 0) goto L3fa
            if (r8 != r1) goto L3f7
            goto L3fa
        L3f7:
            r6 = r52
            goto L404
        L3fa:
            X.Z r8 = new X.Z
            r6 = r52
            r8.<init>(r6, r3)
            r15.t(r8)
        L404:
            X.Z r8 = (X.Z) r8
            z0.J r9 = O.C1779v.f14272a
            java.lang.Object r9 = r15.y(r9)
            O.t r9 = (O.InterfaceC1775t) r9
            if (r14 != r5) goto L413
            r14 = r20
            goto L414
        L413:
            r14 = 0
        L414:
            boolean r16 = r15.O(r9)
            r14 = r14 | r16
            java.lang.Object r5 = r15.A()
            if (r14 != 0) goto L422
            if (r5 != r1) goto L42a
        L422:
            X.p r5 = new X.p
            r5.<init>(r3, r9)
            r15.t(r5)
        L42a:
            r9 = r5
            X.p r9 = (X.C2689p) r9
            O0.i$a r14 = O0.i.a.f14365a
            if (r53 == 0) goto L48a
            r5 = -853822717(0xffffffffcd1bb303, float:-1.6326251E8)
            r15.P(r5)
            int r5 = r24 >> 21
            r5 = r5 & 112(0x70, float:1.57E-43)
            r5 = r21 | r5
            r16 = r5 & 14
            r63 = r5
            r5 = r16 ^ 6
            if (r5 <= r0) goto L44b
            boolean r5 = r15.O(r3)
            if (r5 != 0) goto L44f
        L44b:
            r5 = r63 & 6
            if (r5 != r0) goto L452
        L44f:
            r0 = r20
            goto L453
        L452:
            r0 = 0
        L453:
            r5 = r63 & 112(0x70, float:1.57E-43)
            r5 = r5 ^ 48
            r16 = r0
            r0 = 32
            if (r5 <= r0) goto L463
            boolean r5 = r15.e(r11)
            if (r5 != 0) goto L467
        L463:
            r5 = r63 & 48
            if (r5 != r0) goto L46a
        L467:
            r0 = r20
            goto L46b
        L46a:
            r0 = 0
        L46b:
            r0 = r16 | r0
            java.lang.Object r5 = r15.A()
            if (r0 != 0) goto L475
            if (r5 != r1) goto L47d
        L475:
            X.o r5 = new X.o
            r5.<init>(r3, r11)
            r15.t(r5)
        L47d:
            X.o r5 = (X.C2688o) r5
            W.k r0 = r3.f25253x
            O0.i r0 = W.C2653m.a(r5, r0, r4)
            r1 = 0
            r15.Y(r1)
            goto L495
        L48a:
            r1 = 0
            r0 = -853392933(0xffffffffcd2241db, float:-1.7013906E8)
            r15.P(r0)
            r15.Y(r1)
            r0 = r14
        L495:
            X.S r1 = r3.f25223A
            r5 = r48
            O0.i r1 = r5.d1(r1)
            W.c r5 = r3.f25254y
            O0.i r1 = r1.d1(r5)
            r5 = r53
            O0.i r1 = W.p0.a(r1, r10, r7, r4, r5)
            if (r4 != r2) goto L4ae
            r2 = r20
            goto L4af
        L4ae:
            r2 = 0
        L4af:
            if (r5 == 0) goto L4c0
            X.u r7 = new X.u
            r7.<init>(r2, r3, r13)
            r2 = 0
            O0.i r2 = p447w1.v.b(r14, r2, r7)
            O0.i r1 = r1.d1(r2)
            goto L4c4
        L4c0:
            O0.i r1 = r1.d1(r14)
        L4c4:
            O0.i r2 = r1.d1(r0)
            r7 = r8
            Q.l r8 = r3.f25248r
            r6 = r5
            r5 = r54
            O0.i r0 = K.r1.a(r2, r3, r4, r5, r6, r7, r8, r9)
            X.h r1 = new X.h
            r1.<init>(r3)
            O0.i r1 = p173i1.M.b(r14, r3, r1)
            O0.i r0 = r0.d1(r1)
            r1 = 0
            r2 = r58
            O0.i r6 = p154h1.f.a(r0, r2, r1)
            r5 = r10
            r10 = 0
            W.f0 r7 = r3.f25252v
            r8 = r12
            r9 = r15
            W.U.a(r5, r6, r7, r8, r9, r10)
            goto L4f7
        L4f0:
            r2 = r58
            r15 = r4
            r11 = r8
            r15.I()
        L4f7:
            z0.S0 r0 = r15.a0()
            if (r0 == 0) goto L528
            r1 = r0
            X.e r0 = new X.e
            r4 = r51
            r5 = r52
            r6 = r53
            r7 = r54
            r9 = r56
            r10 = r57
            r12 = r59
            r13 = r60
            r14 = r61
            r15 = r62
            r16 = r64
            r17 = r65
            r47 = r1
            r8 = r11
            r1 = r48
            r11 = r2
            r2 = r3
            r3 = r50
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1 = r47
            r1.f85921d = r0
        L528:
            return
    }
}
