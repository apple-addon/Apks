package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f82511a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f82512b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f82513c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f82514d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f82515e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f82516f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f82517g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f82518h = 0.0f;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f82519a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f82520b = null;

        static {
                x0.H0[] r0 = p466x0.H0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                x0.H0 r2 = p466x0.H0.Filled     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                x0.H0 r3 = p466x0.H0.Outlined     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                x0.G0.a.f82519a = r0
                x0.c0[] r0 = p466x0.EnumC6727c0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                x0.c0 r3 = p466x0.EnumC6727c0.Focused     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                x0.c0 r1 = p466x0.EnumC6727c0.UnfocusedEmpty     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                x0.c0 r1 = p466x0.EnumC6727c0.UnfocusedNotEmpty     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                x0.G0.a.f82520b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p466x0.InterfaceC6723a0, kotlin.jvm.internal.InterfaceC5264h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.v f82521a;

        public b(kotlin.jvm.internal.v r1) {
                r0 = this;
                r0.<init>()
                r0.f82521a = r1
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof p466x0.InterfaceC6723a0
                r1 = 0
                if (r0 == 0) goto L18
                boolean r0 = r3 instanceof kotlin.jvm.internal.InterfaceC5264h
                if (r0 == 0) goto L18
                ai.f r2 = r2.getFunctionDelegate()
                kotlin.jvm.internal.h r3 = (kotlin.jvm.internal.InterfaceC5264h) r3
                ai.f r3 = r3.getFunctionDelegate()
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                return r2
            L18:
                return r1
        }

        @Override // kotlin.jvm.internal.InterfaceC5264h
        public final p020ai.InterfaceC2826f<?> getFunctionDelegate() {
                r0 = this;
                kotlin.jvm.internal.v r0 = r0.f82521a
                return r0
        }

        public final int hashCode() {
                r0 = this;
                ai.f r0 = r0.getFunctionDelegate()
                int r0 = r0.hashCode()
                return r0
        }

        @Override // p466x0.InterfaceC6723a0
        public final float invoke() {
                r0 = this;
                kotlin.jvm.internal.v r0 = r0.f82521a
                java.lang.Object r0 = r0.get()
                java.lang.Number r0 = (java.lang.Number) r0
                float r0 = r0.floatValue()
                return r0
        }
    }

    static {
            r0 = 16
            float r0 = (float) r0
            p466x0.G0.f82511a = r0
            r1 = 4
            float r1 = (float) r1
            p466x0.G0.f82512b = r1
            p466x0.G0.f82513c = r1
            p466x0.G0.f82514d = r1
            r1 = 2
            float r1 = (float) r1
            p466x0.G0.f82515e = r1
            r1 = 24
            float r1 = (float) r1
            p466x0.G0.f82516f = r1
            p466x0.G0.f82517g = r0
            p466x0.G0.f82518h = r0
            return
    }

    public static final void a(p466x0.H0 r52, java.lang.CharSequence r53, p308oi.p r54, w0.J5.b r55, H0.h r56, p308oi.p r57, H0.h r58, p308oi.p r59, p308oi.p r60, H0.h r61, boolean r62, boolean r63, boolean r64, Q.k r65, S.T0 r66, p446w0.C6510u5 r67, H0.h r68, p506z0.InterfaceC6988n r69, int r70, int r71) {
            r8 = r55
            r5 = r56
            r6 = r57
            r7 = r58
            r0 = r59
            r1 = r60
            r2 = r61
            r3 = r63
            r4 = r64
            r9 = r65
            r10 = r66
            r11 = r67
            r13 = r70
            r14 = r71
            r18 = 1879048192(0x70000000, float:1.5845633E29)
            r19 = 234881024(0xe000000, float:1.5777218E-30)
            z0.G1 r15 = p506z0.G1.f85886a
            r16 = r15
            r22 = 1
            r25 = 48
            r15 = 546805032(0x20979528, float:2.5679098E-19)
            r12 = r69
            z0.q r12 = r12.i(r15)
            r15 = r13 & 6
            r26 = 4
            r69 = r15
            if (r69 != 0) goto L49
            int r15 = r52.ordinal()
            boolean r15 = r12.e(r15)
            if (r15 == 0) goto L46
            r15 = r26
            goto L47
        L46:
            r15 = 2
        L47:
            r15 = r15 | r13
            goto L4a
        L49:
            r15 = r13
        L4a:
            r27 = r13 & 48
            r28 = 16
            r29 = 32
            if (r27 != 0) goto L64
            r27 = r15
            r15 = r53
            boolean r30 = r12.C(r15)
            if (r30 == 0) goto L5f
            r30 = r29
            goto L61
        L5f:
            r30 = r28
        L61:
            r27 = r27 | r30
            goto L68
        L64:
            r27 = r15
            r15 = r53
        L68:
            r15 = r13 & 384(0x180, float:5.38E-43)
            r30 = 128(0x80, float:1.8E-43)
            r31 = 256(0x100, float:3.59E-43)
            if (r15 != 0) goto L80
            r15 = r54
            boolean r32 = r12.C(r15)
            if (r32 == 0) goto L7b
            r32 = r31
            goto L7d
        L7b:
            r32 = r30
        L7d:
            r27 = r27 | r32
            goto L82
        L80:
            r15 = r54
        L82:
            r15 = r13 & 3072(0xc00, float:4.305E-42)
            r32 = 1024(0x400, float:1.435E-42)
            r33 = r15
            if (r33 != 0) goto L97
            boolean r33 = r12.O(r8)
            if (r33 == 0) goto L93
            r33 = 2048(0x800, float:2.87E-42)
            goto L95
        L93:
            r33 = r32
        L95:
            r27 = r27 | r33
        L97:
            r15 = r13 & 24576(0x6000, float:3.4438E-41)
            r34 = 8192(0x2000, float:1.148E-41)
            r35 = 16384(0x4000, float:2.2959E-41)
            if (r15 != 0) goto Lac
            boolean r15 = r12.C(r5)
            if (r15 == 0) goto La8
            r15 = r35
            goto Laa
        La8:
            r15 = r34
        Laa:
            r27 = r27 | r15
        Lac:
            r15 = 196608(0x30000, float:2.75506E-40)
            r36 = r13 & r15
            r37 = 65536(0x10000, float:9.1835E-41)
            r38 = 131072(0x20000, float:1.83671E-40)
            if (r36 != 0) goto Lc3
            boolean r36 = r12.C(r6)
            if (r36 == 0) goto Lbf
            r36 = r38
            goto Lc1
        Lbf:
            r36 = r37
        Lc1:
            r27 = r27 | r36
        Lc3:
            r36 = 1572864(0x180000, float:2.204052E-39)
            r39 = r13 & r36
            r40 = 524288(0x80000, float:7.34684E-40)
            r41 = 1048576(0x100000, float:1.469368E-39)
            if (r39 != 0) goto Lda
            boolean r39 = r12.C(r7)
            if (r39 == 0) goto Ld6
            r39 = r41
            goto Ld8
        Ld6:
            r39 = r40
        Ld8:
            r27 = r27 | r39
        Lda:
            r39 = 12582912(0xc00000, float:1.7632415E-38)
            r42 = r13 & r39
            r43 = 4194304(0x400000, float:5.877472E-39)
            r44 = 8388608(0x800000, float:1.1754944E-38)
            if (r42 != 0) goto Lf1
            boolean r42 = r12.C(r0)
            if (r42 == 0) goto Led
            r42 = r44
            goto Lef
        Led:
            r42 = r43
        Lef:
            r27 = r27 | r42
        Lf1:
            r42 = 100663296(0x6000000, float:2.4074124E-35)
            r42 = r13 & r42
            if (r42 != 0) goto L104
            boolean r42 = r12.C(r1)
            if (r42 == 0) goto L100
            r42 = 67108864(0x4000000, float:1.5046328E-36)
            goto L102
        L100:
            r42 = 33554432(0x2000000, float:9.403955E-38)
        L102:
            r27 = r27 | r42
        L104:
            r42 = 805306368(0x30000000, float:4.656613E-10)
            r42 = r13 & r42
            if (r42 != 0) goto L11d
            r42 = r15
            r15 = 0
            boolean r15 = r12.C(r15)
            if (r15 == 0) goto L116
            r15 = 536870912(0x20000000, float:1.0842022E-19)
            goto L118
        L116:
            r15 = 268435456(0x10000000, float:2.524355E-29)
        L118:
            r27 = r27 | r15
        L11a:
            r15 = r27
            goto L120
        L11d:
            r42 = r15
            goto L11a
        L120:
            r27 = r14 & 6
            if (r27 != 0) goto L130
            boolean r27 = r12.C(r2)
            if (r27 == 0) goto L12b
            goto L12d
        L12b:
            r26 = 2
        L12d:
            r26 = r14 | r26
            goto L132
        L130:
            r26 = r14
        L132:
            r27 = r14 & 48
            r6 = r62
            if (r27 != 0) goto L142
            boolean r27 = r12.c(r6)
            if (r27 == 0) goto L140
            r28 = r29
        L140:
            r26 = r26 | r28
        L142:
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L150
            boolean r0 = r12.c(r3)
            if (r0 == 0) goto L14e
            r30 = r31
        L14e:
            r26 = r26 | r30
        L150:
            r0 = r14 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L15e
            boolean r0 = r12.c(r4)
            if (r0 == 0) goto L15c
            r32 = 2048(0x800, float:2.87E-42)
        L15c:
            r26 = r26 | r32
        L15e:
            r0 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r0 != 0) goto L16c
            boolean r0 = r12.O(r9)
            if (r0 == 0) goto L16a
            r34 = r35
        L16a:
            r26 = r26 | r34
        L16c:
            r0 = r14 & r42
            if (r0 != 0) goto L17a
            boolean r0 = r12.O(r10)
            if (r0 == 0) goto L178
            r37 = r38
        L178:
            r26 = r26 | r37
        L17a:
            r0 = r14 & r36
            if (r0 != 0) goto L188
            boolean r0 = r12.O(r11)
            if (r0 == 0) goto L186
            r40 = r41
        L186:
            r26 = r26 | r40
        L188:
            r0 = r14 & r39
            if (r0 != 0) goto L19b
            r0 = r68
            boolean r27 = r12.C(r0)
            if (r27 == 0) goto L196
            r43 = r44
        L196:
            r26 = r26 | r43
        L198:
            r34 = r26
            goto L19e
        L19b:
            r0 = r68
            goto L198
        L19e:
            r26 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r15 & r26
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r1) goto L1b5
            r0 = 4793491(0x492493, float:6.717112E-39)
            r0 = r34 & r0
            r1 = 4793490(0x492492, float:6.71711E-39)
            if (r0 == r1) goto L1b3
            goto L1b5
        L1b3:
            r0 = 0
            goto L1b7
        L1b5:
            r0 = r22
        L1b7:
            r1 = r15 & 1
            boolean r0 = r12.s(r1, r0)
            if (r0 == 0) goto L853
            int r0 = r34 >> 12
            r0 = r0 & 14
            z0.t0 r0 = G4.L.c(r9, r12, r0)
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r35 = r0.booleanValue()
            if (r35 == 0) goto L1d6
            x0.c0 r0 = p466x0.EnumC6727c0.Focused
            goto L1e1
        L1d6:
            int r0 = r53.length()
            if (r0 != 0) goto L1df
            x0.c0 r0 = p466x0.EnumC6727c0.UnfocusedEmpty
            goto L1e1
        L1df:
            x0.c0 r0 = p466x0.EnumC6727c0.UnfocusedNotEmpty
        L1e1:
            if (r3 != 0) goto L1e6
            long r6 = r11.f79859z
            goto L1f2
        L1e6:
            if (r4 == 0) goto L1eb
            long r6 = r11.f79819A
            goto L1f2
        L1eb:
            if (r35 == 0) goto L1f0
            long r6 = r11.f79857x
            goto L1f2
        L1f0:
            long r6 = r11.f79858y
        L1f2:
            z0.E1 r1 = p446w0.o6.f79570a
            java.lang.Object r1 = r12.y(r1)
            w0.n6 r1 = (p446w0.n6) r1
            z1.X r10 = r1.f79458j
            long r2 = r10.b()
            int r26 = V0.C2558y.f23312j
            long r4 = V0.C2558y.f23311i
            boolean r2 = V0.C2558y.c(r2, r4)
            z1.X r1 = r1.l
            if (r2 == 0) goto L216
            long r2 = r1.b()
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 == 0) goto L22a
        L216:
            long r2 = r10.b()
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L22d
            long r2 = r1.b()
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 == 0) goto L22d
        L22a:
            r14 = r22
            goto L22e
        L22d:
            r14 = 0
        L22e:
            long r2 = r1.b()
            r4 = 16
            if (r14 == 0) goto L23c
            int r26 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r26 == 0) goto L23b
            goto L23c
        L23b:
            r2 = r6
        L23c:
            long r26 = r10.b()
            if (r14 == 0) goto L249
            int r4 = (r26 > r4 ? 1 : (r26 == r4 ? 0 : -1))
            if (r4 == 0) goto L247
            goto L249
        L247:
            r4 = r6
            goto L24b
        L249:
            r4 = r26
        L24b:
            if (r56 == 0) goto L254
            if (r8 == 0) goto L254
            r37 = r22
        L251:
            r38 = r1
            goto L257
        L254:
            r37 = 0
            goto L251
        L257:
            java.lang.String r1 = "TextFieldInputState"
            r39 = r2
            r3 = r25
            r2 = 0
            I.C0 r0 = I.P0.e(r0, r1, r12, r3, r2)
            y0.A r1 = p486y0.A.FastSpatial
            I.E r29 = p446w0.U2.b(r1, r12)
            I.T0 r30 = I.i1.f6768a
            I.b0 r1 = r0.f6558a
            z0.C0 r2 = r1.f6712b
            java.lang.Object r2 = r2.getValue()
            x0.c0 r2 = (p466x0.EnumC6727c0) r2
            r3 = -1436405362(0xffffffffaa62318e, float:-2.0090025E-13)
            r12.P(r3)
            int[] r3 = x0.G0.a.f82520b
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r41 = 0
            r42 = 1065353216(0x3f800000, float:1.0)
            r43 = r3
            r3 = r22
            if (r2 == r3) goto L292
            r3 = 2
            if (r2 == r3) goto L29c
            r3 = 3
            if (r2 != r3) goto L296
        L292:
            r3 = r42
        L294:
            r2 = 0
            goto L2a1
        L296:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L29c:
            if (r37 == 0) goto L292
            r3 = r41
            goto L294
        L2a1:
            r12.Y(r2)
            java.lang.Float r27 = java.lang.Float.valueOf(r3)
            z0.C0 r2 = r0.f6561d
            java.lang.Object r3 = r2.getValue()
            x0.c0 r3 = (p466x0.EnumC6727c0) r3
            r26 = r0
            r0 = -1436405362(0xffffffffaa62318e, float:-2.0090025E-13)
            r12.P(r0)
            int r0 = r3.ordinal()
            r0 = r43[r0]
            r3 = 1
            if (r0 == r3) goto L2c7
            r3 = 2
            if (r0 == r3) goto L2d1
            r3 = 3
            if (r0 != r3) goto L2cb
        L2c7:
            r3 = r42
        L2c9:
            r0 = 0
            goto L2d6
        L2cb:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L2d1:
            if (r37 == 0) goto L2c7
            r3 = r41
            goto L2c9
        L2d6:
            r12.Y(r0)
            java.lang.Float r28 = java.lang.Float.valueOf(r3)
            r26.e()
            r3 = -709912974(0xffffffffd5af9672, float:-2.4132587E13)
            r12.P(r3)
            r12.Y(r0)
            r32 = 196608(0x30000, float:2.75506E-40)
            r31 = r12
            I.C0$d r45 = I.P0.c(r26, r27, r28, r29, r30, r31, r32)
            r0 = r31
            y0.A r3 = p486y0.A.FastEffects
            I.E r12 = p446w0.U2.b(r3, r0)
            r21 = r2
            y0.A r2 = p486y0.A.SlowEffects
            I.E r2 = p446w0.U2.b(r2, r0)
            r27 = r2
            z0.C0 r2 = r1.f6712b
            java.lang.Object r2 = r2.getValue()
            x0.c0 r2 = (p466x0.EnumC6727c0) r2
            r28 = r2
            r2 = -1093194547(0xffffffffbed72ccd, float:-0.42026368)
            r0.P(r2)
            int r2 = r28.ordinal()
            r2 = r43[r2]
            r46 = r4
            r4 = 1
            if (r2 == r4) goto L331
            r4 = 2
            if (r2 == r4) goto L32e
            r4 = 3
            if (r2 != r4) goto L328
        L324:
            r4 = r41
        L326:
            r2 = 0
            goto L334
        L328:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L32e:
            if (r37 == 0) goto L331
            goto L324
        L331:
            r4 = r42
            goto L326
        L334:
            r0.Y(r2)
            java.lang.Float r2 = java.lang.Float.valueOf(r4)
            java.lang.Object r4 = r21.getValue()
            x0.c0 r4 = (p466x0.EnumC6727c0) r4
            r5 = -1093194547(0xffffffffbed72ccd, float:-0.42026368)
            r0.P(r5)
            int r4 = r4.ordinal()
            r4 = r43[r4]
            r5 = 1
            if (r4 == r5) goto L363
            r5 = 2
            if (r4 == r5) goto L360
            r5 = 3
            if (r4 != r5) goto L35a
        L356:
            r5 = r41
        L358:
            r4 = 0
            goto L366
        L35a:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L360:
            if (r37 == 0) goto L363
            goto L356
        L363:
            r5 = r42
            goto L358
        L366:
            r0.Y(r4)
            java.lang.Float r28 = java.lang.Float.valueOf(r5)
            I.C0$b r4 = r26.e()
            r5 = -984009111(0xffffffffc5593669, float:-3475.4006)
            r0.P(r5)
            x0.c0 r5 = p466x0.EnumC6727c0.Focused
            r20 = r2
            x0.c0 r2 = p466x0.EnumC6727c0.UnfocusedEmpty
            boolean r29 = r4.d(r5, r2)
            if (r29 == 0) goto L387
        L383:
            r29 = r12
        L385:
            r2 = 0
            goto L398
        L387:
            boolean r5 = r4.d(r2, r5)
            if (r5 != 0) goto L395
            x0.c0 r5 = p466x0.EnumC6727c0.UnfocusedNotEmpty
            boolean r2 = r4.d(r5, r2)
            if (r2 == 0) goto L383
        L395:
            r29 = r27
            goto L385
        L398:
            r0.Y(r2)
            r31 = r0
            r27 = r20
            I.C0$d r0 = I.P0.c(r26, r27, r28, r29, r30, r31, r32)
            r2 = r31
            z0.C0 r4 = r1.f6712b
            java.lang.Object r4 = r4.getValue()
            x0.c0 r4 = (p466x0.EnumC6727c0) r4
            r5 = -1258455321(0xffffffffb4fd7ee7, float:-4.7217256E-7)
            r2.P(r5)
            int r4 = r4.ordinal()
            r4 = r43[r4]
            r5 = 1
            if (r4 == r5) goto L3c2
            r5 = 2
            if (r4 == r5) goto L3cc
            r5 = 3
            if (r4 != r5) goto L3c6
        L3c2:
            r5 = r42
        L3c4:
            r4 = 0
            goto L3d1
        L3c6:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L3cc:
            if (r37 == 0) goto L3c2
            r5 = r41
            goto L3c4
        L3d1:
            r2.Y(r4)
            java.lang.Float r27 = java.lang.Float.valueOf(r5)
            java.lang.Object r4 = r21.getValue()
            x0.c0 r4 = (p466x0.EnumC6727c0) r4
            r5 = -1258455321(0xffffffffb4fd7ee7, float:-4.7217256E-7)
            r2.P(r5)
            int r4 = r4.ordinal()
            r4 = r43[r4]
            r5 = 1
            if (r4 == r5) goto L401
            r5 = 2
            if (r4 == r5) goto L3fd
            r5 = 3
            if (r4 != r5) goto L3f7
        L3f3:
            r41 = r42
        L3f5:
            r4 = 0
            goto L403
        L3f7:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L3fd:
            r5 = 3
            if (r37 == 0) goto L3f3
            goto L3f5
        L401:
            r5 = 3
            goto L3f3
        L403:
            r2.Y(r4)
            java.lang.Float r28 = java.lang.Float.valueOf(r41)
            r26.e()
            r5 = 2126293195(0x7ebca8cb, float:1.2538564E38)
            r2.P(r5)
            r2.Y(r4)
            r31 = r2
            r29 = r12
            I.C0$d r2 = I.P0.c(r26, r27, r28, r29, r30, r31, r32)
            r4 = r31
            I.E r29 = p446w0.U2.b(r3, r4)
            java.lang.Object r3 = r21.getValue()
            x0.c0 r3 = (p466x0.EnumC6727c0) r3
            r5 = -12973394(0xffffffffff3a0aae, float:-2.4729186E38)
            r4.P(r5)
            int r3 = r3.ordinal()
            r3 = r43[r3]
            r12 = 1
            if (r3 != r12) goto L43d
            r27 = r39
        L43b:
            r3 = 0
            goto L440
        L43d:
            r27 = r46
            goto L43b
        L440:
            r4.Y(r3)
            W0.c r3 = V0.C2558y.f(r27)
            boolean r12 = r4.O(r3)
            java.lang.Object r5 = r4.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != 0) goto L455
            if (r5 != r8) goto L461
        L455:
            H.a0$a r5 = H.C1152a0.f5733a
            java.lang.Object r3 = r5.invoke(r3)
            r5 = r3
            I.S0 r5 = (I.S0) r5
            r4.t(r5)
        L461:
            r30 = r5
            I.S0 r30 = (I.S0) r30
            z0.C0 r3 = r1.f6712b
            java.lang.Object r3 = r3.getValue()
            x0.c0 r3 = (p466x0.EnumC6727c0) r3
            r5 = -12973394(0xffffffffff3a0aae, float:-2.4729186E38)
            r4.P(r5)
            int r3 = r3.ordinal()
            r3 = r43[r3]
            r5 = 1
            if (r3 != r5) goto L481
            r5 = r10
            r9 = r39
        L47f:
            r3 = 0
            goto L485
        L481:
            r5 = r10
            r9 = r46
            goto L47f
        L485:
            r4.Y(r3)
            V0.y r3 = new V0.y
            r3.<init>(r9)
            java.lang.Object r9 = r21.getValue()
            x0.c0 r9 = (p466x0.EnumC6727c0) r9
            r10 = -12973394(0xffffffffff3a0aae, float:-2.4729186E38)
            r4.P(r10)
            int r9 = r9.ordinal()
            r9 = r43[r9]
            r12 = 1
            if (r9 != r12) goto L4a6
            r9 = r39
        L4a4:
            r12 = 0
            goto L4a9
        L4a6:
            r9 = r46
            goto L4a4
        L4a9:
            r4.Y(r12)
            V0.y r12 = new V0.y
            r12.<init>(r9)
            r26.e()
            r9 = 1954111929(0x747961b9, float:7.9032225E31)
            r4.P(r9)
            r9 = 0
            r4.Y(r9)
            r27 = r3
            r31 = r4
            r28 = r12
            I.C0$d r3 = I.P0.c(r26, r27, r28, r29, r30, r31, r32)
            r4 = r31
            java.lang.Object r10 = r21.getValue()
            x0.c0 r10 = (p466x0.EnumC6727c0) r10
            r10 = -464752477(0xffffffffe44c70a3, float:-1.5085008E22)
            r4.P(r10)
            r4.Y(r9)
            W0.c r9 = V0.C2558y.f(r6)
            boolean r12 = r4.O(r9)
            java.lang.Object r10 = r4.A()
            if (r12 != 0) goto L4e9
            if (r10 != r8) goto L4f5
        L4e9:
            H.a0$a r10 = H.C1152a0.f5733a
            java.lang.Object r9 = r10.invoke(r9)
            r10 = r9
            I.S0 r10 = (I.S0) r10
            r4.t(r10)
        L4f5:
            r30 = r10
            I.S0 r30 = (I.S0) r30
            z0.C0 r1 = r1.f6712b
            java.lang.Object r1 = r1.getValue()
            x0.c0 r1 = (p466x0.EnumC6727c0) r1
            r1 = -464752477(0xffffffffe44c70a3, float:-1.5085008E22)
            r4.P(r1)
            r12 = 0
            r4.Y(r12)
            V0.y r9 = new V0.y
            r9.<init>(r6)
            java.lang.Object r10 = r21.getValue()
            x0.c0 r10 = (p466x0.EnumC6727c0) r10
            r4.P(r1)
            r4.Y(r12)
            V0.y r1 = new V0.y
            r1.<init>(r6)
            r26.e()
            r6 = 1190923886(0x46fc0e6e, float:32263.215)
            r4.P(r6)
            r4.Y(r12)
            r28 = r1
            r31 = r4
            r27 = r9
            I.C0$d r1 = I.P0.c(r26, r27, r28, r29, r30, r31, r32)
            r6 = r31
            java.lang.Object r4 = r6.A()
            if (r4 != r8) goto L547
            x0.F0 r4 = new x0.F0
            r4.<init>()
            r6.t(r4)
        L547:
            r17 = r4
            x0.F0 r17 = (p466x0.F0) r17
            if (r56 != 0) goto L566
            r1 = -1891724857(0xffffffff8f3e91c7, float:-9.395799E-30)
            r6.P(r1)
            r4 = 0
            r6.Y(r4)
            r10 = r5
            r3 = r11
            r7 = r15
            r50 = r16
            r11 = r38
            r1 = 1
            r5 = 2
            r9 = 0
            r24 = 3
            r25 = 48
            goto L58f
        L566:
            r4 = 0
            r9 = -1891724856(0xffffffff8f3e91c8, float:-9.3958E-30)
            r6.P(r9)
            x0.z0 r9 = new x0.z0
            r13 = r1
            r10 = r5
            r7 = r15
            r50 = r16
            r12 = r45
            r1 = 1
            r5 = 2
            r24 = 3
            r25 = 48
            r16 = r56
            r15 = r3
            r3 = r11
            r11 = r38
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            r12 = -1076580032(0xffffffffbfd4b140, float:-1.6616592)
            H0.h r9 = H0.i.c(r12, r1, r9, r6)
            r6.Y(r4)
        L58f:
            if (r63 != 0) goto L594
            long r12 = r3.f79822D
            goto L5a0
        L594:
            if (r64 == 0) goto L599
            long r12 = r3.f79823E
            goto L5a0
        L599:
            if (r35 == 0) goto L59e
            long r12 = r3.f79820B
            goto L5a0
        L59e:
            long r12 = r3.f79821C
        L5a0:
            java.lang.Object r4 = r6.A()
            if (r4 != r8) goto L5b7
            I.A0 r4 = new I.A0
            r14 = 18
            r4.<init>(r0, r14)
            r15 = r50
            z0.M r4 = C4.f.g(r4, r15)
            r6.t(r4)
            goto L5bb
        L5b7:
            r15 = r50
            r14 = 18
        L5bb:
            z0.D1 r4 = (p506z0.D1) r4
            if (r57 == 0) goto L601
            int r16 = r53.length()
            if (r16 != 0) goto L601
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L601
            r4 = -1890614312(0xffffffff8f4f83d8, float:-1.023128E-29)
            r6.P(r4)
            r22 = r1
            r1 = r0
            x0.B0 r0 = new x0.B0
            r5 = r57
            r17 = r7
            r16 = r9
            r4 = r10
            r23 = r14
            r10 = r59
            r14 = r68
            r7 = r2
            r9 = r3
            r2 = r12
            r13 = r22
            r12 = r61
            r0.<init>(r1, r2, r4, r5)
            r1 = 1405547205(0x53c6f2c5, float:1.708953E12)
            H0.h r0 = H0.i.c(r1, r13, r0, r6)
            r2 = 0
            r6.Y(r2)
            r21 = r0
            goto L61d
        L601:
            r12 = r61
            r13 = r1
            r17 = r7
            r16 = r9
            r4 = r10
            r23 = r14
            r10 = r59
            r14 = r68
            r7 = r2
            r9 = r3
            r2 = 0
            r0 = -1890217110(0xffffffff8f55936a, float:-1.0530102E-29)
            r6.P(r0)
            r6.Y(r2)
            r21 = 0
        L61d:
            if (r63 != 0) goto L623
            long r0 = r9.f79830L
        L621:
            r2 = r0
            goto L630
        L623:
            if (r64 == 0) goto L628
            long r0 = r9.f79831M
            goto L621
        L628:
            if (r35 == 0) goto L62d
            long r0 = r9.f79828J
            goto L621
        L62d:
            long r0 = r9.f79829K
            goto L621
        L630:
            java.lang.Object r0 = r6.A()
            if (r0 != r8) goto L644
            bb.b r0 = new bb.b
            r1 = 8
            r0.<init>(r7, r1)
            z0.M r0 = C4.f.g(r0, r15)
            r6.t(r0)
        L644:
            z0.D1 r0 = (p506z0.D1) r0
            if (r60 == 0) goto L66f
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L66f
            r0 = -1889877907(0xffffffff8f5ac06d, float:-1.078529E-29)
            r6.P(r0)
            x0.C0 r0 = new x0.C0
            r5 = r60
            r1 = r7
            r0.<init>(r1, r2, r4, r5)
            r1 = 606594655(0x2427e65f, float:3.6407484E-17)
            H0.h r0 = H0.i.c(r1, r13, r0, r6)
            r2 = 0
            r6.Y(r2)
            r5 = r0
            goto L67a
        L66f:
            r2 = 0
            r0 = -1889500886(0xffffffff8f60812a, float:-1.1068929E-29)
            r6.P(r0)
            r6.Y(r2)
            r5 = 0
        L67a:
            r0 = -1888924534(0xffffffff8f694c8a, float:-1.1502528E-29)
            r6.P(r0)
            r6.Y(r2)
            if (r63 != 0) goto L688
            long r0 = r9.f79852r
            goto L694
        L688:
            if (r64 == 0) goto L68d
            long r0 = r9.f79853s
            goto L694
        L68d:
            if (r35 == 0) goto L692
            long r0 = r9.f79850p
            goto L694
        L692:
            long r0 = r9.f79851q
        L694:
            if (r58 != 0) goto L6a4
            r0 = -1888749663(0xffffffff8f6bf7a1, float:-1.1634086E-29)
            r6.P(r0)
            r2 = 0
            r6.Y(r2)
            r7 = r58
            r3 = 0
            goto L6bd
        L6a4:
            r2 = 0
            r3 = -1888749662(0xffffffff8f6bf7a2, float:-1.1634087E-29)
            r6.P(r3)
            x0.A0 r3 = new x0.A0
            r7 = r58
            r3.<init>(r0, r7)
            r0 = -1736293487(0xffffffff98824391, float:-3.3672437E-24)
            H0.h r0 = H0.i.c(r0, r13, r3, r6)
            r6.Y(r2)
            r3 = r0
        L6bd:
            if (r63 != 0) goto L6c2
            long r0 = r9.f79856v
            goto L6ce
        L6c2:
            if (r64 == 0) goto L6c7
            long r0 = r9.w
            goto L6ce
        L6c7:
            if (r35 == 0) goto L6cc
            long r0 = r9.f79854t
            goto L6ce
        L6cc:
            long r0 = r9.f79855u
        L6ce:
            if (r10 != 0) goto L6dc
            r0 = -1888469888(0xffffffff8f703c80, float:-1.18445655E-29)
            r6.P(r0)
            r2 = 0
            r6.Y(r2)
            r4 = 0
            goto L6f3
        L6dc:
            r2 = 0
            r4 = -1888469887(0xffffffff8f703c81, float:-1.1844566E-29)
            r6.P(r4)
            x0.E0 r4 = new x0.E0
            r4.<init>(r0, r10)
            r0 = 1334518521(0x4f8b22f9, float:4.66865E9)
            H0.h r0 = H0.i.c(r0, r13, r4, r6)
            r6.Y(r2)
            r4 = r0
        L6f3:
            if (r63 != 0) goto L6f8
            long r0 = r9.f79826H
            goto L704
        L6f8:
            if (r64 == 0) goto L6fd
            long r0 = r9.f79827I
            goto L704
        L6fd:
            if (r35 == 0) goto L702
            long r0 = r9.f79824F
            goto L704
        L702:
            long r0 = r9.f79825G
        L704:
            if (r12 != 0) goto L712
            r0 = -1888176380(0xffffffff8f74b704, float:-1.2065376E-29)
            r6.P(r0)
            r2 = 0
            r6.Y(r2)
            r11 = 0
            goto L729
        L712:
            r2 = 0
            r15 = -1888176379(0xffffffff8f74b705, float:-1.2065377E-29)
            r6.P(r15)
            x0.D0 r15 = new x0.D0
            r15.<init>(r0, r11, r12)
            r0 = 837168720(0x31e62e50, float:6.699146E-9)
            H0.h r0 = H0.i.c(r0, r13, r15, r6)
            r6.Y(r2)
            r11 = r0
        L729:
            int[] r0 = x0.G0.a.f82519a
            int r1 = r52.ordinal()
            r0 = r0[r1]
            if (r0 == r13) goto L7eb
            r1 = 2
            if (r0 != r1) goto L7e1
            r0 = -1886778186(0xffffffff8f8a0cb6, float:-1.3612747E-29)
            r6.P(r0)
            java.lang.Object r0 = r6.A()
            if (r0 != r8) goto L752
            U0.f r0 = new U0.f
            r1 = r3
            r2 = 0
            r0.<init>(r2)
            z0.C0 r0 = C4.f.h(r0)
            r6.t(r0)
            goto L753
        L752:
            r1 = r3
        L753:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            x0.w0 r2 = new x0.w0
            r3 = r55
            r15 = r66
            r2.<init>(r0, r3, r15, r14)
            r20 = r1
            r1 = 528115858(0x1f7a6892, float:5.3026058E-20)
            H0.h r1 = H0.i.c(r1, r13, r2, r6)
            x0.u0 r44 = new x0.u0
            java.lang.Class<z0.D1> r46 = p506z0.D1.class
            java.lang.String r47 = "value"
            java.lang.String r48 = "getValue()Ljava/lang/Object;"
            r49 = 0
            r44.<init>(r45, r46, r47, r48, r49)
            r13 = r44
            r2 = r45
            x0.G0$b r9 = new x0.G0$b
            r9.<init>(r13)
            r13 = r17
            r17 = r1
            r1 = r13 & 7168(0x1c00, float:1.0045E-41)
            r26 = r4
            r4 = 2048(0x800, float:2.87E-42)
            if (r1 != r4) goto L78c
            r22 = 1
            goto L78e
        L78c:
            r22 = 0
        L78e:
            boolean r1 = r6.O(r2)
            r1 = r22 | r1
            java.lang.Object r4 = r6.A()
            if (r1 != 0) goto L79c
            if (r4 != r8) goto L7a4
        L79c:
            x0.p0 r4 = new x0.p0
            r4.<init>(r3, r2, r0)
            r6.t(r4)
        L7a4:
            oi.l r4 = (p308oi.l) r4
            int r0 = r13 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | 6
            int r1 = r34 << 21
            r1 = r1 & r19
            r0 = r0 | r1
            int r1 = r13 << 18
            r1 = r1 & r18
            r0 = r0 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            int r2 = r34 >> 3
            r1 = r1 & r2
            r1 = r1 | 384(0x180, float:5.38E-43)
            r7 = r62
            r8 = r3
            r10 = r4
            r14 = r6
            r12 = r11
            r13 = r15
            r2 = r16
            r11 = r17
            r3 = r20
            r4 = r26
            r6 = 0
            r15 = r0
            r16 = r1
            r1 = r21
            r0 = r54
            p446w0.C6432j3.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r4 = r14
            r0 = 0
            r4.Y(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L857
        L7e1:
            r0 = r2
            r4 = r6
            r1 = 493292232(0x1d670ac8, float:3.057817E-21)
            ai.n r0 = J3.A.a(r1, r4, r0)
            throw r0
        L7eb:
            r0 = r2
            r26 = r4
            r4 = r6
            r12 = r11
            r13 = r17
            r1 = r21
            r2 = r45
            r6 = 0
            r7 = -1887830698(0xffffffff8f79fd56, float:-1.23254386E-29)
            r4.P(r7)
            x0.x0 r7 = new x0.x0
            r8 = r68
            r7.<init>(r8)
            r9 = -1729858187(0xffffffff98e47575, float:-5.905522E-24)
            r10 = 1
            H0.h r10 = H0.i.c(r9, r10, r7, r4)
            x0.t0 r44 = new x0.t0
            java.lang.Class<z0.D1> r46 = p506z0.D1.class
            java.lang.String r47 = "value"
            java.lang.String r48 = "getValue()Ljava/lang/Object;"
            r49 = 0
            r45 = r2
            r44.<init>(r45, r46, r47, r48, r49)
            r2 = r44
            x0.G0$b r9 = new x0.G0$b
            r9.<init>(r2)
            int r2 = r13 >> 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r2 = r2 | 6
            int r7 = r34 << 21
            r7 = r7 & r19
            r2 = r2 | r7
            int r7 = r13 << 18
            r7 = r7 & r18
            r14 = r2 | r7
            int r2 = r34 >> 6
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r15 = r2 | 48
            r0 = r54
            r8 = r55
            r7 = r62
            r2 = r1
            r13 = r4
            r11 = r12
            r1 = r16
            r4 = r26
            r12 = r66
            p446w0.I5.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r4 = r13
            r2 = 0
            r4.Y(r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L857
        L853:
            r4 = r12
            r4.I()
        L857:
            z0.S0 r0 = r4.a0()
            if (r0 == 0) goto L88f
            r1 = r0
            x0.q0 r0 = new x0.q0
            r2 = r53
            r3 = r54
            r4 = r55
            r5 = r56
            r6 = r57
            r7 = r58
            r8 = r59
            r9 = r60
            r10 = r61
            r11 = r62
            r12 = r63
            r13 = r64
            r14 = r65
            r15 = r66
            r16 = r67
            r17 = r68
            r18 = r70
            r19 = r71
            r51 = r1
            r1 = r52
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1 = r51
            r1.f85921d = r0
        L88f:
            return
    }

    public static final void b(long r7, p507z1.X r9, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12) {
            r0 = 396611577(0x17a3cff9, float:1.0586128E-24)
            z0.q r5 = r11.i(r0)
            boolean r11 = r5.f(r7)
            if (r11 == 0) goto Lf
            r11 = 4
            goto L10
        Lf:
            r11 = 2
        L10:
            r11 = r11 | r12
            boolean r0 = r5.O(r9)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r11 = r11 | r0
            r0 = r12 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L2d
            boolean r0 = r5.C(r10)
            if (r0 == 0) goto L2a
            r0 = 256(0x100, float:3.59E-43)
            goto L2c
        L2a:
            r0 = 128(0x80, float:1.8E-43)
        L2c:
            r11 = r11 | r0
        L2d:
            r0 = r11 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 == r1) goto L35
            r0 = 1
            goto L36
        L35:
            r0 = 0
        L36:
            r1 = r11 & 1
            boolean r0 = r5.s(r1, r0)
            if (r0 == 0) goto L4a
            r6 = r11 & 1022(0x3fe, float:1.432E-42)
            r1 = r7
            r3 = r9
            r4 = r10
            Qd.b.d(r1, r3, r4, r5, r6)
            r8 = r1
            r10 = r3
            r11 = r4
            goto L50
        L4a:
            r11 = r10
            r10 = r9
            r8 = r7
            r5.I()
        L50:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto L5d
            x0.r0 r7 = new x0.r0
            r7.<init>(r8, r10, r11, r12)
            r0.f85921d = r7
        L5d:
            return
    }

    public static final void c(long r3, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r5, p506z0.InterfaceC6988n r6, int r7) {
            r0 = 590397809(0x2330c171, float:9.581942E-18)
            z0.q r6 = r6.i(r0)
            boolean r0 = r6.f(r3)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r7
            boolean r1 = r6.C(r5)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            r1 = r0 & 19
            r2 = 18
            if (r1 == r2) goto L25
            r1 = 1
            goto L26
        L25:
            r1 = 0
        L26:
            r2 = r0 & 1
            boolean r1 = r6.s(r2, r1)
            if (r1 == 0) goto L42
            z0.T r1 = p446w0.C6519w0.f79895a
            V0.y r2 = new V0.y
            r2.<init>(r3)
            z0.P0 r1 = r1.b(r2)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r2 = 8
            r0 = r0 | r2
            p506z0.F.a(r1, r5, r6, r0)
            goto L45
        L42:
            r6.I()
        L45:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L52
            x0.s0 r0 = new x0.s0
            r0.<init>(r3, r5, r7)
            r6.f85921d = r0
        L52:
            return
    }

    public static final O0.i d(O0.i r1, boolean r2, java.lang.String r3) {
            if (r2 == 0) goto Ld
            db.h r2 = new db.h
            r0 = 1
            r2.<init>(r3, r0)
            r3 = 0
            O0.i r1 = p447w1.v.b(r1, r3, r2)
        Ld:
            return r1
    }

    public static final O0.c.b e(w0.J5.b r3) {
            if (r3 == 0) goto L5
            O0.e$a r3 = r3.f78314b
            return r3
        L5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown position: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final O0.c.b f(p446w0.J5 r3) {
            boolean r0 = r3 instanceof w0.J5.a
            if (r0 == 0) goto L9
            w0.J5$a r3 = (w0.J5.a) r3
            O0.c$b r3 = r3.f78312a
            return r3
        L9:
            boolean r0 = r3 instanceof w0.J5.b
            if (r0 == 0) goto L12
            w0.J5$b r3 = (w0.J5.b) r3
            O0.e$a r3 = r3.f78313a
            return r3
        L12:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown position: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final float g(p506z0.InterfaceC6988n r5) {
            z0.E1 r0 = p446w0.o6.f79570a
            java.lang.Object r0 = r5.y(r0)
            w0.n6 r0 = (p446w0.n6) r0
            z1.X r0 = r0.l
            z1.y r0 = r0.f86332b
            long r0 = r0.f86422c
            long r2 = p486y0.T.l
            boolean r4 = O1.p.d(r0)
            if (r4 == 0) goto L17
            goto L18
        L17:
            r0 = r2
        L18:
            z0.E1 r2 = p312p1.C5675o0.f67966h
            java.lang.Object r5 = r5.y(r2)
            O1.c r5 = (O1.c) r5
            float r5 = r5.K(r0)
            r0 = 2
            float r0 = (float) r0
            float r5 = r5 / r0
            return r5
    }

    public static final float h(p506z0.InterfaceC6988n r2) {
            z0.E1 r0 = p446w0.W1.f78710c
            java.lang.Object r2 = r2.y(r0)
            O1.f r2 = (O1.f) r2
            float r2 = r2.f14397a
            boolean r0 = java.lang.Float.isNaN(r2)
            r1 = 0
            if (r0 == 0) goto L12
            float r2 = (float) r1
        L12:
            float r0 = p486y0.N.f84309d
            float r2 = r2 - r0
            r0 = 2
            float r0 = (float) r0
            float r2 = r2 / r0
            float r0 = (float) r1
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r1 >= 0) goto L1e
            return r0
        L1e:
            return r2
    }
}
