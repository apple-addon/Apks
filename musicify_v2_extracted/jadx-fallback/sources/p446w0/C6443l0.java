package p446w0;

/* JADX INFO: renamed from: w0.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6443l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79342a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final S.T0 f79343b = null;

    static {
            r0 = 8
            float r0 = (float) r0
            p446w0.C6443l0.f79342a = r0
            r1 = 2
            S.O0.a(r0, r1)
            S.T0 r2 = S.O0.a(r0, r1)
            p446w0.C6443l0.f79343b = r2
            S.O0.a(r0, r1)
            return
    }

    public static final void a(H0.h r20, p507z1.X r21, long r22, H0.h r24, long r25, long r27, float r29, S.T0 r30, p506z0.InterfaceC6988n r31, int r32) {
            r2 = r21
            r3 = r22
            r0 = -2070754602(0xffffffff8492cad6, float:-3.451071E-36)
            r1 = r31
            z0.q r0 = r1.i(r0)
            r11 = r20
            boolean r1 = r0.C(r11)
            if (r1 == 0) goto L17
            r1 = 4
            goto L18
        L17:
            r1 = 2
        L18:
            r1 = r32 | r1
            boolean r5 = r0.O(r2)
            if (r5 == 0) goto L23
            r5 = 32
            goto L25
        L23:
            r5 = 16
        L25:
            r1 = r1 | r5
            boolean r5 = r0.f(r3)
            if (r5 == 0) goto L2f
            r5 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r5 = 128(0x80, float:1.8E-43)
        L31:
            r1 = r1 | r5
            r5 = r24
            boolean r6 = r0.C(r5)
            if (r6 == 0) goto L3d
            r6 = 2048(0x800, float:2.87E-42)
            goto L3f
        L3d:
            r6 = 1024(0x400, float:1.435E-42)
        L3f:
            r1 = r1 | r6
            r6 = 0
            boolean r7 = r0.C(r6)
            if (r7 == 0) goto L4a
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L4c
        L4a:
            r7 = 8192(0x2000, float:1.148E-41)
        L4c:
            r1 = r1 | r7
            boolean r6 = r0.C(r6)
            if (r6 == 0) goto L56
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L58
        L56:
            r6 = 65536(0x10000, float:9.1835E-41)
        L58:
            r1 = r1 | r6
            r6 = r25
            boolean r8 = r0.f(r6)
            if (r8 == 0) goto L64
            r8 = 1048576(0x100000, float:1.469368E-39)
            goto L66
        L64:
            r8 = 524288(0x80000, float:7.34684E-40)
        L66:
            r1 = r1 | r8
            r8 = r27
            boolean r10 = r0.f(r8)
            if (r10 == 0) goto L72
            r10 = 8388608(0x800000, float:1.1754944E-38)
            goto L74
        L72:
            r10 = 4194304(0x400000, float:5.877472E-39)
        L74:
            r1 = r1 | r10
            r10 = r29
            boolean r12 = r0.d(r10)
            if (r12 == 0) goto L80
            r12 = 67108864(0x4000000, float:1.5046328E-36)
            goto L82
        L80:
            r12 = 33554432(0x2000000, float:9.403955E-38)
        L82:
            r1 = r1 | r12
            r12 = r30
            boolean r13 = r0.O(r12)
            if (r13 == 0) goto L8e
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            goto L90
        L8e:
            r13 = 268435456(0x10000000, float:2.524355E-29)
        L90:
            r1 = r1 | r13
            r13 = 306783379(0x12492493, float:6.34695E-28)
            r13 = r13 & r1
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            r15 = 1
            if (r13 == r14) goto L9d
            r13 = r15
            goto L9e
        L9d:
            r13 = 0
        L9e:
            r1 = r1 & r15
            boolean r1 = r0.s(r1, r13)
            if (r1 == 0) goto Ld8
            z0.T r1 = p446w0.C6519w0.f79895a
            V0.y r13 = new V0.y
            r13.<init>(r3)
            z0.P0 r1 = r1.b(r13)
            z0.T r13 = p446w0.S5.f78580a
            z0.P0 r13 = r13.b(r2)
            z0.P0[] r1 = new p506z0.P0[]{r1, r13}
            w0.i0 r5 = new w0.i0
            r16 = r8
            r8 = r24
            r18 = r6
            r6 = r10
            r9 = r18
            r7 = r12
            r12 = r16
            r5.<init>(r6, r7, r8, r9, r11, r12)
            r6 = -668234218(0xffffffffd82b8e16, float:-7.54507E14)
            H0.h r5 = H0.i.c(r6, r15, r5, r0)
            r6 = 56
            p506z0.F.b(r1, r5, r0, r6)
            goto Ldb
        Ld8:
            r0.I()
        Ldb:
            z0.S0 r13 = r0.a0()
            if (r13 == 0) goto Lf6
            w0.f0 r0 = new w0.f0
            r1 = r20
            r5 = r24
            r6 = r25
            r8 = r27
            r10 = r29
            r11 = r30
            r12 = r32
            r0.<init>(r1, r2, r3, r5, r6, r8, r10, r11, r12)
            r13.f85921d = r0
        Lf6:
            return
    }

    public static final void b(boolean r23, p308oi.a r24, H0.h r25, O0.i r26, boolean r27, H0.h r28, V0.f0 r29, p446w0.V3 r30, p446w0.Y3 r31, K.M r32, p506z0.InterfaceC6988n r33, int r34, int r35) {
            r0 = r23
            r1 = r34
            r2 = 16
            r3 = 32
            r5 = -1385473344(0xffffffffad6b5ac0, float:-1.3378354E-11)
            r6 = r33
            z0.q r13 = r6.i(r5)
            r5 = r1 & 6
            if (r5 != 0) goto L20
            boolean r5 = r13.c(r0)
            if (r5 == 0) goto L1d
            r5 = 4
            goto L1e
        L1d:
            r5 = 2
        L1e:
            r5 = r5 | r1
            goto L21
        L20:
            r5 = r1
        L21:
            r6 = r1 & 48
            if (r6 != 0) goto L32
            r6 = r24
            boolean r7 = r13.C(r6)
            if (r7 == 0) goto L2f
            r7 = r3
            goto L30
        L2f:
            r7 = r2
        L30:
            r5 = r5 | r7
            goto L34
        L32:
            r6 = r24
        L34:
            r7 = r1 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L47
            r7 = r25
            boolean r8 = r13.C(r7)
            if (r8 == 0) goto L43
            r8 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r8 = 128(0x80, float:1.8E-43)
        L45:
            r5 = r5 | r8
            goto L49
        L47:
            r7 = r25
        L49:
            r8 = r1 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L5c
            r8 = r26
            boolean r9 = r13.O(r8)
            if (r9 == 0) goto L58
            r9 = 2048(0x800, float:2.87E-42)
            goto L5a
        L58:
            r9 = 1024(0x400, float:1.435E-42)
        L5a:
            r5 = r5 | r9
            goto L5e
        L5c:
            r8 = r26
        L5e:
            r2 = r35 & 16
            if (r2 == 0) goto L67
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
        L64:
            r9 = r27
            goto L79
        L67:
            r9 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L64
            r9 = r27
            boolean r10 = r13.c(r9)
            if (r10 == 0) goto L76
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L78
        L76:
            r10 = 8192(0x2000, float:1.148E-41)
        L78:
            r5 = r5 | r10
        L79:
            r3 = r35 & 32
            r10 = 196608(0x30000, float:2.75506E-40)
            if (r3 == 0) goto L83
            r5 = r5 | r10
        L80:
            r10 = r28
            goto L94
        L83:
            r10 = r10 & r1
            if (r10 != 0) goto L80
            r10 = r28
            boolean r11 = r13.C(r10)
            if (r11 == 0) goto L91
            r11 = 131072(0x20000, float:1.83671E-40)
            goto L93
        L91:
            r11 = 65536(0x10000, float:9.1835E-41)
        L93:
            r5 = r5 | r11
        L94:
            r11 = 1572864(0x180000, float:2.204052E-39)
            r5 = r5 | r11
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = r1 & r11
            if (r12 != 0) goto Lac
            r12 = r29
            boolean r14 = r13.O(r12)
            if (r14 == 0) goto La8
            r14 = 8388608(0x800000, float:1.1754944E-38)
            goto Laa
        La8:
            r14 = 4194304(0x400000, float:5.877472E-39)
        Laa:
            r5 = r5 | r14
            goto Lae
        Lac:
            r12 = r29
        Lae:
            r14 = 100663296(0x6000000, float:2.4074124E-35)
            r14 = r14 & r1
            if (r14 != 0) goto Lc2
            r14 = r30
            boolean r15 = r13.O(r14)
            if (r15 == 0) goto Lbe
            r15 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc0
        Lbe:
            r15 = 33554432(0x2000000, float:9.403955E-38)
        Lc0:
            r5 = r5 | r15
            goto Lc4
        Lc2:
            r14 = r30
        Lc4:
            r15 = 805306368(0x30000000, float:4.656613E-10)
            r15 = r15 & r1
            if (r15 != 0) goto Lcc
            r15 = 268435456(0x10000000, float:2.524355E-29)
            r5 = r5 | r15
        Lcc:
            r15 = 306783379(0x12492493, float:6.34695E-28)
            r15 = r15 & r5
            r16 = 1
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r15 != r4) goto Ld9
            r4 = 0
            goto Ldb
        Ld9:
            r4 = r16
        Ldb:
            r15 = r5 & 1
            boolean r4 = r13.s(r15, r4)
            if (r4 == 0) goto L19c
            r13.z0()
            r4 = r1 & 1
            r15 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            if (r4 == 0) goto L102
            boolean r4 = r13.g0()
            if (r4 == 0) goto Lf4
            goto L102
        Lf4:
            r13.I()
            r2 = r5 & r15
            r3 = r9
            r6 = r10
            r33 = r11
            r9 = r31
            r10 = r32
            goto L150
        L102:
            if (r2 == 0) goto L106
            r9 = r16
        L106:
            if (r3 == 0) goto L10a
            r2 = 0
            r10 = r2
        L10a:
            float r2 = p446w0.G1.f78194a
            float r17 = p486y0.C6902w.f84758e
            float r18 = p486y0.C6902w.f84766n
            float r19 = p486y0.C6902w.f84764k
            float r20 = p486y0.C6902w.l
            float r21 = p486y0.C6902w.f84757d
            w0.Y3 r16 = new w0.Y3
            r22 = r17
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r5 & r15
            y0.m r3 = p486y0.C6902w.f84767o
            long r3 = p446w0.C6478q0.e(r3, r13)
            long r17 = V0.C2558y.f23310h
            y0.m r5 = p486y0.C6902w.f84761h
            r33 = r11
            long r11 = p446w0.C6478q0.e(r5, r13)
            float r5 = p486y0.C6902w.f84762i
            long r11 = V0.C2558y.b(r11, r5)
            float r5 = p486y0.C6902w.f84768p
            float r15 = p486y0.C6902w.f84765m
            if (r9 == 0) goto L140
            if (r0 == 0) goto L144
        L13d:
            r3 = r17
            goto L144
        L140:
            if (r0 == 0) goto L143
            goto L13d
        L143:
            r3 = r11
        L144:
            if (r0 == 0) goto L147
            r5 = r15
        L147:
            K.M r3 = Bd.c.b(r3, r5)
            r6 = r10
            r10 = r3
            r3 = r9
            r9 = r16
        L150:
            r13.Z()
            y0.V r4 = p486y0.C6902w.f84769q
            z1.X r5 = p446w0.o6.a(r4, r13)
            float r11 = p446w0.G1.f78194a
            r4 = r2 & 14
            r4 = r4 | r33
            int r12 = r2 >> 6
            r12 = r12 & 112(0x70, float:1.57E-43)
            r4 = r4 | r12
            int r12 = r2 << 3
            r15 = r12 & 896(0x380, float:1.256E-42)
            r4 = r4 | r15
            int r15 = r2 >> 3
            r15 = r15 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r15
            int r15 = r2 << 6
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r15 & r16
            r4 = r4 | r16
            r16 = 3670016(0x380000, float:5.142788E-39)
            r12 = r12 & r16
            r4 = r4 | r12
            r12 = 234881024(0xe000000, float:1.5777218E-30)
            r12 = r12 & r15
            r4 = r4 | r12
            r12 = 1879048192(0x70000000, float:1.5845633E29)
            r12 = r12 & r15
            r4 = r4 | r12
            int r2 = r2 >> 24
            r2 = r2 & 14
            r12 = 224256(0x36c00, float:3.1425E-40)
            r15 = r2 | r12
            S.T0 r12 = p446w0.C6443l0.f79343b
            r2 = r24
            r1 = r8
            r8 = r14
            r14 = r4
            r4 = r7
            r7 = r29
            c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r5 = r3
            goto L1a5
        L19c:
            r13.I()
            r5 = r9
            r6 = r10
            r9 = r31
            r10 = r32
        L1a5:
            z0.S0 r13 = r13.a0()
            if (r13 == 0) goto L1c2
            w0.d0 r0 = new w0.d0
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r7 = r29
            r8 = r30
            r11 = r34
            r12 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L1c2:
            return
    }

    public static final void c(boolean r29, O0.i r30, p308oi.a r31, boolean r32, H0.h r33, p507z1.X r34, H0.h r35, V0.f0 r36, p446w0.V3 r37, p446w0.Y3 r38, K.M r39, float r40, S.T0 r41, p506z0.InterfaceC6988n r42, int r43, int r44) {
            r0 = r29
            r14 = r30
            r4 = r32
            r9 = r37
            r15 = r38
            r10 = r43
            r11 = r44
            r1 = 1786844928(0x6a811700, float:7.803002E25)
            r2 = r42
            z0.q r12 = r2.i(r1)
            r1 = r10 & 6
            if (r1 != 0) goto L26
            boolean r1 = r12.c(r0)
            if (r1 == 0) goto L23
            r1 = 4
            goto L24
        L23:
            r1 = 2
        L24:
            r1 = r1 | r10
            goto L27
        L26:
            r1 = r10
        L27:
            r5 = r10 & 48
            if (r5 != 0) goto L37
            boolean r5 = r12.O(r14)
            if (r5 == 0) goto L34
            r5 = 32
            goto L36
        L34:
            r5 = 16
        L36:
            r1 = r1 | r5
        L37:
            r5 = r10 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L4b
            r5 = r31
            boolean r16 = r12.C(r5)
            if (r16 == 0) goto L46
            r16 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r16 = 128(0x80, float:1.8E-43)
        L48:
            r1 = r1 | r16
            goto L4d
        L4b:
            r5 = r31
        L4d:
            r2 = r10 & 3072(0xc00, float:4.305E-42)
            r16 = 1024(0x400, float:1.435E-42)
            r17 = 2048(0x800, float:2.87E-42)
            if (r2 != 0) goto L61
            boolean r2 = r12.c(r4)
            if (r2 == 0) goto L5e
            r2 = r17
            goto L60
        L5e:
            r2 = r16
        L60:
            r1 = r1 | r2
        L61:
            r2 = r10 & 24576(0x6000, float:3.4438E-41)
            r18 = 8192(0x2000, float:1.148E-41)
            r19 = 16384(0x4000, float:2.2959E-41)
            if (r2 != 0) goto L79
            r2 = r33
            boolean r20 = r12.C(r2)
            if (r20 == 0) goto L74
            r20 = r19
            goto L76
        L74:
            r20 = r18
        L76:
            r1 = r1 | r20
            goto L7b
        L79:
            r2 = r33
        L7b:
            r20 = 196608(0x30000, float:2.75506E-40)
            r21 = r10 & r20
            r22 = 65536(0x10000, float:9.1835E-41)
            r23 = 131072(0x20000, float:1.83671E-40)
            r8 = r34
            if (r21 != 0) goto L94
            boolean r24 = r12.O(r8)
            if (r24 == 0) goto L90
            r24 = r23
            goto L92
        L90:
            r24 = r22
        L92:
            r1 = r1 | r24
        L94:
            r24 = 1572864(0x180000, float:2.204052E-39)
            r24 = r10 & r24
            r13 = r35
            if (r24 != 0) goto La9
            boolean r25 = r12.C(r13)
            if (r25 == 0) goto La5
            r25 = 1048576(0x100000, float:1.469368E-39)
            goto La7
        La5:
            r25 = 524288(0x80000, float:7.34684E-40)
        La7:
            r1 = r1 | r25
        La9:
            r25 = 12582912(0xc00000, float:1.7632415E-38)
            r25 = r10 & r25
            r6 = 0
            if (r25 != 0) goto Lbd
            boolean r25 = r12.C(r6)
            if (r25 == 0) goto Lb9
            r25 = 8388608(0x800000, float:1.1754944E-38)
            goto Lbb
        Lb9:
            r25 = 4194304(0x400000, float:5.877472E-39)
        Lbb:
            r1 = r1 | r25
        Lbd:
            r25 = 100663296(0x6000000, float:2.4074124E-35)
            r25 = r10 & r25
            if (r25 != 0) goto Ld0
            boolean r25 = r12.C(r6)
            if (r25 == 0) goto Lcc
            r25 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lce
        Lcc:
            r25 = 33554432(0x2000000, float:9.403955E-38)
        Lce:
            r1 = r1 | r25
        Ld0:
            r25 = 805306368(0x30000000, float:4.656613E-10)
            r25 = r10 & r25
            r7 = r36
            if (r25 != 0) goto Le5
            boolean r26 = r12.O(r7)
            if (r26 == 0) goto Le1
            r26 = 536870912(0x20000000, float:1.0842022E-19)
            goto Le3
        Le1:
            r26 = 268435456(0x10000000, float:2.524355E-29)
        Le3:
            r1 = r1 | r26
        Le5:
            r26 = r11 & 6
            if (r26 != 0) goto Lf7
            boolean r26 = r12.O(r9)
            if (r26 == 0) goto Lf2
            r26 = 4
            goto Lf4
        Lf2:
            r26 = 2
        Lf4:
            r26 = r11 | r26
            goto Lf9
        Lf7:
            r26 = r11
        Lf9:
            r27 = r11 & 48
            if (r27 != 0) goto L10a
            boolean r27 = r12.O(r15)
            if (r27 == 0) goto L106
            r25 = 32
            goto L108
        L106:
            r25 = 16
        L108:
            r26 = r26 | r25
        L10a:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L11e
            r3 = r39
            boolean r25 = r12.O(r3)
            if (r25 == 0) goto L119
            r21 = 256(0x100, float:3.59E-43)
            goto L11b
        L119:
            r21 = 128(0x80, float:1.8E-43)
        L11b:
            r26 = r26 | r21
            goto L120
        L11e:
            r3 = r39
        L120:
            r6 = r11 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L131
            r6 = r40
            boolean r24 = r12.d(r6)
            if (r24 == 0) goto L12e
            r16 = r17
        L12e:
            r26 = r26 | r16
            goto L133
        L131:
            r6 = r40
        L133:
            r0 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r0 != 0) goto L144
            r0 = r41
            boolean r16 = r12.O(r0)
            if (r16 == 0) goto L141
            r18 = r19
        L141:
            r26 = r26 | r18
            goto L146
        L144:
            r0 = r41
        L146:
            r16 = r11 & r20
            if (r16 != 0) goto L155
            r0 = 0
            boolean r16 = r12.O(r0)
            if (r16 == 0) goto L153
            r22 = r23
        L153:
            r26 = r26 | r22
        L155:
            r0 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r0 & r1
            r16 = r1
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            r7 = 0
            if (r0 != r1) goto L16e
            r0 = 74899(0x12493, float:1.04956E-40)
            r0 = r26 & r0
            r1 = 74898(0x12492, float:1.04954E-40)
            if (r0 == r1) goto L16c
            goto L16e
        L16c:
            r0 = r7
            goto L16f
        L16e:
            r0 = 1
        L16f:
            r1 = r16 & 1
            boolean r0 = r12.s(r1, r0)
            if (r0 == 0) goto L31a
            r0 = 73215547(0x45d2e3b, float:2.5999653E-36)
            r12.P(r0)
            java.lang.Object r0 = r12.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L189
            Q.l r0 = J3.C1344j.c(r12)
        L189:
            Q.k r0 = (Q.k) r0
            r12.Y(r7)
            java.lang.Object r7 = r12.A()
            if (r7 != r1) goto L19e
            Nj.B r7 = new Nj.B
            r2 = 8
            r7.<init>(r2)
            r12.t(r7)
        L19e:
            oi.l r7 = (p308oi.l) r7
            r2 = 0
            O0.i r19 = p447w1.v.b(r14, r2, r7)
            if (r4 != 0) goto L1b1
            if (r29 == 0) goto L1ae
            long r2 = r9.f78698j
        L1ab:
            r22 = r2
            goto L1b9
        L1ae:
            long r2 = r9.f78693e
            goto L1ab
        L1b1:
            if (r29 != 0) goto L1b6
            long r2 = r9.f78689a
            goto L1ab
        L1b6:
            long r2 = r9.f78697i
            goto L1ab
        L1b9:
            if (r15 != 0) goto L1cd
            r1 = 73531126(0x461fef6, float:2.6565695E-36)
            r12.P(r1)
            r2 = 0
            r12.Y(r2)
            r25 = r0
            r8 = r2
            r6 = 0
            r17 = 1
            goto L2b9
        L1cd:
            r2 = 0
            r3 = -828912021(0xffffffffce97ce6b, float:-1.2734437E9)
            r12.P(r3)
            int r3 = r16 >> 9
            r3 = r3 & 14
            int r7 = r26 << 3
            r7 = r7 & 896(0x380, float:1.256E-42)
            r3 = r3 | r7
            java.lang.Object r7 = r12.A()
            if (r7 != r1) goto L1eb
            M0.q r7 = new M0.q
            r7.<init>()
            r12.t(r7)
        L1eb:
            M0.q r7 = (M0.q) r7
            java.lang.Object r2 = r12.A()
            if (r2 != r1) goto L1fc
            r21 = 0
            z0.C0 r2 = C4.f.h(r21)
            r12.t(r2)
        L1fc:
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            boolean r20 = r12.O(r0)
            r24 = r2
            java.lang.Object r2 = r12.A()
            if (r20 != 0) goto L210
            if (r2 != r1) goto L20d
            goto L210
        L20d:
            r20 = r3
            goto L21b
        L210:
            w0.W3 r2 = new w0.W3
            r20 = r3
            r3 = 0
            r2.<init>(r0, r7, r3)
            r12.t(r2)
        L21b:
            oi.p r2 = (p308oi.p) r2
            p506z0.V.g(r0, r2, r12)
            java.lang.Object r2 = p042bi.v.m0(r7)
            Q.j r2 = (Q.j) r2
            if (r4 != 0) goto L22b
            float r3 = r15.f78805f
            goto L249
        L22b:
            boolean r3 = r2 instanceof Q.m.b
            if (r3 == 0) goto L232
            float r3 = r15.f78801b
            goto L249
        L232:
            boolean r3 = r2 instanceof Q.g
            if (r3 == 0) goto L239
            float r3 = r15.f78803d
            goto L249
        L239:
            boolean r3 = r2 instanceof Q.d
            if (r3 == 0) goto L240
            float r3 = r15.f78802c
            goto L249
        L240:
            boolean r3 = r2 instanceof Q.b
            if (r3 == 0) goto L247
            float r3 = r15.f78804e
            goto L249
        L247:
            float r3 = r15.f78800a
        L249:
            java.lang.Object r7 = r12.A()
            if (r7 != r1) goto L264
            I.c r7 = new I.c
            r25 = r0
            O1.f r0 = new O1.f
            r0.<init>(r3)
            I.T0 r5 = I.i1.f6770c
            r6 = 12
            r8 = 0
            r7.<init>(r0, r5, r8, r6)
            r12.t(r7)
            goto L266
        L264:
            r25 = r0
        L266:
            I.c r7 = (I.C1231c) r7
            O1.f r0 = new O1.f
            r0.<init>(r3)
            boolean r5 = r12.C(r7)
            boolean r6 = r12.d(r3)
            r5 = r5 | r6
            r6 = r20 & 14
            r6 = r6 ^ 6
            r8 = 4
            if (r6 <= r8) goto L283
            boolean r6 = r12.c(r4)
            if (r6 != 0) goto L287
        L283:
            r6 = r20 & 6
            if (r6 != r8) goto L289
        L287:
            r6 = 1
            goto L28a
        L289:
            r6 = 0
        L28a:
            r5 = r5 | r6
            boolean r6 = r12.C(r2)
            r5 = r5 | r6
            java.lang.Object r6 = r12.A()
            if (r5 != 0) goto L29e
            if (r6 != r1) goto L299
            goto L29e
        L299:
            r2 = r7
            r8 = 0
            r17 = 1
            goto L2af
        L29e:
            w0.X3 r1 = new w0.X3
            r5 = r2
            r2 = r7
            r7 = 0
            r6 = r24
            r8 = 0
            r17 = 1
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r12.t(r1)
            r6 = r1
        L2af:
            oi.p r6 = (p308oi.p) r6
            p506z0.V.g(r0, r6, r12)
            I.n<T, V extends I.s> r6 = r2.f6717c
            r12.Y(r8)
        L2b9:
            if (r6 == 0) goto L2c8
            z0.C0 r0 = r6.f6803b
            java.lang.Object r0 = r0.getValue()
            O1.f r0 = (O1.f) r0
            float r0 = r0.f14397a
        L2c5:
            r18 = r0
            goto L2ca
        L2c8:
            float r0 = (float) r8
            goto L2c5
        L2ca:
            w0.j0 r0 = new w0.j0
            r3 = r29
            r2 = r32
            r4 = r33
            r5 = r34
            r7 = r40
            r8 = r41
            r1 = r9
            r6 = r13
            r9 = r16
            r13 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = -990050154(0xffffffffc4fd0896, float:-2024.2683)
            H0.h r0 = H0.i.c(r1, r13, r0, r12)
            r1 = r9 & 14
            int r2 = r9 >> 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            r2 = r9 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            int r2 = r9 >> 15
            r3 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r3
            r1 = r1 | r2
            int r2 = r26 << 21
            r3 = 1879048192(0x70000000, float:1.5845633E29)
            r2 = r2 & r3
            r1 = r1 | r2
            r13 = 192(0xc0, float:2.69E-43)
            r3 = r32
            r4 = r36
            r8 = r39
            r10 = r0
            r11 = r12
            r7 = r18
            r2 = r19
            r5 = r22
            r9 = r25
            r0 = r29
            r12 = r1
            r1 = r31
            p446w0.C6455m5.b(r0, r1, r2, r3, r4, r5, r7, r8, r9, r10, r11, r12, r13)
            goto L31e
        L31a:
            r11 = r12
            r11.I()
        L31e:
            z0.S0 r0 = r11.a0()
            if (r0 == 0) goto L34c
            r1 = r0
            w0.e0 r0 = new w0.e0
            r3 = r31
            r4 = r32
            r5 = r33
            r6 = r34
            r7 = r35
            r8 = r36
            r9 = r37
            r11 = r39
            r12 = r40
            r13 = r41
            r28 = r1
            r2 = r14
            r10 = r15
            r1 = r29
            r14 = r43
            r15 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = r28
            r1.f85921d = r0
        L34c:
            return
    }
}
