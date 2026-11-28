package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$1$1", f = "MetalShaderFallbackBackground.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f22278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6995q0 f22279b;

        public a(int r1, p506z0.InterfaceC6995q0 r2, kotlin.coroutines.Continuation<? super Ua.F.a> r3) {
                r0 = this;
                r0.f22278a = r1
                r0.f22279b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Ua.F$a r2 = new Ua.F$a
                int r0 = r1.f22278a
                z0.q0 r1 = r1.f22279b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ua.F$a r0 = (Ua.F.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                int r4 = r3.f22278a
                float r0 = (float) r4
                r1 = 1073741824(0x40000000, float:2.0)
                float r2 = (float) r4
                float r2 = r2 * r1
                float r2 = r2 + r0
                float r4 = (float) r4
                float r4 = r4 / r2
                z0.q0 r3 = r3.f22279b
                r3.o(r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$2$1", f = "MetalShaderFallbackBackground.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6995q0 f22280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6995q0 f22281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f22282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f22283d;

        public b(p506z0.InterfaceC6995q0 r1, p506z0.InterfaceC6995q0 r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f22280a = r1
                r0.f22281b = r2
                r0.f22282c = r3
                r0.f22283d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Ua.F$b r0 = new Ua.F$b
                z0.t0 r3 = r6.f22282c
                z0.t0 r4 = r6.f22283d
                z0.q0 r1 = r6.f22280a
                z0.q0 r2 = r6.f22281b
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ua.F$b r0 = (Ua.F.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r10)
                z0.t0 r10 = r9.f22282c
                java.lang.Object r0 = r10.getValue()
                com.apple.android.music.collection.mediaapi.viewmodel.j r0 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r0
                com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT
                r2 = 1070386381(0x3fcccccd, float:1.6)
                r3 = 1075209830(0x40166666, float:2.35)
                z0.q0 r4 = r9.f22281b
                z0.q0 r5 = r9.f22280a
                if (r0 != r1) goto L39
                z0.t0 r9 = r9.f22283d
                java.lang.Object r9 = r9.getValue()
                java.lang.Number r9 = (java.lang.Number) r9
                int r9 = r9.intValue()
                float r9 = (float) r9
                r10 = 1083493581(0x4094cccd, float:4.65)
                float r10 = r10 * r9
                float r10 = r10 + r3
                r5.o(r10)
                r10 = 1053609164(0x3ecccccc, float:0.39999998)
                float r9 = r9 * r10
                float r9 = r9 + r2
                r4.o(r9)
                goto L7b
            L39:
                java.lang.Object r9 = r10.getValue()
                com.apple.android.music.collection.mediaapi.viewmodel.j r9 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r9
                int[] r0 = Ua.F.g.f22307b
                int r9 = r9.ordinal()
                r9 = r0[r9]
                r1 = 1073741824(0x40000000, float:2.0)
                r6 = 3
                r7 = 2
                r8 = 1
                if (r9 == r8) goto L57
                if (r9 == r7) goto L55
                if (r9 == r6) goto L5a
                r3 = 1084227584(0x40a00000, float:5.0)
                goto L5a
            L55:
                r3 = r1
                goto L5a
            L57:
                r3 = 1067869798(0x3fa66666, float:1.3)
            L5a:
                r5.o(r3)
                java.lang.Object r9 = r10.getValue()
                com.apple.android.music.collection.mediaapi.viewmodel.j r9 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r9
                int r9 = r9.ordinal()
                r9 = r0[r9]
                if (r9 == r8) goto L77
                if (r9 == r7) goto L73
                if (r9 == r6) goto L78
                r2 = 1071225242(0x3fd9999a, float:1.7)
                goto L78
            L73:
                r2 = 1068708659(0x3fb33333, float:1.4)
                goto L78
            L77:
                r2 = r1
            L78:
                r4.o(r2)
            L7b:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$3$1", f = "MetalShaderFallbackBackground.kt", l = {98, 106}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f22285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22286c;

        public c(I.C1231c r1, kotlin.coroutines.Continuation r2, boolean r3) {
                r0 = this;
                r0.f22285b = r3
                r0.f22286c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Ua.F$c r2 = new Ua.F$c
                boolean r0 = r1.f22285b
                I.c<java.lang.Float, I.o> r1 = r1.f22286c
                r2.<init>(r1, r3, r0)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ua.F$c r0 = (Ua.F.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f22284a
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1c
                if (r1 == r2) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r11)
                goto L57
            L10:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L18:
                p020ai.r.b(r11)
                goto L59
            L1c:
                p020ai.r.b(r11)
                boolean r11 = r10.f22285b
                if (r11 == 0) goto L4b
                java.lang.Float r5 = new java.lang.Float
                r11 = 1067030938(0x3f99999a, float:1.2)
                r5.<init>(r11)
                I.C r11 = I.D.f6597d
                r1 = 75000(0x124f8, float:1.05097E-40)
                r4 = 0
                I.R0 r11 = I.C1251m.f(r1, r4, r11, r3)
                I.h0 r1 = I.EnumC1242h0.Reverse
                r3 = 4
                I.M r6 = I.C1251m.a(r11, r1, r3)
                r10.f22284a = r2
                r7 = 0
                r9 = 12
                I.c<java.lang.Float, I.o> r4 = r10.f22286c
                r8 = r10
                java.lang.Object r10 = I.C1231c.c(r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L59
                goto L56
            L4b:
                r8 = r10
                r8.f22284a = r3
                I.c<java.lang.Float, I.o> r10 = r8.f22286c
                java.lang.Object r10 = r10.f(r8)
                if (r10 != r0) goto L57
            L56:
                return r0
            L57:
                kotlin.Unit r10 = kotlin.Unit.f62964a
            L59:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$4$1", f = "MetalShaderFallbackBackground.kt", l = {126, 144}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.E f22287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22289c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f22290d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f22291e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6995q0 f22292f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6995q0 f22293g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f22294h;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22295a = null;

            static {
                    Ua.e[] r0 = Ua.EnumC2454e.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Ua.e r1 = Ua.EnumC2454e.FULL     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Ua.e r1 = Ua.EnumC2454e.REDUCED     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Ua.e r1 = Ua.EnumC2454e.STATIC     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    Ua.F.d.a.f22295a = r0
                    return
            }
        }

        public d(boolean r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC6995q0 r3, p506z0.InterfaceC6995q0 r4, p506z0.InterfaceC7000t0 r5, kotlin.coroutines.Continuation r6) {
                r0 = this;
                r0.f22290d = r1
                r0.f22291e = r2
                r0.f22292f = r3
                r0.f22293g = r4
                r0.f22294h = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                Ua.F$d r0 = new Ua.F$d
                z0.t0 r5 = r7.f22294h
                z0.t0 r2 = r7.f22291e
                z0.q0 r3 = r7.f22292f
                boolean r1 = r7.f22290d
                z0.q0 r4 = r7.f22293g
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ua.F$d r0 = (Ua.F.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f22289c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.jvm.internal.E r1 = r10.f22287a
                p020ai.r.b(r11)
            L11:
                r5 = r1
                goto L33
            L13:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1b:
                int r1 = r10.f22288b
                kotlin.jvm.internal.E r4 = r10.f22287a
                p020ai.r.b(r11)
                goto L7b
            L23:
                p020ai.r.b(r11)
                boolean r11 = r10.f22290d
                if (r11 != 0) goto L2d
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L2d:
                kotlin.jvm.internal.E r11 = new kotlin.jvm.internal.E
                r11.<init>()
                r5 = r11
            L33:
                z0.t0 r11 = r10.f22291e
                java.lang.Object r1 = r11.getValue()
                Ua.e r1 = (Ua.EnumC2454e) r1
                int[] r4 = Ua.F.d.a.f22295a
                int r1 = r1.ordinal()
                r1 = r4[r1]
                if (r1 == r3) goto L54
                r4 = 24
                if (r1 == r2) goto L4c
                r6 = 3
                if (r1 != r6) goto L4e
            L4c:
                r6 = r4
                goto L57
            L4e:
                ai.n r10 = new ai.n
                r10.<init>()
                throw r10
            L54:
                r4 = 60
                goto L4c
            L57:
                java.lang.Object r11 = r11.getValue()
                Ua.e r11 = (Ua.EnumC2454e) r11
                Ua.e r1 = Ua.EnumC2454e.STATIC
                if (r11 == r1) goto L7e
                Ua.G r4 = new Ua.G
                z0.t0 r9 = r10.f22294h
                z0.q0 r7 = r10.f22292f
                z0.q0 r8 = r10.f22293g
                r4.<init>(r5, r6, r7, r8, r9)
                r10.f22287a = r5
                r10.f22288b = r6
                r10.f22289c = r3
                java.lang.Object r11 = p506z0.C6987m0.b(r4, r10)
                if (r11 != r0) goto L79
                goto L8d
            L79:
                r4 = r5
                r1 = r6
            L7b:
                r6 = r1
                r1 = r4
                goto L7f
            L7e:
                r1 = r5
            L7f:
                r4 = 1000(0x3e8, double:4.94E-321)
                long r6 = (long) r6
                long r4 = r4 / r6
                r10.f22287a = r1
                r10.f22289c = r2
                java.lang.Object r11 = Nj.S.b(r4, r10)
                if (r11 != r0) goto L11
            L8d:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderFallbackBackgroundKt$MetalShaderFallbackShader$5$1", f = "MetalShaderFallbackBackground.kt", l = {164, 192}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.E f22296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22298c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f22299d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f22300e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6995q0 f22301f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6995q0 f22302g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f22303h;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22304a = null;

            static {
                    Ua.e[] r0 = Ua.EnumC2454e.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Ua.e r1 = Ua.EnumC2454e.FULL     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Ua.e r1 = Ua.EnumC2454e.REDUCED     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Ua.e r1 = Ua.EnumC2454e.STATIC     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    Ua.F.e.a.f22304a = r0
                    return
            }
        }

        public e(boolean r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC6995q0 r3, p506z0.InterfaceC6995q0 r4, p506z0.InterfaceC7000t0 r5, kotlin.coroutines.Continuation r6) {
                r0 = this;
                r0.f22299d = r1
                r0.f22300e = r2
                r0.f22301f = r3
                r0.f22302g = r4
                r0.f22303h = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                Ua.F$e r0 = new Ua.F$e
                z0.t0 r5 = r7.f22303h
                z0.t0 r2 = r7.f22300e
                z0.q0 r3 = r7.f22301f
                boolean r1 = r7.f22299d
                z0.q0 r4 = r7.f22302g
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ua.F$e r0 = (Ua.F.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f22298c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.jvm.internal.E r1 = r10.f22296a
                p020ai.r.b(r11)
            L11:
                r5 = r1
                goto L33
            L13:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1b:
                int r1 = r10.f22297b
                kotlin.jvm.internal.E r4 = r10.f22296a
                p020ai.r.b(r11)
                goto L7b
            L23:
                p020ai.r.b(r11)
                boolean r11 = r10.f22299d
                if (r11 != 0) goto L2d
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L2d:
                kotlin.jvm.internal.E r11 = new kotlin.jvm.internal.E
                r11.<init>()
                r5 = r11
            L33:
                z0.t0 r11 = r10.f22300e
                java.lang.Object r1 = r11.getValue()
                Ua.e r1 = (Ua.EnumC2454e) r1
                int[] r4 = Ua.F.e.a.f22304a
                int r1 = r1.ordinal()
                r1 = r4[r1]
                if (r1 == r3) goto L54
                r4 = 24
                if (r1 == r2) goto L4c
                r6 = 3
                if (r1 != r6) goto L4e
            L4c:
                r6 = r4
                goto L57
            L4e:
                ai.n r10 = new ai.n
                r10.<init>()
                throw r10
            L54:
                r4 = 60
                goto L4c
            L57:
                java.lang.Object r11 = r11.getValue()
                Ua.e r11 = (Ua.EnumC2454e) r11
                Ua.e r1 = Ua.EnumC2454e.STATIC
                if (r11 == r1) goto L7e
                Ua.H r4 = new Ua.H
                z0.t0 r9 = r10.f22303h
                z0.q0 r7 = r10.f22301f
                z0.q0 r8 = r10.f22302g
                r4.<init>(r5, r6, r7, r8, r9)
                r10.f22296a = r5
                r10.f22297b = r6
                r10.f22298c = r3
                java.lang.Object r11 = p506z0.C6987m0.b(r4, r10)
                if (r11 != r0) goto L79
                goto L8d
            L79:
                r4 = r5
                r1 = r6
            L7b:
                r6 = r1
                r1 = r4
                goto L7f
            L7e:
                r1 = r5
            L7f:
                r4 = 1000(0x3e8, double:4.94E-321)
                long r6 = (long) r6
                long r4 = r4 / r6
                r10.f22296a = r1
                r10.f22298c = r2
                java.lang.Object r11 = Nj.S.b(r4, r10)
                if (r11 != r0) goto L11
            L8d:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.a<V0.C2558y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ta.m0 f22305a;

        public f(Ta.m0 r1) {
                r0 = this;
                r0.<init>()
                r0.f22305a = r1
                return
        }

        @Override // p308oi.a
        public final V0.C2558y invoke() {
                r2 = this;
                Ta.m0 r2 = r2.f22305a
                long r0 = r2.f21336a
                V0.y r2 = new V0.y
                r2.<init>(r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22306a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f22307b = null;

        static {
                Ta.e[] r0 = Ta.EnumC2380e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                Ta.e r2 = Ta.EnumC2380e.GENERATION     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                Ta.e r3 = Ta.EnumC2380e.TRACK     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                Ta.e r4 = Ta.EnumC2380e.PRE_INPUT_INPUT     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Ta.e r4 = Ta.EnumC2380e.IDLE     // Catch: java.lang.NoSuchFieldError -> L2b
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r5 = 4
                r0[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                Ua.F.g.f22306a = r0
                com.apple.android.music.collection.mediaapi.viewmodel.j[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.collection.mediaapi.viewmodel.j r4 = com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE     // Catch: java.lang.NoSuchFieldError -> L3c
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3c
                r0[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L3c
            L3c:
                com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT     // Catch: java.lang.NoSuchFieldError -> L4c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4c
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L4c
            L4c:
                Ua.F.g.f22307b = r0
                return
        }
    }

    public static final void a(p506z0.InterfaceC6988n r20, int r21) {
            r1 = 199180982(0xbdf42b6, float:8.599685E-32)
            r2 = r20
            z0.q r11 = r2.i(r1)
            if (r21 != 0) goto L17
            boolean r1 = r11.j()
            if (r1 != 0) goto L12
            goto L17
        L12:
            r11.I()
            goto L3e4
        L17:
            z0.E1 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r1 = r11.y(r1)
            android.content.Context r1 = (android.content.Context) r1
            z0.E1 r2 = Ta.T.f21236a
            java.lang.Object r2 = r11.y(r2)
            Ta.m0 r2 = (Ta.m0) r2
            android.content.res.Resources r3 = r1.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r4 = r3.widthPixels
            int r3 = r3.heightPixels
            int r3 = java.lang.Math.max(r4, r3)
            androidx.lifecycle.g0 r4 = p393t3.a.a(r11)
            if (r4 == 0) goto L3f4
            boolean r5 = r4 instanceof androidx.lifecycle.InterfaceC2919q
            if (r5 == 0) goto L49
            r5 = r4
            androidx.lifecycle.q r5 = (androidx.lifecycle.InterfaceC2919q) r5
            s3.a r5 = r5.getDefaultViewModelCreationExtras()
            goto L4b
        L49:
            s3.a$a r5 = p374s3.a.C0822a.f75177b
        L4b:
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r7 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r6 = r6.b(r7)
            androidx.lifecycle.b0 r4 = p393t3.b.a(r6, r4, r5, r11)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r4
            Qj.x0 r5 = r4.getEditState()
            z0.t0 r15 = C4.f.c(r5, r11)
            Qj.x0 r5 = r4.getTypingSpeed()
            z0.t0 r5 = C4.f.c(r5, r11)
            Qj.x0 r4 = r4.getCpuLoadState()
            z0.t0 r4 = C4.f.c(r4, r11)
            Ta.s r6 = Ta.C2393s.f21386a
            r6.getClass()
            Qj.l0 r6 = Ta.C2393s.f21393h
            z0.t0 r6 = C4.f.c(r6, r11)
            java.lang.Object r7 = r6.getValue()
            Ta.a r7 = (Ta.C2376a) r7
            java.lang.Enum r7 = r7.f21256a
            Ta.e r7 = (Ta.EnumC2380e) r7
            java.lang.Object r6 = r6.getValue()
            Ta.a r6 = (Ta.C2376a) r6
            Ta.c r6 = r6.f21257b
            r8 = -1394133633(0xfffffffface7357f, float:-6.571354E-12)
            r11.P(r8)
            java.lang.Object r8 = r11.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r9) goto La5
            r8 = 1065353216(0x3f800000, float:1.0)
            I.c r8 = I.C1235e.a(r8)
            r11.t(r8)
        La5:
            I.c r8 = (I.C1231c) r8
            r10 = 0
            r12 = -1394132120(0xfffffffface73b68, float:-6.5720103E-12)
            java.lang.Object r12 = J3.C.d(r12, r11, r10)
            r13 = 0
            if (r12 != r9) goto Lba
            z0.z0 r12 = new z0.z0
            r12.<init>(r13)
            r11.t(r12)
        Lba:
            r18 = r12
            z0.q0 r18 = (p506z0.InterfaceC6995q0) r18
            r12 = -1394130200(0xfffffffface742e8, float:-6.572843E-12)
            java.lang.Object r12 = J3.C.d(r12, r11, r10)
            if (r12 != r9) goto Lcf
            z0.z0 r12 = new z0.z0
            r12.<init>(r13)
            r11.t(r12)
        Lcf:
            z0.q0 r12 = (p506z0.InterfaceC6995q0) r12
            r13 = -1394128457(0xfffffffface749b7, float:-6.573599E-12)
            java.lang.Object r13 = J3.C.d(r13, r11, r10)
            r10 = 2
            r14 = 1
            if (r13 != r9) goto L106
            java.lang.Object r13 = r15.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r13 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r13
            int[] r17 = Ua.F.g.f22307b
            int r13 = r13.ordinal()
            r13 = r17[r13]
            if (r13 == r14) goto Lfb
            if (r13 == r10) goto Lf8
            r10 = 3
            if (r13 == r10) goto Lf4
            r10 = 1084227584(0x40a00000, float:5.0)
            goto Lfe
        Lf4:
            r10 = 1075209830(0x40166666, float:2.35)
            goto Lfe
        Lf8:
            r10 = 1073741824(0x40000000, float:2.0)
            goto Lfe
        Lfb:
            r10 = 1067869798(0x3fa66666, float:1.3)
        Lfe:
            z0.z0 r13 = new z0.z0
            r13.<init>(r10)
            r11.t(r13)
        L106:
            z0.q0 r13 = (p506z0.InterfaceC6995q0) r13
            r10 = -1394125095(0xfffffffface756d9, float:-6.575057E-12)
            r14 = 0
            java.lang.Object r10 = J3.C.d(r10, r11, r14)
            if (r10 != r9) goto L13f
            java.lang.Object r10 = r15.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r10 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r10
            int[] r14 = Ua.F.g.f22307b
            int r10 = r10.ordinal()
            r10 = r14[r10]
            r14 = 1
            if (r10 == r14) goto L135
            r14 = 2
            if (r10 == r14) goto L131
            r14 = 3
            if (r10 == r14) goto L12d
            r14 = 1071225242(0x3fd9999a, float:1.7)
            goto L137
        L12d:
            r14 = 1070386381(0x3fcccccd, float:1.6)
            goto L137
        L131:
            r14 = 1068708659(0x3fb33333, float:1.4)
            goto L137
        L135:
            r14 = 1073741824(0x40000000, float:2.0)
        L137:
            z0.z0 r10 = new z0.z0
            r10.<init>(r14)
            r11.t(r10)
        L13f:
            r14 = r10
            z0.q0 r14 = (p506z0.InterfaceC6995q0) r14
            r10 = 0
            r11.Y(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            r20 = r13
            r13 = -1394118764(0xfffffffface76f94, float:-6.5778025E-12)
            r11.P(r13)
            boolean r13 = r11.e(r3)
            r16 = r13
            java.lang.Object r13 = r11.A()
            r0 = 0
            if (r16 != 0) goto L161
            if (r13 != r9) goto L169
        L161:
            Ua.F$a r13 = new Ua.F$a
            r13.<init>(r3, r12, r0)
            r11.t(r13)
        L169:
            oi.p r13 = (p308oi.p) r13
            r0 = 0
            r11.Y(r0)
            p506z0.V.g(r10, r13, r11)
            r0 = -342986916(0xffffffffeb8e6f5c, float:-3.443867E26)
            r11.P(r0)
            r0 = 2051930453(0x7a4df955, float:2.6736948E35)
            r11.P(r0)
            java.lang.Object r0 = r11.A()
            if (r0 != r9) goto L18c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r11.t(r0)
        L18c:
            java.util.Map r0 = (java.util.Map) r0
            r10 = 0
            r11.Y(r10)
            r10 = 2051932830(0x7a4e029e, float:2.6741656E35)
            r11.P(r10)
            boolean r10 = r11.O(r7)
            boolean r13 = r11.e(r3)
            r10 = r10 | r13
            java.lang.Object r13 = r11.A()
            if (r10 != 0) goto L1a9
            if (r13 != r9) goto L1b5
        L1a9:
            Ua.E r10 = new Ua.E
            r10.<init>(r7, r0, r1, r3)
            z0.M r13 = C4.f.f(r10)
            r11.t(r13)
        L1b5:
            z0.D1 r13 = (p506z0.D1) r13
            r10 = 0
            r11.Y(r10)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r3 = 2051950280(0x7a4e46c8, float:2.677622E35)
            r11.P(r3)
            boolean r3 = r11.C(r0)
            java.lang.Object r10 = r11.A()
            if (r3 != 0) goto L1cf
            if (r10 != r9) goto L1d8
        L1cf:
            I.E0 r10 = new I.E0
            r3 = 1
            r10.<init>(r0, r3)
            r11.t(r10)
        L1d8:
            oi.l r10 = (p308oi.l) r10
            r0 = 0
            r11.Y(r0)
            p506z0.V.c(r1, r10, r11)
            java.lang.Object r1 = r13.getValue()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r11.Y(r0)
            java.lang.Object r0 = r15.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r0
            java.lang.Object r3 = r5.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r10 = -1394103515(0xfffffffface7ab25, float:-6.5844157E-12)
            r11.P(r10)
            boolean r10 = r11.O(r15)
            boolean r13 = r11.O(r5)
            r10 = r10 | r13
            java.lang.Object r13 = r11.A()
            if (r10 != 0) goto L215
            if (r13 != r9) goto L218
        L215:
            r16 = r12
            goto L220
        L218:
            r5 = r12
            r12 = r13
            r10 = r14
            r19 = 1
            r13 = r20
            goto L234
        L220:
            Ua.F$b r12 = new Ua.F$b
            r17 = 0
            r13 = r16
            r16 = r5
            r5 = r13
            r13 = r20
            r19 = 1
            r12.<init>(r13, r14, r15, r16, r17)
            r10 = r14
            r11.t(r12)
        L234:
            oi.p r12 = (p308oi.p) r12
            r14 = 0
            r11.Y(r14)
            p506z0.V.f(r0, r3, r12, r11)
            Ta.c r0 = Ta.EnumC2378c.RUNNING
            if (r6 != r0) goto L245
            r0 = r13
            r13 = r19
            goto L247
        L245:
            r0 = r13
            r13 = 0
        L247:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r13)
            r6 = -1394073389(0xfffffffface820d3, float:-6.597481E-12)
            r11.P(r6)
            boolean r6 = r11.c(r13)
            boolean r12 = r11.C(r8)
            r6 = r6 | r12
            java.lang.Object r12 = r11.A()
            if (r6 != 0) goto L262
            if (r12 != r9) goto L26b
        L262:
            Ua.F$c r12 = new Ua.F$c
            r6 = 0
            r12.<init>(r8, r6, r13)
            r11.t(r12)
        L26b:
            oi.p r12 = (p308oi.p) r12
            r14 = 0
            r11.Y(r14)
            p506z0.V.g(r3, r12, r11)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r13)
            java.lang.Object r6 = r15.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r6 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r6
            java.lang.Object r12 = r4.getValue()
            Ua.e r12 = (Ua.EnumC2454e) r12
            r14 = -1394056731(0xfffffffface861e5, float:-6.604705E-12)
            r11.P(r14)
            boolean r14 = r11.c(r13)
            boolean r16 = r11.O(r4)
            r14 = r14 | r16
            boolean r16 = r11.O(r15)
            r14 = r14 | r16
            r20 = r0
            java.lang.Object r0 = r11.A()
            if (r14 != 0) goto L2a4
            if (r0 != r9) goto L2a6
        L2a4:
            r0 = r12
            goto L2b2
        L2a6:
            r14 = r13
            r13 = r20
            r20 = r14
            r14 = r12
            r12 = r0
            r0 = r14
            r14 = r4
            r4 = r18
            goto L2ca
        L2b2:
            Ua.F$d r12 = new Ua.F$d
            r16 = r18
            r18 = 0
            r14 = r4
            r17 = r15
            r15 = r20
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r20 = r13
            r13 = r15
            r4 = r16
            r15 = r17
            r11.t(r12)
        L2ca:
            oi.p r12 = (p308oi.p) r12
            r16 = r5
            r5 = 0
            r11.Y(r5)
            p506z0.V.e(r3, r6, r0, r12, r11)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r20)
            java.lang.Object r3 = r15.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r3 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r3
            java.lang.Object r5 = r14.getValue()
            Ua.e r5 = (Ua.EnumC2454e) r5
            r6 = -1394009229(0xfffffffface91b73, float:-6.6253058E-12)
            r11.P(r6)
            r6 = r20
            boolean r12 = r11.c(r6)
            boolean r17 = r11.O(r14)
            r12 = r12 | r17
            boolean r17 = r11.O(r15)
            r12 = r12 | r17
            java.lang.Object r6 = r11.A()
            if (r12 != 0) goto L30a
            if (r6 != r9) goto L306
            goto L30a
        L306:
            r12 = r6
            r6 = r16
            goto L31b
        L30a:
            Ua.F$e r12 = new Ua.F$e
            r18 = 0
            r17 = r15
            r15 = r13
            r13 = r20
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r6 = r16
            r11.t(r12)
        L31b:
            oi.p r12 = (p308oi.p) r12
            r14 = 0
            r11.Y(r14)
            p506z0.V.e(r0, r3, r5, r12, r11)
            float r0 = r10.a()
            r3 = -1393950791(0xfffffffface9ffb9, float:-6.650649E-12)
            r11.P(r3)
            boolean r3 = r11.O(r2)
            java.lang.Object r5 = r11.A()
            if (r3 != 0) goto L33a
            if (r5 != r9) goto L342
        L33a:
            Ua.F$f r5 = new Ua.F$f
            r5.<init>(r2)
            r11.t(r5)
        L342:
            r2 = r5
            oi.a r2 = (p308oi.a) r2
            r14 = 0
            r11.Y(r14)
            r3 = -1393949490(0xffffffffacea04ce, float:-6.6512134E-12)
            r11.P(r3)
            boolean r3 = r11.C(r1)
            java.lang.Object r5 = r11.A()
            if (r3 != 0) goto L35b
            if (r5 != r9) goto L364
        L35b:
            N5.Y r5 = new N5.Y
            r3 = 1
            r5.<init>(r1, r3)
            r11.t(r5)
        L364:
            r3 = r5
            oi.a r3 = (p308oi.a) r3
            r14 = 0
            r11.Y(r14)
            r1 = -1393952566(0xfffffffface9f8ca, float:-6.6498794E-12)
            r11.P(r1)
            boolean r1 = r11.O(r7)
            java.lang.Object r5 = r11.A()
            if (r1 != 0) goto L37d
            if (r5 != r9) goto L386
        L37d:
            I.x0 r5 = new I.x0
            r1 = 2
            r5.<init>(r7, r1)
            r11.t(r5)
        L386:
            oi.a r5 = (p308oi.a) r5
            r1 = -1393948485(0xffffffffacea08bb, float:-6.6516493E-12)
            r14 = 0
            java.lang.Object r1 = J3.C.d(r1, r11, r14)
            if (r1 != r9) goto L39b
            Ua.C r1 = new Ua.C
            r7 = 0
            r1.<init>(r4, r7)
            r11.t(r1)
        L39b:
            oi.a r1 = (p308oi.a) r1
            r11.Y(r14)
            r4 = -1393947181(0xffffffffacea0dd3, float:-6.652215E-12)
            r11.P(r4)
            boolean r4 = r11.C(r8)
            java.lang.Object r7 = r11.A()
            if (r4 != 0) goto L3b2
            if (r7 != r9) goto L3bb
        L3b2:
            F7.c r7 = new F7.c
            r4 = 2
            r7.<init>(r8, r4)
            r11.t(r7)
        L3bb:
            oi.a r7 = (p308oi.a) r7
            r4 = -1393945889(0xffffffffacea12df, float:-6.652775E-12)
            r14 = 0
            java.lang.Object r4 = J3.C.d(r4, r11, r14)
            if (r4 != r9) goto L3d0
            I.A0 r4 = new I.A0
            r8 = 1
            r4.<init>(r6, r8)
            r11.t(r4)
        L3d0:
            oi.a r4 = (p308oi.a) r4
            r11.Y(r14)
            r9 = 0
            r10 = 0
            r12 = 199680(0x30c00, float:2.79811E-40)
            r13 = 384(0x180, float:5.38E-43)
            r8 = r0
            r6 = r7
            r7 = r4
            r4 = r5
            r5 = r1
            Ua.X.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L3e4:
            z0.S0 r0 = r11.a0()
            if (r0 == 0) goto L3f3
            Ua.D r1 = new Ua.D
            r2 = r21
            r1.<init>(r2)
            r0.f85921d = r1
        L3f3:
            return
        L3f4:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
