package p202ja;

/* JADX INFO: renamed from: ja.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5143u0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static volatile java.lang.Boolean f60956A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static volatile java.lang.Boolean f60957B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static volatile java.lang.Float f60958C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60959D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final p202ja.C5143u0.h f60960E = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p202ja.C5143u0 f60961a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60962b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60963c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f60964d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60965e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60966f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60967g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60968h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60969i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60970j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60971k = null;
    public static final O2.e.a<java.lang.Boolean> l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60972m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60973n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60974o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60975p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60976q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60977r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final O2.e.a<java.lang.Float> f60978s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static volatile java.lang.Boolean f60979t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile java.lang.Boolean f60980u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static volatile boolean f60981v;
    public static volatile java.lang.Boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static volatile java.lang.Boolean f60982x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static volatile java.lang.Boolean f60983y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static volatile java.lang.Boolean f60984z;

    /* JADX INFO: renamed from: ja.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsAllowStreamingOnCellular$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {451}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60985a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.u0$a r0 = new ja.u0$a
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.u0$a r0 = (p202ja.C5143u0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f60985a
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
                ja.u0 r6 = p202ja.C5143u0.f60961a
                r6.getClass()
                ja.E0 r6 = p202ja.C5143u0.j()
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                O2.e$a<java.lang.Boolean> r3 = p202ja.C5143u0.l
                Qj.g r6 = r6.c(r3, r1)
                ja.v0 r1 = new ja.v0
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.b0 r3 = new Qj.b0
                r3.<init>(r6, r1)
                r5.f60985a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
                if (r5 != r0) goto L3e
                return r0
            L3e:
                return r5
        }
    }

    /* JADX INFO: renamed from: ja.u0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsMotionEnabled$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {252}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60986a;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.u0$b r0 = new ja.u0$b
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.u0$b r0 = (p202ja.C5143u0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60986a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                ja.u0 r4 = p202ja.C5143u0.f60961a
                r4.getClass()
                Qj.b0 r4 = p202ja.C5143u0.l()
                r3.f60986a = r2
                java.lang.Object r3 = com.apple.android.music.library3.Q0.v(r4, r3)
                if (r3 != r0) goto L2a
                return r0
            L2a:
                return r3
        }
    }

    /* JADX INFO: renamed from: ja.u0$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsPlaybackUseListeningHistory$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {495}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60987a;

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.u0$c r0 = new ja.u0$c
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.u0$c r0 = (p202ja.C5143u0.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f60987a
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
                ja.u0 r6 = p202ja.C5143u0.f60961a
                r6.getClass()
                ja.E0 r6 = p202ja.C5143u0.j()
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                O2.e$a<java.lang.Boolean> r3 = p202ja.C5143u0.f60972m
                Qj.g r6 = r6.c(r3, r1)
                ja.w0 r1 = new ja.w0
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.b0 r3 = new Qj.b0
                r3.<init>(r6, r1)
                r5.f60987a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
                if (r5 != r0) goto L3e
                return r0
            L3e:
                return r5
        }
    }

    /* JADX INFO: renamed from: ja.u0$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsPlayerMotionReduced$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {301}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60988a;

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.u0$d r0 = new ja.u0$d
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.u0$d r0 = (p202ja.C5143u0.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60988a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Qj.b0 r4 = p202ja.C5143u0.k()
                r3.f60988a = r2
                java.lang.Object r3 = com.apple.android.music.library3.Q0.v(r4, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                return r3
        }
    }

    /* JADX INFO: renamed from: ja.u0$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsVocalAttenuationBubbleTipDismissed$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {605}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60989a;

        public e() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.u0$e r0 = new ja.u0$e
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.u0$e r0 = (p202ja.C5143u0.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f60989a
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
                ja.u0 r6 = p202ja.C5143u0.f60961a
                r6.getClass()
                ja.E0 r6 = p202ja.C5143u0.j()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r3 = p202ja.C5143u0.f60976q
                Qj.g r6 = r6.c(r3, r1)
                ja.A0 r1 = new ja.A0
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.b0 r3 = new Qj.b0
                r3.<init>(r6, r1)
                r5.f60989a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
                if (r5 != r0) goto L3e
                return r0
            L3e:
                return r5
        }
    }

    /* JADX INFO: renamed from: ja.u0$f */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedIsVocalAttenuationEnabled$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {651}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60990a;

        public f() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.u0$f r0 = new ja.u0$f
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.u0$f r0 = (p202ja.C5143u0.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60990a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                ja.u0 r4 = p202ja.C5143u0.f60961a
                r3.f60990a = r2
                r4.getClass()
                ja.E0 r4 = p202ja.C5143u0.j()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r2 = p202ja.C5143u0.f60977r
                java.lang.Object r3 = r4.e(r2, r1, r3)
                if (r3 != r0) goto L2e
                return r0
            L2e:
                return r3
        }
    }

    /* JADX INFO: renamed from: ja.u0$g */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$cachedUseCellularDataSaver$2$initial$1", f = "PlaybackPreferencesManager.kt", l = {561}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60991a;

        public g() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.u0$g r0 = new ja.u0$g
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.u0$g r0 = (p202ja.C5143u0.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f60991a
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
                ja.u0 r6 = p202ja.C5143u0.f60961a
                r6.getClass()
                ja.E0 r6 = p202ja.C5143u0.j()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r3 = p202ja.C5143u0.f60974o
                Qj.g r6 = r6.c(r3, r1)
                ja.z0 r1 = new ja.z0
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.b0 r3 = new Qj.b0
                r3.<init>(r6, r1)
                r5.f60991a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
                if (r5 != r0) goto L3e
                return r0
            L3e:
                return r5
        }
    }

    /* JADX INFO: renamed from: ja.u0$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements K2.InterfaceC1577e<O2.e> {
        @Override // K2.InterfaceC1577e
        public final kotlin.Unit e() {
                r0 = this;
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // K2.InterfaceC1577e
        public final java.lang.Object f(O2.e r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                O2.e r1 = (O2.e) r1
                java.util.Map r0 = r1.a()
                O2.e$a<java.lang.String> r1 = p202ja.C5143u0.f60959D
                java.lang.Object r0 = r0.get(r1)
                boolean r0 = r0 instanceof java.lang.String
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }

        @Override // K2.InterfaceC1577e
        public final java.lang.Object g(java.lang.Object r2, K2.C1580h r3) {
                r1 = this;
                O2.e r2 = (O2.e) r2
                O2.a r1 = r2.d()
                java.util.Map r2 = r2.a()
                O2.e$a<java.lang.String> r3 = p202ja.C5143u0.f60959D
                java.lang.Object r2 = r2.get(r3)
                boolean r3 = r2 instanceof java.lang.String
                if (r3 == 0) goto L17
                java.lang.String r2 = (java.lang.String) r2
                goto L18
            L17:
                r2 = 0
            L18:
                ja.u0 r3 = p202ja.C5143u0.f60961a
                r3.getClass()
                O2.e$a<java.lang.Integer> r3 = p202ja.C5143u0.f60975p
                if (r2 == 0) goto L2c
                java.lang.Integer r2 = Gj.v.q(r2)
                if (r2 == 0) goto L2c
                int r2 = r2.intValue()
                goto L2e
            L2c:
                r2 = 200(0xc8, float:2.8E-43)
            L2e:
                java.lang.Integer r0 = new java.lang.Integer
                r0.<init>(r2)
                r1.h(r3, r0)
                O2.a r1 = r1.e()
                return r1
        }
    }

    static {
            ja.u0 r0 = new ja.u0
            r0.<init>()
            p202ja.C5143u0.f60961a = r0
            java.lang.String r0 = "use_data_streaming"
            O2.h.a(r0)
            java.lang.String r0 = "key_automation_disable_playback_animation"
            O2.h.a(r0)
            java.lang.String r0 = "key_dolby_atmos_download_enabled"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5143u0.f60962b = r0
            java.lang.String r0 = "key_download_audio_quality"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.C5143u0.f60963c = r0
            java.lang.String r0 = "HIGH_QUALITY"
            p202ja.C5143u0.f60964d = r0
            java.lang.String r0 = "purge_has_playbackv1_cache"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5143u0.f60965e = r0
            java.lang.String r0 = "key_is_motion_enabled"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5143u0.f60966f = r0
            java.lang.String r0 = "key_is_player_motion_reduced"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5143u0.f60967g = r0
            java.lang.String r0 = "key_is_playback_error_dialog_pending_to_show"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.C5143u0.f60968h = r0
            java.lang.String r0 = "key_player_current_mode"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.C5143u0.f60969i = r0
            java.lang.String r0 = "key_preference_media_playback_completed"
            O2.h.a(r0)
            java.lang.String r0 = "now_playing_controls_tutorial"
            O2.h.a(r0)
            java.lang.String r0 = "stream_high_quality_cellular"
            O2.h.a(r0)
            java.lang.String r0 = "equalizer"
            O2.h.a(r0)
            java.lang.String r0 = "key_sound_check"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5143u0.f60970j = r0
            java.lang.String r0 = "key_equalizer_warning_dialog"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5143u0.f60971k = r0
            java.lang.String r0 = "key_allow_streaming_on_cellular"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5143u0.l = r0
            java.lang.String r0 = "playback_use_listening_history"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5143u0.f60972m = r0
            java.lang.String r0 = "key_playback_show_lockscreen_art"
            O2.h.a(r0)
            java.lang.String r0 = "key_dolby_atmos_preference"
            O2.h.a(r0)
            java.lang.String r0 = "key_dolby_atmos_download_preference"
            O2.h.a(r0)
            java.lang.String r0 = "key_crossfade_duration"
            O2.h.b(r0)
            java.lang.String r0 = "key_enable_crossfade"
            O2.h.a(r0)
            java.lang.String r0 = "key_use_cellular_data"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5143u0.f60973n = r0
            java.lang.String r0 = "key_use_cellular_data_saver"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5143u0.f60974o = r0
            java.lang.String r0 = "key_streaming_cache_size"
            O2.e$a r1 = O2.h.b(r0)
            p202ja.C5143u0.f60975p = r1
            java.lang.String r1 = "key_vocal_attenuation_bubble_tip_dismissed"
            O2.e$a r1 = O2.h.a(r1)
            p202ja.C5143u0.f60976q = r1
            java.lang.String r1 = "key_vocal_attenuation_enabled"
            O2.e$a r1 = O2.h.a(r1)
            p202ja.C5143u0.f60977r = r1
            O2.e$a r1 = new O2.e$a
            java.lang.String r2 = "key_vocal_attenuation_level"
            r1.<init>(r2)
            p202ja.C5143u0.f60978s = r1
            O2.e$a r0 = O2.h.d(r0)
            p202ja.C5143u0.f60959D = r0
            ja.u0$h r0 = new ja.u0$h
            r0.<init>()
            p202ja.C5143u0.f60960E = r0
            return
    }

    public C5143u0() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final boolean a() {
            java.lang.Boolean r0 = p202ja.C5143u0.f60982x
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.u0 r0 = p202ja.C5143u0.f60961a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.C5143u0.f60982x     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            goto L31
        L18:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L16
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L16
            ja.u0$a r2 = new ja.u0$a     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.C5143u0.f60982x = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            throw r1
    }

    public static final boolean b() {
            java.lang.Boolean r0 = p202ja.C5143u0.w
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.u0 r0 = p202ja.C5143u0.f60961a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.C5143u0.w     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            goto L2e
        L18:
            ja.E0 r1 = j()     // Catch: java.lang.Throwable -> L16
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5143u0.f60971k     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = r1.d(r2, r3)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.C5143u0.w = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L2e:
            monitor-exit(r0)
            throw r1
    }

    public static final boolean c() {
            java.lang.Boolean r0 = p202ja.C5143u0.f60979t
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.u0 r0 = p202ja.C5143u0.f60961a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.C5143u0.f60979t     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            goto L31
        L18:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L16
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L16
            ja.u0$b r2 = new ja.u0$b     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.C5143u0.f60979t = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            throw r1
    }

    public static final boolean d() {
            java.lang.Boolean r0 = p202ja.C5143u0.f60983y
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.u0 r0 = p202ja.C5143u0.f60961a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.C5143u0.f60983y     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            goto L31
        L18:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L16
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L16
            ja.u0$c r2 = new ja.u0$c     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.C5143u0.f60983y = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            throw r1
    }

    public static final boolean e() {
            java.lang.Boolean r0 = p202ja.C5143u0.f60980u
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.u0 r0 = p202ja.C5143u0.f60961a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.C5143u0.f60980u     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            goto L31
        L18:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L16
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L16
            ja.u0$d r2 = new ja.u0$d     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.C5143u0.f60980u = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            throw r1
    }

    public static final boolean f() {
            java.lang.Boolean r0 = p202ja.C5143u0.f60956A
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.u0 r0 = p202ja.C5143u0.f60961a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.C5143u0.f60956A     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            goto L31
        L18:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L16
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L16
            ja.u0$e r2 = new ja.u0$e     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.C5143u0.f60956A = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            throw r1
    }

    public static final boolean g() {
            java.lang.Boolean r0 = p202ja.C5143u0.f60957B
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.u0 r0 = p202ja.C5143u0.f60961a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.C5143u0.f60957B     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            goto L31
        L18:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L16
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L16
            ja.u0$f r2 = new ja.u0$f     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.C5143u0.f60957B = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            throw r1
    }

    public static final boolean h() {
            java.lang.Boolean r0 = p202ja.C5143u0.f60984z
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.u0 r0 = p202ja.C5143u0.f60961a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.C5143u0.f60984z     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            goto L31
        L18:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L16
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L16
            ja.u0$g r2 = new ja.u0$g     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.C5143u0.f60984z = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            throw r1
    }

    public static final java.lang.String i() {
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.isLosslessEnabled()
            if (r0 == 0) goto L1e
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            ja.E0 r0 = j()
            O2.e$a<java.lang.String> r1 = p202ja.C5143u0.f60963c
            java.lang.String r2 = p202ja.C5143u0.f60964d
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L1e:
            java.lang.String r0 = "NONE"
            return r0
    }

    public static p202ja.E0 j() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r0 = r0.e()
            return r0
    }

    public static final Qj.C1824b0 k() {
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            ja.E0 r0 = j()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5143u0.f60967g
            Qj.g r0 = r0.c(r2, r1)
            ja.x0 r1 = new ja.x0
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            Qj.b0 r2 = new Qj.b0
            r2.<init>(r0, r1)
            return r2
    }

    public static Qj.C1824b0 l() {
            ja.E0 r0 = j()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5143u0.f60966f
            Qj.g r0 = r0.c(r2, r1)
            ja.y0 r1 = new ja.y0
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            Qj.b0 r2 = new Qj.b0
            r2.<init>(r0, r1)
            return r2
    }

    public static final void m(java.util.ArrayList<java.lang.String> r2) {
            if (r2 != 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            p202ja.C5143u0.f60981v = r0
            if (r2 != 0) goto Lb
            r2 = 0
            goto L14
        Lb:
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>(r2)
            java.lang.String r2 = r0.toString()
        L14:
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            ja.E0 r0 = j()
            O2.e$a<java.lang.String> r1 = p202ja.C5143u0.f60968h
            r0.h(r1, r2)
            return
    }
}
