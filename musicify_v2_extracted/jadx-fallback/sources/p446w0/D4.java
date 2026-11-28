package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f78056a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f78057b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f78058c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f78059d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f78060e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p252m1.Q0 f78061f = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.p<java.lang.Integer, java.lang.Integer, java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final w0.D4.a f78062a = null;

        static {
                w0.D4$a r0 = new w0.D4$a
                java.lang.String r4 = "min(II)I"
                r5 = 1
                r1 = 2
                java.lang.Class<qi.a> r2 = p347qi.a.class
                java.lang.String r3 = "min"
                r0.<init>(r1, r2, r3, r4, r5)
                w0.D4.a.f78062a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Integer invoke(java.lang.Integer r1, java.lang.Integer r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r0 = r1.intValue()
                java.lang.Number r2 = (java.lang.Number) r2
                int r1 = r2.intValue()
                int r0 = java.lang.Math.min(r0, r1)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
        }
    }

    static {
            float r0 = p486y0.M.f84304n
            p446w0.D4.f78056a = r0
            float r0 = p486y0.M.l
            p446w0.D4.f78057b = r0
            float r1 = p486y0.M.f84301j
            long r2 = Ei.k0.b(r0, r1)
            p446w0.D4.f78058c = r2
            Ei.k0.b(r1, r0)
            float r0 = p486y0.M.f84292a
            p446w0.D4.f78059d = r0
            r0 = 2
            float r0 = (float) r0
            p446w0.D4.f78060e = r0
            m1.Q0 r0 = new m1.Q0
            w0.D4$a r1 = w0.D4.a.f78062a
            r0.<init>(r1)
            p446w0.D4.f78061f = r0
            return
    }

    public static final void a(float r25, p308oi.l r26, O0.i r27, boolean r28, p308oi.a r29, p446w0.C6488r4 r30, Q.k r31, int r32, H0.h r33, H0.h r34, p425ui.b r35, p506z0.InterfaceC6988n r36, int r37, int r38, int r39) {
            r1 = r25
            r2 = r26
            r11 = r35
            r12 = r37
            r14 = r39
            r0 = 128(0x80, float:1.8E-43)
            r3 = 16
            r5 = 32
            r6 = 985901935(0x3ac3ab6f, float:0.001492841)
            r7 = r36
            z0.q r6 = r7.i(r6)
            r7 = r12 & 6
            if (r7 != 0) goto L28
            boolean r7 = r6.d(r1)
            if (r7 == 0) goto L25
            r7 = 4
            goto L26
        L25:
            r7 = 2
        L26:
            r7 = r7 | r12
            goto L29
        L28:
            r7 = r12
        L29:
            r10 = r12 & 48
            if (r10 != 0) goto L37
            boolean r10 = r6.C(r2)
            if (r10 == 0) goto L35
            r10 = r5
            goto L36
        L35:
            r10 = r3
        L36:
            r7 = r7 | r10
        L37:
            r10 = r12 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L49
            r10 = r27
            boolean r13 = r6.O(r10)
            if (r13 == 0) goto L46
            r13 = 256(0x100, float:3.59E-43)
            goto L47
        L46:
            r13 = r0
        L47:
            r7 = r7 | r13
            goto L4b
        L49:
            r10 = r27
        L4b:
            r13 = r12 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L5e
            r13 = r28
            boolean r15 = r6.c(r13)
            if (r15 == 0) goto L5a
            r15 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r15 = 1024(0x400, float:1.435E-42)
        L5c:
            r7 = r7 | r15
            goto L60
        L5e:
            r13 = r28
        L60:
            r3 = r3 & r14
            if (r3 == 0) goto L68
            r7 = r7 | 24576(0x6000, float:3.4438E-41)
        L65:
            r15 = r29
            goto L7b
        L68:
            r15 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L65
            r15 = r29
            boolean r16 = r6.C(r15)
            if (r16 == 0) goto L77
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L79
        L77:
            r16 = 8192(0x2000, float:1.148E-41)
        L79:
            r7 = r7 | r16
        L7b:
            r16 = 196608(0x30000, float:2.75506E-40)
            r16 = r12 & r16
            if (r16 != 0) goto L99
            r16 = r14 & 32
            r4 = r30
            if (r16 != 0) goto L92
            r16 = 1
            boolean r17 = r6.O(r4)
            if (r17 == 0) goto L94
            r17 = 131072(0x20000, float:1.83671E-40)
            goto L96
        L92:
            r16 = 1
        L94:
            r17 = 65536(0x10000, float:9.1835E-41)
        L96:
            r7 = r7 | r17
            goto L9d
        L99:
            r4 = r30
            r16 = 1
        L9d:
            r17 = r14 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto Laa
            r7 = r7 | r18
        La5:
            r18 = r5
            r5 = r31
            goto Lbf
        Laa:
            r18 = r12 & r18
            if (r18 != 0) goto La5
            r18 = r5
            r5 = r31
            boolean r19 = r6.O(r5)
            if (r19 == 0) goto Lbb
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto Lbd
        Lbb:
            r19 = 524288(0x80000, float:7.34684E-40)
        Lbd:
            r7 = r7 | r19
        Lbf:
            r0 = r0 & r14
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Lc9
            r7 = r7 | r19
            r9 = r32
            goto Ldc
        Lc9:
            r19 = r12 & r19
            r9 = r32
            if (r19 != 0) goto Ldc
            boolean r20 = r6.e(r9)
            if (r20 == 0) goto Ld8
            r20 = 8388608(0x800000, float:1.1754944E-38)
            goto Lda
        Ld8:
            r20 = 4194304(0x400000, float:5.877472E-39)
        Lda:
            r7 = r7 | r20
        Ldc:
            r20 = 100663296(0x6000000, float:2.4074124E-35)
            r20 = r12 & r20
            r8 = r33
            if (r20 != 0) goto Lf1
            boolean r21 = r6.C(r8)
            if (r21 == 0) goto Led
            r21 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lef
        Led:
            r21 = 33554432(0x2000000, float:9.403955E-38)
        Lef:
            r7 = r7 | r21
        Lf1:
            r21 = 805306368(0x30000000, float:4.656613E-10)
            r21 = r12 & r21
            if (r21 != 0) goto L109
            r21 = r0
            r0 = r34
            boolean r22 = r6.C(r0)
            if (r22 == 0) goto L104
            r22 = 536870912(0x20000000, float:1.0842022E-19)
            goto L106
        L104:
            r22 = 268435456(0x10000000, float:2.524355E-29)
        L106:
            r7 = r7 | r22
            goto L10d
        L109:
            r21 = r0
            r0 = r34
        L10d:
            r22 = r38 & 6
            if (r22 != 0) goto L11f
            boolean r22 = r6.O(r11)
            if (r22 == 0) goto L11a
            r22 = 4
            goto L11c
        L11a:
            r22 = 2
        L11c:
            r22 = r38 | r22
            goto L121
        L11f:
            r22 = r38
        L121:
            r23 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r7 & r23
            r23 = r3
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            r24 = 0
            if (r0 != r3) goto L138
            r0 = r22 & 3
            r3 = 2
            if (r0 == r3) goto L135
            goto L138
        L135:
            r0 = r24
            goto L13a
        L138:
            r0 = r16
        L13a:
            r3 = r7 & 1
            boolean r0 = r6.s(r3, r0)
            if (r0 == 0) goto L1f5
            r6.z0()
            r0 = r12 & 1
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            r20 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r0 == 0) goto L164
            boolean r0 = r6.g0()
            if (r0 == 0) goto L155
            goto L164
        L155:
            r6.I()
            r0 = r14 & 32
            if (r0 == 0) goto L15e
            r7 = r7 & r20
        L15e:
            r19 = r5
            r0 = r15
            r5 = 8388608(0x800000, float:1.1754944E-38)
            goto L189
        L164:
            if (r23 == 0) goto L168
            r0 = 0
            r15 = r0
        L168:
            r0 = r14 & 32
            if (r0 == 0) goto L175
            w0.y4 r0 = p446w0.C6537y4.f79999a
            w0.r4 r0 = p446w0.C6537y4.d(r6)
            r7 = r7 & r20
            r4 = r0
        L175:
            if (r17 == 0) goto L184
            java.lang.Object r0 = r6.A()
            if (r0 != r3) goto L181
            Q.l r0 = J3.C1344j.c(r6)
        L181:
            Q.k r0 = (Q.k) r0
            r5 = r0
        L184:
            if (r21 == 0) goto L15e
            r9 = r24
            goto L15e
        L189:
            r6.Z()
            r15 = 29360128(0x1c00000, float:7.052966E-38)
            r15 = r15 & r7
            if (r15 != r5) goto L194
            r5 = r16
            goto L196
        L194:
            r5 = r24
        L196:
            r15 = r22 & 14
            r15 = r15 ^ 6
            r29 = r4
            r4 = 4
            if (r15 <= r4) goto L1a5
            boolean r15 = r6.O(r11)
            if (r15 != 0) goto L1a9
        L1a5:
            r15 = r22 & 6
            if (r15 != r4) goto L1ac
        L1a9:
            r4 = r16
            goto L1ae
        L1ac:
            r4 = r24
        L1ae:
            r4 = r4 | r5
            java.lang.Object r5 = r6.A()
            if (r4 != 0) goto L1b7
            if (r5 != r3) goto L1bf
        L1b7:
            w0.M4 r5 = new w0.M4
            r5.<init>(r1, r9, r0, r11)
            r6.t(r5)
        L1bf:
            r15 = r5
            w0.M4 r15 = (p446w0.M4) r15
            r15.f78385b = r0
            r15.f78388e = r2
            r15.d(r1)
            int r3 = r7 >> 3
            r3 = r3 & 1008(0x3f0, float:1.413E-42)
            int r4 = r7 >> 6
            r5 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r5
            r3 = r3 | r4
            int r4 = r7 >> 9
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r4
            r3 = r3 | r5
            r5 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r5
            r23 = r3 | r4
            r18 = 0
            r21 = r34
            r22 = r6
            r20 = r8
            r16 = r10
            r17 = r13
            c(r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r6 = r29
            r5 = r0
            r7 = r19
        L1f3:
            r8 = r9
            goto L1fe
        L1f5:
            r22 = r6
            r22.I()
            r6 = r4
            r7 = r5
            r5 = r15
            goto L1f3
        L1fe:
            z0.S0 r15 = r22.a0()
            if (r15 == 0) goto L215
            w0.A4 r0 = new w0.A4
            r3 = r27
            r4 = r28
            r9 = r33
            r10 = r34
            r13 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r15.f85921d = r0
        L215:
            return
    }

    public static final void b(float r24, p308oi.l r25, O0.i r26, boolean r27, p425ui.b r28, p446w0.C6488r4 r29, Q.k r30, p506z0.InterfaceC6988n r31, int r32) {
            r8 = r32
            r0 = 1
            r1 = -202044027(0xfffffffff3f50d85, float:-3.8830168E31)
            r2 = r31
            z0.q r1 = r2.i(r1)
            r2 = r8 & 6
            r9 = r24
            if (r2 != 0) goto L1d
            boolean r2 = r1.d(r9)
            if (r2 == 0) goto L1a
            r2 = 4
            goto L1b
        L1a:
            r2 = 2
        L1b:
            r2 = r2 | r8
            goto L1e
        L1d:
            r2 = r8
        L1e:
            r3 = r8 & 48
            r10 = r25
            if (r3 != 0) goto L30
            boolean r3 = r1.C(r10)
            if (r3 == 0) goto L2d
            r3 = 32
            goto L2f
        L2d:
            r3 = 16
        L2f:
            r2 = r2 | r3
        L30:
            r3 = r8 & 384(0x180, float:5.38E-43)
            r11 = r26
            if (r3 != 0) goto L42
            boolean r3 = r1.O(r11)
            if (r3 == 0) goto L3f
            r3 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r3 = 128(0x80, float:1.8E-43)
        L41:
            r2 = r2 | r3
        L42:
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            r3 = r8 & 24576(0x6000, float:3.4438E-41)
            r5 = r28
            if (r3 != 0) goto L56
            boolean r3 = r1.O(r5)
            if (r3 == 0) goto L53
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L55
        L53:
            r3 = 8192(0x2000, float:1.148E-41)
        L55:
            r2 = r2 | r3
        L56:
            r3 = 1769472(0x1b0000, float:2.479558E-39)
            r3 = r3 | r2
            r4 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 & r8
            if (r4 != 0) goto L61
            r3 = 5963776(0x5b0000, float:8.35703E-39)
            r3 = r3 | r2
        L61:
            r2 = 100663296(0x6000000, float:2.4074124E-35)
            r2 = r2 | r3
            r3 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r3 & r2
            r4 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 == r4) goto L6f
            r3 = r0
            goto L70
        L6f:
            r3 = 0
        L70:
            r4 = r2 & 1
            boolean r3 = r1.s(r4, r3)
            if (r3 == 0) goto Lfb
            r1.z0()
            r3 = r8 & 1
            r4 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            if (r3 == 0) goto L94
            boolean r3 = r1.g0()
            if (r3 == 0) goto L89
            goto L94
        L89:
            r1.I()
            r2 = r2 & r4
            r12 = r27
            r14 = r29
            r15 = r30
            goto Lac
        L94:
            w0.y4 r3 = p446w0.C6537y4.f79999a
            w0.r4 r3 = p446w0.C6537y4.d(r1)
            r2 = r2 & r4
            java.lang.Object r4 = r1.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r6) goto La7
            Q.l r4 = J3.C1344j.c(r1)
        La7:
            Q.k r4 = (Q.k) r4
            r12 = r0
            r14 = r3
            r15 = r4
        Lac:
            r1.Z()
            w0.E4 r3 = new w0.E4
            r3.<init>(r15, r14, r12)
            r4 = 308249025(0x125f81c1, float:7.0526327E-28)
            H0.h r17 = H0.i.c(r4, r0, r3, r1)
            w0.F4 r3 = new w0.F4
            r3.<init>(r14, r12)
            r4 = -1843234110(0xffffffff92227ac2, float:-5.1269497E-28)
            H0.h r18 = H0.i.c(r4, r0, r3, r1)
            r0 = r2 & 14
            r3 = 905969664(0x36000000, float:1.9073486E-6)
            r0 = r0 | r3
            r3 = r2 & 112(0x70, float:1.57E-43)
            r0 = r0 | r3
            r3 = r2 & 896(0x380, float:1.256E-42)
            r0 = r0 | r3
            r3 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r3
            int r3 = r2 >> 6
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r3
            r0 = r0 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r4
            r0 = r0 | r3
            int r3 = r2 << 6
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r3 = r3 & r4
            r21 = r0 | r3
            int r0 = r2 >> 12
            r22 = r0 & 14
            r23 = 0
            r13 = 0
            r16 = 0
            r20 = r1
            r19 = r5
            a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r4 = r12
            r6 = r14
            r7 = r15
            goto L106
        Lfb:
            r20 = r1
            r20.I()
            r4 = r27
            r6 = r29
            r7 = r30
        L106:
            z0.S0 r9 = r20.a0()
            if (r9 == 0) goto L11b
            w0.z4 r0 = new w0.z4
            r1 = r24
            r2 = r25
            r3 = r26
            r5 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L11b:
            return
    }

    public static final void c(p446w0.M4 r13, O0.i r14, boolean r15, p446w0.C6488r4 r16, Q.k r17, H0.h r18, H0.h r19, p506z0.InterfaceC6988n r20, int r21) {
            r8 = r21
            r0 = 1
            r2 = 409861960(0x186dff48, float:3.0760416E-24)
            r3 = r20
            z0.q r6 = r3.i(r2)
            r2 = r8 & 6
            if (r2 != 0) goto L1b
            boolean r2 = r6.C(r13)
            if (r2 == 0) goto L18
            r2 = 4
            goto L19
        L18:
            r2 = 2
        L19:
            r2 = r2 | r8
            goto L1c
        L1b:
            r2 = r8
        L1c:
            r3 = r8 & 48
            if (r3 != 0) goto L2c
            boolean r4 = r6.O(r14)
            if (r4 == 0) goto L29
            r4 = 32
            goto L2b
        L29:
            r4 = 16
        L2b:
            r2 = r2 | r4
        L2c:
            r4 = r8 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L3c
            boolean r5 = r6.c(r15)
            if (r5 == 0) goto L39
            r5 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r5 = 128(0x80, float:1.8E-43)
        L3b:
            r2 = r2 | r5
        L3c:
            r5 = r8 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L42
            r2 = r2 | 1024(0x400, float:1.435E-42)
        L42:
            r5 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L55
            r5 = r17
            boolean r7 = r6.O(r5)
            if (r7 == 0) goto L51
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L53
        L51:
            r7 = 8192(0x2000, float:1.148E-41)
        L53:
            r2 = r2 | r7
            goto L57
        L55:
            r5 = r17
        L57:
            r7 = 196608(0x30000, float:2.75506E-40)
            r7 = r7 & r8
            if (r7 != 0) goto L6b
            r7 = r18
            boolean r9 = r6.C(r7)
            if (r9 == 0) goto L67
            r9 = 131072(0x20000, float:1.83671E-40)
            goto L69
        L67:
            r9 = 65536(0x10000, float:9.1835E-41)
        L69:
            r2 = r2 | r9
            goto L6d
        L6b:
            r7 = r18
        L6d:
            r9 = 1572864(0x180000, float:2.204052E-39)
            r9 = r9 & r8
            if (r9 != 0) goto L81
            r9 = r19
            boolean r10 = r6.C(r9)
            if (r10 == 0) goto L7d
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto L7f
        L7d:
            r10 = 524288(0x80000, float:7.34684E-40)
        L7f:
            r2 = r2 | r10
            goto L83
        L81:
            r9 = r19
        L83:
            r10 = 599187(0x92493, float:8.3964E-40)
            r10 = r10 & r2
            r11 = 599186(0x92492, float:8.39638E-40)
            if (r10 == r11) goto L8e
            r10 = r0
            goto L8f
        L8e:
            r10 = 0
        L8f:
            r11 = r2 & 1
            boolean r10 = r6.s(r11, r10)
            if (r10 == 0) goto Le9
            r6.z0()
            r0 = r0 & r8
            if (r0 == 0) goto Lac
            boolean r0 = r6.g0()
            if (r0 == 0) goto La4
            goto Lac
        La4:
            r6.I()
            r0 = r2 & (-7169(0xffffffffffffe3ff, float:NaN))
            r10 = r16
            goto Lb6
        Lac:
            w0.y4 r0 = p446w0.C6537y4.f79999a
            w0.r4 r0 = p446w0.C6537y4.d(r6)
            r2 = r2 & (-7169(0xffffffffffffe3ff, float:NaN))
            r10 = r0
            r0 = r2
        Lb6:
            r6.Z()
            int r2 = r13.f78384a
            if (r2 < 0) goto Le1
            int r2 = r0 >> 3
            r11 = r2 & 14
            int r12 = r0 << 3
            r12 = r12 & 112(0x70, float:1.57E-43)
            r11 = r11 | r12
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r11
            r11 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r2
            r0 = r0 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r11
            r0 = r0 | r2
            r1 = r13
            r2 = r15
            r3 = r5
            r4 = r7
            r5 = r9
            r7 = r0
            r0 = r14
            d(r0, r1, r2, r3, r4, r5, r6, r7)
            r4 = r10
            goto Lee
        Le1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "steps should be >= 0"
            r0.<init>(r1)
            throw r0
        Le9:
            r6.I()
            r4 = r16
        Lee:
            z0.S0 r9 = r6.a0()
            if (r9 == 0) goto L104
            w0.B4 r0 = new w0.B4
            r1 = r13
            r2 = r14
            r3 = r15
            r5 = r17
            r6 = r18
            r7 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L104:
            return
    }

    public static final void d(O0.i r29, p446w0.M4 r30, boolean r31, Q.k r32, H0.h r33, H0.h r34, p506z0.InterfaceC6988n r35, int r36) {
            r1 = r29
            r3 = r30
            r0 = r31
            r4 = r32
            r11 = r33
            r12 = r34
            r13 = r36
            r15 = 1
            r2 = 898172835(0x358907a3, float:1.0209518E-6)
            r5 = r35
            z0.q r8 = r5.i(r2)
            r9 = 6
            r2 = r13 & 6
            if (r2 != 0) goto L28
            boolean r2 = r8.O(r1)
            if (r2 == 0) goto L25
            r2 = 4
            goto L26
        L25:
            r2 = 2
        L26:
            r2 = r2 | r13
            goto L29
        L28:
            r2 = r13
        L29:
            r5 = r13 & 48
            if (r5 != 0) goto L39
            boolean r5 = r8.C(r3)
            if (r5 == 0) goto L36
            r5 = 32
            goto L38
        L36:
            r5 = 16
        L38:
            r2 = r2 | r5
        L39:
            r5 = r13 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L49
            boolean r5 = r8.c(r0)
            if (r5 == 0) goto L46
            r5 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r5 = 128(0x80, float:1.8E-43)
        L48:
            r2 = r2 | r5
        L49:
            r5 = r13 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L59
            boolean r5 = r8.O(r4)
            if (r5 == 0) goto L56
            r5 = 2048(0x800, float:2.87E-42)
            goto L58
        L56:
            r5 = 1024(0x400, float:1.435E-42)
        L58:
            r2 = r2 | r5
        L59:
            r5 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L69
            boolean r5 = r8.C(r11)
            if (r5 == 0) goto L66
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L68
        L66:
            r5 = 8192(0x2000, float:1.148E-41)
        L68:
            r2 = r2 | r5
        L69:
            r5 = 196608(0x30000, float:2.75506E-40)
            r5 = r5 & r13
            if (r5 != 0) goto L7a
            boolean r5 = r8.C(r12)
            if (r5 == 0) goto L77
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L79
        L77:
            r5 = 65536(0x10000, float:9.1835E-41)
        L79:
            r2 = r2 | r5
        L7a:
            r16 = r2
            r2 = 74899(0x12493, float:1.04956E-40)
            r2 = r16 & r2
            r5 = 74898(0x12492, float:1.04954E-40)
            r10 = 0
            if (r2 == r5) goto L89
            r2 = r15
            goto L8a
        L89:
            r2 = r10
        L8a:
            r5 = r16 & 1
            boolean r2 = r8.s(r5, r2)
            if (r2 == 0) goto L2f3
            z0.E1 r2 = p312p1.C5675o0.f67971n
            java.lang.Object r2 = r8.y(r2)
            O1.n r5 = O1.n.Rtl
            if (r2 != r5) goto L9e
            r2 = r15
            goto L9f
        L9e:
            r2 = r10
        L9f:
            r3.f78393j = r2
            O.D0 r5 = O.D0.Horizontal
            O.D0 r6 = r3.f78395m
            if (r6 != r5) goto Lae
            if (r2 != 0) goto Laa
            goto Lae
        Laa:
            r17 = r9
            r9 = r15
            goto Lb1
        Lae:
            r17 = r9
            r9 = r10
        Lb1:
            O0.i$a r18 = O0.i.a.f14365a
            if (r0 == 0) goto Lca
            r2 = r6
            w0.K4 r6 = new w0.K4
            r6.<init>(r3)
            i1.o r5 = p173i1.M.f59444a
            r5 = r2
            i1.L r2 = new i1.L
            r7 = 4
            r19 = r5
            r5 = 0
            r15 = r19
            r2.<init>(r3, r4, r5, r6, r7)
            goto Lcd
        Lca:
            r15 = r6
            r2 = r18
        Lcd:
            z0.C0 r4 = r3.f78396n
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r7 = r4.booleanValue()
            boolean r4 = r8.C(r3)
            java.lang.Object r5 = r8.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            r14 = 0
            if (r4 != 0) goto Le8
            if (r5 != r6) goto Lf0
        Le8:
            w0.I4 r5 = new w0.I4
            r5.<init>(r3, r14)
            r8.t(r5)
        Lf0:
            oi.q r5 = (p308oi.q) r5
            r4 = r10
            r10 = 32
            r20 = r4
            O.D0 r4 = r3.f78395m
            r21 = r5
            r5 = r0
            r0 = r8
            r8 = r21
            r21 = r2
            r22 = r6
            r2 = r18
            r6 = r32
            O0.i r10 = O.C1737a0.a(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r4 = r5
            r5 = r2
            r2 = r3
            r3 = r4
            r4 = r6
            O.D0 r6 = O.D0.Vertical
            if (r15 != r6) goto L121
            w0.s4 r7 = p446w0.EnumC6495s4.THUMB
            O0.i r7 = p252m1.D.b(r5, r7)
            r8 = 3
            O0.i r7 = S.C2062f1.v(r7, r14, r8)
        L11f:
            r14 = r7
            goto L12d
        L121:
            r8 = 3
            w0.s4 r7 = p446w0.EnumC6495s4.THUMB
            O0.i r7 = p252m1.D.b(r5, r7)
            O0.i r7 = S.C2062f1.x(r7, r8)
            goto L11f
        L12d:
            m1.o r7 = p446w0.W1.f78708a
            w0.k2 r7 = p446w0.C6438k2.f79316a
            O0.i r23 = r1.d1(r7)
            float r7 = p446w0.D4.f78057b
            float r8 = p446w0.D4.f78056a
            if (r15 != r6) goto L13e
            r24 = r8
            goto L140
        L13e:
            r24 = r7
        L140:
            if (r15 != r6) goto L145
            r25 = r7
            goto L147
        L145:
            r25 = r8
        L147:
            r26 = 0
            r27 = 0
            r28 = 12
            O0.i r7 = S.C2062f1.m(r23, r24, r25, r26, r27, r28)
            com.apple.android.music.player.y r8 = new com.apple.android.music.player.y
            r1 = 1
            r8.<init>(r1, r2, r3)
            r1 = 0
            O0.i r7 = p447w1.v.b(r7, r1, r8)
            if (r15 != r6) goto L161
            O0.i r6 = p466x0.C6730e.f82600d
            goto L163
        L161:
            O0.i r6 = p466x0.C6730e.f82599c
        L163:
            O0.i r6 = r7.d1(r6)
            z0.z0 r7 = r2.f78387d
            float r8 = r7.a()
            ui.b<java.lang.Float> r15 = r2.f78386c
            java.lang.Comparable r17 = r15.e()
            java.lang.Number r17 = (java.lang.Number) r17
            float r1 = r17.floatValue()
            java.lang.Comparable r15 = r15.f()
            java.lang.Number r15 = (java.lang.Number) r15
            float r15 = r15.floatValue()
            r17 = r5
            ui.a r5 = new ui.a
            r5.<init>(r1, r15)
            K.g1 r1 = new K.g1
            int r15 = r2.f78384a
            r1.<init>(r8, r5, r15)
            r5 = 1
            O0.i r1 = p447w1.v.b(r6, r5, r1)
            O0.i r1 = K.C1539i0.a(r1, r3, r4)
            float r8 = r7.a()
            oi.l<? super java.lang.Float, kotlin.Unit> r4 = r2.f78388e
            r7 = r9
            oi.a<kotlin.Unit> r9 = r2.f78385b
            int r6 = r2.f78384a
            if (r6 < 0) goto L2eb
            w0.J4 r5 = new w0.J4
            r15 = r5
            ui.b<java.lang.Float> r5 = r2.f78386c
            r13 = r15
            r15 = r2
            r2 = r13
            r13 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            O0.i r1 = p133g1.e.a(r1, r2)
            r2 = r21
            O0.i r1 = r1.d1(r2)
            O0.i r1 = r1.d1(r10)
            boolean r2 = r0.C(r15)
            java.lang.Object r3 = r0.A()
            if (r2 != 0) goto L1d1
            r2 = r22
            if (r3 != r2) goto L1db
            goto L1d3
        L1d1:
            r2 = r22
        L1d3:
            w0.H4 r3 = new w0.H4
            r3.<init>(r15)
            r0.t(r3)
        L1db:
            m1.a0 r3 = (p252m1.InterfaceC5434a0) r3
            int r4 = r0.K()
            z0.J0 r5 = r0.T()
            O0.i r1 = O0.h.c(r1, r0)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r7 = r0.f86139S
            if (r7 == 0) goto L1fb
            r0.H(r6)
            goto L1fe
        L1fb:
            r0.r()
        L1fe:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r7, r0)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r0)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            boolean r8 = r0.f86139S
            if (r8 != 0) goto L21c
            java.lang.Object r8 = r0.A()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 != 0) goto L21f
        L21c:
            F9.b.b(r4, r0, r4, r5)
        L21f:
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r4, r0)
            boolean r1 = r0.C(r15)
            java.lang.Object r8 = r0.A()
            if (r1 != 0) goto L230
            if (r8 != r2) goto L239
        L230:
            Sa.J r8 = new Sa.J
            r1 = 6
            r8.<init>(r15, r1)
            r0.t(r8)
        L239:
            oi.l r8 = (p308oi.l) r8
            O0.i r1 = p252m1.C5467r0.a(r14, r8)
            O0.e r2 = O0.c.a.f14339a
            r8 = 0
            m1.a0 r9 = S.C2076l.d(r2, r8)
            int r8 = r0.K()
            z0.J0 r10 = r0.T()
            O0.i r1 = O0.h.c(r1, r0)
            r0.G()
            boolean r14 = r0.f86139S
            if (r14 == 0) goto L25d
            r0.H(r6)
            goto L260
        L25d:
            r0.r()
        L260:
            p506z0.H1.c(r9, r7, r0)
            p506z0.H1.c(r10, r3, r0)
            boolean r9 = r0.f86139S
            if (r9 != 0) goto L278
            java.lang.Object r9 = r0.A()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r8)
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 != 0) goto L27b
        L278:
            F9.b.b(r8, r0, r8, r5)
        L27b:
            p506z0.H1.c(r1, r4, r0)
            r19 = 3
            int r1 = r16 >> 3
            r1 = r1 & 14
            int r8 = r16 >> 9
            r8 = r8 & 112(0x70, float:1.57E-43)
            r8 = r8 | r1
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r11.invoke(r15, r0, r8)
            r8 = 1
            r0.Y(r8)
            w0.s4 r8 = p446w0.EnumC6495s4.TRACK
            O0.i r8 = p252m1.D.b(r13, r8)
            r9 = 0
            m1.a0 r2 = S.C2076l.d(r2, r9)
            int r9 = r0.K()
            z0.J0 r10 = r0.T()
            O0.i r8 = O0.h.c(r8, r0)
            r0.G()
            boolean r13 = r0.f86139S
            if (r13 == 0) goto L2b6
            r0.H(r6)
            goto L2b9
        L2b6:
            r0.r()
        L2b9:
            p506z0.H1.c(r2, r7, r0)
            p506z0.H1.c(r10, r3, r0)
            boolean r2 = r0.f86139S
            if (r2 != 0) goto L2d1
            java.lang.Object r2 = r0.A()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r9)
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L2d4
        L2d1:
            F9.b.b(r9, r0, r9, r5)
        L2d4:
            p506z0.H1.c(r8, r4, r0)
            int r2 = r16 >> 12
            r2 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r12.invoke(r15, r0, r1)
            r8 = 1
            r0.Y(r8)
            r0.Y(r8)
            goto L2f8
        L2eb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "steps should be >= 0"
            r0.<init>(r1)
            throw r0
        L2f3:
            r15 = r3
            r0 = r8
            r0.I()
        L2f8:
            z0.S0 r8 = r0.a0()
            if (r8 == 0) goto L310
            w0.C4 r0 = new w0.C4
            r1 = r29
            r3 = r31
            r4 = r32
            r7 = r36
            r5 = r11
            r6 = r12
            r2 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L310:
            return
    }

    public static final float e(float r7, float[] r8, float r9, float r10) {
            int r0 = r8.length
            if (r0 != 0) goto L5
            r8 = 0
            goto L39
        L5:
            r0 = 0
            r0 = r8[r0]
            int r1 = r8.length
            r2 = 1
            int r1 = r1 - r2
            if (r1 != 0) goto L12
            java.lang.Float r8 = java.lang.Float.valueOf(r0)
            goto L39
        L12:
            float r3 = O1.q.m(r9, r10, r0)
            float r3 = r3 - r7
            float r3 = java.lang.Math.abs(r3)
            if (r2 > r1) goto L35
        L1d:
            r4 = r8[r2]
            float r5 = O1.q.m(r9, r10, r4)
            float r5 = r5 - r7
            float r5 = java.lang.Math.abs(r5)
            int r6 = java.lang.Float.compare(r3, r5)
            if (r6 <= 0) goto L30
            r0 = r4
            r3 = r5
        L30:
            if (r2 == r1) goto L35
            int r2 = r2 + 1
            goto L1d
        L35:
            java.lang.Float r8 = java.lang.Float.valueOf(r0)
        L39:
            if (r8 == 0) goto L43
            float r7 = r8.floatValue()
            float r7 = O1.q.m(r9, r10, r7)
        L43:
            return r7
    }
}
