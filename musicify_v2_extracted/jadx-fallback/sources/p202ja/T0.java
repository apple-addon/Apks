package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p202ja.T0 f60558a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60559b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60560c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60561d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60562e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60563f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60564g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O2.e.a<java.util.Set<java.lang.String>> f60565h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60566i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60567j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final O2.e.a<java.util.Set<java.lang.String>> f60568k = null;
    public static final O2.e.a<java.lang.Boolean> l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60569m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60570n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile java.lang.Boolean f60571o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile java.lang.Boolean f60572p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile java.lang.Boolean f60573q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static volatile java.lang.Boolean f60574r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile java.lang.Boolean f60575s;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.SocialPreferencesManager$cachedIsAllowExplicitProfilesConnect$2$initial$1", f = "SocialPreferencesManager.kt", l = {126}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60576a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.T0$a r0 = new ja.T0$a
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
                ja.T0$a r0 = (ja.T0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f60576a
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
                ja.T0 r6 = p202ja.T0.f60558a
                ja.E0 r6 = p202ja.T0.e()
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                O2.e$a<java.lang.Boolean> r3 = p202ja.T0.f60559b
                Qj.g r6 = r6.c(r3, r1)
                ja.U0 r1 = new ja.U0
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.b0 r3 = new Qj.b0
                r3.<init>(r6, r1)
                r5.f60576a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
                if (r5 != r0) goto L3b
                return r0
            L3b:
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.SocialPreferencesManager$cachedIsBlockedSocialOnboarded$2$initial$1", f = "SocialPreferencesManager.kt", l = {259}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60577a;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.T0$b r0 = new ja.T0$b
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
                ja.T0$b r0 = (ja.T0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f60577a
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
                ja.T0 r6 = p202ja.T0.f60558a
                ja.E0 r6 = p202ja.T0.e()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r3 = p202ja.T0.f60561d
                Qj.g r6 = r6.c(r3, r1)
                ja.V0 r1 = new ja.V0
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.b0 r3 = new Qj.b0
                r3.<init>(r6, r1)
                r5.f60577a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
                if (r5 != r0) goto L3b
                return r0
            L3b:
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.SocialPreferencesManager$cachedIsCollaborationPlaylistTooltipDismissed$2$initial$1", f = "SocialPreferencesManager.kt", l = {296}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60578a;

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.T0$c r0 = new ja.T0$c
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
                ja.T0$c r0 = (ja.T0.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60578a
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
                r3.f60578a = r2
                ja.E0 r4 = p202ja.T0.e()
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                O2.e$a<java.lang.Boolean> r2 = p202ja.T0.f60562e
                java.lang.Object r3 = r4.e(r2, r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                return r3
        }
    }

    static {
            ja.T0 r0 = new ja.T0
            r0.<init>()
            p202ja.T0.f60558a = r0
            java.lang.String r0 = "explicit_profiles_connect"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.T0.f60559b = r0
            java.lang.String r0 = "has_social_profile"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.T0.f60560c = r0
            java.lang.String r0 = "is_blocked_social_onboarded"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.T0.f60561d = r0
            java.lang.String r0 = "key_is_collaboration_playlist_tooltip_dismissed"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.T0.f60562e = r0
            java.lang.String r0 = "is_social_onboarded"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.T0.f60563f = r0
            java.lang.String r0 = "is_social_onboarding_cancelled"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.T0.f60564g = r0
            java.lang.String r0 = "key_onboarding_follow_ids"
            O2.e$a r0 = O2.h.e(r0)
            p202ja.T0.f60565h = r0
            java.lang.String r0 = "key_private_profile_invitation_count"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.T0.f60566i = r0
            java.lang.String r0 = "updated_profile_image_uri"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.T0.f60567j = r0
            java.lang.String r0 = "key_share_palylist_ids"
            O2.e$a r0 = O2.h.e(r0)
            p202ja.T0.f60568k = r0
            java.lang.String r0 = "show_social_reminder_collection"
            O2.h.a(r0)
            java.lang.String r0 = "show_social_reminder_for_you"
            O2.h.a(r0)
            java.lang.String r0 = "show_social_reminder_left_nav"
            O2.h.a(r0)
            java.lang.String r0 = "key_show_social_onboarding_on_launch"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.T0.l = r0
            java.lang.String r0 = "refresh_social_badge"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.T0.f60569m = r0
            java.lang.String r0 = "refresh_social_profile"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.T0.f60570n = r0
            java.lang.String r0 = "key_social_profile_recommended_ids"
            O2.h.e(r0)
            java.lang.String r0 = "userprofile_lastvalidated_at"
            O2.h.c(r0)
            return
    }

    public static final boolean a() {
            java.lang.Boolean r0 = p202ja.T0.f60571o
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.T0 r0 = p202ja.T0.f60558a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.T0.f60571o     // Catch: java.lang.Throwable -> L16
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
            ja.T0$a r2 = new ja.T0$a     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.T0.f60571o = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            throw r1
    }

    public static final boolean b() {
            java.lang.Boolean r0 = p202ja.T0.f60573q
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.T0 r0 = p202ja.T0.f60558a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.T0.f60573q     // Catch: java.lang.Throwable -> L16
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
            ja.T0$b r2 = new ja.T0$b     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.T0.f60573q = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            throw r1
    }

    public static final boolean c() {
            java.lang.Boolean r0 = p202ja.T0.f60574r
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.T0 r0 = p202ja.T0.f60558a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.T0.f60574r     // Catch: java.lang.Throwable -> L16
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
            ja.T0$c r2 = new ja.T0$c     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.T0.f60574r = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L31:
            monitor-exit(r0)
            throw r1
    }

    public static final boolean d() {
            java.lang.Boolean r0 = p202ja.T0.f60575s
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            ja.T0 r0 = p202ja.T0.f60558a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.T0.f60575s     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            goto L2e
        L18:
            ja.E0 r1 = e()     // Catch: java.lang.Throwable -> L16
            O2.e$a<java.lang.Boolean> r2 = p202ja.T0.f60563f     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = r1.d(r2, r3)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L16
            boolean r2 = r1.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.T0.f60575s = r1     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r2
        L2e:
            monitor-exit(r0)
            throw r1
    }

    public static p202ja.E0 e() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r0 = r0.e()
            return r0
    }

    public static final java.lang.Object f(p150gi.i r3) {
            ja.E0 r0 = e()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.T0.f60560c
            java.lang.Object r3 = r0.e(r2, r1, r3)
            return r3
    }

    public static final java.lang.Object g(p150gi.c r5) {
            boolean r0 = r5 instanceof p202ja.W0
            if (r0 == 0) goto L13
            r0 = r5
            ja.W0 r0 = (p202ja.W0) r0
            int r1 = r0.f60586b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60586b = r1
            goto L18
        L13:
            ja.W0 r0 = new ja.W0
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f60585a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60586b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r5)
            return r5
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L32:
            p020ai.r.b(r5)
            goto L4a
        L36:
            p020ai.r.b(r5)
            ja.E0 r5 = e()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.f60586b = r4
            O2.e$a<java.lang.Boolean> r4 = p202ja.T0.f60559b
            java.lang.Object r5 = r5.e(r4, r2, r0)
            if (r5 != r1) goto L4a
            goto L65
        L4a:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L55
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        L55:
            ja.E0 r5 = e()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.f60586b = r3
            O2.e$a<java.lang.Boolean> r3 = p202ja.T0.f60563f
            java.lang.Object r5 = r5.e(r3, r2, r0)
            if (r5 != r1) goto L66
        L65:
            return r1
        L66:
            return r5
    }

    public static final boolean h() {
            ja.E0 r0 = e()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.T0.f60563f
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public static final boolean i() {
            ja.E0 r0 = e()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.T0.f60559b
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L16
            r0 = 0
            return r0
        L16:
            boolean r0 = h()
            return r0
    }

    public static final void j(boolean r2) {
            ja.T0 r0 = p202ja.T0.f60558a
            monitor-enter(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L1a
            p202ja.T0.f60571o = r1     // Catch: java.lang.Throwable -> L1a
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)
            ja.E0 r0 = e()
            O2.e$a<java.lang.Boolean> r1 = p202ja.T0.f60559b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.h(r1, r2)
            return
        L1a:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    public static final void k(boolean r2) {
            ja.T0 r0 = p202ja.T0.f60558a
            monitor-enter(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L1a
            p202ja.T0.f60573q = r1     // Catch: java.lang.Throwable -> L1a
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)
            ja.E0 r0 = e()
            O2.e$a<java.lang.Boolean> r1 = p202ja.T0.f60561d
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.h(r1, r2)
            return
        L1a:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    public static final void l(boolean r2) {
            ja.T0 r0 = p202ja.T0.f60558a
            monitor-enter(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L1a
            p202ja.T0.f60572p = r1     // Catch: java.lang.Throwable -> L1a
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)
            ja.E0 r0 = e()
            O2.e$a<java.lang.Boolean> r1 = p202ja.T0.f60560c
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.h(r1, r2)
            return
        L1a:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    public static final void m(boolean r2) {
            ja.T0 r0 = p202ja.T0.f60558a
            monitor-enter(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L1a
            p202ja.T0.f60575s = r1     // Catch: java.lang.Throwable -> L1a
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)
            ja.E0 r0 = e()
            O2.e$a<java.lang.Boolean> r1 = p202ja.T0.f60563f
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.h(r1, r2)
            return
        L1a:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }

    public static final void n(boolean r2) {
            ja.E0 r0 = e()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            O2.e$a<java.lang.Boolean> r1 = p202ja.T0.f60570n
            r0.h(r1, r2)
            return
    }

    public static final java.lang.Object o(p150gi.c r6) {
            boolean r0 = r6 instanceof p202ja.Y0
            if (r0 == 0) goto L13
            r0 = r6
            ja.Y0 r0 = (p202ja.Y0) r0
            int r1 = r0.f60631b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60631b = r1
            goto L18
        L13:
            ja.Y0 r0 = new ja.Y0
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f60630a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60631b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L5a
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2f:
            p020ai.r.b(r6)
            java.lang.Boolean r6 = p202ja.T0.f60571o
            if (r6 == 0) goto L39
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L39:
            ja.E0 r6 = e()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r4 = p202ja.T0.f60559b
            Qj.g r6 = r6.c(r4, r2)
            ja.U0 r2 = new ja.U0
            r4 = 2
            r5 = 0
            r2.<init>(r4, r5)
            Qj.b0 r4 = new Qj.b0
            r4.<init>(r6, r2)
            r0.f60631b = r3
            java.lang.Object r6 = com.apple.android.music.library3.Q0.v(r4, r0)
            if (r6 != r1) goto L5a
            return r1
        L5a:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.booleanValue()
            ja.T0 r0 = p202ja.T0.f60558a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.T0.f60571o     // Catch: java.lang.Throwable -> L69
            if (r1 != 0) goto L6b
            p202ja.T0.f60571o = r6     // Catch: java.lang.Throwable -> L69
            goto L6b
        L69:
            r6 = move-exception
            goto L6f
        L6b:
            monitor-exit(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L6f:
            monitor-exit(r0)
            throw r6
    }

    public static final java.lang.Object p(p150gi.c r6) {
            boolean r0 = r6 instanceof p202ja.Z0
            if (r0 == 0) goto L13
            r0 = r6
            ja.Z0 r0 = (p202ja.Z0) r0
            int r1 = r0.f60637b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60637b = r1
            goto L18
        L13:
            ja.Z0 r0 = new ja.Z0
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f60636a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60637b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L5a
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2f:
            p020ai.r.b(r6)
            java.lang.Boolean r6 = p202ja.T0.f60575s
            if (r6 == 0) goto L39
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L39:
            ja.E0 r6 = e()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r4 = p202ja.T0.f60563f
            Qj.g r6 = r6.c(r4, r2)
            ja.X0 r2 = new ja.X0
            r4 = 2
            r5 = 0
            r2.<init>(r4, r5)
            Qj.b0 r4 = new Qj.b0
            r4.<init>(r6, r2)
            r0.f60637b = r3
            java.lang.Object r6 = com.apple.android.music.library3.Q0.v(r4, r0)
            if (r6 != r1) goto L5a
            return r1
        L5a:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.booleanValue()
            ja.T0 r0 = p202ja.T0.f60558a
            monitor-enter(r0)
            java.lang.Boolean r1 = p202ja.T0.f60575s     // Catch: java.lang.Throwable -> L69
            if (r1 != 0) goto L6b
            p202ja.T0.f60575s = r6     // Catch: java.lang.Throwable -> L69
            goto L6b
        L69:
            r6 = move-exception
            goto L6f
        L6b:
            monitor-exit(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L6f:
            monitor-exit(r0)
            throw r6
    }
}
