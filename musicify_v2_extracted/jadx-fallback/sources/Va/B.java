package Va;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1", f = "MetalShaderRefinementBubble.kt", l = {122, 124}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f23534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f23535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f23536d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f23537e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<O1.f, I.C1255o> f23538f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.util.List<O1.f> f23539g;

        /* JADX INFO: renamed from: Va.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1$1", f = "MetalShaderRefinementBubble.kt", l = {93}, m = "invokeSuspend")
        public static final class C0245a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23540a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<O1.f, I.C1255o> f23541b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ java.util.List<O1.f> f23542c;

            public C0245a(I.C1231c<O1.f, I.C1255o> r1, java.util.List<O1.f> r2, kotlin.coroutines.Continuation<? super Va.B.a.C0245a> r3) {
                    r0 = this;
                    r0.f23541b = r1
                    r0.f23542c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    Va.B$a$a r2 = new Va.B$a$a
                    I.c<O1.f, I.o> r0 = r1.f23541b
                    java.util.List<O1.f> r1 = r1.f23542c
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Va.B$a$a r0 = (Va.B.a.C0245a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f23540a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L29
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    java.util.List<O1.f> r4 = r3.f23542c
                    java.lang.Object r4 = p042bi.v.b0(r4)
                    r3.f23540a = r2
                    I.c<O1.f, I.o> r1 = r3.f23541b
                    java.lang.Object r3 = r1.e(r4, r3)
                    if (r3 != r0) goto L29
                    return r0
                L29:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1$2", f = "MetalShaderRefinementBubble.kt", l = {129}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23543a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<O1.f, I.C1255o> f23544b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ java.util.List<O1.f> f23545c;

            public b(I.C1231c<O1.f, I.C1255o> r1, java.util.List<O1.f> r2, kotlin.coroutines.Continuation<? super Va.B.a.b> r3) {
                    r0 = this;
                    r0.f23544b = r1
                    r0.f23545c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    Va.B$a$b r2 = new Va.B$a$b
                    I.c<O1.f, I.o> r0 = r1.f23544b
                    java.util.List<O1.f> r1 = r1.f23545c
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Va.B$a$b r0 = (Va.B.a.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f23543a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L29
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    java.util.List<O1.f> r4 = r3.f23545c
                    java.lang.Object r4 = p042bi.v.b0(r4)
                    r3.f23543a = r2
                    I.c<O1.f, I.o> r1 = r3.f23544b
                    java.lang.Object r3 = r1.e(r4, r3)
                    if (r3 != r0) goto L29
                    return r0
                L29:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderRefinementBubbleKt$MetalShaderRefinementBubble$1$1$jobs$1", f = "MetalShaderRefinementBubble.kt", l = {115}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23546a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<O1.f, I.C1255o> f23547b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ java.util.List<O1.f> f23548c;

            public c(I.C1231c<O1.f, I.C1255o> r1, java.util.List<O1.f> r2, kotlin.coroutines.Continuation<? super Va.B.a.c> r3) {
                    r0 = this;
                    r0.f23547b = r1
                    r0.f23548c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    Va.B$a$c r2 = new Va.B$a$c
                    I.c<O1.f, I.o> r0 = r1.f23547b
                    java.util.List<O1.f> r1 = r1.f23548c
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Va.B$a$c r0 = (Va.B.a.c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                    r9 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r9.f23546a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r10)
                    goto L37
                Ld:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L15:
                    p020ai.r.b(r10)
                    java.util.List<O1.f> r10 = r9.f23548c
                    java.lang.Object r4 = p042bi.v.l0(r10)
                    I.C r10 = I.D.f6597d
                    r1 = 2400(0x960, float:3.363E-42)
                    r3 = 0
                    r5 = 2
                    I.R0 r5 = I.C1251m.f(r1, r3, r10, r5)
                    r9.f23546a = r2
                    r6 = 0
                    r8 = 12
                    I.c<O1.f, I.o> r3 = r9.f23547b
                    r7 = r9
                    java.lang.Object r9 = I.C1231c.c(r3, r4, r5, r6, r7, r8)
                    if (r9 != r0) goto L37
                    return r0
                L37:
                    kotlin.Unit r9 = kotlin.Unit.f62964a
                    return r9
            }
        }

        public a(boolean r1, I.C1231c<java.lang.Float, I.C1255o> r2, I.C1231c<java.lang.Float, I.C1255o> r3, I.C1231c<O1.f, I.C1255o> r4, java.util.List<O1.f> r5, kotlin.coroutines.Continuation<? super Va.B.a> r6) {
                r0 = this;
                r0.f23535c = r1
                r0.f23536d = r2
                r0.f23537e = r3
                r0.f23538f = r4
                r0.f23539g = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                Va.B$a r0 = new Va.B$a
                I.c<O1.f, I.o> r4 = r7.f23538f
                java.util.List<O1.f> r5 = r7.f23539g
                boolean r1 = r7.f23535c
                I.c<java.lang.Float, I.o> r2 = r7.f23536d
                I.c<java.lang.Float, I.o> r3 = r7.f23537e
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r0.f23534b = r8
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Va.B$a r0 = (Va.B.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                r18 = this;
                r0 = r18
                r1 = 0
                r2 = 3
                r3 = 1
                r4 = 2
                fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
                int r6 = r0.f23533a
                if (r6 == 0) goto L24
                if (r6 == r3) goto L1d
                if (r6 != r4) goto L15
                p020ai.r.b(r19)
                goto Le5
            L15:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1d:
                p020ai.r.b(r19)
                r16 = r4
                goto Lbd
            L24:
                p020ai.r.b(r19)
                java.lang.Object r6 = r0.f23534b
                Nj.G r6 = (Nj.G) r6
                java.util.List<O1.f> r7 = r0.f23539g
                r8 = 0
                boolean r9 = r0.f23535c
                r10 = 0
                I.c<O1.f, I.o> r11 = r0.f23538f
                I.c<java.lang.Float, I.o> r12 = r0.f23537e
                I.c<java.lang.Float, I.o> r13 = r0.f23536d
                if (r9 == 0) goto Lca
                L0.a.p(r13, r10, r6)
                java.util.List<java.lang.Float> r9 = Ta.l0.f21331a
                java.lang.Object r10 = p042bi.v.b0(r9)
                java.lang.Number r10 = (java.lang.Number) r10
                float r10 = r10.floatValue()
                L0.a.p(r12, r10, r6)
                Va.B$a$a r10 = new Va.B$a$a
                r10.<init>(r11, r7, r8)
                Nj.C1699g.c(r6, r8, r8, r10, r2)
                I.w r10 = I.D.f6594a
                r14 = 2400(0x960, float:3.363E-42)
                I.R0 r10 = I.C1251m.f(r14, r1, r10, r4)
                r15 = 1065353216(0x3f800000, float:1.0)
                Nj.J0 r10 = L0.a.o(r13, r15, r10, r6)
                java.lang.Object r13 = p042bi.v.l0(r9)
                java.lang.Number r13 = (java.lang.Number) r13
                float r13 = r13.floatValue()
                java.lang.Object r15 = p042bi.v.b0(r9)
                r16 = r4
                java.lang.Object r4 = r9.get(r3)
                java.lang.Object r9 = p042bi.v.l0(r9)
                r17 = r3
                I.X r3 = new I.X
                I.X$b r2 = new I.X$b
                r2.<init>()
                r2.f6689a = r14
                r2.b(r1, r15)
                r15 = 800(0x320, float:1.121E-42)
                r2.b(r15, r4)
                r2.b(r14, r9)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                r3.<init>(r2)
                Nj.J0 r2 = L0.a.o(r12, r13, r3, r6)
                Va.B$a$c r3 = new Va.B$a$c
                r3.<init>(r11, r7, r8)
                r4 = 3
                Nj.J0 r3 = Nj.C1699g.c(r6, r8, r8, r3, r4)
                Nj.r0[] r4 = new Nj.InterfaceC1721r0[r4]
                r4[r1] = r10
                r4[r17] = r2
                r4[r16] = r3
                java.util.List r1 = p042bi.o.t(r4)
                Ta.s r2 = Ta.C2393s.f21386a
                Ta.g r3 = Ta.EnumC2382g.REFINEMENT
                r4 = r17
                r0.f23533a = r4
                java.lang.Object r1 = r2.b(r3, r1, r0)
                if (r1 != r5) goto Lbd
                goto Lc9
            Lbd:
                Ta.s r1 = Ta.C2393s.f21386a
                r2 = r16
                r0.f23533a = r2
                java.lang.Object r0 = r1.c(r0)
                if (r0 != r5) goto Le5
            Lc9:
                return r5
            Lca:
                L0.a.p(r13, r10, r6)
                java.util.List<java.lang.Float> r0 = Ta.l0.f21331a
                java.lang.Object r0 = p042bi.v.b0(r0)
                java.lang.Number r0 = (java.lang.Number) r0
                float r0 = r0.floatValue()
                L0.a.p(r12, r0, r6)
                Va.B$a$b r0 = new Va.B$a$b
                r0.<init>(r11, r7, r8)
                r4 = 3
                Nj.C1699g.c(r6, r8, r8, r0, r4)
            Le5:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(p308oi.a<java.lang.Float> r18, p308oi.a<java.lang.Float> r19, float r20, p308oi.a<java.lang.Float> r21, p506z0.InterfaceC6988n r22, int r23) {
            java.lang.String r0 = "mainSheetContainerWidth"
            r2 = r18
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "mainSheetContainerHeight"
            r3 = r19
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "lazyColumnTopY"
            r5 = r21
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = -75235683(0xfffffffffb83fe9d, float:-1.3707101E36)
            r1 = r22
            z0.q r10 = r1.i(r0)
            r4 = r20
            boolean r0 = r10.d(r4)
            if (r0 == 0) goto L29
            r0 = 256(0x100, float:3.59E-43)
            goto L2b
        L29:
            r0 = 128(0x80, float:1.8E-43)
        L2b:
            r0 = r23 | r0
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r1 != r6) goto L3f
            boolean r1 = r10.j()
            if (r1 != 0) goto L3a
            goto L3f
        L3a:
            r10.I()
            goto L1a2
        L3f:
            float r1 = Ta.l0.f21333c
            O1.f r6 = new O1.f
            r6.<init>(r1)
            float r1 = Ta.l0.f21334d
            O1.f r7 = new O1.f
            r7.<init>(r1)
            O1.f[] r1 = new O1.f[]{r6, r7}
            java.util.List r1 = p042bi.o.t(r1)
            r6 = -1091797999(0xffffffffbeec7c11, float:-0.46188405)
            r10.P(r6)
            java.lang.Object r6 = r10.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r7) goto L74
            I.c r6 = new I.c
            java.lang.Object r8 = p042bi.v.b0(r1)
            I.T0 r9 = I.i1.f6770c
            r11 = 12
            r12 = 0
            r6.<init>(r8, r9, r12, r11)
            r10.t(r6)
        L74:
            r15 = r6
            I.c r15 = (I.C1231c) r15
            r6 = 0
            r8 = -1091795136(0xffffffffbeec8740, float:-0.46196938)
            java.lang.Object r8 = J3.C.d(r8, r10, r6)
            if (r8 != r7) goto L94
            java.util.List<java.lang.Float> r8 = Ta.l0.f21331a
            java.lang.Object r8 = p042bi.v.b0(r8)
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            I.c r8 = I.C1235e.a(r8)
            r10.t(r8)
        L94:
            r14 = r8
            I.c r14 = (I.C1231c) r14
            r8 = -1091792842(0xffffffffbeec9036, float:-0.46203774)
            java.lang.Object r8 = J3.C.d(r8, r10, r6)
            if (r8 != r7) goto La8
            r8 = 0
            I.c r8 = I.C1235e.a(r8)
            r10.t(r8)
        La8:
            r13 = r8
            I.c r13 = (I.C1231c) r13
            r10.Y(r6)
            Ta.s r8 = Ta.C2393s.f21386a
            r8.getClass()
            Qj.l0 r8 = Ta.C2393s.f21389d
            z0.t0 r8 = C4.f.c(r8, r10)
            java.lang.Object r9 = r8.getValue()
            Ta.a r9 = (Ta.C2376a) r9
            java.lang.Enum r9 = r9.f21256a
            Ta.g r11 = Ta.EnumC2382g.REFINEMENT
            r12 = 1
            if (r9 != r11) goto Ld4
            java.lang.Object r8 = r8.getValue()
            Ta.a r8 = (Ta.C2376a) r8
            Ta.c r8 = r8.f21257b
            Ta.c r9 = Ta.EnumC2378c.RUNNING
            if (r8 != r9) goto Ld4
            r8 = r12
            goto Ld6
        Ld4:
            r8 = r12
            r12 = r6
        Ld6:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r12)
            r11 = -1091780150(0xffffffffbeecc1ca, float:-0.462416)
            r10.P(r11)
            boolean r11 = r10.c(r12)
            boolean r16 = r10.C(r13)
            r11 = r11 | r16
            boolean r16 = r10.C(r14)
            r11 = r11 | r16
            boolean r16 = r10.C(r15)
            r11 = r11 | r16
            boolean r16 = r10.O(r1)
            r11 = r11 | r16
            java.lang.Object r8 = r10.A()
            if (r11 != 0) goto L108
            if (r8 != r7) goto L105
            goto L108
        L105:
            r11 = r8
            r8 = 1
            goto L115
        L108:
            Va.B$a r11 = new Va.B$a
            r17 = 0
            r16 = r1
            r8 = 1
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r10.t(r11)
        L115:
            oi.p r11 = (p308oi.p) r11
            r10.Y(r6)
            p506z0.V.g(r9, r11, r10)
            O0.i$a r1 = O0.i.a.f14365a
            java.lang.Object r7 = r2.invoke()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            O0.i r1 = S.C2062f1.s(r1, r7)
            r7 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.c(r1, r7)
            O0.i r1 = Kf.f.g(r1)
            O0.e r7 = O0.c.a.f14340b
            m1.a0 r6 = S.C2076l.d(r7, r6)
            long r11 = r10.f86140T
            int r7 = java.lang.Long.hashCode(r11)
            z0.J0 r9 = r10.T()
            O0.i r1 = O0.h.c(r1, r10)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r12 = r10.f86139S
            if (r12 == 0) goto L15d
            r10.H(r11)
            goto L160
        L15d:
            r10.r()
        L160:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r11, r10)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r9, r6, r10)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r6)
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r6, r10)
            java.util.List<java.lang.Float> r4 = Ta.l0.f21332b
            java.lang.Object r1 = r2.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r7 = r1.floatValue()
            int r0 = r0 << 15
            r1 = 29360128(0x1c00000, float:7.052966E-38)
            r0 = r0 & r1
            r1 = 100885064(0x6036248, float:2.4710567E-35)
            r11 = r0 | r1
            r6 = r3
            r9 = r5
            r0 = r8
            r3 = r14
            r1 = r15
            r8 = r20
            r5 = r2
            r2 = r13
            b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r10.Y(r0)
        L1a2:
            z0.S0 r0 = r10.a0()
            if (r0 == 0) goto L1b9
            Va.w r1 = new Va.w
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r23
            r1.<init>(r2, r3, r4, r5, r6)
            r0.f85921d = r1
        L1b9:
            return
    }

    public static final void b(I.C1231c<O1.f, I.C1255o> r21, I.C1231c<java.lang.Float, I.C1255o> r22, I.C1231c<java.lang.Float, I.C1255o> r23, java.util.List<java.lang.Float> r24, p308oi.a<java.lang.Float> r25, p308oi.a<java.lang.Float> r26, float r27, float r28, p308oi.a<java.lang.Float> r29, p506z0.InterfaceC6988n r30, int r31) {
            r1 = r21
            r6 = r22
            r5 = r23
            r7 = r24
            r0 = r28
            r9 = r29
            r10 = r31
            r2 = -1353385085(0xffffffffaf54fb83, float:-1.9370643E-10)
            r3 = r30
            z0.q r11 = r3.i(r2)
            r2 = r10 & 6
            if (r2 != 0) goto L2f
            r2 = r10 & 8
            if (r2 != 0) goto L24
            boolean r2 = r11.O(r1)
            goto L28
        L24:
            boolean r2 = r11.C(r1)
        L28:
            if (r2 == 0) goto L2c
            r2 = 4
            goto L2d
        L2c:
            r2 = 2
        L2d:
            r2 = r2 | r10
            goto L30
        L2f:
            r2 = r10
        L30:
            r4 = r10 & 48
            if (r4 != 0) goto L49
            r4 = r10 & 64
            if (r4 != 0) goto L3d
            boolean r4 = r11.O(r6)
            goto L41
        L3d:
            boolean r4 = r11.C(r6)
        L41:
            if (r4 == 0) goto L46
            r4 = 32
            goto L48
        L46:
            r4 = 16
        L48:
            r2 = r2 | r4
        L49:
            r4 = r10 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L62
            r4 = r10 & 512(0x200, float:7.17E-43)
            if (r4 != 0) goto L56
            boolean r4 = r11.O(r5)
            goto L5a
        L56:
            boolean r4 = r11.C(r5)
        L5a:
            if (r4 == 0) goto L5f
            r4 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r4 = 128(0x80, float:1.8E-43)
        L61:
            r2 = r2 | r4
        L62:
            r4 = r10 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L72
            boolean r4 = r11.C(r7)
            if (r4 == 0) goto L6f
            r4 = 2048(0x800, float:2.87E-42)
            goto L71
        L6f:
            r4 = 1024(0x400, float:1.435E-42)
        L71:
            r2 = r2 | r4
        L72:
            r4 = r10 & 24576(0x6000, float:3.4438E-41)
            r13 = r25
            if (r4 != 0) goto L84
            boolean r4 = r11.C(r13)
            if (r4 == 0) goto L81
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L83
        L81:
            r4 = 8192(0x2000, float:1.148E-41)
        L83:
            r2 = r2 | r4
        L84:
            r4 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 & r10
            if (r4 != 0) goto L95
            boolean r4 = r11.d(r0)
            if (r4 == 0) goto L92
            r4 = 8388608(0x800000, float:1.1754944E-38)
            goto L94
        L92:
            r4 = 4194304(0x400000, float:5.877472E-39)
        L94:
            r2 = r2 | r4
        L95:
            r4 = 100663296(0x6000000, float:2.4074124E-35)
            r4 = r4 & r10
            if (r4 != 0) goto La6
            boolean r4 = r11.C(r9)
            if (r4 == 0) goto La3
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            goto La5
        La3:
            r4 = 33554432(0x2000000, float:9.403955E-38)
        La5:
            r2 = r2 | r4
        La6:
            r4 = 37758099(0x2402493, float:1.4116428E-37)
            r4 = r4 & r2
            r15 = 37758098(0x2402492, float:1.4116427E-37)
            if (r4 != r15) goto Lbb
            boolean r4 = r11.j()
            if (r4 != 0) goto Lb6
            goto Lbb
        Lb6:
            r11.I()
            goto L25d
        Lbb:
            z0.E1 r4 = p312p1.C5675o0.f67966h
            java.lang.Object r4 = r11.y(r4)
            O1.c r4 = (O1.c) r4
            java.lang.Object r15 = r13.invoke()
            java.lang.Number r15 = (java.lang.Number) r15
            float r15 = r15.floatValue()
            r16 = 1069547520(0x3fc00000, float:1.5)
            float r15 = r15 * r16
            java.lang.Object r17 = r13.invoke()
            java.lang.Number r17 = (java.lang.Number) r17
            float r17 = r17.floatValue()
            float r12 = r17 * r16
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.Float r14 = java.lang.Float.valueOf(r15)
            java.lang.Float r3 = java.lang.Float.valueOf(r12)
            r8.<init>(r14, r3)
            float r3 = r15 + r0
            float r3 = r3 / r15
            r14 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r14 = java.lang.Float.valueOf(r14)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.Float[] r3 = new java.lang.Float[]{r14, r3}
            java.util.List r3 = p042bi.o.t(r3)
            r14 = 2107791484(0x7da2587c, float:2.6974297E37)
            r11.P(r14)
            r14 = r2 & 14
            r0 = 4
            if (r14 == r0) goto L117
            r0 = r2 & 8
            if (r0 == 0) goto L115
            boolean r0 = r11.C(r1)
            if (r0 == 0) goto L115
            goto L117
        L115:
            r0 = 0
            goto L118
        L117:
            r0 = 1
        L118:
            java.lang.Object r14 = r11.A()
            r18 = r0
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r18 != 0) goto L124
            if (r14 != r0) goto L12d
        L124:
            Sa.o r14 = new Sa.o
            r10 = 1
            r14.<init>(r1, r10)
            r11.t(r14)
        L12d:
            oi.a r14 = (p308oi.a) r14
            r10 = 0
            r11.Y(r10)
            android.graphics.Shader$TileMode r10 = android.graphics.Shader.TileMode.CLAMP
            V0.b0 r10 = Ta.a0.f(r14, r4, r11)
            r14 = 2107797804(0x7da2712c, float:2.699032E37)
            r11.P(r14)
            java.lang.Object r14 = r11.A()
            if (r14 != r0) goto L14e
            z0.z0 r14 = new z0.z0
            r1 = 0
            r14.<init>(r1)
            r11.t(r14)
        L14e:
            z0.q0 r14 = (p506z0.InterfaceC6995q0) r14
            r1 = 0
            r11.Y(r1)
            O0.i$a r1 = O0.i.a.f14365a
            r13 = 0
            r18 = r8
            r8 = 1
            O0.i r1 = S.C2062f1.w(r1, r13, r8)
            O0.i r1 = S.C2062f1.p(r1, r15, r12)
            r13 = 2107804574(0x7da28b9e, float:2.7007484E37)
            r11.P(r13)
            java.lang.Object r13 = r11.A()
            if (r13 != r0) goto L177
            Va.x r13 = new Va.x
            r8 = 0
            r13.<init>(r14, r8)
            r11.t(r13)
        L177:
            oi.l r13 = (p308oi.l) r13
            r8 = 0
            r11.Y(r8)
            O0.i r1 = p252m1.C5460n0.a(r1, r13)
            r8 = 2107811235(0x7da2a5a3, float:2.7024371E37)
            r11.P(r8)
            boolean r8 = r11.O(r4)
            r13 = 234881024(0xe000000, float:1.5777218E-30)
            r13 = r13 & r2
            r20 = r8
            r8 = 67108864(0x4000000, float:1.5046328E-36)
            if (r13 != r8) goto L196
            r8 = 1
            goto L197
        L196:
            r8 = 0
        L197:
            r8 = r20 | r8
            boolean r13 = r11.d(r12)
            r8 = r8 | r13
            java.lang.Object r13 = r11.A()
            if (r8 != 0) goto L1a6
            if (r13 != r0) goto L1ae
        L1a6:
            Va.y r13 = new Va.y
            r13.<init>(r4, r9, r12, r14)
            r11.t(r13)
        L1ae:
            oi.l r13 = (p308oi.l) r13
            r8 = 0
            r11.Y(r8)
            O0.i r1 = S.D0.a(r1, r13)
            r4 = 2107823506(0x7da2d592, float:2.7055482E37)
            r11.P(r4)
            boolean r4 = r11.O(r10)
            r8 = r2 & 112(0x70, float:1.57E-43)
            r13 = 32
            if (r8 == r13) goto L1d5
            r13 = r2 & 64
            if (r13 == 0) goto L1d3
            boolean r13 = r11.C(r6)
            if (r13 == 0) goto L1d3
            goto L1d5
        L1d3:
            r13 = 0
            goto L1d6
        L1d5:
            r13 = 1
        L1d6:
            r4 = r4 | r13
            boolean r13 = r11.C(r3)
            r4 = r4 | r13
            java.lang.Object r13 = r11.A()
            if (r4 != 0) goto L1e4
            if (r13 != r0) goto L1ed
        L1e4:
            I0.a r13 = new I0.a
            r4 = 1
            r13.<init>(r10, r6, r3, r4)
            r11.t(r13)
        L1ed:
            oi.l r13 = (p308oi.l) r13
            r10 = 0
            r11.Y(r10)
            O0.i r1 = V0.L.a(r1, r13)
            r3 = 2107844632(0x7da32818, float:2.7109043E37)
            r11.P(r3)
            boolean r3 = r11.d(r15)
            boolean r4 = r11.d(r12)
            r3 = r3 | r4
            r4 = r2 & 896(0x380, float:1.256E-42)
            r10 = 256(0x100, float:3.59E-43)
            if (r4 == r10) goto L219
            r4 = r2 & 512(0x200, float:7.17E-43)
            if (r4 == 0) goto L217
            boolean r4 = r11.C(r5)
            if (r4 == 0) goto L217
            goto L219
        L217:
            r10 = 0
            goto L21a
        L219:
            r10 = 1
        L21a:
            r3 = r3 | r10
            r13 = 32
            if (r8 == r13) goto L22d
            r2 = r2 & 64
            if (r2 == 0) goto L22a
            boolean r2 = r11.C(r6)
            if (r2 == 0) goto L22a
            goto L22d
        L22a:
            r19 = 0
            goto L22f
        L22d:
            r19 = 1
        L22f:
            r2 = r3 | r19
            boolean r3 = r11.C(r7)
            r2 = r2 | r3
            r8 = r18
            boolean r3 = r11.O(r8)
            r2 = r2 | r3
            java.lang.Object r3 = r11.A()
            if (r2 != 0) goto L245
            if (r3 != r0) goto L250
        L245:
            Va.z r2 = new Va.z
            r4 = r12
            r3 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r11.t(r2)
            r3 = r2
        L250:
            oi.l r3 = (p308oi.l) r3
            r8 = 0
            r11.Y(r8)
            O0.i r0 = S0.l.c(r1, r3)
            S.C2076l.a(r0, r11, r8)
        L25d:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto L27c
            Va.A r0 = new Va.A
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r28
            r10 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L27c:
            return
    }

    public static final void c(X0.c r18, long r19, I.C1231c r21, java.util.List r22, kotlin.Pair r23, long r24) {
            java.lang.Object r0 = r23.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Object r1 = r23.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r2 = (long) r0
            int r0 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r0
            r4 = 32
            long r2 = r2 << r4
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r12 = r2 | r0
            X0.j r15 = new X0.j
            java.lang.Object r0 = r21.d()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = r22
            float r3 = L0.a.m(r0, r2, r1)
            r1 = 0
            r2 = 0
            r4 = 0
            r5 = 30
            r0 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r14 = 0
            r16 = 15
            r7 = 0
            r8 = 1127481344(0x43340000, float:180.0)
            r9 = 0
            r17 = 320(0x140, float:4.48E-43)
            r4 = r18
            r5 = r19
            r10 = r24
            X0.e.w1(r4, r5, r7, r8, r9, r10, r12, r14, r15, r16, r17)
            return
    }
}
