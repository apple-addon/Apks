package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<H.U, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<java.lang.String> f21311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f21312b;

        public a(p308oi.a<java.lang.String> r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f21311a = r1
                r0.f21312b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(H.U r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r8 = this;
                H.U r9 = (H.U) r9
                r5 = r10
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r11 = (java.lang.Number) r11
                r11.intValue()
                java.lang.String r10 = "$this$AnimatedVisibility"
                kotlin.jvm.internal.l.g(r9, r10)
                oi.a<java.lang.String> r9 = r8.f21311a
                java.lang.Object r0 = r9.invoke()
                r9 = 0
                r10 = 6
                r11 = 2000(0x7d0, float:2.803E-42)
                r1 = 0
                I.R0 r2 = I.C1251m.f(r11, r9, r1, r10)
                Ta.i0 r9 = new Ta.i0
                boolean r8 = r8.f21312b
                r9.<init>(r8)
                r8 = -1937204623(0xffffffff8c889a71, float:-2.104707E-31)
                r10 = 1
                H0.h r4 = H0.i.c(r8, r10, r9, r5)
                r6 = 24960(0x6180, float:3.4976E-41)
                r7 = 10
                r3 = 0
                H.C1174l0.b(r0, r1, r2, r3, r4, r5, r6, r7)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<Ta.EnumC2380e, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.Pair<O1.f, O1.f> f21313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ta.C2392q f21314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Ta.C2388m f21315c;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f21316a = null;

            static {
                    Ta.e[] r0 = Ta.EnumC2380e.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Ta.e r1 = Ta.EnumC2380e.IDLE     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Ta.e r1 = Ta.EnumC2380e.PRE_INPUT_INPUT     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Ta.e r1 = Ta.EnumC2380e.GENERATION     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    Ta.e r1 = Ta.EnumC2380e.TRACK     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    Ta.j0.b.a.f21316a = r0
                    return
            }
        }

        public b(kotlin.Pair<O1.f, O1.f> r1, Ta.C2392q r2, Ta.C2388m r3) {
                r0 = this;
                r0.<init>()
                r0.f21313a = r1
                r0.f21314b = r2
                r0.f21315c = r3
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(Ta.EnumC2380e r5, p506z0.InterfaceC6988n r6, java.lang.Integer r7) {
                r4 = this;
                Ta.e r5 = (Ta.EnumC2380e) r5
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r5, r0)
                r0 = r7 & 6
                r1 = 2
                r2 = 4
                if (r0 != 0) goto L1f
                boolean r0 = r6.O(r5)
                if (r0 == 0) goto L1d
                r0 = r2
                goto L1e
            L1d:
                r0 = r1
            L1e:
                r7 = r7 | r0
            L1f:
                r7 = r7 & 19
                r0 = 18
                if (r7 != r0) goto L30
                boolean r7 = r6.j()
                if (r7 != 0) goto L2c
                goto L30
            L2c:
                r6.I()
                goto L7b
            L30:
                int[] r7 = Ta.j0.b.a.f21316a
                int r5 = r5.ordinal()
                r5 = r7[r5]
                kotlin.Pair<O1.f, O1.f> r7 = r4.f21313a
                r0 = 1
                r3 = 0
                if (r5 == r0) goto L6d
                if (r5 == r1) goto L5e
                r0 = 3
                if (r5 == r0) goto L5e
                if (r5 != r2) goto L4f
                r4 = 1439178000(0x55c81d10, float:2.7503394E13)
                r6.P(r4)
                r6.J()
                goto L7b
            L4f:
                r4 = 1431881099(0x5558c58b, float:1.4896435E13)
                r6.P(r4)
                r6.J()
                ai.n r4 = new ai.n
                r4.<init>()
                throw r4
            L5e:
                r5 = 1438956505(0x55c4bbd9, float:2.7038885E13)
                r6.P(r5)
                Ta.m r4 = r4.f21315c
                Ua.B.c(r7, r4, r6, r3)
                r6.J()
                goto L7b
            L6d:
                r5 = 1438685317(0x55c09885, float:2.6470162E13)
                r6.P(r5)
                Ta.q r4 = r4.f21314b
                Ua.B.d(r7, r4, r6, r3)
                r6.J()
            L7b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.PlaylistMetalShaderKt$PlaylistMetalShader$1$1", f = "PlaylistMetalShader.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f21317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f21318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f21319c;

        public c(p506z0.InterfaceC7000t0 r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f21317a = r1
                r0.f21318b = r2
                r0.f21319c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Ta.j0$c r3 = new Ta.j0$c
                z0.t0 r0 = r2.f21318b
                z0.t0 r1 = r2.f21317a
                z0.t0<java.lang.String> r2 = r2.f21319c
                r3.<init>(r1, r0, r2, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ta.j0$c r0 = (Ta.j0.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                z0.t0 r2 = r1.f21317a
                java.lang.Object r2 = r2.getValue()
                com.apple.android.music.collection.mediaapi.viewmodel.j r2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r2
                com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED
                if (r2 == r0) goto L1e
                z0.t0 r2 = r1.f21318b
                java.lang.Object r2 = r2.getValue()
                java.lang.String r2 = (java.lang.String) r2
                z0.t0<java.lang.String> r1 = r1.f21319c
                r1.setValue(r2)
            L1e:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.q<Ta.EnumC2380e, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ta.C2392q f21320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ta.C2388m f21321b;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f21322a = null;

            static {
                    Ta.e[] r0 = Ta.EnumC2380e.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Ta.e r1 = Ta.EnumC2380e.TRACK     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Ta.j0.d.a.f21322a = r0
                    return
            }
        }

        public d(Ta.C2392q r1, Ta.C2388m r2) {
                r0 = this;
                r0.<init>()
                r0.f21320a = r1
                r0.f21321b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(Ta.EnumC2380e r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                Ta.e r7 = (Ta.EnumC2380e) r7
                r3 = r8
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                java.lang.String r9 = "backgroundType"
                kotlin.jvm.internal.l.g(r7, r9)
                r9 = r8 & 6
                if (r9 != 0) goto L1e
                boolean r9 = r3.O(r7)
                if (r9 == 0) goto L1c
                r9 = 4
                goto L1d
            L1c:
                r9 = 2
            L1d:
                r8 = r8 | r9
            L1e:
                r8 = r8 & 19
                r9 = 18
                if (r8 != r9) goto L2f
                boolean r8 = r3.j()
                if (r8 != 0) goto L2b
                goto L2f
            L2b:
                r3.I()
                goto L6d
            L2f:
                int[] r8 = Ta.j0.d.a.f21322a
                int r7 = r7.ordinal()
                r7 = r8[r7]
                r8 = 1
                if (r7 != r8) goto L5c
                r6 = -1795890466(0xffffffff94f4e2de, float:-2.4727187E-26)
                r3.P(r6)
                z0.T r6 = Ua.X.f22387a
                java.lang.Object r7 = r3.y(r6)
                Ua.c r7 = (Ua.C2452c) r7
                oi.a<V0.y> r0 = r7.f22420b
                java.lang.Object r6 = r3.y(r6)
                Ua.c r6 = (Ua.C2452c) r6
                oi.a<android.graphics.Bitmap> r1 = r6.f22421c
                r2 = 0
                r4 = 0
                r5 = 4
                Ua.X.c(r0, r1, r2, r3, r4, r5)
                r3.J()
                goto L6d
            L5c:
                r7 = -1795617790(0xffffffff94f90c02, float:-2.5147311E-26)
                r3.P(r7)
                r7 = 0
                Ta.q r8 = r6.f21320a
                Ta.m r6 = r6.f21321b
                Ta.j0.f(r8, r6, r3, r7)
                r3.J()
            L6d:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.q<H.U, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Ta.EnumC2380e> f21323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<java.lang.Boolean> f21324b;

        public e(p308oi.a<? extends Ta.EnumC2380e> r1, p308oi.a<java.lang.Boolean> r2) {
                r0 = this;
                r0.<init>()
                r0.f21323a = r1
                r0.f21324b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(H.U r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                H.U r1 = (H.U) r1
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                r3.intValue()
                java.lang.String r3 = "$this$AnimatedVisibility"
                kotlin.jvm.internal.l.g(r1, r3)
                oi.a<java.lang.Boolean> r1 = r0.f21324b
                r3 = 0
                oi.a<Ta.e> r0 = r0.f21323a
                Ta.j0.d(r0, r1, r2, r3)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(float r10, p308oi.a<java.lang.String> r11, p308oi.a<? extends com.apple.android.music.collection.mediaapi.viewmodel.j> r12, boolean r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = 804437851(0x2ff2bf5b, float:4.415551E-10)
            z0.q r7 = r14.i(r0)
            boolean r14 = r7.d(r10)
            if (r14 == 0) goto Lf
            r14 = 4
            goto L10
        Lf:
            r14 = 2
        L10:
            r14 = r14 | r15
            boolean r0 = r7.C(r11)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r14 = r14 | r0
            boolean r0 = r7.C(r12)
            if (r0 == 0) goto L26
            r0 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r0 = 128(0x80, float:1.8E-43)
        L28:
            r14 = r14 | r0
            boolean r0 = r7.c(r13)
            if (r0 == 0) goto L32
            r0 = 2048(0x800, float:2.87E-42)
            goto L34
        L32:
            r0 = 1024(0x400, float:1.435E-42)
        L34:
            r14 = r14 | r0
            r14 = r14 & 1171(0x493, float:1.641E-42)
            r0 = 1170(0x492, float:1.64E-42)
            if (r14 != r0) goto L46
            boolean r14 = r7.j()
            if (r14 != 0) goto L42
            goto L46
        L42:
            r7.I()
            goto L88
        L46:
            O0.i$a r14 = O0.i.a.f14365a
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r14 = S.C2062f1.e(r14, r0)
            float r0 = com.apple.android.music.ui.modal.L.f50721j
            float r1 = r10 + r0
            O0.i r2 = S.O0.g(r14, r0, r1)
            java.lang.Object r14 = r12.invoke()
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING
            r1 = 1
            if (r14 != r0) goto L6d
            java.lang.Object r14 = r11.invoke()
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            int r14 = r14.length()
            if (r14 <= 0) goto L6d
            r14 = r1
            goto L6e
        L6d:
            r14 = 0
        L6e:
            H.N0 r3 = Ta.C2384i.f21306a
            H.P0 r4 = Ta.C2384i.f21307b
            Ta.j0$a r0 = new Ta.j0$a
            r0.<init>(r11, r13)
            r5 = -59775949(0xfffffffffc6fe433, float:-4.9823495E36)
            H0.h r6 = H0.i.c(r5, r1, r0, r7)
            r9 = 16
            r5 = 0
            r8 = 200064(0x30d80, float:2.8035E-40)
            r1 = r14
            H.S.d(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L88:
            z0.S0 r14 = r7.a0()
            if (r14 == 0) goto L9a
            Ta.g0 r0 = new Ta.g0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r14.f85921d = r0
        L9a:
            return
    }

    @android.annotation.SuppressLint({"ConfigurationScreenWidthHeight"})
    public static final void b(Ta.C2392q r11, Ta.C2388m r12, p506z0.InterfaceC6988n r13, int r14) {
            java.lang.String r0 = "idleParams"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "generationParams"
            kotlin.jvm.internal.l.g(r12, r0)
            r0 = 1271022381(0x4bc2432d, float:2.5462362E7)
            z0.q r4 = r13.i(r0)
            boolean r13 = r4.O(r11)
            r0 = 2
            if (r13 == 0) goto L1a
            r13 = 4
            goto L1b
        L1a:
            r13 = r0
        L1b:
            r13 = r13 | r14
            boolean r1 = r4.O(r12)
            if (r1 == 0) goto L25
            r1 = 32
            goto L27
        L25:
            r1 = 16
        L27:
            r13 = r13 | r1
            r13 = r13 & 19
            r1 = 18
            if (r13 != r1) goto L3a
            boolean r13 = r4.j()
            if (r13 != 0) goto L35
            goto L3a
        L35:
            r4.I()
            goto Lde
        L3a:
            z0.T r13 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r13 = r4.y(r13)
            android.content.res.Configuration r13 = (android.content.res.Configuration) r13
            int r1 = r13.screenWidthDp
            float r1 = (float) r1
            int r13 = r13.screenHeightDp
            float r13 = (float) r13
            I.C r7 = I.D.f6597d
            r8 = 250(0xfa, float:3.5E-43)
            r9 = 0
            I.R0 r2 = I.C1251m.f(r8, r9, r7, r0)
            r6 = 8
            java.lang.String r3 = "screenWidth"
            r5 = 384(0x180, float:5.38E-43)
            z0.D1 r10 = I.C1239g.a(r1, r2, r3, r4, r5, r6)
            I.R0 r2 = I.C1251m.f(r8, r9, r7, r0)
            r6 = 8
            java.lang.String r3 = "screenHeight"
            r5 = 384(0x180, float:5.38E-43)
            r1 = r13
            z0.D1 r13 = I.C1239g.a(r1, r2, r3, r4, r5, r6)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Object r2 = r10.getValue()
            O1.f r2 = (O1.f) r2
            float r2 = r2.f14397a
            O1.f r3 = new O1.f
            r3.<init>(r2)
            java.lang.Object r13 = r13.getValue()
            O1.f r13 = (O1.f) r13
            float r13 = r13.f14397a
            O1.f r2 = new O1.f
            r2.<init>(r13)
            r1.<init>(r3, r2)
            Ta.s r13 = Ta.C2393s.f21386a
            r13.getClass()
            Qj.l0 r13 = Ta.C2393s.f21393h
            z0.t0 r13 = C4.f.c(r13, r4)
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 554084043(0x2106a6cb, float:4.5621715E-19)
            r4.P(r3)
            java.lang.Object r3 = r4.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r5) goto Lad
            I.g1 r3 = new I.g1
            r5 = 4
            r3.<init>(r5)
            r4.t(r3)
        Lad:
            oi.l r3 = (p308oi.l) r3
            r4.Y(r9)
            O0.i r2 = S0.l.b(r2, r3)
            java.lang.Object r13 = r13.getValue()
            Ta.a r13 = (Ta.C2376a) r13
            java.lang.Enum r13 = r13.f21256a
            Ta.e r13 = (Ta.EnumC2380e) r13
            r3 = 500(0x1f4, float:7.0E-43)
            I.R0 r3 = I.C1251m.f(r3, r9, r7, r0)
            Ta.j0$b r0 = new Ta.j0$b
            r0.<init>(r1, r11, r12)
            r1 = -43077800(0xfffffffffd6eaf58, float:-1.9829169E37)
            r5 = 1
            H0.h r5 = H0.i.c(r1, r5, r0, r4)
            r8 = 8
            r6 = r4
            r4 = 0
            r7 = 24576(0x6000, float:3.4438E-41)
            r1 = r13
            H.C1174l0.b(r1, r2, r3, r4, r5, r6, r7, r8)
            r4 = r6
        Lde:
            z0.S0 r13 = r4.a0()
            if (r13 == 0) goto Leb
            Ta.c0 r0 = new Ta.c0
            r0.<init>(r11, r12, r14)
            r13.f85921d = r0
        Leb:
            return
    }

    @android.annotation.SuppressLint({"ConfigurationScreenWidthHeight"})
    public static final void c(p308oi.a<java.lang.Integer> r5, Ta.C2389n r6, Ta.r r7, p506z0.InterfaceC6988n r8, int r9) {
            java.lang.String r0 = "typingSpeed"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "generationParams"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "inputParams"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 1273014261(0x4be0a7f5, float:2.9446122E7)
            z0.q r8 = r8.i(r0)
            r0 = r9 & 48
            if (r0 != 0) goto L27
            boolean r0 = r8.O(r6)
            if (r0 == 0) goto L23
            r0 = 32
            goto L25
        L23:
            r0 = 16
        L25:
            r0 = r0 | r9
            goto L28
        L27:
            r0 = r9
        L28:
            r1 = r9 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L38
            boolean r1 = r8.O(r7)
            if (r1 == 0) goto L35
            r1 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r1 = 128(0x80, float:1.8E-43)
        L37:
            r0 = r0 | r1
        L38:
            r1 = r0 & 145(0x91, float:2.03E-43)
            r2 = 144(0x90, float:2.02E-43)
            if (r1 != r2) goto L49
            boolean r1 = r8.j()
            if (r1 != 0) goto L45
            goto L49
        L45:
            r8.I()
            goto L78
        L49:
            z0.T r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r2 = r8.y(r1)
            android.content.res.Configuration r2 = (android.content.res.Configuration) r2
            int r2 = r2.screenHeightDp
            java.lang.Object r1 = r8.y(r1)
            android.content.res.Configuration r1 = (android.content.res.Configuration) r1
            int r1 = r1.screenWidthDp
            kotlin.Pair r3 = new kotlin.Pair
            float r1 = (float) r1
            O1.f r4 = new O1.f
            r4.<init>(r1)
            float r1 = (float) r2
            O1.f r2 = new O1.f
            r2.<init>(r1)
            r3.<init>(r4, r2)
            int r1 = r0 >> 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            Va.u.d(r3, r7, r8, r1)
            r0 = r0 & 112(0x70, float:1.57E-43)
            Va.k.e(r3, r6, r8, r0)
        L78:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L85
            Ta.f0 r0 = new Ta.f0
            r0.<init>(r5, r6, r7, r9)
            r8.f85921d = r0
        L85:
            return
    }

    public static final void d(p308oi.a<? extends Ta.EnumC2380e> r18, p308oi.a<java.lang.Boolean> r19, p506z0.InterfaceC6988n r20, int r21) {
            r0 = r18
            r1 = r19
            r2 = r21
            r3 = -1864960489(0xffffffff90d6f617, float:-8.478728E-29)
            r4 = r20
            z0.q r7 = r4.i(r3)
            boolean r3 = r7.C(r0)
            r10 = 4
            r11 = 2
            if (r3 == 0) goto L19
            r3 = r10
            goto L1a
        L19:
            r3 = r11
        L1a:
            r3 = r3 | r2
            boolean r4 = r7.C(r1)
            if (r4 == 0) goto L24
            r4 = 32
            goto L26
        L24:
            r4 = 16
        L26:
            r3 = r3 | r4
            r3 = r3 & 19
            r4 = 18
            if (r3 != r4) goto L39
            boolean r3 = r7.j()
            if (r3 != 0) goto L34
            goto L39
        L34:
            r7.I()
            goto L1c7
        L39:
            java.lang.Object r3 = r0.invoke()
            Ta.e r3 = (Ta.EnumC2380e) r3
            java.lang.Object r4 = r1.invoke()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.lang.String r12 = "state"
            kotlin.jvm.internal.l.g(r3, r12)
            int[] r13 = Ta.S.f21235a
            int r3 = r3.ordinal()
            r3 = r13[r3]
            r15 = 3
            r16 = 1065353216(0x3f800000, float:1.0)
            r5 = 1
            if (r3 == r5) goto L64
            if (r3 == r11) goto L6f
            if (r3 == r15) goto L67
            if (r3 != r10) goto L69
            if (r4 == 0) goto L67
        L64:
            r4 = r16
            goto L73
        L67:
            r4 = 0
            goto L73
        L69:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L6f:
            r3 = 1061997773(0x3f4ccccd, float:0.8)
            r4 = r3
        L73:
            I.C r3 = I.D.f6597d
            r6 = 500(0x1f4, float:7.0E-43)
            r8 = 0
            I.R0 r3 = I.C1251m.f(r6, r8, r3, r11)
            r9 = 20
            java.lang.String r6 = "gradientAlpha"
            r17 = r8
            r8 = 3072(0xc00, float:4.305E-42)
            r20 = r5
            r5 = r3
            r3 = r20
            r14 = r17
            r20 = 0
            z0.D1 r4 = I.C1239g.b(r4, r5, r6, r7, r8, r9)
            java.lang.Object r5 = r0.invoke()
            Ta.e r5 = (Ta.EnumC2380e) r5
            kotlin.jvm.internal.l.g(r5, r12)
            int r5 = r5.ordinal()
            r5 = r13[r5]
            r6 = 1050253722(0x3e99999a, float:0.3)
            r8 = 1060320051(0x3f333333, float:0.7)
            if (r5 == r3) goto Lde
            if (r5 == r11) goto Ld0
            if (r5 == r15) goto Lc2
            if (r5 != r10) goto Lbc
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Float r6 = java.lang.Float.valueOf(r20)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r5.<init>(r6, r8)
            goto Leb
        Lbc:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Lc2:
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r5.<init>(r6, r8)
            goto Leb
        Ld0:
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Float r8 = java.lang.Float.valueOf(r20)
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            r5.<init>(r8, r6)
            goto Leb
        Lde:
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r5.<init>(r6, r8)
        Leb:
            java.lang.Object r6 = r5.component1()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            java.lang.Object r5 = r5.component2()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            java.lang.Object r8 = r4.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            java.lang.Object r9 = r0.invoke()
            Ta.e r9 = (Ta.EnumC2380e) r9
            r10 = 100042274(0x5f68622, float:2.3183001E-35)
            r7.P(r10)
            boolean r8 = r7.d(r8)
            boolean r9 = r7.O(r9)
            r8 = r8 | r9
            java.lang.Object r9 = r7.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != 0) goto L128
            if (r9 != r10) goto L1a2
        L128:
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            ui.f r8 = new ui.f
            r9 = 12
            r8.<init>(r14, r9, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r11 = 10
            int r11 = p042bi.p.A(r8, r11)
            r3.<init>(r11)
            java.util.Iterator r8 = r8.iterator()
        L148:
            r11 = r8
            ui.e r11 = (p425ui.e) r11
            boolean r11 = r11.f76981c
            if (r11 == 0) goto L188
            r11 = r8
            bi.D r11 = (p042bi.D) r11
            int r11 = r11.a()
            float r12 = r5 - r6
            float r11 = (float) r11
            float r12 = r12 * r11
            float r13 = (float) r9
            float r12 = r12 / r13
            float r12 = r12 + r6
            float r11 = r11 / r13
            float r11 = r16 - r11
            float r13 = r11 * r11
            r15 = 1073741824(0x40000000, float:2.0)
            float r11 = r11 * r15
            r15 = 1077936128(0x40400000, float:3.0)
            float r15 = r15 - r11
            float r15 = r15 * r13
            float r15 = r15 * r4
            java.lang.Float r11 = java.lang.Float.valueOf(r12)
            long r12 = V0.C2558y.f23304b
            int r17 = (r15 > r20 ? 1 : (r15 == r20 ? 0 : -1))
            if (r17 >= 0) goto L176
            r15 = r20
        L176:
            long r12 = V0.C2558y.b(r12, r15)
            V0.y r15 = new V0.y
            r15.<init>(r12)
            kotlin.Pair r12 = new kotlin.Pair
            r12.<init>(r11, r15)
            r3.add(r12)
            goto L148
        L188:
            kotlin.Pair[] r4 = new kotlin.Pair[r14]
            java.lang.Object[] r3 = r3.toArray(r4)
            kotlin.Pair[] r3 = (kotlin.Pair[]) r3
            int r4 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            kotlin.Pair[] r3 = (kotlin.Pair[]) r3
            r4 = 14
            r5 = r20
            V0.S r9 = V0.AbstractC2555v.a.h(r3, r5, r5, r4)
            r7.t(r9)
        L1a2:
            V0.v r9 = (V0.AbstractC2555v) r9
            r3 = 100049945(0x5f6a419, float:2.3194009E-35)
            java.lang.Object r3 = J3.C.d(r3, r7, r14)
            if (r3 != r10) goto L1b7
            K.V0 r3 = new K.V0
            r4 = 8
            r3.<init>(r4)
            r7.t(r3)
        L1b7:
            oi.a r3 = (p308oi.a) r3
            r7.Y(r14)
            Ta.h$a r4 = new Ta.h$a
            r4.<init>(r9)
            r5 = 6
            r6 = 24
            Ta.a0.a(r3, r4, r6, r7, r5)
        L1c7:
            z0.S0 r3 = r7.a0()
            if (r3 == 0) goto L1d5
            Ta.b0 r4 = new Ta.b0
            r5 = 0
            r4.<init>(r2, r5, r0, r1)
            r3.f85921d = r4
        L1d5:
            return
    }

    public static final void e(float r26, p308oi.a<java.lang.Boolean> r27, Ta.C2392q r28, Ta.r r29, Ta.C2389n r30, Ta.C2388m r31, p506z0.InterfaceC6988n r32, int r33) {
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            java.lang.String r0 = "isRationaleVisible"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = -865636017(0xffffffffcc67714f, float:-6.0671292E7)
            r1 = r32
            z0.q r11 = r1.i(r0)
            r1 = r26
            boolean r0 = r11.d(r1)
            if (r0 == 0) goto L22
            r0 = 4
            goto L23
        L22:
            r0 = 2
        L23:
            r0 = r33 | r0
            boolean r8 = r11.C(r2)
            if (r8 == 0) goto L2e
            r8 = 32
            goto L30
        L2e:
            r8 = 16
        L30:
            r0 = r0 | r8
            boolean r8 = r11.O(r3)
            if (r8 == 0) goto L3a
            r8 = 256(0x100, float:3.59E-43)
            goto L3c
        L3a:
            r8 = 128(0x80, float:1.8E-43)
        L3c:
            r0 = r0 | r8
            boolean r8 = r11.O(r4)
            if (r8 == 0) goto L46
            r8 = 2048(0x800, float:2.87E-42)
            goto L48
        L46:
            r8 = 1024(0x400, float:1.435E-42)
        L48:
            r0 = r0 | r8
            boolean r8 = r11.O(r5)
            if (r8 == 0) goto L52
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L54
        L52:
            r8 = 8192(0x2000, float:1.148E-41)
        L54:
            r0 = r0 | r8
            boolean r8 = r11.O(r6)
            if (r8 == 0) goto L5e
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L60
        L5e:
            r8 = 65536(0x10000, float:9.1835E-41)
        L60:
            r0 = r0 | r8
            r8 = 74899(0x12493, float:1.04956E-40)
            r8 = r8 & r0
            r9 = 74898(0x12492, float:1.04954E-40)
            if (r8 != r9) goto L77
            boolean r8 = r11.j()
            if (r8 != 0) goto L71
            goto L77
        L71:
            r11.I()
            r13 = r4
            goto L44f
        L77:
            androidx.lifecycle.g0 r8 = p393t3.a.a(r11)
            if (r8 == 0) goto L464
            boolean r9 = r8 instanceof androidx.lifecycle.InterfaceC2919q
            if (r9 == 0) goto L89
            r9 = r8
            androidx.lifecycle.q r9 = (androidx.lifecycle.InterfaceC2919q) r9
            s3.a r9 = r9.getDefaultViewModelCreationExtras()
            goto L8b
        L89:
            s3.a$a r9 = p374s3.a.C0822a.f75177b
        L8b:
            kotlin.jvm.internal.H r10 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r12 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r10 = r10.b(r12)
            androidx.lifecycle.b0 r8 = p393t3.b.a(r10, r8, r9, r11)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r8 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r8
            Qj.x0 r9 = r8.getShaderState()
            z0.t0 r16 = C4.f.c(r9, r11)
            Qj.x0 r9 = r8.getMotionEnabled()
            z0.t0 r17 = C4.f.c(r9, r11)
            Qj.x0 r9 = r8.getEditState()
            z0.t0 r15 = C4.f.c(r9, r11)
            Qj.x0 r9 = r8.getGenerationMessage()
            z0.t0 r9 = C4.f.c(r9, r11)
            Qj.x0 r8 = r8.getTypingSpeed()
            z0.t0 r8 = C4.f.c(r8, r11)
            z0.T r10 = Ua.X.f22387a
            java.lang.Object r10 = r11.y(r10)
            Ua.c r10 = (Ua.C2452c) r10
            Ta.s r12 = Ta.C2393s.f21386a
            r12.getClass()
            Qj.l0 r12 = Ta.C2393s.f21389d
            z0.t0 r12 = C4.f.c(r12, r11)
            Qj.l0 r13 = Ta.C2393s.f21393h
            z0.t0 r13 = C4.f.c(r13, r11)
            r14 = -686910643(0xffffffffd70e934d, float:-1.567633E14)
            r11.P(r14)
            boolean r14 = r11.O(r13)
            java.lang.Object r7 = r11.A()
            r18 = r8
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != 0) goto Lf0
            if (r7 != r8) goto Lf9
        Lf0:
            Ck.w r7 = new Ck.w
            r14 = 2
            r7.<init>(r13, r14)
            r11.t(r7)
        Lf9:
            oi.a r7 = (p308oi.a) r7
            r13 = 0
            r11.Y(r13)
            java.lang.Object r14 = r15.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r14 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r14
            r13 = -686908791(0xffffffffd70e9a89, float:-1.5679437E14)
            r11.P(r13)
            boolean r13 = r11.O(r14)
            java.lang.Object r14 = r11.A()
            r20 = r13
            if (r20 != 0) goto L119
            if (r14 != r8) goto L13b
        L119:
            java.lang.Object r14 = r15.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r14 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r14
            java.lang.String r13 = "<this>"
            kotlin.jvm.internal.l.g(r14, r13)
            com.apple.android.music.collection.mediaapi.viewmodel.j r13 = com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED
            if (r14 == r13) goto L133
            com.apple.android.music.collection.mediaapi.viewmodel.j r13 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            if (r14 == r13) goto L133
            com.apple.android.music.collection.mediaapi.viewmodel.j r13 = com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR
            if (r14 != r13) goto L131
            goto L133
        L131:
            r13 = 0
            goto L134
        L133:
            r13 = 1
        L134:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r13)
            r11.t(r14)
        L13b:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r13 = r14.booleanValue()
            r14 = 0
            r11.Y(r14)
            r21 = r0
            java.lang.Object[] r0 = new java.lang.Object[r14]
            r14 = -686904313(0xffffffffd70eac07, float:-1.568695E14)
            r11.P(r14)
            java.lang.Object r14 = r11.A()
            if (r14 != r8) goto L15e
            Sa.k r14 = new Sa.k
            r1 = 2
            r14.<init>(r1)
            r11.t(r14)
        L15e:
            oi.a r14 = (p308oi.a) r14
            r1 = 0
            r11.Y(r1)
            r1 = 48
            java.lang.Object r0 = L0.d.d(r0, r14, r11, r1)
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r1 = r9.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r14 = r15.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r14 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r14
            r22 = r7
            r7 = -686901568(0xffffffffd70eb6c0, float:-1.5691556E14)
            r11.P(r7)
            boolean r7 = r11.O(r15)
            boolean r23 = r11.O(r0)
            r7 = r7 | r23
            boolean r23 = r11.O(r9)
            r7 = r7 | r23
            r23 = r7
            java.lang.Object r7 = r11.A()
            if (r23 != 0) goto L19a
            if (r7 != r8) goto L1a3
        L19a:
            Ta.j0$c r7 = new Ta.j0$c
            r4 = 0
            r7.<init>(r15, r9, r0, r4)
            r11.t(r7)
        L1a3:
            oi.p r7 = (p308oi.p) r7
            r4 = 0
            r11.Y(r4)
            p506z0.V.f(r1, r14, r7, r11)
            r1 = -686888365(0xffffffffd70eea53, float:-1.5713707E14)
            r11.P(r1)
            boolean r1 = r11.O(r10)
            java.lang.Object r4 = r11.A()
            if (r1 != 0) goto L1c5
            if (r4 != r8) goto L1bf
            goto L1c5
        L1bf:
            r25 = r4
            r4 = r0
            r0 = r25
            goto L1ec
        L1c5:
            oi.a<android.graphics.Bitmap> r1 = r10.f22421c
            java.lang.Object r1 = r1.invoke()
            if (r1 != 0) goto L1e3
            oi.a<V0.y> r1 = r10.f22420b
            java.lang.Object r1 = r1.invoke()
            V0.y r1 = (V0.C2558y) r1
            long r9 = r1.f23313a
            r4 = r0
            long r0 = V0.C2558y.f23310h
            boolean r0 = V0.C2558y.c(r9, r0)
            if (r0 != 0) goto L1e1
            goto L1e4
        L1e1:
            r0 = 0
            goto L1e5
        L1e3:
            r4 = r0
        L1e4:
            r0 = 1
        L1e5:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r11.t(r0)
        L1ec:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r14 = 0
            r11.Y(r14)
            java.lang.Object r1 = r12.getValue()
            Ta.a r1 = (Ta.C2376a) r1
            java.lang.Enum r1 = r1.f21256a
            Ta.g r1 = (Ta.EnumC2382g) r1
            java.lang.Object r7 = r15.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r7 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r7
            r9 = -686882410(0xffffffffd70f0196, float:-1.5723697E14)
            r11.P(r9)
            boolean r9 = r11.c(r13)
            boolean r1 = r11.O(r1)
            r1 = r1 | r9
            boolean r7 = r11.O(r7)
            r1 = r1 | r7
            boolean r7 = r11.c(r0)
            r1 = r1 | r7
            java.lang.Object r7 = r11.A()
            if (r1 != 0) goto L227
            if (r7 != r8) goto L233
        L227:
            Ta.d0 r1 = new Ta.d0
            r1.<init>(r13, r12, r0, r15)
            z0.M r7 = C4.f.f(r1)
            r11.t(r7)
        L233:
            z0.D1 r7 = (p506z0.D1) r7
            r14 = 0
            r11.Y(r14)
            java.lang.Object r0 = r16.getValue()
            Ta.n0 r0 = (Ta.n0) r0
            java.lang.Object r1 = r22.invoke()
            Ta.e r1 = (Ta.EnumC2380e) r1
            java.lang.Object r9 = r2.invoke()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            r10 = -686860152(0xffffffffd70f5888, float:-1.576104E14)
            r11.P(r10)
            boolean r0 = r11.O(r0)
            boolean r1 = r11.O(r1)
            r0 = r0 | r1
            boolean r1 = r11.c(r9)
            r0 = r0 | r1
            java.lang.Object r1 = r11.A()
            if (r0 != 0) goto L26b
            if (r1 != r8) goto L2c6
        L26b:
            java.lang.Object r0 = r16.getValue()
            Ta.n0 r0 = (Ta.n0) r0
            Ta.n0$b r1 = Ta.n0.b.f21362a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L2a2
            java.lang.Object r0 = r22.invoke()
            Ta.e r1 = Ta.EnumC2380e.IDLE
            if (r0 == r1) goto L2a0
            java.lang.Object r0 = r22.invoke()
            Ta.e r1 = Ta.EnumC2380e.PRE_INPUT_INPUT
            if (r0 == r1) goto L2a0
            java.lang.Object r0 = r22.invoke()
            Ta.e r1 = Ta.EnumC2380e.TRACK
            if (r0 != r1) goto L29e
            java.lang.Object r0 = r2.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L29e
            goto L2a0
        L29e:
            r0 = 0
            goto L2bf
        L2a0:
            r0 = 1
            goto L2bf
        L2a2:
            java.lang.Object r0 = r22.invoke()
            Ta.e r1 = Ta.EnumC2380e.IDLE
            if (r0 == r1) goto L2a0
            java.lang.Object r0 = r22.invoke()
            Ta.e r1 = Ta.EnumC2380e.TRACK
            if (r0 != r1) goto L29e
            java.lang.Object r0 = r2.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L29e
            goto L2a0
        L2bf:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            r11.t(r1)
        L2c6:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            r14 = 0
            r11.Y(r14)
            O0.i$a r1 = O0.i.a.f14365a
            r9 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r1, r9)
            O0.e r9 = O0.c.a.f14339a
            m1.a0 r9 = S.C2076l.d(r9, r14)
            long r12 = r11.f86140T
            int r10 = java.lang.Long.hashCode(r12)
            z0.J0 r12 = r11.T()
            O0.i r1 = O0.h.c(r1, r11)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r14 = r11.f86139S
            if (r14 == 0) goto L2fe
            r11.H(r13)
            goto L301
        L2fe:
            r11.r()
        L301:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r13, r11)
            o1.g$a$e r9 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r9, r11)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r9, r10)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r9)
            o1.g$a$d r9 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r9, r11)
            r1 = -262520632(0xfffffffff05a40c8, float:-2.701842E29)
            r11.P(r1)
            java.lang.Object r1 = r16.getValue()
            Ta.n0 r1 = (Ta.n0) r1
            Ta.n0$c r9 = Ta.n0.c.f21363a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r9)
            if (r1 != 0) goto L3f0
            java.lang.Object r1 = r7.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L342
            Ta.e r1 = Ta.EnumC2380e.TRACK
        L340:
            r7 = r1
            goto L345
        L342:
            Ta.e r1 = Ta.EnumC2380e.GENERATION
            goto L340
        L345:
            I.C r1 = I.D.f6597d
            r9 = 500(0x1f4, float:7.0E-43)
            r10 = 2
            r14 = 0
            I.R0 r9 = I.C1251m.f(r9, r14, r1, r10)
            Ta.j0$d r1 = new Ta.j0$d
            r1.<init>(r3, r6)
            r10 = -568965767(0xffffffffde164579, float:-2.7070485E18)
            r12 = 1
            H0.h r1 = H0.i.c(r10, r12, r1, r11)
            r10 = r8
            r8 = 0
            r13 = r10
            java.lang.String r10 = "bgCrossFade"
            r19 = r13
            r13 = 27648(0x6c00, float:3.8743E-41)
            r20 = r14
            r14 = 2
            r32 = r11
            r11 = r1
            r1 = r18
            r18 = r15
            r15 = r12
            r12 = r32
            r32 = r0
            r24 = r19
            r0 = r22
            H.C1174l0.b(r7, r8, r9, r10, r11, r12, r13, r14)
            r11 = r12
            H.P0 r10 = Ta.C2385j.f21310b
            H.N0 r9 = Ta.C2385j.f21309a
            Ta.j0$e r7 = new Ta.j0$e
            r7.<init>(r0, r2)
            r0 = 1712825334(0x6617a3f6, float:1.7902547E23)
            H0.h r12 = H0.i.c(r0, r15, r7, r11)
            r8 = 0
            r13 = r11
            r11 = 0
            r14 = 200064(0x30d80, float:2.8035E-40)
            r20 = r15
            r15 = 18
            r7 = r32
            r0 = r18
            r2 = r20
            H.S.d(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r11 = r13
            java.lang.Object r7 = r16.getValue()
            Ta.n0 r7 = (Ta.n0) r7
            Ta.n0$b r8 = Ta.n0.b.f21362a
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L3ea
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 31
            if (r7 < r8) goto L3ea
            if (r5 == 0) goto L3ea
            if (r29 == 0) goto L3ea
            r7 = -262464865(0xfffffffff05b1a9f, float:-2.712376E29)
            r11.P(r7)
            boolean r7 = r11.O(r1)
            java.lang.Object r8 = r11.A()
            r10 = r24
            if (r7 != 0) goto L3cc
            if (r8 != r10) goto L3d5
        L3cc:
            Ck.F r8 = new Ck.F
            r7 = 1
            r8.<init>(r1, r7)
            r11.t(r8)
        L3d5:
            oi.a r8 = (p308oi.a) r8
            r14 = 0
            r11.Y(r14)
            int r1 = r21 >> 9
            r1 = r1 & 112(0x70, float:1.57E-43)
            int r7 = r21 >> 3
            r7 = r7 & 896(0x380, float:1.256E-42)
            r1 = r1 | r7
            r13 = r29
            c(r8, r5, r13, r11, r1)
            goto L3f6
        L3ea:
            r13 = r29
            r10 = r24
        L3ee:
            r14 = 0
            goto L3f6
        L3f0:
            r13 = r29
            r10 = r8
            r0 = r15
            r2 = 1
            goto L3ee
        L3f6:
            r11.Y(r14)
            java.lang.Object r1 = r17.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r7 = -262450421(0xfffffffff05b530b, float:-2.7151044E29)
            r11.P(r7)
            boolean r7 = r11.O(r4)
            java.lang.Object r8 = r11.A()
            if (r7 != 0) goto L415
            if (r8 != r10) goto L41e
        L415:
            Ck.G r8 = new Ck.G
            r7 = 1
            r8.<init>(r4, r7)
            r11.t(r8)
        L41e:
            oi.a r8 = (p308oi.a) r8
            r11.Y(r14)
            r4 = -262452091(0xfffffffff05b4c85, float:-2.714789E29)
            r11.P(r4)
            boolean r4 = r11.O(r0)
            java.lang.Object r7 = r11.A()
            if (r4 != 0) goto L435
            if (r7 != r10) goto L43e
        L435:
            E5.a r7 = new E5.a
            r4 = 2
            r7.<init>(r0, r4)
            r11.t(r7)
        L43e:
            r9 = r7
            oi.a r9 = (p308oi.a) r9
            r11.Y(r14)
            r12 = r21 & 14
            r7 = r26
            r10 = r1
            a(r7, r8, r9, r10, r11, r12)
            r11.Y(r2)
        L44f:
            z0.S0 r8 = r11.a0()
            if (r8 == 0) goto L463
            Ta.e0 r0 = new Ta.e0
            r1 = r26
            r2 = r27
            r7 = r33
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L463:
            return
        L464:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }

    public static final void f(Ta.C2392q r5, Ta.C2388m r6, p506z0.InterfaceC6988n r7, int r8) {
            r0 = -107621217(0xfffffffff995d49f, float:-9.724559E34)
            z0.q r7 = r7.i(r0)
            boolean r0 = r7.O(r5)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r8
            boolean r1 = r7.O(r6)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            r1 = r0 & 19
            r2 = 18
            if (r1 != r2) goto L2f
            boolean r1 = r7.j()
            if (r1 != 0) goto L2a
            goto L2f
        L2a:
            r7.I()
            goto La7
        L2f:
            androidx.lifecycle.g0 r1 = p393t3.a.a(r7)
            if (r1 == 0) goto Lbd
            boolean r2 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r2 == 0) goto L41
            r2 = r1
            androidx.lifecycle.q r2 = (androidx.lifecycle.InterfaceC2919q) r2
            s3.a r2 = r2.getDefaultViewModelCreationExtras()
            goto L43
        L41:
            s3.a$a r2 = p374s3.a.C0822a.f75177b
        L43:
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r4 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r3 = r3.b(r4)
            androidx.lifecycle.b0 r1 = p393t3.b.a(r3, r1, r2, r7)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r1
            Qj.x0 r1 = r1.getShaderState()
            z0.t0 r1 = C4.f.c(r1, r7)
            java.lang.Object r1 = r1.getValue()
            Ta.n0 r1 = (Ta.n0) r1
            Ta.n0$b r2 = Ta.n0.b.f21362a
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            r3 = 0
            if (r2 == 0) goto L81
            r1 = -454882536(0xffffffffe4e30b18, float:-3.3505682E22)
            r7.P(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto L7d
            if (r5 == 0) goto L7d
            if (r6 == 0) goto L7d
            r0 = r0 & 126(0x7e, float:1.77E-43)
            b(r5, r6, r7, r0)
        L7d:
            r7.Y(r3)
            goto La7
        L81:
            Ta.n0$a r0 = Ta.n0.a.f21361a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L96
            r0 = -454554928(0xffffffffe4e80ad0, float:-3.424339E22)
            r7.P(r0)
            Ua.F.a(r7, r3)
            r7.Y(r3)
            goto La7
        L96:
            Ta.n0$c r0 = Ta.n0.c.f21363a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto Lb5
            r0 = -454473119(0xffffffffe4e94a61, float:-3.4427607E22)
            r7.P(r0)
            r7.Y(r3)
        La7:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto Lb4
            Ta.h0 r0 = new Ta.h0
            r0.<init>(r5, r6, r8)
            r7.f85921d = r0
        Lb4:
            return
        Lb5:
            r5 = 262419429(0xfa433e5, float:1.6191638E-29)
            ai.n r5 = J3.A.a(r5, r7, r3)
            throw r5
        Lbd:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r5.<init>(r6)
            throw r5
    }
}
