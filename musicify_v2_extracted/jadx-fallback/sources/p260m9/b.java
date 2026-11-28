package p260m9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements p380s9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> f65170a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.MediaApiSharedPreferencesImpl$getTimestamp$1$fromDisk$1", f = "MediaApiSharedPreferencesImpl.kt", l = {78}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Long>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f65171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f65172b;

        public a(java.lang.String r1, kotlin.coroutines.Continuation<? super m9.b.a> r2) {
                r0 = this;
                r0.f65172b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                m9.b$a r1 = new m9.b$a
                java.lang.String r0 = r0.f65172b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Long> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m9.b$a r0 = (m9.b.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f65171a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                return r7
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.a.c()
                ja.E0 r7 = r7.e()
                java.lang.String r1 = r6.f65172b
                O2.e$a r1 = O2.h.c(r1)
                java.lang.Long r3 = new java.lang.Long
                r4 = 0
                r3.<init>(r4)
                r6.f65171a = r2
                java.lang.Object r6 = r7.e(r1, r3, r6)
                if (r6 != r0) goto L38
                return r0
            L38:
                return r6
        }
    }

    public b() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f65170a = r0
            return
    }

    @Override // p380s9.c
    public final boolean a() {
            r1 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r1 = r1.getUseCellularData(r0)
            return r1
    }

    @Override // p380s9.c
    public final void b(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "token"
            kotlin.jvm.internal.l.g(r2, r0)
            p202ja.T.f(r1, r2)
            return
    }

    @Override // p380s9.c
    public final void c() {
            r2 = this;
            ja.M0 r2 = p202ja.M0.f60526a
            r2.getClass()
            ja.E0 r2 = p202ja.M0.c()
            O2.e$a<java.lang.String> r0 = p202ja.M0.f60529d
            r1 = 0
            r2.h(r0, r1)
            return
    }

    @Override // p380s9.c
    public final boolean d() {
            r0 = this;
            boolean r0 = p202ja.T0.i()
            return r0
    }

    @Override // p380s9.c
    public final java.util.ArrayList e() {
            r3 = this;
            ja.M0 r3 = p202ja.M0.f60526a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            ja.P0 r0 = new ja.P0
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            java.lang.Object r3 = Nj.C1699g.d(r3, r0)
            java.util.List r3 = (java.util.List) r3
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.ArrayList r3 = p042bi.v.O0(r3)
            return r3
    }

    @Override // p380s9.c
    public final long f(java.lang.String r4) {
            r3 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r3 = r3.f65170a
            java.lang.Object r0 = r3.get(r4)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto Lf
            long r3 = r0.longValue()
            return r3
        Lf:
            Xj.c r0 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L35
            Xj.b r0 = Xj.b.f26480b     // Catch: java.lang.Exception -> L35
            m9.b$a r1 = new m9.b$a     // Catch: java.lang.Exception -> L35
            r2 = 0
            r1.<init>(r4, r2)     // Catch: java.lang.Exception -> L35
            java.lang.Object r0 = Nj.C1699g.d(r0, r1)     // Catch: java.lang.Exception -> L35
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Exception -> L35
            long r0 = r0.longValue()     // Catch: java.lang.Exception -> L35
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            java.lang.Object r3 = r3.putIfAbsent(r4, r2)
            java.lang.Long r3 = (java.lang.Long) r3
            if (r3 == 0) goto L34
            long r3 = r3.longValue()
            return r3
        L34:
            return r0
        L35:
            r3 = 0
            return r3
    }

    @Override // p380s9.c
    public final void g(java.lang.String r5) {
            r4 = this;
            ja.T r4 = p202ja.T.f60556a
            r4.getClass()
            java.lang.String r4 = p202ja.T.f60557b
            java.lang.String r0 = "TAG"
            kotlin.jvm.internal.l.f(r4, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.N r1 = new ja.N
            r2 = 0
            java.lang.String r3 = "key_music_user_token"
            r1.<init>(r3, r5, r2)
            com.apple.android.music.utils.H.a(r4, r0, r1)
            return
    }

    @Override // p380s9.c
    public final java.lang.String getMusicUserToken() {
            r3 = this;
            ja.T r3 = p202ja.T.f60556a
            r3.getClass()
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            ja.K r0 = new ja.K
            r1 = 0
            java.lang.String r2 = "key_music_user_token"
            r0.<init>(r2, r1)
            java.lang.Object r3 = Nj.C1699g.d(r3, r0)
            java.lang.String r3 = (java.lang.String) r3
            return r3
    }

    @Override // p380s9.c
    public final void h(java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r5) {
            r4 = this;
            java.lang.String r4 = "recentlySearchedList"
            kotlin.jvm.internal.l.g(r5, r4)
            ja.M0 r4 = p202ja.M0.f60526a
            java.lang.String r4 = p474x9.a2.e(r5)     // Catch: p044bk.i -> L1a
            ja.M0 r0 = p202ja.M0.f60526a     // Catch: p044bk.i -> L1a
            r0.getClass()     // Catch: p044bk.i -> L1a
            ja.E0 r0 = p202ja.M0.c()     // Catch: p044bk.i -> L1a
            O2.e$a<java.lang.String> r1 = p202ja.M0.f60529d     // Catch: p044bk.i -> L1a
            r0.h(r1, r4)     // Catch: p044bk.i -> L1a
            return
        L1a:
            r4 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L26:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L5f
            java.lang.Object r1 = r5.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.String r2 = r1.getId()
            r0.append(r2)
            java.lang.String r2 = "-"
            r0.append(r2)
            java.lang.String r3 = r1.getTitle()
            r0.append(r3)
            r0.append(r2)
            int r3 = r1.getContentType()
            r0.append(r3)
            r0.append(r2)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            r0.append(r1)
            java.lang.String r1 = "\n"
            r0.append(r1)
            goto L26
        L5f:
            java.lang.Exception r5 = new java.lang.Exception
            java.lang.String r0 = r0.toString()
            r5.<init>(r0, r4)
            p080dc.c.c(r5)
            r4.getMessage()
            return
    }

    @Override // p380s9.c
    public final java.lang.String i(java.lang.String r3) {
            r2 = this;
            ja.T r2 = p202ja.T.f60556a
            java.lang.String r2 = "key_api_token_"
            java.lang.String r2 = r2.concat(r3)
            ja.T r3 = p202ja.T.f60556a
            r3.getClass()
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            ja.K r0 = new ja.K
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = Nj.C1699g.d(r3, r0)
            java.lang.String r2 = (java.lang.String) r2
            return r2
    }

    @Override // p380s9.c
    public final void j(long r2, java.lang.String r4) {
            r1 = this;
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r1 = r1.f65170a
            r1.put(r4, r0)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r1 = r1.e()
            O2.e$a r4 = O2.h.c(r4)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r1.h(r4, r2)
            return
    }

    public final java.lang.Object k(java.lang.String[] r9, p150gi.c r10) {
            r8 = this;
            r0 = 1
            boolean r1 = r10 instanceof p260m9.c
            if (r1 == 0) goto L14
            r1 = r10
            m9.c r1 = (p260m9.c) r1
            int r2 = r1.f65177e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L14
            int r2 = r2 - r3
            r1.f65177e = r2
            goto L19
        L14:
            m9.c r1 = new m9.c
            r1.<init>(r8, r10)
        L19:
            java.lang.Object r10 = r1.f65175c
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f65177e
            if (r3 == 0) goto L33
            if (r3 != r0) goto L2b
            java.lang.String[] r9 = r1.f65174b
            m9.b r8 = r1.f65173a
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L86
            goto L59
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            p020ai.r.b(r10)
            int r10 = r9.length
            if (r10 != 0) goto L3c
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L3c:
            com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L86
            com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.a.c()     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L86
            ja.E0 r10 = r10.e()     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L86
            K2.i<O2.e> r10 = r10.f60418a     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L86
            Qj.g r10 = r10.getData()     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L86
            r1.f65173a = r8     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L86
            r1.f65174b = r9     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L86
            r1.f65177e = r0     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L86
            java.lang.Object r10 = com.apple.android.music.library3.Q0.v(r10, r1)     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L86
            if (r10 != r2) goto L59
            return r2
        L59:
            O2.e r10 = (O2.e) r10     // Catch: java.lang.Exception -> L83 java.util.concurrent.CancellationException -> L86
            int r1 = r9.length
            r2 = 0
        L5d:
            if (r2 >= r1) goto L80
            r3 = r9[r2]
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r4 = r8.f65170a
            O2.e$a r5 = O2.h.c(r3)
            java.lang.Object r5 = r10.c(r5)
            java.lang.Long r5 = (java.lang.Long) r5
            if (r5 == 0) goto L74
            long r5 = r5.longValue()
            goto L76
        L74:
            r5 = 0
        L76:
            java.lang.Long r7 = new java.lang.Long
            r7.<init>(r5)
            r4.putIfAbsent(r3, r7)
            int r2 = r2 + r0
            goto L5d
        L80:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L83:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L86:
            r8 = move-exception
            throw r8
    }
}
