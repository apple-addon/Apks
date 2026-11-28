package com.apple.android.music.collection2.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001{B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00022\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$J%\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0%2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010,J\u000f\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b5\u00104J\u0011\u00107\u001a\u0004\u0018\u000106H\u0014¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020*2\u0006\u00102\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020*H\u0016¢\u0006\u0004\b<\u0010,J\u000f\u0010=\u001a\u00020*H\u0016¢\u0006\u0004\b=\u0010,J\u0017\u0010?\u001a\u00020*2\u0006\u0010>\u001a\u00020\u001eH\u0016¢\u0006\u0004\b?\u0010@J\"\u0010C\u001a\u00020*2\b\u0010A\u001a\u0004\u0018\u00010\u001c2\u0006\u0010B\u001a\u00020\u001eH\u0096@¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020*H\u0016¢\u0006\u0004\bE\u0010,J\u0012\u0010G\u001a\u0004\u0018\u00010FH\u0096@¢\u0006\u0004\bG\u0010HJ\u0017\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u0004\u0018\u00010\u000e2\u0006\u0010N\u001a\u00020IH\u0016¢\u0006\u0004\bO\u0010PJ\u001b\u0010S\u001a\u0004\u0018\u00010\u00022\b\u0010R\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u000206H\u0002¢\u0006\u0004\bU\u00108J\u0017\u0010V\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\bV\u0010)J\u000f\u0010W\u001a\u00020*H\u0002¢\u0006\u0004\bW\u0010,J\u0019\u0010Y\u001a\u00020\u000e2\b\u0010X\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u00020*2\b\u0010[\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0004\b\\\u0010]J\u001f\u0010`\u001a\b\u0012\u0004\u0012\u00020_0!2\b\u0010^\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b`\u0010$R \u0010b\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020I0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR!\u0010n\u001a\b\u0012\u0004\u0012\u00020\u000e0i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR!\u0010s\u001a\b\u0012\u0004\u0012\u00020\u000e0o8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010k\u001a\u0004\bq\u0010rR'\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0!0o8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bt\u0010k\u001a\u0004\bu\u0010rR\u0013\u0010y\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bw\u0010x¨\u0006|"}, d2 = {"Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;", "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;", "Lcom/apple/android/music/mediaapi/models/Album;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "pageRenderEvent", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "", "shouldLogPageEvent", "()Z", "Landroidx/lifecycle/H;", "loadDataFromRepo", "()Landroidx/lifecycle/H;", "entity", "LB7/d;", "transformToHeaderMetadata", "(Lcom/apple/android/music/mediaapi/models/Album;)LB7/d;", "LA7/a;", "transformToFooter", "(Lcom/apple/android/music/mediaapi/models/Album;)LA7/a;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entityTracks", "", "getTrackCount", "(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "LD7/h;", "transformToTrackList", "(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/util/List;", "Lkotlin/Pair;", "getLibraryItemCounts", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;", "hasPlayableTracks", "(Lcom/apple/android/music/mediaapi/models/Album;)Z", "", "onPageDataSourceInitiated", "()V", "playInAddMusicMode", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "e", "onContainerRemovedFromLibrary", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "onTracksRemovedFromLibrary", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "buildResyncQueryCmd", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onTracksOfflineRemoved", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "onContainerOfflineRemoved", "onContainerDownloadsSettled", "likeState", "onContainerFavoriteUpdated", "(I)V", "item", "pos", "onTrackAddedToLibrary", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCollectionAddedToMediaLibrary", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "fetchLibraryAttributesFromSource", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "key", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "getViewRelationship", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "viewKey", "isDirectlyRelatedContent", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mediaApiResponse", "handleAlbumResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/models/Album;", "buildAlbumQueryCmd", "shouldShowCompleteAlbumRow", "publishShowCompleteAlbumRow", "contentType", "allowsFavoriteState", "(Ljava/lang/Integer;)Z", "adamId", "removeTracksFromData", "(Ljava/lang/String;)V", "album", "LC7/a;", "buildSortedViews", "", "extraMap", "Ljava/util/Map;", "hasLoggedPageEvent", "Z", "Lz7/a;", "mapper", "Lz7/a;", "LQj/j0;", "_showCompleteAlbumRowVisible$delegate", "Lai/k;", "get_showCompleteAlbumRowVisible", "()LQj/j0;", "_showCompleteAlbumRowVisible", "LQj/x0;", "showCompleteAlbumRowVisible$delegate", "getShowCompleteAlbumRowVisible", "()LQj/x0;", "showCompleteAlbumRowVisible", "sortedViews$delegate", "getSortedViews", "sortedViews", "getCurrentAlbum", "()Lcom/apple/android/music/mediaapi/models/Album;", "currentAlbum", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlbumViewModel extends com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel<com.apple.android.music.mediaapi.models.Album> {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection2.viewmodel.AlbumViewModel.a Companion = null;
    private static final java.lang.String TAG = "AlbumViewModel";
    private final p020ai.k _showCompleteAlbumRowVisible$delegate;
    private final java.util.Map<java.lang.String, java.lang.String> extraMap;
    private boolean hasLoggedPageEvent;
    private final p513z7.a mapper;
    private final p020ai.k showCompleteAlbumRowVisible$delegate;
    private final p020ai.k sortedViews$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel", f = "AlbumViewModel.kt", l = {396}, m = "fetchLibraryAttributesFromSource")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.AlbumViewModel f39827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39828c;

        public b(com.apple.android.music.collection2.viewmodel.AlbumViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.viewmodel.AlbumViewModel.b> r2) {
                r0 = this;
                r0.f39827b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f39826a = r2
                int r2 = r1.f39828c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f39828c = r2
                com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = r1.f39827b
                java.lang.Object r1 = r2.fetchLibraryAttributesFromSource(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel", f = "AlbumViewModel.kt", l = {386}, m = "onTrackAddedToLibrary")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.MediaEntity f39829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f39830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.AlbumViewModel f39831c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39832d;

        public c(com.apple.android.music.collection2.viewmodel.AlbumViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.viewmodel.AlbumViewModel.c> r2) {
                r0 = this;
                r0.f39831c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f39830b = r3
                int r3 = r2.f39832d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f39832d = r3
                r3 = 0
                r0 = 0
                com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r2.f39831c
                java.lang.Object r2 = r1.onTrackAddedToLibrary(r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements Qj.InterfaceC1832g<com.apple.android.music.mediaapi.models.Album> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1832g f39833a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f39834a;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel$sortedViews_delegate$lambda$14$$inlined$map$1$2", f = "AlbumViewModel.kt", l = {50}, m = "emit")
            public static final class C0467a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f39835a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f39836b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.collection2.viewmodel.AlbumViewModel.d.a f39837c;

                public C0467a(com.apple.android.music.collection2.viewmodel.AlbumViewModel.d.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f39837c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f39835a = r2
                        int r2 = r1.f39836b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f39836b = r2
                        com.apple.android.music.collection2.viewmodel.AlbumViewModel$d$a r2 = r1.f39837c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f39834a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof com.apple.android.music.collection2.viewmodel.AlbumViewModel.d.a.C0467a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.apple.android.music.collection2.viewmodel.AlbumViewModel$d$a$a r0 = (com.apple.android.music.collection2.viewmodel.AlbumViewModel.d.a.C0467a) r0
                    int r1 = r0.f39836b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f39836b = r1
                    goto L18
                L13:
                    com.apple.android.music.collection2.viewmodel.AlbumViewModel$d$a$a r0 = new com.apple.android.music.collection2.viewmodel.AlbumViewModel$d$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f39835a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f39836b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L43
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    kotlin.Pair r5 = (kotlin.Pair) r5
                    java.lang.Object r5 = r5.getFirst()
                    r0.f39836b = r3
                    Qj.h r4 = r4.f39834a
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L43
                    return r1
                L43:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public d(Qj.InterfaceC1832g r1) {
                r0 = this;
                r0.<init>()
                r0.f39833a = r1
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.models.Album> r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                com.apple.android.music.collection2.viewmodel.AlbumViewModel$d$a r0 = new com.apple.android.music.collection2.viewmodel.AlbumViewModel$d$a
                r0.<init>(r2)
                Qj.g r1 = r1.f39833a
                java.lang.Object r1 = r1.collect(r0, r3)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r1 != r2) goto L10
                return r1
            L10:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Qj.InterfaceC1832g<java.util.List<? extends C7.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.C1829e f39838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.viewmodel.AlbumViewModel f39839b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f39840a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection2.viewmodel.AlbumViewModel f39841b;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel$sortedViews_delegate$lambda$14$$inlined$map$2$2", f = "AlbumViewModel.kt", l = {50}, m = "emit")
            public static final class C0468a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f39842a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f39843b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.collection2.viewmodel.AlbumViewModel.e.a f39844c;

                public C0468a(com.apple.android.music.collection2.viewmodel.AlbumViewModel.e.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f39844c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f39842a = r2
                        int r2 = r1.f39843b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f39843b = r2
                        com.apple.android.music.collection2.viewmodel.AlbumViewModel$e$a r2 = r1.f39844c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1, com.apple.android.music.collection2.viewmodel.AlbumViewModel r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f39840a = r1
                    r0.f39841b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof com.apple.android.music.collection2.viewmodel.AlbumViewModel.e.a.C0468a
                    if (r0 == 0) goto L13
                    r0 = r6
                    com.apple.android.music.collection2.viewmodel.AlbumViewModel$e$a$a r0 = (com.apple.android.music.collection2.viewmodel.AlbumViewModel.e.a.C0468a) r0
                    int r1 = r0.f39843b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f39843b = r1
                    goto L18
                L13:
                    com.apple.android.music.collection2.viewmodel.AlbumViewModel$e$a$a r0 = new com.apple.android.music.collection2.viewmodel.AlbumViewModel$e$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f39842a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f39843b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L45
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    com.apple.android.music.mediaapi.models.Album r5 = (com.apple.android.music.mediaapi.models.Album) r5
                    com.apple.android.music.collection2.viewmodel.AlbumViewModel r6 = r4.f39841b
                    java.util.List r5 = com.apple.android.music.collection2.viewmodel.AlbumViewModel.access$buildSortedViews(r6, r5)
                    r0.f39843b = r3
                    Qj.h r4 = r4.f39840a
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L45
                    return r1
                L45:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public e(Qj.C1829e r1, com.apple.android.music.collection2.viewmodel.AlbumViewModel r2) {
                r0 = this;
                r0.<init>()
                r0.f39838a = r1
                r0.f39839b = r2
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.util.List<? extends C7.a>> r3, kotlin.coroutines.Continuation r4) {
                r2 = this;
                com.apple.android.music.collection2.viewmodel.AlbumViewModel$e$a r0 = new com.apple.android.music.collection2.viewmodel.AlbumViewModel$e$a
                com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r2.f39839b
                r0.<init>(r3, r1)
                Qj.e r2 = r2.f39838a
                java.lang.Object r2 = r2.collect(r0, r4)
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                if (r2 != r3) goto L12
                return r2
            L12:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            com.apple.android.music.collection2.viewmodel.AlbumViewModel$a r0 = new com.apple.android.music.collection2.viewmodel.AlbumViewModel$a
            r0.<init>()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel.Companion = r0
            return
    }

    public AlbumViewModel(com.apple.android.music.viewmodel.a r7, com.apple.android.music.viewmodel.a r8, com.apple.android.music.library2.LibraryViewModel r9, com.apple.android.music.viewmodel.c r10, com.apple.android.music.figarometrics.events.PageRenderEvent r11) {
            r6 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r10, r0)
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.String r7 = "popularity"
            java.lang.String r8 = "offers"
            java.lang.String r9 = "extendedAssetUrls"
            java.lang.String r10 = "editorialArtwork"
            java.lang.String r11 = "editorialVideo"
            java.lang.String[] r7 = new java.lang.String[]{r9, r7, r8, r10, r11}
            java.util.List r7 = p042bi.o.t(r7)
            r0 = r7
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3 = 0
            r4 = 0
            java.lang.String r1 = ","
            r2 = 0
            r5 = 62
            java.lang.String r7 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "extend"
            r8.<init>(r9, r7)
            java.lang.String r7 = "record-labels"
            java.lang.String r9 = "works"
            java.lang.String[] r7 = new java.lang.String[]{r7, r9}
            java.util.List r7 = p042bi.o.t(r7)
            r0 = r7
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3 = 0
            r4 = 0
            java.lang.String r1 = ","
            r2 = 0
            r5 = 62
            java.lang.String r7 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r10 = "include"
            r9.<init>(r10, r7)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r10 = "relate[works]"
            java.lang.String r11 = "tracks"
            r7.<init>(r10, r11)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r8, r9, r7}
            java.util.Map r7 = p042bi.H.s(r7)
            r6.extraMap = r7
            z7.a r7 = new z7.a
            r7.<init>()
            r6.mapper = r7
            F7.a r7 = new F7.a
            r8 = 0
            r7.<init>(r8)
            ai.t r7 = p020ai.l.b(r7)
            r6._showCompleteAlbumRowVisible$delegate = r7
            F7.b r7 = new F7.b
            r8 = 0
            r7.<init>(r6, r8)
            ai.t r7 = p020ai.l.b(r7)
            r6.showCompleteAlbumRowVisible$delegate = r7
            F7.c r7 = new F7.c
            r7.<init>(r6, r8)
            ai.t r7 = p020ai.l.b(r7)
            r6.sortedViews$delegate = r7
            return
    }

    private static final Qj.j0 _showCompleteAlbumRowVisible_delegate$lambda$0() {
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            Qj.y0 r0 = Qj.z0.a(r0)
            return r0
    }

    public static final /* synthetic */ java.util.List access$buildSortedViews(com.apple.android.music.collection2.viewmodel.AlbumViewModel r0, com.apple.android.music.mediaapi.models.Album r1) {
            java.util.List r0 = r0.buildSortedViews(r1)
            return r0
    }

    private final boolean allowsFavoriteState(java.lang.Integer r3) {
            r2 = this;
            r2 = 1
            if (r3 != 0) goto L4
            goto Lb
        L4:
            int r0 = r3.intValue()
            r1 = 4
            if (r0 == r1) goto L49
        Lb:
            if (r3 != 0) goto Le
            goto L15
        Le:
            int r0 = r3.intValue()
            r1 = 6
            if (r0 == r1) goto L49
        L15:
            if (r3 != 0) goto L18
            goto L1f
        L18:
            int r0 = r3.intValue()
            r1 = 3
            if (r0 == r1) goto L49
        L1f:
            if (r3 != 0) goto L22
            goto L28
        L22:
            int r0 = r3.intValue()
            if (r0 == r2) goto L49
        L28:
            if (r3 != 0) goto L2b
            goto L33
        L2b:
            int r0 = r3.intValue()
            r1 = 36
            if (r0 == r1) goto L49
        L33:
            if (r3 != 0) goto L36
            goto L3d
        L36:
            int r0 = r3.intValue()
            r1 = 2
            if (r0 == r1) goto L49
        L3d:
            if (r3 != 0) goto L40
            goto L48
        L40:
            int r3 = r3.intValue()
            r0 = 5
            if (r3 != r0) goto L48
            goto L49
        L48:
            r2 = 0
        L49:
            return r2
    }

    private final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd buildAlbumQueryCmd() {
            r8 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r8.extraMap
            java.util.LinkedHashMap r0 = p042bi.H.B(r0)
            Qj.x0 r1 = r8.isAddMusicMode()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L27
            java.util.List<java.lang.String> r1 = C7.b.f1920b
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r5 = 0
            r6 = 0
            java.lang.String r3 = ","
            r4 = 0
            r7 = 62
            java.lang.String r1 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            goto L4e
        L27:
            boolean r1 = p202ja.T0.d()
            if (r1 == 0) goto L3e
            java.util.List<java.lang.String> r1 = C7.b.f1921c
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r5 = 0
            r6 = 0
            java.lang.String r3 = ","
            r4 = 0
            r7 = 62
            java.lang.String r1 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            goto L4e
        L3e:
            java.util.List<java.lang.String> r1 = C7.b.f1919a
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            r5 = 0
            r6 = 0
            java.lang.String r3 = ","
            r4 = 0
            r7 = 62
            java.lang.String r1 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
        L4e:
            java.lang.String r2 = "views"
            r0.put(r2, r1)
            com.apple.android.music.mediaapi.models.Album r1 = new com.apple.android.music.mediaapi.models.Album
            r1.<init>()
            java.lang.String r2 = r8.getId()
            if (r2 == 0) goto L68
            int r3 = r2.length()
            if (r3 <= 0) goto L65
            goto L66
        L65:
            r2 = 0
        L66:
            if (r2 != 0) goto L6c
        L68:
            java.lang.String r2 = r8.getCloudId()
        L6c:
            r1.setId(r2)
            java.lang.Long r2 = r8.getPersistentId()
            if (r2 == 0) goto L7c
            long r2 = r2.longValue()
            r1.setPersistentId(r2)
        L7c:
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r2 = r2.getType()
            r1.setType(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r2.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r2.forEntity(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r1.withUrlQueryParams(r0)
            N6.f$a r1 = new N6.f$a
            r1.<init>()
            N6.j r2 = new N6.j
            r3 = 500(0x1f4, float:7.0E-43)
            r2.<init>(r3)
            r1.f13177b = r2
            int r2 = r8.getLaunchMode()
            r3 = 8
            r4 = 2
            r5 = 1
            if (r2 != r5) goto L119
            Qj.x0 r2 = r8.isAddMusicMode()
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L119
            boolean r2 = r8.isShowOfflineContentOnly()
            if (r2 == 0) goto Lc4
            N6.g$a r2 = N6.g.a.Downloaded
            r1.f13178c = r2
        Lc4:
            F9.a r2 = r8.getFilterByEntity()
            if (r2 == 0) goto Le4
            F9.a r8 = r8.getFilterByEntity()
            M6.d r8 = F9.o.c(r8)
            if (r8 == 0) goto Le4
            M6.c r2 = new M6.c
            java.util.List r8 = java.util.Collections.singletonList(r8)
            java.lang.String r6 = "singletonList(...)"
            kotlin.jvm.internal.l.f(r8, r6)
            r2.<init>(r8)
            r1.f13159q = r2
        Le4:
            N6.f r8 = new N6.f
            r8.<init>(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r0.withMediaLibraryQueryParams(r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r2}
            java.util.LinkedHashSet r1 = p042bi.L.q(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r8.withSources(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r2}
            java.util.Set r1 = p042bi.n.q0(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r8.withMergeStrategy(r1)
            r8.withQueryResults(r5)
            goto L154
        L119:
            r8 = 0
            r1.f13181f = r8
            N6.f r8 = new N6.f
            r8.<init>(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r0.withMediaLibraryQueryParams(r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r2}
            java.util.LinkedHashSet r1 = p042bi.L.q(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r8.withSources(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r2, r3}
            java.util.Set r1 = p042bi.n.q0(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = r8.withMergeStrategy(r1)
            r8.withQueryResults(r5)
        L154:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r0.build()
            return r8
    }

    private final java.util.List<C7.a> buildSortedViews(com.apple.android.music.mediaapi.models.Album r15) {
            r14 = this;
            bi.x r0 = p042bi.x.f36258a
            if (r15 == 0) goto Lb4
            java.util.Map r1 = r15.getViews()
            if (r1 != 0) goto Lc
            goto Lb4
        Lc:
            com.apple.android.music.mediaapi.models.internals.Meta r15 = r15.getMeta()
            if (r15 == 0) goto Lb4
            com.apple.android.music.mediaapi.models.internals.Views r15 = r15.getViews()
            if (r15 == 0) goto Lb4
            java.lang.String[] r15 = r15.getOrder()
            if (r15 != 0) goto L20
            goto Lb4
        L20:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r2 = r15.length
            r3 = 0
            r4 = r3
        L28:
            if (r4 >= r2) goto Lb4
            r5 = r15[r4]
            java.lang.Object r6 = r1.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            r7 = 0
            if (r6 != 0) goto L37
            goto Lab
        L37:
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r6.getEntities()
            if (r8 == 0) goto Lab
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r10 = r8.length
            r11 = r3
        L44:
            if (r11 >= r10) goto L54
            r12 = r8[r11]
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r12.getAttributes()
            if (r13 == 0) goto L51
            r9.add(r12)
        L51:
            int r11 = r11 + 1
            goto L44
        L54:
            boolean r8 = r9.isEmpty()
            if (r8 != 0) goto L5b
            goto L5c
        L5b:
            r9 = r7
        L5c:
            if (r9 == 0) goto Lab
            Qj.x0 r8 = r14.isAddMusicMode()
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L8e
            boolean r8 = r9.isEmpty()
            if (r8 == 0) goto L75
            goto L8e
        L75:
            java.util.Iterator r8 = r9.iterator()
        L79:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L8e
            java.lang.Object r10 = r8.next()
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            int r10 = r10.getContentType()
            r11 = 6
            if (r10 == r11) goto L8d
            goto L79
        L8d:
            r9 = r7
        L8e:
            if (r9 == 0) goto Lab
            C7.a r7 = new C7.a
            java.lang.String r8 = r6.getTitle()
            java.lang.String r6 = r6.getNext()
            r10 = 1
            if (r6 == 0) goto La6
            boolean r6 = Gj.A.Q(r6)
            if (r6 == 0) goto La4
            goto La6
        La4:
            r6 = r3
            goto La7
        La6:
            r6 = r10
        La7:
            r6 = r6 ^ r10
            r7.<init>(r5, r8, r9, r6)
        Lab:
            if (r7 == 0) goto Lb0
            r0.add(r7)
        Lb0:
            int r4 = r4 + 1
            goto L28
        Lb4:
            return r0
    }

    private final Qj.j0<java.lang.Boolean> get_showCompleteAlbumRowVisible() {
            r0 = this;
            ai.k r0 = r0._showCompleteAlbumRowVisible$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.j0 r0 = (Qj.j0) r0
            return r0
    }

    private final com.apple.android.music.mediaapi.models.Album handleAlbumResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r9) {
            r8 = this;
            r0 = 1
            if (r9 == 0) goto L6
            r8.recordPageResponse(r9)
        L6:
            r1 = 0
            if (r9 == 0) goto Le
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r9.getData()
            goto Lf
        Le:
            r2 = r1
        Lf:
            r3 = 0
            if (r2 == 0) goto Lae
            int r4 = r2.length
            if (r4 != 0) goto L17
            goto Lae
        L17:
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = r8.getMetricsPageRenderEvent()
            if (r0 == 0) goto L2c
            java.lang.Boolean r9 = r9.getFromCache()
            if (r9 == 0) goto L28
            boolean r9 = r9.booleanValue()
            goto L29
        L28:
            r9 = r3
        L29:
            r0.setPrimaryDataResponseCached(r9)
        L2c:
            java.lang.Object r9 = p042bi.n.S(r2)
            boolean r0 = r9 instanceof com.apple.android.music.mediaapi.models.Album
            if (r0 == 0) goto L37
            com.apple.android.music.mediaapi.models.Album r9 = (com.apple.android.music.mediaapi.models.Album) r9
            goto L38
        L37:
            r9 = r1
        L38:
            r8.setData(r9)
            if (r9 == 0) goto L52
            java.util.Map r9 = r9.getRelationships()
            if (r9 == 0) goto L52
            java.lang.String r0 = "tracks"
            java.lang.Object r9 = r9.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto L52
            java.util.Map r9 = r9.getIdsToIndex()
            goto L53
        L52:
            r9 = r1
        L53:
            r8.setIdsToIndex(r9)
            java.lang.String r9 = r8.getUrl()
            if (r9 != 0) goto L6b
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r8.getData()
            com.apple.android.music.mediaapi.models.Album r9 = (com.apple.android.music.mediaapi.models.Album) r9
            if (r9 == 0) goto L68
            java.lang.String r1 = r9.getUrl()
        L68:
            r8.setUrl(r1)
        L6b:
            com.apple.android.music.figarometrics.events.PageRenderEvent r9 = r8.getMetricsPageRenderEvent()
            if (r9 == 0) goto L78
            long r0 = java.lang.System.currentTimeMillis()
            r9.setPrimaryDataParseEndTime(r0)
        L78:
            r8.onPageDataSourceInitiated()
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r8.getData()
            com.apple.android.music.mediaapi.models.Album r9 = (com.apple.android.music.mediaapi.models.Album) r9
            if (r9 == 0) goto L93
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto L93
            java.lang.Boolean r9 = r9.getHasExtendedUrls()
            if (r9 == 0) goto L93
            boolean r3 = r9.booleanValue()
        L93:
            if (r3 == 0) goto L10f
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r8.getData()
            if (r9 == 0) goto L10f
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r8.getData()
            com.apple.android.music.mediaapi.models.Album r9 = (com.apple.android.music.mediaapi.models.Album) r9
            if (r9 == 0) goto L10f
            com.apple.android.music.playback.player.fastplayback.FastPlaybackCache r0 = W9.b.f24827a
            u3.a r0 = androidx.lifecycle.c0.a(r8)
            W9.b.b(r0, r9)
            goto L10f
        Lae:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r8.getData()
            com.apple.android.music.mediaapi.models.Album r2 = (com.apple.android.music.mediaapi.models.Album) r2
            if (r2 == 0) goto Lba
            java.lang.String r1 = r2.getId()
        Lba:
            if (r1 == 0) goto Lc5
            int r1 = r1.length()
            if (r1 != 0) goto Lc3
            goto Lc5
        Lc3:
            r1 = r3
            goto Lc6
        Lc5:
            r1 = r0
        Lc6:
            if (r1 == 0) goto L10c
            androidx.lifecycle.MutableLiveData r1 = r8.getErrorLiveData()
            com.apple.android.music.collection.mediaapi.viewmodel.i r2 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            int r4 = r8.getLaunchMode()
            if (r4 != 0) goto Lfb
            if (r9 == 0) goto Lfb
            com.apple.android.music.mediaapi.models.Error[] r9 = r9.getErrors()
            if (r9 == 0) goto Lfb
            int r4 = r9.length
            r5 = r3
        Lde:
            if (r5 >= r4) goto Lfb
            r6 = r9[r5]
            java.lang.Integer r6 = r6.getStatus()
            if (r6 == 0) goto Led
            int r6 = r6.intValue()
            goto Lee
        Led:
            r6 = r3
        Lee:
            r7 = 400(0x190, float:5.6E-43)
            if (r7 > r6) goto Lf9
            r7 = 500(0x1f4, float:7.0E-43)
            if (r6 >= r7) goto Lf9
            com.apple.android.music.collection.mediaapi.viewmodel.h r9 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTENT_NOT_AVAILABLE
            goto Lfd
        Lf9:
            int r5 = r5 + r0
            goto Lde
        Lfb:
            com.apple.android.music.collection.mediaapi.viewmodel.h r9 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY
        Lfd:
            r2.<init>(r9)
            r1.postValue(r2)
            com.apple.android.music.mediaapi.models.Album r9 = new com.apple.android.music.mediaapi.models.Album
            r9.<init>()
            r8.setData(r9)
            goto L10f
        L10c:
            C3.C0993k.e()
        L10f:
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r8.getData()
            com.apple.android.music.mediaapi.models.Album r8 = (com.apple.android.music.mediaapi.models.Album) r8
            return r8
    }

    private static final com.apple.android.music.mediaapi.models.Album loadDataFromRepo$lambda$2(com.apple.android.music.collection2.viewmodel.AlbumViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            com.apple.android.music.mediaapi.models.Album r0 = r0.handleAlbumResponse(r1)
            return r0
    }

    public static /* synthetic */ Qj.x0 o(com.apple.android.music.collection2.viewmodel.AlbumViewModel r0) {
            Qj.x0 r0 = sortedViews_delegate$lambda$14(r0)
            return r0
    }

    public static /* synthetic */ Qj.x0 p(com.apple.android.music.collection2.viewmodel.AlbumViewModel r0) {
            Qj.x0 r0 = showCompleteAlbumRowVisible_delegate$lambda$1(r0)
            return r0
    }

    private final void publishShowCompleteAlbumRow() {
            r2 = this;
            Qj.j0 r0 = r2.get_showCompleteAlbumRowVisible()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.getData()
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            if (r1 == 0) goto L11
            boolean r2 = r2.shouldShowCompleteAlbumRow(r1)
            goto L12
        L11:
            r2 = 0
        L12:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public static /* synthetic */ Qj.j0 q() {
            Qj.j0 r0 = _showCompleteAlbumRowVisible_delegate$lambda$0()
            return r0
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.Album r(com.apple.android.music.collection2.viewmodel.AlbumViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            com.apple.android.music.mediaapi.models.Album r0 = loadDataFromRepo$lambda$2(r0, r1)
            return r0
    }

    private final void removeTracksFromData(java.lang.String r11) {
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L8
            java.util.Set r11 = r10.getItemIndexesById(r11)
            goto L9
        L8:
            r11 = r0
        L9:
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L6e
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L15
            goto L6e
        L15:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r10.getData()
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            if (r1 == 0) goto L6e
            java.util.Map r1 = r1.getRelationships()
            if (r1 == 0) goto L6e
            java.lang.String r2 = "tracks"
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 != 0) goto L2e
            goto L6e
        L2e:
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r1.getEntities()
            if (r2 != 0) goto L35
            goto L6e
        L35:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r2.length
            r5 = 0
            r6 = r5
            r7 = r6
        L3e:
            if (r6 >= r4) goto L55
            r8 = r2[r6]
            int r9 = r7 + 1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            boolean r7 = r11.contains(r7)
            if (r7 != 0) goto L51
            r3.add(r8)
        L51:
            int r6 = r6 + 1
            r7 = r9
            goto L3e
        L55:
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = new com.apple.android.music.mediaapi.models.MediaEntity[r5]
            java.lang.Object[] r2 = r3.toArray(r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r2
            java.util.LinkedHashMap r0 = C9.G.h(r2, r0)
            r1.setEntities(r2)
            r1.setIdsToIndex(r0)
            r10.setIdsToIndex(r0)
            r11.size()
            int r10 = r2.length
        L6e:
            return
    }

    public static /* synthetic */ boolean s(com.apple.android.music.mediaapi.models.Album r0, com.apple.android.music.mediaapi.models.Album r1) {
            boolean r0 = sortedViews_delegate$lambda$14$lambda$12(r0, r1)
            return r0
    }

    private final boolean shouldShowCompleteAlbumRow(com.apple.android.music.mediaapi.models.Album r5) {
            r4 = this;
            z7.a r0 = r4.mapper
            r0.getClass()
            kotlin.Pair r0 = p513z7.a.a(r5)
            java.lang.Object r1 = r0.component1()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r0 = r0.component2()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            z7.a r2 = r4.mapper
            r2.getClass()
            r2 = 0
            if (r5 == 0) goto L2a
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            goto L2b
        L2a:
            r5 = r2
        L2b:
            boolean r3 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r3 == 0) goto L32
            r2 = r5
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r2
        L32:
            r5 = 0
            if (r2 == 0) goto L3a
            int r2 = r2.getDownloadedItemCount()
            goto L3b
        L3a:
            r2 = r5
        L3b:
            r3 = 1
            if (r0 <= r2) goto L44
            boolean r2 = r4.isShowOfflineContentOnly()
            if (r2 != 0) goto L5c
        L44:
            if (r0 <= r1) goto L5d
            int r0 = r4.getLaunchMode()
            if (r0 != r3) goto L5d
            Qj.x0 r4 = r4.isAddMusicMode()
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L5d
        L5c:
            return r3
        L5d:
            return r5
    }

    private static final Qj.x0 showCompleteAlbumRowVisible_delegate$lambda$1(com.apple.android.music.collection2.viewmodel.AlbumViewModel r0) {
            Qj.j0 r0 = r0.get_showCompleteAlbumRowVisible()
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            return r0
    }

    private static final Qj.x0 sortedViews_delegate$lambda$14(com.apple.android.music.collection2.viewmodel.AlbumViewModel r4) {
            androidx.lifecycle.H r0 = r4.getResult()
            Qj.g r0 = androidx.lifecycle.C2916n.a(r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel$d r1 = new com.apple.android.music.collection2.viewmodel.AlbumViewModel$d
            r1.<init>(r0)
            F7.d r0 = new F7.d
            r0.<init>()
            K.o r2 = Qj.C1844t.f16209a
            r3 = 2
            kotlin.jvm.internal.J.d(r3, r0)
            Qj.e r0 = Qj.C1844t.a(r1, r2, r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel$e r1 = new com.apple.android.music.collection2.viewmodel.AlbumViewModel$e
            r1.<init>(r0, r4)
            u3.a r4 = androidx.lifecycle.c0.a(r4)
            Qj.w0 r0 = Qj.u0.a.a(r3)
            bi.x r2 = p042bi.x.f36258a
            Qj.l0 r4 = com.apple.android.music.library3.Q0.E(r1, r4, r0, r2)
            return r4
    }

    private static final boolean sortedViews_delegate$lambda$14$lambda$12(com.apple.android.music.mediaapi.models.Album r0, com.apple.android.music.mediaapi.models.Album r1) {
            if (r0 != r1) goto L4
            r0 = 1
            return r0
        L4:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd buildResyncQueryCmd() {
            r1 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.getData()
            if (r0 == 0) goto L1c
            Qj.x0 r0 = r1.isAddMusicMode()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L17
            goto L1c
        L17:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r1.buildAlbumQueryCmd()
            return r1
        L1c:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public java.lang.Object fetchLibraryAttributesFromSource(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.LibraryAttributes> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.collection2.viewmodel.AlbumViewModel.b
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.android.music.collection2.viewmodel.AlbumViewModel$b r0 = (com.apple.android.music.collection2.viewmodel.AlbumViewModel.b) r0
            int r1 = r0.f39828c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f39828c = r1
            goto L18
        L13:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel$b r0 = new com.apple.android.music.collection2.viewmodel.AlbumViewModel$b
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f39826a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f39828c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L3f
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.getData()
            r0.f39828c = r3
            java.lang.Object r5 = r4.queryLibraryAttributesFromSource(r5, r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r4 == 0) goto L46
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r5
            return r5
        L46:
            r4 = 0
            return r4
    }

    public final com.apple.android.music.mediaapi.models.Album getCurrentAlbum() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            com.apple.android.music.mediaapi.models.Album r0 = (com.apple.android.music.mediaapi.models.Album) r0
            return r0
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public kotlin.Pair<java.lang.Integer, java.lang.Integer> getLibraryItemCounts(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            z7.a r0 = r0.mapper
            r0.getClass()
            kotlin.Pair r0 = p513z7.a.a(r1)
            return r0
    }

    public final J9.a getPlaylistSession() {
            r2 = this;
            com.apple.android.music.viewmodel.a r2 = r2.activityLevelAttributesReaderInterface
            if (r2 == 0) goto Lf
            r0 = 32
            java.lang.Class<J9.a> r1 = J9.a.class
            java.lang.Object r2 = r2.getAttributeValue(r0, r1)
            J9.a r2 = (J9.a) r2
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public final Qj.x0<java.lang.Boolean> getShowCompleteAlbumRowVisible() {
            r0 = this;
            ai.k r0 = r0.showCompleteAlbumRowVisible$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.x0 r0 = (Qj.x0) r0
            return r0
    }

    public final Qj.x0<java.util.List<C7.a>> getSortedViews() {
            r0 = this;
            ai.k r0 = r0.sortedViews$delegate
            java.lang.Object r0 = r0.getValue()
            Qj.x0 r0 = (Qj.x0) r0
            return r0
    }

    public int getTrackCount(com.apple.android.music.mediaapi.models.Album r3, com.apple.android.music.mediaapi.models.MediaEntity[] r4) {
            r2 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r3, r0)
            z7.a r0 = r2.mapper
            int r1 = r2.getLaunchMode()
            Qj.x0 r2 = r2.isAddMusicMode()
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r0.getClass()
            int r2 = p513z7.a.b(r3, r4, r1, r2)
            return r2
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public /* bridge */ /* synthetic */ int getTrackCount(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity[] r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            int r0 = r0.getTrackCount(r1, r2)
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Relationship getViewRelationship(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getData()
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            if (r1 == 0) goto L1a
            java.util.Map r1 = r1.getViews()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            return r1
        L1a:
            r1 = 0
            return r1
    }

    public boolean hasPlayableTracks(com.apple.android.music.mediaapi.models.Album r1) {
            r0 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r1.getTrackEntities()
            r1 = 1
            if (r0 == 0) goto L12
            int r0 = r0.length
            if (r0 != 0) goto L10
            goto L12
        L10:
            r0 = 0
            goto L13
        L12:
            r0 = r1
        L13:
            r0 = r0 ^ r1
            return r0
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public /* bridge */ /* synthetic */ boolean hasPlayableTracks(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            boolean r0 = r0.hasPlayableTracks(r1)
            return r0
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.Boolean isDirectlyRelatedContent(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "viewKey"
            kotlin.jvm.internal.l.g(r2, r0)
            Qj.x0 r1 = r1.isAddMusicMode()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L16
            goto L2c
        L16:
            java.util.List<java.lang.String> r1 = C7.b.f1922d
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L21
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            return r1
        L21:
            java.util.List<java.lang.String> r1 = C7.b.f1921c
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L2c
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            return r1
        L2c:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public androidx.lifecycle.H<com.apple.android.music.mediaapi.models.Album> loadDataFromRepo() {
            r4 = this;
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r0 = r4.buildAlbumQueryCmd()
            com.apple.android.music.figarometrics.events.PageRenderEvent r1 = r4.getMetricsPageRenderEvent()
            if (r1 == 0) goto L11
            long r2 = java.lang.System.currentTimeMillis()
            r1.setPrimaryDataRequestStartTime(r2)
        L11:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
            androidx.lifecycle.H r0 = r1.queryEntity(r0)
            F7.e r1 = new F7.e
            r2 = 0
            r1.<init>(r4, r2)
            androidx.lifecycle.MediatorLiveData r4 = androidx.lifecycle.Transformations.a(r0, r1)
            return r4
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, com.apple.android.music.collection.mediaapi.viewmodel.g
    public void onCollectionAddedToMediaLibrary() {
            r1 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.getData()
            java.util.Objects.toString(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.getData()
            r1.updateLibraryAttributesForItem(r0)
            return
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onContainerDownloadsSettled() {
            r1 = this;
            boolean r0 = r1.isShowOfflineContentOnly()
            if (r0 == 0) goto L9
            r1.reloadData()
        L9:
            return
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onContainerFavoriteUpdated(int r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getData()
            com.apple.android.music.mediaapi.models.Album r2 = (com.apple.android.music.mediaapi.models.Album) r2
            r0 = 0
            if (r2 == 0) goto Le
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()
            goto Lf
        Le:
            r2 = r0
        Lf:
            boolean r1 = r2 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r1 == 0) goto L16
            r0 = r2
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
        L16:
            if (r0 == 0) goto L1b
            r0.setLikedState(r3)
        L1b:
            return
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onContainerOfflineRemoved() {
            r2 = this;
            int r0 = r2.getLaunchMode()
            r1 = 1
            if (r0 != r1) goto L17
            boolean r0 = r2.isShowOfflineContentOnly()
            if (r0 == 0) goto L17
            com.apple.android.music.collection.mediaapi.viewmodel.i r0 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB
            r0.<init>(r1)
            r2.postError(r0)
        L17:
            return
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onContainerRemovedFromLibrary(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r4) {
            r3 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.getData()
            com.apple.android.music.mediaapi.models.Album r4 = (com.apple.android.music.mediaapi.models.Album) r4
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L14
            com.apple.android.music.model.CollectionItemView r4 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r4, r1, r0, r1)
            goto L15
        L14:
            r4 = r1
        L15:
            boolean r2 = r4 instanceof com.apple.android.music.model.BaseContentItem
            if (r2 == 0) goto L1c
            r1 = r4
            com.apple.android.music.model.BaseContentItem r1 = (com.apple.android.music.model.BaseContentItem) r1
        L1c:
            boolean r4 = com.apple.android.music.download.controller.a.l()
            if (r4 == 0) goto L37
            boolean r4 = com.apple.android.music.download.controller.a.n(r1)
            if (r4 == 0) goto L37
            com.apple.android.music.download.controller.a.p()
            com.apple.android.music.download.controller.a.b(r1)     // Catch: java.lang.Throwable -> L32
            com.apple.android.music.download.controller.a.r()
            goto L37
        L32:
            r3 = move-exception
            com.apple.android.music.download.controller.a.r()
            throw r3
        L37:
            int r4 = r3.getLaunchMode()
            if (r4 != r0) goto L48
            com.apple.android.music.collection.mediaapi.viewmodel.i r4 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB
            r4.<init>(r0)
            r3.postError(r4)
            return
        L48:
            r3.reloadData()
            return
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public void onPageDataSourceInitiated() {
            r0 = this;
            super.onPageDataSourceInitiated()
            r0.publishShowCompleteAlbumRow()
            return
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, com.apple.android.music.collection.mediaapi.viewmodel.g
    public java.lang.Object onTrackAddedToLibrary(com.apple.android.music.mediaapi.models.MediaEntity r4, int r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r3 = this;
            boolean r5 = r6 instanceof com.apple.android.music.collection2.viewmodel.AlbumViewModel.c
            if (r5 == 0) goto L13
            r5 = r6
            com.apple.android.music.collection2.viewmodel.AlbumViewModel$c r5 = (com.apple.android.music.collection2.viewmodel.AlbumViewModel.c) r5
            int r0 = r5.f39832d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r5.f39832d = r0
            goto L18
        L13:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel$c r5 = new com.apple.android.music.collection2.viewmodel.AlbumViewModel$c
            r5.<init>(r3, r6)
        L18:
            java.lang.Object r3 = r5.f39830b
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r5.f39832d
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L29
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r5.f39829a
            p020ai.r.b(r3)
            goto L63
        L29:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L31:
            p020ai.r.b(r3)
            r3 = 0
            if (r4 == 0) goto L3d
            r0 = 0
            com.apple.android.music.model.CollectionItemView r0 = r4.toCollectionItemView(r3, r0)
            goto L3e
        L3d:
            r0 = r3
        L3e:
            boolean r2 = r0 instanceof com.apple.android.music.model.BaseContentItem
            if (r2 == 0) goto L45
            r3 = r0
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
        L45:
            if (r3 != 0) goto L54
            if (r4 == 0) goto L4c
            r4.getId()
        L4c:
            if (r4 == 0) goto L51
            r4.getTitle()
        L51:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L54:
            zh.m r3 = F9.o.n(r3)
            r5.f39829a = r4
            r5.f39832d = r1
            java.lang.Object r3 = com.apple.android.music.utils.P0.a(r3, r5)
            if (r3 != r6) goto L63
            return r6
        L63:
            java.lang.String r5 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            java.lang.Number r3 = (java.lang.Number) r3
            long r5 = r3.longValue()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r4.getLibraryAttributes()
            if (r3 == 0) goto L77
            r3.setPersistentId(r5)
        L77:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onTracksOfflineRemoved(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = r1.isShowOfflineContentOnly()
            if (r2 == 0) goto Le
            r1.reloadData()
        Le:
            return
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onTracksRemovedFromLibrary(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r4) {
            r3 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r3.getLaunchMode()
            r1 = 1
            if (r0 == r1) goto Ld
            return
        Ld:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.getData()
            com.apple.android.music.mediaapi.models.Album r0 = (com.apple.android.music.mediaapi.models.Album) r0
            r1 = 0
            if (r0 == 0) goto L1b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            goto L1c
        L1b:
            r0 = r1
        L1c:
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r2 == 0) goto L23
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
            goto L24
        L23:
            r0 = r1
        L24:
            if (r0 == 0) goto L2e
            int r0 = r0.getLibraryItemCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L2e:
            if (r1 != 0) goto L31
            return
        L31:
            int r0 = r1.intValue()
            if (r0 > 0) goto L42
            com.apple.android.music.collection.mediaapi.viewmodel.i r4 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB
            r4.<init>(r0)
            r3.postError(r4)
            return
        L42:
            java.lang.String r4 = r4.f3287a
            r3.removeTracksFromData(r4)
            r3.refreshData()
            return
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public void playInAddMusicMode() {
            r5 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r5.getData()
            com.apple.android.music.mediaapi.models.Album r0 = (com.apple.android.music.mediaapi.models.Album) r0
            if (r0 != 0) goto L9
            goto L2f
        L9:
            E7.i r1 = r5.getPlaybackHelper()
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r0.getTrackEntities()
            J9.a r3 = r5.getPlaylistSession()
            u3.a r5 = androidx.lifecycle.c0.a(r5)
            r1.getClass()
            if (r3 != 0) goto L1f
            goto L2f
        L1f:
            if (r2 == 0) goto L2f
            int r1 = r2.length
            if (r1 != 0) goto L25
            goto L2f
        L25:
            E7.h r1 = new E7.h
            r4 = 0
            r1.<init>(r3, r2, r0, r4)
            r0 = 3
            Nj.C1699g.c(r5, r4, r4, r1, r0)
        L2f:
            return
    }

    public final boolean shouldLogPageEvent() {
            r1 = this;
            boolean r0 = r1.hasLoggedPageEvent
            if (r0 != 0) goto L1d
            com.apple.android.music.mediaapi.models.Album r0 = r1.getCurrentAlbum()
            if (r0 == 0) goto Lf
            java.lang.String r0 = r0.getId()
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L1d
            int r0 = r0.length()
            if (r0 != 0) goto L19
            goto L1d
        L19:
            r0 = 1
            r1.hasLoggedPageEvent = r0
            return r0
        L1d:
            r1 = 0
            return r1
    }

    public A7.a transformToFooter(com.apple.android.music.mediaapi.models.Album r13) {
            r12 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r13, r0)
            z7.a r0 = r12.mapper
            int r1 = r12.getLaunchMode()
            Qj.x0 r12 = r12.isAddMusicMode()
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            r0.getClass()
            java.util.Map r0 = r13.getRelationships()
            r2 = 0
            if (r0 == 0) goto L32
            java.lang.String r3 = "tracks"
            java.lang.Object r0 = r0.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L32
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            goto L33
        L32:
            r0 = r2
        L33:
            int r4 = p513z7.a.b(r13, r0, r1, r12)
            r0 = 1
            r5 = 0
            if (r1 != r0) goto L59
            if (r12 != 0) goto L59
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r13.getLibraryAttributes()
            boolean r3 = r3 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r3 == 0) goto L59
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r13.getLibraryAttributes()
            boolean r7 = r3 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r7 == 0) goto L51
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r3
            goto L52
        L51:
            r3 = r2
        L52:
            if (r3 == 0) goto L69
            long r5 = r3.getLibraryDurationInMillis()
            goto L69
        L59:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r13.getAttributes()
            if (r3 == 0) goto L69
            java.lang.Long r3 = r3.getDurationInMillis()
            if (r3 == 0) goto L69
            long r5 = r3.longValue()
        L69:
            r3 = 0
            if (r12 != 0) goto Lb5
            if (r1 == 0) goto L70
            if (r1 != r0) goto Lb5
        L70:
            java.util.Map r12 = r13.getRelationships()
            if (r12 == 0) goto Lb5
            java.lang.String r1 = "record-labels"
            java.lang.Object r12 = r12.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            if (r12 == 0) goto Lb5
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r12.getEntities()
            if (r12 == 0) goto Lb5
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r7 = r12.length
            r8 = r3
        L8d:
            if (r8 >= r7) goto Lb3
            r9 = r12[r8]
            java.lang.String r10 = r9.getId()
            if (r10 != 0) goto L99
        L97:
            r11 = r2
            goto Lab
        L99:
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto L97
            java.lang.String r9 = r9.getName()
            if (r9 != 0) goto La6
            goto L97
        La6:
            A7.b r11 = new A7.b
            r11.<init>(r10, r9)
        Lab:
            if (r11 == 0) goto Lb0
            r1.add(r11)
        Lb0:
            int r8 = r8 + 1
            goto L8d
        Lb3:
            r10 = r1
            goto Lb6
        Lb5:
            r10 = r2
        Lb6:
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r13.getAttributes()
            if (r12 == 0) goto Lc6
            java.lang.Boolean r12 = r12.isMasteredForItunes()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r12, r1)
        Lc6:
            r7 = r3
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r13.getAttributes()
            if (r12 == 0) goto Le6
            java.util.Date r12 = r12.getReleaseDate()
            if (r12 == 0) goto Le6
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.text.DateFormat r0 = java.text.DateFormat.getDateInstance(r0, r1)
            java.lang.String r12 = r0.format(r12)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.l.f(r12, r0)
            r8 = r12
            goto Le7
        Le6:
            r8 = r2
        Le7:
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r13.getAttributes()
            if (r12 == 0) goto Lf1
            java.lang.String r2 = r12.getCopyright()
        Lf1:
            r9 = r2
            A7.a$a r3 = new A7.a$a
            r3.<init>(r4, r5, r7, r8, r9, r10)
            return r3
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public /* bridge */ /* synthetic */ A7.a transformToFooter(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            A7.a r0 = r0.transformToFooter(r1)
            return r0
    }

    public B7.d transformToHeaderMetadata(com.apple.android.music.mediaapi.models.Album r13) {
            r12 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r13, r0)
            z7.a r12 = r12.mapper
            r12.getClass()
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r13.getAttributes()
            r0 = 0
            if (r12 == 0) goto L16
            java.util.Date r12 = r12.getReleaseDate()
            goto L17
        L16:
            r12 = r0
        L17:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r13.getAttributes()
            java.lang.String r2 = ""
            if (r1 == 0) goto L28
            java.lang.String r1 = r1.getName()
            if (r1 != 0) goto L26
            goto L28
        L26:
            r4 = r1
            goto L29
        L28:
            r4 = r2
        L29:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r13.getAttributes()
            if (r1 == 0) goto L38
            java.lang.String r1 = r1.getArtistName()
            if (r1 != 0) goto L36
            goto L38
        L36:
            r5 = r1
            goto L39
        L38:
            r5 = r2
        L39:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r13.getAttributes()
            r2 = 0
            if (r1 == 0) goto L56
            java.lang.String[] r1 = r1.getGenreNames()
            if (r1 == 0) goto L56
            java.lang.Object r1 = p042bi.n.W(r2, r1)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L56
            boolean r3 = Gj.A.Q(r1)
            if (r3 != 0) goto L56
            r6 = r1
            goto L57
        L56:
            r6 = r0
        L57:
            r1 = 1
            if (r12 == 0) goto L6b
            java.util.Calendar r3 = java.util.Calendar.getInstance()
            r3.setTime(r12)
            int r3 = r3.get(r1)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r7 = r3
            goto L6c
        L6b:
            r7 = r0
        L6c:
            if (r12 == 0) goto L7b
            java.util.Date r3 = new java.util.Date
            r3.<init>()
            boolean r12 = r12.after(r3)
            if (r12 != r1) goto L7b
            r8 = r1
            goto L7c
        L7b:
            r8 = r2
        L7c:
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r13.getAttributes()
            if (r12 == 0) goto L8e
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r12 = r12.getEditorialNotes()
            if (r12 == 0) goto L8e
            java.lang.String r12 = r12.getStandard()
            r9 = r12
            goto L8f
        L8e:
            r9 = r0
        L8f:
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r13.getAttributes()
            if (r12 == 0) goto L99
            java.lang.Integer r0 = r12.getAudioTraits()
        L99:
            r10 = r0
            boolean r11 = r13.isExplicit()
            B7.d$a r3 = new B7.d$a
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return r3
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public /* bridge */ /* synthetic */ B7.d transformToHeaderMetadata(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            B7.d r0 = r0.transformToHeaderMetadata(r1)
            return r0
    }

    public java.util.List<D7.h> transformToTrackList(com.apple.android.music.mediaapi.models.Album r28) {
            r27 = this;
            java.lang.String r0 = "entity"
            r1 = r28
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = r27
            z7.a r2 = r0.mapper
            java.lang.String r0 = r0.getHighlightedTrackId()
            r2.getClass()
            java.util.Map r2 = r1.getRelationships()
            if (r2 == 0) goto L3dd
            java.lang.String r3 = "tracks"
            java.lang.Object r2 = r2.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L3dd
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 != 0) goto L2a
            goto L3dd
        L2a:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L36
            java.lang.String r1 = r1.getArtistName()
            r8 = r1
            goto L37
        L36:
            r8 = 0
        L37:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            ci.c r4 = new ci.c
            r4.<init>()
            int r5 = r2.length
            r6 = 0
        L43:
            if (r6 >= r5) goto L70
            r7 = r2[r6]
            java.lang.String r9 = r7.getId()
            if (r9 != 0) goto L4e
            goto L6d
        L4e:
            java.lang.Object r11 = r1.get(r9)
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 == 0) goto L5b
            int r11 = r11.intValue()
            goto L5c
        L5b:
            r11 = 0
        L5c:
            int r12 = r11 + 1
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r1.put(r9, r12)
            D7.s r12 = new D7.s
            r12.<init>(r9, r11)
            r4.put(r12, r7)
        L6d:
            int r6 = r6 + 1
            goto L43
        L70:
            ci.c r1 = r4.b()
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Set r4 = r1.entrySet()
            ci.d r4 = (p064ci.d) r4
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
        L84:
            r6 = r4
            ci.c$d r6 = (ci.c.d) r6
            boolean r6 = r6.hasNext()
            r11 = 1
            if (r6 == 0) goto Le9
            r6 = r4
            ci.c$b r6 = (ci.c.b) r6
            java.lang.Object r6 = r6.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            D7.s r7 = (D7.s) r7
            java.lang.Object r6 = r6.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r6.getAttributes()
            if (r9 == 0) goto Lb6
            java.lang.String r9 = r9.getWorkName()
            if (r9 == 0) goto Lb6
            boolean r12 = Gj.A.Q(r9)
            if (r12 != 0) goto Lb6
            goto Lb7
        Lb6:
            r9 = 0
        Lb7:
            if (r9 == 0) goto Ld2
            if (r5 == 0) goto Lbe
            java.lang.String r12 = r5.f2678a
            goto Lbf
        Lbe:
            r12 = 0
        Lbf:
            boolean r12 = r9.equals(r12)
            if (r12 != 0) goto Ld2
            D7.b r12 = new D7.b
            if (r5 == 0) goto Lcc
            int r5 = r5.f2679b
            goto Lcd
        Lcc:
            r5 = -1
        Lcd:
            int r5 = r5 + r11
            r12.<init>(r9, r5)
            r5 = r12
        Ld2:
            if (r5 != 0) goto Ld5
            goto L84
        Ld5:
            java.lang.Object r9 = r2.get(r5)
            if (r9 != 0) goto Le3
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            r2.put(r5, r9)
        Le3:
            java.util.Map r9 = (java.util.Map) r9
            r9.put(r7, r6)
            goto L84
        Le9:
            java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
            r12.<init>()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        Lf6:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L1ad
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            D7.b r5 = (D7.b) r5
            java.lang.Object r4 = r4.getValue()
            r13 = r4
            java.util.Map r13 = (java.util.Map) r13
            java.util.Collection r4 = r13.values()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r7 = r5.f2679b
            r6.append(r7)
            java.lang.String r7 = ":"
            r6.append(r7)
            java.lang.String r5 = r5.f2678a
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r7 = r4.iterator()
        L131:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L155
            java.lang.Object r9 = r7.next()
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto L150
            java.lang.String r9 = r9.getComposerName()
            if (r9 == 0) goto L150
            boolean r14 = Gj.A.Q(r9)
            if (r14 != 0) goto L150
            goto L151
        L150:
            r9 = 0
        L151:
            if (r9 == 0) goto L131
            r7 = r9
            goto L156
        L155:
            r7 = 0
        L156:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r4 = r4.iterator()
        L15f:
            boolean r14 = r4.hasNext()
            if (r14 == 0) goto L185
            java.lang.Object r14 = r4.next()
            com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
            com.apple.android.music.mediaapi.models.internals.Attributes r14 = r14.getAttributes()
            if (r14 == 0) goto L17e
            java.lang.String r14 = r14.getArtistName()
            if (r14 == 0) goto L17e
            boolean r15 = Gj.A.Q(r14)
            if (r15 != 0) goto L17e
            goto L17f
        L17e:
            r14 = 0
        L17f:
            if (r14 == 0) goto L15f
            r9.add(r14)
            goto L15f
        L185:
            java.util.List r9 = p042bi.v.U(r9)
            D7.a r4 = new D7.a
            r26 = r6
            r6 = r5
            r5 = r26
            r4.<init>(r5, r6, r7, r8, r9)
            java.util.Set r5 = r13.keySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L19d:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Lf6
            java.lang.Object r6 = r5.next()
            D7.s r6 = (D7.s) r6
            r12.put(r6, r4)
            goto L19d
        L1ad:
            java.util.Set r2 = r1.keySet()
            ci.e r2 = (p064ci.e) r2
            ci.c<E, ?> r4 = r2.f37339a
            boolean r4 = r4.isEmpty()
            r5 = 10
            if (r4 == 0) goto L1be
            goto L21e
        L1be:
            java.util.Iterator r2 = r2.iterator()
        L1c2:
            r4 = r2
            ci.c$d r4 = (ci.c.d) r4
            boolean r4 = r4.hasNext()
            if (r4 == 0) goto L21e
            r4 = r2
            ci.c$e r4 = (ci.c.e) r4
            java.lang.Object r4 = r4.next()
            D7.s r4 = (D7.s) r4
            boolean r4 = r12.containsKey(r4)
            if (r4 == 0) goto L1c2
            java.util.Set r2 = r1.keySet()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            int r6 = p042bi.p.A(r2, r5)
            int r6 = p042bi.G.n(r6)
            r7 = 16
            if (r6 >= r7) goto L1ed
            r6 = r7
        L1ed:
            r4.<init>(r6)
            ci.e r2 = (p064ci.e) r2
            java.util.Iterator r2 = r2.iterator()
        L1f6:
            r6 = r2
            ci.c$d r6 = (ci.c.d) r6
            boolean r6 = r6.hasNext()
            if (r6 == 0) goto L213
            r6 = r2
            ci.c$e r6 = (ci.c.e) r6
            java.lang.Object r6 = r6.next()
            r7 = r6
            D7.s r7 = (D7.s) r7
            java.lang.Object r7 = r12.get(r7)
            D7.a r7 = (D7.a) r7
            r4.put(r6, r7)
            goto L1f6
        L213:
            D7.l r2 = new D7.l
            r6 = 0
            r2.<init>(r6)
            java.util.LinkedHashMap r2 = D7.m.a(r4, r2)
            goto L288
        L21e:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r4 = r1.f37327j
            int r4 = p042bi.G.n(r4)
            r2.<init>(r4)
            java.util.Set r4 = r1.entrySet()
            ci.d r4 = (p064ci.d) r4
            java.util.Iterator r4 = r4.iterator()
        L233:
            r6 = r4
            ci.c$d r6 = (ci.c.d) r6
            boolean r6 = r6.hasNext()
            if (r6 == 0) goto L267
            r6 = r4
            ci.c$b r6 = (ci.c.b) r6
            java.lang.Object r6 = r6.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            java.lang.Object r6 = r6.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L262
            java.lang.Integer r6 = r6.getDiscNumber()
            if (r6 == 0) goto L262
            int r9 = r6.intValue()
            if (r9 < r11) goto L262
            goto L263
        L262:
            r6 = 0
        L263:
            r2.put(r7, r6)
            goto L233
        L267:
            java.util.Collection r4 = r2.values()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r4 = p042bi.v.Z(r4)
            java.util.List r4 = p042bi.v.U(r4)
            int r4 = r4.size()
            if (r4 > r11) goto L27e
            bi.y r2 = p042bi.y.f36259a
            goto L288
        L27e:
            D7.k r4 = new D7.k
            r6 = 0
            r4.<init>(r6)
            java.util.LinkedHashMap r2 = D7.m.a(r2, r4)
        L288:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Set r1 = r1.entrySet()
            ci.d r1 = (p064ci.d) r1
            java.util.Iterator r1 = r1.iterator()
        L297:
            r6 = r1
            ci.c$d r6 = (ci.c.d) r6
            boolean r6 = r6.hasNext()
            if (r6 == 0) goto L393
            r6 = r1
            ci.c$b r6 = (ci.c.b) r6
            java.lang.Object r6 = r6.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            r14 = r7
            D7.s r14 = (D7.s) r14
            java.lang.Object r6 = r6.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r6.getAttributes()
            if (r7 != 0) goto L2c1
        L2bc:
            r27 = 0
            r13 = 0
            goto L38c
        L2c1:
            java.lang.String r9 = r7.getName()
            if (r9 != 0) goto L2c8
            goto L2bc
        L2c8:
            java.lang.Object r13 = r12.get(r14)
            D7.a r13 = (D7.a) r13
            java.lang.String r15 = r14.f2742a
            java.lang.Long r16 = r6.getPersistentId()
            if (r16 == 0) goto L2e3
            long r17 = r16.longValue()
            r19 = 0
            int r17 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r17 == 0) goto L2e3
            r17 = r16
            goto L2e5
        L2e3:
            r17 = 0
        L2e5:
            if (r13 != 0) goto L2ea
            r27 = 0
            goto L303
        L2ea:
            r27 = 0
            java.lang.String r3 = r13.f2674b
            java.lang.String r10 = ": "
            java.lang.String r3 = r3.concat(r10)
            java.lang.String r3 = Gj.A.V(r9, r3)
            boolean r10 = Gj.A.Q(r3)
            if (r10 != 0) goto L2ff
            goto L301
        L2ff:
            r3 = r27
        L301:
            if (r3 != 0) goto L306
        L303:
            r18 = r9
            goto L308
        L306:
            r18 = r3
        L308:
            java.lang.String r3 = r7.getArtistName()
            if (r3 == 0) goto L32d
            boolean r9 = Gj.A.Q(r3)
            if (r9 != 0) goto L315
            goto L317
        L315:
            r3 = r27
        L317:
            if (r3 == 0) goto L32d
            if (r13 == 0) goto L326
            java.util.List<java.lang.String> r9 = r13.f2677e
            int r9 = r9.size()
            if (r9 <= r11) goto L32d
        L323:
            r19 = r3
            goto L32f
        L326:
            boolean r9 = r3.equals(r8)
            if (r9 != 0) goto L32d
            goto L323
        L32d:
            r19 = r27
        L32f:
            java.lang.Long r21 = r7.getDurationInMillis()
            java.lang.String r3 = r6.getType()
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.MUSIC_VIDEOS
            java.lang.String r9 = r9.getType()
            boolean r22 = kotlin.jvm.internal.l.c(r3, r9)
            int r20 = r6.getContentType()
            boolean r23 = r6.isExplicit()
            boolean r24 = r6.isPopular()
            if (r13 == 0) goto L352
            r25 = r11
            goto L354
        L352:
            r25 = 0
        L354:
            D7.n r16 = new D7.n
            r26 = r16
            r16 = r15
            r15 = r26
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            java.lang.String r3 = r14.f2742a
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L36f
            int r3 = r14.f2743b
            if (r3 != 0) goto L36f
            r16 = r15
            r15 = r11
            goto L372
        L36f:
            r16 = r15
            r15 = 0
        L372:
            java.lang.Object r3 = r2.get(r14)
            r18 = r3
            D7.j r18 = (D7.j) r18
            D7.t$c r3 = new D7.t$c
            java.lang.Integer r6 = r7.getTrackNumber()
            r3.<init>(r6)
            D7.h r13 = new D7.h
            r19 = 0
            r17 = r3
            r13.<init>(r14, r15, r16, r17, r18, r19)
        L38c:
            if (r13 == 0) goto L297
            r4.add(r13)
            goto L297
        L393:
            r27 = 0
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = p042bi.p.A(r4, r5)
            r0.<init>(r1)
            java.util.Iterator r1 = r4.iterator()
            r10 = 0
        L3a3:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3dc
            java.lang.Object r2 = r1.next()
            int r3 = r10 + 1
            if (r10 < 0) goto L3d8
            D7.h r2 = (D7.h) r2
            java.lang.Object r5 = p042bi.v.e0(r3, r4)
            D7.h r5 = (D7.h) r5
            if (r5 == 0) goto L3be
            D7.j r5 = r5.f2695e
            goto L3c0
        L3be:
            r5 = r27
        L3c0:
            if (r5 == 0) goto L3d3
            D7.s r7 = r2.f2691a
            D7.n r9 = r2.f2693c
            D7.t r10 = r2.f2694d
            D7.h r6 = new D7.h
            boolean r8 = r2.f2692b
            D7.j r11 = r2.f2695e
            r12 = 1
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r2 = r6
        L3d3:
            r0.add(r2)
            r10 = r3
            goto L3a3
        L3d8:
            p042bi.o.z()
            throw r27
        L3dc:
            return r0
        L3dd:
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public /* bridge */ /* synthetic */ java.util.List transformToTrackList(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            java.util.List r0 = r0.transformToTrackList(r1)
            return r0
    }
}
