package p446w0;

/* JADX INFO: renamed from: w0.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6380c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f78981a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f78982b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f78983c = 0.0f;

    /* JADX INFO: renamed from: w0.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78984a = null;

        static {
                y1.a[] r0 = p487y1.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                y1.a r1 = p487y1.a.On     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                y1.a r1 = p487y1.a.Off     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                y1.a r1 = p487y1.a.Indeterminate     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                p446w0.C6380c0.a.f78984a = r0
                return
        }
    }

    static {
            r0 = 2
            float r0 = (float) r0
            p446w0.C6380c0.f78981a = r0
            r1 = 20
            float r1 = (float) r1
            p446w0.C6380c0.f78982b = r1
            p446w0.C6380c0.f78983c = r0
            return
    }

    public static final void a(boolean r22, p308oi.l r23, O0.i r24, boolean r25, p446w0.V r26, p506z0.InterfaceC6988n r27, int r28, int r29) {
            r1 = r22
            r2 = r23
            r0 = 4
            r3 = 1
            r4 = 16
            r5 = -1406741137(0xffffffffac26d56f, float:-2.3708498E-12)
            r6 = r27
            z0.q r13 = r6.i(r5)
            boolean r5 = r13.c(r1)
            if (r5 == 0) goto L19
            r5 = r0
            goto L1a
        L19:
            r5 = 2
        L1a:
            r5 = r28 | r5
            boolean r6 = r13.C(r2)
            r7 = 32
            if (r6 == 0) goto L26
            r6 = r7
            goto L27
        L26:
            r6 = r4
        L27:
            r5 = r5 | r6
            r6 = r29 & 4
            if (r6 == 0) goto L31
            r5 = r5 | 384(0x180, float:5.38E-43)
            r8 = r24
            goto L3f
        L31:
            r8 = r24
            boolean r9 = r13.O(r8)
            if (r9 == 0) goto L3c
            r9 = 256(0x100, float:3.59E-43)
            goto L3e
        L3c:
            r9 = 128(0x80, float:1.8E-43)
        L3e:
            r5 = r5 | r9
        L3f:
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            r9 = r29 & 16
            if (r9 != 0) goto L50
            r9 = r26
            boolean r10 = r13.O(r9)
            if (r10 == 0) goto L52
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L54
        L50:
            r9 = r26
        L52:
            r10 = 8192(0x2000, float:1.148E-41)
        L54:
            r5 = r5 | r10
            r10 = 196608(0x30000, float:2.75506E-40)
            r5 = r5 | r10
            r10 = 74899(0x12493, float:1.04956E-40)
            r10 = r10 & r5
            r11 = 74898(0x12492, float:1.04954E-40)
            r12 = 0
            if (r10 == r11) goto L64
            r10 = r3
            goto L65
        L64:
            r10 = r12
        L65:
            r11 = r5 & 1
            boolean r10 = r13.s(r11, r10)
            if (r10 == 0) goto L129
            r13.z0()
            r10 = r28 & 1
            r11 = -57345(0xffffffffffff1fff, float:NaN)
            if (r10 == 0) goto L8a
            boolean r10 = r13.g0()
            if (r10 == 0) goto L7e
            goto L8a
        L7e:
            r13.I()
            r4 = r29 & 16
            if (r4 == 0) goto L86
            r5 = r5 & r11
        L86:
            r11 = r25
        L88:
            r10 = r8
            goto La5
        L8a:
            if (r6 == 0) goto L8f
            O0.i$a r6 = O0.i.a.f14365a
            r8 = r6
        L8f:
            r4 = r29 & 16
            if (r4 == 0) goto La3
            float r4 = p446w0.W.f78706a
            z0.E1 r4 = p446w0.C6478q0.f79637a
            java.lang.Object r4 = r13.y(r4)
            w0.o0 r4 = (p446w0.C6464o0) r4
            w0.V r4 = p446w0.W.a(r4)
            r5 = r5 & r11
            r9 = r4
        La3:
            r11 = r3
            goto L88
        La5:
            r13.Z()
            z0.E1 r4 = p312p1.C5675o0.f67966h
            java.lang.Object r4 = r13.y(r4)
            O1.c r4 = (O1.c) r4
            float r6 = p446w0.W.f78706a
            float r4 = r4.A1(r6)
            double r14 = (double) r4
            double r14 = java.lang.Math.floor(r14)
            float r4 = (float) r14
            if (r1 == 0) goto Lc1
            y1.a r6 = p487y1.a.On
            goto Lc3
        Lc1:
            y1.a r6 = p487y1.a.Off
        Lc3:
            if (r2 == 0) goto Lf3
            r8 = 2066152950(0x7b26fdf6, float:8.670722E35)
            r13.P(r8)
            r8 = r5 & 112(0x70, float:1.57E-43)
            if (r8 != r7) goto Ld1
            r7 = r3
            goto Ld2
        Ld1:
            r7 = r12
        Ld2:
            r8 = r5 & 14
            if (r8 != r0) goto Ld7
            goto Ld8
        Ld7:
            r3 = r12
        Ld8:
            r0 = r7 | r3
            java.lang.Object r3 = r13.A()
            if (r0 != 0) goto Le4
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r0) goto Lec
        Le4:
            w0.X r3 = new w0.X
            r3.<init>(r2, r1)
            r13.t(r3)
        Lec:
            oi.a r3 = (p308oi.a) r3
            r13.Y(r12)
        Lf1:
            r7 = r3
            goto Lfe
        Lf3:
            r0 = 2066218639(0x7b27fe8f, float:8.722766E35)
            r13.P(r0)
            r13.Y(r12)
            r3 = 0
            goto Lf1
        Lfe:
            X0.j r8 = new X0.j
            r17 = 2
            r18 = 0
            r20 = 0
            r21 = 26
            r19 = r4
            r16 = r8
            r16.<init>(r17, r18, r19, r20, r21)
            X0.j r16 = new X0.j
            r17 = 0
            r21 = 30
            r16.<init>(r17, r18, r19, r20, r21)
            int r0 = r5 << 6
            r3 = 33546240(0x1ffe000, float:9.399363E-38)
            r14 = r0 & r3
            r12 = r9
            r9 = r16
            c(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r3 = r10
            r4 = r11
            r5 = r12
            goto L130
        L129:
            r13.I()
            r4 = r25
            r3 = r8
            r5 = r9
        L130:
            z0.S0 r8 = r13.a0()
            if (r8 == 0) goto L141
            w0.Y r0 = new w0.Y
            r6 = r28
            r7 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L141:
            return
    }

    public static final void b(boolean r23, p487y1.a r24, O0.i r25, p446w0.V r26, X0.j r27, X0.j r28, p506z0.InterfaceC6988n r29, int r30) {
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r12 = r27
            r8 = r28
            r0 = r30
            r5 = -891330208(0xffffffffcadf6160, float:-7319728.0)
            r6 = r29
            z0.q r5 = r6.i(r5)
            r6 = r0 & 6
            r7 = 2
            if (r6 != 0) goto L27
            boolean r6 = r5.c(r1)
            if (r6 == 0) goto L24
            r6 = 4
            goto L25
        L24:
            r6 = r7
        L25:
            r6 = r6 | r0
            goto L28
        L27:
            r6 = r0
        L28:
            r9 = r0 & 48
            if (r9 != 0) goto L3c
            int r9 = r2.ordinal()
            boolean r9 = r5.e(r9)
            if (r9 == 0) goto L39
            r9 = 32
            goto L3b
        L39:
            r9 = 16
        L3b:
            r6 = r6 | r9
        L3c:
            r9 = r0 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L4c
            boolean r9 = r5.O(r3)
            if (r9 == 0) goto L49
            r9 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r9 = 128(0x80, float:1.8E-43)
        L4b:
            r6 = r6 | r9
        L4c:
            r9 = r0 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L5c
            boolean r9 = r5.O(r4)
            if (r9 == 0) goto L59
            r9 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r9 = 1024(0x400, float:1.435E-42)
        L5b:
            r6 = r6 | r9
        L5c:
            r9 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L6c
            boolean r9 = r5.C(r12)
            if (r9 == 0) goto L69
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r9 = 8192(0x2000, float:1.148E-41)
        L6b:
            r6 = r6 | r9
        L6c:
            r9 = 196608(0x30000, float:2.75506E-40)
            r9 = r9 & r0
            if (r9 != 0) goto L7d
            boolean r9 = r5.C(r8)
            if (r9 == 0) goto L7a
            r9 = 131072(0x20000, float:1.83671E-40)
            goto L7c
        L7a:
            r9 = 65536(0x10000, float:9.1835E-41)
        L7c:
            r6 = r6 | r9
        L7d:
            r9 = 74899(0x12493, float:1.04956E-40)
            r9 = r9 & r6
            r10 = 74898(0x12492, float:1.04954E-40)
            r11 = 1
            if (r9 == r10) goto L89
            r9 = r11
            goto L8a
        L89:
            r9 = 0
        L8a:
            r10 = r6 & 1
            boolean r9 = r5.s(r10, r9)
            if (r9 == 0) goto L303
            r9 = 3
            int r6 = r6 >> r9
            r6 = r6 & 14
            r10 = 0
            I.C0 r6 = I.P0.e(r2, r10, r5, r6, r7)
            y0.A r10 = p486y0.A.DefaultSpatial
            I.E r10 = p446w0.U2.b(r10, r5)
            I.T0 r17 = I.i1.f6768a
            I.b0 r14 = r6.f6558a
            z0.C0 r15 = r14.f6712b
            java.lang.Object r15 = r15.getValue()
            y1.a r15 = (p487y1.a) r15
            r13 = -768316570(0xffffffffd2346b66, float:-1.9372399E11)
            r5.P(r13)
            int[] r20 = p446w0.C6380c0.a.f78984a
            int r15 = r15.ordinal()
            r15 = r20[r15]
            r21 = 0
            r22 = 1065353216(0x3f800000, float:1.0)
            if (r15 == r11) goto Lc5
            if (r15 == r7) goto Lcf
            if (r15 != r9) goto Lc9
        Lc5:
            r16 = r22
        Lc7:
            r15 = 0
            goto Ld2
        Lc9:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Lcf:
            r16 = r21
            goto Lc7
        Ld2:
            r5.Y(r15)
            java.lang.Float r15 = java.lang.Float.valueOf(r16)
            z0.C0 r9 = r6.f6561d
            java.lang.Object r16 = r9.getValue()
            y1.a r16 = (p487y1.a) r16
            r5.P(r13)
            int r13 = r16.ordinal()
            r13 = r20[r13]
            if (r13 == r11) goto Lf1
            if (r13 == r7) goto Lfb
            r7 = 3
            if (r13 != r7) goto Lf5
        Lf1:
            r13 = r22
        Lf3:
            r7 = 0
            goto Lfe
        Lf5:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Lfb:
            r13 = r21
            goto Lf3
        Lfe:
            r5.Y(r7)
            java.lang.Float r7 = java.lang.Float.valueOf(r13)
            I.C0$b r13 = r6.e()
            r11 = 1780794470(0x6a24c466, float:4.9797825E25)
            r5.P(r11)
            java.lang.Object r11 = r13.e()
            y1.a r0 = p487y1.a.Off
            r1 = 100
            if (r11 != r0) goto L11d
        L119:
            r16 = r10
        L11b:
            r11 = 0
            goto L12b
        L11d:
            java.lang.Object r11 = r13.b()
            if (r11 != r0) goto L119
            I.j0 r11 = new I.j0
            r11.<init>(r1)
            r16 = r11
            goto L11b
        L12b:
            r5.Y(r11)
            r19 = 0
            r18 = r5
            r13 = r6
            r5 = r11
            r6 = r14
            r14 = r15
            r15 = r7
            I.C0$d r7 = I.P0.c(r13, r14, r15, r16, r17, r18, r19)
            r11 = r18
            z0.C0 r6 = r6.f6712b
            java.lang.Object r6 = r6.getValue()
            y1.a r6 = (p487y1.a) r6
            r14 = 1840054703(0x6dad01af, float:6.692868E27)
            r11.P(r14)
            int r6 = r6.ordinal()
            r6 = r20[r6]
            r15 = 1
            if (r6 == r15) goto L163
            r15 = 2
            if (r6 == r15) goto L163
            r15 = 3
            if (r6 != r15) goto L15d
            r6 = r22
            goto L165
        L15d:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L163:
            r6 = r21
        L165:
            r11.Y(r5)
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            java.lang.Object r9 = r9.getValue()
            y1.a r9 = (p487y1.a) r9
            r11.P(r14)
            int r9 = r9.ordinal()
            r9 = r20[r9]
            r15 = 1
            if (r9 == r15) goto L18d
            r15 = 2
            if (r9 == r15) goto L18d
            r15 = 3
            if (r9 != r15) goto L187
            r21 = r22
            goto L18d
        L187:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L18d:
            r11.Y(r5)
            java.lang.Float r15 = java.lang.Float.valueOf(r21)
            I.C0$b r9 = r13.e()
            r14 = 630790831(0x25991aaf, float:2.655935E-16)
            r11.P(r14)
            java.lang.Object r14 = r9.e()
            if (r14 != r0) goto L1ab
            I.j0 r10 = I.C1251m.d()
        L1a8:
            r16 = r10
            goto L1b7
        L1ab:
            java.lang.Object r9 = r9.b()
            if (r9 != r0) goto L1a8
            I.j0 r10 = new I.j0
            r10.<init>(r1)
            goto L1a8
        L1b7:
            r11.Y(r5)
            r14 = r6
            r18 = r11
            I.C0$d r11 = I.P0.c(r13, r14, r15, r16, r17, r18, r19)
            r1 = r18
            java.lang.Object r6 = r1.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r9) goto L1d3
            w0.U r6 = new w0.U
            r6.<init>(r5)
            r1.t(r6)
        L1d3:
            r13 = r6
            w0.U r13 = (p446w0.U) r13
            r4.getClass()
            if (r2 != r0) goto L1de
            long r14 = r4.f78664b
            goto L1e0
        L1de:
            long r14 = r4.f78663a
        L1e0:
            I.E r0 = p446w0.V.a(r2, r1)
            z0.D1 r0 = H.W0.a(r14, r0, r1)
            if (r23 == 0) goto L207
            int[] r6 = w0.V.a.f78674a
            int r10 = r2.ordinal()
            r6 = r6[r10]
            r15 = 1
            if (r6 == r15) goto L204
            r15 = 2
            if (r6 == r15) goto L204
            r15 = 3
            if (r6 != r15) goto L1fe
            long r14 = r4.f78666d
            goto L226
        L1fe:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L204:
            long r14 = r4.f78665c
            goto L226
        L207:
            int[] r6 = w0.V.a.f78674a
            int r10 = r2.ordinal()
            r6 = r6[r10]
            r15 = 1
            if (r6 == r15) goto L224
            r15 = 2
            if (r6 == r15) goto L221
            r15 = 3
            if (r6 != r15) goto L21b
            long r14 = r4.f78668f
            goto L226
        L21b:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L221:
            long r14 = r4.f78669g
            goto L226
        L224:
            long r14 = r4.f78667e
        L226:
            if (r23 == 0) goto L23a
            r6 = 496051715(0x1d912603, float:3.8420484E-21)
            r1.P(r6)
            I.E r6 = p446w0.V.a(r2, r1)
            z0.D1 r6 = H.W0.a(r14, r6, r1)
            r1.Y(r5)
            goto L24c
        L23a:
            r6 = 496141925(0x1d928665, float:3.878484E-21)
            r1.P(r6)
            V0.y r6 = new V0.y
            r6.<init>(r14)
            z0.t0 r6 = C4.f.j(r6, r1)
            r1.Y(r5)
        L24c:
            if (r23 == 0) goto L26b
            int[] r10 = w0.V.a.f78674a
            int r14 = r2.ordinal()
            r10 = r10[r14]
            r15 = 1
            if (r10 == r15) goto L268
            r15 = 2
            if (r10 == r15) goto L268
            r15 = 3
            if (r10 != r15) goto L262
            long r14 = r4.f78671i
            goto L28a
        L262:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L268:
            long r14 = r4.f78670h
            goto L28a
        L26b:
            int[] r10 = w0.V.a.f78674a
            int r14 = r2.ordinal()
            r10 = r10[r14]
            r15 = 1
            if (r10 == r15) goto L288
            r15 = 2
            if (r10 == r15) goto L285
            r15 = 3
            if (r10 != r15) goto L27f
            long r14 = r4.f78673k
            goto L28a
        L27f:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L285:
            long r14 = r4.l
            goto L28a
        L288:
            long r14 = r4.f78672j
        L28a:
            if (r23 == 0) goto L29e
            r10 = 633231558(0x25be58c6, float:3.30199E-16)
            r1.P(r10)
            I.E r10 = p446w0.V.a(r2, r1)
            z0.D1 r10 = H.W0.a(r14, r10, r1)
            r1.Y(r5)
            goto L2b0
        L29e:
            r10 = 633321768(0x25bfb928, float:3.3258685E-16)
            r1.P(r10)
            V0.y r10 = new V0.y
            r10.<init>(r14)
            z0.t0 r10 = C4.f.j(r10, r1)
            r1.Y(r5)
        L2b0:
            O0.e r14 = O0.c.a.f14343e
            r15 = 2
            O0.i r14 = S.C2062f1.w(r3, r14, r15)
            float r15 = p446w0.C6380c0.f78982b
            O0.i r14 = S.C2062f1.k(r14, r15)
            boolean r15 = r1.O(r6)
            boolean r16 = r1.O(r10)
            r15 = r15 | r16
            boolean r16 = r1.C(r8)
            r15 = r15 | r16
            boolean r16 = r1.O(r0)
            r15 = r15 | r16
            boolean r16 = r1.O(r7)
            r15 = r15 | r16
            boolean r16 = r1.O(r11)
            r15 = r15 | r16
            boolean r16 = r1.C(r12)
            r15 = r15 | r16
            java.lang.Object r5 = r1.A()
            if (r15 != 0) goto L2f0
            if (r5 != r9) goto L2ee
            goto L2f0
        L2ee:
            r15 = 0
            goto L2fd
        L2f0:
            w0.a0 r5 = new w0.a0
            r9 = r10
            r10 = r7
            r7 = r9
            r9 = r0
            r15 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            r1.t(r5)
        L2fd:
            oi.l r5 = (p308oi.l) r5
            H1.n.c(r14, r5, r1, r15)
            goto L307
        L303:
            r1 = r5
            r1.I()
        L307:
            z0.S0 r8 = r1.a0()
            if (r8 == 0) goto L31c
            w0.b0 r0 = new w0.b0
            r1 = r23
            r5 = r27
            r6 = r28
            r7 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L31c:
            return
    }

    public static final void c(p487y1.a r15, p308oi.a r16, X0.j r17, X0.j r18, O0.i r19, boolean r20, p446w0.V r21, p506z0.InterfaceC6988n r22, int r23) {
            r2 = r16
            r5 = r19
            r6 = r20
            r0 = r23
            r1 = 1
            r3 = -406243761(0xffffffffe7c9364f, float:-1.900395E24)
            r4 = r22
            z0.q r12 = r4.i(r3)
            r3 = r0 & 6
            r4 = 4
            r7 = 2
            if (r3 != 0) goto L27
            int r3 = r15.ordinal()
            boolean r3 = r12.e(r3)
            if (r3 == 0) goto L24
            r3 = r4
            goto L25
        L24:
            r3 = r7
        L25:
            r3 = r3 | r0
            goto L28
        L27:
            r3 = r0
        L28:
            r8 = r0 & 48
            if (r8 != 0) goto L38
            boolean r8 = r12.C(r2)
            if (r8 == 0) goto L35
            r8 = 32
            goto L37
        L35:
            r8 = 16
        L37:
            r3 = r3 | r8
        L38:
            r8 = r0 & 384(0x180, float:5.38E-43)
            r10 = r17
            if (r8 != 0) goto L4a
            boolean r8 = r12.C(r10)
            if (r8 == 0) goto L47
            r8 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r8 = 128(0x80, float:1.8E-43)
        L49:
            r3 = r3 | r8
        L4a:
            r8 = r0 & 3072(0xc00, float:4.305E-42)
            r11 = r18
            if (r8 != 0) goto L5c
            boolean r8 = r12.C(r11)
            if (r8 == 0) goto L59
            r8 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r8 = 1024(0x400, float:1.435E-42)
        L5b:
            r3 = r3 | r8
        L5c:
            r8 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L6c
            boolean r8 = r12.O(r5)
            if (r8 == 0) goto L69
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r8 = 8192(0x2000, float:1.148E-41)
        L6b:
            r3 = r3 | r8
        L6c:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r0
            if (r8 != 0) goto L7d
            boolean r8 = r12.c(r6)
            if (r8 == 0) goto L7a
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L7c
        L7a:
            r8 = 65536(0x10000, float:9.1835E-41)
        L7c:
            r3 = r3 | r8
        L7d:
            r8 = 1572864(0x180000, float:2.204052E-39)
            r8 = r8 & r0
            r9 = r21
            if (r8 != 0) goto L90
            boolean r8 = r12.O(r9)
            if (r8 == 0) goto L8d
            r8 = 1048576(0x100000, float:1.469368E-39)
            goto L8f
        L8d:
            r8 = 524288(0x80000, float:7.34684E-40)
        L8f:
            r3 = r3 | r8
        L90:
            r8 = 12582912(0xc00000, float:1.7632415E-38)
            r8 = r8 & r0
            if (r8 != 0) goto La2
            r8 = 0
            boolean r8 = r12.O(r8)
            if (r8 == 0) goto L9f
            r8 = 8388608(0x800000, float:1.1754944E-38)
            goto La1
        L9f:
            r8 = 4194304(0x400000, float:5.877472E-39)
        La1:
            r3 = r3 | r8
        La2:
            r8 = 4793491(0x492493, float:6.717112E-39)
            r8 = r8 & r3
            r13 = 4793490(0x492492, float:6.71711E-39)
            r14 = 0
            if (r8 == r13) goto Lae
            r8 = r1
            goto Laf
        Lae:
            r8 = r14
        Laf:
            r13 = r3 & 1
            boolean r8 = r12.s(r13, r8)
            if (r8 == 0) goto L11b
            r12.z0()
            r8 = r0 & 1
            if (r8 == 0) goto Lc8
            boolean r8 = r12.g0()
            if (r8 == 0) goto Lc5
            goto Lc8
        Lc5:
            r12.I()
        Lc8:
            r12.Z()
            O0.i$a r8 = O0.i.a.f14365a
            if (r2 == 0) goto Le6
            float r13 = p486y0.C6889i.f84550d
            float r7 = (float) r7
            float r13 = r13 / r7
            r1 = 0
            w0.D3 r1 = p446w0.C3.a(r13, r4, r1, r14)
            w1.l r2 = new w1.l
            r7 = 1
            r2.<init>(r7)
            r4 = r16
            O0.i r1 = Z.g.c(r4, r1, r2, r15, r6)
            goto Le8
        Le6:
            r4 = r2
            r1 = r8
        Le8:
            if (r4 == 0) goto Lee
            m1.o r2 = p446w0.W1.f78708a
            w0.k2 r8 = p446w0.C6438k2.f79316a
        Lee:
            O0.i r2 = r5.d1(r8)
            O0.i r1 = r2.d1(r1)
            float r2 = p446w0.C6380c0.f78981a
            O0.i r8 = S.O0.f(r1, r2)
            int r1 = r3 >> 15
            r1 = r1 & 14
            int r2 = r3 << 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            int r2 = r3 >> 9
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            int r2 = r3 << 6
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r2
            r1 = r1 | r3
            r3 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r3
            r13 = r1 | r2
            r7 = r15
            b(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L11f
        L11b:
            r4 = r2
            r12.I()
        L11f:
            z0.S0 r9 = r12.a0()
            if (r9 == 0) goto L138
            w0.Z r0 = new w0.Z
            r1 = r15
            r3 = r17
            r6 = r20
            r7 = r21
            r8 = r23
            r2 = r4
            r4 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L138:
            return
    }
}
