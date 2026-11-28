package com.apple.android.music.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 p2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0003qrsB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00170\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u001f\u0010 \u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0011¢\u0006\u0004\b'\u0010(J\u0015\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\u00020\u00112\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020)¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\u00112\b\u0010;\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0011H\u0002¢\u0006\u0004\bB\u0010(J\u000f\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bC\u0010(J\u000f\u0010D\u001a\u00020\u0011H\u0002¢\u0006\u0004\bD\u0010(J\u0019\u0010E\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bE\u0010AJ9\u0010J\u001a\u00020\u00112\u0016\u0010F\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0017\u0018\u00010\u00162\u0006\u0010H\u001a\u00020G2\b\u0010I\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\bJ\u0010KJ\u0019\u0010L\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bL\u0010AJ\u000f\u0010M\u001a\u00020\u001cH\u0002¢\u0006\u0004\bM\u0010&J\u000f\u0010N\u001a\u00020>H\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020+H\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bR\u0010SJ!\u0010T\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bT\u00101J\u0017\u0010W\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010UH\u0002¢\u0006\u0004\bW\u0010XJ'\u0010Z\u001a\u00020\u00112\u000e\u0010Y\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010U2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bZ\u0010[R$\u0010\\\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R$\u0010^\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u001c\u0010i\u001a\b\u0012\u0004\u0012\u00020)0h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0017\u0010l\u001a\u00020k8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o¨\u0006t"}, d2 = {"Lcom/apple/android/music/search/Search2PageResultsViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getSearchResultsMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "", "selectedFilterIndex", "", "setSelectedFilterIndex", "(I)V", "getSelectedFilterIndex", "()I", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "getSearchResultsPageLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$c;", "getParsedEntitiesLiveData", "", "searchTerm", "LDa/a$a;", "searchType", "performSearch", "(Ljava/lang/String;LDa/a$a;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "getPageUrl", "()Ljava/lang/String;", "refreshSearchResultsData", "()V", "Lz9/f;", "searchSectionType", "", "isSearchSectionFetched", "(Lz9/f;)Z", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "searchResponse", "fetchEntities", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lz9/f;)V", "getCacheEntities", "(Lz9/f;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "e", "searchSection", "removeItemForSearchSection", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;Lz9/f;)V", "registerSearchResultsListener", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "meta", "setSearchResultsMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "response", "maybeUpdateLocalCache", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", "notifySearchCachedResponse", "notifyLoading", "notifyError", "notifyResults", "liveData", "Lcom/apple/android/music/common/U0;", "state", "payload", "postToLiveData", "(Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/common/U0;Lcom/apple/android/music/search/Search2PageResultsViewModel$d;)V", "mergeLibraryTvEpisodesToTvMoviesFilter", "getStoreConfigLanguage", "getCachedSearchResultsResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "isSearchResultsCacheResponseExist", "()Z", "addFetchedSection", "(Lz9/f;)V", "notifyFetchedEntitiesResults", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSharedPlaylists", "()Ljava/util/List;", "parsedEntities", "cacheEntities", "(Ljava/util/List;Lz9/f;)V", "pageResultsLiveData", "Landroidx/lifecycle/MutableLiveData;", "parsedEntitiesLiveData", "searchResultsMeta", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "I", "storeFrontID", "Ljava/lang/String;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "appSearchResultsResponse", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "appSearchSocialProfilesResultsResponse", "", "fetchedSearchSectionsSet", "Ljava/util/Set;", "LNj/D;", "searchErrorHandler", "LNj/D;", "getSearchErrorHandler", "()LNj/D;", "Companion", "d", "c", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2PageResultsViewModel extends com.apple.android.music.search.Search2ViewModel<com.apple.android.music.search.Search2PageResultsViewModel.d> {
    public static final int $stable = 8;
    public static final com.apple.android.music.search.Search2PageResultsViewModel.b Companion = null;
    private static final java.lang.String TAG = "Search2PageResultsViewModel";
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse appSearchResultsResponse;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse appSearchSocialProfilesResultsResponse;
    private java.util.Set<? extends p515z9.f> fetchedSearchSectionsSet;
    private androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel.d>> pageResultsLiveData;
    private androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel.c>> parsedEntitiesLiveData;
    private final Nj.D searchErrorHandler;
    private com.apple.android.music.mediaapi.models.internals.Meta searchResultsMeta;
    private int selectedFilterIndex;
    private java.lang.String storeFrontID;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2PageResultsViewModel$1", f = "Search2PageResultsViewModel.kt", l = {69}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.Search2PageResultsViewModel f48809b;

        public a(com.apple.android.music.search.Search2PageResultsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.search.Search2PageResultsViewModel.a> r2) {
                r0 = this;
                r0.f48809b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.search.Search2PageResultsViewModel$a r1 = new com.apple.android.music.search.Search2PageResultsViewModel$a
                com.apple.android.music.search.Search2PageResultsViewModel r0 = r0.f48809b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.search.Search2PageResultsViewModel$a r0 = (com.apple.android.music.search.Search2PageResultsViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48808a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f48808a = r2
                com.apple.android.music.search.Search2PageResultsViewModel r4 = r3.f48809b
                java.lang.Object r3 = com.apple.android.music.search.Search2PageResultsViewModel.access$registerSearchResultsListener(r4, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse f48810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p515z9.f f48811b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse f48812a;

        public d() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public d(com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r1) {
                r0 = this;
                r0.<init>()
                r0.f48812a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48813a = null;

        static {
                z9.f[] r0 = p515z9.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                z9.f r1 = p515z9.f.PROFILES     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                z9.f r1 = p515z9.f.TOP_RESULTS     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                z9.f r1 = p515z9.f.ARTISTS     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                z9.f r1 = p515z9.f.ALBUMS     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                z9.f r1 = p515z9.f.SONGS     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                z9.f r1 = p515z9.f.PLAYLISTS     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                z9.f r1 = p515z9.f.RADIO_EPISODES     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                z9.f r1 = p515z9.f.STATIONS     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                z9.f r1 = p515z9.f.MUSIC_VIDEOS     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                z9.f r1 = p515z9.f.VIDEO_EXTRAS     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                z9.f r1 = p515z9.f.RADIO_SHOWS     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                z9.f r1 = p515z9.f.RECORD_LABELS     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                z9.f r1 = p515z9.f.CURATORS     // Catch: java.lang.NoSuchFieldError -> L82
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L82
                r2 = 13
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L82
            L82:
                z9.f r1 = p515z9.f.CATEGORIES     // Catch: java.lang.NoSuchFieldError -> L8c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8c
                r2 = 14
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L8c
            L8c:
                com.apple.android.music.search.Search2PageResultsViewModel.e.f48813a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2PageResultsViewModel$fetchEntities$1", f = "Search2PageResultsViewModel.kt", l = {360}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p515z9.f f48815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse f48816c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.Search2PageResultsViewModel f48817d;

        public f(p515z9.f r1, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r2, com.apple.android.music.search.Search2PageResultsViewModel r3, kotlin.coroutines.Continuation<? super com.apple.android.music.search.Search2PageResultsViewModel.f> r4) {
                r0 = this;
                r0.f48815b = r1
                r0.f48816c = r2
                r0.f48817d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.search.Search2PageResultsViewModel$f r3 = new com.apple.android.music.search.Search2PageResultsViewModel$f
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r2.f48816c
                com.apple.android.music.search.Search2PageResultsViewModel r1 = r2.f48817d
                z9.f r2 = r2.f48815b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.search.Search2PageResultsViewModel$f r0 = (com.apple.android.music.search.Search2PageResultsViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f48814a
                com.apple.android.music.search.Search2PageResultsViewModel r2 = r9.f48817d
                z9.f r3 = r9.f48815b
                r4 = 1
                r5 = 0
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r6 = r9.f48816c
                if (r1 == 0) goto L1d
                if (r1 != r4) goto L15
                p020ai.r.b(r10)
                goto L88
            L15:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1d:
                p020ai.r.b(r10)
                com.apple.android.music.search.Search2PageResultsViewModel.access$getTAG$cp()
                java.util.Objects.toString(r3)
                if (r6 == 0) goto L2d
                java.util.List r10 = r6.getData()
                goto L2e
            L2d:
                r10 = r5
            L2e:
                r1 = r10
                java.util.Collection r1 = (java.util.Collection) r1
                if (r1 == 0) goto Lf0
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L3b
                goto Lf0
            L3b:
                r1 = r10
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                java.util.Iterator r1 = r1.iterator()
            L47:
                boolean r8 = r1.hasNext()
                if (r8 == 0) goto L5d
                java.lang.Object r8 = r1.next()
                com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
                java.lang.String r8 = r8.getId()
                if (r8 == 0) goto L47
                r7.add(r8)
                goto L47
            L5d:
                java.lang.Object r10 = p042bi.v.d0(r10)
                com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
                if (r10 == 0) goto L6a
                java.lang.String r10 = r10.getType()
                goto L6b
            L6a:
                r10 = r5
            L6b:
                com.apple.android.music.search.Search2PageResultsViewModel.access$getTAG$cp()
                if (r10 == 0) goto Le0
                int r1 = r10.length()
                if (r1 != 0) goto L77
                goto Le0
            L77:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
                java.lang.Object r8 = Ia.g.f7576d
                r9.f48814a = r4
                java.lang.Object r10 = r1.getEntitiesWithIds(r10, r7, r8, r9)
                if (r10 != r0) goto L88
                return r0
            L88:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
                com.apple.android.music.search.Search2PageResultsViewModel.access$getTAG$cp()
                java.util.Objects.toString(r3)
                java.util.Objects.toString(r10)
                if (r10 == 0) goto L9a
                com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r10.getData()
                goto L9b
            L9a:
                r9 = r5
            L9b:
                if (r9 == 0) goto Lb0
                int r9 = r9.length
                if (r9 != 0) goto La1
                goto Lb0
            La1:
                com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r10.getData()
                if (r9 == 0) goto Lac
                java.util.List r9 = p042bi.n.m0(r9)
                goto Lad
            Lac:
                r9 = r5
            Lad:
                r6.setData(r9)
            Lb0:
                z9.f r9 = p515z9.f.PLAYLISTS
                if (r3 != r9) goto Ld0
                java.util.List r9 = com.apple.android.music.search.Search2PageResultsViewModel.access$getSharedPlaylists(r2)
                if (r9 == 0) goto Ld0
                java.util.List r10 = r6.getData()
                if (r10 == 0) goto Lc6
                java.util.Collection r10 = (java.util.Collection) r10
                java.util.ArrayList r5 = p042bi.v.O0(r10)
            Lc6:
                if (r5 == 0) goto Lcd
                java.util.Collection r9 = (java.util.Collection) r9
                r5.addAll(r9)
            Lcd:
                r6.setData(r5)
            Ld0:
                java.util.List r9 = r6.getData()
                com.apple.android.music.search.Search2PageResultsViewModel.access$cacheEntities(r2, r9, r3)
                com.apple.android.music.search.Search2PageResultsViewModel.access$notifyFetchedEntitiesResults(r2, r6, r3)
                com.apple.android.music.search.Search2PageResultsViewModel.access$addFetchedSection(r2, r3)
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            Le0:
                com.apple.android.music.search.Search2PageResultsViewModel.access$getTAG$cp()
                java.util.List r9 = r6.getData()
                com.apple.android.music.search.Search2PageResultsViewModel.access$cacheEntities(r2, r9, r3)
                com.apple.android.music.search.Search2PageResultsViewModel.access$notifyFetchedEntitiesResults(r2, r6, r3)
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            Lf0:
                com.apple.android.music.search.Search2PageResultsViewModel.access$getTAG$cp()
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2PageResultsViewModel$performSearch$2", f = "Search2PageResultsViewModel.kt", l = {192}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.search.Search2PageResultsViewModel f48818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.Search2PageResultsViewModel f48820c;

        public g(com.apple.android.music.search.Search2PageResultsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.search.Search2PageResultsViewModel.g> r2) {
                r0 = this;
                r0.f48820c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.search.Search2PageResultsViewModel$g r1 = new com.apple.android.music.search.Search2PageResultsViewModel$g
                com.apple.android.music.search.Search2PageResultsViewModel r0 = r0.f48820c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.search.Search2PageResultsViewModel$g r0 = (com.apple.android.music.search.Search2PageResultsViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48819b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                com.apple.android.music.search.Search2PageResultsViewModel r3 = r3.f48818a
                p020ai.r.b(r4)
                goto L2e
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L17:
                p020ai.r.b(r4)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r4 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                w9.a r4 = r4.getMediaApi()
                com.apple.android.music.search.Search2PageResultsViewModel r1 = r3.f48820c
                r3.f48818a = r1
                r3.f48819b = r2
                java.lang.Object r4 = r4.f0(r3)
                if (r4 != r0) goto L2d
                return r0
            L2d:
                r3 = r1
            L2e:
                java.lang.String r4 = (java.lang.String) r4
                com.apple.android.music.search.Search2PageResultsViewModel.access$setStoreFrontID$p(r3, r4)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2PageResultsViewModel$refreshSearchResultsData$1", f = "Search2PageResultsViewModel.kt", l = {303}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.lifecycle.MutableLiveData f48821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.Search2PageResultsViewModel f48823c;

        public h(com.apple.android.music.search.Search2PageResultsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.search.Search2PageResultsViewModel.h> r2) {
                r0 = this;
                r0.f48823c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.search.Search2PageResultsViewModel$h r1 = new com.apple.android.music.search.Search2PageResultsViewModel$h
                com.apple.android.music.search.Search2PageResultsViewModel r0 = r0.f48823c
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.search.Search2PageResultsViewModel$h r0 = (com.apple.android.music.search.Search2PageResultsViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f48822b
                com.apple.android.music.search.Search2PageResultsViewModel r2 = r7.f48823c
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                androidx.lifecycle.MutableLiveData r7 = r7.f48821a
                p020ai.r.b(r8)
                goto L47
            L11:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L19:
                p020ai.r.b(r8)
                boolean r8 = com.apple.android.music.search.Search2PageResultsViewModel.access$isSearchResultsCacheResponseExist(r2)
                if (r8 == 0) goto L60
                com.apple.android.music.search.Search2PageResultsViewModel.access$getTAG$cp()
                r2.getLastSearchedTerm()
                r2.getLastSearchedTerm()
                androidx.lifecycle.MutableLiveData r8 = com.apple.android.music.search.Search2PageResultsViewModel.access$getPageResultsLiveData$p(r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1 = com.apple.android.music.search.Search2PageResultsViewModel.access$getCachedSearchResultsResponse(r2)
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r4 = com.apple.android.music.mediaapi.repository.Search2Utils.Companion
                u3.a r5 = androidx.lifecycle.c0.a(r2)
                r7.f48821a = r8
                r7.f48822b = r3
                java.lang.Object r7 = r4.mergeStoreResultsWithLibrary(r1, r5, r7)
                if (r7 != r0) goto L44
                return r0
            L44:
                r6 = r8
                r8 = r7
                r7 = r6
            L47:
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r8
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.CACHED
                com.apple.android.music.search.Search2PageResultsViewModel$d r1 = new com.apple.android.music.search.Search2PageResultsViewModel$d
                com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r3 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse
                if (r8 == 0) goto L56
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r8 = r8.getResults()
                goto L57
            L56:
                r8 = 0
            L57:
                r3.<init>(r8)
                r1.<init>(r3)
                com.apple.android.music.search.Search2PageResultsViewModel.access$postToLiveData(r2, r7, r0, r1)
            L60:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search.Search2PageResultsViewModel", f = "Search2PageResultsViewModel.kt", l = {74}, m = "registerSearchResultsListener")
    public static final class i extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.Search2PageResultsViewModel f48825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48826c;

        public i(com.apple.android.music.search.Search2PageResultsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.search.Search2PageResultsViewModel.i> r2) {
                r0 = this;
                r0.f48825b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f48824a = r2
                int r2 = r1.f48826c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f48826c = r2
                com.apple.android.music.search.Search2PageResultsViewModel r2 = r1.f48825b
                java.lang.Object r1 = com.apple.android.music.search.Search2PageResultsViewModel.access$registerSearchResultsListener(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.Search2PageResultsViewModel f48827a;

        public j(com.apple.android.music.search.Search2PageResultsViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f48827a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r2
                com.apple.android.music.search.Search2PageResultsViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r3 = r2.getSearchSessionType()
                z9.f r0 = r2.getSearchSectionType()
                java.util.Objects.toString(r3)
                java.util.Objects.toString(r0)
                com.apple.android.music.search.Search2PageResultsViewModel r1 = r1.f48827a
                r3 = 0
                r1.setForceRequery(r3)
                com.apple.android.music.mediaapi.models.Error r3 = r2.getError()
                if (r3 == 0) goto L23
                com.apple.android.music.search.Search2PageResultsViewModel.access$notifyError(r1)
                goto L29
            L23:
                com.apple.android.music.search.Search2PageResultsViewModel.access$maybeUpdateLocalCache(r1, r2)
                com.apple.android.music.search.Search2PageResultsViewModel.access$notifyResults(r1, r2)
            L29:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.search.Search2PageResultsViewModel.access$getTAG$cp()
                return
        }
    }

    static {
            com.apple.android.music.search.Search2PageResultsViewModel$b r0 = new com.apple.android.music.search.Search2PageResultsViewModel$b
            r0.<init>()
            com.apple.android.music.search.Search2PageResultsViewModel.Companion = r0
            return
    }

    public Search2PageResultsViewModel(com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5) {
            r1 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>(r2, r3, r4, r5)
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.pageResultsLiveData = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            r2.<init>()
            r1.parsedEntitiesLiveData = r2
            r2 = -1
            r1.selectedFilterIndex = r2
            z9.f r2 = p515z9.f.TOP_RESULTS
            z9.f r3 = p515z9.f.PROFILES
            z9.f[] r2 = new p515z9.f[]{r2, r3}
            java.util.Set r2 = p042bi.L.t(r2)
            r1.fetchedSearchSectionsSet = r2
            u3.a r2 = androidx.lifecycle.c0.a(r1)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            com.apple.android.music.search.Search2PageResultsViewModel$a r4 = new com.apple.android.music.search.Search2PageResultsViewModel$a
            r5 = 0
            r4.<init>(r1, r5)
            r0 = 2
            Nj.C1699g.c(r2, r3, r5, r4, r0)
            Nj.D$a r2 = Nj.D.a.f13561a
            com.apple.android.music.search.Search2PageResultsViewModel$k r3 = new com.apple.android.music.search.Search2PageResultsViewModel$k
            r3.<init>(r2)
            r1.searchErrorHandler = r3
            return
    }

    public static final /* synthetic */ void access$addFetchedSection(com.apple.android.music.search.Search2PageResultsViewModel r0, p515z9.f r1) {
            r0.addFetchedSection(r1)
            return
    }

    public static final /* synthetic */ void access$cacheEntities(com.apple.android.music.search.Search2PageResultsViewModel r0, java.util.List r1, p515z9.f r2) {
            r0.cacheEntities(r1, r2)
            return
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse access$getCachedSearchResultsResponse(com.apple.android.music.search.Search2PageResultsViewModel r0) {
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r0 = r0.getCachedSearchResultsResponse()
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getPageResultsLiveData$p(com.apple.android.music.search.Search2PageResultsViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel$d>> r0 = r0.pageResultsLiveData
            return r0
    }

    public static final /* synthetic */ java.util.List access$getSharedPlaylists(com.apple.android.music.search.Search2PageResultsViewModel r0) {
            java.util.List r0 = r0.getSharedPlaylists()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.search.Search2PageResultsViewModel.TAG
            return r0
    }

    public static final /* synthetic */ boolean access$isSearchResultsCacheResponseExist(com.apple.android.music.search.Search2PageResultsViewModel r0) {
            boolean r0 = r0.isSearchResultsCacheResponseExist()
            return r0
    }

    public static final /* synthetic */ void access$maybeUpdateLocalCache(com.apple.android.music.search.Search2PageResultsViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1) {
            r0.maybeUpdateLocalCache(r1)
            return
    }

    public static final /* synthetic */ void access$notifyError(com.apple.android.music.search.Search2PageResultsViewModel r0) {
            r0.notifyError()
            return
    }

    public static final /* synthetic */ void access$notifyFetchedEntitiesResults(com.apple.android.music.search.Search2PageResultsViewModel r0, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1, p515z9.f r2) {
            r0.notifyFetchedEntitiesResults(r1, r2)
            return
    }

    public static final /* synthetic */ void access$notifyResults(com.apple.android.music.search.Search2PageResultsViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1) {
            r0.notifyResults(r1)
            return
    }

    public static final /* synthetic */ void access$postToLiveData(com.apple.android.music.search.Search2PageResultsViewModel r0, androidx.lifecycle.MutableLiveData r1, com.apple.android.music.common.U0 r2, com.apple.android.music.search.Search2PageResultsViewModel.d r3) {
            r0.postToLiveData(r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.lang.Object access$registerSearchResultsListener(com.apple.android.music.search.Search2PageResultsViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.registerSearchResultsListener(r1)
            return r0
    }

    public static final /* synthetic */ void access$setStoreFrontID$p(com.apple.android.music.search.Search2PageResultsViewModel r0, java.lang.String r1) {
            r0.storeFrontID = r1
            return
    }

    private final void addFetchedSection(p515z9.f r2) {
            r1 = this;
            java.util.Set<? extends z9.f> r0 = r1.fetchedSearchSectionsSet
            java.util.LinkedHashSet r0 = p042bi.L.v(r0, r2)
            r1.fetchedSearchSectionsSet = r0
            java.util.Objects.toString(r2)
            java.util.Objects.toString(r0)
            return
    }

    public static /* synthetic */ boolean c(p042bi.C3140d r0, java.lang.Object r1) {
            boolean r0 = removeItemForSearchSection$lambda$5$lambda$4(r0, r1)
            return r0
    }

    private final void cacheEntities(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3, p515z9.f r4) {
            r2 = this;
            int[] r0 = com.apple.android.music.search.Search2PageResultsViewModel.e.f48813a
            int r1 = r4.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto Lc5;
                case 2: goto Lb7;
                case 3: goto La9;
                case 4: goto L9b;
                case 5: goto L8d;
                case 6: goto L7f;
                case 7: goto L71;
                case 8: goto L63;
                case 9: goto L55;
                case 10: goto L47;
                case 11: goto L39;
                case 12: goto L2b;
                case 13: goto L1d;
                case 14: goto Lf;
                default: goto Lb;
            }
        Lb:
            r4.toString()
            return
        Lf:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getCategory()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        L1d:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getCurator()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        L2b:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getRecord_label()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        L39:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getRadio_show()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        L47:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getVideo_extra()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        L55:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getMusic_video()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        L63:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getStation()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        L71:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getRadio_episode()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        L7f:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getPlaylist()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        L8d:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getSong()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        L9b:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getAlbum()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        La9:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getArtist()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        Lb7:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getTop()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
            return
        Lc5:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto Ld2
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getProfile()
            if (r2 == 0) goto Ld2
            r2.setData(r3)
        Ld2:
            return
    }

    public static /* synthetic */ boolean d(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            boolean r0 = removeItemForSearchSection$lambda$5$lambda$3(r0, r1)
            return r0
    }

    private final com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse getCachedSearchResultsResponse() {
            r2 = this;
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r0 = new com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse
            r0.<init>()
            java.lang.String r1 = r2.getLastSearchedTerm()
            r0.setSearchTerm(r1)
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.CATALOGUE
            r0.setSearchSessionType(r1)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            r0.setResults(r2)
            return r0
    }

    private final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getSharedPlaylists() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r0.appSearchResultsResponse
            if (r0 == 0) goto Lf
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.getShared_playlist()
            if (r0 == 0) goto Lf
            java.util.List r0 = r0.getData()
            return r0
        Lf:
            r0 = 0
            return r0
    }

    private final java.lang.String getStoreConfigLanguage() {
            r0 = this;
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            java.lang.String r0 = r0.storeFrontLanguageOrDefault()
            return r0
    }

    private final boolean isSearchResultsCacheResponseExist() {
            r1 = this;
            java.lang.String r0 = r1.getLastSearchedTerm()
            if (r0 == 0) goto L13
            int r0 = r0.length()
            if (r0 != 0) goto Ld
            goto L13
        Ld:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r1.appSearchResultsResponse
            if (r1 == 0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    private final void maybeUpdateLocalCache(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L8
            z9.f r1 = r4.getSearchSectionType()
            goto L9
        L8:
            r1 = r0
        L9:
            if (r1 != 0) goto Ld
            r1 = -1
            goto L15
        Ld:
            int[] r2 = com.apple.android.music.search.Search2PageResultsViewModel.e.f48813a
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L15:
            r2 = 1
            if (r1 != r2) goto L26
            java.lang.String r0 = r4.getSearchTerm()
            r3.setLastSocialProfiletSearchTerm(r0)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r4 = r4.getResults()
            r3.appSearchSocialProfilesResultsResponse = r4
            return
        L26:
            if (r4 == 0) goto L2d
            com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r1 = r4.getSearchSessionCatalogueType()
            goto L2e
        L2d:
            r1 = r0
        L2e:
            com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r2 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.LOADMOREWITH
            if (r1 == r2) goto L45
            if (r4 == 0) goto L39
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r4.getResults()
            goto L3a
        L39:
            r1 = r0
        L3a:
            r3.appSearchResultsResponse = r1
            if (r4 == 0) goto L42
            java.lang.String r0 = r4.getSearchTerm()
        L42:
            r3.setLastHintSearchTerm(r0)
        L45:
            return
    }

    private final void mergeLibraryTvEpisodesToTvMoviesFilter(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L14
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r3.getResults()
            if (r0 == 0) goto L14
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.getEpisode()
            if (r0 == 0) goto L14
            java.util.List r0 = r0.getData()
            goto L15
        L14:
            r0 = r2
        L15:
            if (r0 == 0) goto L75
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r3.getResults()
            if (r1 == 0) goto L28
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getTv_movies()
            if (r1 == 0) goto L28
            java.util.List r1 = r1.getData()
            goto L29
        L28:
            r1 = r2
        L29:
            if (r1 == 0) goto L62
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r3.getResults()
            if (r1 == 0) goto L44
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getTv_movies()
            if (r1 == 0) goto L44
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto L44
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = p042bi.v.Q0(r1)
            goto L45
        L44:
            r1 = r2
        L45:
            if (r1 == 0) goto L4c
            java.util.Collection r0 = (java.util.Collection) r0
            r1.addAll(r0)
        L4c:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r3 = r3.getResults()
            if (r3 == 0) goto L75
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r3 = r3.getTv_movies()
            if (r3 == 0) goto L75
            if (r1 == 0) goto L5e
            java.util.ArrayList r2 = p042bi.v.O0(r1)
        L5e:
            r3.setData(r2)
            return
        L62:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r3.getResults()
            if (r0 == 0) goto L75
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r3 = r3.getResults()
            if (r3 == 0) goto L72
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r3.getEpisode()
        L72:
            r0.setTv_movies(r2)
        L75:
            return
    }

    private final void notifyError() {
            r3 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel$d>> r0 = r3.pageResultsLiveData
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            r2 = 0
            r3.postToLiveData(r0, r1, r2)
            return
    }

    private final void notifyFetchedEntitiesResults(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r3, p515z9.f r4) {
            r2 = this;
            com.apple.android.music.search.Search2PageResultsViewModel$c r0 = new com.apple.android.music.search.Search2PageResultsViewModel$c
            java.lang.String r1 = "searchSectionType"
            kotlin.jvm.internal.l.g(r4, r1)
            r0.<init>()
            r0.f48810a = r3
            r0.f48811b = r4
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel$c>> r2 = r2.parsedEntitiesLiveData
            com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r4 = com.apple.android.music.common.U0.SUCCESS
            r1 = 0
            r3.<init>(r4, r0, r1)
            r2.postValue(r3)
            return
    }

    private final void notifyLoading() {
            r4 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel$d>> r0 = r4.pageResultsLiveData
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.LOADING
            com.apple.android.music.search.Search2PageResultsViewModel$d r2 = new com.apple.android.music.search.Search2PageResultsViewModel$d
            r3 = 0
            r2.<init>(r3)
            r4.postToLiveData(r0, r1, r2)
            return
    }

    private final void notifyResults(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r6) {
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L8
            z9.f r1 = r6.getSearchSectionType()
            goto L9
        L8:
            r1 = r0
        L9:
            java.util.Objects.toString(r1)
            if (r6 == 0) goto L50
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r6.getResults()
            if (r1 == 0) goto L50
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getShared_top()
            if (r1 == 0) goto L50
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto L50
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r6.getResults()
            if (r2 == 0) goto L39
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getTop()
            if (r2 == 0) goto L39
            java.util.List r2 = r2.getData()
            if (r2 == 0) goto L39
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.ArrayList r2 = p042bi.v.O0(r2)
            goto L3a
        L39:
            r2 = r0
        L3a:
            if (r2 == 0) goto L41
            java.util.Collection r1 = (java.util.Collection) r1
            r2.addAll(r1)
        L41:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r6.getResults()
            if (r1 == 0) goto L50
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r1.getTop()
            if (r1 == 0) goto L50
            r1.setData(r2)
        L50:
            if (r6 == 0) goto L57
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r6.getMeta()
            goto L58
        L57:
            r1 = r0
        L58:
            r5.setSearchResultsMeta(r1)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel$d>> r1 = r5.pageResultsLiveData
            if (r6 == 0) goto L64
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r2 = r6.getSearchSessionType()
            goto L65
        L64:
            r2 = r0
        L65:
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r3 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LIBRARY
            if (r2 != r3) goto L89
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r6.getResults()
            if (r2 == 0) goto L7a
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getEpisode()
            if (r2 == 0) goto L7a
            java.util.List r2 = r2.getData()
            goto L7b
        L7a:
            r2 = r0
        L7b:
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L89
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L86
            goto L89
        L86:
            r5.mergeLibraryTvEpisodesToTvMoviesFilter(r6)
        L89:
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
            com.apple.android.music.search.Search2PageResultsViewModel$d r3 = new com.apple.android.music.search.Search2PageResultsViewModel$d
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r4 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse
            if (r6 == 0) goto L95
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r6.getResults()
        L95:
            r4.<init>(r0)
            r3.<init>(r4)
            r5.postToLiveData(r1, r2, r3)
            return
    }

    private final void notifySearchCachedResponse() {
            r5 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel$d>> r0 = r5.pageResultsLiveData
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.CACHED
            com.apple.android.music.search.Search2PageResultsViewModel$d r2 = new com.apple.android.music.search.Search2PageResultsViewModel$d
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r3 = new com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r4 = r5.appSearchResultsResponse
            r3.<init>(r4)
            r2.<init>(r3)
            r5.postToLiveData(r0, r1, r2)
            return
    }

    private final void postToLiveData(androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel.d>> r2, com.apple.android.music.common.U0 r3, com.apple.android.music.search.Search2PageResultsViewModel.d r4) {
            r1 = this;
            if (r2 == 0) goto Lb
            com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
            r0 = 0
            r1.<init>(r3, r4, r0)
            r2.postValue(r1)
        Lb:
            return
    }

    private final java.lang.Object registerSearchResultsListener(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.search.Search2PageResultsViewModel.i
            if (r0 == 0) goto L13
            r0 = r5
            com.apple.android.music.search.Search2PageResultsViewModel$i r0 = (com.apple.android.music.search.Search2PageResultsViewModel.i) r0
            int r1 = r0.f48826c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48826c = r1
            goto L18
        L13:
            com.apple.android.music.search.Search2PageResultsViewModel$i r0 = new com.apple.android.music.search.Search2PageResultsViewModel$i
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f48824a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f48826c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            p020ai.r.b(r5)
            goto L4c
        L2f:
            p020ai.r.b(r5)
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r5 = r4.getSearchSession()
            if (r5 == 0) goto L52
            Qj.n0 r5 = r5.searchResultsResponseSharedFlow()
            if (r5 == 0) goto L52
            com.apple.android.music.search.Search2PageResultsViewModel$j r2 = new com.apple.android.music.search.Search2PageResultsViewModel$j
            r2.<init>(r4)
            r0.f48826c = r3
            java.lang.Object r4 = r5.collect(r2, r0)
            if (r4 != r1) goto L4c
            return r1
        L4c:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
        L52:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    private static final boolean removeItemForSearchSection$lambda$5$lambda$3(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = r2.getId()
            java.lang.String r1 = r1.f3287a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            return r1
    }

    private static final boolean removeItemForSearchSection$lambda$5$lambda$4(p308oi.l r0, java.lang.Object r1) {
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final void setSearchResultsMeta(com.apple.android.music.mediaapi.models.internals.Meta r1) {
            r0 = this;
            r0.searchResultsMeta = r1
            return
    }

    public final void fetchEntities(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r5, p515z9.f r6) {
            r4 = this;
            java.lang.String r0 = "searchSectionType"
            kotlin.jvm.internal.l.g(r6, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r4.searchErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.search.Search2PageResultsViewModel$f r2 = new com.apple.android.music.search.Search2PageResultsViewModel$f
            r3 = 0
            r2.<init>(r6, r5, r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getCacheEntities(p515z9.f r3) {
            r2 = this;
            java.lang.String r0 = "searchSectionType"
            kotlin.jvm.internal.l.g(r3, r0)
            int[] r0 = com.apple.android.music.search.Search2PageResultsViewModel.e.f48813a
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 0
            switch(r0) {
                case 1: goto L97;
                case 2: goto L8d;
                case 3: goto L83;
                case 4: goto L79;
                case 5: goto L6f;
                case 6: goto L65;
                case 7: goto L5b;
                case 8: goto L51;
                case 9: goto L47;
                case 10: goto L3d;
                case 11: goto L33;
                case 12: goto L29;
                case 13: goto L1f;
                case 14: goto L15;
                default: goto L11;
            }
        L11:
            r3.toString()
            return r1
        L15:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L1e
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getCategory()
            return r2
        L1e:
            return r1
        L1f:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L28
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getCurator()
            return r2
        L28:
            return r1
        L29:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L32
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getRecord_label()
            return r2
        L32:
            return r1
        L33:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L3c
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getRadio_show()
            return r2
        L3c:
            return r1
        L3d:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L46
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getVideo_extra()
            return r2
        L46:
            return r1
        L47:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L50
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getMusic_video()
            return r2
        L50:
            return r1
        L51:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L5a
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getStation()
            return r2
        L5a:
            return r1
        L5b:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L64
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getRadio_episode()
            return r2
        L64:
            return r1
        L65:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L6e
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getPlaylist()
            return r2
        L6e:
            return r1
        L6f:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L78
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getSong()
            return r2
        L78:
            return r1
        L79:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L82
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getAlbum()
            return r2
        L82:
            return r1
        L83:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L8c
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getArtist()
            return r2
        L8c:
            return r1
        L8d:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto L96
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getTop()
            return r2
        L96:
            return r1
        L97:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r2 = r2.appSearchResultsResponse
            if (r2 == 0) goto La0
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r2 = r2.getProfile()
            return r2
        La0:
            return r1
    }

    public final java.lang.String getPageUrl() {
            r5 = this;
            java.lang.String r0 = r5.getLastSearchedTerm()
            if (r0 == 0) goto L7b
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L12
            java.lang.String r0 = r0.getMediaApiDefaultDomain()
            if (r0 != 0) goto L14
        L12:
            java.lang.String r0 = "amp-api.music.apple.com"
        L14:
            java.lang.String r1 = r5.storeFrontID
            java.lang.String r2 = "/v1/catalog/"
            java.lang.String r3 = "/search"
            java.lang.String r1 = F9.j.c(r2, r1, r3)
            java.lang.Object r2 = Ia.g.f7574b
            java.util.LinkedHashMap r2 = p042bi.H.B(r2)
            java.lang.String r3 = "l"
            java.lang.String r4 = r5.getStoreConfigLanguage()
            r2.put(r3, r4)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r0 = r0.buildUpon()
            java.lang.String r1 = "term"
            java.lang.String r5 = r5.getLastSearchedTerm()
            android.net.Uri$Builder r5 = r0.appendQueryParameter(r1, r5)
            java.util.Set r0 = r2.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L56:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L72
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r5.appendQueryParameter(r2, r1)
            goto L56
        L72:
            android.net.Uri r5 = r5.build()
            java.lang.String r5 = r5.toString()
            return r5
        L7b:
            r5 = 0
            return r5
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel.c>> getParsedEntitiesLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel$c>> r0 = r0.parsedEntitiesLiveData
            return r0
    }

    public final Nj.D getSearchErrorHandler() {
            r0 = this;
            Nj.D r0 = r0.searchErrorHandler
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Meta getSearchResultsMeta() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r0.searchResultsMeta
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel.d>> getSearchResultsPageLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.search.Search2PageResultsViewModel$d>> r0 = r0.pageResultsLiveData
            return r0
    }

    public final int getSelectedFilterIndex() {
            r0 = this;
            int r0 = r0.selectedFilterIndex
            return r0
    }

    public final boolean isSearchSectionFetched(p515z9.f r2) {
            r1 = this;
            java.lang.String r0 = "searchSectionType"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Set<? extends z9.f> r1 = r1.fetchedSearchSectionsSet
            boolean r1 = r1.contains(r2)
            return r1
    }

    public final void performSearch(java.lang.String r8, Da.a.EnumC0030a r9) {
            r7 = this;
            java.lang.String r0 = "searchType"
            kotlin.jvm.internal.l.g(r9, r0)
            if (r8 != 0) goto L9
            goto Lf6
        L9:
            r7.getLastSearchedTerm()
            r7.getForceRequery()
            java.lang.String r0 = r7.getLastSearchedTerm()
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L2a
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r7.appSearchResultsResponse
            if (r0 == 0) goto L2a
            boolean r0 = r7.getForceRequery()
            if (r0 != 0) goto L2a
            r7.getLastSearchedTerm()
            r7.notifySearchCachedResponse()
            return
        L2a:
            Da.a$a r0 = Da.a.EnumC0030a.STORE
            if (r9 != r0) goto L3c
            boolean r0 = r7.canLoadContent()
            if (r0 != 0) goto L3c
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L3c
            goto Lf6
        L3c:
            r7.notifyLoading()
            r7.setLastSearchedTerm(r8)
            Da.a$a r0 = Da.a.EnumC0030a.LIBRARY
            if (r9 != r0) goto L68
            N6.f$a r9 = new N6.f$a
            r9.<init>()
            N6.g$c r0 = N6.g.c.MediaTypeMovie
            r9.b(r0)
            N6.g$c r0 = N6.g.c.MediaTypeTVShow
            r9.b(r0)
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r1 = r7.getSearchSession()
            if (r1 == 0) goto Lf6
            N6.f r3 = new N6.f
            r3.<init>(r9)
            r6 = 0
            r4 = 0
            r5 = 4
            r2 = r8
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession.DefaultImpls.searchLibrary$default(r1, r2, r3, r4, r5, r6)
            return
        L68:
            r2 = r8
            java.lang.Object r8 = Ia.g.f7574b
            java.util.LinkedHashMap r8 = p042bi.H.B(r8)
            java.lang.String r9 = r7.getStoreConfigLanguage()
            java.lang.String r0 = "l"
            r8.put(r0, r9)
            boolean r9 = r7.isAddMusicMode()
            if (r9 == 0) goto L85
            java.lang.String r9 = "types"
            java.lang.String r1 = "artists,albums,songs,playlists,activities,apple-curators,curators,music-movies,music-videos,stations,tv-episodes,tv-shows,editorial-items,record-labels"
            r8.put(r9, r1)
        L85:
            java.lang.Object r9 = Ia.g.f7573a
            java.util.LinkedHashMap r9 = p042bi.H.B(r9)
            java.lang.String r1 = r7.getStoreConfigLanguage()
            r9.put(r0, r1)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            com.apple.android.music.storeapi.model.BagConfig r0 = r0.lastBagConfig()
            if (r0 == 0) goto Ld7
            int r1 = r0.getSearchResultsLimit()
            java.lang.String r3 = "limit"
            if (r1 <= 0) goto Lb3
            int r1 = r0.getSearchResultsLimit()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r8.put(r3, r1)
        Lb3:
            int r1 = r0.getSearchResultsParseCount()
            if (r1 <= 0) goto Lc6
            int r1 = r0.getSearchResultsParseCount()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r4 = "sparseCount"
            r8.put(r4, r1)
        Lc6:
            int r1 = r0.getSearchSocialResultLimit()
            if (r1 <= 0) goto Ld7
            int r0 = r0.getSearchSocialResultLimit()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r9.put(r3, r0)
        Ld7:
            com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r7.getSearchSession()
            if (r0 == 0) goto Le0
            r0.searchStoreWithSocial(r2, r8, r9)
        Le0:
            java.lang.String r8 = r7.storeFrontID
            if (r8 != 0) goto Lf6
            u3.a r8 = androidx.lifecycle.c0.a(r7)
            Xj.c r9 = Nj.Y.f13596a
            Xj.b r9 = Xj.b.f26480b
            com.apple.android.music.search.Search2PageResultsViewModel$g r0 = new com.apple.android.music.search.Search2PageResultsViewModel$g
            r1 = 0
            r0.<init>(r7, r1)
            r7 = 2
            Nj.C1699g.c(r8, r9, r1, r0, r7)
        Lf6:
            return
    }

    public final void refreshSearchResultsData() {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.search.Search2PageResultsViewModel$h r2 = new com.apple.android.music.search.Search2PageResultsViewModel$h
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void removeItemForSearchSection(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r4, p515z9.f r5) {
            r3 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "searchSection"
            kotlin.jvm.internal.l.g(r5, r0)
            r5.toString()
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.getCacheEntities(r5)
            if (r0 == 0) goto L20
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L20
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.ArrayList r0 = p042bi.v.O0(r0)
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 == 0) goto L31
            bi.d r1 = new bi.d
            r2 = 4
            r1.<init>(r4, r2)
            com.apple.android.music.search.b r4 = new com.apple.android.music.search.b
            r4.<init>(r1)
            r0.removeIf(r4)
        L31:
            r3.cacheEntities(r0, r5)
            r3.refreshSearchResultsData()
            return
    }

    @Override // com.apple.android.music.search.Search2ViewModel
    public com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType sessionType() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.CATALOGUE
            return r0
    }

    public final void setSelectedFilterIndex(int r1) {
            r0 = this;
            r0.selectedFilterIndex = r1
            return
    }
}
