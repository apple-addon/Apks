package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f69038a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f69039b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f69040c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f69041d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f69042e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f69043f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f69044g = 0.0f;

    static {
            r0 = 30
            float r0 = (float) r0
            p331q0.W0.f69038a = r0
            r0 = 16
            float r0 = (float) r0
            p331q0.W0.f69039b = r0
            r0 = 8
            float r0 = (float) r0
            p331q0.W0.f69040c = r0
            r1 = 6
            float r1 = (float) r1
            p331q0.W0.f69041d = r1
            p331q0.W0.f69042e = r0
            r0 = 48
            float r0 = (float) r0
            p331q0.W0.f69043f = r0
            r0 = 68
            float r0 = (float) r0
            p331q0.W0.f69044g = r0
            return
    }

    public static final void a(H0.h r17, H0.h r18, p506z0.InterfaceC6988n r19, int r20) {
            r0 = r17
            r1 = r18
            r2 = r20
            r3 = 1302703572(0x4da5add4, float:3.4745408E8)
            r4 = r19
            z0.q r3 = r4.i(r3)
            boolean r4 = r3.C(r0)
            if (r4 == 0) goto L17
            r4 = 4
            goto L18
        L17:
            r4 = 2
        L18:
            r4 = r4 | r2
            boolean r5 = r3.C(r1)
            if (r5 == 0) goto L22
            r5 = 32
            goto L24
        L22:
            r5 = 16
        L24:
            r4 = r4 | r5
            r5 = r4 & 19
            r6 = 1
            r7 = 18
            r8 = 0
            if (r5 == r7) goto L2f
            r5 = r6
            goto L30
        L2f:
            r5 = r8
        L30:
            r7 = r4 & 1
            boolean r5 = r3.s(r7, r5)
            if (r5 == 0) goto L13e
            O0.i$a r9 = O0.i.a.f14365a
            float r12 = p331q0.W0.f69040c
            r13 = 0
            float r10 = p331q0.W0.f69039b
            r11 = 0
            r14 = 10
            O0.i r5 = S.O0.j(r9, r10, r11, r12, r13, r14)
            java.lang.Object r7 = r3.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r10) goto L56
            q0.T0 r7 = new q0.T0
            r7.<init>()
            r3.t(r7)
        L56:
            m1.a0 r7 = (p252m1.InterfaceC5434a0) r7
            int r10 = r3.K()
            z0.J0 r11 = r3.T()
            O0.i r5 = O0.h.c(r5, r3)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r3.G()
            boolean r13 = r3.f86139S
            if (r13 == 0) goto L76
            r3.H(r12)
            goto L79
        L76:
            r3.r()
        L79:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r13, r3)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r7, r3)
            o1.g$a$b r11 = p291o1.InterfaceC5563g.a.f66772g
            boolean r14 = r3.f86139S
            if (r14 != 0) goto L97
            java.lang.Object r14 = r3.A()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r10)
            boolean r14 = kotlin.jvm.internal.l.c(r14, r15)
            if (r14 != 0) goto L9a
        L97:
            F9.b.b(r10, r3, r10, r11)
        L9a:
            o1.g$a$d r10 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r10, r3)
            java.lang.String r5 = "text"
            O0.i r5 = p252m1.D.b(r9, r5)
            r14 = 0
            float r15 = p331q0.W0.f69041d
            O0.i r5 = S.O0.h(r5, r14, r15, r6)
            O0.e r14 = O0.c.a.f14339a
            m1.a0 r15 = S.C2076l.d(r14, r8)
            int r8 = r3.K()
            z0.J0 r6 = r3.T()
            O0.i r5 = O0.h.c(r5, r3)
            r3.G()
            r16 = r4
            boolean r4 = r3.f86139S
            if (r4 == 0) goto Lcb
            r3.H(r12)
            goto Lce
        Lcb:
            r3.r()
        Lce:
            p506z0.H1.c(r15, r13, r3)
            p506z0.H1.c(r6, r7, r3)
            boolean r4 = r3.f86139S
            if (r4 != 0) goto Le6
            java.lang.Object r4 = r3.A()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
            if (r4 != 0) goto Le9
        Le6:
            F9.b.b(r8, r3, r8, r11)
        Le9:
            p506z0.H1.c(r5, r10, r3)
            r4 = r16 & 14
            r5 = 1
            I.B0.g(r4, r0, r3, r5)
            java.lang.String r4 = "action"
            O0.i r4 = p252m1.D.b(r9, r4)
            r5 = 0
            m1.a0 r5 = S.C2076l.d(r14, r5)
            int r6 = r3.K()
            z0.J0 r8 = r3.T()
            O0.i r4 = O0.h.c(r4, r3)
            r3.G()
            boolean r9 = r3.f86139S
            if (r9 == 0) goto L114
            r3.H(r12)
            goto L117
        L114:
            r3.r()
        L117:
            p506z0.H1.c(r5, r13, r3)
            p506z0.H1.c(r8, r7, r3)
            boolean r5 = r3.f86139S
            if (r5 != 0) goto L12f
            java.lang.Object r5 = r3.A()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            boolean r5 = kotlin.jvm.internal.l.c(r5, r7)
            if (r5 != 0) goto L132
        L12f:
            F9.b.b(r6, r3, r6, r11)
        L132:
            p506z0.H1.c(r4, r10, r3)
            int r4 = r16 >> 3
            r4 = r4 & 14
            r5 = 1
            G4.C1135c.e(r4, r1, r3, r5, r5)
            goto L141
        L13e:
            r3.I()
        L141:
            z0.S0 r3 = r3.a0()
            if (r3 == 0) goto L14f
            com.apple.android.music.browse.k r4 = new com.apple.android.music.browse.k
            r5 = 1
            r4.<init>(r0, r1, r2, r5)
            r3.f85921d = r4
        L14f:
            return
    }

    public static final void b(O0.i r22, H0.h r23, p003a0.a r24, long r25, long r27, float r29, H0.h r30, p506z0.InterfaceC6988n r31, int r32) {
            r2 = r23
            r9 = r30
            r10 = r32
            r0 = -662779944(0xffffffffd87ec7d8, float:-1.1205371E15)
            r1 = r31
            z0.q r0 = r1.i(r0)
            r1 = r10 & 6
            r11 = r22
            if (r1 != 0) goto L20
            boolean r1 = r0.O(r11)
            if (r1 == 0) goto L1d
            r1 = 4
            goto L1e
        L1d:
            r1 = 2
        L1e:
            r1 = r1 | r10
            goto L21
        L20:
            r1 = r10
        L21:
            r3 = r10 & 48
            if (r3 != 0) goto L31
            boolean r3 = r0.C(r2)
            if (r3 == 0) goto L2e
            r3 = 32
            goto L30
        L2e:
            r3 = 16
        L30:
            r1 = r1 | r3
        L31:
            r3 = r10 & 384(0x180, float:5.38E-43)
            r4 = 0
            if (r3 != 0) goto L42
            boolean r3 = r0.c(r4)
            if (r3 == 0) goto L3f
            r3 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r3 = 128(0x80, float:1.8E-43)
        L41:
            r1 = r1 | r3
        L42:
            r3 = r10 & 3072(0xc00, float:4.305E-42)
            r12 = r24
            if (r3 != 0) goto L54
            boolean r3 = r0.O(r12)
            if (r3 == 0) goto L51
            r3 = 2048(0x800, float:2.87E-42)
            goto L53
        L51:
            r3 = 1024(0x400, float:1.435E-42)
        L53:
            r1 = r1 | r3
        L54:
            r3 = r10 & 24576(0x6000, float:3.4438E-41)
            r13 = r25
            if (r3 != 0) goto L66
            boolean r3 = r0.f(r13)
            if (r3 == 0) goto L63
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L65
        L63:
            r3 = 8192(0x2000, float:1.148E-41)
        L65:
            r1 = r1 | r3
        L66:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r10
            r6 = r27
            if (r3 != 0) goto L79
            boolean r3 = r0.f(r6)
            if (r3 == 0) goto L76
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L78
        L76:
            r3 = 65536(0x10000, float:9.1835E-41)
        L78:
            r1 = r1 | r3
        L79:
            r3 = 1572864(0x180000, float:2.204052E-39)
            r5 = r10 & r3
            r8 = r29
            if (r5 != 0) goto L8d
            boolean r5 = r0.d(r8)
            if (r5 == 0) goto L8a
            r5 = 1048576(0x100000, float:1.469368E-39)
            goto L8c
        L8a:
            r5 = 524288(0x80000, float:7.34684E-40)
        L8c:
            r1 = r1 | r5
        L8d:
            r5 = 12582912(0xc00000, float:1.7632415E-38)
            r5 = r5 & r10
            if (r5 != 0) goto L9e
            boolean r5 = r0.C(r9)
            if (r5 == 0) goto L9b
            r5 = 8388608(0x800000, float:1.1754944E-38)
            goto L9d
        L9b:
            r5 = 4194304(0x400000, float:5.877472E-39)
        L9d:
            r1 = r1 | r5
        L9e:
            r5 = 4793491(0x492493, float:6.717112E-39)
            r5 = r5 & r1
            r15 = 4793490(0x492492, float:6.71711E-39)
            r31 = r3
            r3 = 1
            if (r5 == r15) goto Lab
            r4 = r3
        Lab:
            r5 = r1 & 1
            boolean r4 = r0.s(r5, r4)
            if (r4 == 0) goto Lf5
            r0.z0()
            r4 = r10 & 1
            if (r4 == 0) goto Lc4
            boolean r4 = r0.g0()
            if (r4 == 0) goto Lc1
            goto Lc4
        Lc1:
            r0.I()
        Lc4:
            r0.Z()
            b3.i r4 = new b3.i
            r5 = 1
            r4.<init>(r2, r5, r9)
            r5 = -1429068516(0xffffffffaad2251c, float:-3.7329243E-13)
            H0.h r18 = H0.i.c(r5, r3, r4, r0)
            r3 = r1 & 14
            r3 = r3 | r31
            int r4 = r1 >> 6
            r5 = r4 & 112(0x70, float:1.57E-43)
            r3 = r3 | r5
            r5 = r4 & 896(0x380, float:1.256E-42)
            r3 = r3 | r5
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r4
            int r1 = r1 >> 3
            r4 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r4
            r20 = r3 | r1
            r21 = 16
            r19 = r0
            r15 = r6
            r17 = r8
            p331q0.c1.a(r11, r12, r13, r15, r17, r18, r19, r20, r21)
            goto Lfa
        Lf5:
            r19 = r0
            r19.I()
        Lfa:
            z0.S0 r11 = r19.a0()
            if (r11 == 0) goto L111
            q0.R0 r0 = new q0.R0
            r1 = r22
            r3 = r24
            r4 = r25
            r6 = r27
            r8 = r29
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10)
            r11.f85921d = r0
        L111:
            return
    }

    public static final void c(p331q0.E0 r25, O0.i r26, p003a0.a r27, long r28, long r30, long r32, float r34, p506z0.InterfaceC6988n r35, int r36) {
            r1 = r25
            r11 = r36
            r0 = 258660814(0xf6ad9ce, float:1.15790384E-29)
            r2 = r35
            z0.q r0 = r2.i(r0)
            r2 = r11 & 6
            if (r2 != 0) goto L25
            r2 = r11 & 8
            if (r2 != 0) goto L1a
            boolean r2 = r0.O(r1)
            goto L1e
        L1a:
            boolean r2 = r0.C(r1)
        L1e:
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r11
            goto L26
        L25:
            r2 = r11
        L26:
            r3 = r2 | 432(0x1b0, float:6.05E-43)
            r4 = r11 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L2e
            r3 = r2 | 1456(0x5b0, float:2.04E-42)
        L2e:
            r2 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto L34
            r3 = r3 | 8192(0x2000, float:1.148E-41)
        L34:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r11
            if (r2 != 0) goto L3c
            r2 = 65536(0x10000, float:9.1835E-41)
            r3 = r3 | r2
        L3c:
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r11
            if (r2 != 0) goto L44
            r2 = 524288(0x80000, float:7.34684E-40)
            r3 = r3 | r2
        L44:
            r2 = 12582912(0xc00000, float:1.7632415E-38)
            r3 = r3 | r2
            r4 = 4793491(0x492493, float:6.717112E-39)
            r4 = r4 & r3
            r5 = 4793490(0x492492, float:6.71711E-39)
            r6 = 1
            if (r4 == r5) goto L53
            r4 = r6
            goto L54
        L53:
            r4 = 0
        L54:
            r5 = r3 & 1
            boolean r4 = r0.s(r5, r4)
            if (r4 == 0) goto L153
            r0.z0()
            r4 = r11 & 1
            r5 = -4193281(0xffffffffffc003ff, float:NaN)
            if (r4 == 0) goto L83
            boolean r4 = r0.g0()
            if (r4 == 0) goto L6d
            goto L83
        L6d:
            r0.I()
            r3 = r3 & r5
            r4 = r26
            r14 = r27
            r15 = r28
            r17 = r30
            r19 = r34
            r35 = r2
            r5 = r3
            r2 = r32
        L80:
            r7 = 0
            goto Lfb
        L83:
            O0.i$a r4 = O0.i.a.f14365a
            z0.E1 r8 = p331q0.D0.f68940a
            java.lang.Object r8 = r0.y(r8)
            q0.C0 r8 = (p331q0.C0) r8
            a0.g r8 = r8.f68934a
            z0.E1 r9 = p331q0.C5777p.f69253a
            java.lang.Object r10 = r0.y(r9)
            q0.o r10 = (p331q0.C5775o) r10
            long r12 = r10.a()
            r10 = 1061997773(0x3f4ccccd, float:0.8)
            long r12 = V0.C2558y.b(r12, r10)
            java.lang.Object r10 = r0.y(r9)
            q0.o r10 = (p331q0.C5775o) r10
            long r14 = r10.c()
            long r12 = F3.m.A(r12, r14)
            java.lang.Object r10 = r0.y(r9)
            q0.o r10 = (p331q0.C5775o) r10
            long r14 = r10.c()
            java.lang.Object r9 = r0.y(r9)
            q0.o r9 = (p331q0.C5775o) r9
            boolean r10 = r9.d()
            if (r10 == 0) goto Ldf
            r35 = r2
            r10 = r3
            long r2 = r9.b()
            r17 = r8
            long r7 = r9.c()
            r9 = 1058642330(0x3f19999a, float:0.6)
            long r7 = V0.C2558y.b(r7, r9)
            long r2 = F3.m.A(r7, r2)
            goto Lee
        Ldf:
            r35 = r2
            r10 = r3
            r17 = r8
            z0.C0 r2 = r9.f69240b
            java.lang.Object r2 = r2.getValue()
            V0.y r2 = (V0.C2558y) r2
            long r2 = r2.f23313a
        Lee:
            r5 = r5 & r10
            r7 = 6
            float r7 = (float) r7
            r23 = r14
            r14 = r17
            r17 = r23
            r19 = r7
            r15 = r12
            goto L80
        Lfb:
            r0.Z()
            java.lang.String r8 = r1.a()
            if (r8 == 0) goto L11b
            r9 = 593497188(0x23600c64, float:1.2145688E-17)
            r0.P(r9)
            q0.P0 r9 = new q0.P0
            r9.<init>(r2, r1, r8)
            r8 = 1843479216(0x6de142b0, float:8.7143434E27)
            H0.h r8 = H0.i.c(r8, r6, r9, r0)
            r0.Y(r7)
        L119:
            r13 = r8
            goto L126
        L11b:
            r8 = 593796152(0x23649c38, float:1.2392985E-17)
            r0.P(r8)
            r0.Y(r7)
            r8 = 0
            goto L119
        L126:
            r7 = 12
            float r7 = (float) r7
            O0.i r12 = S.O0.f(r4, r7)
            Aa.o r7 = new Aa.o
            r8 = 5
            r7.<init>(r1, r8)
            r8 = -261845785(0xfffffffff0648ce7, float:-2.829317E29)
            H0.h r20 = H0.i.c(r8, r6, r7, r0)
            r6 = r5 & 896(0x380, float:1.256E-42)
            r6 = r6 | r35
            int r5 = r5 >> 3
            r7 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r7
            r22 = r6 | r5
            r21 = r0
            b(r12, r13, r14, r15, r17, r19, r20, r21, r22)
            r8 = r2
            r2 = r4
            r3 = r14
            r4 = r15
            r6 = r17
            r10 = r19
            goto L164
        L153:
            r21 = r0
            r21.I()
            r2 = r26
            r3 = r27
            r4 = r28
            r6 = r30
            r8 = r32
            r10 = r34
        L164:
            z0.S0 r12 = r21.a0()
            if (r12 == 0) goto L171
            q0.Q0 r0 = new q0.Q0
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11)
            r12.f85921d = r0
        L171:
            return
    }

    public static final void d(H0.h r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = 343813818(0x147e2eba, float:1.2832938E-26)
            z0.q r13 = r13.i(r0)
            boolean r0 = r13.C(r12)
            r1 = 2
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = r1
        L11:
            r0 = r0 | r14
            r2 = r0 & 3
            r3 = 1
            r4 = 0
            if (r2 == r1) goto L1a
            r1 = r3
            goto L1b
        L1a:
            r1 = r4
        L1b:
            r2 = r0 & 1
            boolean r1 = r13.s(r2, r1)
            if (r1 == 0) goto Lc7
            java.lang.Object r1 = r13.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L30
            q0.V0 r1 = p331q0.V0.f69034a
            r13.t(r1)
        L30:
            m1.a0 r1 = (p252m1.InterfaceC5434a0) r1
            O0.i$a r2 = O0.i.a.f14365a
            int r5 = r13.K()
            z0.J0 r6 = r13.T()
            O0.i r7 = O0.h.c(r2, r13)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r9 = r13.f86139S
            if (r9 == 0) goto L52
            r13.H(r8)
            goto L55
        L52:
            r13.r()
        L55:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r9, r13)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r1, r13)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            boolean r10 = r13.f86139S
            if (r10 != 0) goto L73
            java.lang.Object r10 = r13.A()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r5)
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 != 0) goto L76
        L73:
            F9.b.b(r5, r13, r5, r6)
        L76:
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r7, r5, r13)
            float r7 = p331q0.W0.f69039b
            float r10 = p331q0.W0.f69041d
            O0.i r2 = S.O0.g(r2, r7, r10)
            O0.e r7 = O0.c.a.f14339a
            m1.a0 r4 = S.C2076l.d(r7, r4)
            int r7 = r13.K()
            z0.J0 r10 = r13.T()
            O0.i r2 = O0.h.c(r2, r13)
            r13.G()
            boolean r11 = r13.f86139S
            if (r11 == 0) goto La0
            r13.H(r8)
            goto La3
        La0:
            r13.r()
        La3:
            p506z0.H1.c(r4, r9, r13)
            p506z0.H1.c(r10, r1, r13)
            boolean r1 = r13.f86139S
            if (r1 != 0) goto Lbb
            java.lang.Object r1 = r13.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 != 0) goto Lbe
        Lbb:
            F9.b.b(r7, r13, r7, r6)
        Lbe:
            p506z0.H1.c(r2, r5, r13)
            r0 = r0 & 14
            G4.C1135c.e(r0, r12, r13, r3, r3)
            goto Lca
        Lc7:
            r13.I()
        Lca:
            z0.S0 r13 = r13.a0()
            if (r13 == 0) goto Ld8
            W.x0 r0 = new W.x0
            r1 = 1
            r0.<init>(r12, r14, r1)
            r13.f85921d = r0
        Ld8:
            return
    }
}
