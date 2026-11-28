package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.T f22387a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<V0.C2558y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ua.X.a f22388a = null;

        static {
                Ua.X$a r0 = new Ua.X$a
                r0.<init>()
                Ua.X.a.f22388a = r0
                return
        }

        @Override // p308oi.a
        public final V0.C2558y invoke() {
                r2 = this;
                long r0 = V0.C2558y.f23310h
                V0.y r2 = new V0.y
                r2.<init>(r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.PlaylistEditBackgroundKt$PlaylistEditBackground$1$1", f = "PlaylistEditBackground.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f22389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f22390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f22391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22392d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22393e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22394f;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22395a = null;

            static {
                    Ta.c[] r0 = Ta.EnumC2378c.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Ta.c r1 = Ta.EnumC2378c.RUNNING     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Ta.c r1 = Ta.EnumC2378c.STOPPED     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Ua.X.b.a.f22395a = r0
                    return
            }
        }

        public b(p506z0.InterfaceC7000t0 r1, boolean r2, I.C1231c r3, I.C1231c r4, I.C1231c r5, kotlin.coroutines.Continuation r6) {
                r0 = this;
                r0.f22390b = r1
                r0.f22391c = r2
                r0.f22392d = r3
                r0.f22393e = r4
                r0.f22394f = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                Ua.X$b r0 = new Ua.X$b
                z0.t0 r1 = r7.f22390b
                boolean r2 = r7.f22391c
                I.c<java.lang.Float, I.o> r3 = r7.f22392d
                I.c<java.lang.Float, I.o> r4 = r7.f22393e
                I.c<java.lang.Float, I.o> r5 = r7.f22394f
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r0.f22389a = r8
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ua.X$b r0 = (Ua.X.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r11)
                java.lang.Object r11 = r10.f22389a
                Nj.G r11 = (Nj.G) r11
                z0.t0 r0 = r10.f22390b
                java.lang.Object r1 = r0.getValue()
                Ta.a r1 = (Ta.C2376a) r1
                Ta.c r1 = r1.f21257b
                java.util.Objects.toString(r1)
                boolean r1 = r10.f22391c
                if (r1 == 0) goto Lc8
                java.lang.Object r0 = r0.getValue()
                Ta.a r0 = (Ta.C2376a) r0
                Ta.c r0 = r0.f21257b
                int[] r1 = Ua.X.b.a.f22395a
                int r0 = r0.ordinal()
                r0 = r1[r0]
                r1 = 1
                java.lang.String r2 = "translationYAnimatable"
                java.lang.String r3 = "rotationAnimatable"
                java.lang.String r4 = "scaleAnimatable"
                java.lang.String r5 = "<this>"
                I.c<java.lang.Float, I.o> r6 = r10.f22394f
                I.c<java.lang.Float, I.o> r7 = r10.f22393e
                I.c<java.lang.Float, I.o> r10 = r10.f22392d
                r8 = 2
                if (r0 == r1) goto L7a
                if (r0 != r8) goto L74
                z0.T r0 = Ua.X.f22387a
                kotlin.jvm.internal.l.g(r11, r5)
                kotlin.jvm.internal.l.g(r10, r4)
                kotlin.jvm.internal.l.g(r7, r3)
                kotlin.jvm.internal.l.g(r6, r2)
                java.lang.Object r0 = r10.d()
                java.lang.Number r0 = (java.lang.Number) r0
                float r0 = r0.floatValue()
                L0.a.p(r10, r0, r11)
                java.lang.Object r10 = r6.d()
                java.lang.Number r10 = (java.lang.Number) r10
                float r10 = r10.floatValue()
                L0.a.p(r6, r10, r11)
                java.lang.Object r10 = r7.d()
                java.lang.Number r10 = (java.lang.Number) r10
                float r10 = r10.floatValue()
                L0.a.p(r7, r10, r11)
                goto Lc8
            L74:
                ai.n r10 = new ai.n
                r10.<init>()
                throw r10
            L7a:
                z0.T r0 = Ua.X.f22387a
                kotlin.jvm.internal.l.g(r11, r5)
                kotlin.jvm.internal.l.g(r10, r4)
                kotlin.jvm.internal.l.g(r7, r3)
                kotlin.jvm.internal.l.g(r6, r2)
                I.C r0 = I.D.f6597d
                r1 = 75000(0x124f8, float:1.05097E-40)
                r2 = 0
                I.R0 r3 = I.C1251m.f(r1, r2, r0, r8)
                I.h0 r4 = I.EnumC1242h0.Reverse
                r5 = 4
                I.M r3 = I.C1251m.a(r3, r4, r5)
                r9 = 1067030938(0x3f99999a, float:1.2)
                L0.a.o(r10, r9, r3, r11)
                com.apple.android.music.collection.mediaapi.viewmodel.j r10 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING
                if (r10 != 0) goto La6
                r10 = 1065353216(0x3f800000, float:1.0)
                goto La8
            La6:
                r10 = -1082130432(0xffffffffbf800000, float:-1.0)
            La8:
                float r1 = (float) r1
                r3 = 1070386381(0x3fcccccd, float:1.6)
                float r1 = r1 / r3
                int r1 = (int) r1
                I.w r3 = I.D.f6596c
                I.R0 r3 = I.C1251m.f(r1, r2, r3, r8)
                I.M r3 = I.C1251m.a(r3, r4, r5)
                L0.a.o(r6, r10, r3, r11)
                I.R0 r10 = I.C1251m.f(r1, r2, r0, r8)
                I.M r10 = I.C1251m.a(r10, r4, r5)
                r0 = 1135869952(0x43b40000, float:360.0)
                L0.a.o(r7, r0, r10, r11)
            Lc8:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<V0.C2558y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<V0.C2558y> f22396a;

        public c(p308oi.a<V0.C2558y> r1) {
                r0 = this;
                r0.<init>()
                r0.f22396a = r1
                return
        }

        @Override // p308oi.a
        public final V0.C2558y invoke() {
                r4 = this;
                oi.a<V0.y> r4 = r4.f22396a
                java.lang.Object r0 = r4.invoke()
                V0.y r0 = (V0.C2558y) r0
                long r0 = r0.f23313a
                long r2 = V0.C2558y.f23310h
                boolean r0 = V0.C2558y.c(r0, r2)
                if (r0 == 0) goto L15
                long r0 = V0.C2558y.f23305c
                goto L1d
            L15:
                java.lang.Object r4 = r4.invoke()
                V0.y r4 = (V0.C2558y) r4
                long r0 = r4.f23313a
            L1d:
                V0.y r4 = new V0.y
                r4.<init>(r0)
                return r4
        }
    }

    static {
            Ua.N r0 = new Ua.N
            r1 = 0
            r0.<init>(r1)
            z0.T r1 = new z0.T
            r1.<init>(r0)
            Ua.X.f22387a = r1
            return
    }

    public static final void a(p308oi.a<V0.C2558y> r21, p308oi.a<android.graphics.Bitmap> r22, p308oi.a<java.lang.Float> r23, p308oi.a<java.lang.Float> r24, p308oi.a<java.lang.Float> r25, p308oi.a<java.lang.Float> r26, float r27, int r28, int r29, p506z0.InterfaceC6988n r30, int r31, int r32) {
            r1 = r21
            r2 = r22
            r7 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r10 = r31
            r11 = r32
            java.lang.String r0 = "color"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "artwork"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "blackScrimAlpha"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "rotation"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "scale"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "translationY"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = -1627946706(0xffffffff9ef7812e, float:-2.620557E-20)
            r3 = r30
            z0.q r12 = r3.i(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L46
            boolean r0 = r12.C(r1)
            if (r0 == 0) goto L43
            r0 = 4
            goto L44
        L43:
            r0 = 2
        L44:
            r0 = r0 | r10
            goto L47
        L46:
            r0 = r10
        L47:
            r8 = r10 & 48
            if (r8 != 0) goto L57
            boolean r8 = r12.C(r2)
            if (r8 == 0) goto L54
            r8 = 32
            goto L56
        L54:
            r8 = 16
        L56:
            r0 = r0 | r8
        L57:
            r8 = r10 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L67
            boolean r8 = r12.C(r7)
            if (r8 == 0) goto L64
            r8 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r8 = 128(0x80, float:1.8E-43)
        L66:
            r0 = r0 | r8
        L67:
            r8 = r10 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L77
            boolean r8 = r12.C(r4)
            if (r8 == 0) goto L74
            r8 = 2048(0x800, float:2.87E-42)
            goto L76
        L74:
            r8 = 1024(0x400, float:1.435E-42)
        L76:
            r0 = r0 | r8
        L77:
            r8 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L87
            boolean r8 = r12.C(r5)
            if (r8 == 0) goto L84
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L86
        L84:
            r8 = 8192(0x2000, float:1.148E-41)
        L86:
            r0 = r0 | r8
        L87:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r10
            if (r8 != 0) goto L98
            boolean r8 = r12.C(r6)
            if (r8 == 0) goto L95
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L97
        L95:
            r8 = 65536(0x10000, float:9.1835E-41)
        L97:
            r0 = r0 | r8
        L98:
            r8 = r11 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r8 == 0) goto La3
            r0 = r0 | r16
            r14 = r27
            goto Lb6
        La3:
            r16 = r10 & r16
            r14 = r27
            if (r16 != 0) goto Lb6
            boolean r17 = r12.d(r14)
            if (r17 == 0) goto Lb2
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Lb4
        Lb2:
            r17 = 524288(0x80000, float:7.34684E-40)
        Lb4:
            r0 = r0 | r17
        Lb6:
            r15 = r11 & 256(0x100, float:3.59E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r15 == 0) goto Lc1
            r0 = r0 | r18
            r3 = r29
            goto Ld4
        Lc1:
            r18 = r10 & r18
            r3 = r29
            if (r18 != 0) goto Ld4
            boolean r19 = r12.e(r3)
            if (r19 == 0) goto Ld0
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto Ld2
        Ld0:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        Ld2:
            r0 = r0 | r19
        Ld4:
            r19 = 34153619(0x2092493, float:1.0075667E-37)
            r9 = r0 & r19
            r13 = 34153618(0x2092492, float:1.0075666E-37)
            if (r9 != r13) goto Lef
            boolean r9 = r12.j()
            if (r9 != 0) goto Le5
            goto Lef
        Le5:
            r12.I()
            r8 = r28
            r9 = r3
            r4 = r12
            r7 = r14
            goto L24d
        Lef:
            if (r8 == 0) goto Lf4
            r8 = 1075838976(0x40200000, float:2.5)
            goto Lf5
        Lf4:
            r8 = r14
        Lf5:
            if (r15 == 0) goto Lf9
            r3 = 25
        Lf9:
            androidx.lifecycle.g0 r9 = p393t3.a.a(r12)
            if (r9 == 0) goto L26b
            boolean r13 = r9 instanceof androidx.lifecycle.InterfaceC2919q
            if (r13 == 0) goto L10b
            r13 = r9
            androidx.lifecycle.q r13 = (androidx.lifecycle.InterfaceC2919q) r13
            s3.a r13 = r13.getDefaultViewModelCreationExtras()
            goto L10d
        L10b:
            s3.a$a r13 = p374s3.a.C0822a.f75177b
        L10d:
            kotlin.jvm.internal.H r14 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r15 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r14 = r14.b(r15)
            androidx.lifecycle.b0 r9 = p393t3.b.a(r14, r9, r13, r12)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r9
            Qj.x0 r9 = r9.getCpuLoadState()
            z0.t0 r9 = C4.f.c(r9, r12)
            O0.i$a r13 = O0.i.a.f14365a
            r14 = 1065353216(0x3f800000, float:1.0)
            O0.i r15 = S.C2062f1.d(r13, r14)
            O0.e r14 = O0.c.a.f14339a
            r10 = 0
            m1.a0 r14 = S.C2076l.d(r14, r10)
            long r10 = r12.f86140T
            int r10 = java.lang.Long.hashCode(r10)
            z0.J0 r11 = r12.T()
            O0.i r15 = O0.h.c(r15, r12)
            o1.g$a r20 = p291o1.InterfaceC5563g.f66765I
            r20.getClass()
            o1.E$a r1 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r2 = r12.f86139S
            if (r2 == 0) goto L152
            r12.H(r1)
            goto L155
        L152:
            r12.r()
        L155:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r14, r1, r12)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r1, r12)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r10)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r12, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r12, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r15, r1, r12)
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r10 = S.C2062f1.d(r13, r1)
            r1 = 2024862585(0x78b0f379, float:2.8711952E34)
            r12.P(r1)
            r1 = 3670016(0x380000, float:5.142788E-39)
            r1 = r1 & r0
            r2 = 1048576(0x100000, float:1.469368E-39)
            if (r1 != r2) goto L187
            r2 = 1
            goto L188
        L187:
            r2 = 0
        L188:
            boolean r13 = r12.O(r9)
            r2 = r2 | r13
            r13 = 234881024(0xe000000, float:1.5777218E-30)
            r13 = r13 & r0
            r14 = 67108864(0x4000000, float:1.5046328E-36)
            if (r13 != r14) goto L196
            r14 = 1
            goto L197
        L196:
            r14 = 0
        L197:
            r2 = r2 | r14
            java.lang.Object r14 = r12.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto L1a2
            if (r14 != r15) goto L1aa
        L1a2:
            Ua.W r14 = new Ua.W
            r14.<init>(r8, r3, r9)
            r12.t(r14)
        L1aa:
            oi.l r14 = (p308oi.l) r14
            r2 = 0
            r12.Y(r2)
            r2 = 2024873564(0x78b11e5c, float:2.8739135E34)
            r12.P(r2)
            r2 = r0 & 14
            r11 = 4
            if (r2 != r11) goto L1bd
            r2 = 1
            goto L1be
        L1bd:
            r2 = 0
        L1be:
            r11 = r0 & 112(0x70, float:1.57E-43)
            r29 = r2
            r2 = 32
            if (r11 != r2) goto L1c8
            r2 = 1
            goto L1c9
        L1c8:
            r2 = 0
        L1c9:
            r2 = r29 | r2
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r0
            r29 = r2
            r2 = 16384(0x4000, float:2.2959E-41)
            if (r11 != r2) goto L1d7
            r2 = 1
            goto L1d8
        L1d7:
            r2 = 0
        L1d8:
            r2 = r29 | r2
            r11 = r0 & 7168(0x1c00, float:1.0045E-41)
            r29 = r2
            r2 = 2048(0x800, float:2.87E-42)
            if (r11 != r2) goto L1e4
            r2 = 1
            goto L1e5
        L1e4:
            r2 = 0
        L1e5:
            r2 = r29 | r2
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r0
            r29 = r2
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r11 != r2) goto L1f2
            r2 = 1
            goto L1f3
        L1f2:
            r2 = 0
        L1f3:
            r2 = r29 | r2
            r11 = 1048576(0x100000, float:1.469368E-39)
            if (r1 != r11) goto L1fb
            r1 = 1
            goto L1fc
        L1fb:
            r1 = 0
        L1fc:
            r1 = r1 | r2
            boolean r2 = r12.O(r9)
            r1 = r1 | r2
            r0 = r0 & 896(0x380, float:1.256E-42)
            r2 = 256(0x100, float:3.59E-43)
            if (r0 != r2) goto L20a
            r2 = 1
            goto L20b
        L20a:
            r2 = 0
        L20b:
            r0 = r1 | r2
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            if (r13 != r1) goto L213
            r2 = 1
            goto L214
        L213:
            r2 = 0
        L214:
            r0 = r0 | r2
            java.lang.Object r1 = r12.A()
            if (r0 != 0) goto L220
            if (r1 != r15) goto L21e
            goto L220
        L21e:
            r7 = r3
            goto L234
        L220:
            Ua.O r0 = new Ua.O
            r1 = r8
            r8 = r3
            r3 = r5
            r5 = r6
            r6 = r1
            r1 = r21
            r2 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r7 = r8
            r8 = r6
            r12.t(r0)
            r1 = r0
        L234:
            r3 = r1
            oi.l r3 = (p308oi.l) r3
            r2 = 0
            r12.Y(r2)
            r5 = 48
            r6 = 0
            r2 = r10
            r4 = r12
            r1 = r14
            R1.e.b(r1, r2, r3, r4, r5, r6)
            r0 = 1
            r4.Y(r0)
            r0 = 24
            r9 = r7
            r7 = r8
            r8 = r0
        L24d:
            z0.S0 r12 = r4.a0()
            if (r12 == 0) goto L26a
            Ua.P r0 = new Ua.P
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r10 = r31
            r11 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L26a:
            return
        L26b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }

    public static final void b(p308oi.a r14, p308oi.a r15, H0.h r16, p506z0.InterfaceC6988n r17, int r18) {
            java.lang.String r0 = "artworkUrl"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "firstColor"
            kotlin.jvm.internal.l.g(r15, r0)
            r0 = 1764169487(0x6927170f, float:1.2624969E25)
            r1 = r17
            z0.q r7 = r1.i(r0)
            boolean r0 = r7.C(r14)
            r1 = 4
            if (r0 == 0) goto L1c
            r0 = r1
            goto L1d
        L1c:
            r0 = 2
        L1d:
            r0 = r18 | r0
            boolean r3 = r7.C(r15)
            r4 = 32
            if (r3 == 0) goto L29
            r3 = r4
            goto L2b
        L29:
            r3 = 16
        L2b:
            r0 = r0 | r3
            r3 = r0 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r3 != r5) goto L40
            boolean r3 = r7.j()
            if (r3 != 0) goto L39
            goto L40
        L39:
            r7.I()
            r4 = r16
            goto L125
        L40:
            z0.E1 r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r3 = r7.y(r3)
            android.content.Context r3 = (android.content.Context) r3
            android.content.res.Resources r5 = r3.getResources()
            android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
            int r6 = r5.heightPixels
            int r5 = r5.widthPixels
            int r5 = java.lang.Math.max(r5, r6)
            r6 = 1255679266(0x4ad82522, float:7082641.0)
            r7.P(r6)
            java.lang.Object r6 = r7.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r8) goto L82
            java.lang.Object r6 = r15.invoke()
            V0.y r6 = (V0.C2558y) r6
            long r9 = r6.f23313a
            int r6 = F3.m.L(r9)
            android.graphics.drawable.ColorDrawable r9 = new android.graphics.drawable.ColorDrawable
            r9.<init>(r6)
            android.graphics.Bitmap r6 = p292o2.b.b(r9, r5, r5, r1)
            z0.C0 r6 = C4.f.h(r6)
            r7.t(r6)
        L82:
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            r9 = 0
            r7.Y(r9)
            java.lang.Object r10 = r14.invoke()
            r11 = 1255684255(0x4ad8389f, float:7085135.5)
            r7.P(r11)
            boolean r11 = r7.C(r3)
            r12 = r0 & 14
            r13 = 1
            if (r12 != r1) goto L9d
            r1 = r13
            goto L9e
        L9d:
            r1 = r9
        L9e:
            r1 = r1 | r11
            boolean r11 = r7.e(r5)
            r1 = r1 | r11
            r0 = r0 & 112(0x70, float:1.57E-43)
            if (r0 != r4) goto Laa
            r0 = r13
            goto Lab
        Laa:
            r0 = r9
        Lab:
            r0 = r0 | r1
            java.lang.Object r1 = r7.A()
            if (r0 != 0) goto Lb8
            if (r1 != r8) goto Lb5
            goto Lb8
        Lb5:
            r0 = r1
            r5 = r6
            goto Lc6
        Lb8:
            Ua.Y r0 = new Ua.Y
            r1 = r3
            r3 = r5
            r5 = r6
            r6 = 0
            r2 = r14
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.t(r0)
        Lc6:
            oi.p r0 = (p308oi.p) r0
            r7.Y(r9)
            p506z0.V.g(r10, r0, r7)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r3 = 1255716679(0x4ad8b747, float:7101347.5)
            r7.P(r3)
            java.lang.Object r3 = r7.A()
            if (r3 != r8) goto Le5
            S.M0 r3 = new S.M0
            r4 = 3
            r3.<init>(r5, r4)
            r7.t(r3)
        Le5:
            oi.l r3 = (p308oi.l) r3
            r7.Y(r9)
            p506z0.V.c(r0, r3, r7)
            r0 = 1255722862(0x4ad8cf6e, float:7104439.0)
            r7.P(r0)
            java.lang.Object r0 = r7.A()
            if (r0 != r8) goto L102
            Ua.U r0 = new Ua.U
            r3 = 0
            r0.<init>(r5, r3)
            r7.t(r0)
        L102:
            oi.a r0 = (p308oi.a) r0
            r7.Y(r9)
            Ua.c r3 = new Ua.c
            r3.<init>(r14, r15, r0)
            z0.T r0 = Ua.X.f22387a
            z0.P0 r0 = r0.b(r3)
            Ua.Z r3 = new Ua.Z
            r4 = r16
            r3.<init>(r4)
            r5 = -950727729(0xffffffffc7550bcf, float:-54539.81)
            H0.h r3 = H0.i.c(r5, r13, r3, r7)
            r5 = 56
            p506z0.F.a(r0, r3, r7, r5)
        L125:
            z0.S0 r6 = r7.a0()
            if (r6 == 0) goto L138
            Ua.V r0 = new Ua.V
            r5 = 0
            r1 = r14
            r2 = r15
            r3 = r4
            r4 = r18
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L138:
            return
    }

    public static final void c(p308oi.a<V0.C2558y> r19, p308oi.a<android.graphics.Bitmap> r20, boolean r21, p506z0.InterfaceC6988n r22, int r23, int r24) {
            r1 = r19
            r2 = r20
            r0 = r23
            java.lang.String r3 = "firstColor"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "artwork"
            kotlin.jvm.internal.l.g(r2, r3)
            r3 = 1486136703(0x5894a57f, float:1.3075082E15)
            r4 = r22
            z0.q r11 = r4.i(r3)
            boolean r3 = r11.C(r1)
            if (r3 == 0) goto L21
            r3 = 4
            goto L22
        L21:
            r3 = 2
        L22:
            r3 = r3 | r0
            boolean r5 = r11.C(r2)
            if (r5 == 0) goto L2c
            r5 = 32
            goto L2e
        L2c:
            r5 = 16
        L2e:
            r3 = r3 | r5
            r5 = r24 & 4
            r6 = 256(0x100, float:3.59E-43)
            if (r5 == 0) goto L3a
            r3 = r3 | 384(0x180, float:5.38E-43)
        L37:
            r7 = r21
            goto L4b
        L3a:
            r7 = r0 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L37
            r7 = r21
            boolean r8 = r11.c(r7)
            if (r8 == 0) goto L48
            r8 = r6
            goto L4a
        L48:
            r8 = 128(0x80, float:1.8E-43)
        L4a:
            r3 = r3 | r8
        L4b:
            r8 = r3 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r8 != r9) goto L5e
            boolean r8 = r11.j()
            if (r8 != 0) goto L58
            goto L5e
        L58:
            r11.I()
            r3 = r7
            goto L1b8
        L5e:
            if (r5 == 0) goto L62
            r14 = 1
            goto L63
        L62:
            r14 = r7
        L63:
            Ta.s r5 = Ta.C2393s.f21386a
            r5.getClass()
            Qj.l0 r5 = Ta.C2393s.f21393h
            z0.t0 r13 = C4.f.c(r5, r11)
            r5 = -1403940844(0xffffffffac519014, float:-2.9780666E-12)
            r11.P(r5)
            java.lang.Object r5 = r11.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r7) goto L85
            r5 = 1065353216(0x3f800000, float:1.0)
            I.c r5 = I.C1235e.a(r5)
            r11.t(r5)
        L85:
            r15 = r5
            I.c r15 = (I.C1231c) r15
            r5 = 0
            r9 = -1403939340(0xffffffffac5195f4, float:-2.9783927E-12)
            java.lang.Object r9 = J3.C.d(r9, r11, r5)
            r10 = 0
            if (r9 != r7) goto L9a
            I.c r9 = I.C1235e.a(r10)
            r11.t(r9)
        L9a:
            I.c r9 = (I.C1231c) r9
            r12 = -1403937708(0xffffffffac519c54, float:-2.9787466E-12)
            java.lang.Object r12 = J3.C.d(r12, r11, r5)
            if (r12 != r7) goto Lac
            I.c r12 = I.C1235e.a(r10)
            r11.t(r12)
        Lac:
            I.c r12 = (I.C1231c) r12
            r11.Y(r5)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r14)
            java.lang.Object r16 = r13.getValue()
            r8 = r16
            Ta.a r8 = (Ta.C2376a) r8
            Ta.c r8 = r8.f21257b
            r4 = -1403933691(0xffffffffac51ac05, float:-2.9796176E-12)
            r11.P(r4)
            boolean r4 = r11.O(r13)
            r5 = r3 & 896(0x380, float:1.256E-42)
            if (r5 != r6) goto Lcf
            r5 = 1
            goto Ld0
        Lcf:
            r5 = 0
        Ld0:
            r4 = r4 | r5
            boolean r5 = r11.C(r15)
            r4 = r4 | r5
            boolean r5 = r11.C(r9)
            r4 = r4 | r5
            boolean r5 = r11.C(r12)
            r4 = r4 | r5
            java.lang.Object r5 = r11.A()
            if (r4 != 0) goto Le8
            if (r5 != r7) goto Leb
        Le8:
            r17 = r12
            goto Led
        Leb:
            r4 = r12
            goto Lfc
        Led:
            Ua.X$b r12 = new Ua.X$b
            r18 = 0
            r16 = r9
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r4 = r17
            r11.t(r12)
            r5 = r12
        Lfc:
            oi.p r5 = (p308oi.p) r5
            r6 = 0
            r11.Y(r6)
            p506z0.V.f(r10, r8, r5, r11)
            r5 = -1403905184(0xffffffffac521b60, float:-2.985799E-12)
            r11.P(r5)
            r5 = r3 & 14
            r6 = 4
            if (r5 != r6) goto L112
            r8 = 1
            goto L113
        L112:
            r8 = 0
        L113:
            java.lang.Object r5 = r11.A()
            if (r8 != 0) goto L11b
            if (r5 != r7) goto L123
        L11b:
            Ua.X$c r5 = new Ua.X$c
            r5.<init>(r1)
            r11.t(r5)
        L123:
            oi.a r5 = (p308oi.a) r5
            r6 = -1403897380(0xffffffffac5239dc, float:-2.9874913E-12)
            r8 = 0
            java.lang.Object r6 = J3.C.d(r6, r11, r8)
            if (r6 != r7) goto L138
            Ua.S r6 = new Ua.S
            r8 = 0
            r6.<init>(r8)
            r11.t(r6)
        L138:
            oi.a r6 = (p308oi.a) r6
            r8 = 0
            r11.Y(r8)
            r8 = -1403901429(0xffffffffac522a0b, float:-2.9866133E-12)
            r11.P(r8)
            boolean r8 = r11.C(r9)
            java.lang.Object r10 = r11.A()
            if (r8 != 0) goto L150
            if (r10 != r7) goto L159
        L150:
            O4.z r10 = new O4.z
            r8 = 2
            r10.<init>(r9, r8)
            r11.t(r10)
        L159:
            oi.a r10 = (p308oi.a) r10
            r8 = 0
            r11.Y(r8)
            r8 = -1403900280(0xffffffffac522e88, float:-2.9868625E-12)
            r11.P(r8)
            boolean r8 = r11.C(r15)
            java.lang.Object r9 = r11.A()
            if (r8 != 0) goto L171
            if (r9 != r7) goto L17a
        L171:
            O4.A r9 = new O4.A
            r8 = 1
            r9.<init>(r15, r8)
            r11.t(r9)
        L17a:
            oi.a r9 = (p308oi.a) r9
            r8 = 0
            r11.Y(r8)
            r8 = -1403898993(0xffffffffac52338f, float:-2.9871416E-12)
            r11.P(r8)
            boolean r8 = r11.C(r4)
            java.lang.Object r12 = r11.A()
            if (r8 != 0) goto L192
            if (r12 != r7) goto L19b
        L192:
            O4.B r12 = new O4.B
            r7 = 2
            r12.<init>(r4, r7)
            r11.t(r12)
        L19b:
            r7 = r12
            oi.a r7 = (p308oi.a) r7
            r8 = 0
            r11.Y(r8)
            r3 = r3 & 112(0x70, float:1.57E-43)
            r4 = 100663680(0x6000180, float:2.4075226E-35)
            r12 = r3 | r4
            r4 = r6
            r6 = r9
            r9 = 0
            r2 = r5
            r5 = r10
            r10 = 6
            r8 = 0
            r13 = 192(0xc0, float:2.69E-43)
            r3 = r20
            a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r3 = r14
        L1b8:
            z0.S0 r6 = r11.a0()
            if (r6 == 0) goto L1cb
            Ua.T r0 = new Ua.T
            r2 = r20
            r4 = r23
            r5 = r24
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L1cb:
            return
    }

    public static final java.lang.Object d(p178i6.g r4, int r5, android.graphics.Bitmap.Config r6, int r7, long r8, p150gi.c r10) {
            boolean r0 = r10 instanceof Ua.b0
            if (r0 == 0) goto L13
            r0 = r10
            Ua.b0 r0 = (Ua.b0) r0
            int r1 = r0.f22418f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f22418f = r1
            goto L18
        L13:
            Ua.b0 r0 = new Ua.b0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f22417e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f22418f
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            long r8 = r0.f22416d
            int r7 = r0.f22414b
            int r5 = r0.f22413a
            android.graphics.Bitmap$Config r6 = r0.f22415c
            p020ai.r.b(r10)
            goto L4f
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            p020ai.r.b(r10)
            X5.g r10 = com.apple.android.music.common.coil.f.a()
            r0.f22415c = r6
            r0.f22413a = r5
            r0.f22414b = r7
            r0.f22416d = r8
            r0.f22418f = r3
            java.lang.Object r10 = r10.b(r4, r0)
            if (r10 != r1) goto L4f
            return r1
        L4f:
            i6.h r10 = (p178i6.h) r10
            android.graphics.drawable.Drawable r4 = r10.a()
            if (r4 != 0) goto L61
            int r4 = F3.m.L(r8)
            android.graphics.drawable.ColorDrawable r8 = new android.graphics.drawable.ColorDrawable
            r8.<init>(r4)
            r4 = r8
        L61:
            int r5 = r5 / r7
            int r7 = java.lang.Math.max(r3, r5)
            int r5 = java.lang.Math.max(r3, r5)
            android.graphics.Bitmap r4 = p292o2.b.a(r4, r7, r5, r6)
            return r4
    }
}
