package p446w0;

/* JADX INFO: renamed from: w0.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6522w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79914a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79915b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f79916c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I.C1270w f79917d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final I.C1270w f79918e = null;

    static {
            r0 = 240(0xf0, float:3.36E-43)
            float r0 = (float) r0
            p446w0.C6522w3.f79914a = r0
            float r0 = p486y0.C6903x.f84778a
            float r0 = p486y0.C6903x.f84778a
            p446w0.C6522w3.f79915b = r0
            float r0 = p486y0.C6890j.f84553a
            float r0 = p486y0.C6890j.f84553a
            p446w0.C6522w3.f79916c = r0
            I.w r0 = p486y0.B.f84180a
            I.w r0 = p486y0.B.f84180a
            p446w0.C6522w3.f79917d = r0
            I.w r0 = p486y0.B.f84182c
            p446w0.C6522w3.f79918e = r0
            return
    }

    public static final void a(O0.i r35, long r36, float r38, long r39, int r41, float r42, p506z0.InterfaceC6988n r43, int r44, int r45) {
            r9 = r44
            r3 = 4
            r4 = 6
            r5 = 8
            r6 = 333154241(0x13db87c1, float:5.5417236E-27)
            r7 = r43
            z0.q r6 = r7.i(r6)
            r7 = 1
            r8 = r45 & 1
            r10 = 2
            if (r8 == 0) goto L1b
            r11 = r9 | 6
            r12 = r11
            r11 = r35
            goto L2f
        L1b:
            r11 = r9 & 6
            if (r11 != 0) goto L2c
            r11 = r35
            boolean r12 = r6.O(r11)
            if (r12 == 0) goto L29
            r12 = r3
            goto L2a
        L29:
            r12 = r10
        L2a:
            r12 = r12 | r9
            goto L2f
        L2c:
            r11 = r35
            r12 = r9
        L2f:
            r13 = r9 & 48
            if (r13 != 0) goto L48
            r13 = r45 & 2
            if (r13 != 0) goto L42
            r13 = r36
            boolean r15 = r6.f(r13)
            if (r15 == 0) goto L44
            r15 = 32
            goto L46
        L42:
            r13 = r36
        L44:
            r15 = 16
        L46:
            r12 = r12 | r15
            goto L4a
        L48:
            r13 = r36
        L4a:
            r3 = r45 & 4
            if (r3 == 0) goto L57
            r12 = r12 | 384(0x180, float:5.38E-43)
            r1 = r38
            r16 = 16
        L54:
            r17 = 32
            goto L70
        L57:
            r16 = 16
            r1 = r9 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L6d
            r1 = r38
            boolean r17 = r6.d(r1)
            if (r17 == 0) goto L68
            r17 = 256(0x100, float:3.59E-43)
            goto L6a
        L68:
            r17 = 128(0x80, float:1.8E-43)
        L6a:
            r12 = r12 | r17
            goto L54
        L6d:
            r1 = r38
            goto L54
        L70:
            r2 = r9 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L8a
            r2 = r45 & 8
            r18 = r5
            r4 = r39
            if (r2 != 0) goto L85
            boolean r19 = r6.f(r4)
            if (r19 == 0) goto L85
            r19 = 2048(0x800, float:2.87E-42)
            goto L87
        L85:
            r19 = 1024(0x400, float:1.435E-42)
        L87:
            r12 = r12 | r19
            goto L8e
        L8a:
            r18 = r5
            r4 = r39
        L8e:
            r16 = r45 & 16
            if (r16 == 0) goto L97
            r12 = r12 | 24576(0x6000, float:3.4438E-41)
        L94:
            r15 = r41
            goto Laa
        L97:
            r15 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L94
            r15 = r41
            boolean r20 = r6.e(r15)
            if (r20 == 0) goto La6
            r20 = 16384(0x4000, float:2.2959E-41)
            goto La8
        La6:
            r20 = 8192(0x2000, float:1.148E-41)
        La8:
            r12 = r12 | r20
        Laa:
            r20 = r45 & 32
            r21 = 196608(0x30000, float:2.75506E-40)
            if (r20 == 0) goto Lb5
            r12 = r12 | r21
            r2 = r42
            goto Lc8
        Lb5:
            r21 = r9 & r21
            r2 = r42
            if (r21 != 0) goto Lc8
            boolean r22 = r6.d(r2)
            if (r22 == 0) goto Lc4
            r22 = 131072(0x20000, float:1.83671E-40)
            goto Lc6
        Lc4:
            r22 = 65536(0x10000, float:9.1835E-41)
        Lc6:
            r12 = r12 | r22
        Lc8:
            r22 = 74899(0x12493, float:1.04956E-40)
            r0 = r12 & r22
            r22 = r10
            r10 = 74898(0x12492, float:1.04954E-40)
            if (r0 == r10) goto Ld6
            r0 = r7
            goto Ld7
        Ld6:
            r0 = 0
        Ld7:
            r10 = r12 & 1
            boolean r0 = r6.s(r10, r0)
            if (r0 == 0) goto L2be
            r6.z0()
            r0 = r9 & 1
            if (r0 == 0) goto L103
            boolean r0 = r6.g0()
            if (r0 == 0) goto Led
            goto L103
        Led:
            r6.I()
            r0 = r45 & 2
            if (r0 == 0) goto Lf6
            r12 = r12 & (-113(0xffffffffffffff8f, float:NaN))
        Lf6:
            r0 = r45 & 8
            if (r0 == 0) goto Lfc
            r12 = r12 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lfc:
            r0 = r1
            r26 = r2
            r3 = r4
        L100:
            r25 = r15
            goto L138
        L103:
            if (r8 == 0) goto L108
            O0.i$a r0 = O0.i.a.f14365a
            r11 = r0
        L108:
            r0 = r45 & 2
            if (r0 == 0) goto L116
            float r0 = p446w0.C6460n3.f79424a
            y0.m r0 = p486y0.G.f84266a
            long r13 = p446w0.C6478q0.e(r0, r6)
            r12 = r12 & (-113(0xffffffffffffff8f, float:NaN))
        L116:
            if (r3 == 0) goto L11b
            float r0 = p446w0.C6460n3.f79424a
            goto L11c
        L11b:
            r0 = r1
        L11c:
            r1 = r45 & 8
            if (r1 == 0) goto L128
            float r1 = p446w0.C6460n3.f79424a
            long r3 = V0.C2558y.f23310h
            r1 = r12 & (-7169(0xffffffffffffe3ff, float:NaN))
            r12 = r1
            goto L129
        L128:
            r3 = r4
        L129:
            if (r16 == 0) goto L12e
            int r1 = p446w0.C6460n3.f79427d
            r15 = r1
        L12e:
            if (r20 == 0) goto L135
            float r1 = p446w0.C6460n3.f79428e
            r26 = r1
            goto L100
        L135:
            r26 = r2
            goto L100
        L138:
            r6.Z()
            z0.E1 r1 = p312p1.C5675o0.f67966h
            java.lang.Object r1 = r6.y(r1)
            O1.c r1 = (O1.c) r1
            X0.j r32 = new X0.j
            float r1 = r1.A1(r0)
            r2 = 0
            r5 = 0
            r8 = 26
            r38 = r1
            r39 = r2
            r37 = r5
            r40 = r8
            r36 = r25
            r35 = r32
            r35.<init>(r36, r37, r38, r39, r40)
            r1 = r35
            r2 = 0
            I.O r5 = I.V.c(r2, r6, r7)
            I.C r8 = I.D.f6597d
            r10 = 6000(0x1770, float:8.408E-42)
            r15 = r22
            r7 = 0
            I.R0 r8 = I.C1251m.f(r10, r7, r8, r15)
            r7 = 6
            I.M r8 = I.C1251m.a(r8, r2, r7)
            r15 = 0
            r19 = 1149698048(0x44870000, float:1080.0)
            r20 = 0
            r22 = 4536(0x11b8, float:6.356E-42)
            r23 = 8
            r35 = r5
            r40 = r6
            r38 = r8
            r36 = r15
            r37 = r19
            r39 = r20
            r41 = r22
            r42 = r23
            I.O$a r5 = I.V.a(r35, r36, r37, r38, r39, r40, r41, r42)
            r8 = r35
            r15 = r41
            Ck.J r7 = new Ck.J
            r15 = r18
            r7.<init>(r15)
            I.X r7 = I.C1251m.b(r7)
            r15 = 6
            I.M r7 = I.C1251m.a(r7, r2, r15)
            r15 = 0
            r18 = 1135869952(0x43b40000, float:360.0)
            r20 = 0
            r22 = 8
            r40 = r6
            r38 = r7
            r35 = r8
            r36 = r15
            r37 = r18
            r39 = r20
            r42 = r22
            r41 = 4536(0x11b8, float:6.356E-42)
            I.O$a r6 = I.V.a(r35, r36, r37, r38, r39, r40, r41, r42)
            r7 = r40
            I.X r15 = new I.X
            I.X$b r2 = new I.X$b
            r2.<init>()
            r2.f6689a = r10
            r18 = 1063172178(0x3f5eb852, float:0.87)
            java.lang.Float r10 = java.lang.Float.valueOf(r18)
            r27 = r0
            r0 = 3000(0xbb8, float:4.204E-42)
            I.X$a r0 = r2.b(r0, r10)
            I.w r10 = p446w0.C6522w3.f79918e
            r0.f500b = r10
            r0 = 1036831949(0x3dcccccd, float:0.1)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r10 = 6000(0x1770, float:8.408E-42)
            r2.b(r10, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r15.<init>(r2)
            r0 = 0
            r2 = 6
            I.M r0 = I.C1251m.a(r15, r0, r2)
            r2 = 1036831949(0x3dcccccd, float:0.1)
            r10 = 1063172178(0x3f5eb852, float:0.87)
            r15 = 0
            r18 = 8
            r38 = r0
            r36 = r2
            r40 = r7
            r35 = r8
            r37 = r10
            r39 = r15
            r42 = r18
            r41 = 4536(0x11b8, float:6.356E-42)
            I.O$a r0 = I.V.a(r35, r36, r37, r38, r39, r40, r41, r42)
            K.f1 r2 = new K.f1
            r8 = 0
            r2.<init>(r8)
            r8 = 1
            O0.i r2 = p447w1.v.b(r11, r8, r2)
            float r10 = p446w0.C6522w3.f79916c
            O0.i r2 = S.C2062f1.n(r2, r10)
            boolean r10 = r7.O(r0)
            r15 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r12
            r8 = 16384(0x4000, float:2.2959E-41)
            if (r15 != r8) goto L230
            r8 = 1
            goto L231
        L230:
            r8 = 0
        L231:
            r8 = r8 | r10
            r10 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r12
            r15 = 131072(0x20000, float:1.83671E-40)
            if (r10 != r15) goto L23b
            r10 = 1
            goto L23c
        L23b:
            r10 = 0
        L23c:
            r8 = r8 | r10
            r10 = r12 & 896(0x380, float:1.256E-42)
            r15 = 256(0x100, float:3.59E-43)
            if (r10 != r15) goto L245
            r10 = 1
            goto L246
        L245:
            r10 = 0
        L246:
            r8 = r8 | r10
            boolean r10 = r7.O(r5)
            r8 = r8 | r10
            boolean r10 = r7.O(r6)
            r8 = r8 | r10
            r10 = r12 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 ^ 3072(0xc00, float:4.305E-42)
            r15 = 2048(0x800, float:2.87E-42)
            if (r10 <= r15) goto L25f
            boolean r10 = r7.f(r3)
            if (r10 != 0) goto L263
        L25f:
            r10 = r12 & 3072(0xc00, float:4.305E-42)
            if (r10 != r15) goto L265
        L263:
            r10 = 1
            goto L266
        L265:
            r10 = 0
        L266:
            r8 = r8 | r10
            boolean r10 = r7.C(r1)
            r8 = r8 | r10
            r10 = r12 & 112(0x70, float:1.57E-43)
            r10 = r10 ^ 48
            r15 = r17
            if (r10 <= r15) goto L27a
            boolean r10 = r7.f(r13)
            if (r10 != 0) goto L27e
        L27a:
            r10 = r12 & 48
            if (r10 != r15) goto L281
        L27e:
            r16 = 1
            goto L283
        L281:
            r16 = 0
        L283:
            r8 = r8 | r16
            java.lang.Object r10 = r7.A()
            if (r8 != 0) goto L295
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r8) goto L290
            goto L295
        L290:
            r30 = r3
            r33 = r13
            goto L2ab
        L295:
            w0.o3 r23 = new w0.o3
            r24 = r0
            r32 = r1
            r30 = r3
            r28 = r5
            r29 = r6
            r33 = r13
            r23.<init>(r24, r25, r26, r27, r28, r29, r30, r32, r33)
            r10 = r23
            r7.t(r10)
        L2ab:
            oi.l r10 = (p308oi.l) r10
            r8 = 0
            H1.n.c(r2, r10, r7, r8)
            r0 = r7
            r7 = r25
            r8 = r26
            r4 = r27
            r5 = r30
            r2 = r33
        L2bc:
            r1 = r11
            goto L2c9
        L2be:
            r7 = r6
            r7.I()
            r8 = r2
            r5 = r4
            r0 = r7
            r2 = r13
            r7 = r15
            r4 = r1
            goto L2bc
        L2c9:
            z0.S0 r11 = r0.a0()
            if (r11 == 0) goto L2d8
            w0.r3 r0 = new w0.r3
            r10 = r45
            r0.<init>(r1, r2, r4, r5, r7, r8, r9, r10)
            r11.f85921d = r0
        L2d8:
            return
    }

    public static final void b(p308oi.a<java.lang.Float> r29, O0.i r30, long r31, float r33, long r34, int r36, float r37, p506z0.InterfaceC6988n r38, int r39, int r40) {
            r1 = r29
            r2 = r30
            r11 = r31
            r6 = r34
            r0 = r39
            r3 = -1798883595(0xffffffff94c736f5, float:-2.0115542E-26)
            r4 = r38
            z0.q r13 = r4.i(r3)
            r3 = r0 & 6
            if (r3 != 0) goto L22
            boolean r3 = r13.C(r1)
            if (r3 == 0) goto L1f
            r3 = 4
            goto L20
        L1f:
            r3 = 2
        L20:
            r3 = r3 | r0
            goto L23
        L22:
            r3 = r0
        L23:
            r5 = r0 & 48
            if (r5 != 0) goto L33
            boolean r5 = r13.O(r2)
            if (r5 == 0) goto L30
            r5 = 32
            goto L32
        L30:
            r5 = 16
        L32:
            r3 = r3 | r5
        L33:
            r5 = r0 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L43
            boolean r5 = r13.f(r11)
            if (r5 == 0) goto L40
            r5 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r5 = 128(0x80, float:1.8E-43)
        L42:
            r3 = r3 | r5
        L43:
            r5 = r40 & 8
            if (r5 == 0) goto L4c
            r3 = r3 | 3072(0xc00, float:4.305E-42)
        L49:
            r10 = r33
            goto L5e
        L4c:
            r10 = r0 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L49
            r10 = r33
            boolean r14 = r13.d(r10)
            if (r14 == 0) goto L5b
            r14 = 2048(0x800, float:2.87E-42)
            goto L5d
        L5b:
            r14 = 1024(0x400, float:1.435E-42)
        L5d:
            r3 = r3 | r14
        L5e:
            r14 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L6e
            boolean r14 = r13.f(r6)
            if (r14 == 0) goto L6b
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L6d
        L6b:
            r14 = 8192(0x2000, float:1.148E-41)
        L6d:
            r3 = r3 | r14
        L6e:
            r14 = r40 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto L79
            r3 = r3 | r16
            r15 = r36
            goto L8c
        L79:
            r16 = r0 & r16
            r15 = r36
            if (r16 != 0) goto L8c
            boolean r17 = r13.e(r15)
            if (r17 == 0) goto L88
            r17 = 131072(0x20000, float:1.83671E-40)
            goto L8a
        L88:
            r17 = 65536(0x10000, float:9.1835E-41)
        L8a:
            r3 = r3 | r17
        L8c:
            r17 = r40 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto L97
            r3 = r3 | r18
            r9 = r37
            goto Laa
        L97:
            r18 = r0 & r18
            r9 = r37
            if (r18 != 0) goto Laa
            boolean r19 = r13.d(r9)
            if (r19 == 0) goto La6
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto La8
        La6:
            r19 = 524288(0x80000, float:7.34684E-40)
        La8:
            r3 = r3 | r19
        Laa:
            r19 = 599187(0x92493, float:8.3964E-40)
            r8 = r3 & r19
            r4 = 599186(0x92492, float:8.39638E-40)
            if (r8 == r4) goto Lb6
            r4 = 1
            goto Lb7
        Lb6:
            r4 = 0
        Lb7:
            r8 = r3 & 1
            boolean r4 = r13.s(r8, r4)
            if (r4 == 0) goto L1c4
            r13.z0()
            r4 = r39 & 1
            if (r4 == 0) goto Ld3
            boolean r4 = r13.g0()
            if (r4 == 0) goto Lcd
            goto Ld3
        Lcd:
            r13.I()
            r4 = r10
            r5 = r15
            goto Le4
        Ld3:
            if (r5 == 0) goto Ld8
            float r4 = p446w0.C6460n3.f79424a
            goto Ld9
        Ld8:
            r4 = r10
        Ld9:
            if (r14 == 0) goto Lde
            int r5 = p446w0.C6460n3.f79426c
            goto Ldf
        Lde:
            r5 = r15
        Ldf:
            if (r17 == 0) goto Le4
            float r8 = p446w0.C6460n3.f79428e
            r9 = r8
        Le4:
            r13.Z()
            r8 = r3 & 14
            r10 = 4
            if (r8 != r10) goto Lee
            r8 = 1
            goto Lef
        Lee:
            r8 = 0
        Lef:
            java.lang.Object r10 = r13.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != 0) goto Lf9
            if (r10 != r14) goto L102
        Lf9:
            com.apple.android.music.ui.modal.r r10 = new com.apple.android.music.ui.modal.r
            r8 = 1
            r10.<init>(r8, r1)
            r13.t(r10)
        L102:
            oi.a r10 = (p308oi.a) r10
            z0.E1 r8 = p312p1.C5675o0.f67966h
            java.lang.Object r8 = r13.y(r8)
            O1.c r8 = (O1.c) r8
            X0.j r21 = new X0.j
            float r24 = r8.A1(r4)
            r25 = 0
            r23 = 0
            r26 = 26
            r22 = r5
            r21.<init>(r22, r23, r24, r25, r26)
            r8 = r21
            boolean r15 = r13.O(r10)
            java.lang.Object r0 = r13.A()
            if (r15 != 0) goto L12b
            if (r0 != r14) goto L135
        L12b:
            S.o1 r0 = new S.o1
            r15 = 10
            r0.<init>(r10, r15)
            r13.t(r0)
        L135:
            oi.l r0 = (p308oi.l) r0
            r15 = 1
            O0.i r0 = p447w1.v.b(r2, r15, r0)
            float r15 = p446w0.C6522w3.f79916c
            O0.i r0 = S.C2062f1.n(r0, r15)
            boolean r15 = r13.O(r10)
            r19 = 458752(0x70000, float:6.42848E-40)
            r1 = r3 & r19
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r1 != r2) goto L150
            r1 = 1
            goto L151
        L150:
            r1 = 0
        L151:
            r1 = r1 | r15
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r3
            r15 = 1048576(0x100000, float:1.469368E-39)
            if (r2 != r15) goto L15b
            r2 = 1
            goto L15c
        L15b:
            r2 = 0
        L15c:
            r1 = r1 | r2
            r2 = r3 & 7168(0x1c00, float:1.0045E-41)
            r15 = 2048(0x800, float:2.87E-42)
            if (r2 != r15) goto L165
            r2 = 1
            goto L166
        L165:
            r2 = 0
        L166:
            r1 = r1 | r2
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r3
            r2 = r2 ^ 24576(0x6000, float:3.4438E-41)
            r15 = 16384(0x4000, float:2.2959E-41)
            if (r2 <= r15) goto L177
            boolean r2 = r13.f(r6)
            if (r2 != 0) goto L17b
        L177:
            r2 = r3 & 24576(0x6000, float:3.4438E-41)
            if (r2 != r15) goto L17d
        L17b:
            r2 = 1
            goto L17e
        L17d:
            r2 = 0
        L17e:
            r1 = r1 | r2
            boolean r2 = r13.C(r8)
            r1 = r1 | r2
            r2 = r3 & 896(0x380, float:1.256E-42)
            r2 = r2 ^ 384(0x180, float:5.38E-43)
            r15 = 256(0x100, float:3.59E-43)
            if (r2 <= r15) goto L192
            boolean r2 = r13.f(r11)
            if (r2 != 0) goto L196
        L192:
            r2 = r3 & 384(0x180, float:5.38E-43)
            if (r2 != r15) goto L199
        L196:
            r20 = 1
            goto L19b
        L199:
            r20 = 0
        L19b:
            r1 = r1 | r20
            java.lang.Object r2 = r13.A()
            if (r1 != 0) goto L1a9
            if (r2 != r14) goto L1a6
            goto L1a9
        L1a6:
            r7 = r4
            r6 = r9
            goto L1ba
        L1a9:
            w0.p3 r3 = new w0.p3
            r27 = r6
            r7 = r4
            r6 = r9
            r4 = r10
            r10 = r8
            r8 = r27
            r3.<init>(r4, r5, r6, r7, r8, r10, r11)
            r13.t(r3)
            r2 = r3
        L1ba:
            oi.l r2 = (p308oi.l) r2
            r1 = 0
            H1.n.c(r0, r2, r13, r1)
            r8 = r5
            r9 = r6
            r5 = r7
            goto L1c9
        L1c4:
            r13.I()
            r5 = r10
            r8 = r15
        L1c9:
            z0.S0 r12 = r13.a0()
            if (r12 == 0) goto L1e2
            w0.q3 r0 = new w0.q3
            r1 = r29
            r2 = r30
            r3 = r31
            r6 = r34
            r10 = r39
            r11 = r40
            r0.<init>(r1, r2, r3, r5, r6, r8, r9, r10, r11)
            r12.f85921d = r0
        L1e2:
            return
    }

    public static final void c(p308oi.a r17, O0.i r18, long r19, long r21, int r23, float r24, p308oi.l r25, p506z0.InterfaceC6988n r26, int r27) {
            r1 = r17
            r2 = r18
            r9 = r19
            r5 = r21
            r0 = -339970038(0xffffffffebbc780a, float:-4.5568985E26)
            r3 = r26
            z0.q r0 = r3.i(r0)
            boolean r3 = r0.C(r1)
            r4 = 4
            if (r3 == 0) goto L1a
            r3 = r4
            goto L1b
        L1a:
            r3 = 2
        L1b:
            r3 = r27 | r3
            boolean r7 = r0.O(r2)
            if (r7 == 0) goto L26
            r7 = 32
            goto L28
        L26:
            r7 = 16
        L28:
            r3 = r3 | r7
            boolean r7 = r0.f(r9)
            if (r7 == 0) goto L32
            r7 = 256(0x100, float:3.59E-43)
            goto L34
        L32:
            r7 = 128(0x80, float:1.8E-43)
        L34:
            r3 = r3 | r7
            boolean r7 = r0.f(r5)
            r11 = 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L3f
            r7 = r11
            goto L41
        L3f:
            r7 = 1024(0x400, float:1.435E-42)
        L41:
            r3 = r3 | r7
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            r7 = 599187(0x92493, float:8.3964E-40)
            r7 = r7 & r3
            r12 = 1
            r13 = 599186(0x92492, float:8.39638E-40)
            if (r7 == r13) goto L50
            r7 = r12
            goto L51
        L50:
            r7 = 0
        L51:
            r13 = r3 & 1
            boolean r7 = r0.s(r13, r7)
            if (r7 == 0) goto L108
            r0.z0()
            r7 = r27 & 1
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 == 0) goto L6f
            boolean r7 = r0.g0()
            if (r7 == 0) goto L69
            goto L6f
        L69:
            r0.I()
            r7 = r23
            goto L71
        L6f:
            int r7 = p446w0.C6460n3.f79425b
        L71:
            r0.Z()
            r15 = r3 & 14
            if (r15 != r4) goto L7a
            r4 = r12
            goto L7b
        L7a:
            r4 = 0
        L7b:
            java.lang.Object r15 = r0.A()
            if (r4 != 0) goto L83
            if (r15 != r13) goto L8c
        L83:
            Ck.D r15 = new Ck.D
            r4 = 7
            r15.<init>(r1, r4)
            r0.t(r15)
        L8c:
            oi.a r15 = (p308oi.a) r15
            O0.i r4 = p466x0.C6730e.f82600d
            O0.i r4 = r2.d1(r4)
            boolean r16 = r0.O(r15)
            java.lang.Object r14 = r0.A()
            if (r16 != 0) goto La0
            if (r14 != r13) goto La9
        La0:
            t7.c r14 = new t7.c
            r8 = 1
            r14.<init>(r8, r15)
            r0.t(r14)
        La9:
            oi.l r14 = (p308oi.l) r14
            O0.i r4 = p447w1.v.b(r4, r12, r14)
            float r8 = p446w0.C6522w3.f79914a
            float r14 = p446w0.C6522w3.f79915b
            O0.i r14 = S.C2062f1.p(r4, r8, r14)
            boolean r4 = r0.O(r15)
            r8 = r3 & 7168(0x1c00, float:1.0045E-41)
            r8 = r8 ^ 3072(0xc00, float:4.305E-42)
            if (r8 <= r11) goto Lc7
            boolean r8 = r0.f(r5)
            if (r8 != 0) goto Lcb
        Lc7:
            r8 = r3 & 3072(0xc00, float:4.305E-42)
            if (r8 != r11) goto Lcd
        Lcb:
            r8 = r12
            goto Lce
        Lcd:
            r8 = 0
        Lce:
            r4 = r4 | r8
            r8 = r3 & 896(0x380, float:1.256E-42)
            r8 = r8 ^ 384(0x180, float:5.38E-43)
            r11 = 256(0x100, float:3.59E-43)
            if (r8 <= r11) goto Ldd
            boolean r8 = r0.f(r9)
            if (r8 != 0) goto Le3
        Ldd:
            r3 = r3 & 384(0x180, float:5.38E-43)
            if (r3 != r11) goto Le2
            goto Le3
        Le2:
            r12 = 0
        Le3:
            r3 = r4 | r12
            java.lang.Object r4 = r0.A()
            if (r3 != 0) goto Lf1
            if (r4 != r13) goto Lee
            goto Lf1
        Lee:
            r3 = r4
            r4 = r7
            goto L100
        Lf1:
            w0.s3 r3 = new w0.s3
            r11 = r25
            r4 = r7
            r7 = r5
            r6 = r15
            r5 = r24
            r3.<init>(r4, r5, r6, r7, r9, r11)
            r0.t(r3)
        L100:
            oi.l r3 = (p308oi.l) r3
            r5 = 0
            H1.n.c(r14, r3, r0, r5)
            r7 = r4
            goto L10d
        L108:
            r0.I()
            r7 = r23
        L10d:
            z0.S0 r11 = r0.a0()
            if (r11 == 0) goto L124
            w0.t3 r0 = new w0.t3
            r3 = r19
            r5 = r21
            r8 = r24
            r9 = r25
            r10 = r27
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10)
            r11.f85921d = r0
        L124:
            return
    }

    public static final void d(O0.i r31, long r32, long r34, int r36, float r37, p506z0.InterfaceC6988n r38, int r39, int r40) {
            r1 = r31
            r0 = 0
            r2 = 6
            r3 = 1
            r4 = 2
            r5 = 4
            r6 = 567589233(0x21d4b971, float:1.4414765E-18)
            r7 = r38
            z0.q r12 = r7.i(r6)
            r6 = r39 & 6
            if (r6 != 0) goto L20
            boolean r6 = r12.O(r1)
            if (r6 == 0) goto L1c
            r6 = r5
            goto L1d
        L1c:
            r6 = r4
        L1d:
            r6 = r39 | r6
            goto L22
        L20:
            r6 = r39
        L22:
            r7 = r40 & 2
            if (r7 != 0) goto L31
            r7 = r32
            boolean r9 = r12.f(r7)
            if (r9 == 0) goto L33
            r9 = 32
            goto L35
        L31:
            r7 = r32
        L33:
            r9 = 16
        L35:
            r6 = r6 | r9
            r9 = r40 & 4
            r13 = r34
            if (r9 != 0) goto L45
            boolean r9 = r12.f(r13)
            if (r9 == 0) goto L45
            r9 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r9 = 128(0x80, float:1.8E-43)
        L47:
            r6 = r6 | r9
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            r9 = r6 & 9363(0x2493, float:1.312E-41)
            r11 = 9362(0x2492, float:1.3119E-41)
            if (r9 == r11) goto L52
            r9 = r3
            goto L53
        L52:
            r9 = r0
        L53:
            r11 = r6 & 1
            boolean r9 = r12.s(r11, r9)
            if (r9 == 0) goto L21a
            r12.z0()
            r9 = r39 & 1
            if (r9 == 0) goto L7e
            boolean r9 = r12.g0()
            if (r9 == 0) goto L69
            goto L7e
        L69:
            r12.I()
            r4 = r40 & 2
            if (r4 == 0) goto L72
            r6 = r6 & (-113(0xffffffffffffff8f, float:NaN))
        L72:
            r4 = r40 & 4
            if (r4 == 0) goto L78
            r6 = r6 & (-897(0xfffffffffffffc7f, float:NaN))
        L78:
            r17 = r36
        L7a:
            r4 = r7
            r20 = r13
            goto La0
        L7e:
            r4 = r40 & 2
            if (r4 == 0) goto L8c
            float r4 = p446w0.C6460n3.f79424a
            y0.m r4 = p486y0.G.f84266a
            long r7 = p446w0.C6478q0.e(r4, r12)
            r6 = r6 & (-113(0xffffffffffffff8f, float:NaN))
        L8c:
            r4 = r40 & 4
            if (r4 == 0) goto L9b
            float r4 = p446w0.C6460n3.f79424a
            y0.m r4 = p486y0.G.f84267b
            long r4 = p446w0.C6478q0.e(r4, r12)
            r6 = r6 & (-897(0xfffffffffffffc7f, float:NaN))
            r13 = r4
        L9b:
            int r4 = p446w0.C6460n3.f79425b
            r17 = r4
            goto L7a
        La0:
            r12.Z()
            r7 = 0
            I.O r8 = I.V.c(r7, r12, r3)
            I.X r9 = new I.X
            I.X$b r11 = new I.X$b
            r11.<init>()
            r13 = 1750(0x6d6, float:2.452E-42)
            r11.f6689a = r13
            r16 = 0
            java.lang.Float r14 = java.lang.Float.valueOf(r16)
            I.X$a r14 = r11.b(r0, r14)
            I.w r15 = p446w0.C6522w3.f79917d
            r14.f500b = r15
            r18 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r14 = java.lang.Float.valueOf(r18)
            r10 = 1000(0x3e8, float:1.401E-42)
            r11.b(r10, r14)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            r9.<init>(r11)
            I.M r10 = I.C1251m.a(r9, r7, r2)
            r9 = r7
            r7 = r8
            r8 = 0
            r11 = r9
            r9 = 1065353216(0x3f800000, float:1.0)
            r14 = r11
            r11 = 0
            r22 = r13
            r13 = 4536(0x11b8, float:6.356E-42)
            r23 = r14
            r14 = 8
            r27 = r20
            r0 = r22
            r3 = r23
            I.O$a r8 = I.V.a(r7, r8, r9, r10, r11, r12, r13, r14)
            I.X r9 = new I.X
            I.X$b r10 = new I.X$b
            r10.<init>()
            r10.f6689a = r0
            java.lang.Float r11 = java.lang.Float.valueOf(r16)
            r14 = 250(0xfa, float:3.5E-43)
            I.X$a r11 = r10.b(r14, r11)
            r11.f500b = r15
            java.lang.Float r11 = java.lang.Float.valueOf(r18)
            r14 = 1250(0x4e2, float:1.752E-42)
            r10.b(r14, r11)
            r9.<init>(r10)
            I.M r10 = I.C1251m.a(r9, r3, r2)
            r9 = r8
            r8 = 0
            r11 = r9
            r9 = 1065353216(0x3f800000, float:1.0)
            r14 = r11
            r11 = 0
            r20 = r14
            r14 = 8
            r29 = r20
            I.O$a r22 = I.V.a(r7, r8, r9, r10, r11, r12, r13, r14)
            I.X r8 = new I.X
            I.X$b r9 = new I.X$b
            r9.<init>()
            r9.f6689a = r0
            java.lang.Float r10 = java.lang.Float.valueOf(r16)
            r11 = 650(0x28a, float:9.11E-43)
            I.X$a r10 = r9.b(r11, r10)
            r10.f500b = r15
            java.lang.Float r10 = java.lang.Float.valueOf(r18)
            r11 = 1500(0x5dc, float:2.102E-42)
            r9.b(r11, r10)
            r8.<init>(r9)
            I.M r10 = I.C1251m.a(r8, r3, r2)
            r8 = 0
            r9 = 1065353216(0x3f800000, float:1.0)
            r11 = 0
            r14 = 8
            r30 = r22
            I.O$a r25 = I.V.a(r7, r8, r9, r10, r11, r12, r13, r14)
            I.X r8 = new I.X
            I.X$b r9 = new I.X$b
            r9.<init>()
            r9.f6689a = r0
            java.lang.Float r10 = java.lang.Float.valueOf(r16)
            r11 = 900(0x384, float:1.261E-42)
            I.X$a r10 = r9.b(r11, r10)
            r10.f500b = r15
            java.lang.Float r10 = java.lang.Float.valueOf(r18)
            r9.b(r0, r10)
            r8.<init>(r9)
            I.M r10 = I.C1251m.a(r8, r3, r2)
            r8 = 0
            r9 = 1065353216(0x3f800000, float:1.0)
            r11 = 0
            r14 = 8
            r0 = r25
            I.O$a r2 = I.V.a(r7, r8, r9, r10, r11, r12, r13, r14)
            O0.i r3 = p466x0.C6730e.f82600d
            O0.i r3 = r1.d1(r3)
            K.f1 r7 = new K.f1
            r8 = 0
            r7.<init>(r8)
            r8 = 1
            O0.i r3 = p447w1.v.b(r3, r8, r7)
            float r7 = p446w0.C6522w3.f79914a
            float r9 = p446w0.C6522w3.f79915b
            O0.i r3 = S.C2062f1.p(r3, r7, r9)
            r9 = r29
            boolean r7 = r12.O(r9)
            r10 = r6 & 896(0x380, float:1.256E-42)
            r10 = r10 ^ 384(0x180, float:5.38E-43)
            r11 = 256(0x100, float:3.59E-43)
            r13 = r27
            if (r10 <= r11) goto L1b4
            boolean r10 = r12.f(r13)
            if (r10 != 0) goto L1b8
        L1b4:
            r10 = r6 & 384(0x180, float:5.38E-43)
            if (r10 != r11) goto L1ba
        L1b8:
            r10 = r8
            goto L1bb
        L1ba:
            r10 = 0
        L1bb:
            r7 = r7 | r10
            r10 = r30
            boolean r11 = r12.O(r10)
            r7 = r7 | r11
            r11 = r6 & 112(0x70, float:1.57E-43)
            r11 = r11 ^ 48
            r15 = 32
            if (r11 <= r15) goto L1d1
            boolean r11 = r12.f(r4)
            if (r11 != 0) goto L1d7
        L1d1:
            r6 = r6 & 48
            if (r6 != r15) goto L1d6
            goto L1d7
        L1d6:
            r8 = 0
        L1d7:
            r6 = r7 | r8
            boolean r7 = r12.O(r0)
            r6 = r6 | r7
            boolean r7 = r12.O(r2)
            r6 = r6 | r7
            java.lang.Object r7 = r12.A()
            if (r6 != 0) goto L1f3
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r6) goto L1ee
            goto L1f3
        L1ee:
            r23 = r4
            r27 = r13
            goto L20d
        L1f3:
            w0.u3 r16 = new w0.u3
            r18 = r37
            r25 = r0
            r26 = r2
            r23 = r4
            r19 = r9
            r22 = r10
            r20 = r13
            r16.<init>(r17, r18, r19, r20, r22, r23, r25, r26)
            r7 = r16
            r27 = r20
            r12.t(r7)
        L20d:
            oi.l r7 = (p308oi.l) r7
            r8 = 0
            H1.n.c(r3, r7, r12, r8)
            r6 = r17
            r2 = r23
            r4 = r27
            goto L221
        L21a:
            r12.I()
            r6 = r36
            r2 = r7
            r4 = r13
        L221:
            z0.S0 r10 = r12.a0()
            if (r10 == 0) goto L234
            w0.v3 r0 = new w0.v3
            r7 = r37
            r8 = r39
            r9 = r40
            r0.<init>(r1, r2, r4, r6, r7, r8, r9)
            r10.f85921d = r0
        L234:
            return
    }

    public static final void e(X0.e r15, float r16, float r17, long r18, X0.j r20) {
            r0 = 2
            float r0 = (float) r0
            r12 = r20
            float r1 = r12.f25383a
            float r1 = r1 / r0
            long r2 = r15.c()
            r4 = 32
            long r2 = r2 >> r4
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r0 = r0 * r1
            float r2 = r2 - r0
            int r0 = java.lang.Float.floatToRawIntBits(r1)
            long r5 = (long) r0
            int r0 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r0
            long r5 = r5 << r4
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r7
            long r0 = r0 | r5
            int r3 = java.lang.Float.floatToRawIntBits(r2)
            long r5 = (long) r3
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r2 = (long) r2
            long r4 = r5 << r4
            long r2 = r2 & r7
            long r9 = r4 | r2
            r11 = 0
            r13 = 0
            r6 = 0
            r14 = 832(0x340, float:1.166E-42)
            r4 = r16
            r5 = r17
            r2 = r18
            r7 = r0
            r1 = r15
            X0.e.w1(r1, r2, r4, r5, r6, r7, r9, r11, r12, r13, r14)
            return
    }

    public static final void f(X0.e r21, float r22, float r23, long r24, float r26, int r27) {
            long r0 = r21.c()
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            long r3 = r21.c()
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r1 = (int) r3
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r3 = 2
            float r3 = (float) r3
            float r4 = r1 / r3
            O1.n r7 = r21.getLayoutDirection()
            O1.n r8 = O1.n.Ltr
            if (r7 != r8) goto L29
            r7 = 1
            goto L2a
        L29:
            r7 = 0
        L2a:
            r8 = 1065353216(0x3f800000, float:1.0)
            if (r7 == 0) goto L31
            r9 = r22
            goto L33
        L31:
            float r9 = r8 - r23
        L33:
            float r9 = r9 * r0
            if (r7 == 0) goto L39
            r8 = r23
            goto L3b
        L39:
            float r8 = r8 - r22
        L3b:
            float r8 = r8 * r0
            if (r27 != 0) goto L3f
            goto L43
        L3f:
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 <= 0) goto L6e
        L43:
            int r0 = java.lang.Float.floatToRawIntBits(r9)
            long r0 = (long) r0
            int r3 = java.lang.Float.floatToRawIntBits(r4)
            long r9 = (long) r3
            long r0 = r0 << r2
            long r9 = r9 & r5
            long r14 = r0 | r9
            int r0 = java.lang.Float.floatToRawIntBits(r8)
            long r0 = (long) r0
            int r3 = java.lang.Float.floatToRawIntBits(r4)
            long r3 = (long) r3
            long r0 = r0 << r2
            long r2 = r3 & r5
            long r16 = r0 | r2
            r20 = 496(0x1f0, float:6.95E-43)
            r19 = 0
            r11 = r21
            r12 = r24
            r18 = r26
            X0.e.T0(r11, r12, r14, r16, r18, r19, r20)
            return
        L6e:
            float r1 = r26 / r3
            float r0 = r0 - r1
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r3 >= 0) goto L76
            r9 = r1
        L76:
            int r3 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r3 <= 0) goto L7b
            r9 = r0
        L7b:
            int r3 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r3 >= 0) goto L80
            r8 = r1
        L80:
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r1 <= 0) goto L85
            goto L86
        L85:
            r0 = r8
        L86:
            float r1 = r23 - r22
            float r1 = java.lang.Math.abs(r1)
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto Lbb
            int r1 = java.lang.Float.floatToRawIntBits(r9)
            long r7 = (long) r1
            int r1 = java.lang.Float.floatToRawIntBits(r4)
            long r9 = (long) r1
            long r7 = r7 << r2
            long r9 = r9 & r5
            long r7 = r7 | r9
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            int r3 = java.lang.Float.floatToRawIntBits(r4)
            long r3 = (long) r3
            long r0 = r0 << r2
            long r2 = r3 & r5
            long r5 = r0 | r2
            r9 = 480(0x1e0, float:6.73E-43)
            r0 = r21
            r1 = r24
            r3 = r7
            r7 = r26
            r8 = r27
            X0.e.T0(r0, r1, r3, r5, r7, r8, r9)
        Lbb:
            return
    }
}
