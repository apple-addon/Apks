package Va;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1", f = "MetalShaderGenerationBubble.kt", l = {135, 146, 160, 172, 179, 187}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ta.EnumC2382g f23596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f23598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f23599d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.util.List<Ta.C2381f> f23600e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.util.List<I.C1231c<O1.f, I.C1255o>> f23601f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f23602g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6996r0 f23603h;

        /* JADX INFO: renamed from: Va.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0246a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f23604a = null;

            static {
                    Ta.g[] r0 = Ta.EnumC2382g.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Ta.g r1 = Ta.EnumC2382g.ENTRY     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Ta.g r1 = Ta.EnumC2382g.WAIT     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Ta.g r1 = Ta.EnumC2382g.EXIT     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    Ta.g r1 = Ta.EnumC2382g.CANCEL     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    Va.k.a.C0246a.f23604a = r0
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$1", f = "MetalShaderGenerationBubble.kt", l = {148}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super Ta.EnumC2382g>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23605a;

            /* JADX INFO: renamed from: Va.k$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$1$2", f = "MetalShaderGenerationBubble.kt", l = {}, m = "invokeSuspend")
            public static final class C0247a extends p150gi.i implements p308oi.p<Ta.EnumC2382g, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f23606a;

                public C0247a() {
                        r0 = this;
                        r0 = 0
                        throw r0
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        Va.k$a$b$a r1 = new Va.k$a$b$a
                        r0 = 2
                        r1.<init>(r0, r3)
                        r1.f23606a = r2
                        return r1
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Ta.EnumC2382g r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                        r0 = this;
                        Ta.g r1 = (Ta.EnumC2382g) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        Va.k$a$b$a r0 = (Va.k.a.b.C0247a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        p020ai.r.b(r2)
                        java.lang.Object r1 = r1.f23606a
                        Ta.g r1 = (Ta.EnumC2382g) r1
                        Ta.g r2 = Ta.EnumC2382g.EXIT
                        if (r1 == r2) goto L14
                        Ta.g r2 = Ta.EnumC2382g.CANCEL
                        if (r1 != r2) goto L12
                        goto L14
                    L12:
                        r1 = 0
                        goto L15
                    L14:
                        r1 = 1
                    L15:
                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                        return r1
                }
            }

            public b() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Va.k$a$b r0 = new Va.k$a$b
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super Ta.EnumC2382g> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Va.k$a$b r0 = (Va.k.a.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.f23605a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r6)
                    return r6
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L15:
                    p020ai.r.b(r6)
                    Sa.f r6 = new Sa.f
                    r1 = 1
                    r6.<init>(r1)
                    Qj.m0 r6 = C4.f.l(r6)
                    Va.k$a$b$a r1 = new Va.k$a$b$a
                    r3 = 2
                    r4 = 0
                    r1.<init>(r3, r4)
                    r5.f23605a = r2
                    java.lang.Object r5 = com.apple.android.music.library3.Q0.w(r6, r1, r5)
                    if (r5 != r0) goto L32
                    return r0
                L32:
                    return r5
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$2", f = "MetalShaderGenerationBubble.kt", l = {162}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super Ta.EnumC2382g>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f23607a;

            /* JADX INFO: renamed from: Va.k$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.shaders.ui.bubble.MetalShaderGenerationBubbleKt$MetalShaderGenerationBubble$1$1$interrupted$2$2", f = "MetalShaderGenerationBubble.kt", l = {}, m = "invokeSuspend")
            public static final class C0248a extends p150gi.i implements p308oi.p<Ta.EnumC2382g, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f23608a;

                public C0248a() {
                        r0 = this;
                        r0 = 0
                        throw r0
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                        r1 = this;
                        Va.k$a$c$a r1 = new Va.k$a$c$a
                        r0 = 2
                        r1.<init>(r0, r3)
                        r1.f23608a = r2
                        return r1
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(Ta.EnumC2382g r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                        r0 = this;
                        Ta.g r1 = (Ta.EnumC2382g) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        Va.k$a$c$a r0 = (Va.k.a.c.C0248a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        p020ai.r.b(r2)
                        java.lang.Object r1 = r1.f23608a
                        Ta.g r1 = (Ta.EnumC2382g) r1
                        Ta.g r2 = Ta.EnumC2382g.EXIT
                        if (r1 == r2) goto L14
                        Ta.g r2 = Ta.EnumC2382g.CANCEL
                        if (r1 != r2) goto L12
                        goto L14
                    L12:
                        r1 = 0
                        goto L15
                    L14:
                        r1 = 1
                    L15:
                        java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                        return r1
                }
            }

            public c() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Va.k$a$c r0 = new Va.k$a$c
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super Ta.EnumC2382g> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Va.k$a$c r0 = (Va.k.a.c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.f23607a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r6)
                    return r6
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L15:
                    p020ai.r.b(r6)
                    Ck.p r6 = new Ck.p
                    r1 = 3
                    r6.<init>(r1)
                    Qj.m0 r6 = C4.f.l(r6)
                    Va.k$a$c$a r1 = new Va.k$a$c$a
                    r3 = 2
                    r4 = 0
                    r1.<init>(r3, r4)
                    r5.f23607a = r2
                    java.lang.Object r5 = com.apple.android.music.library3.Q0.w(r6, r1, r5)
                    if (r5 != r0) goto L32
                    return r0
                L32:
                    return r5
            }
        }

        public a(boolean r1, java.util.List r2, java.util.List r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC6996r0 r5, kotlin.coroutines.Continuation r6) {
                r0 = this;
                r0.f23599d = r1
                r0.f23600e = r2
                r0.f23601f = r3
                r0.f23602g = r4
                r0.f23603h = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                Va.k$a r0 = new Va.k$a
                z0.t0 r4 = r7.f23602g
                java.util.List<Ta.f> r2 = r7.f23600e
                java.util.List<I.c<O1.f, I.o>> r3 = r7.f23601f
                boolean r1 = r7.f23599d
                z0.r0 r5 = r7.f23603h
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r0.f23598c = r8
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Va.k$a r0 = (Va.k.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
                r20 = this;
                r0 = r20
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f23597b
                r4 = 3
                r5 = 0
                r6 = 1
                java.util.List<Ta.f> r8 = r0.f23600e
                z0.r0 r9 = r0.f23603h
                switch(r2) {
                    case 0: goto L59;
                    case 1: goto L4c;
                    case 2: goto L3e;
                    case 3: goto L2f;
                    case 4: goto L2a;
                    case 5: goto L25;
                    case 6: goto L18;
                    default: goto L10;
                }
            L10:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L18:
                Ta.g r2 = r0.f23596a
                java.lang.Object r10 = r0.f23598c
                Nj.G r10 = (Nj.G) r10
                p020ai.r.b(r21)
                r19 = 0
                goto L250
            L25:
                p020ai.r.b(r21)
                goto L1c9
            L2a:
                p020ai.r.b(r21)
                goto L1e7
            L2f:
                Ta.g r2 = r0.f23596a
                java.lang.Object r10 = r0.f23598c
                Nj.G r10 = (Nj.G) r10
                p020ai.r.b(r21)
                r3 = r21
                r19 = 0
                goto L20a
            L3e:
                java.lang.Object r2 = r0.f23598c
                Nj.G r2 = (Nj.G) r2
                p020ai.r.b(r21)
                r10 = r2
                r19 = 0
                r2 = r21
                goto L228
            L4c:
                Ta.g r2 = r0.f23596a
                java.lang.Object r10 = r0.f23598c
                Nj.G r10 = (Nj.G) r10
                p020ai.r.b(r21)
                r19 = 0
                goto L192
            L59:
                p020ai.r.b(r21)
                java.lang.Object r2 = r0.f23598c
                Nj.G r2 = (Nj.G) r2
                z0.t0 r10 = r0.f23602g
                java.lang.Object r11 = r10.getValue()
                Ta.a r11 = (Ta.C2376a) r11
                java.lang.Enum r11 = r11.f21256a
                java.lang.Object r10 = r10.getValue()
                Ta.a r10 = (Ta.C2376a) r10
                Ta.c r10 = r10.f21257b
                java.util.Objects.toString(r11)
                java.util.Objects.toString(r10)
                boolean r10 = r0.f23599d
                if (r10 == 0) goto L270
                Ta.s r10 = Ta.C2393s.f21386a
                r10.getClass()
                Qj.l0 r10 = Ta.C2393s.f21389d
                Qj.j0 r10 = r10.f16135a
                java.lang.Object r10 = r10.getValue()
                Ta.a r10 = (Ta.C2376a) r10
                java.lang.Enum r10 = r10.f21256a
                Ta.g r10 = (Ta.EnumC2382g) r10
                r16 = r2
            L91:
                Ta.s r2 = Ta.C2393s.f21386a
                r2.getClass()
                Qj.l0 r11 = Ta.C2393s.f21389d
                Qj.j0 r12 = r11.f16135a
                java.lang.Object r12 = r12.getValue()
                Ta.a r12 = (Ta.C2376a) r12
                java.lang.Enum r12 = r12.f21256a
                Ta.g r12 = (Ta.EnumC2382g) r12
                if (r12 == r10) goto Lb5
                Ta.g r13 = Ta.EnumC2382g.EXIT
                if (r12 == r13) goto Lae
                Ta.g r13 = Ta.EnumC2382g.CANCEL
                if (r12 != r13) goto Lb5
            Lae:
                java.util.Objects.toString(r10)
                java.util.Objects.toString(r12)
                r10 = r12
            Lb5:
                Qj.j0 r11 = r11.f16135a
                java.lang.Object r11 = r11.getValue()
                Ta.a r11 = (Ta.C2376a) r11
                Ta.c r11 = r11.f21257b
                r9.p()
                java.util.Objects.toString(r10)
                java.util.Objects.toString(r11)
                int r11 = r9.p()
                java.util.Objects.toString(r10)
                java.util.ArrayList r12 = new java.util.ArrayList
                r12.<init>()
                Ta.g r13 = Ta.EnumC2382g.ENTRY
                if (r10 == r13) goto Lec
                Ta.g r13 = Ta.EnumC2382g.WAIT
                if (r10 == r13) goto Lec
                Ta.g r13 = Ta.EnumC2382g.EXIT
                if (r10 == r13) goto Lec
                Ta.g r13 = Ta.EnumC2382g.CANCEL
                if (r10 != r13) goto Le5
                goto Lec
            Le5:
                r7 = r11
                r3 = r12
                r12 = r16
                r19 = 0
                goto L143
            Lec:
                java.lang.Object r13 = r8.get(r11)
                Ta.f r13 = (Ta.C2381f) r13
                Ta.b r13 = r13.f21289b
                float r14 = Va.k.j(r10)
                java.lang.Float r14 = java.lang.Float.valueOf(r14)
                r15 = r12
                r12 = r14
                I.A r14 = Va.k.g(r10)
                r17 = r11
                r11 = r13
                r13 = r12
                r18 = r15
                r15 = r14
                r7 = r17
                r3 = r18
                r19 = 0
                java.util.ArrayList r11 = L0.a.h(r11, r12, r13, r14, r15, r16)
                r3.addAll(r11)
                java.lang.Object r11 = r8.get(r7)
                Ta.f r11 = (Ta.C2381f) r11
                Ta.b r11 = r11.f21291d
                float r12 = Va.k.i(r10)
                java.lang.Float r12 = java.lang.Float.valueOf(r12)
                I.A r14 = Va.k.f(r10)
                r13 = r12
                r15 = r14
                java.util.ArrayList r11 = L0.a.h(r11, r12, r13, r14, r15, r16)
                r12 = r16
                r3.addAll(r11)
                Va.l r11 = new Va.l
                java.util.List<I.c<O1.f, I.o>> r13 = r0.f23601f
                r11.<init>(r13, r7, r10, r5)
                Nj.J0 r11 = Nj.C1699g.c(r12, r5, r5, r11, r4)
                r3.add(r11)
            L143:
                Ta.g r11 = Ta.EnumC2382g.CANCEL
                if (r10 != r11) goto L16c
                int r11 = r7 + 2
                int r11 = r11 % r4
                int r7 = r7 + 1
                int r7 = r7 % r4
                java.lang.Object r7 = r8.get(r7)
                Ta.f r7 = (Ta.C2381f) r7
                Ta.b r7 = r7.f21291d
                java.lang.Float r13 = java.lang.Float.valueOf(r19)
                L0.a.v(r7, r13, r12)
                java.lang.Object r7 = r8.get(r11)
                Ta.f r7 = (Ta.C2381f) r7
                Ta.b r7 = r7.f21291d
                java.lang.Float r11 = java.lang.Float.valueOf(r19)
                L0.a.v(r7, r11, r12)
                goto L182
            L16c:
                Ta.g r11 = Ta.EnumC2382g.EXIT
                if (r10 != r11) goto L182
                int r11 = r7 + 1
                int r11 = r11 % r4
                java.lang.Object r7 = r8.get(r11)
                Ta.f r7 = (Ta.C2381f) r7
                Ta.b r7 = r7.f21291d
                java.lang.Float r11 = java.lang.Float.valueOf(r19)
                L0.a.v(r7, r11, r12)
            L182:
                r0.f23598c = r12
                r0.f23596a = r10
                r0.f23597b = r6
                java.lang.Object r2 = r2.b(r10, r3, r0)
                if (r2 != r1) goto L190
                goto L24f
            L190:
                r2 = r10
                r10 = r12
            L192:
                Ta.g r3 = Ta.EnumC2382g.CANCEL
                if (r2 != r3) goto L1a4
                Ta.s r3 = Ta.C2393s.f21386a
                r3.getClass()
                Nj.s r3 = Ta.C2393s.f21395j
                if (r3 == 0) goto L1a4
                kotlin.Unit r7 = kotlin.Unit.f62964a
                r3.m0(r7)
            L1a4:
                int[] r3 = Va.k.a.C0246a.f23604a
                int r7 = r2.ordinal()
                r3 = r3[r7]
                r11 = 500(0x1f4, double:2.47E-321)
                if (r3 == r6) goto L215
                r7 = 2
                if (r3 == r7) goto L1f5
                r2 = 4
                if (r3 == r4) goto L1d7
                if (r3 == r2) goto L1ba
                goto L2a4
            L1ba:
                r0.f23598c = r5
                r0.f23596a = r5
                r2 = 5
                r0.f23597b = r2
                java.lang.Object r0 = Nj.S.b(r11, r0)
                if (r0 != r1) goto L1c9
                goto L24f
            L1c9:
                Ta.s r0 = Ta.C2393s.f21386a
                Ta.g r1 = Ta.EnumC2382g.NONE
                Ta.c r2 = Ta.EnumC2378c.STOPPED
                r0.getClass()
                Ta.C2393s.i(r1, r2)
                goto L2a4
            L1d7:
                r0.f23598c = r5
                r0.f23596a = r5
                r0.f23597b = r2
                r2 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r0 = Nj.S.b(r2, r0)
                if (r0 != r1) goto L1e7
                goto L24f
            L1e7:
                Ta.s r0 = Ta.C2393s.f21386a
                Ta.g r1 = Ta.EnumC2382g.NONE
                Ta.c r2 = Ta.EnumC2378c.STOPPED
                r0.getClass()
                Ta.C2393s.i(r1, r2)
                goto L2a4
            L1f5:
                Va.k$a$c r3 = new Va.k$a$c
                r7 = 2
                r3.<init>(r7, r5)
                r0.f23598c = r10
                r0.f23596a = r2
                r0.f23597b = r4
                r11 = 2250(0x8ca, double:1.1116E-320)
                java.lang.Object r3 = Nj.S0.d(r11, r3, r0)
                if (r3 != r1) goto L20a
                goto L24f
            L20a:
                Ta.g r3 = (Ta.EnumC2382g) r3
                if (r3 == 0) goto L240
                r3.toString()
                r16 = r10
                r10 = r3
                goto L25a
            L215:
                Va.k$a$b r2 = new Va.k$a$b
                r7 = 2
                r2.<init>(r7, r5)
                r0.f23598c = r10
                r0.f23596a = r5
                r0.f23597b = r7
                java.lang.Object r2 = Nj.S0.d(r11, r2, r0)
                if (r2 != r1) goto L228
                goto L24f
            L228:
                Ta.g r2 = (Ta.EnumC2382g) r2
                if (r2 == 0) goto L233
                r2.toString()
            L22f:
                r16 = r10
                r10 = r2
                goto L25a
            L233:
                Ta.s r2 = Ta.C2393s.f21386a
                Ta.g r3 = Ta.EnumC2382g.WAIT
                Ta.c r7 = Ta.EnumC2378c.RUNNING
                r2.getClass()
                Ta.C2393s.i(r3, r7)
                r2 = r3
            L240:
                Ta.s r3 = Ta.C2393s.f21386a
                r0.f23598c = r10
                r0.f23596a = r2
                r7 = 6
                r0.f23597b = r7
                java.lang.Object r3 = r3.c(r0)
                if (r3 != r1) goto L250
            L24f:
                return r1
            L250:
                int r3 = r9.p()
                int r3 = r3 + r6
                int r3 = r3 % r4
                r9.f(r3)
                goto L22f
            L25a:
                Ta.s r2 = Ta.C2393s.f21386a
                r2.getClass()
                Qj.l0 r2 = Ta.C2393s.f21389d
                Qj.j0 r2 = r2.f16135a
                java.lang.Object r2 = r2.getValue()
                Ta.a r2 = (Ta.C2376a) r2
                Ta.c r2 = r2.f21257b
                Ta.c r3 = Ta.EnumC2378c.RUNNING
                if (r2 == r3) goto L91
                goto L2a4
            L270:
                r19 = 0
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                java.util.Iterator r0 = r8.iterator()
            L278:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L2a0
                java.lang.Object r1 = r0.next()
                Ta.f r1 = (Ta.C2381f) r1
                Ta.b r3 = r1.f21289b
                java.lang.Float r4 = new java.lang.Float
                r5 = 1061997773(0x3f4ccccd, float:0.8)
                r4.<init>(r5)
                L0.a.v(r3, r4, r2)
                java.lang.Float r3 = new java.lang.Float
                r4 = r19
                r3.<init>(r4)
                Ta.b r1 = r1.f21291d
                L0.a.v(r1, r3, r2)
                r19 = r4
                goto L278
            L2a0:
                r7 = 2
                r9.f(r7)
            L2a4:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23609a = null;

        static {
                Ta.g[] r0 = Ta.EnumC2382g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Ta.g r1 = Ta.EnumC2382g.NONE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Ta.g r1 = Ta.EnumC2382g.ENTRY     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Ta.g r1 = Ta.EnumC2382g.WAIT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Ta.g r1 = Ta.EnumC2382g.EXIT     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                Ta.g r1 = Ta.EnumC2382g.CANCEL     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                Va.k.b.f23609a = r0
                return
        }
    }

    public static final void a(float r17, kotlin.Pair r18, long r19, I.C1231c r21, p506z0.InterfaceC6988n r22, int r23) {
            r1 = r17
            r3 = r19
            r5 = r21
            r6 = r23
            java.lang.String r0 = "blur"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 297310984(0x11b89b08, float:2.9125627E-28)
            r2 = r22
            z0.q r0 = r2.i(r0)
            r2 = r6 & 6
            r7 = 4
            if (r2 != 0) goto L26
            boolean r2 = r0.d(r1)
            if (r2 == 0) goto L23
            r2 = r7
            goto L24
        L23:
            r2 = 2
        L24:
            r2 = r2 | r6
            goto L27
        L26:
            r2 = r6
        L27:
            r8 = r6 & 48
            if (r8 != 0) goto L3a
            r8 = r18
            boolean r9 = r0.O(r8)
            if (r9 == 0) goto L36
            r9 = 32
            goto L38
        L36:
            r9 = 16
        L38:
            r2 = r2 | r9
            goto L3c
        L3a:
            r8 = r18
        L3c:
            r9 = r6 & 384(0x180, float:5.38E-43)
            r10 = 256(0x100, float:3.59E-43)
            if (r9 != 0) goto L4d
            boolean r9 = r0.f(r3)
            if (r9 == 0) goto L4a
            r9 = r10
            goto L4c
        L4a:
            r9 = 128(0x80, float:1.8E-43)
        L4c:
            r2 = r2 | r9
        L4d:
            r9 = r6 & 3072(0xc00, float:4.305E-42)
            r11 = 2048(0x800, float:2.87E-42)
            if (r9 != 0) goto L67
            r9 = r6 & 4096(0x1000, float:5.74E-42)
            if (r9 != 0) goto L5c
            boolean r9 = r0.O(r5)
            goto L60
        L5c:
            boolean r9 = r0.C(r5)
        L60:
            if (r9 == 0) goto L64
            r9 = r11
            goto L66
        L64:
            r9 = 1024(0x400, float:1.435E-42)
        L66:
            r2 = r2 | r9
        L67:
            r9 = r2 & 1171(0x493, float:1.641E-42)
            r12 = 1170(0x492, float:1.64E-42)
            if (r9 != r12) goto L79
            boolean r9 = r0.j()
            if (r9 != 0) goto L74
            goto L79
        L74:
            r0.I()
            goto L12c
        L79:
            z0.E1 r9 = p312p1.C5675o0.f67966h
            java.lang.Object r9 = r0.y(r9)
            O1.c r9 = (O1.c) r9
            r12 = 52879051(0x326decb, float:4.903877E-37)
            r0.P(r12)
            r12 = r2 & 7168(0x1c00, float:1.0045E-41)
            r13 = 0
            r14 = 1
            if (r12 == r11) goto L9a
            r11 = r2 & 4096(0x1000, float:5.74E-42)
            if (r11 == 0) goto L98
            boolean r11 = r0.C(r5)
            if (r11 == 0) goto L98
            goto L9a
        L98:
            r11 = r13
            goto L9b
        L9a:
            r11 = r14
        L9b:
            java.lang.Object r12 = r0.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != 0) goto La5
            if (r12 != r15) goto Lae
        La5:
            Aa.e r12 = new Aa.e
            r11 = 3
            r12.<init>(r5, r11)
            r0.t(r12)
        Lae:
            oi.a r12 = (p308oi.a) r12
            r0.Y(r13)
            android.graphics.Shader$TileMode r11 = android.graphics.Shader.TileMode.CLAMP
            V0.b0 r9 = Ta.a0.f(r12, r9, r0)
            O0.i$a r11 = O0.i.a.f14365a
            r12 = 0
            O0.i r11 = S.C2062f1.w(r11, r12, r14)
            java.lang.Object r12 = r8.getFirst()
            O1.f r12 = (O1.f) r12
            float r12 = r12.f14397a
            java.lang.Object r16 = r8.getSecond()
            r14 = r16
            O1.f r14 = (O1.f) r14
            float r14 = r14.f14397a
            O0.i r11 = S.C2062f1.p(r11, r12, r14)
            r12 = 52887338(0x326ff2a, float:4.907593E-37)
            r0.P(r12)
            boolean r12 = r0.O(r9)
            java.lang.Object r14 = r0.A()
            if (r12 != 0) goto Le8
            if (r14 != r15) goto Lf1
        Le8:
            U5.H r14 = new U5.H
            r12 = 1
            r14.<init>(r9, r12)
            r0.t(r14)
        Lf1:
            oi.l r14 = (p308oi.l) r14
            r0.Y(r13)
            O0.i r9 = V0.L.a(r11, r14)
            r11 = 52894819(0x3271c63, float:4.9109476E-37)
            r0.P(r11)
            r11 = r2 & 14
            if (r11 != r7) goto L106
            r7 = 1
            goto L107
        L106:
            r7 = r13
        L107:
            r2 = r2 & 896(0x380, float:1.256E-42)
            if (r2 != r10) goto L10d
            r14 = 1
            goto L10e
        L10d:
            r14 = r13
        L10e:
            r2 = r7 | r14
            java.lang.Object r7 = r0.A()
            if (r2 != 0) goto L118
            if (r7 != r15) goto L120
        L118:
            Va.c r7 = new Va.c
            r7.<init>(r3, r1)
            r0.t(r7)
        L120:
            oi.l r7 = (p308oi.l) r7
            r0.Y(r13)
            O0.i r2 = S0.l.b(r9, r7)
            S.C2076l.a(r2, r0, r13)
        L12c:
            z0.S0 r7 = r0.a0()
            if (r7 == 0) goto L13a
            Va.d r0 = new Va.d
            r2 = r8
            r0.<init>(r1, r2, r3, r5, r6)
            r7.f85921d = r0
        L13a:
            return
    }

    public static final void b(float r16, Ta.C2381f r17, kotlin.Pair r18, long r19, float r21, V0.j0 r22, V0.C2548n r23, I.C1231c r24, p506z0.InterfaceC6988n r25, int r26) {
            r2 = r17
            r6 = r21
            r9 = r24
            r0 = r26
            java.lang.String r1 = "bubbleProperties"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "bubbleBlur"
            kotlin.jvm.internal.l.g(r9, r1)
            r1 = -1641906783(0xffffffff9e227da1, float:-8.602188E-21)
            r3 = r25
            z0.q r11 = r3.i(r1)
            r1 = r0 & 6
            r7 = r16
            if (r1 != 0) goto L2c
            boolean r1 = r11.d(r7)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r0
            goto L2d
        L2c:
            r1 = r0
        L2d:
            r3 = r0 & 48
            if (r3 != 0) goto L3d
            boolean r3 = r11.C(r2)
            if (r3 == 0) goto L3a
            r3 = 32
            goto L3c
        L3a:
            r3 = 16
        L3c:
            r1 = r1 | r3
        L3d:
            r3 = r0 & 384(0x180, float:5.38E-43)
            r8 = r18
            if (r3 != 0) goto L4f
            boolean r3 = r11.O(r8)
            if (r3 == 0) goto L4c
            r3 = 256(0x100, float:3.59E-43)
            goto L4e
        L4c:
            r3 = 128(0x80, float:1.8E-43)
        L4e:
            r1 = r1 | r3
        L4f:
            r3 = r0 & 3072(0xc00, float:4.305E-42)
            r4 = r19
            if (r3 != 0) goto L61
            boolean r3 = r11.f(r4)
            if (r3 == 0) goto L5e
            r3 = 2048(0x800, float:2.87E-42)
            goto L60
        L5e:
            r3 = 1024(0x400, float:1.435E-42)
        L60:
            r1 = r1 | r3
        L61:
            r3 = r0 & 24576(0x6000, float:3.4438E-41)
            r10 = 16384(0x4000, float:2.2959E-41)
            if (r3 != 0) goto L72
            boolean r3 = r11.d(r6)
            if (r3 == 0) goto L6f
            r3 = r10
            goto L71
        L6f:
            r3 = 8192(0x2000, float:1.148E-41)
        L71:
            r1 = r1 | r3
        L72:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r0
            if (r3 != 0) goto L86
            r3 = r22
            boolean r12 = r11.O(r3)
            if (r12 == 0) goto L82
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L84
        L82:
            r12 = 65536(0x10000, float:9.1835E-41)
        L84:
            r1 = r1 | r12
            goto L88
        L86:
            r3 = r22
        L88:
            r12 = 1572864(0x180000, float:2.204052E-39)
            r12 = r12 & r0
            r14 = r23
            if (r12 != 0) goto L9b
            boolean r12 = r11.O(r14)
            if (r12 == 0) goto L98
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto L9a
        L98:
            r12 = 524288(0x80000, float:7.34684E-40)
        L9a:
            r1 = r1 | r12
        L9b:
            r12 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = r12 & r0
            if (r12 != 0) goto Lb6
            r12 = 16777216(0x1000000, float:2.3509887E-38)
            r12 = r12 & r0
            if (r12 != 0) goto Laa
            boolean r12 = r11.O(r9)
            goto Lae
        Laa:
            boolean r12 = r11.C(r9)
        Lae:
            if (r12 == 0) goto Lb3
            r12 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb5
        Lb3:
            r12 = 4194304(0x400000, float:5.877472E-39)
        Lb5:
            r1 = r1 | r12
        Lb6:
            r12 = 4793491(0x492493, float:6.717112E-39)
            r12 = r12 & r1
            r13 = 4793490(0x492492, float:6.71711E-39)
            if (r12 != r13) goto Lcb
            boolean r12 = r11.j()
            if (r12 != 0) goto Lc6
            goto Lcb
        Lc6:
            r11.I()
            goto L194
        Lcb:
            Ta.b r12 = r2.f21291d
            kotlin.Pair r12 = r12.b()
            java.lang.Object r12 = r12.getFirst()
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            r13 = 0
            int r13 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r13 <= 0) goto L194
            O0.i$a r13 = O0.i.a.f14365a
            r15 = 1065353216(0x3f800000, float:1.0)
            O0.i r13 = S.C2062f1.d(r13, r15)
            r15 = 864163054(0x338214ee, float:6.057404E-8)
            r11.P(r15)
            r15 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r1
            if (r15 != r10) goto Lf6
            r10 = 1
            goto Lf7
        Lf6:
            r10 = 0
        Lf7:
            boolean r15 = r11.C(r2)
            r10 = r10 | r15
            boolean r15 = r11.d(r12)
            r10 = r10 | r15
            java.lang.Object r15 = r11.A()
            if (r10 != 0) goto L10b
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != r10) goto L113
        L10b:
            Va.g r15 = new Va.g
            r15.<init>(r6, r2, r12)
            r11.t(r15)
        L113:
            oi.l r15 = (p308oi.l) r15
            r10 = 0
            r11.Y(r10)
            O0.i r12 = V0.L.a(r13, r15)
            O0.e r13 = O0.c.a.f14343e
            m1.a0 r10 = S.C2076l.d(r13, r10)
            r25 = r1
            long r0 = r11.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r11.T()
            O0.i r12 = O0.h.c(r12, r11)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r15 = r11.f86139S
            if (r15 == 0) goto L145
            r11.H(r13)
            goto L148
        L145:
            r11.r()
        L148:
            o1.g$a$c r13 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r10, r13, r11)
            o1.g$a$e r10 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r10, r11)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r0, r11)
            r0 = r25 & 14
            int r1 = r25 >> 3
            r10 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r10
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r0
            r1 = r1 | 4096(0x1000, float:5.74E-42)
            int r15 = r25 >> 12
            r10 = r15 & 7168(0x1c00, float:1.0045E-41)
            r13 = r1 | r10
            r12 = r11
            r11 = r9
            r9 = r4
            a(r7, r8, r9, r11, r12, r13)
            r11 = r12
            r1 = r15 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            int r1 = r25 >> 6
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r12 = r0 | r1
            r7 = r16
            r8 = r18
            r10 = r3
            r9 = r14
            c(r7, r8, r9, r10, r11, r12)
            r15 = 1
            r11.Y(r15)
        L194:
            z0.S0 r11 = r11.a0()
            if (r11 == 0) goto L1af
            Va.h r0 = new Va.h
            r1 = r16
            r3 = r18
            r4 = r19
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r26
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L1af:
            return
    }

    public static final void c(float r10, kotlin.Pair r11, V0.C2548n r12, V0.j0 r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = 1125227989(0x43119dd5, float:145.61653)
            z0.q r14 = r14.i(r0)
            r0 = r15 & 6
            r1 = 4
            if (r0 != 0) goto L17
            boolean r0 = r14.d(r10)
            if (r0 == 0) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = 2
        L15:
            r0 = r0 | r15
            goto L18
        L17:
            r0 = r15
        L18:
            r2 = r15 & 48
            if (r2 != 0) goto L28
            boolean r2 = r14.O(r11)
            if (r2 == 0) goto L25
            r2 = 32
            goto L27
        L25:
            r2 = 16
        L27:
            r0 = r0 | r2
        L28:
            r2 = r15 & 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L39
            boolean r2 = r14.O(r12)
            if (r2 == 0) goto L36
            r2 = r3
            goto L38
        L36:
            r2 = 128(0x80, float:1.8E-43)
        L38:
            r0 = r0 | r2
        L39:
            r2 = r15 & 3072(0xc00, float:4.305E-42)
            r4 = 2048(0x800, float:2.87E-42)
            if (r2 != 0) goto L4a
            boolean r2 = r14.O(r13)
            if (r2 == 0) goto L47
            r2 = r4
            goto L49
        L47:
            r2 = 1024(0x400, float:1.435E-42)
        L49:
            r0 = r0 | r2
        L4a:
            r2 = r0 & 1171(0x493, float:1.641E-42)
            r5 = 1170(0x492, float:1.64E-42)
            if (r2 != r5) goto L5c
            boolean r2 = r14.j()
            if (r2 != 0) goto L57
            goto L5c
        L57:
            r14.I()
            goto Le0
        L5c:
            z0.E1 r2 = Ta.T.f21236a
            java.lang.Object r2 = r14.y(r2)
            Ta.m0 r2 = (Ta.m0) r2
            O0.i$a r5 = O0.i.a.f14365a
            r6 = 0
            r7 = 1
            O0.i r5 = S.C2062f1.w(r5, r6, r7)
            java.lang.Object r6 = r11.getFirst()
            O1.f r6 = (O1.f) r6
            float r6 = r6.f14397a
            java.lang.Object r8 = r11.getSecond()
            O1.f r8 = (O1.f) r8
            float r8 = r8.f14397a
            O0.i r5 = S.C2062f1.p(r5, r6, r8)
            r6 = 711790374(0x2a6d0f26, float:2.1055084E-13)
            r14.P(r6)
            r6 = r0 & 896(0x380, float:1.256E-42)
            r8 = 0
            if (r6 != r3) goto L8d
            r3 = r7
            goto L8e
        L8d:
            r3 = r8
        L8e:
            java.lang.Object r6 = r14.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L98
            if (r6 != r9) goto La1
        L98:
            S.M0 r6 = new S.M0
            r3 = 4
            r6.<init>(r12, r3)
            r14.t(r6)
        La1:
            oi.l r6 = (p308oi.l) r6
            r14.Y(r8)
            O0.i r3 = V0.L.a(r5, r6)
            r5 = 711794755(0x2a6d2043, float:2.1061022E-13)
            r14.P(r5)
            r5 = r0 & 14
            if (r5 != r1) goto Lb6
            r1 = r7
            goto Lb7
        Lb6:
            r1 = r8
        Lb7:
            boolean r5 = r14.O(r2)
            r1 = r1 | r5
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            if (r0 != r4) goto Lc1
            goto Lc2
        Lc1:
            r7 = r8
        Lc2:
            r0 = r1 | r7
            java.lang.Object r1 = r14.A()
            if (r0 != 0) goto Lcc
            if (r1 != r9) goto Ld4
        Lcc:
            Va.i r1 = new Va.i
            r1.<init>(r10, r13, r2)
            r14.t(r1)
        Ld4:
            oi.l r1 = (p308oi.l) r1
            r14.Y(r8)
            O0.i r0 = S0.l.b(r3, r1)
            S.C2076l.a(r0, r14, r8)
        Le0:
            z0.S0 r14 = r14.a0()
            if (r14 == 0) goto Lf2
            Va.j r0 = new Va.j
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r14.f85921d = r0
        Lf2:
            return
    }

    public static final void d(float r22, java.util.List r23, kotlin.Pair r24, float r25, V0.j0 r26, V0.C2548n r27, java.util.List r28, int r29, java.util.List r30, p506z0.InterfaceC6988n r31, int r32) {
            r2 = r23
            r7 = r28
            r9 = r30
            r10 = r32
            r0 = 1473156531(0x57ce95b3, float:4.542847E14)
            r1 = r31
            z0.q r0 = r1.i(r0)
            r1 = r10 & 6
            r11 = r22
            if (r1 != 0) goto L22
            boolean r1 = r0.d(r11)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r10
            goto L23
        L22:
            r1 = r10
        L23:
            r3 = r10 & 48
            if (r3 != 0) goto L33
            boolean r3 = r0.C(r2)
            if (r3 == 0) goto L30
            r3 = 32
            goto L32
        L30:
            r3 = 16
        L32:
            r1 = r1 | r3
        L33:
            r3 = r10 & 384(0x180, float:5.38E-43)
            r13 = r24
            if (r3 != 0) goto L45
            boolean r3 = r0.O(r13)
            if (r3 == 0) goto L42
            r3 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r3 = 128(0x80, float:1.8E-43)
        L44:
            r1 = r1 | r3
        L45:
            r3 = r10 & 3072(0xc00, float:4.305E-42)
            r4 = r25
            if (r3 != 0) goto L57
            boolean r3 = r0.d(r4)
            if (r3 == 0) goto L54
            r3 = 2048(0x800, float:2.87E-42)
            goto L56
        L54:
            r3 = 1024(0x400, float:1.435E-42)
        L56:
            r1 = r1 | r3
        L57:
            r3 = r10 & 24576(0x6000, float:3.4438E-41)
            r5 = r26
            if (r3 != 0) goto L69
            boolean r3 = r0.O(r5)
            if (r3 == 0) goto L66
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L68
        L66:
            r3 = 8192(0x2000, float:1.148E-41)
        L68:
            r1 = r1 | r3
        L69:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r10
            r6 = r27
            if (r3 != 0) goto L7c
            boolean r3 = r0.O(r6)
            if (r3 == 0) goto L79
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L7b
        L79:
            r3 = 65536(0x10000, float:9.1835E-41)
        L7b:
            r1 = r1 | r3
        L7c:
            r3 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 & r10
            if (r3 != 0) goto L8d
            boolean r3 = r0.C(r7)
            if (r3 == 0) goto L8a
            r3 = 1048576(0x100000, float:1.469368E-39)
            goto L8c
        L8a:
            r3 = 524288(0x80000, float:7.34684E-40)
        L8c:
            r1 = r1 | r3
        L8d:
            r3 = 100663296(0x6000000, float:2.4074124E-35)
            r3 = r3 & r10
            if (r3 != 0) goto L9e
            boolean r3 = r0.C(r9)
            if (r3 == 0) goto L9b
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            goto L9d
        L9b:
            r3 = 33554432(0x2000000, float:9.403955E-38)
        L9d:
            r1 = r1 | r3
        L9e:
            r3 = 34153619(0x2092493, float:1.0075667E-37)
            r3 = r3 & r1
            r8 = 34153618(0x2092492, float:1.0075666E-37)
            if (r3 != r8) goto Lb4
            boolean r3 = r0.j()
            if (r3 != 0) goto Lae
            goto Lb4
        Lae:
            r0.I()
            r4 = r0
            goto L161
        Lb4:
            O0.i$a r3 = O0.i.a.f14365a
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.d(r3, r8)
            O0.e r8 = O0.c.a.f14343e
            r12 = 0
            m1.a0 r8 = S.C2076l.d(r8, r12)
            long r14 = r0.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r0.T()
            O0.i r3 = O0.h.c(r3, r0)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r4 = r0.f86139S
            if (r4 == 0) goto Le3
            r0.H(r12)
            goto Le6
        Le3:
            r0.r()
        Le6:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r4, r0)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r15, r4, r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r14)
            o1.g$a$b r8 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r4, r8)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r4, r0)
            r3 = -54202939(0xfffffffffcc4edc5, float:-8.180102E36)
            r0.P(r3)
            r3 = 0
        L10a:
            r4 = 3
            if (r3 >= r4) goto L158
            java.lang.Object r8 = r2.get(r3)
            r12 = r8
            Ta.f r12 = (Ta.C2381f) r12
            java.lang.Object r8 = r9.get(r3)
            V0.y r8 = (V0.C2558y) r8
            long r14 = r8.f23313a
            java.lang.Object r8 = r7.get(r3)
            r19 = r8
            I.c r19 = (I.C1231c) r19
            r8 = r1 & 910(0x38e, float:1.275E-42)
            int r4 = r1 << 3
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r4 & r16
            r8 = r8 | r16
            r16 = 458752(0x70000, float:6.42848E-40)
            r16 = r4 & r16
            r8 = r8 | r16
            r16 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r16
            r4 = r4 | r8
            r8 = 16777216(0x1000000, float:2.3509887E-38)
            r21 = r4 | r8
            r16 = r25
            r20 = r0
            r17 = r5
            r18 = r6
            r0 = 0
            b(r11, r12, r13, r14, r16, r17, r18, r19, r20, r21)
            r4 = r20
            int r3 = r3 + 1
            r11 = r22
            r13 = r24
            r5 = r26
            r6 = r27
            r0 = r4
            goto L10a
        L158:
            r4 = r0
            r0 = 0
            r4.Y(r0)
            r0 = 1
            r4.Y(r0)
        L161:
            z0.S0 r11 = r4.a0()
            if (r11 == 0) goto L17a
            Va.f r0 = new Va.f
            r1 = r22
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r27
            r8 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L17a:
            return
    }

    public static final void e(kotlin.Pair<O1.f, O1.f> r27, Ta.C2389n r28, p506z0.InterfaceC6988n r29, int r30) {
            r2 = r27
            r11 = r28
            r12 = r30
            java.lang.String r1 = "params"
            kotlin.jvm.internal.l.g(r11, r1)
            r1 = -247558611(0xfffffffff13e8e2d, float:-9.435845E29)
            r3 = r29
            z0.q r9 = r3.i(r1)
            r1 = r12 & 6
            r3 = 2
            if (r1 != 0) goto L24
            boolean r1 = r9.O(r2)
            if (r1 == 0) goto L21
            r1 = 4
            goto L22
        L21:
            r1 = r3
        L22:
            r1 = r1 | r12
            goto L25
        L24:
            r1 = r12
        L25:
            r4 = r12 & 48
            if (r4 != 0) goto L35
            boolean r4 = r9.O(r11)
            if (r4 == 0) goto L32
            r4 = 32
            goto L34
        L32:
            r4 = 16
        L34:
            r1 = r1 | r4
        L35:
            r4 = r1 & 19
            r5 = 18
            if (r4 != r5) goto L47
            boolean r4 = r9.j()
            if (r4 != 0) goto L42
            goto L47
        L42:
            r9.I()
            goto L1a3
        L47:
            Ta.s r4 = Ta.C2393s.f21386a
            r4.getClass()
            Qj.l0 r4 = Ta.C2393s.f21389d
            z0.t0 r4 = C4.f.c(r4, r9)
            Ta.g r5 = Ta.EnumC2382g.ENTRY
            Ta.g r6 = Ta.EnumC2382g.WAIT
            Ta.g r7 = Ta.EnumC2382g.EXIT
            Ta.g r8 = Ta.EnumC2382g.CANCEL
            Ta.g[] r5 = new Ta.EnumC2382g[]{r5, r6, r7, r8}
            java.util.Set r5 = p042bi.n.q0(r5)
            java.lang.Object r6 = r4.getValue()
            Ta.a r6 = (Ta.C2376a) r6
            java.lang.Enum r6 = r6.f21256a
            boolean r5 = r5.contains(r6)
            r6 = 0
            if (r5 == 0) goto L7f
            java.lang.Object r5 = r4.getValue()
            Ta.a r5 = (Ta.C2376a) r5
            Ta.c r5 = r5.f21257b
            Ta.c r7 = Ta.EnumC2378c.RUNNING
            if (r5 != r7) goto L7f
            r14 = 1
            goto L80
        L7f:
            r14 = r6
        L80:
            r5 = -1018041248(0xffffffffc351ec60, float:-209.92334)
            r9.P(r5)
            java.lang.Object r5 = r9.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r7) goto L96
            z0.A0 r5 = new z0.A0
            r5.<init>(r3)
            r9.t(r5)
        L96:
            r18 = r5
            z0.r0 r18 = (p506z0.InterfaceC6996r0) r18
            r3 = -1018039282(0xffffffffc351f40e, float:-209.95334)
            java.lang.Object r3 = J3.C.d(r3, r9, r6)
            r5 = 3
            if (r3 != r7) goto Lfd
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r5)
            r8 = r6
        Laa:
            if (r8 >= r5) goto Lf7
            Ta.f r19 = new Ta.f
            java.lang.String r20 = java.lang.String.valueOf(r8)
            Ta.b$d r10 = new Ta.b$d
            r13 = 1061997773(0x3f4ccccd, float:0.8)
            I.c r13 = I.C1235e.a(r13)
            Ta.g r15 = Ta.EnumC2382g.NONE
            r16 = 1
            float r0 = j(r15)
            I.A r5 = g(r15)
            r6 = 1065353216(0x3f800000, float:1.0)
            r10.<init>(r6, r13, r0, r5)
            Ta.b$d r0 = new Ta.b$d
            r5 = 0
            I.c r6 = I.C1235e.a(r5)
            float r13 = i(r15)
            I.A r15 = f(r15)
            r0.<init>(r5, r6, r13, r15)
            r22 = 0
            r26 = 52
            r24 = 0
            r25 = 0
            r23 = r0
            r21 = r10
            r19.<init>(r20, r21, r22, r23, r24, r25, r26)
            r0 = r19
            r3.add(r0)
            int r8 = r8 + 1
            r5 = 3
            r6 = 0
            goto Laa
        Lf7:
            r16 = 1
            r9.t(r3)
            goto Lff
        Lfd:
            r16 = 1
        Lff:
            r15 = r3
            java.util.List r15 = (java.util.List) r15
            r0 = -1018037036(0xffffffffc351fcd4, float:-209.98761)
            r3 = 0
            java.lang.Object r0 = J3.C.d(r0, r9, r3)
            if (r0 != r7) goto L130
            java.util.ArrayList r0 = new java.util.ArrayList
            r5 = 3
            r0.<init>(r5)
            r6 = r3
        L113:
            if (r6 >= r5) goto L12d
            I.c r8 = new I.c
            float r10 = (float) r3
            O1.f r3 = new O1.f
            r3.<init>(r10)
            I.T0 r10 = I.i1.f6770c
            r13 = 12
            r5 = 0
            r8.<init>(r3, r10, r5, r13)
            r0.add(r8)
            int r6 = r6 + 1
            r3 = 0
            r5 = 3
            goto L113
        L12d:
            r9.t(r0)
        L130:
            r6 = r0
            java.util.List r6 = (java.util.List) r6
            r3 = 0
            r9.Y(r3)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r14)
            r3 = -1018027337(0xffffffffc35222b7, float:-210.1356)
            r9.P(r3)
            boolean r3 = r9.c(r14)
            boolean r5 = r9.O(r4)
            r3 = r3 | r5
            boolean r5 = r9.C(r15)
            r3 = r3 | r5
            boolean r5 = r9.C(r6)
            r3 = r3 | r5
            java.lang.Object r5 = r9.A()
            if (r3 != 0) goto L162
            if (r5 != r7) goto L15d
            goto L162
        L15d:
            r17 = r4
            r16 = r6
            goto L171
        L162:
            Va.k$a r13 = new Va.k$a
            r19 = 0
            r17 = r4
            r16 = r6
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r9.t(r13)
            r5 = r13
        L171:
            oi.p r5 = (p308oi.p) r5
            r3 = 0
            r9.Y(r3)
            p506z0.V.g(r0, r5, r9)
            int r7 = r18.p()
            float r0 = Ta.C2389n.f21350g
            java.lang.Object r0 = r17.getValue()
            Ta.a r0 = (Ta.C2376a) r0
            java.lang.Enum r0 = r0.f21256a
            Ta.g r0 = (Ta.EnumC2382g) r0
            java.lang.String r3 = "bubbleState"
            kotlin.jvm.internal.l.g(r0, r3)
            java.util.List<V0.y> r8 = Ta.C2389n.f21354k
            int r0 = r1 << 6
            r10 = r0 & 896(0x380, float:1.256E-42)
            V0.j0 r4 = r11.f21360f
            V0.n r5 = r11.f21359e
            float r0 = r11.f21357c
            float r3 = r11.f21358d
            r1 = r15
            r6 = r16
            d(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L1a3:
            z0.S0 r0 = r9.a0()
            if (r0 == 0) goto L1b0
            V.q r1 = new V.q
            r1.<init>(r2, r11, r12)
            r0.f85921d = r1
        L1b0:
            return
    }

    public static final I.A f(Ta.EnumC2382g r12) {
            Ta.g r0 = Ta.EnumC2382g.WAIT
            r1 = 2250(0x8ca, float:3.153E-42)
            r2 = 500(0x1f4, float:7.0E-43)
            if (r12 == r0) goto Lf
            Ta.g r3 = Ta.EnumC2382g.EXIT
            if (r12 != r3) goto Ld
            goto Lf
        Ld:
            r5 = r2
            goto L10
        Lf:
            r5 = r1
        L10:
            int r6 = r5 + 500
            if (r12 == r0) goto L1a
            Ta.g r0 = Ta.EnumC2382g.EXIT
            if (r12 != r0) goto L19
            goto L1a
        L19:
            r1 = r2
        L1a:
            int r7 = r6 + r1
            int[] r0 = Va.k.b.f23609a
            int r1 = r12.ordinal()
            r0 = r0[r1]
            r1 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 1
            r8 = 1058642330(0x3f19999a, float:0.6)
            r9 = r4
            r4 = 0
            if (r0 == r9) goto L86
            r9 = 2
            if (r0 == r9) goto L86
            r9 = 3
            if (r0 == r9) goto L86
            r9 = 4
            if (r0 == r9) goto L67
            r12 = 5
            r4 = 0
            if (r0 == r12) goto L43
            r12 = 6
            r0 = 0
            I.R0 r12 = I.C1251m.f(r4, r4, r0, r12)
            return r12
        L43:
            I.X r12 = new I.X
            I.X$b r0 = new I.X$b
            r0.<init>()
            r0.f6689a = r2
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            I.X$a r1 = r0.b(r4, r1)
            I.w r2 = Ta.C2389n.f21353j
            r1.f500b = r2
            java.lang.Float r1 = java.lang.Float.valueOf(r3)
            int r2 = r0.f6689a
            r0.b(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r12.<init>(r0)
            return r12
        L67:
            r0 = r8
            java.lang.Float r8 = java.lang.Float.valueOf(r1)
            r1 = r9
            java.lang.Float r9 = java.lang.Float.valueOf(r3)
            java.lang.Float r10 = java.lang.Float.valueOf(r0)
            float r12 = i(r12)
            java.lang.Float r11 = java.lang.Float.valueOf(r12)
            int r7 = G3.f.a(r7, r6, r1, r6)
            I.Z r12 = Ta.G.a(r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
        L86:
            r0 = r8
            java.lang.Float r8 = java.lang.Float.valueOf(r1)
            java.lang.Float r9 = java.lang.Float.valueOf(r3)
            java.lang.Float r10 = java.lang.Float.valueOf(r0)
            float r12 = i(r12)
            java.lang.Float r11 = java.lang.Float.valueOf(r12)
            I.Z r12 = Ta.G.a(r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    public static final I.A g(Ta.EnumC2382g r11) {
            Ta.g r0 = Ta.EnumC2382g.WAIT
            r1 = 500(0x1f4, float:7.0E-43)
            if (r11 == r0) goto Ld
            Ta.g r2 = Ta.EnumC2382g.EXIT
            if (r11 != r2) goto Lb
            goto Ld
        Lb:
            r4 = r1
            goto L10
        Ld:
            r2 = 2250(0x8ca, float:3.153E-42)
            r4 = r2
        L10:
            int r5 = r4 + 500
            int r6 = r4 + 2750
            int[] r2 = Va.k.b.f23609a
            int r3 = r11.ordinal()
            r2 = r2[r3]
            r3 = 1069547520(0x3fc00000, float:1.5)
            r7 = 1
            r8 = 1072064102(0x3fe66666, float:1.8)
            r9 = 1071225242(0x3fd9999a, float:1.7)
            r10 = r3
            r3 = 0
            if (r2 == r7) goto L81
            r7 = 2
            if (r2 == r7) goto L81
            r7 = 3
            if (r2 == r7) goto L81
            r0 = 4
            if (r2 == r0) goto L63
            r11 = 5
            r0 = 0
            if (r2 == r11) goto L3d
            r11 = 6
            r1 = 0
            I.R0 r11 = I.C1251m.f(r0, r0, r1, r11)
            return r11
        L3d:
            I.X r11 = new I.X
            I.X$b r2 = new I.X$b
            r2.<init>()
            r2.f6689a = r1
            r1 = 1077936128(0x40400000, float:3.0)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            I.X$a r0 = r2.b(r0, r1)
            I.w r1 = Ta.C2389n.f21353j
            r0.f500b = r1
            java.lang.Float r0 = java.lang.Float.valueOf(r10)
            int r1 = r2.f6689a
            r2.b(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r11.<init>(r2)
            return r11
        L63:
            java.lang.Float r7 = java.lang.Float.valueOf(r10)
            r1 = r8
            java.lang.Float r8 = java.lang.Float.valueOf(r9)
            java.lang.Float r9 = java.lang.Float.valueOf(r1)
            float r11 = j(r11)
            java.lang.Float r10 = java.lang.Float.valueOf(r11)
            int r6 = G3.f.a(r6, r5, r0, r5)
            I.Z r11 = Ta.G.a(r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
        L81:
            r1 = r8
            if (r11 != r0) goto L86
            r0 = r10
            goto L89
        L86:
            r0 = 1061997773(0x3f4ccccd, float:0.8)
        L89:
            java.lang.Float r7 = java.lang.Float.valueOf(r0)
            java.lang.Float r8 = java.lang.Float.valueOf(r9)
            java.lang.Float r9 = java.lang.Float.valueOf(r1)
            float r11 = j(r11)
            java.lang.Float r10 = java.lang.Float.valueOf(r11)
            I.Z r11 = Ta.G.a(r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
    }

    public static final float h(Ta.EnumC2382g r2) {
            int[] r0 = Va.k.b.f23609a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 3
            if (r2 == r0) goto L2e
            r0 = 2
            if (r2 == r0) goto L2e
            if (r2 == r1) goto L2e
            r0 = 4
            if (r2 == r0) goto L2e
            r0 = 5
            r1 = 0
            if (r2 == r0) goto L23
            java.util.List<O1.f> r2 = Ta.C2389n.f21351h
            java.lang.Object r2 = r2.get(r1)
            O1.f r2 = (O1.f) r2
            float r2 = r2.f14397a
            return r2
        L23:
            java.util.List<O1.f> r2 = Ta.C2389n.f21351h
            java.lang.Object r2 = r2.get(r1)
            O1.f r2 = (O1.f) r2
            float r2 = r2.f14397a
            return r2
        L2e:
            java.util.List<O1.f> r2 = Ta.C2389n.f21351h
            java.lang.Object r2 = r2.get(r1)
            O1.f r2 = (O1.f) r2
            float r2 = r2.f14397a
            return r2
    }

    public static final float i(Ta.EnumC2382g r1) {
            int[] r0 = Va.k.b.f23609a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L17
            r0 = 2
            if (r1 == r0) goto L17
            r0 = 3
            if (r1 == r0) goto L17
            r0 = 4
            if (r1 == r0) goto L17
            r1 = 1065353216(0x3f800000, float:1.0)
            return r1
        L17:
            r1 = 0
            return r1
    }

    public static final float j(Ta.EnumC2382g r1) {
            int[] r0 = Va.k.b.f23609a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L1d
            r0 = 2
            if (r1 == r0) goto L1d
            r0 = 3
            if (r1 == r0) goto L1d
            r0 = 4
            if (r1 == r0) goto L1d
            r0 = 5
            if (r1 == r0) goto L1a
            r1 = 1065353216(0x3f800000, float:1.0)
            return r1
        L1a:
            r1 = 1069547520(0x3fc00000, float:1.5)
            return r1
        L1d:
            r1 = 1077936128(0x40400000, float:3.0)
            return r1
    }
}
