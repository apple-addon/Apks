package p446w0;

/* JADX INFO: renamed from: w0.y4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6537y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p446w0.C6537y4 f79999a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f80000b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f80001c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V0.C2545k f80002d = null;

    /* JADX INFO: renamed from: w0.y4$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.SliderDefaults$Thumb$1$1", f = "Slider.kt", l = {1216}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f80003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q.k f80004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ M0.q<Q.j> f80005c;

        /* JADX INFO: renamed from: w0.y4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0860a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ M0.q<Q.j> f80006a;

            public C0860a(M0.q<Q.j> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f80006a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    Q.j r1 = (Q.j) r1
                    boolean r2 = r1 instanceof Q.m.b
                    M0.q<Q.j> r0 = r0.f80006a
                    if (r2 == 0) goto Lc
                    r0.add(r1)
                    goto L43
                Lc:
                    boolean r2 = r1 instanceof Q.m.c
                    if (r2 == 0) goto L18
                    Q.m$c r1 = (Q.m.c) r1
                    Q.m$b r1 = r1.f15578a
                    r0.remove(r1)
                    goto L43
                L18:
                    boolean r2 = r1 instanceof Q.m.a
                    if (r2 == 0) goto L24
                    Q.m$a r1 = (Q.m.a) r1
                    Q.m$b r1 = r1.f15576a
                    r0.remove(r1)
                    goto L43
                L24:
                    boolean r2 = r1 instanceof Q.b
                    if (r2 == 0) goto L2c
                    r0.add(r1)
                    goto L43
                L2c:
                    boolean r2 = r1 instanceof Q.c
                    if (r2 == 0) goto L38
                    Q.c r1 = (Q.c) r1
                    Q.b r1 = r1.f15562a
                    r0.remove(r1)
                    goto L43
                L38:
                    boolean r2 = r1 instanceof Q.a
                    if (r2 == 0) goto L43
                    Q.a r1 = (Q.a) r1
                    Q.b r1 = r1.f15561a
                    r0.remove(r1)
                L43:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(Q.k r1, M0.q<Q.j> r2, kotlin.coroutines.Continuation<? super p446w0.C6537y4.a> r3) {
                r0 = this;
                r0.f80004b = r1
                r0.f80005c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                w0.y4$a r2 = new w0.y4$a
                Q.k r0 = r1.f80004b
                M0.q<Q.j> r1 = r1.f80005c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w0.y4$a r0 = (p446w0.C6537y4.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f80003a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L31
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Q.k r5 = r4.f80004b
                Qj.o0 r5 = r5.c()
                w0.y4$a$a r1 = new w0.y4$a$a
                M0.q<Q.j> r3 = r4.f80005c
                r1.<init>(r3)
                r4.f80003a = r2
                r5.getClass()
                fi.a r4 = Qj.o0.l(r5, r1, r4)
                if (r4 != r0) goto L31
                return r0
            L31:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: w0.y4$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<X0.e, U0.c, V0.C2558y, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p446w0.C6537y4.b f80007a = null;

        static {
                w0.y4$b r0 = new w0.y4$b
                r0.<init>()
                p446w0.C6537y4.b.f80007a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(X0.e r11, U0.c r12, V0.C2558y r13) {
                r10 = this;
                r0 = r11
                X0.e r0 = (X0.e) r0
                U0.c r12 = (U0.c) r12
                long r4 = r12.f21743a
                V0.y r13 = (V0.C2558y) r13
                long r1 = r13.f23313a
                w0.y4 r10 = p446w0.C6537y4.f79999a
                float r10 = p446w0.C6537y4.f80001c
                float r10 = r0.A1(r10)
                r11 = 1073741824(0x40000000, float:2.0)
                float r3 = r10 / r11
                r6 = 0
                r9 = 120(0x78, float:1.68E-43)
                r7 = 0
                r8 = 0
                X0.e.k1(r0, r1, r3, r4, r6, r7, r8, r9)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    static {
            w0.y4 r0 = new w0.y4
            r0.<init>()
            p446w0.C6537y4.f79999a = r0
            float r0 = p486y0.M.f84305o
            p446w0.C6537y4.f80000b = r0
            p446w0.C6537y4.f80001c = r0
            V0.k r0 = V0.C2547m.a()
            p446w0.C6537y4.f80002d = r0
            return
    }

    public static p446w0.C6488r4 d(p506z0.InterfaceC6988n r1) {
            z0.E1 r0 = p446w0.C6478q0.f79637a
            java.lang.Object r1 = r1.y(r0)
            w0.o0 r1 = (p446w0.C6464o0) r1
            w0.r4 r1 = g(r1)
            return r1
    }

    public static p446w0.C6488r4 e(long r16, long r18, long r20, long r22, long r24, long r26, long r28, long r30, long r32, long r34, p506z0.InterfaceC6988n r36, int r37) {
            r0 = r37
            r1 = r0 & 4
            if (r1 == 0) goto L9
            long r1 = V0.C2558y.f23311i
            goto Lb
        L9:
            r1 = r20
        Lb:
            r3 = r0 & 16
            if (r3 == 0) goto L12
            long r3 = V0.C2558y.f23311i
            goto L14
        L12:
            r3 = r24
        L14:
            r5 = r0 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L1b
            long r5 = V0.C2558y.f23311i
            goto L1d
        L1b:
            r5 = r30
        L1d:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L24
            long r7 = V0.C2558y.f23311i
            goto L26
        L24:
            r7 = r34
        L26:
            z0.E1 r0 = p446w0.C6478q0.f79637a
            r9 = r36
            java.lang.Object r0 = r9.y(r0)
            w0.o0 r0 = (p446w0.C6464o0) r0
            w0.r4 r0 = g(r0)
            r9 = 16
            int r11 = (r16 > r9 ? 1 : (r16 == r9 ? 0 : -1))
            if (r11 == 0) goto L3d
            r11 = r16
            goto L3f
        L3d:
            long r11 = r0.f79685a
        L3f:
            int r13 = (r18 > r9 ? 1 : (r18 == r9 ? 0 : -1))
            if (r13 == 0) goto L46
            r13 = r18
            goto L48
        L46:
            long r13 = r0.f79686b
        L48:
            int r15 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r15 == 0) goto L4d
            goto L4f
        L4d:
            long r1 = r0.f79687c
        L4f:
            int r15 = (r22 > r9 ? 1 : (r22 == r9 ? 0 : -1))
            if (r15 == 0) goto L58
            r20 = r9
            r9 = r22
            goto L5c
        L58:
            r20 = r9
            long r9 = r0.f79688d
        L5c:
            int r15 = (r3 > r20 ? 1 : (r3 == r20 ? 0 : -1))
            if (r15 == 0) goto L61
            goto L63
        L61:
            long r3 = r0.f79689e
        L63:
            int r15 = (r26 > r20 ? 1 : (r26 == r20 ? 0 : -1))
            if (r15 == 0) goto L6c
            r16 = r1
            r1 = r26
            goto L70
        L6c:
            r16 = r1
            long r1 = r0.f79690f
        L70:
            int r15 = (r28 > r20 ? 1 : (r28 == r20 ? 0 : -1))
            if (r15 == 0) goto L79
            r18 = r1
            r1 = r28
            goto L7d
        L79:
            r18 = r1
            long r1 = r0.f79691g
        L7d:
            int r15 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            if (r15 == 0) goto L82
            goto L84
        L82:
            long r5 = r0.f79692h
        L84:
            int r15 = (r32 > r20 ? 1 : (r32 == r20 ? 0 : -1))
            if (r15 == 0) goto L8d
            r29 = r1
            r1 = r32
            goto L91
        L8d:
            r29 = r1
            long r1 = r0.f79693i
        L91:
            int r15 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            if (r15 == 0) goto L96
            goto L98
        L96:
            long r7 = r0.f79694j
        L98:
            w0.r4 r0 = new w0.r4
            r21 = r16
            r27 = r18
            r16 = r0
            r33 = r1
            r25 = r3
            r31 = r5
            r35 = r7
            r23 = r9
            r17 = r11
            r19 = r13
            r16.<init>(r17, r19, r21, r23, r25, r27, r29, r31, r33, r35)
            return r0
    }

    public static void f(X0.e r18, O.D0 r19, long r20, long r22, long r24, float r26, float r27) {
            r0 = r20
            int r2 = java.lang.Float.floatToRawIntBits(r26)
            long r2 = (long) r2
            int r4 = java.lang.Float.floatToRawIntBits(r26)
            long r4 = (long) r4
            r6 = 32
            long r2 = r2 << r6
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r7
            long r10 = r2 | r4
            int r2 = java.lang.Float.floatToRawIntBits(r27)
            long r2 = (long) r2
            int r4 = java.lang.Float.floatToRawIntBits(r27)
            long r4 = (long) r4
            long r2 = r2 << r6
            long r4 = r4 & r7
            long r12 = r2 | r4
            O.D0 r2 = O.D0.Vertical
            r3 = r19
            if (r3 != r2) goto L53
            long r2 = r22 >> r6
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r3 = r22 & r7
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r4 = (long) r2
            int r2 = java.lang.Float.floatToRawIntBits(r3)
            long r2 = (long) r2
            long r4 = r4 << r6
            long r2 = r2 & r7
            long r2 = r2 | r4
            U0.d r9 = L0.a.e(r0, r2)
            r14 = r12
            r12 = r10
            r16 = r14
            U0.e r0 = Ei.N.a(r9, r10, r12, r14, r16)
            goto L7a
        L53:
            r14 = r12
            long r2 = r22 >> r6
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r3 = r22 & r7
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r4 = (long) r2
            int r2 = java.lang.Float.floatToRawIntBits(r3)
            long r2 = (long) r2
            long r4 = r4 << r6
            long r2 = r2 & r7
            long r2 = r2 | r4
            U0.d r9 = L0.a.e(r0, r2)
            r12 = r14
            r16 = r10
            U0.e r0 = Ei.N.a(r9, r10, r12, r14, r16)
        L7a:
            V0.k r2 = p446w0.C6537y4.f80002d
            V0.X.F(r2, r0)
            r5 = 0
            r6 = 0
            r7 = 60
            r1 = r18
            r3 = r24
            X0.e.g0(r1, r2, r3, r5, r6, r7)
            r2.t()
            return
    }

    public static p446w0.C6488r4 g(p446w0.C6464o0 r25) {
            r0 = r25
            w0.r4 r1 = r0.f79528i0
            if (r1 != 0) goto L7e
            w0.r4 r2 = new w0.r4
            y0.m r1 = p486y0.M.f84300i
            long r3 = p446w0.C6478q0.d(r0, r1)
            y0.m r1 = p486y0.M.f84293b
            long r5 = p446w0.C6478q0.d(r0, r1)
            y0.m r7 = p486y0.M.f84303m
            long r8 = p446w0.C6478q0.d(r0, r7)
            long r10 = p446w0.C6478q0.d(r0, r7)
            long r12 = p446w0.C6478q0.d(r0, r1)
            y0.m r1 = p486y0.M.f84296e
            long r14 = p446w0.C6478q0.d(r0, r1)
            float r1 = p486y0.M.f84297f
            long r14 = V0.C2558y.b(r14, r1)
            r7 = r2
            long r1 = r0.f79537p
            long r1 = F3.m.A(r14, r1)
            y0.m r14 = p486y0.M.f84294c
            r15 = r1
            long r1 = p446w0.C6478q0.d(r0, r14)
            r17 = r3
            float r3 = p486y0.M.f84295d
            long r1 = V0.C2558y.b(r1, r3)
            y0.m r4 = p486y0.M.f84298g
            r19 = r1
            long r1 = p446w0.C6478q0.d(r0, r4)
            r21 = r5
            float r5 = p486y0.M.f84299h
            long r1 = V0.C2558y.b(r1, r5)
            r23 = r1
            long r1 = p446w0.C6478q0.d(r0, r4)
            long r1 = V0.C2558y.b(r1, r5)
            long r4 = p446w0.C6478q0.d(r0, r14)
            long r3 = V0.C2558y.b(r4, r3)
            r5 = r1
            r2 = r7
            r7 = r8
            r9 = r10
            r11 = r12
            r13 = r15
            r15 = r19
            r19 = r5
            r5 = r21
            r21 = r3
            r3 = r17
            r17 = r23
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21)
            r0.f79528i0 = r2
            return r2
        L7e:
            return r1
    }

    public final void a(Q.k r18, O0.i r19, p446w0.C6488r4 r20, boolean r21, long r22, p506z0.InterfaceC6988n r24, int r25, int r26) {
            r17 = this;
            r2 = r18
            r8 = r25
            r0 = -290277409(0xffffffffeeb2b7df, float:-2.765531E28)
            r1 = r24
            z0.q r0 = r1.i(r0)
            r1 = r8 & 6
            r3 = 2
            r4 = 4
            if (r1 != 0) goto L1e
            boolean r1 = r0.O(r2)
            if (r1 == 0) goto L1b
            r1 = r4
            goto L1c
        L1b:
            r1 = r3
        L1c:
            r1 = r1 | r8
            goto L1f
        L1e:
            r1 = r8
        L1f:
            r5 = r26 & 2
            if (r5 == 0) goto L28
            r1 = r1 | 48
        L25:
            r6 = r19
            goto L3a
        L28:
            r6 = r8 & 48
            if (r6 != 0) goto L25
            r6 = r19
            boolean r7 = r0.O(r6)
            if (r7 == 0) goto L37
            r7 = 32
            goto L39
        L37:
            r7 = 16
        L39:
            r1 = r1 | r7
        L3a:
            r7 = r26 & 4
            if (r7 != 0) goto L49
            r7 = r20
            boolean r9 = r0.O(r7)
            if (r9 == 0) goto L4b
            r9 = 256(0x100, float:3.59E-43)
            goto L4d
        L49:
            r7 = r20
        L4b:
            r9 = 128(0x80, float:1.8E-43)
        L4d:
            r1 = r1 | r9
            r9 = r26 & 8
            if (r9 == 0) goto L57
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            r10 = r21
            goto L65
        L57:
            r10 = r21
            boolean r11 = r0.c(r10)
            if (r11 == 0) goto L62
            r11 = 2048(0x800, float:2.87E-42)
            goto L64
        L62:
            r11 = 1024(0x400, float:1.435E-42)
        L64:
            r1 = r1 | r11
        L65:
            r11 = r26 & 16
            if (r11 == 0) goto L6e
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
        L6b:
            r12 = r22
            goto L80
        L6e:
            r12 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L6b
            r12 = r22
            boolean r14 = r0.f(r12)
            if (r14 == 0) goto L7d
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L7f
        L7d:
            r14 = 8192(0x2000, float:1.148E-41)
        L7f:
            r1 = r1 | r14
        L80:
            r14 = 74899(0x12493, float:1.04956E-40)
            r14 = r14 & r1
            r15 = 74898(0x12492, float:1.04954E-40)
            r16 = 0
            if (r14 == r15) goto L8d
            r14 = 1
            goto L8f
        L8d:
            r14 = r16
        L8f:
            r15 = r1 & 1
            boolean r14 = r0.s(r15, r14)
            if (r14 == 0) goto L12e
            r0.z0()
            r14 = r8 & 1
            if (r14 == 0) goto Laf
            boolean r14 = r0.g0()
            if (r14 == 0) goto La5
            goto Laf
        La5:
            r0.I()
            r5 = r26 & 4
            if (r5 == 0) goto Lc7
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            goto Lc7
        Laf:
            if (r5 == 0) goto Lb4
            O0.i$a r5 = O0.i.a.f14365a
            r6 = r5
        Lb4:
            r5 = r26 & 4
            if (r5 == 0) goto Lbf
            w0.r4 r5 = d(r0)
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            r7 = r5
        Lbf:
            if (r9 == 0) goto Lc2
            r10 = 1
        Lc2:
            if (r11 == 0) goto Lc7
            long r11 = p446w0.D4.f78058c
            r12 = r11
        Lc7:
            r0.Z()
            java.lang.Object r5 = r0.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r9) goto Lda
            M0.q r5 = new M0.q
            r5.<init>()
            r0.t(r5)
        Lda:
            M0.q r5 = (M0.q) r5
            r1 = r1 & 14
            if (r1 != r4) goto Le2
            r15 = 1
            goto Le4
        Le2:
            r15 = r16
        Le4:
            java.lang.Object r1 = r0.A()
            if (r15 != 0) goto Lec
            if (r1 != r9) goto Lf5
        Lec:
            w0.y4$a r1 = new w0.y4$a
            r4 = 0
            r1.<init>(r2, r5, r4)
            r0.t(r1)
        Lf5:
            oi.p r1 = (p308oi.p) r1
            p506z0.V.g(r2, r1, r0)
            boolean r1 = r5.isEmpty()
            if (r1 != 0) goto L10c
            float r1 = O1.h.c(r12)
            float r4 = (float) r3
            float r1 = r1 / r4
            r4 = 0
            long r3 = O1.h.a(r1, r4, r3, r12)
            goto L10d
        L10c:
            r3 = r12
        L10d:
            O0.i r1 = S.C2062f1.o(r3, r6)
            O0.i r1 = K.C1558s0.a(r1, r2)
            if (r10 == 0) goto L11a
            long r3 = r7.f79685a
            goto L11c
        L11a:
            long r3 = r7.f79690f
        L11c:
            y0.J r5 = p486y0.M.f84302k
            V0.f0 r5 = p446w0.C6391d4.b(r5, r0)
            O0.i r1 = K.C1565w.b(r1, r3, r5)
            E1.M.c(r1, r0)
        L129:
            r3 = r6
            r4 = r7
            r5 = r10
            r6 = r12
            goto L132
        L12e:
            r0.I()
            goto L129
        L132:
            z0.S0 r10 = r0.a0()
            if (r10 == 0) goto L143
            w0.v4 r0 = new w0.v4
            r1 = r17
            r9 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)
            r10.f85921d = r0
        L143:
            return
    }

    public final void b(p446w0.M4 r18, O0.i r19, boolean r20, p446w0.C6488r4 r21, p308oi.p<? super X0.e, ? super U0.c, kotlin.Unit> r22, p308oi.q<? super X0.e, ? super U0.c, ? super V0.C2558y, kotlin.Unit> r23, float r24, float r25, p506z0.InterfaceC6988n r26, int r27, int r28) {
            r17 = this;
            r4 = r20
            r5 = r21
            r12 = r27
            r0 = 49984771(0x2fab503, float:3.6838094E-37)
            r1 = r26
            z0.q r9 = r1.i(r0)
            r0 = r12 & 6
            r1 = r18
            if (r0 != 0) goto L20
            boolean r0 = r9.C(r1)
            if (r0 == 0) goto L1d
            r0 = 4
            goto L1e
        L1d:
            r0 = 2
        L1e:
            r0 = r0 | r12
            goto L21
        L20:
            r0 = r12
        L21:
            r2 = r28 & 2
            if (r2 == 0) goto L2a
            r0 = r0 | 48
        L27:
            r3 = r19
            goto L3c
        L2a:
            r3 = r12 & 48
            if (r3 != 0) goto L27
            r3 = r19
            boolean r6 = r9.O(r3)
            if (r6 == 0) goto L39
            r6 = 32
            goto L3b
        L39:
            r6 = 16
        L3b:
            r0 = r0 | r6
        L3c:
            r6 = r12 & 384(0x180, float:5.38E-43)
            r7 = 256(0x100, float:3.59E-43)
            if (r6 != 0) goto L4d
            boolean r6 = r9.c(r4)
            if (r6 == 0) goto L4a
            r6 = r7
            goto L4c
        L4a:
            r6 = 128(0x80, float:1.8E-43)
        L4c:
            r0 = r0 | r6
        L4d:
            r6 = r12 & 3072(0xc00, float:4.305E-42)
            r8 = 2048(0x800, float:2.87E-42)
            if (r6 != 0) goto L5e
            boolean r6 = r9.O(r5)
            if (r6 == 0) goto L5b
            r6 = r8
            goto L5d
        L5b:
            r6 = 1024(0x400, float:1.435E-42)
        L5d:
            r0 = r0 | r6
        L5e:
            r6 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L77
            r6 = r28 & 16
            if (r6 != 0) goto L71
            r6 = r22
            boolean r10 = r9.C(r6)
            if (r10 == 0) goto L73
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L75
        L71:
            r6 = r22
        L73:
            r10 = 8192(0x2000, float:1.148E-41)
        L75:
            r0 = r0 | r10
            goto L79
        L77:
            r6 = r22
        L79:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 | r0
            r11 = r28 & 64
            if (r11 == 0) goto L86
            r10 = 1769472(0x1b0000, float:2.479558E-39)
            r10 = r10 | r0
        L83:
            r0 = r24
            goto L99
        L86:
            r0 = 1572864(0x180000, float:2.204052E-39)
            r0 = r0 & r12
            if (r0 != 0) goto L83
            r0 = r24
            boolean r13 = r9.d(r0)
            if (r13 == 0) goto L96
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L98
        L96:
            r13 = 524288(0x80000, float:7.34684E-40)
        L98:
            r10 = r10 | r13
        L99:
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r10 = r10 | r13
            r13 = 100663296(0x6000000, float:2.4074124E-35)
            r13 = r13 & r12
            if (r13 != 0) goto Lb0
            r13 = r17
            boolean r14 = r9.O(r13)
            if (r14 == 0) goto Lac
            r14 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lae
        Lac:
            r14 = 33554432(0x2000000, float:9.403955E-38)
        Lae:
            r10 = r10 | r14
            goto Lb2
        Lb0:
            r13 = r17
        Lb2:
            r14 = 38347923(0x2492493, float:1.4777644E-37)
            r14 = r14 & r10
            r15 = 38347922(0x2492492, float:1.4777643E-37)
            r16 = 0
            if (r14 == r15) goto Lbf
            r14 = 1
            goto Lc1
        Lbf:
            r14 = r16
        Lc1:
            r15 = r10 & 1
            boolean r14 = r9.s(r15, r14)
            if (r14 == 0) goto L179
            r9.z0()
            r14 = r12 & 1
            r15 = -57345(0xffffffffffff1fff, float:NaN)
            if (r14 == 0) goto Lea
            boolean r14 = r9.g0()
            if (r14 == 0) goto Lda
            goto Lea
        Lda:
            r9.I()
            r2 = r28 & 16
            if (r2 == 0) goto Le2
            r10 = r10 & r15
        Le2:
            r8 = r25
            r7 = r0
            r2 = r3
            r5 = r6
            r6 = r23
            goto L13e
        Lea:
            if (r2 == 0) goto Lef
            O0.i$a r2 = O0.i.a.f14365a
            goto Lf0
        Lef:
            r2 = r3
        Lf0:
            r3 = r28 & 16
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 == 0) goto L127
            r3 = r10 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 ^ 3072(0xc00, float:4.305E-42)
            if (r3 <= r8) goto L102
            boolean r3 = r9.O(r5)
            if (r3 != 0) goto L106
        L102:
            r3 = r10 & 3072(0xc00, float:4.305E-42)
            if (r3 != r8) goto L108
        L106:
            r3 = 1
            goto L10a
        L108:
            r3 = r16
        L10a:
            r6 = r10 & 896(0x380, float:1.256E-42)
            if (r6 != r7) goto L110
            r16 = 1
        L110:
            r3 = r3 | r16
            java.lang.Object r6 = r9.A()
            if (r3 != 0) goto L11a
            if (r6 != r14) goto L122
        L11a:
            w0.t4 r6 = new w0.t4
            r6.<init>(r5, r4)
            r9.t(r6)
        L122:
            r3 = r6
            oi.p r3 = (p308oi.p) r3
            r10 = r10 & r15
            r6 = r3
        L127:
            java.lang.Object r3 = r9.A()
            if (r3 != r14) goto L132
            w0.y4$b r3 = p446w0.C6537y4.b.f80007a
            r9.t(r3)
        L132:
            oi.q r3 = (p308oi.q) r3
            if (r11 == 0) goto L138
            float r0 = p446w0.D4.f78059d
        L138:
            float r7 = p446w0.D4.f78060e
            r5 = r6
            r8 = r7
            r7 = r0
            r6 = r3
        L13e:
            r9.Z()
            r0 = r10 & 14
            r3 = 805306416(0x30000030, float:4.6566395E-10)
            r0 = r0 | r3
            int r3 = r10 << 3
            r11 = r3 & 896(0x380, float:1.256E-42)
            r0 = r0 | r11
            r11 = r3 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r3
            r0 = r0 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r3
            r0 = r0 | r11
            r11 = 3670016(0x380000, float:5.142788E-39)
            r11 = r11 & r3
            r0 = r0 | r11
            r11 = 29360128(0x1c00000, float:7.052966E-38)
            r11 = r11 & r3
            r0 = r0 | r11
            r11 = 234881024(0xe000000, float:1.5777218E-30)
            r3 = r3 & r11
            r0 = r0 | r3
            int r3 = r10 >> 21
            r3 = r3 & 112(0x70, float:1.57E-43)
            r11 = r3 | 6
            r10 = r0
            r3 = r4
            r0 = r13
            r4 = r21
            r0.c(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r3 = r2
            r0 = r9
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = r5
            goto L182
        L179:
            r9.I()
            r7 = r23
            r8 = r0
            r0 = r9
            r9 = r25
        L182:
            z0.S0 r13 = r0.a0()
            if (r13 == 0) goto L19a
            w0.u4 r0 = new w0.u4
            r1 = r17
            r2 = r18
            r4 = r20
            r5 = r21
            r11 = r28
            r10 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r13.f85921d = r0
        L19a:
            return
    }

    public final void c(p446w0.M4 r26, O0.i r27, boolean r28, p446w0.C6488r4 r29, p308oi.p r30, p308oi.q r31, float r32, float r33, p506z0.InterfaceC6988n r34, int r35, int r36) {
            r25 = this;
            r1 = r26
            r14 = r27
            r15 = r28
            r0 = r29
            r2 = r35
            r3 = 133396521(0x7f37829, float:3.66332E-34)
            r4 = r34
            z0.q r3 = r4.i(r3)
            r4 = r2 & 6
            r5 = 2
            if (r4 != 0) goto L23
            boolean r4 = r3.C(r1)
            if (r4 == 0) goto L20
            r4 = 4
            goto L21
        L20:
            r4 = r5
        L21:
            r4 = r4 | r2
            goto L24
        L23:
            r4 = r2
        L24:
            r7 = r2 & 48
            if (r7 != 0) goto L36
            r7 = 2143289344(0x7fc00000, float:NaN)
            boolean r7 = r3.d(r7)
            if (r7 == 0) goto L33
            r7 = 32
            goto L35
        L33:
            r7 = 16
        L35:
            r4 = r4 | r7
        L36:
            r7 = r2 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L46
            boolean r7 = r3.O(r14)
            if (r7 == 0) goto L43
            r7 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r7 = 128(0x80, float:1.8E-43)
        L45:
            r4 = r4 | r7
        L46:
            r7 = r2 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L56
            boolean r7 = r3.c(r15)
            if (r7 == 0) goto L53
            r7 = 2048(0x800, float:2.87E-42)
            goto L55
        L53:
            r7 = 1024(0x400, float:1.435E-42)
        L55:
            r4 = r4 | r7
        L56:
            r7 = r2 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L66
            boolean r7 = r3.O(r0)
            if (r7 == 0) goto L63
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L65
        L63:
            r7 = 8192(0x2000, float:1.148E-41)
        L65:
            r4 = r4 | r7
        L66:
            r7 = 196608(0x30000, float:2.75506E-40)
            r7 = r7 & r2
            r12 = r30
            if (r7 != 0) goto L79
            boolean r7 = r3.C(r12)
            if (r7 == 0) goto L76
            r7 = 131072(0x20000, float:1.83671E-40)
            goto L78
        L76:
            r7 = 65536(0x10000, float:9.1835E-41)
        L78:
            r4 = r4 | r7
        L79:
            r7 = 1572864(0x180000, float:2.204052E-39)
            r7 = r7 & r2
            if (r7 != 0) goto L8d
            r7 = r31
            boolean r11 = r3.C(r7)
            if (r11 == 0) goto L89
            r11 = 1048576(0x100000, float:1.469368E-39)
            goto L8b
        L89:
            r11 = 524288(0x80000, float:7.34684E-40)
        L8b:
            r4 = r4 | r11
            goto L8f
        L8d:
            r7 = r31
        L8f:
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = r11 & r2
            if (r11 != 0) goto La4
            r11 = r32
            boolean r16 = r3.d(r11)
            if (r16 == 0) goto L9f
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto La1
        L9f:
            r16 = 4194304(0x400000, float:5.877472E-39)
        La1:
            r4 = r4 | r16
            goto La6
        La4:
            r11 = r32
        La6:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r16 = r2 & r16
            r10 = r33
            if (r16 != 0) goto Lbb
            boolean r17 = r3.d(r10)
            if (r17 == 0) goto Lb7
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb9
        Lb7:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        Lb9:
            r4 = r4 | r17
        Lbb:
            r17 = 805306368(0x30000000, float:4.656613E-10)
            r17 = r2 & r17
            r9 = 0
            if (r17 != 0) goto Lcf
            boolean r17 = r3.c(r9)
            if (r17 == 0) goto Lcb
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lcd
        Lcb:
            r17 = 268435456(0x10000000, float:2.524355E-29)
        Lcd:
            r4 = r4 | r17
        Lcf:
            r17 = r36 & 6
            if (r17 != 0) goto Le1
            boolean r17 = r3.c(r9)
            if (r17 == 0) goto Ldc
            r17 = 4
            goto Lde
        Ldc:
            r17 = r5
        Lde:
            r17 = r36 | r17
            goto Le3
        Le1:
            r17 = r36
        Le3:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r6 = r4 & r18
            r13 = 306783378(0x12492492, float:6.3469493E-28)
            r8 = 1
            if (r6 != r13) goto Lf5
            r6 = r17 & 3
            if (r6 == r5) goto Lf3
            goto Lf5
        Lf3:
            r5 = r9
            goto Lf6
        Lf5:
            r5 = r8
        Lf6:
            r6 = r4 & 1
            boolean r5 = r3.s(r6, r5)
            if (r5 == 0) goto L209
            long r5 = r0.a(r15, r9)
            long r9 = r0.a(r15, r8)
            if (r15 == 0) goto L10d
            r20 = r9
            long r8 = r0.f79689e
            goto L111
        L10d:
            r20 = r9
            long r8 = r0.f79694j
        L111:
            if (r15 == 0) goto L116
            long r13 = r0.f79687c
            goto L118
        L116:
            long r13 = r0.f79692h
        L118:
            O.D0 r10 = r1.f78395m
            O.D0 r0 = O.D0.Vertical
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r10 != r0) goto L12d
            float r0 = p446w0.D4.f78056a
            r10 = r27
            O0.i r0 = S.C2062f1.s(r10, r0)
            O0.i r0 = S.C2062f1.c(r0, r2)
            goto L139
        L12d:
            r10 = r27
            O0.i r0 = S.C2062f1.e(r10, r2)
            float r2 = p446w0.D4.f78056a
            O0.i r0 = S.C2062f1.f(r0, r2)
        L139:
            O0.i$a r2 = O0.i.a.f14365a
            r22 = r4
            r4 = r22 & 112(0x70, float:1.57E-43)
            r7 = 32
            if (r4 != r7) goto L145
            r7 = 1
            goto L146
        L145:
            r7 = 0
        L146:
            boolean r23 = r3.C(r1)
            r7 = r7 | r23
            r23 = r7
            java.lang.Object r7 = r3.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r23 != 0) goto L158
            if (r7 != r10) goto L161
        L158:
            U.C r7 = new U.C
            r11 = 1
            r7.<init>(r1, r11)
            r3.t(r7)
        L161:
            oi.q r7 = (p308oi.q) r7
            O0.i r2 = p252m1.O.a(r2, r7)
            O0.i r0 = r0.d1(r2)
            r7 = 32
            if (r4 != r7) goto L171
            r2 = 1
            goto L172
        L171:
            r2 = 0
        L172:
            boolean r4 = r3.C(r1)
            r2 = r2 | r4
            boolean r4 = r3.f(r5)
            r2 = r2 | r4
            r4 = r0
            r0 = r20
            boolean r7 = r3.f(r0)
            r2 = r2 | r7
            boolean r7 = r3.f(r8)
            r2 = r2 | r7
            boolean r7 = r3.f(r13)
            r2 = r2 | r7
            r7 = 29360128(0x1c00000, float:7.052966E-38)
            r7 = r22 & r7
            r11 = 8388608(0x800000, float:1.1754944E-38)
            if (r7 != r11) goto L198
            r7 = 1
            goto L199
        L198:
            r7 = 0
        L199:
            r2 = r2 | r7
            r7 = 234881024(0xe000000, float:1.5777218E-30)
            r7 = r22 & r7
            r11 = 67108864(0x4000000, float:1.5046328E-36)
            if (r7 != r11) goto L1a4
            r7 = 1
            goto L1a5
        L1a4:
            r7 = 0
        L1a5:
            r2 = r2 | r7
            r7 = 458752(0x70000, float:6.42848E-40)
            r7 = r22 & r7
            r11 = 131072(0x20000, float:1.83671E-40)
            if (r7 != r11) goto L1b0
            r7 = 1
            goto L1b1
        L1b0:
            r7 = 0
        L1b1:
            r2 = r2 | r7
            r7 = 3670016(0x380000, float:5.142788E-39)
            r7 = r22 & r7
            r11 = 1048576(0x100000, float:1.469368E-39)
            if (r7 != r11) goto L1bc
            r7 = 1
            goto L1bd
        L1bc:
            r7 = 0
        L1bd:
            r2 = r2 | r7
            r7 = 1879048192(0x70000000, float:1.5845633E29)
            r7 = r22 & r7
            r11 = 536870912(0x20000000, float:1.0842022E-19)
            if (r7 != r11) goto L1c8
            r7 = 1
            goto L1c9
        L1c8:
            r7 = 0
        L1c9:
            r2 = r2 | r7
            r7 = r17 & 14
            r11 = 4
            if (r7 != r11) goto L1d2
            r19 = 1
            goto L1d4
        L1d2:
            r19 = 0
        L1d4:
            r2 = r2 | r19
            java.lang.Object r7 = r3.A()
            if (r2 != 0) goto L1de
            if (r7 != r10) goto L1e1
        L1de:
            r20 = r0
            goto L1e6
        L1e1:
            r14 = r3
            r24 = r4
            r15 = 0
            goto L201
        L1e6:
            w0.w4 r0 = new w0.w4
            r10 = r13
            r14 = r3
            r2 = r5
            r6 = r8
            r8 = r10
            r1 = r26
            r13 = r31
            r10 = r32
            r11 = r33
            r24 = r4
            r4 = r20
            r15 = 0
            r0.<init>(r1, r2, r4, r6, r8, r10, r11, r12, r13)
            r14.t(r0)
            r7 = r0
        L201:
            oi.l r7 = (p308oi.l) r7
            r4 = r24
            H1.n.c(r4, r7, r14, r15)
            goto L20d
        L209:
            r14 = r3
            r14.I()
        L20d:
            z0.S0 r12 = r14.a0()
            if (r12 == 0) goto L230
            w0.x4 r0 = new w0.x4
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r29
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r35
            r11 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L230:
            return
    }
}
