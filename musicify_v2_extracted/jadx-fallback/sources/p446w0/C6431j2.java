package p446w0;

/* JADX INFO: renamed from: w0.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6431j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79280a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79281b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f79282c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f79283d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f79284e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f79285f = 0.0f;

    static {
            r0 = 48
            float r0 = (float) r0
            p446w0.C6431j2.f79280a = r0
            p446w0.C6431j2.f79281b = r0
            r0 = 12
            float r0 = (float) r0
            p446w0.C6431j2.f79282c = r0
            r0 = 8
            float r0 = (float) r0
            p446w0.C6431j2.f79283d = r0
            r0 = 112(0x70, float:1.57E-43)
            float r0 = (float) r0
            p446w0.C6431j2.f79284e = r0
            r0 = 280(0x118, float:3.92E-43)
            float r0 = (float) r0
            p446w0.C6431j2.f79285f = r0
            return
    }

    public static final void a(O0.i r26, I.C1230b0 r27, p506z0.InterfaceC7000t0 r28, K.p1 r29, V0.f0 r30, long r31, float r33, float r34, H0.h r35, p506z0.InterfaceC6988n r36, int r37) {
            r1 = r26
            r4 = r27
            r0 = r29
            r10 = r35
            r2 = 848986741(0x329a8275, float:1.7987285E-8)
            r3 = r36
            z0.q r2 = r3.i(r2)
            boolean r3 = r2.O(r1)
            if (r3 == 0) goto L19
            r3 = 4
            goto L1a
        L19:
            r3 = 2
        L1a:
            r3 = r37 | r3
            boolean r5 = r2.O(r4)
            if (r5 == 0) goto L25
            r5 = 32
            goto L27
        L25:
            r5 = 16
        L27:
            r3 = r3 | r5
            boolean r5 = r2.O(r0)
            if (r5 == 0) goto L31
            r5 = 2048(0x800, float:2.87E-42)
            goto L33
        L31:
            r5 = 1024(0x400, float:1.435E-42)
        L33:
            r3 = r3 | r5
            r8 = r30
            boolean r5 = r2.O(r8)
            if (r5 == 0) goto L3f
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L41
        L3f:
            r5 = 8192(0x2000, float:1.148E-41)
        L41:
            r3 = r3 | r5
            r11 = r31
            boolean r5 = r2.f(r11)
            if (r5 == 0) goto L4d
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L4f
        L4d:
            r5 = 65536(0x10000, float:9.1835E-41)
        L4f:
            r3 = r3 | r5
            r9 = r33
            boolean r5 = r2.d(r9)
            if (r5 == 0) goto L5b
            r5 = 1048576(0x100000, float:1.469368E-39)
            goto L5d
        L5b:
            r5 = 524288(0x80000, float:7.34684E-40)
        L5d:
            r3 = r3 | r5
            r5 = r34
            boolean r7 = r2.d(r5)
            if (r7 == 0) goto L69
            r7 = 8388608(0x800000, float:1.1754944E-38)
            goto L6b
        L69:
            r7 = 4194304(0x400000, float:5.877472E-39)
        L6b:
            r3 = r3 | r7
            r7 = 0
            boolean r13 = r2.O(r7)
            if (r13 == 0) goto L76
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            goto L78
        L76:
            r13 = 33554432(0x2000000, float:9.403955E-38)
        L78:
            r3 = r3 | r13
            boolean r13 = r2.C(r10)
            if (r13 == 0) goto L82
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            goto L84
        L82:
            r13 = 268435456(0x10000000, float:2.524355E-29)
        L84:
            r18 = r3 | r13
            r3 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r18 & r3
            r13 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 == r13) goto L92
            r3 = 1
            goto L93
        L92:
            r3 = 0
        L93:
            r13 = r18 & 1
            boolean r3 = r2.s(r13, r3)
            if (r3 == 0) goto L1ff
            int r3 = r18 >> 3
            r3 = r3 & 14
            r13 = 48
            r3 = r3 | r13
            r3 = r3 & 126(0x7e, float:1.77E-43)
            java.lang.String r13 = "DropDownMenu"
            I.C0 r3 = I.P0.d(r4, r13, r2, r3)
            y0.A r13 = p486y0.A.FastSpatial
            I.E r13 = p446w0.U2.b(r13, r2)
            y0.A r7 = p486y0.A.FastEffects
            I.E r7 = p446w0.U2.b(r7, r2)
            I.T0 r16 = I.i1.f6768a
            I.b0 r6 = r3.f6558a
            z0.C0 r14 = r6.f6712b
            java.lang.Object r14 = r14.getValue()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            r15 = 143964305(0x894b891, float:8.950817E-34)
            r2.P(r15)
            r21 = 1061997773(0x3f4ccccd, float:0.8)
            r22 = 1065353216(0x3f800000, float:1.0)
            if (r14 == 0) goto Ld7
            r23 = r22
        Ld5:
            r14 = 0
            goto Lda
        Ld7:
            r23 = r21
            goto Ld5
        Lda:
            r2.Y(r14)
            java.lang.Float r14 = java.lang.Float.valueOf(r23)
            z0.C0 r15 = r3.f6561d
            java.lang.Object r24 = r15.getValue()
            java.lang.Boolean r24 = (java.lang.Boolean) r24
            boolean r24 = r24.booleanValue()
            r25 = r3
            r3 = 143964305(0x894b891, float:8.950817E-34)
            r2.P(r3)
            if (r24 == 0) goto Lf9
            r21 = r22
        Lf9:
            r3 = 0
            r2.Y(r3)
            java.lang.Float r20 = java.lang.Float.valueOf(r21)
            r25.e()
            r3 = -745957716(0xffffffffd38996ac, float:-1.1818767E12)
            r2.P(r3)
            r3 = 0
            r2.Y(r3)
            r21 = 1
            r17 = 0
            r11 = r16
            r16 = r2
            r2 = r15
            r15 = r11
            r12 = r14
            r11 = r25
            r14 = r13
            r13 = r20
            I.C0$d r12 = I.P0.c(r11, r12, r13, r14, r15, r16, r17)
            r11 = r16
            z0.C0 r6 = r6.f6712b
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r13 = 892761509(0x353675a5, float:6.797148E-7)
            r11.P(r13)
            r14 = 0
            if (r6 == 0) goto L13c
            r6 = r22
            goto L13d
        L13c:
            r6 = r14
        L13d:
            r11.Y(r3)
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r11.P(r13)
            if (r2 == 0) goto L154
            goto L156
        L154:
            r22 = r14
        L156:
            r11.Y(r3)
            java.lang.Float r13 = java.lang.Float.valueOf(r22)
            r25.e()
            r2 = 2839488(0x2b53c0, float:3.97897E-39)
            r11.P(r2)
            r11.Y(r3)
            r14 = r12
            r12 = r6
            r6 = r14
            r14 = r7
            r16 = r11
            r11 = r25
            I.C0$d r7 = I.P0.c(r11, r12, r13, r14, r15, r16, r17)
            r11 = r16
            z0.E1 r2 = p312p1.H0.f67803a
            java.lang.Object r2 = r11.y(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            O0.i$a r12 = O0.i.a.f14365a
            boolean r13 = r11.c(r2)
            boolean r14 = r11.O(r6)
            r13 = r13 | r14
            r14 = r18 & 112(0x70, float:1.57E-43)
            r15 = 32
            if (r14 == r15) goto L196
            r14 = r3
            goto L198
        L196:
            r14 = r21
        L198:
            r3 = r13 | r14
            boolean r13 = r11.O(r7)
            r3 = r3 | r13
            java.lang.Object r13 = r11.A()
            if (r3 != 0) goto L1a9
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r3) goto L1ab
        L1a9:
            r3 = r2
            goto L1b1
        L1ab:
            r2 = r13
            r13 = r21
            r19 = 0
            goto L1bf
        L1b1:
            w0.d2 r2 = new w0.d2
            r5 = r28
            r13 = r21
            r19 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            r11.t(r2)
        L1bf:
            oi.l r2 = (p308oi.l) r2
            O0.i r2 = V0.L.a(r12, r2)
            w0.f2 r3 = new w0.f2
            r3.<init>(r1, r0, r10)
            r4 = -1463404422(0xffffffffa8c6387a, float:-2.2006909E-14)
            H0.h r20 = H0.i.c(r4, r13, r3, r11)
            int r3 = r18 >> 9
            r4 = r3 & 112(0x70, float:1.57E-43)
            r5 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 | r5
            r3 = r3 & 896(0x380, float:1.256E-42)
            r3 = r3 | r4
            int r4 = r18 >> 6
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r4
            r3 = r3 | r5
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r4
            r3 = r3 | r5
            r5 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r5
            r22 = r3 | r4
            r23 = 8
            r15 = 0
            r13 = r31
            r18 = r34
            r12 = r8
            r17 = r9
            r21 = r11
            r11 = r2
            p446w0.C6455m5.a(r11, r12, r13, r15, r17, r18, r19, r20, r21, r22, r23)
            r11 = r21
            goto L203
        L1ff:
            r11 = r2
            r11.I()
        L203:
            z0.S0 r12 = r11.a0()
            if (r12 == 0) goto L220
            w0.e2 r0 = new w0.e2
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r8 = r33
            r9 = r34
            r11 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
            r12.f85921d = r0
        L220:
            return
    }

    public static final void b(H0.h r16, p308oi.a r17, O0.i.a r18, H0.h r19, boolean r20, p446w0.C6375b2 r21, S.T0 r22, p506z0.InterfaceC6988n r23, int r24) {
            r1 = r16
            r4 = r19
            r8 = r20
            r0 = r21
            r2 = r22
            r3 = r24
            r5 = -1325192924(0xffffffffb1032924, float:-1.9086395E-9)
            r6 = r23
            z0.q r12 = r6.i(r5)
            r5 = r3 & 6
            if (r5 != 0) goto L24
            boolean r5 = r12.C(r1)
            if (r5 == 0) goto L21
            r5 = 4
            goto L22
        L21:
            r5 = 2
        L22:
            r5 = r5 | r3
            goto L25
        L24:
            r5 = r3
        L25:
            r6 = r3 & 48
            r10 = r17
            if (r6 != 0) goto L37
            boolean r6 = r12.C(r10)
            if (r6 == 0) goto L34
            r6 = 32
            goto L36
        L34:
            r6 = 16
        L36:
            r5 = r5 | r6
        L37:
            r6 = r3 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L4a
            r6 = r18
            boolean r7 = r12.O(r6)
            if (r7 == 0) goto L46
            r7 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r7 = 128(0x80, float:1.8E-43)
        L48:
            r5 = r5 | r7
            goto L4c
        L4a:
            r6 = r18
        L4c:
            r7 = r3 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L5c
            boolean r7 = r12.C(r4)
            if (r7 == 0) goto L59
            r7 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r7 = 1024(0x400, float:1.435E-42)
        L5b:
            r5 = r5 | r7
        L5c:
            r7 = r3 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L6d
            r7 = 0
            boolean r7 = r12.C(r7)
            if (r7 == 0) goto L6a
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L6c
        L6a:
            r7 = 8192(0x2000, float:1.148E-41)
        L6c:
            r5 = r5 | r7
        L6d:
            r7 = 196608(0x30000, float:2.75506E-40)
            r7 = r7 & r3
            if (r7 != 0) goto L7e
            boolean r7 = r12.c(r8)
            if (r7 == 0) goto L7b
            r7 = 131072(0x20000, float:1.83671E-40)
            goto L7d
        L7b:
            r7 = 65536(0x10000, float:9.1835E-41)
        L7d:
            r5 = r5 | r7
        L7e:
            r7 = 1572864(0x180000, float:2.204052E-39)
            r7 = r7 & r3
            if (r7 != 0) goto L8f
            boolean r7 = r12.O(r0)
            if (r7 == 0) goto L8c
            r7 = 1048576(0x100000, float:1.469368E-39)
            goto L8e
        L8c:
            r7 = 524288(0x80000, float:7.34684E-40)
        L8e:
            r5 = r5 | r7
        L8f:
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r7 = r7 & r3
            if (r7 != 0) goto La0
            boolean r7 = r12.O(r2)
            if (r7 == 0) goto L9d
            r7 = 8388608(0x800000, float:1.1754944E-38)
            goto L9f
        L9d:
            r7 = 4194304(0x400000, float:5.877472E-39)
        L9f:
            r5 = r5 | r7
        La0:
            r7 = 100663296(0x6000000, float:2.4074124E-35)
            r7 = r7 & r3
            r6 = 0
            if (r7 != 0) goto Lb2
            boolean r7 = r12.O(r6)
            if (r7 == 0) goto Laf
            r7 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb1
        Laf:
            r7 = 33554432(0x2000000, float:9.403955E-38)
        Lb1:
            r5 = r5 | r7
        Lb2:
            r7 = 38347923(0x2492493, float:1.4777644E-37)
            r7 = r7 & r5
            r9 = 38347922(0x2492492, float:1.4777643E-37)
            r13 = 1
            if (r7 == r9) goto Lbe
            r7 = r13
            goto Lbf
        Lbe:
            r7 = 0
        Lbf:
            r5 = r5 & r13
            boolean r5 = r12.s(r5, r7)
            if (r5 == 0) goto L15b
            r5 = 0
            r14 = 0
            r7 = 6
            w0.D3 r7 = p446w0.C3.a(r5, r7, r14, r13)
            r11 = 24
            r9 = 0
            r5 = r18
            O0.i r6 = K.U.b(r5, r6, r7, r8, r9, r10, r11)
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.e(r6, r5)
            float r6 = p446w0.C6431j2.f79281b
            float r7 = p446w0.C6431j2.f79285f
            float r9 = p446w0.C6431j2.f79284e
            r10 = 8
            O0.i r5 = S.C2062f1.r(r5, r9, r6, r7, r10)
            O0.i r5 = S.O0.e(r5, r2)
            O0.e$b r6 = O0.c.a.f14349k
            S.e$k r7 = S.C2057e.f18731a
            r9 = 48
            S.a1 r6 = S.Y0.a(r7, r6, r12, r9)
            int r7 = r12.K()
            z0.J0 r10 = r12.T()
            O0.i r5 = O0.h.c(r5, r12)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r14 = r12.f86139S
            if (r14 == 0) goto L115
            r12.H(r11)
            goto L118
        L115:
            r12.r()
        L118:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r11, r12)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r6, r12)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            boolean r10 = r12.f86139S
            if (r10 != 0) goto L136
            java.lang.Object r10 = r12.A()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r7)
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 != 0) goto L139
        L136:
            F9.b.b(r7, r12, r7, r6)
        L139:
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r6, r12)
            z0.E1 r5 = p446w0.o6.f79570a
            java.lang.Object r5 = r12.y(r5)
            w0.n6 r5 = (p446w0.n6) r5
            z1.X r5 = r5.f79460m
            w0.i2 r6 = new w0.i2
            r6.<init>(r4, r0, r8, r1)
            r7 = 865999929(0x339e1c39, float:7.362582E-8)
            H0.h r6 = H0.i.c(r7, r13, r6, r12)
            p446w0.S5.a(r5, r6, r12, r9)
            r12.Y(r13)
            goto L15e
        L15b:
            r12.I()
        L15e:
            z0.S0 r9 = r12.a0()
            if (r9 == 0) goto L174
            w0.c2 r0 = new w0.c2
            r6 = r21
            r7 = r2
            r5 = r8
            r2 = r17
            r8 = r3
            r3 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L174:
            return
    }
}
