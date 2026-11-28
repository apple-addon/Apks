package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1", f = "MetalShaderBackground.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f22243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f22244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22245c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22246d;

        /* JADX INFO: renamed from: Ua.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$1", f = "MetalShaderBackground.kt", l = {139, 140, 141}, m = "invokeSuspend")
        public static final class C0233a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22247a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22248b;

            public C0233a(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super Ua.B.a.C0233a> r2) {
                    r0 = this;
                    r0.f22248b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Ua.B$a$a r1 = new Ua.B$a$a
                    I.c<java.lang.Float, I.o> r0 = r0.f22248b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Ua.B$a$a r0 = (Ua.B.a.C0233a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                    r10 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r10.f22247a
                    I.c<java.lang.Float, I.o> r2 = r10.f22248b
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L25
                    if (r1 == r5) goto L21
                    if (r1 == r4) goto L1d
                    if (r1 != r3) goto L15
                    p020ai.r.b(r11)
                    goto L68
                L15:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L1d:
                    p020ai.r.b(r11)
                    goto L41
                L21:
                    p020ai.r.b(r11)
                    goto L31
                L25:
                    p020ai.r.b(r11)
                    r10.f22247a = r5
                    java.lang.Object r11 = r2.f(r10)
                    if (r11 != r0) goto L31
                    goto L67
                L31:
                    java.lang.Float r11 = new java.lang.Float
                    r1 = 1065353216(0x3f800000, float:1.0)
                    r11.<init>(r1)
                    r10.f22247a = r4
                    java.lang.Object r11 = r2.e(r11, r10)
                    if (r11 != r0) goto L41
                    goto L67
                L41:
                    java.lang.Float r5 = new java.lang.Float
                    r11 = 1065772646(0x3f866666, float:1.05)
                    r5.<init>(r11)
                    r11 = 3000(0xbb8, float:4.204E-42)
                    r1 = 0
                    r2 = 0
                    r4 = 6
                    I.R0 r11 = I.C1251m.f(r11, r2, r1, r4)
                    I.h0 r1 = I.EnumC1242h0.Reverse
                    r2 = 4
                    I.M r6 = I.C1251m.a(r11, r1, r2)
                    r10.f22247a = r3
                    r7 = 0
                    r9 = 12
                    I.c<java.lang.Float, I.o> r4 = r10.f22248b
                    r8 = r10
                    java.lang.Object r10 = I.C1231c.c(r4, r5, r6, r7, r8, r9)
                    if (r10 != r0) goto L68
                L67:
                    return r0
                L68:
                    kotlin.Unit r10 = kotlin.Unit.f62964a
                    return r10
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$2", f = "MetalShaderBackground.kt", l = {151, 152, 153}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22249a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22250b;

            public b(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super Ua.B.a.b> r2) {
                    r0 = this;
                    r0.f22250b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Ua.B$a$b r1 = new Ua.B$a$b
                    I.c<java.lang.Float, I.o> r0 = r0.f22250b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Ua.B$a$b r0 = (Ua.B.a.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                    r10 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r10.f22249a
                    I.c<java.lang.Float, I.o> r2 = r10.f22250b
                    r3 = 3
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L25
                    if (r1 == r5) goto L21
                    if (r1 == r4) goto L1d
                    if (r1 != r3) goto L15
                    p020ai.r.b(r11)
                    goto L67
                L15:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L1d:
                    p020ai.r.b(r11)
                    goto L40
                L21:
                    p020ai.r.b(r11)
                    goto L31
                L25:
                    p020ai.r.b(r11)
                    r10.f22249a = r5
                    java.lang.Object r11 = r2.f(r10)
                    if (r11 != r0) goto L31
                    goto L66
                L31:
                    java.lang.Float r11 = new java.lang.Float
                    r1 = 0
                    r11.<init>(r1)
                    r10.f22249a = r4
                    java.lang.Object r11 = r2.e(r11, r10)
                    if (r11 != r0) goto L40
                    goto L66
                L40:
                    java.util.ArrayList r11 = Ua.C2453d.f22426a
                    r11 = 6
                    float r1 = (float) r11
                    java.lang.Float r5 = new java.lang.Float
                    r5.<init>(r1)
                    r1 = 0
                    r2 = 0
                    r4 = 3000(0xbb8, float:4.204E-42)
                    I.R0 r11 = I.C1251m.f(r4, r1, r2, r11)
                    I.h0 r1 = I.EnumC1242h0.Reverse
                    r2 = 4
                    I.M r6 = I.C1251m.a(r11, r1, r2)
                    r10.f22249a = r3
                    r7 = 0
                    r9 = 12
                    I.c<java.lang.Float, I.o> r4 = r10.f22250b
                    r8 = r10
                    java.lang.Object r10 = I.C1231c.c(r4, r5, r6, r7, r8, r9)
                    if (r10 != r0) goto L67
                L66:
                    return r0
                L67:
                    kotlin.Unit r10 = kotlin.Unit.f62964a
                    return r10
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$3", f = "MetalShaderBackground.kt", l = {163}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22251a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22252b;

            public c(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super Ua.B.a.c> r2) {
                    r0 = this;
                    r0.f22252b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Ua.B$a$c r1 = new Ua.B$a$c
                    I.c<java.lang.Float, I.o> r0 = r0.f22252b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Ua.B$a$c r0 = (Ua.B.a.c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f22251a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L27
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    I.c<java.lang.Float, I.o> r4 = r3.f22252b
                    java.lang.Object r1 = r4.d()
                    r3.f22251a = r2
                    java.lang.Object r3 = r4.e(r1, r3)
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderGenerationBackground$1$1$4", f = "MetalShaderBackground.kt", l = {164}, m = "invokeSuspend")
        public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22253a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22254b;

            public d(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super Ua.B.a.d> r2) {
                    r0 = this;
                    r0.f22254b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Ua.B$a$d r1 = new Ua.B$a$d
                    I.c<java.lang.Float, I.o> r0 = r0.f22254b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Ua.B$a$d r0 = (Ua.B.a.d) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f22253a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L27
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    I.c<java.lang.Float, I.o> r4 = r3.f22254b
                    java.lang.Object r1 = r4.d()
                    r3.f22253a = r2
                    java.lang.Object r3 = r4.e(r1, r3)
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public a(boolean r1, I.C1231c<java.lang.Float, I.C1255o> r2, I.C1231c<java.lang.Float, I.C1255o> r3, kotlin.coroutines.Continuation<? super Ua.B.a> r4) {
                r0 = this;
                r0.f22244b = r1
                r0.f22245c = r2
                r0.f22246d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                Ua.B$a r0 = new Ua.B$a
                I.c<java.lang.Float, I.o> r1 = r3.f22245c
                I.c<java.lang.Float, I.o> r2 = r3.f22246d
                boolean r3 = r3.f22244b
                r0.<init>(r3, r1, r2, r5)
                r0.f22243a = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ua.B$a r0 = (Ua.B.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f22243a
                Nj.G r5 = (Nj.G) r5
                r0 = 3
                r1 = 0
                boolean r2 = r4.f22244b
                I.c<java.lang.Float, I.o> r3 = r4.f22246d
                I.c<java.lang.Float, I.o> r4 = r4.f22245c
                if (r2 == 0) goto L24
                Ua.B$a$a r2 = new Ua.B$a$a
                r2.<init>(r4, r1)
                Nj.C1699g.c(r5, r1, r1, r2, r0)
                Ua.B$a$b r4 = new Ua.B$a$b
                r4.<init>(r3, r1)
                Nj.C1699g.c(r5, r1, r1, r4, r0)
                goto L34
            L24:
                Ua.B$a$c r2 = new Ua.B$a$c
                r2.<init>(r4, r1)
                Nj.C1699g.c(r5, r1, r1, r2, r0)
                Ua.B$a$d r4 = new Ua.B$a$d
                r4.<init>(r3, r1)
                Nj.C1699g.c(r5, r1, r1, r4, r0)
            L34:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1", f = "MetalShaderBackground.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f22255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f22256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22257c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Ta.C2392q f22258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22259e;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$1", f = "MetalShaderBackground.kt", l = {71, 72, 73}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22260a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22261b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Ta.C2392q f22262c;

            public a(I.C1231c<java.lang.Float, I.C1255o> r1, Ta.C2392q r2, kotlin.coroutines.Continuation<? super Ua.B.b.a> r3) {
                    r0 = this;
                    r0.f22261b = r1
                    r0.f22262c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    Ua.B$b$a r2 = new Ua.B$b$a
                    I.c<java.lang.Float, I.o> r0 = r1.f22261b
                    Ta.q r1 = r1.f22262c
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Ua.B$b$a r0 = (Ua.B.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                    r13 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r13.f22260a
                    Ta.q r2 = r13.f22262c
                    I.c<java.lang.Float, I.o> r3 = r13.f22261b
                    r4 = 3
                    r5 = 1
                    r6 = 2
                    if (r1 == 0) goto L27
                    if (r1 == r5) goto L23
                    if (r1 == r6) goto L1f
                    if (r1 != r4) goto L17
                    p020ai.r.b(r14)
                    goto L6b
                L17:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L1f:
                    p020ai.r.b(r14)
                    goto L44
                L23:
                    p020ai.r.b(r14)
                    goto L33
                L27:
                    p020ai.r.b(r14)
                    r13.f22260a = r5
                    java.lang.Object r14 = r3.f(r13)
                    if (r14 != r0) goto L33
                    goto L6a
                L33:
                    ui.a r14 = r2.f21369a
                    float r14 = r14.f76974a
                    java.lang.Float r14 = java.lang.Float.valueOf(r14)
                    r13.f22260a = r6
                    java.lang.Object r14 = r3.e(r14, r13)
                    if (r14 != r0) goto L44
                    goto L6a
                L44:
                    ui.a r14 = r2.f21369a
                    float r14 = r14.f76975b
                    java.lang.Float r8 = java.lang.Float.valueOf(r14)
                    I.C r14 = I.D.f6597d
                    r1 = 5500(0x157c, float:7.707E-42)
                    r2 = 0
                    I.R0 r14 = I.C1251m.f(r1, r2, r14, r6)
                    I.h0 r1 = I.EnumC1242h0.Reverse
                    r2 = 4
                    I.M r9 = I.C1251m.a(r14, r1, r2)
                    r13.f22260a = r4
                    r10 = 0
                    r12 = 12
                    I.c<java.lang.Float, I.o> r7 = r13.f22261b
                    r11 = r13
                    java.lang.Object r13 = I.C1231c.c(r7, r8, r9, r10, r11, r12)
                    if (r13 != r0) goto L6b
                L6a:
                    return r0
                L6b:
                    kotlin.Unit r13 = kotlin.Unit.f62964a
                    return r13
            }
        }

        /* JADX INFO: renamed from: Ua.B$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$2", f = "MetalShaderBackground.kt", l = {84, 85, 86}, m = "invokeSuspend")
        public static final class C0234b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22263a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22264b;

            public C0234b(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super Ua.B.b.C0234b> r2) {
                    r0 = this;
                    r0.f22264b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Ua.B$b$b r1 = new Ua.B$b$b
                    I.c<java.lang.Float, I.o> r0 = r0.f22264b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Ua.B$b$b r0 = (Ua.B.b.C0234b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                    r12 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r12.f22263a
                    I.c<java.lang.Float, I.o> r2 = r12.f22264b
                    r3 = 3
                    r4 = 1
                    r5 = 2
                    if (r1 == 0) goto L25
                    if (r1 == r4) goto L21
                    if (r1 == r5) goto L1d
                    if (r1 != r3) goto L15
                    p020ai.r.b(r13)
                    goto L67
                L15:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L1d:
                    p020ai.r.b(r13)
                    goto L40
                L21:
                    p020ai.r.b(r13)
                    goto L31
                L25:
                    p020ai.r.b(r13)
                    r12.f22263a = r4
                    java.lang.Object r13 = r2.f(r12)
                    if (r13 != r0) goto L31
                    goto L66
                L31:
                    java.lang.Float r13 = new java.lang.Float
                    r1 = 0
                    r13.<init>(r1)
                    r12.f22263a = r5
                    java.lang.Object r13 = r2.e(r13, r12)
                    if (r13 != r0) goto L40
                    goto L66
                L40:
                    java.lang.Float r7 = new java.lang.Float
                    r13 = 1086918619(0x40c90fdb, float:6.2831855)
                    r7.<init>(r13)
                    I.C r13 = I.D.f6597d
                    r1 = 5500(0x157c, float:7.707E-42)
                    r2 = 0
                    I.R0 r13 = I.C1251m.f(r1, r2, r13, r5)
                    I.h0 r1 = I.EnumC1242h0.Restart
                    r2 = 4
                    I.M r8 = I.C1251m.a(r13, r1, r2)
                    r12.f22263a = r3
                    r9 = 0
                    r11 = 12
                    I.c<java.lang.Float, I.o> r6 = r12.f22264b
                    r10 = r12
                    java.lang.Object r12 = I.C1231c.c(r6, r7, r8, r9, r10, r11)
                    if (r12 != r0) goto L67
                L66:
                    return r0
                L67:
                    kotlin.Unit r12 = kotlin.Unit.f62964a
                    return r12
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$3", f = "MetalShaderBackground.kt", l = {96}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22265a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22266b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Ta.C2392q f22267c;

            public c(I.C1231c<java.lang.Float, I.C1255o> r1, Ta.C2392q r2, kotlin.coroutines.Continuation<? super Ua.B.b.c> r3) {
                    r0 = this;
                    r0.f22266b = r1
                    r0.f22267c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    Ua.B$b$c r2 = new Ua.B$b$c
                    I.c<java.lang.Float, I.o> r0 = r1.f22266b
                    Ta.q r1 = r1.f22267c
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Ua.B$b$c r0 = (Ua.B.b.c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f22265a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L2d
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    Ta.q r4 = r3.f22267c
                    ui.a r4 = r4.f21369a
                    float r4 = r4.f76974a
                    java.lang.Float r4 = java.lang.Float.valueOf(r4)
                    r3.f22265a = r2
                    I.c<java.lang.Float, I.o> r1 = r3.f22266b
                    java.lang.Object r3 = r1.e(r4, r3)
                    if (r3 != r0) goto L2d
                    return r0
                L2d:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.shaders.ui.background.MetalShaderBackgroundKt$MetalShaderIdleBackground$1$1$4", f = "MetalShaderBackground.kt", l = {97}, m = "invokeSuspend")
        public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f22268a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f22269b;

            public d(I.C1231c<java.lang.Float, I.C1255o> r1, kotlin.coroutines.Continuation<? super Ua.B.b.d> r2) {
                    r0 = this;
                    r0.f22269b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    Ua.B$b$d r1 = new Ua.B$b$d
                    I.c<java.lang.Float, I.o> r0 = r0.f22269b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    Ua.B$b$d r0 = (Ua.B.b.d) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f22268a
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
                    java.lang.Float r4 = new java.lang.Float
                    r1 = 0
                    r4.<init>(r1)
                    r3.f22268a = r2
                    I.c<java.lang.Float, I.o> r1 = r3.f22269b
                    java.lang.Object r3 = r1.e(r4, r3)
                    if (r3 != r0) goto L29
                    return r0
                L29:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public b(boolean r1, I.C1231c<java.lang.Float, I.C1255o> r2, Ta.C2392q r3, I.C1231c<java.lang.Float, I.C1255o> r4, kotlin.coroutines.Continuation<? super Ua.B.b> r5) {
                r0 = this;
                r0.f22256b = r1
                r0.f22257c = r2
                r0.f22258d = r3
                r0.f22259e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Ua.B$b r0 = new Ua.B$b
                Ta.q r3 = r6.f22258d
                I.c<java.lang.Float, I.o> r4 = r6.f22259e
                boolean r1 = r6.f22256b
                I.c<java.lang.Float, I.o> r2 = r6.f22257c
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f22255a = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Ua.B$b r0 = (Ua.B.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f22255a
                Nj.G r6 = (Nj.G) r6
                r0 = 3
                r1 = 0
                boolean r2 = r5.f22256b
                I.c<java.lang.Float, I.o> r3 = r5.f22259e
                Ta.q r4 = r5.f22258d
                I.c<java.lang.Float, I.o> r5 = r5.f22257c
                if (r2 == 0) goto L26
                Ua.B$b$a r2 = new Ua.B$b$a
                r2.<init>(r5, r4, r1)
                Nj.C1699g.c(r6, r1, r1, r2, r0)
                Ua.B$b$b r5 = new Ua.B$b$b
                r5.<init>(r3, r1)
                Nj.C1699g.c(r6, r1, r1, r5, r0)
                goto L36
            L26:
                Ua.B$b$c r2 = new Ua.B$b$c
                r2.<init>(r5, r4, r1)
                Nj.C1699g.c(r6, r1, r1, r2, r0)
                Ua.B$b$d r5 = new Ua.B$b$d
                r5.<init>(r3, r1)
                Nj.C1699g.c(r6, r1, r1, r5, r0)
            L36:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public static final void a(kotlin.Pair r17, V0.C2548n r18, I.C1231c r19, I.C1231c r20, float r21, p506z0.InterfaceC6988n r22, int r23) {
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            java.lang.String r0 = "scale"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "rotation"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = -1485463149(0xffffffffa775a193, float:-3.408817E-15)
            r5 = r22
            z0.q r0 = r5.i(r0)
            boolean r5 = r0.O(r1)
            if (r5 == 0) goto L23
            r5 = 4
            goto L24
        L23:
            r5 = 2
        L24:
            r5 = r23 | r5
            boolean r6 = r0.O(r2)
            r7 = 32
            if (r6 == 0) goto L30
            r6 = r7
            goto L32
        L30:
            r6 = 16
        L32:
            r5 = r5 | r6
            boolean r6 = r0.C(r3)
            r8 = 256(0x100, float:3.59E-43)
            if (r6 == 0) goto L3d
            r6 = r8
            goto L3f
        L3d:
            r6 = 128(0x80, float:1.8E-43)
        L3f:
            r5 = r5 | r6
            boolean r6 = r0.C(r4)
            r9 = 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L4a
            r6 = r9
            goto L4c
        L4a:
            r6 = 1024(0x400, float:1.435E-42)
        L4c:
            r5 = r5 | r6
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            r6 = r5 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            if (r6 != r10) goto L63
            boolean r6 = r0.j()
            if (r6 != 0) goto L5c
            goto L63
        L5c:
            r0.I()
            r5 = r21
            goto L103
        L63:
            z0.E1 r6 = Ta.T.f21236a
            java.lang.Object r6 = r0.y(r6)
            Ta.m0 r6 = (Ta.m0) r6
            r10 = -942138145(0xffffffffc7d81cdf, float:-110649.74)
            r0.P(r10)
            java.lang.Object r10 = r0.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r11) goto L81
            Ua.A r10 = new Ua.A
            r10.<init>(r1)
            r0.t(r10)
        L81:
            Ua.A r10 = (Ua.A) r10
            r12 = 0
            r0.Y(r12)
            O0.i$a r13 = O0.i.a.f14365a
            r14 = 1065353216(0x3f800000, float:1.0)
            O0.i r13 = S.C2062f1.d(r13, r14)
            r15 = -942116816(0xffffffffc7d87030, float:-110816.375)
            r0.P(r15)
            r15 = r5 & 112(0x70, float:1.57E-43)
            r16 = 1
            if (r15 != r7) goto L9e
            r7 = r16
            goto L9f
        L9e:
            r7 = r12
        L9f:
            r15 = r5 & 896(0x380, float:1.256E-42)
            if (r15 == r8) goto Lac
            boolean r8 = r0.C(r3)
            if (r8 == 0) goto Laa
            goto Lac
        Laa:
            r8 = r12
            goto Lae
        Lac:
            r8 = r16
        Lae:
            r7 = r7 | r8
            java.lang.Object r8 = r0.A()
            if (r7 != 0) goto Lb7
            if (r8 != r11) goto Lbf
        Lb7:
            Ua.m r8 = new Ua.m
            r8.<init>(r2, r3, r14)
            r0.t(r8)
        Lbf:
            oi.l r8 = (p308oi.l) r8
            r0.Y(r12)
            O0.i r7 = V0.L.a(r13, r8)
            r8 = -942101371(0xffffffffc7d8ac85, float:-110937.04)
            r0.P(r8)
            boolean r8 = r0.O(r6)
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            if (r5 == r9) goto Ldf
            boolean r5 = r0.C(r4)
            if (r5 == 0) goto Ldd
            goto Ldf
        Ldd:
            r16 = r12
        Ldf:
            r5 = r8 | r16
            boolean r8 = r0.C(r10)
            r5 = r5 | r8
            java.lang.Object r8 = r0.A()
            if (r5 != 0) goto Lee
            if (r8 != r11) goto Lf6
        Lee:
            Ua.n r8 = new Ua.n
            r8.<init>(r6, r10, r4)
            r0.t(r8)
        Lf6:
            oi.l r8 = (p308oi.l) r8
            r0.Y(r12)
            O0.i r5 = S0.l.b(r7, r8)
            S.C2076l.a(r5, r0, r12)
            r5 = r14
        L103:
            z0.S0 r7 = r0.a0()
            if (r7 == 0) goto L112
            Ua.o r0 = new Ua.o
            r6 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L112:
            return
    }

    public static final void b(kotlin.Pair r29, V0.C2548n r30, I.C1231c r31, I.C1231c r32, float r33, int r34, int r35, float r36, float r37, int r38, p506z0.InterfaceC6988n r39, int r40) {
            r2 = r30
            r9 = r31
            r4 = r32
            r5 = r36
            r0 = r38
            java.lang.String r1 = "phaseShift"
            kotlin.jvm.internal.l.g(r9, r1)
            java.lang.String r1 = "amplitude"
            kotlin.jvm.internal.l.g(r4, r1)
            r1 = -615166618(0xffffffffdb554d66, float:-6.003927E16)
            r3 = r39
            z0.q r1 = r3.i(r1)
            boolean r3 = r1.O(r2)
            if (r3 == 0) goto L26
            r3 = 32
            goto L28
        L26:
            r3 = 16
        L28:
            r3 = r40 | r3
            boolean r7 = r1.C(r9)
            if (r7 == 0) goto L33
            r7 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r7 = 128(0x80, float:1.8E-43)
        L35:
            r3 = r3 | r7
            boolean r7 = r1.C(r4)
            if (r7 == 0) goto L3f
            r7 = 2048(0x800, float:2.87E-42)
            goto L41
        L3f:
            r7 = 1024(0x400, float:1.435E-42)
        L41:
            r3 = r3 | r7
            r7 = r33
            boolean r11 = r1.d(r7)
            if (r11 == 0) goto L4d
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L4f
        L4d:
            r11 = 8192(0x2000, float:1.148E-41)
        L4f:
            r3 = r3 | r11
            r11 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 | r11
            r11 = r35
            boolean r13 = r1.e(r11)
            if (r13 == 0) goto L5e
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L60
        L5e:
            r13 = 524288(0x80000, float:7.34684E-40)
        L60:
            r3 = r3 | r13
            boolean r13 = r1.d(r5)
            if (r13 == 0) goto L6a
            r13 = 8388608(0x800000, float:1.1754944E-38)
            goto L6c
        L6a:
            r13 = 4194304(0x400000, float:5.877472E-39)
        L6c:
            r3 = r3 | r13
            r13 = 100663296(0x6000000, float:2.4074124E-35)
            r3 = r3 | r13
            boolean r13 = r1.e(r0)
            if (r13 == 0) goto L79
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            goto L7b
        L79:
            r13 = 268435456(0x10000000, float:2.524355E-29)
        L7b:
            r3 = r3 | r13
            r13 = 306783377(0x12492491, float:6.346949E-28)
            r13 = r13 & r3
            r10 = 306783376(0x12492490, float:6.3469484E-28)
            if (r13 != r10) goto L95
            boolean r10 = r1.j()
            if (r10 != 0) goto L8c
            goto L95
        L8c:
            r1.I()
            r6 = r34
            r9 = r37
            goto L3b3
        L95:
            z0.E1 r10 = Ta.T.f21236a
            java.lang.Object r10 = r1.y(r10)
            Ta.m0 r10 = (Ta.m0) r10
            r13 = -854522723(0xffffffffcd11049d, float:-1.5206242E8)
            r1.P(r13)
            java.lang.Object r13 = r1.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r14) goto Lb2
            V0.k r13 = V0.C2547m.a()
            r1.t(r13)
        Lb2:
            V0.X r13 = (V0.X) r13
            r12 = 0
            r6 = -854521205(0xffffffffcd110a8b, float:-1.520867E8)
            java.lang.Object r6 = J3.C.d(r6, r1, r12)
            r34 = 1063675494(0x3f666666, float:0.9)
            r17 = 1065353216(0x3f800000, float:1.0)
            r18 = 1055286886(0x3ee66666, float:0.45)
            r12 = 1036831949(0x3dcccccd, float:0.1)
            r15 = 0
            if (r6 != r14) goto L142
            java.lang.Float r6 = java.lang.Float.valueOf(r15)
            long r8 = V0.C2558y.f23304b
            V0.y r15 = new V0.y
            r15.<init>(r8)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r6, r15)
            java.lang.Float r6 = java.lang.Float.valueOf(r18)
            long r4 = r10.f21345j
            long r4 = V0.C2558y.b(r4, r12)
            V0.y r9 = new V0.y
            r9.<init>(r4)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r6, r9)
            r5 = 1060739482(0x3f39999a, float:0.725)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            long r6 = r10.f21340e
            long r6 = V0.C2558y.b(r6, r12)
            V0.y r9 = new V0.y
            r9.<init>(r6)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r5, r9)
            java.lang.Float r5 = java.lang.Float.valueOf(r34)
            r7 = r3
            long r2 = r10.f21337b
            r15 = r13
            r9 = r14
            long r13 = V0.C2558y.b(r2, r12)
            r19 = r12
            V0.y r12 = new V0.y
            r12.<init>(r13)
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r5, r12)
            java.lang.Float r5 = java.lang.Float.valueOf(r17)
            r12 = 1050253722(0x3e99999a, float:0.3)
            long r2 = V0.C2558y.b(r2, r12)
            V0.y r12 = new V0.y
            r12.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r5, r12)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r8, r4, r6, r13, r2}
            r3 = 14
            r4 = 0
            V0.S r6 = V0.AbstractC2555v.a.h(r2, r4, r4, r3)
            r1.t(r6)
            goto L147
        L142:
            r7 = r3
            r19 = r12
            r15 = r13
            r9 = r14
        L147:
            V0.v r6 = (V0.AbstractC2555v) r6
            r2 = 0
            r1.Y(r2)
            r2 = -854511711(0xffffffffcd112fa1, float:-1.5223861E8)
            r1.P(r2)
            r2 = 1879048192(0x70000000, float:1.5845633E29)
            r2 = r2 & r7
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            if (r2 != r4) goto L15c
            r2 = 1
            goto L15d
        L15c:
            r2 = 0
        L15d:
            boolean r4 = r1.O(r10)
            r2 = r2 | r4
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r4 & r7
            r5 = 8388608(0x800000, float:1.1754944E-38)
            if (r4 != r5) goto L16b
            r5 = 1
            goto L16c
        L16b:
            r5 = 0
        L16c:
            r2 = r2 | r5
            java.lang.Object r5 = r1.A()
            r8 = 1045220557(0x3e4ccccd, float:0.2)
            if (r2 != 0) goto L17f
            if (r5 != r9) goto L179
            goto L17f
        L179:
            r16 = r4
            r28 = r9
            goto L240
        L17f:
            r2 = 1048576000(0x3e800000, float:0.25)
            float r5 = (float) r0
            float r5 = r5 * r2
            float r2 = r36 - r5
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            long r12 = V0.C2558y.f23304b
            V0.y r14 = new V0.y
            r14.<init>(r12)
            kotlin.Pair r12 = new kotlin.Pair
            r12.<init>(r2, r14)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 * r5
            float r13 = r36 - r2
            java.lang.Float r13 = java.lang.Float.valueOf(r13)
            r16 = r4
            long r3 = r10.f21336a
            V0.y r14 = new V0.y
            r14.<init>(r3)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r13, r14)
            float r4 = r5 * r8
            float r13 = r36 - r4
            java.lang.Float r13 = java.lang.Float.valueOf(r13)
            r28 = r9
            long r8 = r10.f21345j
            r14 = 1053609165(0x3ecccccd, float:0.4)
            long r8 = V0.C2558y.b(r8, r14)
            V0.y r14 = new V0.y
            r14.<init>(r8)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r13, r14)
            java.lang.Float r9 = java.lang.Float.valueOf(r36)
            long r13 = r10.f21349o
            r0 = 1050253722(0x3e99999a, float:0.3)
            long r13 = V0.C2558y.b(r13, r0)
            V0.y r0 = new V0.y
            r0.<init>(r13)
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r9, r0)
            float r0 = r36 + r4
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r4 = r2
            r21 = r3
            long r2 = r10.l
            r9 = r18
            long r2 = V0.C2558y.b(r2, r9)
            V0.y r9 = new V0.y
            r9.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r9)
            float r0 = r36 + r4
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            long r3 = r10.f21339d
            r9 = 1050253722(0x3e99999a, float:0.3)
            long r3 = V0.C2558y.b(r3, r9)
            V0.y r9 = new V0.y
            r9.<init>(r3)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r9)
            float r0 = r36 + r5
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            long r4 = V0.C2558y.f23310h
            V0.y r9 = new V0.y
            r9.<init>(r4)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r9)
            r24 = r2
            r25 = r3
            r26 = r4
            r22 = r8
            r20 = r12
            r23 = r13
            kotlin.Pair[] r0 = new kotlin.Pair[]{r20, r21, r22, r23, r24, r25, r26}
            r3 = 14
            r4 = 0
            V0.S r5 = V0.AbstractC2555v.a.h(r0, r4, r4, r3)
            r1.t(r5)
        L240:
            V0.v r5 = (V0.AbstractC2555v) r5
            r2 = 0
            r1.Y(r2)
            r0 = -854490182(0xffffffffcd1183ba, float:-1.5258307E8)
            r1.P(r0)
            boolean r0 = r1.O(r10)
            java.lang.Object r2 = r1.A()
            r9 = r28
            if (r0 != 0) goto L25a
            if (r2 != r9) goto L2dd
        L25a:
            java.lang.Float r0 = java.lang.Float.valueOf(r19)
            long r2 = r10.f21341f
            r14 = 1045220557(0x3e4ccccd, float:0.2)
            long r2 = V0.C2558y.b(r2, r14)
            V0.y r4 = new V0.y
            r4.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r4)
            r0 = 1051260355(0x3ea8f5c3, float:0.33)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            long r3 = r10.l
            r8 = 1051931443(0x3eb33333, float:0.35)
            long r3 = V0.C2558y.b(r3, r8)
            V0.y r12 = new V0.y
            r12.<init>(r3)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r12)
            r0 = 1059061760(0x3f200000, float:0.625)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            long r12 = r10.f21343h
            r4 = 1057803469(0x3f0ccccd, float:0.55)
            long r12 = V0.C2558y.b(r12, r4)
            V0.y r4 = new V0.y
            r4.<init>(r12)
            kotlin.Pair r12 = new kotlin.Pair
            r12.<init>(r0, r4)
            r0 = 1062836634(0x3f59999a, float:0.85)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            long r13 = r10.f21345j
            long r13 = V0.C2558y.b(r13, r8)
            V0.y r4 = new V0.y
            r4.<init>(r13)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r0, r4)
            java.lang.Float r0 = java.lang.Float.valueOf(r17)
            long r13 = r10.f21339d
            r4 = 1055286886(0x3ee66666, float:0.45)
            long r13 = V0.C2558y.b(r13, r4)
            V0.y r4 = new V0.y
            r4.<init>(r13)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r0, r4)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r2, r3, r12, r8, r10}
            V0.S r2 = V0.AbstractC2555v.a.b(r0)
            r1.t(r2)
        L2dd:
            r12 = r2
            V0.v r12 = (V0.AbstractC2555v) r12
            r2 = 0
            r1.Y(r2)
            O0.i$a r0 = O0.i.a.f14365a
            r2 = r17
            O0.i r0 = S.C2062f1.d(r0, r2)
            r2 = -854478186(0xffffffffcd11b296, float:-1.52775E8)
            r1.P(r2)
            r2 = r7 & 112(0x70, float:1.57E-43)
            r3 = 32
            if (r2 != r3) goto L2fa
            r2 = 1
            goto L2fb
        L2fa:
            r2 = 0
        L2fb:
            java.lang.Object r3 = r1.A()
            if (r2 != 0) goto L309
            if (r3 != r9) goto L304
            goto L309
        L304:
            r2 = r30
            r4 = r34
            goto L315
        L309:
            Ua.j r3 = new Ua.j
            r2 = r30
            r4 = r34
            r3.<init>(r2, r4)
            r1.t(r3)
        L315:
            oi.l r3 = (p308oi.l) r3
            r8 = 0
            r1.Y(r8)
            O0.i r0 = V0.L.a(r0, r3)
            r3 = -854472123(0xffffffffcd11ca45, float:-1.5287202E8)
            r1.P(r3)
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r7
            r10 = 16384(0x4000, float:2.2959E-41)
            if (r3 != r10) goto L333
            r3 = 1
        L32e:
            r13 = r16
            r10 = 8388608(0x800000, float:1.1754944E-38)
            goto L335
        L333:
            r3 = r8
            goto L32e
        L335:
            if (r13 != r10) goto L339
            r10 = 1
            goto L33a
        L339:
            r10 = r8
        L33a:
            r3 = r3 | r10
            boolean r10 = r1.C(r15)
            r3 = r3 | r10
            r10 = 3670016(0x380000, float:5.142788E-39)
            r10 = r10 & r7
            r13 = 1048576(0x100000, float:1.469368E-39)
            if (r10 != r13) goto L349
            r10 = 1
            goto L34a
        L349:
            r10 = r8
        L34a:
            r3 = r3 | r10
            r10 = r7 & 7168(0x1c00, float:1.0045E-41)
            r13 = 2048(0x800, float:2.87E-42)
            if (r10 == r13) goto L35c
            r10 = r32
            boolean r13 = r1.C(r10)
            if (r13 == 0) goto L35a
            goto L35e
        L35a:
            r13 = r8
            goto L35f
        L35c:
            r10 = r32
        L35e:
            r13 = 1
        L35f:
            r3 = r3 | r13
            r7 = r7 & 896(0x380, float:1.256E-42)
            r13 = 256(0x100, float:3.59E-43)
            if (r7 == r13) goto L372
            r7 = r31
            boolean r13 = r1.C(r7)
            if (r13 == 0) goto L36f
            goto L374
        L36f:
            r27 = r8
            goto L376
        L372:
            r7 = r31
        L374:
            r27 = 1
        L376:
            r3 = r3 | r27
            boolean r13 = r1.O(r5)
            r3 = r3 | r13
            boolean r13 = r1.O(r12)
            r3 = r3 | r13
            java.lang.Object r13 = r1.A()
            if (r3 != 0) goto L38f
            if (r13 != r9) goto L38b
            goto L38f
        L38b:
            r14 = r4
            r3 = r13
            r13 = r8
            goto L3a3
        L38f:
            Ua.k r3 = new Ua.k
            r14 = r4
            r9 = r7
            r13 = r8
            r8 = r10
            r7 = r11
            r4 = r33
            r11 = r5
            r10 = r6
            r6 = r15
            r5 = r36
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1.t(r3)
        L3a3:
            oi.l r3 = (p308oi.l) r3
            r1.Y(r13)
            O0.i r0 = S0.l.b(r0, r3)
            S.C2076l.a(r0, r1, r13)
            r0 = 30
            r6 = r0
            r9 = r14
        L3b3:
            z0.S0 r12 = r1.a0()
            if (r12 == 0) goto L3d0
            Ua.l r0 = new Ua.l
            r1 = r29
            r3 = r31
            r4 = r32
            r5 = r33
            r7 = r35
            r8 = r36
            r10 = r38
            r11 = r40
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L3d0:
            return
    }

    public static final void c(kotlin.Pair<O1.f, O1.f> r9, Ta.C2388m r10, p506z0.InterfaceC6988n r11, int r12) {
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = 1963643105(0x750ad0e1, float:1.759701E32)
            z0.q r6 = r11.i(r0)
            boolean r11 = r6.O(r9)
            if (r11 == 0) goto L14
            r11 = 4
            goto L15
        L14:
            r11 = 2
        L15:
            r11 = r11 | r12
            boolean r0 = r6.O(r10)
            if (r0 == 0) goto L1f
            r0 = 32
            goto L21
        L1f:
            r0 = 16
        L21:
            r11 = r11 | r0
            r0 = r11 & 19
            r1 = 18
            if (r0 != r1) goto L35
            boolean r0 = r6.j()
            if (r0 != 0) goto L2f
            goto L35
        L2f:
            r6.I()
            r1 = r9
            goto Ld7
        L35:
            r0 = 553880638(0x21038c3e, float:4.4570135E-19)
            r6.P(r0)
            java.lang.Object r0 = r6.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L4c
            r0 = 1065353216(0x3f800000, float:1.0)
            I.c r0 = I.C1235e.a(r0)
            r6.t(r0)
        L4c:
            r3 = r0
            I.c r3 = (I.C1231c) r3
            r0 = 0
            r2 = 553882142(0x2103921e, float:4.457791E-19)
            java.lang.Object r2 = J3.C.d(r2, r6, r0)
            if (r2 != r1) goto L61
            r2 = 0
            I.c r2 = I.C1235e.a(r2)
            r6.t(r2)
        L61:
            r4 = r2
            I.c r4 = (I.C1231c) r4
            r6.Y(r0)
            Ta.s r2 = Ta.C2393s.f21386a
            r2.getClass()
            Qj.l0 r2 = Ta.C2393s.f21393h
            z0.t0 r2 = C4.f.c(r2, r6)
            Ta.e r5 = Ta.EnumC2380e.PRE_INPUT_INPUT
            Ta.e r7 = Ta.EnumC2380e.GENERATION
            Ta.e[] r5 = new Ta.EnumC2380e[]{r5, r7}
            java.util.Set r5 = p042bi.n.q0(r5)
            java.lang.Object r7 = r2.getValue()
            Ta.a r7 = (Ta.C2376a) r7
            java.lang.Enum r7 = r7.f21256a
            boolean r5 = r5.contains(r7)
            if (r5 == 0) goto L9a
            java.lang.Object r2 = r2.getValue()
            Ta.a r2 = (Ta.C2376a) r2
            Ta.c r2 = r2.f21257b
            Ta.c r5 = Ta.EnumC2378c.RUNNING
            if (r2 != r5) goto L9a
            r2 = 1
            goto L9b
        L9a:
            r2 = r0
        L9b:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)
            r7 = 553895327(0x2103c59f, float:4.4646076E-19)
            r6.P(r7)
            boolean r7 = r6.c(r2)
            boolean r8 = r6.C(r3)
            r7 = r7 | r8
            boolean r8 = r6.C(r4)
            r7 = r7 | r8
            java.lang.Object r8 = r6.A()
            if (r7 != 0) goto Lbb
            if (r8 != r1) goto Lc4
        Lbb:
            Ua.B$a r8 = new Ua.B$a
            r1 = 0
            r8.<init>(r2, r3, r4, r1)
            r6.t(r8)
        Lc4:
            oi.p r8 = (p308oi.p) r8
            r6.Y(r0)
            p506z0.V.g(r5, r8, r6)
            r11 = r11 & 14
            r7 = r11 | 4608(0x1200, float:6.457E-42)
            V0.n r2 = r10.f21335a
            r5 = 0
            r1 = r9
            a(r1, r2, r3, r4, r5, r6, r7)
        Ld7:
            z0.S0 r9 = r6.a0()
            if (r9 == 0) goto Le5
            Ua.i r11 = new Ua.i
            r0 = 0
            r11.<init>(r12, r0, r1, r10)
            r9.f85921d = r11
        Le5:
            return
    }

    public static final void d(kotlin.Pair<O1.f, O1.f> r15, Ta.C2392q r16, p506z0.InterfaceC6988n r17, int r18) {
            r4 = r16
            r12 = r18
            java.lang.String r1 = "params"
            kotlin.jvm.internal.l.g(r4, r1)
            r1 = -1089635479(0xffffffffbf0d7b69, float:-0.55266434)
            r2 = r17
            z0.q r10 = r2.i(r1)
            boolean r1 = r10.O(r15)
            if (r1 == 0) goto L1a
            r1 = 4
            goto L1b
        L1a:
            r1 = 2
        L1b:
            r1 = r1 | r12
            boolean r2 = r10.O(r4)
            r3 = 32
            if (r2 == 0) goto L26
            r2 = r3
            goto L28
        L26:
            r2 = 16
        L28:
            r7 = r1 | r2
            r1 = r7 & 19
            r2 = 18
            if (r1 != r2) goto L3d
            boolean r1 = r10.j()
            if (r1 != 0) goto L37
            goto L3d
        L37:
            r10.I()
            r13 = r4
            goto Lf6
        L3d:
            r1 = 718416435(0x2ad22a33, float:3.7332775E-13)
            r10.P(r1)
            java.lang.Object r1 = r10.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L5e
            ui.a r1 = r4.f21369a
            float r1 = r1.f76974a
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            float r1 = r1.floatValue()
            I.c r1 = I.C1235e.a(r1)
            r10.t(r1)
        L5e:
            I.c r1 = (I.C1231c) r1
            r8 = 0
            r5 = 718418778(0x2ad2335a, float:3.7339126E-13)
            java.lang.Object r5 = J3.C.d(r5, r10, r8)
            if (r5 != r2) goto L72
            r5 = 0
            I.c r5 = I.C1235e.a(r5)
            r10.t(r5)
        L72:
            I.c r5 = (I.C1231c) r5
            r10.Y(r8)
            Ta.s r6 = Ta.C2393s.f21386a
            r6.getClass()
            Qj.l0 r6 = Ta.C2393s.f21393h
            z0.t0 r6 = C4.f.c(r6, r10)
            java.lang.Object r9 = r6.getValue()
            Ta.a r9 = (Ta.C2376a) r9
            java.lang.Enum r9 = r9.f21256a
            Ta.e r11 = Ta.EnumC2380e.IDLE
            r13 = 1
            if (r9 != r11) goto L9d
            java.lang.Object r6 = r6.getValue()
            Ta.a r6 = (Ta.C2376a) r6
            Ta.c r6 = r6.f21257b
            Ta.c r9 = Ta.EnumC2378c.RUNNING
            if (r6 != r9) goto L9d
            r6 = r13
            goto L9e
        L9d:
            r6 = r8
        L9e:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r6)
            r11 = 718430248(0x2ad26028, float:3.7370215E-13)
            r10.P(r11)
            boolean r11 = r10.c(r6)
            boolean r14 = r10.C(r1)
            r11 = r11 | r14
            r14 = r7 & 112(0x70, float:1.57E-43)
            if (r14 != r3) goto Lb6
            goto Lb7
        Lb6:
            r13 = r8
        Lb7:
            r3 = r11 | r13
            boolean r11 = r10.C(r5)
            r3 = r3 | r11
            java.lang.Object r11 = r10.A()
            if (r3 != 0) goto Lc6
            if (r11 != r2) goto Lc8
        Lc6:
            r3 = r1
            goto Lcc
        Lc8:
            r3 = r1
            r13 = r4
            r2 = r5
            goto Ld9
        Lcc:
            Ua.B$b r1 = new Ua.B$b
            r2 = r6
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            r13 = r4
            r2 = r5
            r10.t(r1)
            r11 = r1
        Ld9:
            oi.p r11 = (p308oi.p) r11
            r10.Y(r8)
            p506z0.V.g(r9, r11, r10)
            float r1 = r13.f21373e
            int r9 = (int) r1
            r1 = r7 & 14
            r11 = r1 | 4608(0x1200, float:6.457E-42)
            V0.n r1 = r13.f21374f
            float r7 = r13.f21372d
            r8 = 0
            float r4 = r13.f21371c
            r5 = 0
            int r6 = r13.f21370b
            r0 = r15
            b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        Lf6:
            z0.S0 r1 = r10.a0()
            if (r1 == 0) goto L104
            Ua.h r2 = new Ua.h
            r3 = 0
            r2.<init>(r12, r3, r15, r13)
            r1.f85921d = r2
        L104:
            return
    }
}
