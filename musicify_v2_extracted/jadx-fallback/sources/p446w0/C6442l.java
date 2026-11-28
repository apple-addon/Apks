package p446w0;

/* JADX INFO: renamed from: w0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6442l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79334a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79335b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f79336c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f79337d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final S.T0 f79338e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final S.T0 f79339f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final S.T0 f79340g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p506z0.T f79341h = null;

    static {
            r0 = 280(0x118, float:3.92E-43)
            float r0 = (float) r0
            p446w0.C6442l.f79334a = r0
            r0 = 560(0x230, float:7.85E-43)
            float r0 = (float) r0
            p446w0.C6442l.f79335b = r0
            r0 = 8
            float r0 = (float) r0
            p446w0.C6442l.f79336c = r0
            r0 = 12
            float r0 = (float) r0
            p446w0.C6442l.f79337d = r0
            r0 = 24
            float r0 = (float) r0
            S.T0 r1 = new S.T0
            r1.<init>(r0, r0, r0, r0)
            p446w0.C6442l.f79338e = r1
            r1 = 16
            float r1 = (float) r1
            r2 = 0
            r3 = 7
            S.O0.b(r2, r2, r2, r1, r3)
            S.T0 r1 = S.O0.b(r2, r2, r2, r1, r3)
            p446w0.C6442l.f79339f = r1
            S.T0 r0 = S.O0.b(r2, r2, r2, r0, r3)
            p446w0.C6442l.f79340g = r0
            Ba.k0 r0 = new Ba.k0
            r1 = 6
            r0.<init>(r1)
            z0.T r1 = new z0.T
            r1.<init>(r0)
            p446w0.C6442l.f79341h = r1
            return
    }

    public static final void a(H0.h r30, O0.i.a r31, p308oi.p r32, H0.h r33, V0.f0 r34, long r35, float r37, long r38, long r40, long r42, long r44, p506z0.InterfaceC6988n r46, int r47) {
            r0 = 1378716401(0x522d8af1, float:1.863401E11)
            r1 = r46
            z0.q r11 = r1.i(r0)
            r0 = r47 | 48
            r1 = 0
            boolean r1 = r11.C(r1)
            if (r1 == 0) goto L15
            r1 = 256(0x100, float:3.59E-43)
            goto L17
        L15:
            r1 = 128(0x80, float:1.8E-43)
        L17:
            r0 = r0 | r1
            r15 = r32
            boolean r1 = r11.C(r15)
            if (r1 == 0) goto L23
            r1 = 2048(0x800, float:2.87E-42)
            goto L25
        L23:
            r1 = 1024(0x400, float:1.435E-42)
        L25:
            r0 = r0 | r1
            r14 = r33
            boolean r1 = r11.C(r14)
            if (r1 == 0) goto L31
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L33
        L31:
            r1 = 8192(0x2000, float:1.148E-41)
        L33:
            r0 = r0 | r1
            r2 = r34
            boolean r1 = r11.O(r2)
            if (r1 == 0) goto L3f
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L41
        L3f:
            r1 = 65536(0x10000, float:9.1835E-41)
        L41:
            r0 = r0 | r1
            r3 = r35
            boolean r1 = r11.f(r3)
            if (r1 == 0) goto L4d
            r1 = 1048576(0x100000, float:1.469368E-39)
            goto L4f
        L4d:
            r1 = 524288(0x80000, float:7.34684E-40)
        L4f:
            r0 = r0 | r1
            r7 = r37
            boolean r1 = r11.d(r7)
            if (r1 == 0) goto L5b
            r1 = 8388608(0x800000, float:1.1754944E-38)
            goto L5d
        L5b:
            r1 = 4194304(0x400000, float:5.877472E-39)
        L5d:
            r0 = r0 | r1
            r5 = r38
            boolean r1 = r11.f(r5)
            if (r1 == 0) goto L69
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            goto L6b
        L69:
            r1 = 33554432(0x2000000, float:9.403955E-38)
        L6b:
            r0 = r0 | r1
            r8 = r40
            boolean r1 = r11.f(r8)
            if (r1 == 0) goto L77
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            goto L79
        L77:
            r1 = 268435456(0x10000000, float:2.524355E-29)
        L79:
            r0 = r0 | r1
            r12 = r42
            boolean r1 = r11.f(r12)
            if (r1 == 0) goto L89
            r1 = 4
        L83:
            r46 = r0
            r10 = r1
            r0 = r44
            goto L8b
        L89:
            r1 = 2
            goto L83
        L8b:
            boolean r16 = r11.f(r0)
            if (r16 == 0) goto L94
            r16 = 32
            goto L96
        L94:
            r16 = 16
        L96:
            r10 = r10 | r16
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r46 & r16
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            r2 = 1
            if (r0 != r1) goto Lac
            r0 = r10 & 19
            r1 = 18
            if (r0 == r1) goto Laa
            goto Lac
        Laa:
            r0 = 0
            goto Lad
        Lac:
            r0 = r2
        Lad:
            r1 = r46 & 1
            boolean r0 = r11.s(r1, r0)
            if (r0 == 0) goto Led
            O0.i$a r1 = O0.i.a.f14365a
            w0.f r12 = new w0.f
            r23 = r30
            r17 = r42
            r19 = r44
            r21 = r5
            r13 = r15
            r15 = r8
            r12.<init>(r13, r14, r15, r17, r19, r21, r23)
            r0 = -652798794(0xffffffffd91714b6, float:-2.6578433E15)
            H0.h r10 = H0.i.c(r0, r2, r12, r11)
            int r0 = r46 >> 12
            r2 = r0 & 112(0x70, float:1.57E-43)
            r5 = 12582918(0xc00006, float:1.7632424E-38)
            r2 = r2 | r5
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            int r2 = r46 >> 9
            r5 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r5
            r12 = r0 | r2
            r8 = 0
            r9 = 0
            r5 = 0
            r13 = 104(0x68, float:1.46E-43)
            r2 = r34
            p446w0.C6455m5.a(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13)
            r14 = r1
            goto Lf2
        Led:
            r11.I()
            r14 = r31
        Lf2:
            z0.S0 r0 = r11.a0()
            if (r0 == 0) goto L115
            w0.c r12 = new w0.c
            r13 = r30
            r15 = r32
            r16 = r33
            r17 = r34
            r18 = r35
            r20 = r37
            r21 = r38
            r23 = r40
            r25 = r42
            r27 = r44
            r29 = r47
            r12.<init>(r13, r14, r15, r16, r17, r18, r20, r21, r23, r25, r27, r29)
            r0.f85921d = r12
        L115:
            return
    }

    public static final void b(H0.h r7, p506z0.InterfaceC6988n r8, int r9) {
            r0 = -917637668(0xffffffffc94df5dc, float:-843613.75)
            z0.q r8 = r8.i(r0)
            r0 = r9 & 147(0x93, float:2.06E-43)
            r1 = 1
            r2 = 146(0x92, float:2.05E-43)
            if (r0 == r2) goto L10
            r0 = r1
            goto L11
        L10:
            r0 = 0
        L11:
            r2 = r9 & 1
            boolean r0 = r8.s(r2, r0)
            if (r0 == 0) goto L79
            java.lang.Object r0 = r8.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r2) goto L29
            w0.h r0 = new w0.h
            r0.<init>()
            r8.t(r0)
        L29:
            m1.a0 r0 = (p252m1.InterfaceC5434a0) r0
            O0.i$a r2 = O0.i.a.f14365a
            int r3 = r8.K()
            z0.J0 r4 = r8.T()
            O0.i r2 = O0.h.c(r2, r8)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r6 = r8.f86139S
            if (r6 == 0) goto L4b
            r8.H(r5)
            goto L4e
        L4b:
            r8.r()
        L4e:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r5, r8)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r0, r8)
            o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
            boolean r4 = r8.f86139S
            if (r4 != 0) goto L6c
            java.lang.Object r4 = r8.A()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L6f
        L6c:
            F9.b.b(r3, r8, r3, r0)
        L6f:
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r0, r8)
            r0 = 6
            I.B0.g(r0, r7, r8, r1)
            goto L7c
        L79:
            r8.I()
        L7c:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L89
            cb.C0 r0 = new cb.C0
            r0.<init>(r7, r9)
            r8.f85921d = r0
        L89:
            return
    }

    public static final void c(p308oi.a r26, H0.h r27, O0.i r28, p308oi.p r29, p308oi.p r30, H0.h r31, V0.f0 r32, long r33, long r35, long r37, long r39, float r41, S1.H r42, p506z0.InterfaceC6988n r43, int r44, int r45) {
            r0 = r44
            r1 = r45
            r2 = -867616355(0xffffffffcc49399d, float:-5.274994E7)
            r3 = r43
            z0.q r7 = r3.i(r2)
            r2 = r0 & 6
            if (r2 != 0) goto L1e
            r2 = r26
            boolean r5 = r7.C(r2)
            if (r5 == 0) goto L1b
            r5 = 4
            goto L1c
        L1b:
            r5 = 2
        L1c:
            r5 = r5 | r0
            goto L21
        L1e:
            r2 = r26
            r5 = r0
        L21:
            r6 = r0 & 48
            if (r6 != 0) goto L34
            r6 = r27
            boolean r10 = r7.C(r6)
            if (r10 == 0) goto L30
            r10 = 32
            goto L32
        L30:
            r10 = 16
        L32:
            r5 = r5 | r10
            goto L36
        L34:
            r6 = r27
        L36:
            r10 = r0 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L49
            r10 = r28
            boolean r13 = r7.O(r10)
            if (r13 == 0) goto L45
            r13 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r13 = 128(0x80, float:1.8E-43)
        L47:
            r5 = r5 | r13
            goto L4b
        L49:
            r10 = r28
        L4b:
            r13 = r0 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L5f
            r13 = r29
            boolean r16 = r7.C(r13)
            if (r16 == 0) goto L5a
            r16 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r16 = 1024(0x400, float:1.435E-42)
        L5c:
            r5 = r5 | r16
            goto L61
        L5f:
            r13 = r29
        L61:
            r3 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L72
            r3 = 0
            boolean r3 = r7.C(r3)
            if (r3 == 0) goto L6f
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r3 = 8192(0x2000, float:1.148E-41)
        L71:
            r5 = r5 | r3
        L72:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r0
            if (r3 != 0) goto L87
            r3 = r30
            boolean r16 = r7.C(r3)
            if (r16 == 0) goto L82
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L84
        L82:
            r16 = 65536(0x10000, float:9.1835E-41)
        L84:
            r5 = r5 | r16
            goto L89
        L87:
            r3 = r30
        L89:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r0 & r16
            r4 = r31
            if (r16 != 0) goto L9e
            boolean r17 = r7.C(r4)
            if (r17 == 0) goto L9a
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto L9c
        L9a:
            r17 = 524288(0x80000, float:7.34684E-40)
        L9c:
            r5 = r5 | r17
        L9e:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r0 & r17
            r8 = r32
            if (r17 != 0) goto Lb3
            boolean r18 = r7.O(r8)
            if (r18 == 0) goto Laf
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb1
        Laf:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lb1:
            r5 = r5 | r18
        Lb3:
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            r18 = r0 & r18
            r9 = r33
            if (r18 != 0) goto Lc8
            boolean r19 = r7.f(r9)
            if (r19 == 0) goto Lc4
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc6
        Lc4:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        Lc6:
            r5 = r5 | r19
        Lc8:
            r19 = 805306368(0x30000000, float:4.656613E-10)
            r19 = r0 & r19
            r11 = r35
            if (r19 != 0) goto Ldd
            boolean r21 = r7.f(r11)
            if (r21 == 0) goto Ld9
            r21 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ldb
        Ld9:
            r21 = 268435456(0x10000000, float:2.524355E-29)
        Ldb:
            r5 = r5 | r21
        Ldd:
            r21 = r1 & 6
            r14 = r37
            if (r21 != 0) goto Lf1
            boolean r23 = r7.f(r14)
            if (r23 == 0) goto Lec
            r16 = 4
            goto Lee
        Lec:
            r16 = 2
        Lee:
            r16 = r1 | r16
            goto Lf3
        Lf1:
            r16 = r1
        Lf3:
            r23 = r1 & 48
            r2 = r39
            if (r23 != 0) goto L106
            boolean r23 = r7.f(r2)
            if (r23 == 0) goto L102
            r17 = 32
            goto L104
        L102:
            r17 = 16
        L104:
            r16 = r16 | r17
        L106:
            r0 = r1 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L11a
            r0 = r41
            boolean r17 = r7.d(r0)
            if (r17 == 0) goto L115
            r19 = 256(0x100, float:3.59E-43)
            goto L117
        L115:
            r19 = 128(0x80, float:1.8E-43)
        L117:
            r16 = r16 | r19
            goto L11c
        L11a:
            r0 = r41
        L11c:
            r0 = r1 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L132
            r0 = r42
            boolean r17 = r7.O(r0)
            if (r17 == 0) goto L12b
            r21 = 2048(0x800, float:2.87E-42)
            goto L12d
        L12b:
            r21 = 1024(0x400, float:1.435E-42)
        L12d:
            r16 = r16 | r21
        L12f:
            r0 = r16
            goto L135
        L132:
            r0 = r42
            goto L12f
        L135:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r5 & r16
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            r3 = 1
            if (r1 != r2) goto L149
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            if (r1 == r2) goto L147
            goto L149
        L147:
            r1 = 0
            goto L14a
        L149:
            r1 = r3
        L14a:
            r2 = r5 & 1
            boolean r1 = r7.s(r2, r1)
            if (r1 == 0) goto L18a
            w0.k r10 = new w0.k
            r21 = r39
            r16 = r41
            r24 = r6
            r17 = r11
            r23 = r13
            r19 = r14
            r11 = r30
            r14 = r33
            r12 = r4
            r13 = r8
            r10.<init>(r11, r12, r13, r14, r16, r17, r19, r21, r23, r24)
            r1 = 527420759(0x1f6fcd57, float:5.0780072E-20)
            H0.h r6 = H0.i.c(r1, r3, r10, r7)
            r1 = r5 & 14
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            int r2 = r5 >> 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            int r0 = r0 >> 3
            r0 = r0 & 896(0x380, float:1.256E-42)
            r8 = r1 | r0
            r9 = 0
            r3 = r26
            r4 = r28
            r5 = r42
            d(r3, r4, r5, r6, r7, r8, r9)
            goto L18d
        L18a:
            r7.I()
        L18d:
            z0.S0 r0 = r7.a0()
            if (r0 == 0) goto L1bd
            r1 = r0
            w0.b r0 = new w0.b
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r7 = r32
            r8 = r33
            r10 = r35
            r12 = r37
            r14 = r39
            r16 = r41
            r17 = r42
            r18 = r44
            r19 = r45
            r25 = r1
            r1 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r10, r12, r14, r16, r17, r18, r19)
            r1 = r25
            r1.f85921d = r0
        L1bd:
            return
    }

    public static final void d(p308oi.a r10, O0.i r11, S1.H r12, H0.h r13, p506z0.InterfaceC6988n r14, int r15, int r16) {
            r0 = 24925658(0x17c55da, float:4.6346686E-38)
            z0.q r0 = r14.i(r0)
            r1 = r15 & 6
            if (r1 != 0) goto L16
            boolean r1 = r0.C(r10)
            if (r1 == 0) goto L13
            r1 = 4
            goto L14
        L13:
            r1 = 2
        L14:
            r1 = r1 | r15
            goto L17
        L16:
            r1 = r15
        L17:
            r2 = r16 & 2
            if (r2 == 0) goto L1e
            r1 = r1 | 48
            goto L2e
        L1e:
            r3 = r15 & 48
            if (r3 != 0) goto L2e
            boolean r3 = r0.O(r11)
            if (r3 == 0) goto L2b
            r3 = 32
            goto L2d
        L2b:
            r3 = 16
        L2d:
            r1 = r1 | r3
        L2e:
            r3 = r16 & 4
            if (r3 == 0) goto L35
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L45
        L35:
            r6 = r15 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L45
            boolean r6 = r0.O(r12)
            if (r6 == 0) goto L42
            r6 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r6 = 128(0x80, float:1.8E-43)
        L44:
            r1 = r1 | r6
        L45:
            r6 = r15 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L55
            boolean r6 = r0.C(r13)
            if (r6 == 0) goto L52
            r6 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r6 = 1024(0x400, float:1.435E-42)
        L54:
            r1 = r1 | r6
        L55:
            r6 = r1 & 1171(0x493, float:1.641E-42)
            r7 = 0
            r8 = 1170(0x492, float:1.64E-42)
            r9 = 1
            if (r6 == r8) goto L5f
            r6 = r9
            goto L60
        L5f:
            r6 = r7
        L60:
            r1 = r1 & r9
            boolean r1 = r0.s(r1, r6)
            if (r1 == 0) goto L86
            if (r2 == 0) goto L6b
            O0.i$a r11 = O0.i.a.f14365a
        L6b:
            if (r3 == 0) goto L73
            S1.H r12 = new S1.H
            r1 = 7
            r12.<init>(r1, r7, r7)
        L73:
            z0.T r1 = p446w0.C6442l.f79341h
            java.lang.Object r1 = r0.y(r1)
            w0.w r1 = (p446w0.InterfaceC6518w) r1
            w0.x r2 = new w0.x
            r2.<init>(r10, r11, r12, r13)
            r1.a(r2, r0, r7)
        L83:
            r2 = r11
            r3 = r12
            goto L8a
        L86:
            r0.I()
            goto L83
        L8a:
            z0.S0 r11 = r0.a0()
            if (r11 == 0) goto L9c
            com.apple.mediaservices.amsuikit.pageview.sheets.g r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.g
            r1 = r10
            r4 = r13
            r5 = r15
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.f85921d = r0
        L9c:
            return
    }
}
