package p297o7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class B implements p297o7.A {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f66868k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.BaseViewModel f66869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.C f66870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J9.a f66872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p032b8.c f66873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.view.View f66874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.view.View f66875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.view.View f66876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData f66877i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p297o7.D f66878j;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$addCoverRecipeToSession$1", f = "CollectionAdapterCallbacksImpl.kt", l = {241}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f66879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p297o7.B f66880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CoverArtworkRecipe f66881c;

        public a(p297o7.B r1, com.apple.android.music.model.CoverArtworkRecipe r2, kotlin.coroutines.Continuation<? super o7.B.a> r3) {
                r0 = this;
                r0.f66880b = r1
                r0.f66881c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                o7.B$a r2 = new o7.B$a
                o7.B r0 = r1.f66880b
                com.apple.android.music.model.CoverArtworkRecipe r1 = r1.f66881c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                o7.B$a r0 = (o7.B.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f66879a
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Le
                p020ai.r.b(r10)
                goto Lcc
            Le:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L16:
                p020ai.r.b(r10)
                com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()
                if (r10 == 0) goto Lcc
                r7 = r10
                com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
                boolean r10 = r7.isReady()
                if (r10 != r2) goto Lcc
                com.apple.android.medialibrary.library.MediaLibrary$e r10 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r1 = M6.d.b.ID_TYPE_PID
                o7.B r3 = r9.f66880b
                com.apple.android.music.common.BaseViewModel r3 = r3.f66869a
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getData()
                if (r3 == 0) goto L41
                java.lang.Long r3 = r3.getPersistentId()
                if (r3 == 0) goto L41
                long r3 = r3.longValue()
                goto L43
            L41:
                r3 = 0
            L43:
                M6.d r5 = new M6.d
                r5.<init>(r10, r1, r3)
                com.apple.android.music.model.CoverArtworkRecipe r10 = r9.f66881c
                java.lang.String r8 = r10.pack()
                boolean r10 = r7.isReady()
                if (r10 == 0) goto Laa
                int r10 = I6.C1311g.f7298i
                com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r6 = r7.f37778g
                java.lang.String r10 = "library"
                kotlin.jvm.internal.l.g(r6, r10)
                java.lang.String r10 = "artworkRecipe"
                kotlin.jvm.internal.l.g(r8, r10)
                java.lang.String r10 = "operationManager"
                E6.a r1 = r7.f37775d
                kotlin.jvm.internal.l.g(r1, r10)
                java.lang.String r10 = "idGenerator"
                E5.b r3 = r7.f37776e
                kotlin.jvm.internal.l.g(r3, r10)
                r10 = r3
                I6.g r3 = new I6.g
                java.lang.Object r10 = r10.f3194a
                java.util.concurrent.atomic.AtomicInteger r10 = (java.util.concurrent.atomic.AtomicInteger) r10
                int r4 = r10.getAndIncrement()
                r3.<init>(r4, r5, r6, r7, r8)
                java.util.concurrent.ExecutorService r10 = I6.V.f7270e
                Oh.o r4 = Wh.a.f25060a
                Oh.d r4 = new Oh.d
                r4.<init>(r10)
                Mh.o r10 = r3.l(r4)
                G6.i r4 = new G6.i
                r4.<init>(r3, r1)
                Mh.f r5 = new Mh.f
                r5.<init>(r10, r4)
                G6.h r10 = new G6.h
                r10.<init>(r3, r1)
                Mh.d r4 = new Mh.d
                r4.<init>(r5, r10)
                G6.j r10 = new G6.j
                r10.<init>(r3, r1)
                Mh.g r1 = new Mh.g
                r1.<init>(r4, r10)
                goto Lc3
            Laa:
                A6.b r10 = new A6.b
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "addItemToPlaylist error, state = "
                r1.<init>(r3)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r7.f37779h
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r10.<init>(r1)
                Mh.h r1 = p522zh.m.e(r10)
            Lc3:
                r9.f66879a = r2
                java.lang.Object r9 = com.apple.android.music.utils.P0.a(r1, r9)
                if (r9 != r0) goto Lcc
                return r0
            Lcc:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$addImageCoverToSession$1", f = "CollectionAdapterCallbacksImpl.kt", l = {251}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f66882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p297o7.B f66883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f66884c;

        public b(p297o7.B r1, java.lang.String r2, kotlin.coroutines.Continuation<? super o7.B.b> r3) {
                r0 = this;
                r0.f66883b = r1
                r0.f66884c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                o7.B$b r2 = new o7.B$b
                o7.B r0 = r1.f66883b
                java.lang.String r1 = r1.f66884c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                o7.B$b r0 = (o7.B.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f66882a
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Le
                p020ai.r.b(r10)
                goto Lc3
            Le:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L16:
                p020ai.r.b(r10)
                com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()
                if (r10 == 0) goto Lc3
                r7 = r10
                com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
                boolean r10 = r7.isReady()
                if (r10 != r2) goto Lc3
                com.apple.android.medialibrary.library.MediaLibrary$e r10 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r1 = M6.d.b.ID_TYPE_PID
                o7.B r3 = r9.f66883b
                com.apple.android.music.common.BaseViewModel r3 = r3.f66869a
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getData()
                if (r3 == 0) goto L41
                java.lang.Long r3 = r3.getPersistentId()
                if (r3 == 0) goto L41
                long r3 = r3.longValue()
                goto L43
            L41:
                r3 = 0
            L43:
                M6.d r5 = new M6.d
                r5.<init>(r10, r1, r3)
                java.lang.String r8 = r9.f66884c
                boolean r10 = r7.isReady()
                if (r10 == 0) goto La1
                int r10 = I6.C1305a.f7273i
                com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r6 = r7.f37778g
                java.lang.String r10 = "library"
                kotlin.jvm.internal.l.g(r6, r10)
                java.lang.String r10 = "operationManager"
                E6.a r1 = r7.f37775d
                kotlin.jvm.internal.l.g(r1, r10)
                java.lang.String r10 = "idGenerator"
                E5.b r3 = r7.f37776e
                kotlin.jvm.internal.l.g(r3, r10)
                r10 = r3
                I6.a r3 = new I6.a
                java.lang.Object r10 = r10.f3194a
                java.util.concurrent.atomic.AtomicInteger r10 = (java.util.concurrent.atomic.AtomicInteger) r10
                int r4 = r10.getAndIncrement()
                r3.<init>(r4, r5, r6, r7, r8)
                java.util.concurrent.ExecutorService r10 = I6.V.f7270e
                Oh.o r4 = Wh.a.f25060a
                Oh.d r4 = new Oh.d
                r4.<init>(r10)
                Mh.o r10 = r3.l(r4)
                G6.i r4 = new G6.i
                r4.<init>(r3, r1)
                Mh.f r5 = new Mh.f
                r5.<init>(r10, r4)
                G6.h r10 = new G6.h
                r10.<init>(r3, r1)
                Mh.d r4 = new Mh.d
                r4.<init>(r5, r10)
                G6.j r10 = new G6.j
                r10.<init>(r3, r1)
                Mh.g r1 = new Mh.g
                r1.<init>(r4, r10)
                goto Lba
            La1:
                A6.b r10 = new A6.b
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "addArtworkURLToPlaylist error, state = "
                r1.<init>(r3)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = r7.f37779h
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r10.<init>(r1)
                Mh.h r1 = p522zh.m.e(r10)
            Lba:
                r9.f66882a = r2
                java.lang.Object r9 = com.apple.android.music.utils.P0.a(r1, r9)
                if (r9 != r0) goto Lc3
                return r0
            Lc3:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public B(com.apple.android.music.collection.mediaapi.viewmodel.g r2, androidx.lifecycle.C r3, boolean r4, J9.a r5, p032b8.c r6) {
            r1 = this;
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            com.apple.android.music.common.BaseViewModel r2 = (com.apple.android.music.common.BaseViewModel) r2
            r1.f66869a = r2
            r1.f66870b = r3
            r1.f66871c = r4
            r1.f66872d = r5
            r1.f66873e = r6
            Nj.D$a r2 = Nj.D.a.f13561a
            o7.D r3 = new o7.D
            r3.<init>(r2)
            r1.f66878j = r3
            return
    }

    public static void q(com.apple.android.music.mediaapi.models.MediaEntity r6, int r7) {
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r6.getLibraryAttributes()
            if (r0 == 0) goto Lb
            boolean r0 = r0.getInMyLibrary()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            r1 = 1
            r2 = 4
            r3 = 2
            if (r7 == r1) goto L1a
            if (r7 == r3) goto L1a
            r1 = 3
            if (r7 == r1) goto L1a
            if (r7 == r2) goto L1a
            r7 = 0
            goto L32
        L1a:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            if (r7 != 0) goto L32
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r7 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r1 = r6.getPersistentId()
            if (r1 == 0) goto L2d
            long r4 = r1.longValue()
            goto L2f
        L2d:
            r4 = 0
        L2f:
            r7.<init>(r4)
        L32:
            if (r0 == 0) goto L3a
            if (r7 == 0) goto L3f
            r7.setActionButtonState(r3)
            goto L3f
        L3a:
            if (r7 == 0) goto L3f
            r7.setActionButtonState(r2)
        L3f:
            r6.setLibraryAttributes(r7)
            return
    }

    @Override // p297o7.A
    public final void a(com.apple.android.music.mediaapi.models.MediaEntity r5, com.apple.android.music.mediaapi.models.MediaEntity r6, int r7) {
            r4 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "containerMediaEntity"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = r5.getId()
            if (r0 == 0) goto L3d
            com.apple.android.music.common.BaseViewModel r1 = r4.f66869a
            java.util.Set r2 = r1.getSelectedItemIds()
            if (r2 == 0) goto L3d
            boolean r2 = r2.contains(r0)
            r3 = 1
            if (r2 != r3) goto L3d
            J9.a r4 = r4.f66872d
            if (r4 == 0) goto L26
            r4.n(r5, r6)
        L26:
            java.util.Set r4 = r1.getSelectedItemIds()
            if (r4 == 0) goto L2f
            r4.remove(r0)
        L2f:
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.Album
            if (r4 == 0) goto L37
            r1.refreshState()
            return
        L37:
            r1.updateItemAtPosition(r5, r7)
            r1.refreshData()
        L3d:
            return
    }

    @Override // p297o7.A
    public final void b() {
            r1 = this;
            com.apple.android.music.common.BaseViewModel r1 = r1.f66869a
            r0 = 0
            r1.setLaunchMode(r0)
            r1.reloadData(r0)
            r1.setShowOfflineContentOnly(r0)
            r1.invalidateOptionsMenu()
            r1.setOfflineBannerVisible(r0)
            return
    }

    @Override // p297o7.A
    public final void c(com.apple.android.music.mediaapi.models.MediaEntity r10) {
            r9 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r10, r0)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r10.getLibraryAttributes()
            r1 = 0
            if (r0 == 0) goto L11
            boolean r0 = r0.getInMyLibrary()
            goto L12
        L11:
            r0 = r1
        L12:
            int r2 = r10.getContentType()
            q(r10, r2)
            if (r0 == 0) goto L25
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r10.getLibraryAttributes()
            if (r2 == 0) goto L25
            r3 = 2
            r2.setActionButtonState(r3)
        L25:
            r10.getTitle()
            r10.getId()
            r10.getContentType()
            int r2 = r10.getContentType()
            r3 = 3
            r4 = 0
            if (r2 != r3) goto L72
            java.util.Map r2 = r10.getRelationships()
            if (r2 == 0) goto L41
            java.util.Set r2 = r2.entrySet()
            goto L42
        L41:
            r2 = r4
        L42:
            if (r2 == 0) goto L72
            java.util.Map r2 = r10.getRelationships()
            if (r2 == 0) goto L59
            java.lang.String r5 = "tracks"
            java.lang.Object r2 = r2.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L59
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            goto L5a
        L59:
            r2 = r4
        L5a:
            if (r2 == 0) goto L72
            int r5 = r2.length
            r6 = r1
        L5e:
            if (r6 >= r5) goto L72
            r7 = r2[r6]
            boolean r8 = r7.isAvailable()
            if (r8 == 0) goto L6f
            int r8 = r7.getContentType()
            q(r7, r8)
        L6f:
            int r6 = r6 + 1
            goto L5e
        L72:
            int r2 = r10.getContentType()
            if (r2 != r3) goto Lac
            if (r0 != 0) goto Lac
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r10.getLibraryAttributes()
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r2 == 0) goto L85
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
            goto L86
        L85:
            r0 = r4
        L86:
            if (r0 == 0) goto L8c
            int r1 = r0.getLibraryItemCount()
        L8c:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r10.getLibraryAttributes()
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r2 == 0) goto L97
            r4 = r0
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
        L97:
            if (r4 == 0) goto Lac
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r10.getAttributes()
            if (r10 == 0) goto La9
            java.lang.Integer r10 = r10.getTrackCount()
            if (r10 == 0) goto La9
            int r1 = r10.intValue()
        La9:
            r4.setLibraryItemCount(r1)
        Lac:
            com.apple.android.music.common.BaseViewModel r9 = r9.f66869a
            r9.refreshData()
            return
    }

    @Override // p297o7.A
    public final java.lang.Boolean d(com.apple.android.music.mediaapi.models.Album r2) {
            r1 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.f66871c
            if (r0 == 0) goto L18
            J9.a r1 = r1.f66872d
            if (r1 == 0) goto L16
            boolean r1 = r1.D(r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L16:
            r1 = 0
            return r1
        L18:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            return r1
    }

    @Override // p297o7.A
    public void e(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // p297o7.A
    public final void f(com.apple.android.music.mediaapi.models.MediaEntity r4, int r5) {
            r3 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.common.BaseViewModel r0 = r3.f66869a
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.getPreviewPlaybackItem()
            if (r1 == 0) goto L2f
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.getPreviewPlaybackItem()
            java.lang.String r2 = r4.getId()
            if (r1 == 0) goto L1c
            java.lang.String r1 = r1.getId()
            goto L1d
        L1c:
            r1 = 0
        L1d:
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L2f
            b8.c r3 = r3.f66873e
            if (r3 == 0) goto L2f
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r1 = r3.f35390b
            r1.pause()
            r3.c()
        L2f:
            r0.addItemToEntities(r4, r5)
            return
    }

    @Override // p297o7.A
    public final void g(com.apple.android.music.mediaapi.repository.MediaApiResponse r4, com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r3 = this;
            java.lang.String r0 = "containerMediaEntity"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "pageResponse"
            kotlin.jvm.internal.l.g(r4, r0)
            J9.a r0 = r3.f66872d
            if (r0 == 0) goto L11
            r0.A(r4)
        L11:
            java.util.Map r4 = r5.getRelationships()
            r0 = 0
            if (r4 == 0) goto L21
            java.lang.String r1 = "tracks"
            java.lang.Object r4 = r4.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            goto L22
        L21:
            r4 = r0
        L22:
            if (r4 == 0) goto L28
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r4.getEntities()
        L28:
            com.apple.android.music.collection.mediaapi.fragment.m0 r1 = new com.apple.android.music.collection.mediaapi.fragment.m0
            r2 = 8
            r1.<init>(r3, r2)
            java.util.LinkedHashMap r0 = C9.G.h(r0, r1)
            java.util.Set r0 = r0.keySet()
            com.apple.android.music.common.BaseViewModel r3 = r3.f66869a
            if (r4 == 0) goto L4d
            java.util.Map r4 = r4.getIdsToIndex()
            if (r4 == 0) goto L4d
            int r4 = r4.size()
            int r1 = r0.size()
            int r4 = r4 - r1
            r3.setFilteredOutItemCount(r4)
        L4d:
            java.util.Set r4 = r3.getSelectedItemIds()
            if (r4 == 0) goto L58
            java.util.Collection r0 = (java.util.Collection) r0
            r4.addAll(r0)
        L58:
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.Album
            if (r4 == 0) goto L60
            r3.refreshData()
            return
        L60:
            r4 = 0
            r3.reloadData(r4)
            return
    }

    @Override // p297o7.A
    public final android.view.View getRoot() {
            r0 = this;
            android.view.View r0 = r0.f66876h
            return r0
    }

    @Override // p297o7.A
    public final int getSearchItemPos(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            com.apple.android.music.common.BaseViewModel r0 = r0.f66869a
            int r0 = r0.getSearchItemPos(r1)
            return r0
    }

    @Override // p297o7.A
    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getSearchResultItems() {
            r0 = this;
            com.apple.android.music.common.BaseViewModel r0 = r0.f66869a
            java.util.List r0 = r0.getSearchResultItems()
            return r0
    }

    @Override // p297o7.A
    public final androidx.lifecycle.C getViewLifecycleOwner() {
            r0 = this;
            androidx.lifecycle.C r0 = r0.f66870b
            return r0
    }

    @Override // p297o7.A
    public final android.view.View h() {
            r0 = this;
            android.view.View r0 = r0.f66874f
            return r0
    }

    @Override // p297o7.A
    public final android.view.View i() {
            r0 = this;
            android.view.View r0 = r0.f66875g
            return r0
    }

    @Override // p297o7.A
    public final java.lang.Boolean isItemInSession(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            java.lang.String r0 = r5.getId()
            if (r0 == 0) goto L3a
            boolean r1 = r4.f66871c
            if (r1 == 0) goto L3a
            com.apple.android.music.common.BaseViewModel r1 = r4.f66869a
            java.util.Set r2 = r1.getSelectedItemIds()
            if (r2 == 0) goto L1c
            boolean r2 = r2.contains(r0)
            r3 = 1
            if (r2 != r3) goto L1c
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L1c:
            J9.a r4 = r4.f66872d
            if (r4 == 0) goto L3a
            boolean r4 = r4.f(r5)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r5 = kotlin.jvm.internal.l.c(r4, r5)
            if (r5 == 0) goto L39
            java.util.Set r5 = r1.getSelectedItemIds()
            if (r5 == 0) goto L39
            r5.add(r0)
        L39:
            return r4
        L3a:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
    }

    @Override // p297o7.A
    public final boolean isShowOfflineContentOnly() {
            r0 = this;
            com.apple.android.music.common.BaseViewModel r0 = r0.f66869a
            boolean r0 = r0.isShowOfflineContentOnly()
            return r0
    }

    @Override // p297o7.A
    public final com.apple.android.music.collection.mediaapi.viewmodel.g j() {
            r0 = this;
            com.apple.android.music.common.BaseViewModel r0 = r0.f66869a
            return r0
    }

    @Override // p297o7.A
    public final void k(com.apple.android.music.mediaapi.models.MediaEntity r11) {
            r10 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r11, r0)
            com.apple.android.music.common.BaseViewModel r0 = r10.f66869a
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.getPreviewPlaybackItem()
            boolean r2 = r10.f66871c
            if (r2 != 0) goto L2d
            if (r1 == 0) goto L1f
            java.lang.String r3 = r1.getId()
            java.lang.String r4 = r11.getId()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L2d
        L1f:
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData r3 = r10.f66877i
            if (r3 == 0) goto L2d
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r4 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED
            java.lang.String r4 = r4.getTitle()
            r5 = 1
            r3.addSuggestionPreviewed(r11, r5, r4)
        L2d:
            r3 = 2
            androidx.lifecycle.C r4 = r10.f66870b
            r5 = 0
            if (r1 != 0) goto L63
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            if (r1 == 0) goto L3e
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r1.setPreviewPlaying(r6)
        L3e:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            if (r1 == 0) goto L4e
            r6 = 1036831949(0x3dcccccd, float:0.1)
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            r1.setPreviewProgress(r6)
        L4e:
            r0.updatePreviewPlaybackItem(r11)
            androidx.lifecycle.x r1 = E.a.g(r4)
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            o7.C r6 = new o7.C
            r6.<init>(r11, r10, r5)
            Nj.C1699g.c(r1, r4, r5, r6, r3)
            goto Le7
        L63:
            java.lang.String r6 = r1.getId()
            java.lang.String r7 = r11.getId()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            b8.c r7 = r10.f66873e
            r8 = 0
            if (r6 == 0) goto L9a
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r1.getAttributes()
            if (r10 == 0) goto L7f
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r10.setPreviewPlaying(r3)
        L7f:
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r1.getAttributes()
            if (r10 == 0) goto L8c
            java.lang.Float r1 = java.lang.Float.valueOf(r8)
            r10.setPreviewProgress(r1)
        L8c:
            r0.updatePreviewPlaybackItem(r5)
            if (r7 == 0) goto Le7
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r10 = r7.f35390b
            r10.stop()
            r7.c()
            goto Le7
        L9a:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r1.getAttributes()
            if (r6 == 0) goto La5
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r6.setPreviewPlaying(r9)
        La5:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r1.getAttributes()
            if (r6 == 0) goto Lb2
            java.lang.Float r9 = java.lang.Float.valueOf(r8)
            r6.setPreviewProgress(r9)
        Lb2:
            r0.updateItemInViewModel(r1)
            if (r7 == 0) goto Lbc
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r1 = r7.f35390b
            r1.stop()
        Lbc:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            if (r1 == 0) goto Lc7
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r1.setPreviewPlaying(r6)
        Lc7:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r11.getAttributes()
            if (r1 == 0) goto Ld4
            java.lang.Float r6 = java.lang.Float.valueOf(r8)
            r1.setPreviewProgress(r6)
        Ld4:
            r0.updatePreviewPlaybackItem(r11)
            androidx.lifecycle.x r1 = E.a.g(r4)
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            o7.C r6 = new o7.C
            r6.<init>(r11, r10, r5)
            Nj.C1699g.c(r1, r4, r5, r6, r3)
        Le7:
            if (r2 == 0) goto Lf3
            boolean r10 = r0.updateItemInViewModel(r11)
            if (r10 == 0) goto Lf2
            r0.refreshData()
        Lf2:
            return
        Lf3:
            r0.updateCollectionPageExtraSection()
            return
    }

    @Override // p297o7.A
    public final void l(com.apple.android.music.model.CoverArtworkRecipe r4) {
            r3 = this;
            androidx.lifecycle.C r0 = r3.f66870b
            androidx.lifecycle.x r0 = E.a.g(r0)
            o7.B$a r1 = new o7.B$a
            r2 = 0
            r1.<init>(r3, r4, r2)
            r4 = 2
            o7.D r3 = r3.f66878j
            Nj.C1699g.c(r0, r3, r2, r1, r4)
            return
    }

    @Override // p297o7.A
    public void m() {
            r0 = this;
            return
    }

    @Override // p297o7.A
    public final void n(com.apple.android.music.mediaapi.repository.MediaApiResponse r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r2 = this;
            java.lang.String r0 = "containerMediaEntity"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "pageResponse"
            kotlin.jvm.internal.l.g(r3, r0)
            J9.a r0 = r2.f66872d
            if (r0 == 0) goto L11
            r0.g(r3)
        L11:
            java.util.Map r3 = r4.getRelationships()
            r0 = 0
            if (r3 == 0) goto L21
            java.lang.String r1 = "tracks"
            java.lang.Object r3 = r3.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            goto L22
        L21:
            r3 = r0
        L22:
            if (r3 == 0) goto L2e
            java.util.Map r3 = r3.getIdsToIndex()
            if (r3 == 0) goto L2e
            java.util.Set r0 = r3.keySet()
        L2e:
            com.apple.android.music.common.BaseViewModel r2 = r2.f66869a
            if (r0 == 0) goto L3d
            java.util.Set r3 = r2.getSelectedItemIds()
            if (r3 == 0) goto L3d
            java.util.Collection r0 = (java.util.Collection) r0
            r3.removeAll(r0)
        L3d:
            boolean r3 = r4 instanceof com.apple.android.music.mediaapi.models.Album
            if (r3 == 0) goto L45
            r2.refreshData()
            return
        L45:
            r3 = 0
            r2.reloadData(r3)
            return
    }

    @Override // p297o7.A
    public final void o(com.apple.android.music.mediaapi.models.MediaEntity r4, com.apple.android.music.mediaapi.models.MediaEntity r5, int r6) {
            r3 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "containerMediaEntity"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = r4.getId()
            if (r0 == 0) goto L3e
            com.apple.android.music.common.BaseViewModel r1 = r3.f66869a
            java.util.Set r2 = r1.getSelectedItemIds()
            if (r2 == 0) goto L3e
            boolean r2 = r2.contains(r0)
            if (r2 != 0) goto L3e
            java.util.Set r2 = r1.getSelectedItemIds()
            if (r2 == 0) goto L27
            r2.add(r0)
        L27:
            J9.a r3 = r3.f66872d
            if (r3 == 0) goto L30
            r0 = 8
            J9.a.e(r3, r4, r5, r6, r0)
        L30:
            boolean r3 = r4 instanceof com.apple.android.music.mediaapi.models.Album
            if (r3 == 0) goto L38
            r1.refreshState()
            return
        L38:
            r1.updateItemAtPosition(r4, r6)
            r1.refreshData()
        L3e:
            return
    }

    @Override // p297o7.A
    public final void p(java.lang.String r4) {
            r3 = this;
            androidx.lifecycle.C r0 = r3.f66870b
            androidx.lifecycle.x r0 = E.a.g(r0)
            o7.B$b r1 = new o7.B$b
            r2 = 0
            r1.<init>(r3, r4, r2)
            r4 = 2
            o7.D r3 = r3.f66878j
            Nj.C1699g.c(r0, r3, r2, r1, r4)
            return
    }
}
