package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S1.T f79667a = null;

    static {
            S1.T r0 = new S1.T
            r1 = 14
            r2 = 1
            r0.<init>(r2, r1)
            p446w0.r.f79667a = r0
            return
    }

    public static final void a(boolean r31, p308oi.a r32, O0.i r33, long r34, K.p1 r36, S1.T r37, V0.f0 r38, long r39, float r41, float r42, H0.h r43, p506z0.InterfaceC6988n r44, int r45, int r46) {
            r15 = r46
            r0 = 4
            r2 = 128(0x80, float:1.8E-43)
            r3 = 1725609375(0x66dab59f, float:5.164131E23)
            r4 = r44
            z0.q r3 = r4.i(r3)
            r4 = r31
            boolean r5 = r3.c(r4)
            if (r5 == 0) goto L18
            r5 = r0
            goto L19
        L18:
            r5 = 2
        L19:
            r5 = r45 | r5
            r6 = r45 & 48
            if (r6 != 0) goto L2e
            r6 = r32
            boolean r8 = r3.C(r6)
            if (r8 == 0) goto L2a
            r8 = 32
            goto L2c
        L2a:
            r8 = 16
        L2c:
            r5 = r5 | r8
            goto L30
        L2e:
            r6 = r32
        L30:
            r0 = r0 & r15
            if (r0 == 0) goto L38
            r5 = r5 | 384(0x180, float:5.38E-43)
            r8 = r33
            goto L45
        L38:
            r8 = r33
            boolean r9 = r3.O(r8)
            if (r9 == 0) goto L43
            r9 = 256(0x100, float:3.59E-43)
            goto L44
        L43:
            r9 = r2
        L44:
            r5 = r5 | r9
        L45:
            r9 = 207872(0x32c00, float:2.91291E-40)
            r5 = r5 | r9
            r9 = r15 & 64
            if (r9 != 0) goto L58
            r9 = r38
            boolean r10 = r3.O(r9)
            if (r10 == 0) goto L5a
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto L5c
        L58:
            r9 = r38
        L5a:
            r10 = 524288(0x80000, float:7.34684E-40)
        L5c:
            r5 = r5 | r10
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r10 = r45 & r10
            if (r10 != 0) goto L78
            r10 = r15 & 128(0x80, float:1.8E-43)
            if (r10 != 0) goto L72
            r10 = r39
            boolean r12 = r3.f(r10)
            if (r12 == 0) goto L74
            r12 = 8388608(0x800000, float:1.1754944E-38)
            goto L76
        L72:
            r10 = r39
        L74:
            r12 = 4194304(0x400000, float:5.877472E-39)
        L76:
            r5 = r5 | r12
            goto L7a
        L78:
            r10 = r39
        L7a:
            r12 = 100663296(0x6000000, float:2.4074124E-35)
            r12 = r12 | r5
            r13 = r15 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L87
            r12 = 905969664(0x36000000, float:1.9073486E-6)
            r12 = r12 | r5
        L84:
            r5 = r42
            goto L9b
        L87:
            r5 = 805306368(0x30000000, float:4.656613E-10)
            r5 = r45 & r5
            if (r5 != 0) goto L84
            r5 = r42
            boolean r14 = r3.d(r5)
            if (r14 == 0) goto L98
            r14 = 536870912(0x20000000, float:1.0842022E-19)
            goto L9a
        L98:
            r14 = 268435456(0x10000000, float:2.524355E-29)
        L9a:
            r12 = r12 | r14
        L9b:
            r14 = 306783379(0x12492493, float:6.34695E-28)
            r14 = r14 & r12
            r44 = 32
            r7 = 306783378(0x12492492, float:6.3469493E-28)
            r16 = 1
            r1 = 0
            if (r14 != r7) goto Lab
            r7 = r1
            goto Lad
        Lab:
            r7 = r16
        Lad:
            r14 = r12 & 1
            boolean r7 = r3.s(r14, r7)
            if (r7 == 0) goto L20e
            r3.z0()
            r7 = r45 & 1
            r14 = -3727361(0xffffffffffc71fff, float:NaN)
            r17 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r18 = -57345(0xffffffffffff1fff, float:NaN)
            if (r7 == 0) goto Led
            boolean r7 = r3.g0()
            if (r7 == 0) goto Lcc
            goto Led
        Lcc:
            r3.I()
            r0 = r12 & r18
            r7 = r15 & 64
            if (r7 == 0) goto Ld7
            r0 = r12 & r14
        Ld7:
            r2 = r2 & r15
            if (r2 == 0) goto Ldc
            r0 = r0 & r17
        Ldc:
            r1 = r34
            r23 = r36
            r13 = r37
            r27 = r41
            r28 = r5
            r20 = r8
            r24 = r9
            r25 = r10
            goto L145
        Led:
            if (r0 == 0) goto Lf2
            O0.i$a r0 = O0.i.a.f14365a
            goto Lf3
        Lf2:
            r0 = r8
        Lf3:
            float r7 = (float) r1
            int r8 = java.lang.Float.floatToRawIntBits(r7)
            long r1 = (long) r8
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r7 = (long) r7
            long r1 = r1 << r44
            r20 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r20
            long r1 = r1 | r7
            K.p1 r7 = K.i1.b(r3)
            r8 = r12 & r18
            r18 = r15 & 64
            if (r18 == 0) goto L11f
            float r8 = p446w0.C6368a2.f78882a
            y0.J r8 = p486y0.z.f84793c
            V0.f0 r8 = p446w0.C6391d4.b(r8, r3)
            r9 = r12 & r14
        L11c:
            r12 = 128(0x80, float:1.8E-43)
            goto L123
        L11f:
            r12 = r9
            r9 = r8
            r8 = r12
            goto L11c
        L123:
            r12 = r12 & r15
            if (r12 == 0) goto L130
            float r10 = p446w0.C6368a2.f78882a
            y0.m r10 = p486y0.z.f84791a
            long r10 = p446w0.C6478q0.e(r10, r3)
            r9 = r9 & r17
        L130:
            float r12 = p446w0.C6368a2.f78882a
            if (r13 == 0) goto L136
            float r5 = p446w0.C6368a2.f78883b
        L136:
            S1.T r13 = p446w0.r.f79667a
            r20 = r0
            r28 = r5
            r23 = r7
            r24 = r8
            r0 = r9
            r25 = r10
            r27 = r12
        L145:
            r3.Z()
            java.lang.Object r5 = r3.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r7) goto L15a
            I.b0 r5 = new I.b0
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r5.<init>(r8)
            r3.t(r5)
        L15a:
            I.b0 r5 = (I.C1230b0) r5
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r4)
            r5.I(r8)
            z0.C0 r8 = r5.f6712b
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L18d
            z0.C0 r8 = r5.f6713c
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L180
            goto L18d
        L180:
            r0 = 1166965571(0x458e7b43, float:4559.4077)
            r3.P(r0)
            r0 = 0
            r3.Y(r0)
            r0 = r3
            goto L1ff
        L18d:
            r8 = 1165905588(0x457e4eb4, float:4068.919)
            r3.P(r8)
            java.lang.Object r8 = r3.A()
            if (r8 != r7) goto L1a7
            long r8 = V0.l0.f23288b
            V0.l0 r10 = new V0.l0
            r10.<init>(r8)
            z0.C0 r8 = C4.f.h(r10)
            r3.t(r8)
        L1a7:
            z0.t0 r8 = (p506z0.InterfaceC7000t0) r8
            z0.E1 r9 = p312p1.C5675o0.f67966h
            java.lang.Object r9 = r3.y(r9)
            O1.c r9 = (O1.c) r9
            boolean r10 = r3.O(r9)
            java.lang.Object r11 = r3.A()
            if (r10 != 0) goto L1bd
            if (r11 != r7) goto L1cb
        L1bd:
            x0.Y r11 = new x0.Y
            a7.b r7 = new a7.b
            r10 = 3
            r7.<init>(r8, r10)
            r11.<init>(r1, r9, r7)
            r3.t(r11)
        L1cb:
            x0.Y r11 = (p466x0.Y) r11
            w0.q r19 = new w0.q
            r29 = r43
            r21 = r5
            r22 = r8
            r19.<init>(r20, r21, r22, r23, r24, r25, r27, r28, r29)
            r5 = r19
            r7 = -917492520(0xffffffffc9502cd8, float:-852685.5)
            r8 = r16
            H0.h r5 = H0.i.c(r7, r8, r5, r3)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | 3456(0xd80, float:4.843E-42)
            r7 = 0
            r38 = r0
            r37 = r3
            r36 = r5
            r34 = r6
            r39 = r7
            r33 = r11
            r35 = r13
            S1.C2116k.a(r33, r34, r35, r36, r37, r38, r39)
            r0 = r37
            r3 = 0
            r0.Y(r3)
        L1ff:
            r4 = r1
            r7 = r13
            r3 = r20
            r6 = r23
            r8 = r24
            r9 = r25
            r11 = r27
            r12 = r28
            goto L21e
        L20e:
            r0 = r3
            r0.I()
            r6 = r36
            r7 = r37
            r12 = r5
            r3 = r8
            r8 = r9
            r9 = r10
            r4 = r34
            r11 = r41
        L21e:
            z0.S0 r0 = r0.a0()
            if (r0 == 0) goto L238
            r1 = r0
            w0.o r0 = new w0.o
            r2 = r32
            r13 = r43
            r14 = r45
            r30 = r1
            r1 = r31
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r11, r12, r13, r14, r15)
            r1 = r30
            r1.f85921d = r0
        L238:
            return
    }

    public static final void b(H0.h r24, p308oi.a r25, O0.i.a r26, H0.h r27, boolean r28, p446w0.C6375b2 r29, S.T0 r30, p506z0.InterfaceC6988n r31, int r32, int r33) {
            r8 = r32
            r0 = 1
            r1 = -532959117(0xffffffffe03bb073, float:-5.4097744E19)
            r2 = r31
            z0.q r1 = r2.i(r1)
            r10 = r25
            boolean r2 = r1.C(r10)
            if (r2 == 0) goto L17
            r2 = 32
            goto L19
        L17:
            r2 = 16
        L19:
            r2 = r2 | r8
            r3 = r2 | 384(0x180, float:5.38E-43)
            r4 = r33 & 8
            if (r4 == 0) goto L25
            r3 = r2 | 3456(0xd80, float:4.843E-42)
        L22:
            r2 = r27
            goto L37
        L25:
            r2 = r8 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L22
            r2 = r27
            boolean r5 = r1.C(r2)
            if (r5 == 0) goto L34
            r5 = 2048(0x800, float:2.87E-42)
            goto L36
        L34:
            r5 = 1024(0x400, float:1.435E-42)
        L36:
            r3 = r3 | r5
        L37:
            r5 = 113991680(0x6cb6000, float:7.650117E-35)
            r3 = r3 | r5
            r5 = 38347923(0x2492493, float:1.4777644E-37)
            r5 = r5 & r3
            r6 = 38347922(0x2492492, float:1.4777643E-37)
            if (r5 == r6) goto L46
            r5 = r0
            goto L47
        L46:
            r5 = 0
        L47:
            r6 = r3 & 1
            boolean r5 = r1.s(r6, r5)
            if (r5 == 0) goto Le5
            r1.z0()
            r5 = r8 & 1
            r6 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r5 == 0) goto L71
            boolean r5 = r1.g0()
            if (r5 == 0) goto L60
            goto L71
        L60:
            r1.I()
            r0 = r3 & r6
            r11 = r26
            r13 = r28
            r14 = r29
            r15 = r30
            r31 = r1
        L6f:
            r12 = r2
            goto Ld0
        L71:
            O0.i$a r5 = O0.i.a.f14365a
            if (r4 == 0) goto L76
            r2 = 0
        L76:
            float r4 = p446w0.C6368a2.f78882a
            z0.E1 r4 = p446w0.C6478q0.f79637a
            java.lang.Object r4 = r1.y(r4)
            w0.o0 r4 = (p446w0.C6464o0) r4
            w0.b2 r7 = r4.f79526h0
            if (r7 != 0) goto Lc5
            w0.b2 r11 = new w0.b2
            y0.m r7 = p486y0.y.f84787g
            long r12 = p446w0.C6478q0.d(r4, r7)
            y0.m r7 = p486y0.y.f84788h
            long r14 = p446w0.C6478q0.d(r4, r7)
            y0.m r7 = p486y0.y.f84790j
            long r16 = p446w0.C6478q0.d(r4, r7)
            y0.m r7 = p486y0.y.f84781a
            r31 = r1
            long r0 = p446w0.C6478q0.d(r4, r7)
            float r7 = p486y0.y.f84782b
            long r18 = V0.C2558y.b(r0, r7)
            y0.m r0 = p486y0.y.f84783c
            long r0 = p446w0.C6478q0.d(r4, r0)
            float r7 = p486y0.y.f84784d
            long r20 = V0.C2558y.b(r0, r7)
            y0.m r0 = p486y0.y.f84785e
            long r0 = p446w0.C6478q0.d(r4, r0)
            float r7 = p486y0.y.f84786f
            long r22 = V0.C2558y.b(r0, r7)
            r11.<init>(r12, r14, r16, r18, r20, r22)
            r4.f79526h0 = r11
            r7 = r11
            goto Lc7
        Lc5:
            r31 = r1
        Lc7:
            r0 = r3 & r6
            S.T0 r1 = p446w0.C6368a2.f78884c
            r15 = r1
            r11 = r5
            r14 = r7
            r13 = 1
            goto L6f
        Ld0:
            r31.Z()
            r1 = 268435454(0xffffffe, float:2.5243546E-29)
            r17 = r0 & r1
            r9 = r24
            r16 = r31
            p446w0.C6431j2.b(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            goto Lf3
        Le5:
            r16 = r1
            r16.I()
            r3 = r26
            r5 = r28
            r6 = r29
            r7 = r30
            r4 = r2
        Lf3:
            z0.S0 r10 = r16.a0()
            if (r10 == 0) goto L106
            w0.p r0 = new w0.p
            r1 = r24
            r2 = r25
            r9 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L106:
            return
    }
}
