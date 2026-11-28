package p202ja;

/* JADX INFO: renamed from: ja.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5120i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p202ja.C5120i0 f60834a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60835b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f60836c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60837d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60838e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60839f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60840g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60841h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60842i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f60843j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60844k = null;
    public static final O2.e.a<java.lang.Boolean> l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60845m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile java.lang.Integer f60846n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile java.lang.Boolean f60847o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile java.lang.Integer f60848p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile java.lang.Boolean f60849q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile com.apple.android.music.player.O f60850r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile java.lang.Boolean f60851s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static volatile java.lang.Boolean f60852t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile java.lang.Boolean f60853u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p202ja.C5120i0.g f60854v = null;

    /* JADX INFO: renamed from: ja.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedIsPlayerReturnToLyrics$initial$1", f = "LyricsPreferencesManager.kt", l = {540}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60855a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.i0$a r0 = new ja.i0$a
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
                ja.i0$a r0 = (p202ja.C5120i0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f60855a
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
                ja.i0 r6 = p202ja.C5120i0.f60834a
                ja.E0 r6 = p202ja.C5120i0.h()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r3 = p202ja.C5120i0.f60845m
                Qj.g r6 = r6.c(r3, r1)
                ja.k0 r1 = new ja.k0
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.b0 r3 = new Qj.b0
                r3.<init>(r6, r1)
                r5.f60855a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
                if (r5 != r0) goto L3b
                return r0
            L3b:
                return r5
        }
    }

    /* JADX INFO: renamed from: ja.i0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedKaraokeAnimationMode$2$initial$1", f = "LyricsPreferencesManager.kt", l = {137}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60856a;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.i0$b r0 = new ja.i0$b
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.i0$b r0 = (p202ja.C5120i0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60856a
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
                ja.i0 r4 = p202ja.C5120i0.f60834a
                r3.f60856a = r2
                ja.E0 r4 = p202ja.C5120i0.h()
                java.lang.Integer r1 = new java.lang.Integer
                int r2 = p202ja.C5120i0.f60836c
                r1.<init>(r2)
                O2.e$a<java.lang.Integer> r2 = p202ja.C5120i0.f60835b
                java.lang.Object r3 = r4.e(r2, r1, r3)
                if (r3 != r0) goto L30
                return r0
            L30:
                return r3
        }
    }

    /* JADX INFO: renamed from: ja.i0$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedLyricsLargerTextOption$initial$1", f = "LyricsPreferencesManager.kt", l = {398}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.player.O>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60857a;

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.i0$c r0 = new ja.i0$c
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.O> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.i0$c r0 = (p202ja.C5120i0.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60857a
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
                ja.i0 r4 = p202ja.C5120i0.f60834a
                Qj.b0 r4 = p202ja.C5120i0.i()
                r3.f60857a = r2
                java.lang.Object r3 = com.apple.android.music.library3.Q0.v(r4, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                return r3
        }
    }

    /* JADX INFO: renamed from: ja.i0$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedLyricsTranslationsBubbleTipDismissed$2$initial$1", f = "LyricsPreferencesManager.kt", l = {192}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60858a;

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.i0$d r0 = new ja.i0$d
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
                ja.i0$d r0 = (p202ja.C5120i0.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f60858a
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
                ja.i0 r6 = p202ja.C5120i0.f60834a
                ja.E0 r6 = p202ja.C5120i0.h()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r3 = p202ja.C5120i0.f60837d
                Qj.g r6 = r6.c(r3, r1)
                ja.n0 r1 = new ja.n0
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.b0 r3 = new Qj.b0
                r3.<init>(r6, r1)
                r5.f60858a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
                if (r5 != r0) goto L3b
                return r0
            L3b:
                return r5
        }
    }

    /* JADX INFO: renamed from: ja.i0$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedLyricsTranslationsButtonDisplayCount$initial$1", f = "LyricsPreferencesManager.kt", l = {242}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60859a;

        public e() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.i0$e r0 = new ja.i0$e
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.i0$e r0 = (p202ja.C5120i0.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f60859a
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
                ja.i0 r6 = p202ja.C5120i0.f60834a
                ja.E0 r6 = p202ja.C5120i0.h()
                r1 = 0
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                O2.e$a<java.lang.Integer> r3 = p202ja.C5120i0.f60838e
                Qj.g r6 = r6.c(r3, r1)
                ja.o0 r1 = new ja.o0
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.b0 r3 = new Qj.b0
                r3.<init>(r6, r1)
                r5.f60859a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
                if (r5 != r0) goto L3e
                return r0
            L3e:
                return r5
        }
    }

    /* JADX INFO: renamed from: ja.i0$f */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$cachedPlayerLyricsTranslationSelected$initial$1", f = "LyricsPreferencesManager.kt", l = {486}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60860a;

        public f() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.i0$f r0 = new ja.i0$f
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
                ja.i0$f r0 = (p202ja.C5120i0.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60860a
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
                ja.i0 r4 = p202ja.C5120i0.f60834a
                Qj.b0 r4 = p202ja.C5120i0.j()
                r3.f60860a = r2
                java.lang.Object r3 = com.apple.android.music.library3.Q0.v(r4, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                return r3
        }
    }

    /* JADX INFO: renamed from: ja.i0$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements K2.InterfaceC1577e<O2.e> {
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
                O2.e$a<java.lang.String> r0 = p202ja.C5120i0.f60841h
                boolean r0 = r1.b(r0)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }

        @Override // K2.InterfaceC1577e
        public final java.lang.Object g(java.lang.Object r2, K2.C1580h r3) {
                r1 = this;
                O2.e r2 = (O2.e) r2
                O2.a r1 = r2.d()
                O2.e$a<java.lang.String> r2 = p202ja.C5120i0.f60841h
                java.lang.Object r2 = r1.c(r2)
                java.lang.String r2 = (java.lang.String) r2
                if (r2 == 0) goto L37
                com.apple.android.music.player.O r2 = com.apple.android.music.player.O.valueOf(r2)     // Catch: java.lang.Throwable -> L15
                goto L1a
            L15:
                r2 = move-exception
                ai.q$a r2 = p020ai.r.a(r2)
            L1a:
                com.apple.android.music.player.O r3 = com.apple.android.music.player.O.LYRICS
                boolean r0 = r2 instanceof ai.q.a
                if (r0 == 0) goto L21
                r2 = r3
            L21:
                com.apple.android.music.player.O r2 = (com.apple.android.music.player.O) r2
                com.apple.android.music.player.O r3 = com.apple.android.music.player.O.PRONUNCIATION
                if (r2 != r3) goto L29
                com.apple.android.music.player.O r2 = com.apple.android.music.player.O.TRANSLITERATION
            L29:
                O2.e$a<java.lang.Integer> r3 = p202ja.C5120i0.f60842i
                int r2 = r2.ordinal()
                java.lang.Integer r0 = new java.lang.Integer
                r0.<init>(r2)
                r1.h(r3, r0)
            L37:
                O2.e$a<java.lang.String> r2 = p202ja.C5120i0.f60841h
                r1.g(r2)
                O2.a r1 = r1.e()
                return r1
        }
    }

    static {
            ja.i0 r0 = new ja.i0
            r0.<init>()
            p202ja.C5120i0.f60834a = r0
            java.lang.String r0 = "key_automation_disable_lyrics"
            O2.h.a(r0)
            java.lang.String r0 = "key_is_offline_lyrics_enabled"
            O2.h.a(r0)
            java.lang.String r0 = "key_karaoke_animation_mode"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.C5120i0.f60835b = r0
            r0 = 2
            p202ja.C5120i0.f60836c = r0
            java.lang.String r0 = "key_lyrics_translations_bubble_tip_dismissed"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5120i0.f60837d = r0
            java.lang.String r0 = "key_lyrics_translations_button_display_count"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.C5120i0.f60838e = r0
            java.lang.String r0 = "key_needs_lyrics_feature"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5120i0.f60839f = r0
            java.lang.String r0 = "key_player_is_lyrics_feature_defaults_init"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5120i0.f60840g = r0
            java.lang.String r0 = "key_player_lyrics_larger_text_option"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.C5120i0.f60841h = r0
            java.lang.String r0 = "key_player_lyrics_larger_text_option_int"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.C5120i0.f60842i = r0
            com.apple.android.music.player.O r0 = com.apple.android.music.player.O.LYRICS
            int r0 = r0.ordinal()
            p202ja.C5120i0.f60843j = r0
            java.lang.String r0 = "key_player_lyrics_pronunciation_selected"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5120i0.f60844k = r0
            java.lang.String r0 = "key_player_lyrics_translation_selected"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5120i0.l = r0
            java.lang.String r0 = "key_player_return_to_lyrics"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.C5120i0.f60845m = r0
            ja.i0$g r0 = new ja.i0$g
            r0.<init>()
            p202ja.C5120i0.f60854v = r0
            return
    }

    public static final boolean a() {
            java.lang.Boolean r0 = p202ja.C5120i0.f60853u
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.i0$a r1 = new ja.i0$a
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            java.lang.Object r0 = Nj.C1699g.d(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            p202ja.C5120i0.f60853u = r0
            return r1
    }

    public static final int b() {
            java.lang.Integer r0 = p202ja.C5120i0.f60846n
            if (r0 == 0) goto L9
            int r0 = r0.intValue()
            return r0
        L9:
            ja.i0 r0 = p202ja.C5120i0.f60834a
            monitor-enter(r0)
            java.lang.Integer r1 = p202ja.C5120i0.f60846n     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            goto L35
        L18:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L16
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L16
            ja.i0$b r2 = new ja.i0$b     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L16
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L16
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L16
            p202ja.C5120i0.f60846n = r2     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L35:
            monitor-exit(r0)
            throw r1
    }

    public static final com.apple.android.music.player.O c() {
            com.apple.android.music.player.O r0 = p202ja.C5120i0.f60850r
            if (r0 == 0) goto L5
            return r0
        L5:
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.i0$c r1 = new ja.i0$c
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            java.lang.Object r0 = Nj.C1699g.d(r0, r1)
            com.apple.android.music.player.O r0 = (com.apple.android.music.player.O) r0
            p202ja.C5120i0.f60850r = r0
            return r0
    }

    public static final boolean d() {
            java.lang.Boolean r0 = p202ja.C5120i0.f60847o
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.i0 r0 = p202ja.C5120i0.f60834a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.C5120i0.f60847o     // Catch: java.lang.Throwable -> L16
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
            ja.i0$d r2 = new ja.i0$d     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.C5120i0.f60847o = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            throw r1
    }

    public static final int e() {
            java.lang.Integer r0 = p202ja.C5120i0.f60848p
            if (r0 == 0) goto L9
            int r0 = r0.intValue()
            return r0
        L9:
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.i0$e r1 = new ja.i0$e
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            java.lang.Object r0 = Nj.C1699g.d(r0, r1)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            p202ja.C5120i0.f60848p = r1
            return r0
    }

    public static final boolean f() {
            java.lang.Boolean r0 = p202ja.C5120i0.f60849q
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.E0 r0 = h()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5120i0.f60840g
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            p202ja.C5120i0.f60849q = r0
            return r1
    }

    public static final boolean g() {
            java.lang.Boolean r0 = p202ja.C5120i0.f60852t
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.i0$f r1 = new ja.i0$f
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            java.lang.Object r0 = Nj.C1699g.d(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            p202ja.C5120i0.f60852t = r0
            return r1
    }

    public static p202ja.E0 h() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r0 = r0.e()
            return r0
    }

    public static Qj.C1824b0 i() {
            ja.E0 r0 = h()
            int r1 = p202ja.C5120i0.f60843j
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            O2.e$a<java.lang.Integer> r2 = p202ja.C5120i0.f60842i
            Qj.g r0 = r0.c(r2, r1)
            T4.q r1 = new T4.q
            r2 = 1
            r1.<init>(r0, r2)
            ja.m0 r0 = new ja.m0
            r2 = 2
            r3 = 0
            r0.<init>(r2, r3)
            Qj.b0 r2 = new Qj.b0
            r2.<init>(r1, r0)
            return r2
    }

    public static Qj.C1824b0 j() {
            ja.E0 r0 = h()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5120i0.l
            Qj.g r0 = r0.c(r2, r1)
            ja.q0 r1 = new ja.q0
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)
            Qj.b0 r2 = new Qj.b0
            r2.<init>(r0, r1)
            return r2
    }

    public static final void k(com.apple.android.music.player.O r2) {
            java.lang.String r0 = "option"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.player.O r0 = com.apple.android.music.player.O.PRONUNCIATION
            if (r2 != r0) goto Lb
            com.apple.android.music.player.O r2 = com.apple.android.music.player.O.TRANSLITERATION
        Lb:
            p202ja.C5120i0.f60850r = r2
            ja.E0 r0 = h()
            O2.e$a<java.lang.Integer> r1 = p202ja.C5120i0.f60842i
            int r2 = r2.ordinal()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.h(r1, r2)
            return
    }

    public static final void l() {
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            p202ja.C5120i0.f60849q = r0
            ja.E0 r1 = h()
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5120i0.f60840g
            r1.h(r2, r0)
            return
    }

    public static final void m(boolean r2) {
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            p202ja.C5120i0.f60851s = r0
            ja.E0 r0 = h()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5120i0.f60844k
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.h(r1, r2)
            return
    }

    public static final void n(boolean r2) {
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            p202ja.C5120i0.f60852t = r0
            ja.E0 r0 = h()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5120i0.l
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.h(r1, r2)
            return
    }

    public static final void o(boolean r2) {
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            p202ja.C5120i0.f60853u = r0
            ja.E0 r0 = h()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5120i0.f60845m
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.h(r1, r2)
            return
    }
}
