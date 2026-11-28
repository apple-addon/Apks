package p318p7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends androidx.paging.e0<com.apple.android.music.mediaapi.models.MediaEntity> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f68136g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p413u3.a f68137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.repository.MediaApiResponse f68138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> f68139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.mediaapi.repository.MediaApiResponse f68140f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistPositionalPagingDataSource$loadRange$1", f = "PlaylistPositionalPagingDataSource.kt", l = {79}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f68141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f68142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p318p7.d f68143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> f68144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.e0.d f68145e;

        /* JADX INFO: renamed from: p7.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.datasource.PlaylistPositionalPagingDataSource$loadRange$1$1", f = "PlaylistPositionalPagingDataSource.kt", l = {}, m = "invokeSuspend")
        public static final class C0801a extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f68146a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p318p7.d f68147b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ androidx.paging.e0.d f68148c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> f68149d;

            public C0801a(androidx.paging.e0.c r1, androidx.paging.e0.d r2, kotlin.coroutines.Continuation r3, p318p7.d r4) {
                    r0 = this;
                    r0.f68147b = r4
                    r0.f68148c = r2
                    r0.f68149d = r1
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                    r3 = this;
                    p7.d$a$a r0 = new p7.d$a$a
                    androidx.paging.e0$d r1 = r3.f68148c
                    androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r3.f68149d
                    p7.d r3 = r3.f68147b
                    r0.<init>(r2, r1, r5, r3)
                    java.lang.Boolean r4 = (java.lang.Boolean) r4
                    boolean r3 = r4.booleanValue()
                    r0.f68146a = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    r1.booleanValue()
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    p7.d$a$a r0 = (p7.d.a.C0801a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r8)
                    boolean r8 = r7.f68146a
                    p7.d r0 = r7.f68147b
                    u3.a r1 = r0.f68137c
                    Nj.H.g(r1)
                    bi.x r1 = p042bi.x.f36258a
                    if (r8 == 0) goto L77
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = r0.f68140f
                    r2 = 0
                    java.lang.String r3 = "playlistResponse"
                    if (r8 == 0) goto L73
                    com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getData()
                    if (r8 == 0) goto L27
                    r4 = 0
                    java.lang.Object r8 = p042bi.n.W(r4, r8)
                    com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
                    goto L28
                L27:
                    r8 = r2
                L28:
                    boolean r4 = r8 instanceof com.apple.android.music.mediaapi.models.Playlist
                    if (r4 == 0) goto L2f
                    com.apple.android.music.mediaapi.models.Playlist r8 = (com.apple.android.music.mediaapi.models.Playlist) r8
                    goto L30
                L2f:
                    r8 = r2
                L30:
                    if (r8 == 0) goto L41
                    java.util.Map r8 = r8.getRelationships()
                    if (r8 == 0) goto L41
                    java.lang.String r4 = "tracks"
                    java.lang.Object r8 = r8.get(r4)
                    com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
                    goto L42
                L41:
                    r8 = r2
                L42:
                    if (r8 == 0) goto L49
                    com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r8.getEntities()
                    goto L4a
                L49:
                    r4 = r2
                L4a:
                    if (r8 == 0) goto L77
                    if (r4 == 0) goto L77
                    int r5 = r4.length
                    androidx.paging.e0$d r6 = r7.f68148c
                    int r6 = r6.f32719a
                    if (r5 <= r6) goto L77
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r0.f68140f
                    if (r1 == 0) goto L6f
                    androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r0 = r0.f68139e
                    r0.postValue(r1)
                    java.util.LinkedHashMap r0 = C9.G.h(r4, r2)
                    r8.setIdsToIndex(r0)
                    int r8 = r4.length
                    ui.f r8 = p425ui.j.n(r6, r8)
                    java.util.List r1 = p042bi.n.g0(r4, r8)
                    goto L77
                L6f:
                    kotlin.jvm.internal.l.m(r3)
                    throw r2
                L73:
                    kotlin.jvm.internal.l.m(r3)
                    throw r2
                L77:
                    androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r7 = r7.f68149d
                    r7.a(r1)
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public a(androidx.paging.e0.c r1, androidx.paging.e0.d r2, kotlin.coroutines.Continuation r3, p318p7.d r4) {
                r0 = this;
                r0.f68143c = r4
                r0.f68144d = r1
                r0.f68145e = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                p7.d$a r0 = new p7.d$a
                androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r3.f68144d
                androidx.paging.e0$d r2 = r3.f68145e
                p7.d r3 = r3.f68143c
                r0.<init>(r1, r2, r5, r3)
                r0.f68142b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                p7.d$a r0 = (p7.d.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f68141a
                androidx.paging.e0$c<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r8.f68144d
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r9)     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L43
                goto L40
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L17:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f68142b
                Nj.G r9 = (Nj.G) r9
                p7.d r1 = r8.f68143c     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L43
                com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = r1.f68140f     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L43
                r5 = 0
                if (r4 == 0) goto L35
                p7.d$a$a r6 = new p7.d$a$a     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L43
                androidx.paging.e0$d r7 = r8.f68145e     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L43
                r6.<init>(r2, r7, r5, r1)     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L43
                r8.f68141a = r3     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L43
                java.lang.Object r8 = r4.loadNextPageAsync(r9, r6, r8)     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L43
                if (r8 != r0) goto L40
                return r0
            L35:
                java.lang.String r8 = "playlistResponse"
                kotlin.jvm.internal.l.m(r8)     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L43
                throw r5     // Catch: java.lang.Exception -> L3b java.util.concurrent.CancellationException -> L43
            L3b:
                bi.x r8 = p042bi.x.f36258a
                r2.a(r8)
            L40:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L43:
                r8 = move-exception
                throw r8
        }
    }

    public d(p413u3.a r2, com.apple.android.music.mediaapi.repository.MediaApiResponse r3, androidx.lifecycle.MutableLiveData r4) {
            r1 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playlistLoadLiveData"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f68137c = r2
            r1.f68138d = r3
            r1.f68139e = r4
            return
    }

    @Override // androidx.paging.e0
    public final void g(androidx.paging.e0.b r5, androidx.paging.e0.a<com.apple.android.music.mediaapi.models.MediaEntity> r6) {
            r4 = this;
            r5 = 0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r4.f68138d
            if (r0 == 0) goto L12
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r0.getData()
            if (r1 == 0) goto L12
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            goto L13
        L12:
            r1 = r5
        L13:
            if (r1 == 0) goto L18
            r1.getTitle()
        L18:
            if (r1 == 0) goto L1d
            r1.getId()
        L1d:
            java.util.Objects.toString(r1)
            if (r0 == 0) goto L90
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r0.getData()
            if (r1 == 0) goto L90
            r0.getFromCache()
            u3.a r2 = r4.f68137c
            Nj.H.g(r2)
            int r1 = r1.length
            r2 = 0
            if (r1 != 0) goto L36
            r1 = 1
            goto L37
        L36:
            r1 = r2
        L37:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r3 = r4.f68139e
            if (r1 != 0) goto L8d
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r0.getData()
            if (r1 == 0) goto L90
            int r1 = r1.length
            if (r1 != 0) goto L45
            goto L90
        L45:
            r4.f68140f = r0
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r0.getData()
            if (r4 == 0) goto L54
            java.lang.Object r4 = p042bi.n.W(r2, r4)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            goto L55
        L54:
            r4 = r5
        L55:
            boolean r1 = r4 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r1 == 0) goto L5c
            com.apple.android.music.mediaapi.models.Playlist r4 = (com.apple.android.music.mediaapi.models.Playlist) r4
            goto L5d
        L5c:
            r4 = r5
        L5d:
            r3.postValue(r0)
            if (r4 == 0) goto L77
            java.util.Map r4 = r4.getRelationships()
            if (r4 == 0) goto L77
            java.lang.String r0 = "tracks"
            java.lang.Object r4 = r4.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L77
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            goto L78
        L77:
            r4 = r5
        L78:
            if (r4 == 0) goto L7e
            java.util.ArrayList r5 = p042bi.n.p0(r4)
        L7e:
            if (r5 == 0) goto L84
            r6.b(r2, r5)
            return
        L84:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r6.a(r2, r4)
            return
        L8d:
            r3.postValue(r0)
        L90:
            return
    }

    @Override // androidx.paging.e0
    public final void h(androidx.paging.e0.d r4, androidx.paging.e0.c<com.apple.android.music.mediaapi.models.MediaEntity> r5) {
            r3 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r3.f68140f
            if (r0 == 0) goto L1c
            boolean r0 = r0.hasAdditionalPages()
            if (r0 != 0) goto Lb
            goto L1c
        Lb:
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            p7.d$a r1 = new p7.d$a
            r2 = 0
            r1.<init>(r5, r4, r2, r3)
            r4 = 2
            u3.a r3 = r3.f68137c
            Nj.C1699g.c(r3, r0, r2, r1, r4)
            return
        L1c:
            bi.x r3 = p042bi.x.f36258a
            r5.a(r3)
            return
    }
}
