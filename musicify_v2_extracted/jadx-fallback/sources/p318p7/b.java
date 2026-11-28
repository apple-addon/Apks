package p318p7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends androidx.paging.e0<com.apple.android.music.mediaapi.models.MediaEntity> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f68119f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p413u3.a f68120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f68121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.repository.MediaApiResponse f68122e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistCachedPagingDataSource$loadRange$1", f = "PlaylistCachedPagingDataSource.kt", l = {47}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f68123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f68124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p318p7.b f68125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> f68126d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.e0.d f68127e;

        /* JADX INFO: renamed from: p7.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistCachedPagingDataSource$loadRange$1$1", f = "PlaylistCachedPagingDataSource.kt", l = {}, m = "invokeSuspend")
        public static final class C0800a extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f68128a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p318p7.b f68129b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ androidx.paging.e0.d f68130c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> f68131d;

            public C0800a(androidx.paging.e0.c r1, androidx.paging.e0.d r2, kotlin.coroutines.Continuation r3, p318p7.b r4) {
                    r0 = this;
                    r0.f68129b = r4
                    r0.f68130c = r2
                    r0.f68131d = r1
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                    r3 = this;
                    p7.b$a$a r0 = new p7.b$a$a
                    androidx.paging.e0$d r1 = r3.f68130c
                    androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r3.f68131d
                    p7.b r3 = r3.f68129b
                    r0.<init>(r2, r1, r5, r3)
                    java.lang.Boolean r4 = (java.lang.Boolean) r4
                    boolean r3 = r4.booleanValue()
                    r0.f68128a = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    r1.booleanValue()
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    p7.b$a$a r0 = (p7.b.a.C0800a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r4)
                    boolean r4 = r3.f68128a
                    p7.b r0 = r3.f68129b
                    u3.a r1 = r0.f68120c
                    Nj.H.g(r1)
                    bi.x r1 = p042bi.x.f36258a
                    if (r4 == 0) goto L54
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = r0.f68122e
                    com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()
                    r0 = 0
                    if (r4 == 0) goto L23
                    r2 = 0
                    java.lang.Object r4 = p042bi.n.W(r2, r4)
                    com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
                    goto L24
                L23:
                    r4 = r0
                L24:
                    boolean r2 = r4 instanceof com.apple.android.music.mediaapi.models.Playlist
                    if (r2 == 0) goto L2b
                    com.apple.android.music.mediaapi.models.Playlist r4 = (com.apple.android.music.mediaapi.models.Playlist) r4
                    goto L2c
                L2b:
                    r4 = r0
                L2c:
                    if (r4 == 0) goto L42
                    java.util.Map r4 = r4.getRelationships()
                    if (r4 == 0) goto L42
                    java.lang.String r2 = "tracks"
                    java.lang.Object r4 = r4.get(r2)
                    com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
                    if (r4 == 0) goto L42
                    com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r4.getEntities()
                L42:
                    if (r0 == 0) goto L54
                    int r4 = r0.length
                    androidx.paging.e0$d r2 = r3.f68130c
                    int r2 = r2.f32719a
                    if (r4 <= r2) goto L54
                    int r4 = r0.length
                    ui.f r4 = p425ui.j.n(r2, r4)
                    java.util.List r1 = p042bi.n.g0(r0, r4)
                L54:
                    androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r3.f68131d
                    r3.a(r1)
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public a(androidx.paging.e0.c r1, androidx.paging.e0.d r2, kotlin.coroutines.Continuation r3, p318p7.b r4) {
                r0 = this;
                r0.f68125c = r4
                r0.f68126d = r1
                r0.f68127e = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                p7.b$a r0 = new p7.b$a
                androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r3.f68126d
                androidx.paging.e0$d r2 = r3.f68127e
                p7.b r3 = r3.f68125c
                r0.<init>(r1, r2, r5, r3)
                r0.f68124b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                p7.b$a r0 = (p7.b.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f68123a
                androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r8.f68126d
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r9)     // Catch: java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L3b
                goto L38
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L17:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f68124b
                Nj.G r9 = (Nj.G) r9
                p7.b r1 = r8.f68125c     // Catch: java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L3b
                com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = r1.f68122e     // Catch: java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L3b
                p7.b$a$a r5 = new p7.b$a$a     // Catch: java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L3b
                androidx.paging.e0$d r6 = r8.f68127e     // Catch: java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L3b
                r7 = 0
                r5.<init>(r2, r6, r7, r1)     // Catch: java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L3b
                r8.f68123a = r3     // Catch: java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L3b
                java.lang.Object r8 = r4.loadNextPageAsync(r9, r5, r8)     // Catch: java.lang.Exception -> L33 java.util.concurrent.CancellationException -> L3b
                if (r8 != r0) goto L38
                return r0
            L33:
                bi.x r8 = p042bi.x.f36258a
                r2.a(r8)
            L38:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L3b:
                r8 = move-exception
                throw r8
        }
    }

    public b(p413u3.a r2, java.util.ArrayList r3, com.apple.android.music.mediaapi.repository.MediaApiResponse r4) {
            r1 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f68120c = r2
            r1.f68121d = r3
            r1.f68122e = r4
            return
    }

    @Override // androidx.paging.e0
    public final void g(androidx.paging.e0.b r1, androidx.paging.e0.a<com.apple.android.music.mediaapi.models.MediaEntity> r2) {
            r0 = this;
            u3.a r1 = r0.f68120c
            Nj.H.g(r1)
            r1 = 0
            java.util.ArrayList r0 = r0.f68121d
            if (r0 == 0) goto Le
            r2.b(r1, r0)
            return
        Le:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.a(r1, r0)
            return
    }

    @Override // androidx.paging.e0
    public final void h(androidx.paging.e0.d r5, androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> r6) {
            r4 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r4.f68122e
            boolean r0 = r0.hasAdditionalPages()
            if (r0 == 0) goto L20
            u3.a r0 = r4.f68120c
            boolean r1 = Nj.H.g(r0)
            if (r1 != 0) goto L11
            goto L20
        L11:
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            p7.b$a r2 = new p7.b$a
            r3 = 0
            r2.<init>(r6, r5, r3, r4)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
        L20:
            bi.x r4 = p042bi.x.f36258a
            r6.a(r4)
            return
    }
}
