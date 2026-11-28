package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static final void a(O0.i r37, U.L r38, S.T0 r39, boolean r40, O.C r41, boolean r42, K.X0 r43, O0.e.a r44, S.C2057e.m r45, O0.e.b r46, S.C2057e.InterfaceC0196e r47, p308oi.l r48, p506z0.InterfaceC6988n r49, int r50, int r51, int r52) {
            r1 = r37
            r3 = r38
            r5 = r39
            r4 = r40
            r0 = r42
            r14 = r48
            r15 = r50
            r2 = r51
            r6 = r52
            r7 = 1024(0x400, float:1.435E-42)
            r10 = 924924659(0x37213af3, float:9.610073E-6)
            r11 = r49
            z0.q r10 = r11.i(r10)
            r11 = r15 & 6
            if (r11 != 0) goto L2c
            boolean r11 = r10.O(r1)
            if (r11 == 0) goto L29
            r11 = 4
            goto L2a
        L29:
            r11 = 2
        L2a:
            r11 = r11 | r15
            goto L2d
        L2c:
            r11 = r15
        L2d:
            r16 = r15 & 48
            r17 = 16
            if (r16 != 0) goto L40
            boolean r16 = r10.O(r3)
            if (r16 == 0) goto L3c
            r16 = 32
            goto L3e
        L3c:
            r16 = r17
        L3e:
            r11 = r11 | r16
        L40:
            r12 = r15 & 384(0x180, float:5.38E-43)
            r18 = 128(0x80, float:1.8E-43)
            r19 = 1
            if (r12 != 0) goto L54
            boolean r12 = r10.O(r5)
            if (r12 == 0) goto L51
            r12 = 256(0x100, float:3.59E-43)
            goto L53
        L51:
            r12 = r18
        L53:
            r11 = r11 | r12
        L54:
            r12 = r15 & 3072(0xc00, float:4.305E-42)
            r9 = 0
            if (r12 != 0) goto L64
            boolean r12 = r10.c(r9)
            if (r12 == 0) goto L62
            r12 = 2048(0x800, float:2.87E-42)
            goto L63
        L62:
            r12 = r7
        L63:
            r11 = r11 | r12
        L64:
            r12 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L74
            boolean r12 = r10.c(r4)
            if (r12 == 0) goto L71
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L73
        L71:
            r12 = 8192(0x2000, float:1.148E-41)
        L73:
            r11 = r11 | r12
        L74:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r15
            if (r12 != 0) goto L89
            r12 = r41
            boolean r22 = r10.O(r12)
            if (r22 == 0) goto L84
            r22 = 131072(0x20000, float:1.83671E-40)
            goto L86
        L84:
            r22 = 65536(0x10000, float:9.1835E-41)
        L86:
            r11 = r11 | r22
            goto L8b
        L89:
            r12 = r41
        L8b:
            r22 = 1572864(0x180000, float:2.204052E-39)
            r23 = r15 & r22
            if (r23 != 0) goto L9e
            boolean r23 = r10.c(r0)
            if (r23 == 0) goto L9a
            r23 = 1048576(0x100000, float:1.469368E-39)
            goto L9c
        L9a:
            r23 = 524288(0x80000, float:7.34684E-40)
        L9c:
            r11 = r11 | r23
        L9e:
            r23 = 12582912(0xc00000, float:1.7632415E-38)
            r24 = r15 & r23
            r9 = r43
            if (r24 != 0) goto Lb3
            boolean r25 = r10.O(r9)
            if (r25 == 0) goto Laf
            r25 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb1
        Laf:
            r25 = 4194304(0x400000, float:5.877472E-39)
        Lb1:
            r11 = r11 | r25
        Lb3:
            r25 = 100663296(0x6000000, float:2.4074124E-35)
            r26 = r15 & r25
            if (r26 != 0) goto Lbd
            r26 = 33554432(0x2000000, float:9.403955E-38)
            r11 = r11 | r26
        Lbd:
            r13 = r6 & 512(0x200, float:7.17E-43)
            r27 = 805306368(0x30000000, float:4.656613E-10)
            if (r13 == 0) goto Lc6
            r11 = r11 | r27
            goto Ld9
        Lc6:
            r28 = r15 & r27
            r8 = r44
            if (r28 != 0) goto Ld9
            boolean r29 = r10.O(r8)
            if (r29 == 0) goto Ld5
            r29 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld7
        Ld5:
            r29 = 268435456(0x10000000, float:2.524355E-29)
        Ld7:
            r11 = r11 | r29
        Ld9:
            r8 = r6 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto Le6
            r29 = r2 | 6
            r49 = r8
            r30 = r29
        Le3:
            r7 = 2048(0x800, float:2.87E-42)
            goto Lff
        Le6:
            r29 = r2 & 6
            r7 = r45
            if (r29 != 0) goto Lfc
            boolean r30 = r10.O(r7)
            if (r30 == 0) goto Lf5
            r30 = 4
            goto Lf7
        Lf5:
            r30 = 2
        Lf7:
            r30 = r2 | r30
        Lf9:
            r49 = r8
            goto Le3
        Lfc:
            r30 = r2
            goto Lf9
        Lff:
            r8 = r6 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L108
            r30 = r30 | 48
        L105:
            r7 = r30
            goto L11c
        L108:
            r7 = r2 & 48
            if (r7 != 0) goto L119
            r7 = r46
            boolean r31 = r10.O(r7)
            if (r31 == 0) goto L116
            r17 = 32
        L116:
            r30 = r30 | r17
            goto L105
        L119:
            r7 = r46
            goto L105
        L11c:
            r17 = r8
            r8 = r6 & 4096(0x1000, float:5.74E-42)
            if (r8 == 0) goto L125
            r7 = r7 | 384(0x180, float:5.38E-43)
            goto L138
        L125:
            r6 = r2 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L136
            r6 = r47
            boolean r30 = r10.O(r6)
            if (r30 == 0) goto L133
            r18 = 256(0x100, float:3.59E-43)
        L133:
            r7 = r7 | r18
            goto L138
        L136:
            r6 = r47
        L138:
            r6 = r2 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L149
            boolean r6 = r10.C(r14)
            if (r6 == 0) goto L145
            r29 = 2048(0x800, float:2.87E-42)
            goto L147
        L145:
            r29 = 1024(0x400, float:1.435E-42)
        L147:
            r7 = r7 | r29
        L149:
            r6 = 306783379(0x12492493, float:6.34695E-28)
            r6 = r6 & r11
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r6 != r2) goto L15b
            r2 = r7 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r2 == r6) goto L159
            goto L15b
        L159:
            r2 = 0
            goto L15d
        L15b:
            r2 = r19
        L15d:
            r6 = r11 & 1
            boolean r2 = r10.s(r6, r2)
            if (r2 == 0) goto L45c
            r10.z0()
            r2 = r15 & 1
            r6 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r18 = 0
            if (r2 == 0) goto L187
            boolean r2 = r10.g0()
            if (r2 == 0) goto L178
            goto L187
        L178:
            r10.I()
            r2 = r11 & r6
            r6 = r44
            r13 = r46
            r8 = r47
            r11 = r7
            r7 = r45
            goto L1ab
        L187:
            r2 = r11 & r6
            if (r13 == 0) goto L18e
            r6 = r18
            goto L190
        L18e:
            r6 = r44
        L190:
            if (r49 == 0) goto L195
            r11 = r18
            goto L197
        L195:
            r11 = r45
        L197:
            if (r17 == 0) goto L19c
            r13 = r18
            goto L19e
        L19c:
            r13 = r46
        L19e:
            if (r8 == 0) goto L1a6
            r8 = r11
            r11 = r7
            r7 = r8
            r8 = r18
            goto L1ab
        L1a6:
            r8 = r11
            r11 = r7
            r7 = r8
            r8 = r47
        L1ab:
            r10.Z()
            int r17 = r2 >> 3
            r29 = r17 & 14
            int r30 = r11 >> 6
            r30 = r30 & 112(0x70, float:1.57E-43)
            r30 = r29 | r30
            r44 = r2
            z0.t0 r2 = C4.f.j(r14, r10)
            r31 = r30 & 14
            r9 = r31 ^ 6
            r45 = r11
            r11 = 4
            if (r9 <= r11) goto L1cd
            boolean r9 = r10.O(r3)
            if (r9 != 0) goto L1d1
        L1cd:
            r9 = r30 & 6
            if (r9 != r11) goto L1d4
        L1d1:
            r9 = r19
            goto L1d5
        L1d4:
            r9 = 0
        L1d5:
            java.lang.Object r11 = r10.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != 0) goto L1e3
            if (r11 != r14) goto L1e0
            goto L1e3
        L1e0:
            r15 = r19
            goto L221
        L1e3:
            U.e r9 = new U.e
            r9.<init>()
            z0.A0 r11 = new z0.A0
            r12 = 2147483647(0x7fffffff, float:NaN)
            r11.<init>(r12)
            r9.f21657a = r11
            z0.A0 r11 = new z0.A0
            r11.<init>(r12)
            r9.f21658b = r11
            z0.a1 r11 = p506z0.C6955a1.f85997a
            F7.c r12 = new F7.c
            r15 = r19
            r12.<init>(r2, r15)
            z0.M r2 = C4.f.g(r12, r11)
            U.q r12 = new U.q
            r12.<init>(r2, r3, r9)
            z0.M r31 = C4.f.g(r12, r11)
            U.r r30 = new U.r
            java.lang.Class<z0.D1> r32 = p506z0.D1.class
            java.lang.String r33 = "value"
            java.lang.String r34 = "getValue()Ljava/lang/Object;"
            r35 = 0
            r30.<init>(r31, r32, r33, r34, r35)
            r11 = r30
            r10.t(r11)
        L221:
            vi.m r11 = (p445vi.m) r11
            int r2 = r44 >> 9
            r9 = r2 & 112(0x70, float:1.57E-43)
            r9 = r29 | r9
            r12 = r9 & 14
            r12 = r12 ^ 6
            r15 = 4
            if (r12 <= r15) goto L236
            boolean r12 = r10.O(r3)
            if (r12 != 0) goto L23a
        L236:
            r12 = r9 & 6
            if (r12 != r15) goto L23c
        L23a:
            r12 = 1
            goto L23d
        L23c:
            r12 = 0
        L23d:
            r26 = r9 & 112(0x70, float:1.57E-43)
            r15 = r26 ^ 48
            r46 = r2
            r2 = 32
            if (r15 <= r2) goto L24d
            boolean r15 = r10.c(r4)
            if (r15 != 0) goto L251
        L24d:
            r9 = r9 & 48
            if (r9 != r2) goto L253
        L251:
            r2 = 1
            goto L254
        L253:
            r2 = 0
        L254:
            r2 = r2 | r12
            java.lang.Object r9 = r10.A()
            if (r2 != 0) goto L25d
            if (r9 != r14) goto L265
        L25d:
            U.f r9 = new U.f
            r9.<init>(r3, r4)
            r10.t(r9)
        L265:
            r15 = r9
            W.o0 r15 = (W.o0) r15
            java.lang.Object r2 = r10.A()
            if (r2 != r14) goto L278
            z0.S r2 = p506z0.V.f85954a
            ei.e r2 = r10.p()
            z0.e1 r2 = I.B0.f(r2, r10)
        L278:
            r9 = r2
            Nj.G r9 = (Nj.G) r9
            z0.E1 r2 = p312p1.C5675o0.f67965g
            java.lang.Object r2 = r10.y(r2)
            V0.I r2 = (V0.I) r2
            z0.T r12 = p312p1.C5675o0.f67979v
            java.lang.Object r12 = r10.y(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L293
            W.K0$a r18 = W.K0.f24423a
        L293:
            r12 = r18
            r18 = 65520(0xfff0, float:9.1813E-41)
            r18 = r44 & r18
            r26 = 3670016(0x380000, float:5.142788E-39)
            r30 = r46 & r26
            r18 = r18 | r30
            int r30 = r45 << 18
            r31 = 29360128(0x1c00000, float:7.052966E-38)
            r32 = r30 & r31
            r18 = r18 | r32
            r32 = 234881024(0xe000000, float:1.5777218E-30)
            r30 = r30 & r32
            r18 = r18 | r30
            int r30 = r45 << 27
            r33 = 1879048192(0x70000000, float:1.5845633E29)
            r30 = r30 & r33
            r44 = r9
            r9 = r18 | r30
            r18 = r9 & 112(0x70, float:1.57E-43)
            r45 = r11
            r11 = r18 ^ 48
            r0 = 32
            if (r11 <= r0) goto L2c8
            boolean r11 = r10.O(r3)
            if (r11 != 0) goto L2cc
        L2c8:
            r11 = r9 & 48
            if (r11 != r0) goto L2ce
        L2cc:
            r0 = 1
            goto L2cf
        L2ce:
            r0 = 0
        L2cf:
            r11 = r9 & 896(0x380, float:1.256E-42)
            r11 = r11 ^ 384(0x180, float:5.38E-43)
            r46 = r0
            r0 = 256(0x100, float:3.59E-43)
            if (r11 <= r0) goto L2df
            boolean r11 = r10.O(r5)
            if (r11 != 0) goto L2e3
        L2df:
            r11 = r9 & 384(0x180, float:5.38E-43)
            if (r11 != r0) goto L2e5
        L2e3:
            r0 = 1
            goto L2e6
        L2e5:
            r0 = 0
        L2e6:
            r0 = r46 | r0
            r11 = r9 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 ^ 3072(0xc00, float:4.305E-42)
            r46 = r0
            r0 = 2048(0x800, float:2.87E-42)
            if (r11 <= r0) goto L2f9
            r11 = 0
            boolean r16 = r10.c(r11)
            if (r16 != 0) goto L2fd
        L2f9:
            r11 = r9 & 3072(0xc00, float:4.305E-42)
            if (r11 != r0) goto L2ff
        L2fd:
            r11 = 1
            goto L300
        L2ff:
            r11 = 0
        L300:
            r0 = r46 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r9
            r11 = r11 ^ 24576(0x6000, float:3.4438E-41)
            r46 = r0
            r0 = 16384(0x4000, float:2.2959E-41)
            if (r11 <= r0) goto L314
            boolean r11 = r10.c(r4)
            if (r11 != 0) goto L318
        L314:
            r11 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r11 != r0) goto L31a
        L318:
            r11 = 1
            goto L31b
        L31a:
            r11 = 0
        L31b:
            r0 = r46 | r11
            r11 = 0
            boolean r16 = r10.e(r11)
            r0 = r0 | r16
            r16 = r9 & r26
            r11 = r16 ^ r22
            r46 = r0
            r0 = 1048576(0x100000, float:1.469368E-39)
            if (r11 <= r0) goto L334
            boolean r11 = r10.O(r6)
            if (r11 != 0) goto L338
        L334:
            r11 = r9 & r22
            if (r11 != r0) goto L33a
        L338:
            r11 = 1
            goto L33b
        L33a:
            r11 = 0
        L33b:
            r0 = r46 | r11
            r11 = r9 & r31
            r11 = r11 ^ r23
            r46 = r0
            r0 = 8388608(0x800000, float:1.1754944E-38)
            if (r11 <= r0) goto L34d
            boolean r11 = r10.O(r13)
            if (r11 != 0) goto L351
        L34d:
            r11 = r9 & r23
            if (r11 != r0) goto L353
        L351:
            r11 = 1
            goto L354
        L353:
            r11 = 0
        L354:
            r0 = r46 | r11
            r11 = r9 & r32
            r11 = r11 ^ r25
            r46 = r0
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            if (r11 <= r0) goto L366
            boolean r11 = r10.O(r8)
            if (r11 != 0) goto L36a
        L366:
            r11 = r9 & r25
            if (r11 != r0) goto L36c
        L36a:
            r11 = 1
            goto L36d
        L36c:
            r11 = 0
        L36d:
            r0 = r46 | r11
            r11 = r9 & r33
            r11 = r11 ^ r27
            r46 = r0
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            if (r11 <= r0) goto L37f
            boolean r11 = r10.O(r7)
            if (r11 != 0) goto L383
        L37f:
            r9 = r9 & r27
            if (r9 != r0) goto L385
        L383:
            r11 = 1
            goto L386
        L385:
            r11 = 0
        L386:
            r0 = r46 | r11
            boolean r9 = r10.O(r2)
            r0 = r0 | r9
            boolean r9 = r10.O(r12)
            r0 = r0 | r9
            java.lang.Object r9 = r10.A()
            if (r0 != 0) goto L39a
            if (r9 != r14) goto L39e
        L39a:
            r20 = r10
            r10 = r2
            goto L3aa
        L39e:
            r4 = r45
            r12 = r6
            r11 = r7
            r0 = r10
            r44 = r15
            r15 = 4
            r19 = 1
            r10 = r8
            goto L3c3
        L3aa:
            U.u r2 = new U.u
            r9 = r44
            r11 = r12
            r44 = r15
            r0 = r20
            r15 = 4
            r19 = 1
            r12 = r6
            r6 = r45
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r4 = r6
            r11 = r7
            r10 = r8
            r0.t(r2)
            r9 = r2
        L3c3:
            r16 = r9
            W.V r16 = (W.V) r16
            if (r40 == 0) goto L3cc
            O.D0 r2 = O.D0.Vertical
            goto L3ce
        L3cc:
            O.D0 r2 = O.D0.Horizontal
        L3ce:
            if (r42 == 0) goto L40d
            r5 = -2077147368(0xffffffff84313f18, float:-2.0835221E-36)
            r0.P(r5)
            r5 = r17 & 14
            r5 = r5 ^ 6
            if (r5 <= r15) goto L3e2
            boolean r5 = r0.O(r3)
            if (r5 != 0) goto L3e6
        L3e2:
            r5 = r17 & 6
            if (r5 != r15) goto L3ea
        L3e6:
            r9 = r19
        L3e8:
            r5 = 0
            goto L3ec
        L3ea:
            r9 = 0
            goto L3e8
        L3ec:
            boolean r6 = r0.e(r5)
            r6 = r6 | r9
            java.lang.Object r7 = r0.A()
            if (r6 != 0) goto L3f9
            if (r7 != r14) goto L401
        L3f9:
            U.g r7 = new U.g
            r7.<init>(r3)
            r0.t(r7)
        L401:
            U.g r7 = (U.C2407g) r7
            W.k r6 = r3.f21616o
            O0.i r6 = W.C2653m.a(r7, r6, r2)
            r0.Y(r5)
            goto L419
        L40d:
            r5 = 0
            r6 = -2076718545(0xffffffff8437ca2f, float:-2.1604385E-36)
            r0.P(r6)
            r0.Y(r5)
            O0.i$a r6 = O0.i.a.f14365a
        L419:
            U.K r5 = r3.l
            O0.i r5 = r1.d1(r5)
            W.c r7 = r3.f21614m
            O0.i r5 = r5.d1(r7)
            r7 = r42
            r9 = r44
            O0.i r5 = W.p0.a(r5, r4, r9, r2, r7)
            O0.i r5 = r5.d1(r6)
            W.A<U.A> r6 = r3.f21615n
            O0.i r6 = r6.f24353k
            O0.i r5 = r5.d1(r6)
            r9 = 0
            Q.l r8 = r3.f21609g
            r14 = r4
            r6 = r7
            r7 = r41
            r4 = r2
            r2 = r5
            r5 = r43
            O0.i r17 = K.r1.a(r2, r3, r4, r5, r6, r7, r8, r9)
            r21 = 0
            W.f0 r2 = r3.f21617p
            r20 = r0
            r18 = r2
            r19 = r16
            r16 = r14
            W.U.a(r16, r17, r18, r19, r20, r21)
            r9 = r11
            r8 = r12
            r11 = r10
            r10 = r13
            goto L469
        L45c:
            r20 = r10
            r20.I()
            r8 = r44
            r9 = r45
            r10 = r46
            r11 = r47
        L469:
            z0.S0 r0 = r20.a0()
            if (r0 == 0) goto L48e
            r2 = r0
            U.s r0 = new U.s
            r4 = r40
            r5 = r41
            r6 = r42
            r7 = r43
            r12 = r48
            r13 = r50
            r14 = r51
            r15 = r52
            r36 = r2
            r2 = r3
            r3 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r2 = r36
            r2.f85921d = r0
        L48e:
            return
    }
}
