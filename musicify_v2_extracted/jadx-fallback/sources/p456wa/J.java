package p456wa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q7.c f81915a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Z2.I0 f81916b = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$BottomShader$1$1", f = "ReplayBackgroundShader.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f81917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f81918b;

        /* JADX INFO: renamed from: wa.J$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$BottomShader$1$1$1", f = "ReplayBackgroundShader.kt", l = {305}, m = "invokeSuspend")
        public static final class C0868a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f81919a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f81920b;

            public C0868a(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super wa.J.a.C0868a> r2) {
                    r0 = this;
                    r0.f81920b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    wa.J$a$a r1 = new wa.J$a$a
                    I.c<java.lang.Float, I.o> r0 = r0.f81920b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    wa.J$a$a r0 = (wa.J.a.C0868a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f81919a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r8)
                    goto L3e
                Ld:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L15:
                    p020ai.r.b(r8)
                    r8 = r2
                    java.lang.Float r2 = new java.lang.Float
                    r1 = 1135869952(0x43b40000, float:360.0)
                    r2.<init>(r1)
                    I.C r1 = I.D.f6597d
                    r3 = 16000(0x3e80, float:2.2421E-41)
                    r4 = 0
                    r5 = 2
                    I.R0 r1 = I.C1251m.f(r3, r4, r1, r5)
                    r3 = 6
                    r4 = 0
                    I.M r3 = I.C1251m.a(r1, r4, r3)
                    r7.f81919a = r8
                    r6 = 12
                    I.c<java.lang.Float, I.o> r1 = r7.f81920b
                    r5 = r7
                    java.lang.Object r7 = I.C1231c.c(r1, r2, r3, r4, r5, r6)
                    if (r7 != r0) goto L3e
                    return r0
                L3e:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public a(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super wa.J.a> r2) {
                r0 = this;
                r0.f81918b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                wa.J$a r0 = new wa.J$a
                I.c<java.lang.Float, I.o> r1 = r1.f81918b
                r0.<init>(r1, r3)
                r0.f81917a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                wa.J$a r0 = (wa.J.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                java.lang.Object r3 = r2.f81917a
                Nj.G r3 = (Nj.G) r3
                wa.J$a$a r0 = new wa.J$a$a
                I.c<java.lang.Float, I.o> r2 = r2.f81918b
                r1 = 0
                r0.<init>(r2, r1)
                r2 = 3
                Nj.C1699g.c(r3, r1, r1, r0, r2)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$BottomShader$2$1", f = "ReplayBackgroundShader.kt", l = {337}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f81921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U.L f81922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f81923c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6995q0 f81924d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p506z0.InterfaceC6995q0 f81925a;

            public a(p506z0.InterfaceC6995q0 r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f81925a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Number r1 = (java.lang.Number) r1
                    float r1 = r1.floatValue()
                    z0.q0 r0 = r0.f81925a
                    r0.o(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public b(U.L r1, float r2, p506z0.InterfaceC6995q0 r3, kotlin.coroutines.Continuation<? super wa.J.b> r4) {
                r0 = this;
                r0.f81922b = r1
                r0.f81923c = r2
                r0.f81924d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                wa.J$b r3 = new wa.J$b
                float r0 = r2.f81923c
                z0.q0 r1 = r2.f81924d
                U.L r2 = r2.f81922b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                wa.J$b r0 = (wa.J.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f81921a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L35
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                wa.K r5 = new wa.K
                U.L r1 = r4.f81922b
                float r3 = r4.f81923c
                r5.<init>(r1, r3)
                Qj.m0 r5 = C4.f.l(r5)
                wa.J$b$a r1 = new wa.J$b$a
                z0.q0 r3 = r4.f81924d
                r1.<init>(r3)
                r4.f81921a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$TopShader$1$1", f = "ReplayBackgroundShader.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f81926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f81927b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayBackgroundShaderKt$TopShader$1$1$1", f = "ReplayBackgroundShader.kt", l = {119}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f81928a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f81929b;

            public a(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super wa.J.c.a> r2) {
                    r0 = this;
                    r0.f81929b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    wa.J$c$a r1 = new wa.J$c$a
                    I.c<java.lang.Float, I.o> r0 = r0.f81929b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    wa.J$c$a r0 = (wa.J.c.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f81928a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r8)
                    goto L3e
                Ld:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L15:
                    p020ai.r.b(r8)
                    r8 = r2
                    java.lang.Float r2 = new java.lang.Float
                    r1 = 1135869952(0x43b40000, float:360.0)
                    r2.<init>(r1)
                    I.C r1 = I.D.f6597d
                    r3 = 16000(0x3e80, float:2.2421E-41)
                    r4 = 0
                    r5 = 2
                    I.R0 r1 = I.C1251m.f(r3, r4, r1, r5)
                    r3 = 6
                    r4 = 0
                    I.M r3 = I.C1251m.a(r1, r4, r3)
                    r7.f81928a = r8
                    r6 = 12
                    I.c<java.lang.Float, I.o> r1 = r7.f81929b
                    r5 = r7
                    java.lang.Object r7 = I.C1231c.c(r1, r2, r3, r4, r5, r6)
                    if (r7 != r0) goto L3e
                    return r0
                L3e:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public c(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super wa.J.c> r2) {
                r0 = this;
                r0.f81927b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                wa.J$c r0 = new wa.J$c
                I.c<java.lang.Float, I.o> r1 = r1.f81927b
                r0.<init>(r1, r3)
                r0.f81926a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                wa.J$c r0 = (wa.J.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                java.lang.Object r3 = r2.f81926a
                Nj.G r3 = (Nj.G) r3
                wa.J$c$a r0 = new wa.J$c$a
                I.c<java.lang.Float, I.o> r2 = r2.f81927b
                r1 = 0
                r0.<init>(r2, r1)
                r2 = 3
                Nj.C1699g.c(r3, r1, r1, r0, r2)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            Q7.c r0 = new Q7.c
            r1 = 3
            r0.<init>(r1)
            p456wa.J.f81915a = r0
            Z2.I0 r0 = new Z2.I0
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            p456wa.J.f81916b = r0
            return
    }

    public static final void a(int r22, int r23, U.L r24, p506z0.InterfaceC6988n r25) {
            r0 = r22
            r1 = r23
            r11 = r24
            r2 = 1816119288(0x6c3fc7f8, float:9.273966E26)
            r3 = r25
            z0.q r12 = r3.i(r2)
            boolean r2 = r12.e(r0)
            r3 = 4
            if (r2 == 0) goto L18
            r2 = r3
            goto L19
        L18:
            r2 = 2
        L19:
            r2 = r2 | r1
            boolean r5 = r12.O(r11)
            r6 = 32
            if (r5 == 0) goto L24
            r5 = r6
            goto L26
        L24:
            r5 = 16
        L26:
            r2 = r2 | r5
            r5 = r2 & 19
            r7 = 18
            if (r5 != r7) goto L39
            boolean r5 = r12.j()
            if (r5 != 0) goto L34
            goto L39
        L34:
            r12.I()
            goto L163
        L39:
            z0.T r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r7 = r12.y(r5)
            android.content.res.Configuration r7 = (android.content.res.Configuration) r7
            int r7 = r7.screenWidthDp
            float r7 = (float) r7
            int r7 = com.apple.android.music.utils.ExtensionsKt.f(r7, r12)
            java.lang.Object r5 = r12.y(r5)
            android.content.res.Configuration r5 = (android.content.res.Configuration) r5
            int r5 = r5.screenHeightDp
            float r5 = (float) r5
            int r5 = com.apple.android.music.utils.ExtensionsKt.f(r5, r12)
            float r7 = (float) r7
            r8 = 1073741824(0x40000000, float:2.0)
            float r8 = r7 / r8
            float r5 = (float) r5
            r9 = 1077936128(0x40400000, float:3.0)
            float r5 = r5 / r9
            int r8 = java.lang.Float.floatToRawIntBits(r8)
            long r8 = (long) r8
            int r10 = java.lang.Float.floatToRawIntBits(r5)
            long r13 = (long) r10
            long r8 = r8 << r6
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r13 = r13 & r15
            long r8 = r8 | r13
            r10 = 1069547520(0x3fc00000, float:1.5)
            float r7 = r7 / r10
            float r10 = p456wa.F0.f81892f
            int r10 = com.apple.android.music.utils.ExtensionsKt.f(r10, r12)
            float r10 = (float) r10
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r13 = (long) r7
            int r7 = java.lang.Float.floatToRawIntBits(r10)
            r25 = r6
            long r6 = (long) r7
            long r13 = r13 << r25
            long r6 = r6 & r15
            long r6 = r6 | r13
            int r10 = java.lang.Float.floatToRawIntBits(r5)
            long r13 = (long) r10
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r5
            long r13 = r13 << r25
            long r4 = r4 & r15
            long r4 = r4 | r13
            r13 = r2 & 14
            java.util.List r14 = p456wa.P0.a(r12, r0)
            r15 = r14
            java.util.Collection r15 = (java.util.Collection) r15
            if (r15 == 0) goto L171
            boolean r15 = r15.isEmpty()
            if (r15 == 0) goto Lab
            goto L171
        Lab:
            r15 = 1290488495(0x4ceb4aaf, float:1.2336063E8)
            r12.P(r15)
            r10 = 1
            if (r13 != r3) goto Lb7
            r16 = r10
            goto Lb9
        Lb7:
            r16 = 0
        Lb9:
            java.lang.Object r3 = r12.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r16 != 0) goto Lc3
            if (r3 != r15) goto Ld6
        Lc3:
            java.lang.Object r3 = r14.get(r10)
            V0.y r3 = (V0.C2558y) r3
            long r10 = r3.f23313a
            android.graphics.Bitmap r3 = p456wa.L.a(r10, r8)
            z0.C0 r3 = C4.f.h(r3)
            r12.t(r3)
        Ld6:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            r10 = 0
            r12.Y(r10)
            r10 = 1290497070(0x4ceb6c2e, float:1.2342923E8)
            r12.P(r10)
            r10 = 4
            if (r13 != r10) goto Le7
            r10 = 1
            goto Le8
        Le7:
            r10 = 0
        Le8:
            java.lang.Object r11 = r12.A()
            if (r10 != 0) goto Lf0
            if (r11 != r15) goto L104
        Lf0:
            r10 = 0
            java.lang.Object r11 = r14.get(r10)
            V0.y r11 = (V0.C2558y) r11
            long r10 = r11.f23313a
            android.graphics.Bitmap r10 = p456wa.L.a(r10, r6)
            z0.C0 r11 = C4.f.h(r10)
            r12.t(r11)
        L104:
            z0.t0 r11 = (p506z0.InterfaceC7000t0) r11
            r10 = 0
            r12.Y(r10)
            r10 = 1290505581(0x4ceb8d6d, float:1.2349732E8)
            r12.P(r10)
            r10 = 4
            if (r13 != r10) goto L115
            r10 = 1
            goto L116
        L115:
            r10 = 0
        L116:
            java.lang.Object r13 = r12.A()
            if (r10 != 0) goto L11e
            if (r13 != r15) goto L132
        L11e:
            r10 = 2
            java.lang.Object r10 = r14.get(r10)
            V0.y r10 = (V0.C2558y) r10
            long r13 = r10.f23313a
            android.graphics.Bitmap r10 = p456wa.L.a(r13, r4)
            z0.C0 r13 = C4.f.h(r10)
            r12.t(r13)
        L132:
            z0.t0 r13 = (p506z0.InterfaceC7000t0) r13
            r10 = 0
            r12.Y(r10)
            java.lang.Object r3 = r3.getValue()
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            java.lang.Object r10 = r11.getValue()
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            java.lang.Object r11 = r13.getValue()
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            int r2 = r2 << 15
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r2
            r2 = r3
            r3 = r10
            r17 = r11
            r11 = r24
            r18 = r4
            r4 = r17
            r20 = r8
            r9 = r18
            r7 = r6
            r5 = r20
            b(r2, r3, r4, r5, r7, r9, r11, r12, r13)
        L163:
            z0.S0 r2 = r12.a0()
            if (r2 == 0) goto L17e
            wa.G r3 = new wa.G
            r3.<init>(r0, r11, r1)
            r2.f85921d = r3
            return
        L171:
            z0.S0 r2 = r12.a0()
            if (r2 == 0) goto L17e
            wa.F r3 = new wa.F
            r3.<init>(r0, r11, r1)
            r2.f85921d = r3
        L17e:
            return
    }

    public static final void b(android.graphics.Bitmap r23, android.graphics.Bitmap r24, android.graphics.Bitmap r25, long r26, long r28, long r30, U.L r32, p506z0.InterfaceC6988n r33, int r34) {
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r6 = r28
            r8 = r30
            r10 = r32
            r11 = r34
            r0 = -1297044487(0xffffffffb2b0abf9, float:-2.05673E-8)
            r12 = r33
            z0.q r0 = r12.i(r0)
            r12 = r11 & 6
            if (r12 != 0) goto L28
            boolean r12 = r0.C(r1)
            if (r12 == 0) goto L25
            r12 = 4
            goto L26
        L25:
            r12 = 2
        L26:
            r12 = r12 | r11
            goto L29
        L28:
            r12 = r11
        L29:
            r13 = r11 & 48
            r19 = 32
            if (r13 != 0) goto L3b
            boolean r13 = r0.C(r2)
            if (r13 == 0) goto L38
            r13 = r19
            goto L3a
        L38:
            r13 = 16
        L3a:
            r12 = r12 | r13
        L3b:
            r13 = r11 & 384(0x180, float:5.38E-43)
            if (r13 != 0) goto L4b
            boolean r13 = r0.C(r3)
            if (r13 == 0) goto L48
            r13 = 256(0x100, float:3.59E-43)
            goto L4a
        L48:
            r13 = 128(0x80, float:1.8E-43)
        L4a:
            r12 = r12 | r13
        L4b:
            r13 = r11 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L5b
            boolean r13 = r0.f(r4)
            if (r13 == 0) goto L58
            r13 = 2048(0x800, float:2.87E-42)
            goto L5a
        L58:
            r13 = 1024(0x400, float:1.435E-42)
        L5a:
            r12 = r12 | r13
        L5b:
            r13 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L6b
            boolean r13 = r0.f(r6)
            if (r13 == 0) goto L68
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L6a
        L68:
            r13 = 8192(0x2000, float:1.148E-41)
        L6a:
            r12 = r12 | r13
        L6b:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r11
            if (r13 != 0) goto L7c
            boolean r13 = r0.f(r8)
            if (r13 == 0) goto L79
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L7b
        L79:
            r13 = 65536(0x10000, float:9.1835E-41)
        L7b:
            r12 = r12 | r13
        L7c:
            r13 = 1572864(0x180000, float:2.204052E-39)
            r13 = r13 & r11
            if (r13 != 0) goto L8d
            boolean r13 = r0.O(r10)
            if (r13 == 0) goto L8a
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L8c
        L8a:
            r13 = 524288(0x80000, float:7.34684E-40)
        L8c:
            r12 = r12 | r13
        L8d:
            r13 = 599187(0x92493, float:8.3964E-40)
            r13 = r13 & r12
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r13 != r15) goto La3
            boolean r13 = r0.j()
            if (r13 != 0) goto L9d
            goto La3
        L9d:
            r0.I()
            r9 = r0
            goto L361
        La3:
            float r13 = p456wa.F0.f81895i
            int r13 = com.apple.android.music.utils.ExtensionsKt.f(r13, r0)
            r15 = 1920897613(0x727e924d, float:5.0423078E30)
            r0.P(r15)
            java.lang.Object r15 = r0.A()
            r33 = r13
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            r14 = 0
            if (r15 != r13) goto Lc1
            I.c r15 = I.C1235e.a(r14)
            r0.t(r15)
        Lc1:
            I.c r15 = (I.C1231c) r15
            r14 = 0
            r0.Y(r14)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            r4 = 1920899638(0x727e9a36, float:5.0429198E30)
            r0.P(r4)
            boolean r4 = r0.C(r15)
            java.lang.Object r5 = r0.A()
            r20 = r4
            r4 = 0
            if (r20 != 0) goto Lde
            if (r5 != r13) goto Le6
        Lde:
            wa.J$a r5 = new wa.J$a
            r5.<init>(r15, r4)
            r0.t(r5)
        Le6:
            oi.p r5 = (p308oi.p) r5
            r4 = 0
            r0.Y(r4)
            p506z0.V.g(r14, r5, r0)
            z0.T r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r4 = r0.y(r4)
            android.content.res.Configuration r4 = (android.content.res.Configuration) r4
            int r4 = r4.screenHeightDp
            float r4 = (float) r4
            int r4 = com.apple.android.music.utils.ExtensionsKt.f(r4, r0)
            float r4 = (float) r4
            r5 = 1920915054(0x727ed66e, float:5.047579E30)
            r0.P(r5)
            java.lang.Object r5 = r0.A()
            if (r5 != r13) goto L113
            z0.z0 r5 = new z0.z0
            r5.<init>(r4)
            r0.t(r5)
        L113:
            z0.q0 r5 = (p506z0.InterfaceC6995q0) r5
            r14 = 0
            r0.Y(r14)
            r14 = 1920919177(0x727ee689, float:5.048825E30)
            r0.P(r14)
            r14 = 3670016(0x380000, float:5.142788E-39)
            r12 = r12 & r14
            r14 = 1048576(0x100000, float:1.469368E-39)
            if (r12 != r14) goto L128
            r12 = 1
            goto L129
        L128:
            r12 = 0
        L129:
            boolean r14 = r0.d(r4)
            r12 = r12 | r14
            java.lang.Object r14 = r0.A()
            if (r12 != 0) goto L139
            if (r14 != r13) goto L137
            goto L139
        L137:
            r12 = 0
            goto L142
        L139:
            wa.J$b r14 = new wa.J$b
            r12 = 0
            r14.<init>(r10, r4, r5, r12)
            r0.t(r14)
        L142:
            oi.p r14 = (p308oi.p) r14
            r4 = 0
            r0.Y(r4)
            p506z0.V.g(r10, r14, r0)
            float r4 = p456wa.F0.f81894h
            int r4 = com.apple.android.music.utils.ExtensionsKt.f(r4, r0)
            float r4 = (float) r4
            r14 = 1920951446(0x727f6496, float:5.0585778E30)
            r0.P(r14)
            java.lang.Object r14 = r0.A()
            if (r14 != r13) goto L17e
            int r14 = android.os.Build.VERSION.SDK_INT
            r12 = 31
            if (r14 < r12) goto L176
            android.graphics.Shader$TileMode r12 = android.graphics.Shader.TileMode.CLAMP
            android.graphics.RenderEffect r4 = J3.S.a(r4, r4)
            java.lang.String r12 = "createBlurEffect(...)"
            kotlin.jvm.internal.l.f(r4, r12)
            V0.n r12 = new V0.n
            r12.<init>(r4)
            r4 = r12
            goto L177
        L176:
            r4 = 0
        L177:
            z0.C0 r14 = C4.f.h(r4)
            r0.t(r14)
        L17e:
            z0.t0 r14 = (p506z0.InterfaceC7000t0) r14
            r4 = 0
            r0.Y(r4)
            z0.E1 r4 = Rb.n.f17007b
            java.lang.Object r4 = r0.y(r4)
            mh.w r4 = (p268mh.C5525w) r4
            O0.i$a r12 = O0.i.a.f14365a
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.d(r12, r6)
            if (r4 == 0) goto L19c
            r7 = 6
            r8 = 0
            O0.i r6 = Gj.f.k(r6, r4, r8, r7)
        L19c:
            r4 = 1920974262(0x727fbdb6, float:5.0654735E30)
            r0.P(r4)
            java.lang.Object r4 = r0.A()
            if (r4 != r13) goto L1b1
            Y9.b r4 = new Y9.b
            r7 = 2
            r4.<init>(r14, r7, r5)
            r0.t(r4)
        L1b1:
            oi.l r4 = (p308oi.l) r4
            r14 = 0
            r0.Y(r14)
            O0.i r4 = V0.L.a(r6, r4)
            O0.e r5 = O0.c.a.f14339a
            m1.a0 r5 = S.C2076l.d(r5, r14)
            long r6 = r0.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r0.T()
            O0.i r4 = O0.h.c(r4, r0)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r9 = r0.f86139S
            if (r9 == 0) goto L1e1
            r0.H(r8)
            goto L1e4
        L1e1:
            r0.r()
        L1e4:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r8, r0)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r5, r0)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r5, r0)
            S.q r4 = S.C2086q.f18836a
            r5 = 71713435(0x446429b, float:2.3305372E-36)
            r0.P(r5)
            O0.e r5 = O0.c.a.f14345g
            r8 = 1073741824(0x40000000, float:2.0)
            if (r1 == 0) goto L2a6
            Z2.I0 r9 = p456wa.J.f81916b
            java.lang.Object r14 = r15.d()
            r21 = 4294967295(0xffffffff, double:2.1219957905E-314)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r33)
            java.lang.Object r6 = r9.invoke(r14, r6)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            Q7.c r7 = p456wa.J.f81915a
            java.lang.Object r9 = r15.d()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r33)
            java.lang.Object r7 = r7.invoke(r9, r14)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            long r14 = r26 & r21
            int r9 = (int) r14
            float r9 = java.lang.Float.intBitsToFloat(r9)
            float r9 = r9 / r8
            int r9 = (int) r9
            z0.E1 r14 = Rb.n.f17008c
            java.lang.Object r14 = r0.y(r14)
            bc.l r14 = (p036bc.l) r14
            boolean r14 = r14.f35819d
            if (r14 == 0) goto L254
            r14 = 1092616192(0x41200000, float:10.0)
            goto L256
        L254:
            r14 = -1054867456(0xffffffffc1200000, float:-10.0)
        L256:
            O0.i r15 = r4.a(r12, r5)
            O0.i r14 = p242la.C5335f0.G(r15, r14)
            r15 = 71734805(0x4469615, float:2.3343702E-36)
            r0.P(r15)
            boolean r15 = r0.e(r6)
            boolean r16 = r0.e(r9)
            r15 = r15 | r16
            boolean r16 = r0.e(r7)
            r15 = r15 | r16
            r33 = r8
            java.lang.Object r8 = r0.A()
            if (r15 != 0) goto L27e
            if (r8 != r13) goto L286
        L27e:
            wa.z r8 = new wa.z
            r8.<init>(r6, r9, r7)
            r0.t(r8)
        L286:
            oi.l r8 = (p308oi.l) r8
            r6 = 0
            r0.Y(r6)
            O0.i r14 = S.D0.a(r14, r8)
            r7 = r12
            V0.g r12 = new V0.g
            r12.<init>(r1)
            r8 = r13
            r13 = 0
            r15 = 0
            r17 = 48
            r18 = 248(0xf8, float:3.48E-43)
            r16 = r0
            r0 = 1
            K.A0.c(r12, r13, r14, r15, r16, r17, r18)
            r9 = r16
            goto L2b2
        L2a6:
            r9 = r0
            r33 = r8
            r7 = r12
            r8 = r13
            r0 = 1
            r6 = 0
            r21 = 4294967295(0xffffffff, double:2.1219957905E-314)
        L2b2:
            r9.Y(r6)
            r12 = 71746477(0x446c3ad, float:2.3364638E-36)
            r9.P(r12)
            if (r2 == 0) goto L30c
            float r12 = p456wa.F0.f81893g
            int r12 = com.apple.android.music.utils.ExtensionsKt.f(r12, r9)
            long r13 = r28 & r21
            int r13 = (int) r13
            float r13 = java.lang.Float.intBitsToFloat(r13)
            float r13 = r13 / r33
            int r13 = (int) r13
            O0.e r14 = O0.c.a.f14347i
            O0.i r14 = r4.a(r7, r14)
            r15 = 71757339(0x446ee1b, float:2.338412E-36)
            r9.P(r15)
            boolean r15 = r9.e(r12)
            boolean r16 = r9.e(r13)
            r15 = r15 | r16
            java.lang.Object r0 = r9.A()
            if (r15 != 0) goto L2eb
            if (r0 != r8) goto L2f3
        L2eb:
            wa.A r0 = new wa.A
            r0.<init>(r12, r13)
            r9.t(r0)
        L2f3:
            oi.l r0 = (p308oi.l) r0
            r9.Y(r6)
            O0.i r14 = S.D0.a(r14, r0)
            V0.g r12 = new V0.g
            r12.<init>(r2)
            r13 = 0
            r15 = 0
            r17 = 48
            r18 = 248(0xf8, float:3.48E-43)
            r16 = r9
            K.A0.c(r12, r13, r14, r15, r16, r17, r18)
        L30c:
            r9.Y(r6)
            r0 = 71768084(0x4471814, float:2.3403394E-36)
            r9.P(r0)
            if (r3 == 0) goto L35a
            long r12 = r30 >> r19
            int r0 = (int) r12
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r0 = r0 / r33
            int r0 = (int) r0
            int r0 = r0 * (-1)
            O0.i r4 = r4.a(r7, r5)
            r5 = 71776467(0x44738d3, float:2.341843E-36)
            r9.P(r5)
            boolean r5 = r9.e(r0)
            java.lang.Object r7 = r9.A()
            if (r5 != 0) goto L339
            if (r7 != r8) goto L341
        L339:
            wa.B r7 = new wa.B
            r7.<init>(r0)
            r9.t(r7)
        L341:
            oi.l r7 = (p308oi.l) r7
            r9.Y(r6)
            O0.i r14 = S.D0.a(r4, r7)
            V0.g r12 = new V0.g
            r12.<init>(r3)
            r13 = 0
            r15 = 0
            r17 = 48
            r18 = 248(0xf8, float:3.48E-43)
            r16 = r9
            K.A0.c(r12, r13, r14, r15, r16, r17, r18)
        L35a:
            r9.Y(r6)
            r0 = 1
            r9.Y(r0)
        L361:
            z0.S0 r12 = r9.a0()
            if (r12 == 0) goto L374
            wa.C r0 = new wa.C
            r4 = r26
            r6 = r28
            r8 = r30
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11)
            r12.f85921d = r0
        L374:
            return
    }

    public static final void c(int r19, p308oi.a<java.lang.Float> r20, p308oi.a<java.lang.Float> r21, p506z0.InterfaceC6988n r22, int r23) {
            r0 = r19
            r4 = r20
            r5 = r21
            r8 = r23
            java.lang.String r1 = "alpha"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "translateY"
            kotlin.jvm.internal.l.g(r5, r1)
            r1 = 1874533931(0x6fbb1e2b, float:1.1582034E29)
            r2 = r22
            z0.q r6 = r2.i(r1)
            boolean r1 = r6.e(r0)
            r2 = 4
            if (r1 == 0) goto L24
            r1 = r2
            goto L25
        L24:
            r1 = 2
        L25:
            r1 = r1 | r8
            r7 = r1 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r7 != r9) goto L38
            boolean r7 = r6.j()
            if (r7 != 0) goto L33
            goto L38
        L33:
            r6.I()
            goto L16c
        L38:
            z0.T r7 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r9 = r6.y(r7)
            android.content.res.Configuration r9 = (android.content.res.Configuration) r9
            int r9 = r9.screenWidthDp
            float r9 = (float) r9
            int r9 = com.apple.android.music.utils.ExtensionsKt.f(r9, r6)
            java.lang.Object r7 = r6.y(r7)
            android.content.res.Configuration r7 = (android.content.res.Configuration) r7
            int r7 = r7.screenHeightDp
            float r7 = (float) r7
            int r7 = com.apple.android.music.utils.ExtensionsKt.f(r7, r6)
            float r9 = (float) r9
            r10 = 1073741824(0x40000000, float:2.0)
            float r10 = r9 / r10
            float r11 = p456wa.F0.f81887a
            int r11 = com.apple.android.music.utils.ExtensionsKt.f(r11, r6)
            float r11 = (float) r11
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r12 = (long) r10
            int r10 = java.lang.Float.floatToRawIntBits(r11)
            long r10 = (long) r10
            r14 = 32
            long r12 = r12 << r14
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r10 & r15
            long r10 = r10 | r12
            float r12 = p456wa.F0.f81890d
            int r12 = com.apple.android.music.utils.ExtensionsKt.f(r12, r6)
            float r12 = (float) r12
            float r7 = (float) r7
            r13 = 1075838976(0x40200000, float:2.5)
            float r7 = r7 / r13
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r12 = (long) r12
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            r22 = r14
            r17 = r15
            long r14 = (long) r7
            long r12 = r12 << r22
            long r14 = r14 & r17
            long r12 = r12 | r14
            r7 = 1069547520(0x3fc00000, float:1.5)
            float r9 = r9 / r7
            float r7 = p456wa.F0.f81891e
            int r7 = com.apple.android.music.utils.ExtensionsKt.f(r7, r6)
            float r7 = (float) r7
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            long r14 = (long) r9
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r3 = (long) r7
            long r14 = r14 << r22
            long r3 = r3 & r17
            long r3 = r3 | r14
            r1 = r1 & 14
            java.util.List r7 = p456wa.P0.a(r6, r0)
            r14 = r7
            java.util.Collection r14 = (java.util.Collection) r14
            if (r14 == 0) goto Lbc
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto Lc0
        Lbc:
            r4 = r20
            goto L17a
        Lc0:
            r14 = 465351509(0x1bbcb355, float:3.1217882E-22)
            r6.P(r14)
            r15 = 1
            if (r1 != r2) goto Lcc
            r16 = r15
            goto Lce
        Lcc:
            r16 = 0
        Lce:
            java.lang.Object r9 = r6.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r16 != 0) goto Ld8
            if (r9 != r2) goto Leb
        Ld8:
            java.lang.Object r9 = r7.get(r15)
            V0.y r9 = (V0.C2558y) r9
            long r14 = r9.f23313a
            android.graphics.Bitmap r9 = p456wa.L.a(r14, r10)
            z0.C0 r9 = C4.f.h(r9)
            r6.t(r9)
        Leb:
            z0.t0 r9 = (p506z0.InterfaceC7000t0) r9
            r10 = 0
            r6.Y(r10)
            r10 = 465360084(0x1bbcd4d4, float:3.1239528E-22)
            r6.P(r10)
            r10 = 4
            if (r1 != r10) goto Lfc
            r10 = 1
            goto Lfd
        Lfc:
            r10 = 0
        Lfd:
            java.lang.Object r11 = r6.A()
            if (r10 != 0) goto L105
            if (r11 != r2) goto L107
        L105:
            r10 = 0
            goto L109
        L107:
            r10 = 0
            goto L11c
        L109:
            java.lang.Object r11 = r7.get(r10)
            V0.y r11 = (V0.C2558y) r11
            long r14 = r11.f23313a
            android.graphics.Bitmap r11 = p456wa.L.a(r14, r12)
            z0.C0 r11 = C4.f.h(r11)
            r6.t(r11)
        L11c:
            z0.t0 r11 = (p506z0.InterfaceC7000t0) r11
            r6.Y(r10)
            r10 = 465368595(0x1bbcf613, float:3.1261013E-22)
            r6.P(r10)
            r10 = 4
            if (r1 != r10) goto L12c
            r15 = 1
            goto L12d
        L12c:
            r15 = 0
        L12d:
            java.lang.Object r1 = r6.A()
            if (r15 != 0) goto L135
            if (r1 != r2) goto L149
        L135:
            r1 = 2
            java.lang.Object r1 = r7.get(r1)
            V0.y r1 = (V0.C2558y) r1
            long r1 = r1.f23313a
            android.graphics.Bitmap r1 = p456wa.L.a(r1, r3)
            z0.C0 r1 = C4.f.h(r1)
            r6.t(r1)
        L149:
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r10 = 0
            r6.Y(r10)
            java.lang.Object r2 = r9.getValue()
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            java.lang.Object r3 = r11.getValue()
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            java.lang.Object r1 = r1.getValue()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r7 = 27648(0x6c00, float:3.8743E-41)
            r4 = r3
            r3 = r1
            r1 = r2
            r2 = r4
            r4 = r20
            d(r1, r2, r3, r4, r5, r6, r7)
        L16c:
            z0.S0 r1 = r6.a0()
            if (r1 == 0) goto L187
            wa.E r2 = new wa.E
            r2.<init>(r0, r4, r5, r8)
            r1.f85921d = r2
            return
        L17a:
            z0.S0 r1 = r6.a0()
            if (r1 == 0) goto L187
            wa.D r2 = new wa.D
            r2.<init>(r0, r4, r5, r8)
            r1.f85921d = r2
        L187:
            return
    }

    public static final void d(android.graphics.Bitmap r16, android.graphics.Bitmap r17, android.graphics.Bitmap r18, p308oi.a<java.lang.Float> r19, p308oi.a<java.lang.Float> r20, p506z0.InterfaceC6988n r21, int r22) {
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r22
            r0 = 404652917(0x181e8375, float:2.048739E-24)
            r7 = r21
            z0.q r11 = r7.i(r0)
            r0 = r6 & 6
            if (r0 != 0) goto L24
            boolean r0 = r11.C(r1)
            if (r0 == 0) goto L21
            r0 = 4
            goto L22
        L21:
            r0 = 2
        L22:
            r0 = r0 | r6
            goto L25
        L24:
            r0 = r6
        L25:
            r7 = r6 & 48
            if (r7 != 0) goto L35
            boolean r7 = r11.C(r2)
            if (r7 == 0) goto L32
            r7 = 32
            goto L34
        L32:
            r7 = 16
        L34:
            r0 = r0 | r7
        L35:
            r7 = r6 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L45
            boolean r7 = r11.C(r3)
            if (r7 == 0) goto L42
            r7 = 256(0x100, float:3.59E-43)
            goto L44
        L42:
            r7 = 128(0x80, float:1.8E-43)
        L44:
            r0 = r0 | r7
        L45:
            r7 = r6 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L55
            boolean r7 = r11.C(r4)
            if (r7 == 0) goto L52
            r7 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r7 = 1024(0x400, float:1.435E-42)
        L54:
            r0 = r0 | r7
        L55:
            r7 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L65
            boolean r7 = r11.C(r5)
            if (r7 == 0) goto L62
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L64
        L62:
            r7 = 8192(0x2000, float:1.148E-41)
        L64:
            r0 = r0 | r7
        L65:
            r7 = r0 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            if (r7 != r10) goto L77
            boolean r7 = r11.j()
            if (r7 != 0) goto L72
            goto L77
        L72:
            r11.I()
            goto L2c3
        L77:
            float r7 = p456wa.F0.f81895i
            int r7 = com.apple.android.music.utils.ExtensionsKt.f(r7, r11)
            r10 = 903031795(0x35d32bf3, float:1.5733516E-6)
            r11.P(r10)
            java.lang.Object r10 = r11.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            r12 = 0
            if (r10 != r14) goto L93
            I.c r10 = I.C1235e.a(r12)
            r11.t(r10)
        L93:
            I.c r10 = (I.C1231c) r10
            r15 = 0
            r11.Y(r15)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            r9 = 903033820(0x35d333dc, float:1.5735818E-6)
            r11.P(r9)
            boolean r9 = r11.C(r10)
            java.lang.Object r8 = r11.A()
            r12 = 0
            if (r9 != 0) goto Lae
            if (r8 != r14) goto Lb6
        Lae:
            wa.J$c r8 = new wa.J$c
            r8.<init>(r10, r12)
            r11.t(r8)
        Lb6:
            oi.p r8 = (p308oi.p) r8
            r11.Y(r15)
            p506z0.V.g(r13, r8, r11)
            float r8 = p456wa.F0.f81894h
            int r8 = com.apple.android.music.utils.ExtensionsKt.f(r8, r11)
            float r8 = (float) r8
            r9 = 903048636(0x35d36dbc, float:1.5752662E-6)
            r11.P(r9)
            java.lang.Object r9 = r11.A()
            if (r9 != r14) goto Lee
            int r9 = android.os.Build.VERSION.SDK_INT
            r13 = 31
            if (r9 < r13) goto Le7
            android.graphics.Shader$TileMode r9 = android.graphics.Shader.TileMode.CLAMP
            android.graphics.RenderEffect r8 = J3.S.a(r8, r8)
            java.lang.String r9 = "createBlurEffect(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            V0.n r12 = new V0.n
            r12.<init>(r8)
        Le7:
            z0.C0 r9 = C4.f.h(r12)
            r11.t(r9)
        Lee:
            z0.t0 r9 = (p506z0.InterfaceC7000t0) r9
            r11.Y(r15)
            z0.E1 r8 = Rb.n.f17007b
            java.lang.Object r8 = r11.y(r8)
            mh.w r8 = (p268mh.C5525w) r8
            O0.i$a r12 = O0.i.a.f14365a
            r13 = 1065353216(0x3f800000, float:1.0)
            O0.i r13 = S.C2062f1.d(r12, r13)
            if (r8 == 0) goto L10b
            r15 = 6
            r6 = 0
            O0.i r13 = Gj.f.k(r13, r8, r6, r15)
        L10b:
            r6 = 903071460(0x35d3c6e4, float:1.577861E-6)
            r11.P(r6)
            r6 = r0 & 7168(0x1c00, float:1.0045E-41)
            r15 = 1
            r8 = 2048(0x800, float:2.87E-42)
            if (r6 != r8) goto L11a
            r6 = r15
            goto L11b
        L11a:
            r6 = 0
        L11b:
            r8 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r8
            r8 = 16384(0x4000, float:2.2959E-41)
            if (r0 != r8) goto L125
            r0 = r15
            goto L126
        L125:
            r0 = 0
        L126:
            r0 = r0 | r6
            java.lang.Object r6 = r11.A()
            if (r0 != 0) goto L12f
            if (r6 != r14) goto L138
        L12f:
            Xb.b r6 = new Xb.b
            r0 = 2
            r6.<init>(r4, r5, r9, r0)
            r11.t(r6)
        L138:
            oi.l r6 = (p308oi.l) r6
            r0 = 0
            r11.Y(r0)
            O0.i r6 = V0.L.a(r13, r6)
            O0.e r8 = O0.c.a.f14339a
            m1.a0 r8 = S.C2076l.d(r8, r0)
            long r4 = r11.f86140T
            int r0 = java.lang.Long.hashCode(r4)
            z0.J0 r4 = r11.T()
            O0.i r5 = O0.h.c(r6, r11)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r9 = r11.f86139S
            if (r9 == 0) goto L168
            r11.H(r6)
            goto L16b
        L168:
            r11.r()
        L16b:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r6, r11)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r6, r11)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r0, r4)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r5, r0, r11)
            S.q r0 = S.C2086q.f18836a
            r4 = 1869341695(0x6f6be3ff, float:7.300461E28)
            r11.P(r4)
            O0.e r4 = O0.c.a.f14341c
            if (r1 == 0) goto L225
            Z2.I0 r5 = p456wa.J.f81916b
            java.lang.Object r6 = r10.d()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            java.lang.Object r5 = r5.invoke(r6, r8)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            Q7.c r6 = p456wa.J.f81915a
            java.lang.Object r8 = r10.d()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object r6 = r6.invoke(r8, r7)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            float r7 = p456wa.F0.f81888b
            int r7 = com.apple.android.music.utils.ExtensionsKt.f(r7, r11)
            float r8 = p456wa.F0.f81889c
            int r8 = com.apple.android.music.utils.ExtensionsKt.f(r8, r11)
            z0.E1 r9 = Rb.n.f17008c
            java.lang.Object r9 = r11.y(r9)
            bc.l r9 = (p036bc.l) r9
            boolean r9 = r9.f35819d
            if (r9 == 0) goto L1d7
            r9 = 1092616192(0x41200000, float:10.0)
            goto L1d9
        L1d7:
            r9 = -1054867456(0xffffffffc1200000, float:-10.0)
        L1d9:
            O0.i r10 = r0.a(r12, r4)
            O0.i r9 = p242la.C5335f0.G(r10, r9)
            r10 = 1869364615(0x6f6c3d87, float:7.3112844E28)
            r11.P(r10)
            boolean r10 = r11.e(r5)
            boolean r13 = r11.e(r7)
            r10 = r10 | r13
            boolean r13 = r11.e(r6)
            r10 = r10 | r13
            boolean r13 = r11.e(r8)
            r10 = r10 | r13
            java.lang.Object r13 = r11.A()
            if (r10 != 0) goto L202
            if (r13 != r14) goto L20a
        L202:
            wa.H r13 = new wa.H
            r13.<init>(r5, r7, r6, r8)
            r11.t(r13)
        L20a:
            oi.l r13 = (p308oi.l) r13
            r5 = 0
            r11.Y(r5)
            O0.i r9 = S.D0.a(r9, r13)
            V0.g r7 = new V0.g
            r7.<init>(r1)
            r8 = 0
            r10 = 0
            r5 = r12
            r12 = 48
            r13 = 248(0xf8, float:3.48E-43)
            K.A0.c(r7, r8, r9, r10, r11, r12, r13)
        L223:
            r6 = 0
            goto L227
        L225:
            r5 = r12
            goto L223
        L227:
            r11.Y(r6)
            r6 = 1869376565(0x6f6c6c35, float:7.3169277E28)
            r11.P(r6)
            r6 = 1069547520(0x3fc00000, float:1.5)
            if (r2 == 0) goto L271
            float r7 = p456wa.F0.f81890d
            float r7 = r7 / r6
            int r7 = com.apple.android.music.utils.ExtensionsKt.f(r7, r11)
            O0.i r8 = r0.a(r5, r4)
            r9 = 1869385305(0x6f6c8e59, float:7.321055E28)
            r11.P(r9)
            boolean r9 = r11.e(r7)
            java.lang.Object r10 = r11.A()
            if (r9 != 0) goto L251
            if (r10 != r14) goto L259
        L251:
            wa.I r10 = new wa.I
            r10.<init>(r7)
            r11.t(r10)
        L259:
            oi.l r10 = (p308oi.l) r10
            r7 = 0
            r11.Y(r7)
            O0.i r9 = S.D0.a(r8, r10)
            V0.g r7 = new V0.g
            r7.<init>(r2)
            r8 = 0
            r10 = 0
            r12 = 48
            r13 = 248(0xf8, float:3.48E-43)
            K.A0.c(r7, r8, r9, r10, r11, r12, r13)
        L271:
            r7 = 0
            r11.Y(r7)
            r7 = 1869395256(0x6f6cb538, float:7.325754E28)
            r11.P(r7)
            if (r3 == 0) goto L2bc
            float r7 = p456wa.F0.f81891e
            float r7 = r7 / r6
            int r6 = com.apple.android.music.utils.ExtensionsKt.f(r7, r11)
            int r6 = r6 * (-1)
            O0.i r0 = r0.a(r5, r4)
            r4 = 1869404121(0x6f6cd7d9, float:7.3299406E28)
            r11.P(r4)
            boolean r4 = r11.e(r6)
            java.lang.Object r5 = r11.A()
            if (r4 != 0) goto L29c
            if (r5 != r14) goto L2a4
        L29c:
            wa.x r5 = new wa.x
            r5.<init>(r6)
            r11.t(r5)
        L2a4:
            oi.l r5 = (p308oi.l) r5
            r7 = 0
            r11.Y(r7)
            O0.i r9 = S.D0.a(r0, r5)
            V0.g r7 = new V0.g
            r7.<init>(r3)
            r8 = 0
            r10 = 0
            r12 = 48
            r13 = 248(0xf8, float:3.48E-43)
            K.A0.c(r7, r8, r9, r10, r11, r12, r13)
        L2bc:
            r7 = 0
            r11.Y(r7)
            r11.Y(r15)
        L2c3:
            z0.S0 r7 = r11.a0()
            if (r7 == 0) goto L2d6
            wa.y r0 = new wa.y
            r4 = r19
            r5 = r20
            r6 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L2d6:
            return
    }
}
