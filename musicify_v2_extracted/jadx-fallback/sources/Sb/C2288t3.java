package Sb;

/* JADX INFO: renamed from: Sb.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2288t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f20478a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f20479b = 0.0f;

    /* JADX INFO: renamed from: Sb.t3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f20480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f20481b;

        public a(java.lang.String r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f20480a = r1
                r0.f20481b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2050b1 r28, p506z0.InterfaceC6988n r29, java.lang.Integer r30) {
                r27 = this;
                r0 = r27
                r1 = r28
                S.b1 r1 = (S.InterfaceC2050b1) r1
                r2 = r29
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                r3 = r30
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.String r4 = "$this$Button"
                kotlin.jvm.internal.l.g(r1, r4)
                r1 = r3 & 17
                r3 = 16
                if (r1 != r3) goto L28
                boolean r1 = r2.j()
                if (r1 != 0) goto L24
                goto L28
            L24:
                r2.I()
                goto L5c
            L28:
                z0.E1 r1 = Rb.n.f17010e
                java.lang.Object r1 = r2.y(r1)
                bc.g r1 = (p036bc.g) r1
                g8.a r1 = r1.f35710n
                z1.X r22 = r1.d(r2)
                r25 = 0
                r26 = 131066(0x1fffa, float:1.83663E-40)
                r23 = r2
                java.lang.String r2 = r0.f20480a
                r3 = 0
                long r4 = r0.f20481b
                r6 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r24 = 0
                p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            L5c:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: Sb.t3$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20482a = null;

        static {
                Sb.u3[] r0 = Sb.EnumC2295u3.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Sb.u3 r1 = Sb.EnumC2295u3.Filled     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Sb.u3 r1 = Sb.EnumC2295u3.OutlinedKey     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Sb.u3 r1 = Sb.EnumC2295u3.OutlinedSecondary     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Sb.C2288t3.b.f20482a = r0
                return
        }
    }

    static {
            r0 = 36
            float r0 = (float) r0
            Sb.C2288t3.f20478a = r0
            r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            float r0 = (float) r0
            Sb.C2288t3.f20479b = r0
            return
    }

    public static final void a(java.lang.String r26, p308oi.a<kotlin.Unit> r27, O0.i r28, boolean r29, long r30, Sb.EnumC2295u3 r32, p506z0.InterfaceC6988n r33, int r34, int r35) {
            r1 = r26
            r2 = r27
            r0 = r34
            r3 = 1
            r4 = 32
            r5 = 4
            r6 = 16
            java.lang.String r7 = "text"
            kotlin.jvm.internal.l.g(r1, r7)
            java.lang.String r7 = "onClick"
            kotlin.jvm.internal.l.g(r2, r7)
            r7 = -1345253587(0xffffffffafd10f2d, float:-3.8027662E-10)
            r8 = r33
            z0.q r12 = r8.i(r7)
            r7 = r0 & 6
            r8 = 2
            if (r7 != 0) goto L2f
            boolean r7 = r12.O(r1)
            if (r7 == 0) goto L2c
            r7 = r5
            goto L2d
        L2c:
            r7 = r8
        L2d:
            r7 = r7 | r0
            goto L30
        L2f:
            r7 = r0
        L30:
            r9 = r0 & 48
            if (r9 != 0) goto L3e
            boolean r9 = r12.C(r2)
            if (r9 == 0) goto L3c
            r9 = r4
            goto L3d
        L3c:
            r9 = r6
        L3d:
            r7 = r7 | r9
        L3e:
            r5 = r35 & 4
            if (r5 == 0) goto L47
            r7 = r7 | 384(0x180, float:5.38E-43)
        L44:
            r9 = r28
            goto L59
        L47:
            r9 = r0 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L44
            r9 = r28
            boolean r10 = r12.O(r9)
            if (r10 == 0) goto L56
            r10 = 256(0x100, float:3.59E-43)
            goto L58
        L56:
            r10 = 128(0x80, float:1.8E-43)
        L58:
            r7 = r7 | r10
        L59:
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            r10 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L74
            r10 = r35 & 16
            if (r10 != 0) goto L6e
            r10 = r30
            boolean r13 = r12.f(r10)
            if (r13 == 0) goto L70
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L72
        L6e:
            r10 = r30
        L70:
            r13 = 8192(0x2000, float:1.148E-41)
        L72:
            r7 = r7 | r13
            goto L76
        L74:
            r10 = r30
        L76:
            r4 = r35 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r4 == 0) goto L80
            r7 = r7 | r13
        L7d:
            r13 = r32
            goto L91
        L80:
            r13 = r13 & r0
            if (r13 != 0) goto L7d
            r13 = r32
            boolean r14 = r12.O(r13)
            if (r14 == 0) goto L8e
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L90
        L8e:
            r14 = 65536(0x10000, float:9.1835E-41)
        L90:
            r7 = r7 | r14
        L91:
            r14 = 74899(0x12493, float:1.04956E-40)
            r14 = r14 & r7
            r15 = 74898(0x12492, float:1.04954E-40)
            if (r14 != r15) goto Lab
            boolean r14 = r12.j()
            if (r14 != 0) goto La1
            goto Lab
        La1:
            r12.I()
            r4 = r29
            r3 = r9
            r5 = r10
            r7 = r13
            goto L1d4
        Lab:
            r12.z0()
            r14 = r0 & 1
            r15 = -57345(0xffffffffffff1fff, float:NaN)
            if (r14 == 0) goto Lcc
            boolean r14 = r12.g0()
            if (r14 == 0) goto Lbc
            goto Lcc
        Lbc:
            r12.I()
            r4 = r35 & 16
            if (r4 == 0) goto Lc4
            r7 = r7 & r15
        Lc4:
            r5 = r29
        Lc6:
            r18 = r7
            r4 = r9
            r6 = r10
            r9 = r13
            goto Lef
        Lcc:
            if (r5 == 0) goto Ld1
            O0.i$a r5 = O0.i.a.f14365a
            r9 = r5
        Ld1:
            r5 = r35 & 16
            if (r5 == 0) goto Le1
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r12.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35652i
            r7 = r7 & r15
            r10 = r5
        Le1:
            if (r4 == 0) goto Led
            Sb.u3 r4 = Sb.EnumC2295u3.Filled
            r5 = r9
            r9 = r4
            r4 = r5
            r5 = r3
            r18 = r7
            r6 = r10
            goto Lef
        Led:
            r5 = r3
            goto Lc6
        Lef:
            r12.Z()
            z0.E1 r10 = Rb.n.f17009d
            java.lang.Object r11 = r12.y(r10)
            bc.a r11 = (p036bc.a) r11
            long r13 = r11.f35614A
            int[] r11 = Sb.C2288t3.b.f20482a
            int r15 = r9.ordinal()
            r15 = r11[r15]
            r0 = 3
            if (r15 == r3) goto L115
            if (r15 == r8) goto L113
            if (r15 != r0) goto L10d
            r15 = r13
            goto L117
        L10d:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L113:
            r15 = r6
            goto L117
        L115:
            long r15 = V0.C2558y.f23307e
        L117:
            int r17 = r9.ordinal()
            r11 = r11[r17]
            r17 = 0
            if (r11 == r3) goto L137
            if (r11 == r8) goto L131
            if (r11 != r0) goto L12b
            V0.y r8 = new V0.y
            r8.<init>(r13)
            goto L139
        L12b:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L131:
            V0.y r8 = new V0.y
            r8.<init>(r6)
            goto L139
        L137:
            r8 = r17
        L139:
            Sb.u3 r11 = Sb.EnumC2295u3.Filled
            r13 = 0
            if (r9 != r11) goto L140
            r11 = r3
            goto L141
        L140:
            r11 = r13
        L141:
            float r14 = Sb.C2288t3.f20478a
            O0.i r19 = S.C2062f1.f(r4, r14)
            z0.E1 r14 = Rb.n.f17011f
            java.lang.Object r14 = r12.y(r14)
            bc.f r14 = (p036bc.f) r14
            a0.g r14 = r14.f35686k
            r28 = r0
            r0 = 20
            float r0 = (float) r0
            float r13 = (float) r13
            S.T0 r3 = new S.T0
            r3.<init>(r0, r13, r0, r13)
            if (r8 == 0) goto L16b
            float r0 = Sb.C2288t3.f20479b
            r29 = r3
            long r2 = r8.f23313a
            K.M r17 = Bd.c.b(r2, r0)
        L168:
            r0 = r17
            goto L16e
        L16b:
            r29 = r3
            goto L168
        L16e:
            S.T0 r2 = p446w0.C.f78010a
            if (r11 == 0) goto L174
            r2 = r6
            goto L176
        L174:
            long r2 = V0.C2558y.f23310h
        L176:
            if (r11 == 0) goto L180
            r8 = 1053609165(0x3ecccccd, float:0.4)
            long r20 = V0.C2558y.b(r6, r8)
            goto L182
        L180:
            long r20 = V0.C2558y.f23310h
        L182:
            java.lang.Object r8 = r12.y(r10)
            bc.a r8 = (p036bc.a) r8
            long r10 = r8.f35616C
            r17 = 0
            r22 = r2
            r2 = r4
            r4 = r5
            r5 = r14
            r24 = r20
            r20 = r9
            r8 = r22
            r22 = r15
            r16 = r12
            r14 = r10
            r10 = r22
            r12 = r24
            w0.B r3 = p446w0.C.a(r8, r10, r12, r14, r16, r17)
            r12 = r16
            Sb.t3$a r8 = new Sb.t3$a
            r8.<init>(r1, r10)
            r9 = 1016881949(0x3c9c631d, float:0.01909023)
            r10 = 1
            H0.h r11 = H0.i.c(r9, r10, r8, r12)
            int r8 = r18 >> 3
            r9 = r8 & 14
            r10 = 817889280(0x30c00000, float:1.3969839E-9)
            r9 = r9 | r10
            r8 = r8 & 896(0x380, float:1.256E-42)
            r13 = r9 | r8
            r8 = r6
            r7 = 0
            r10 = 0
            r14 = 288(0x120, float:4.04E-43)
            r6 = r3
            r15 = r8
            r3 = r19
            r9 = r29
            r8 = r0
            r0 = r2
            r2 = r27
            p446w0.L.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r3 = r0
            r5 = r15
            r7 = r20
        L1d4:
            z0.S0 r10 = r12.a0()
            if (r10 == 0) goto L1e7
            Sb.s3 r0 = new Sb.s3
            r2 = r27
            r8 = r34
            r9 = r35
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9)
            r10.f85921d = r0
        L1e7:
            return
    }
}
