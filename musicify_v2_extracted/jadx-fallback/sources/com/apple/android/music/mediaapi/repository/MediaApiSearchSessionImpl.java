package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 f2\u00020\u0001:\u0001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u0018\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001f\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010\"J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b,\u0010+J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b-\u0010+J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0(H\u0016¢\u0006\u0004\b/\u0010+J\u000f\u00100\u001a\u00020\u0012H\u0016¢\u0006\u0004\b0\u0010\"J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u0010\"J\u0017\u00108\u001a\u00020\u00122\u0006\u00107\u001a\u00020.H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00122\u0006\u00107\u001a\u00020)H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00122\u0006\u00107\u001a\u00020)H\u0002¢\u0006\u0004\b<\u0010;J3\u0010:\u001a\u00020\u00122\b\u0010=\u001a\u0004\u0018\u00010)2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b:\u0010>J\u0019\u0010?\u001a\u0002032\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b?\u0010@J+\u0010A\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bA\u0010BR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010JR\u001c\u0010L\u001a\b\u0012\u0004\u0012\u00020#0K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u0014\u0010T\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010JR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020.0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010YR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020.0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010[R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010YR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010[R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010YR\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010[R\u0018\u0010b\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010PR\u0018\u0010c\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010PR\u0018\u0010d\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010PR\u0018\u0010e\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010P¨\u0006g"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "searchSessionType", "Lw9/a;", "mediaApi", "LNj/G;", "scope", "<init>", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;Lw9/a;LNj/G;)V", "", "currentSearchQueryPattern", "()Ljava/lang/String;", "searchTerm", "LN6/g;", "mediaLibraryQueryParams", "Lcom/apple/android/medialibrary/library/MediaLibrary$e;", "entityType", "", "searchLibrary", "(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V", "", "storeQueryParams", "socialQueryParams", "searchStoreWithSocial", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "Lz9/f;", "sectionType", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "catalogueType", "queryParams", "searchCatalogue", "(Ljava/lang/String;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/util/Map;)V", "getRecentlySearched", "()V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "addRecentlySearched", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "clearRecentlySearched", "LQj/n0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "searchRecentlySearchedSharedFlow", "()LQj/n0;", "searchResultsResponseSharedFlow", "searchResultsLoadMoreResponseSharedFlow", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;", "searchResultsHintsResponseSharedFlow", "cancelAllSearches", "", "contentType", "", "queryEntityForContentType", "(I)Z", "postRecentlySearchedValue", "response", "postHintsSearchValue", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V", "postSearchCatalogueResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", "postSearchCatalogueLoadMoreResults", "searchResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V", "getContentTypeToLookInML", "(Ljava/lang/Integer;)Z", "searchCatalogueHints", "(Ljava/lang/String;Ljava/util/Map;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "getSearchSessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "Lw9/a;", "LNj/G;", "getScope", "()LNj/G;", "Ljava/lang/String;", "", "recentlySearchedList", "Ljava/util/List;", "LNj/r0;", "genericStoreJob", "LNj/r0;", "storeHintsJob", "libraryResultsJob", "Ls9/c;", "mediaApiSharedPreferences", "Ls9/c;", "lastSearchedTerm", "LQj/i0;", "recentlySearchedEvents", "LQj/i0;", "recentSearchedSharedFlow", "LQj/n0;", "hintsSearchEvents", "hintsSearchSharedFlow", "searchResultsEvents", "searchResultsSharedFlow", "searchResultsLoadMoreEvents", "searchResultsLoadMoreSharedFlow", "postHintsSearchJob", "postRecentlySearchedJob", "searchResultsJob", "searchResultsLoadMoreJob", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiSearchSessionImpl implements com.apple.android.music.mediaapi.repository.MediaApiSearchSession {
    public static final com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private java.lang.String currentSearchQueryPattern;
    private Nj.InterfaceC1721r0 genericStoreJob;
    private final Qj.i0<com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse> hintsSearchEvents;
    private final Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse> hintsSearchSharedFlow;
    private java.lang.String lastSearchedTerm;
    private Nj.InterfaceC1721r0 libraryResultsJob;
    private final p455w9.InterfaceC6589a mediaApi;
    private final p380s9.c mediaApiSharedPreferences;
    private Nj.InterfaceC1721r0 postHintsSearchJob;
    private Nj.InterfaceC1721r0 postRecentlySearchedJob;
    private final Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> recentSearchedSharedFlow;
    private final Qj.i0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> recentlySearchedEvents;
    private java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> recentlySearchedList;
    private final Nj.G scope;
    private final Qj.i0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultsEvents;
    private Nj.InterfaceC1721r0 searchResultsJob;
    private final Qj.i0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultsLoadMoreEvents;
    private Nj.InterfaceC1721r0 searchResultsLoadMoreJob;
    private final Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultsLoadMoreSharedFlow;
    private final Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultsSharedFlow;
    private final com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType searchSessionType;
    private Nj.InterfaceC1721r0 storeHintsJob;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;", "", "<init>", "()V", "Lcom/apple/android/medialibrary/results/n;", "searchQueryResults", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "transformSearchResultsToMediaApi", "(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    com.apple.android.medialibrary.results.l$a[] r0 = com.apple.android.medialibrary.results.l.a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ITEMS     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ALBUMS     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.PLAYLISTS     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ARTISTS     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.GENRES     // Catch: java.lang.NoSuchFieldError -> L34
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r2 = 5
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.COMPOSERS     // Catch: java.lang.NoSuchFieldError -> L3d
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                    r2 = 6
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
                L3d:
                    com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ENTITIES     // Catch: java.lang.NoSuchFieldError -> L46
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                    r2 = 7
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
                L46:
                    com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.COLLECTION     // Catch: java.lang.NoSuchFieldError -> L50
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                    r2 = 8
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
                L50:
                    com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.Companion.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse transformSearchResultsToMediaApi(com.apple.android.medialibrary.results.n r28) {
                r27 = this;
                r0 = r28
                java.lang.String r1 = "searchQueryResults"
                kotlin.jvm.internal.l.g(r0, r1)
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse
                r1.<init>()
                com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector r2 = r0.f37832b
                r3 = 0
                if (r2 == 0) goto L17
                long r4 = r2.size()
                int r2 = (int) r4
                goto L18
            L17:
                r2 = r3
            L18:
                r4 = r3
            L19:
                if (r4 >= r2) goto L1cd
                com.apple.android.medialibrary.results.l r5 = r0.a(r4)
                if (r5 == 0) goto L1bf
                r6 = 0
                r7 = 6
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = C9.G.p(r5, r3, r6, r7)
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r8 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse
                r13 = 0
                r14 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r15 = 63
                r16 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
                if (r7 == 0) goto L43
                com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r7.getData()
                if (r9 == 0) goto L43
                java.util.List r9 = p242la.C5335f0.d(r9)
                goto L44
            L43:
                r9 = r6
            L44:
                r8.setData(r9)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                r5.getItemCount()
                if (r7 == 0) goto L53
                com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r7.getData()
            L53:
                com.apple.android.medialibrary.results.l$a r9 = r5.f37825a
                java.util.Objects.toString(r9)
                java.util.Objects.toString(r9)
                if (r9 != 0) goto L5f
                r10 = -1
                goto L67
            L5f:
                int[] r10 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.Companion.WhenMappings.$EnumSwitchMapping$0
                int r11 = r9.ordinal()
                r10 = r10[r11]
            L67:
                switch(r10) {
                    case 1: goto L8c;
                    case 2: goto L88;
                    case 3: goto L84;
                    case 4: goto L80;
                    case 5: goto L7c;
                    case 6: goto L78;
                    case 7: goto L74;
                    case 8: goto L70;
                    default: goto L6a;
                }
            L6a:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                java.util.Objects.toString(r9)
            L70:
                r17 = r2
                goto L1bb
            L74:
                r1.setTop(r8)
                goto L70
            L78:
                r1.setComposer(r8)
                goto L70
            L7c:
                r1.setGenre(r8)
                goto L70
            L80:
                r1.setArtist(r8)
                goto L70
            L84:
                r1.setPlaylist(r8)
                goto L70
            L88:
                r1.setAlbum(r8)
                goto L70
            L8c:
                if (r7 == 0) goto L162
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
                if (r7 == 0) goto L162
                int r9 = r7.length
                r10 = r6
                r11 = r10
                r12 = r11
                r13 = r12
                r14 = r13
                r15 = r14
                r16 = r15
            L9d:
                if (r3 >= r9) goto L15f
                r8 = r7[r3]
                int r0 = r8.getContentType()
                r17 = r2
                r2 = 1
                if (r0 == r2) goto L131
                r2 = 2
                if (r0 == r2) goto L10a
                r2 = 27
                if (r0 == r2) goto Le3
                r2 = 30
                if (r0 == r2) goto Lb7
                goto L157
            Lb7:
                if (r12 != 0) goto Ld0
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r18 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse
                r23 = 0
                r24 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r25 = 63
                r26 = 0
                r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26)
                r12 = r18
            Ld0:
                if (r16 != 0) goto Ld7
                java.util.ArrayList r16 = new java.util.ArrayList
                r16.<init>()
            Ld7:
                r0 = r16
                r12.setData(r0)
                r0.add(r8)
                r16 = r0
                goto L157
            Le3:
                if (r11 != 0) goto Lfc
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r18 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse
                r23 = 0
                r24 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r25 = 63
                r26 = 0
                r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26)
                r11 = r18
            Lfc:
                if (r15 != 0) goto L103
                java.util.ArrayList r15 = new java.util.ArrayList
                r15.<init>()
            L103:
                r11.setData(r15)
                r15.add(r8)
                goto L157
            L10a:
                if (r10 != 0) goto L123
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r18 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse
                r23 = 0
                r24 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r25 = 63
                r26 = 0
                r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26)
                r10 = r18
            L123:
                if (r14 != 0) goto L12a
                java.util.ArrayList r14 = new java.util.ArrayList
                r14.<init>()
            L12a:
                r10.setData(r14)
                r14.add(r8)
                goto L157
            L131:
                if (r6 != 0) goto L14a
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r18 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse
                r23 = 0
                r24 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r25 = 63
                r26 = 0
                r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26)
                r6 = r18
            L14a:
                if (r13 != 0) goto L151
                java.util.ArrayList r13 = new java.util.ArrayList
                r13.<init>()
            L151:
                r6.setData(r13)
                r13.add(r8)
            L157:
                int r3 = r3 + 1
                r0 = r28
                r2 = r17
                goto L9d
            L15f:
                r17 = r2
                goto L167
            L162:
                r17 = r2
                r10 = r6
                r11 = r10
                r12 = r11
            L167:
                if (r6 == 0) goto L17c
                java.util.List r0 = r6.getData()
                if (r0 == 0) goto L17c
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                r2 = 1
                r0 = r0 ^ r2
                if (r0 != r2) goto L17c
                r1.setSong(r6)
            L17c:
                if (r10 == 0) goto L191
                java.util.List r0 = r10.getData()
                if (r0 == 0) goto L191
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                r2 = 1
                r0 = r0 ^ r2
                if (r0 != r2) goto L191
                r1.setMusic_video(r10)
            L191:
                if (r11 == 0) goto L1a6
                java.util.List r0 = r11.getData()
                if (r0 == 0) goto L1a6
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                r2 = 1
                r0 = r0 ^ r2
                if (r0 != r2) goto L1a6
                r1.setEpisode(r11)
            L1a6:
                if (r12 == 0) goto L1bb
                java.util.List r0 = r12.getData()
                if (r0 == 0) goto L1bb
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                r2 = 1
                r0 = r0 ^ r2
                if (r0 != r2) goto L1bb
                r1.setTv_movies(r12)
            L1bb:
                r5.release()
                goto L1c4
            L1bf:
                r17 = r2
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
            L1c4:
                int r4 = r4 + 1
                r0 = r28
                r2 = r17
                r3 = 0
                goto L19
            L1cd:
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1", f = "MediaApiSearchSessionImpl.kt", l = {244, 245}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl this$0;

        public AnonymousClass1(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1 r1 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1d
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                p020ai.r.b(r8)
                goto Lbf
            L11:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L19:
                p020ai.r.b(r8)
                goto L83
            L1d:
                p020ai.r.b(r8)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r8 = r7.this$0
                s9.c r1 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApiSharedPreferences$p(r8)
                if (r1 == 0) goto L2d
                java.util.ArrayList r1 = r1.e()
                goto L32
            L2d:
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
            L32:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$setRecentlySearchedList$p(r8, r1)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r8 = r7.this$0
                java.util.List r8 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getRecentlySearchedList$p(r8)
                r8.size()
                java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
                r8.<init>()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1 = r7.this$0
                java.util.List r1 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getRecentlySearchedList$p(r1)
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r4 = r7.this$0
                java.util.Iterator r1 = r1.iterator()
            L54:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L6e
                java.lang.Object r5 = r1.next()
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
                int r6 = r5.getContentType()
                boolean r6 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$queryEntityForContentType(r4, r6)
                if (r6 == 0) goto L54
                r8.add(r5)
                goto L54
            L6e:
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r1 = com.apple.android.music.mediaapi.repository.Search2Utils.Companion
                java.util.ArrayList r8 = p042bi.v.O0(r8)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r4 = r7.this$0
                Nj.G r4 = r4.getScope()
                r7.label = r3
                java.lang.Object r8 = r1.queryEntitiesInLibrary(r8, r4, r7)
                if (r8 != r0) goto L83
                goto Lbe
            L83:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1 = r7.this$0
                java.util.List r1 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getRecentlySearchedList$p(r1)
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r3)
                java.lang.Integer r3 = new java.lang.Integer
                r3.<init>(r2)
                java.lang.Integer[] r3 = new java.lang.Integer[]{r4, r3}
                java.util.Set r3 = p042bi.n.q0(r3)
                r7.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
                r2.<init>()
                if (r1 == 0) goto Lb2
                java.util.Collection r1 = (java.util.Collection) r1
                r4 = 0
                com.apple.android.music.mediaapi.models.MediaEntity[] r4 = new com.apple.android.music.mediaapi.models.MediaEntity[r4]
                java.lang.Object[] r1 = r1.toArray(r4)
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r1
                goto Lb3
            Lb2:
                r1 = 0
            Lb3:
                r2.setData(r1)
                bi.z r1 = p042bi.z.f36260a
                java.lang.Object r8 = C9.E.r(r8, r2, r3, r1, r7)
                if (r8 != r0) goto Lbf
            Lbe:
                return r0
            Lbf:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r7.this$0
                java.util.List r0 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getRecentlySearchedList$p(r0)
                r0.size()
                if (r8 == 0) goto Ld3
                com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r8.getData()
            Ld3:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r7.this$0
                if (r8 == 0) goto Le2
                com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getData()
                if (r8 == 0) goto Le2
                java.util.ArrayList r8 = p042bi.n.p0(r8)
                goto Le7
            Le2:
                java.util.ArrayList r8 = new java.util.ArrayList
                r8.<init>()
            Le7:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$setRecentlySearchedList$p(r0, r8)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r7 = r7.this$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$postRecentlySearchedValue(r7)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postHintsSearchValue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postHintsSearchValue$1", f = "MediaApiSearchSessionImpl.kt", l = {300}, m = "invokeSuspend")
    public static final class C38131 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse $response;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl this$0;

        public C38131(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1, com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38131> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$response = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postHintsSearchValue$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postHintsSearchValue$1
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r1.this$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r1 = r1.$response
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postHintsSearchValue$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38131) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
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
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r4 = r3.this$0
                Qj.i0 r4 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getHintsSearchEvents$p(r4)
                com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r1 = r3.$response
                r3.label = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postRecentlySearchedValue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postRecentlySearchedValue$1", f = "MediaApiSearchSessionImpl.kt", l = {291}, m = "invokeSuspend")
    public static final class C38141 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl this$0;

        public C38141(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38141> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postRecentlySearchedValue$1 r1 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postRecentlySearchedValue$1
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postRecentlySearchedValue$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38141) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L3a
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r4 = new com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse
                r4.<init>()
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.RECENTLY
                r4.setSearchSessionType(r1)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1 = r3.this$0
                java.util.List r1 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getRecentlySearchedList$p(r1)
                r4.setRecentlySearchedList(r1)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1 = r3.this$0
                Qj.i0 r1 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getRecentlySearchedEvents$p(r1)
                r3.label = r2
                java.lang.Object r3 = r1.emit(r4, r3)
                if (r3 != r0) goto L3a
                return r0
            L3a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1", f = "MediaApiSearchSessionImpl.kt", l = {321}, m = "invokeSuspend")
    public static final class C38151 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse $response;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl this$0;

        public C38151(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38151> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$response = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r1.this$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1 = r1.$response
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38151) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2c
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r4 = r3.this$0
                Qj.i0 r4 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getSearchResultsLoadMoreEvents$p(r4)
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1 = r3.$response
                r3.label = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L2c
                return r0
            L2c:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueResults$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueResults$1", f = "MediaApiSearchSessionImpl.kt", l = {310}, m = "invokeSuspend")
    public static final class C38161 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse $response;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl this$0;

        public C38161(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38161> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$response = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueResults$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueResults$1
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r1.this$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1 = r1.$response
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueResults$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38161) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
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
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r4 = r3.this$0
                Qj.i0 r4 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getSearchResultsEvents$p(r4)
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1 = r3.$response
                r3.label = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1", f = "MediaApiSearchSessionImpl.kt", l = {198, 199, 202, 205}, m = "invokeSuspend")
    public static final class C38171 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE $catalogueType;
        final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> $queryParams;
        final /* synthetic */ java.lang.String $searchTerm;
        final /* synthetic */ p515z9.f $sectionType;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE[] r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.STORE     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.SOCIAL     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.STATIONS     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38171.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

        public C38171(com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE r1, com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r2, java.lang.String r3, java.util.Map<java.lang.String, java.lang.String> r4, p515z9.f r5, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38171> r6) {
                r0 = this;
                r0.$catalogueType = r1
                r0.this$0 = r2
                r0.$searchTerm = r3
                r0.$queryParams = r4
                r0.$sectionType = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r1 = r7.$catalogueType
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r2 = r7.this$0
                java.lang.String r3 = r7.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r4 = r7.$queryParams
                z9.f r5 = r7.$sectionType
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38171) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2c
                if (r1 == r5) goto L27
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                p020ai.r.b(r8)
                goto L52
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                p020ai.r.b(r8)
                goto L87
            L22:
                p020ai.r.b(r8)
                goto Lb0
            L27:
                p020ai.r.b(r8)
                goto L9d
            L2c:
                p020ai.r.b(r8)
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r8 = r7.$catalogueType
                int[] r1 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38171.WhenMappings.$EnumSwitchMapping$0
                int r8 = r8.ordinal()
                r8 = r1[r8]
                if (r8 == r5) goto L8a
                if (r8 == r4) goto L74
                if (r8 != r3) goto L56
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r8 = r7.this$0
                w9.a r8 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApi$p(r8)
                java.lang.String r1 = r7.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r3 = r7.$queryParams
                r7.label = r2
                java.lang.Object r8 = r8.l(r7, r1, r3)
                if (r8 != r0) goto L52
                goto Laf
            L52:
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r8
            L54:
                r1 = r8
                goto Lb3
            L56:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r8 = r7.$catalogueType
                java.util.Objects.toString(r8)
                java.lang.RuntimeException r8 = new java.lang.RuntimeException
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r7 = r7.$catalogueType
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Search Catalogue type not found or incorrect API "
                r0.<init>(r1)
                r0.append(r7)
                java.lang.String r7 = r0.toString()
                r8.<init>(r7)
                throw r8
            L74:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r8 = r7.this$0
                w9.a r8 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApi$p(r8)
                java.lang.String r1 = r7.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r2 = r7.$queryParams
                r7.label = r3
                java.lang.Object r8 = r8.e0(r7, r1, r2)
                if (r8 != r0) goto L87
                goto Laf
            L87:
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r8
                goto L54
            L8a:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r8 = r7.this$0
                w9.a r8 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApi$p(r8)
                java.lang.String r1 = r7.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r2 = r7.$queryParams
                r7.label = r5
                java.lang.Object r8 = r8.k0(r7, r1, r2)
                if (r8 != r0) goto L9d
                goto Laf
            L9d:
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r8
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r1 = com.apple.android.music.mediaapi.repository.Search2Utils.Companion
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r2 = r7.this$0
                Nj.G r2 = r2.getScope()
                r7.label = r4
                java.lang.Object r8 = r1.mergeStoreResultsWithLibrary(r8, r2, r7)
                if (r8 != r0) goto Lb0
            Laf:
                return r0
            Lb0:
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r8
                goto L54
            Lb3:
                if (r1 == 0) goto Lc2
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r7.this$0
                z9.f r2 = r7.$sectionType
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r3 = r7.$catalogueType
                r6 = 0
                r4 = 0
                r5 = 8
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.postSearchCatalogueResults$default(r0, r1, r2, r3, r4, r5, r6)
            Lc2:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1", f = "MediaApiSearchSessionImpl.kt", l = {531, 548, 555}, m = "invokeSuspend")
    public static final class C38181 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> $queryParams;
        final /* synthetic */ java.lang.String $searchTerm;
        int I$0;
        int I$1;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl this$0;

        public C38181(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1, java.lang.String r2, java.util.Map<java.lang.String, java.lang.String> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38181> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$searchTerm = r2
                r0.$queryParams = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r2.this$0
                java.lang.String r1 = r2.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r2 = r2.$queryParams
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38181) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
                r19 = this;
                r0 = r19
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.label
                r4 = 1
                r6 = 3
                r7 = 2
                if (r2 == 0) goto L64
                if (r2 == r4) goto L5e
                if (r2 == r7) goto L45
                if (r2 != r6) goto L3d
                int r2 = r0.I$1
                int r5 = r0.I$0
                java.lang.Object r8 = r0.L$6
                java.lang.Integer r8 = (java.lang.Integer) r8
                java.lang.Object r9 = r0.L$5
                com.apple.android.music.mediaapi.models.MediaEntity[] r9 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r9
                java.lang.Object r10 = r0.L$4
                java.util.List r10 = (java.util.List) r10
                java.lang.Object r11 = r0.L$3
                java.util.HashMap r11 = (java.util.HashMap) r11
                java.lang.Object r12 = r0.L$2
                java.util.HashMap r12 = (java.util.HashMap) r12
                java.lang.Object r13 = r0.L$1
                java.util.List r13 = (java.util.List) r13
                java.lang.Object r14 = r0.L$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse) r14
                p020ai.r.b(r20)
                r3 = r20
                r18 = r4
                r15 = r6
                r16 = 0
                goto L1ae
            L3d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L45:
                java.lang.Object r2 = r0.L$3
                java.util.HashMap r2 = (java.util.HashMap) r2
                java.lang.Object r8 = r0.L$2
                java.util.HashMap r8 = (java.util.HashMap) r8
                java.lang.Object r9 = r0.L$1
                java.util.List r9 = (java.util.List) r9
                java.lang.Object r10 = r0.L$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse) r10
                p020ai.r.b(r20)
                r3 = r20
                r16 = 0
                goto L136
            L5e:
                p020ai.r.b(r20)
                r2 = r20
                goto L7b
            L64:
                p020ai.r.b(r20)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r2 = r0.this$0
                w9.a r2 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApi$p(r2)
                java.lang.String r8 = r0.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r9 = r0.$queryParams
                r0.label = r4
                java.lang.Object r2 = r2.h(r0, r8, r9)
                if (r2 != r1) goto L7b
                goto L1ad
            L7b:
                r10 = r2
                com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse) r10
                if (r10 == 0) goto L8c
                com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r2 = r10.getResults()
                if (r2 == 0) goto L8c
                java.util.List r2 = r2.getSuggestions()
                r9 = r2
                goto L8d
            L8c:
                r9 = 0
            L8d:
                java.util.HashMap r8 = new java.util.HashMap
                r8.<init>()
                java.util.HashMap r2 = new java.util.HashMap
                r2.<init>()
                if (r9 == 0) goto Lfd
                r11 = r9
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r12 = r0.this$0
                java.util.Iterator r11 = r11.iterator()
                r13 = 0
            La3:
                boolean r14 = r11.hasNext()
                if (r14 == 0) goto Lfd
                java.lang.Object r14 = r11.next()
                int r15 = r13 + 1
                if (r13 < 0) goto Lf7
                com.apple.android.music.mediaapi.models.Search2Hint r14 = (com.apple.android.music.mediaapi.models.Search2Hint) r14
                com.apple.android.music.mediaapi.models.MediaEntity r16 = r14.getContent()
                if (r16 == 0) goto Lc2
                java.lang.String r16 = r16.getId()
                r3 = r16
            Lbf:
                r16 = 0
                goto Lc4
            Lc2:
                r3 = 0
                goto Lbf
            Lc4:
                com.apple.android.music.mediaapi.models.MediaEntity r17 = r14.getContent()
                if (r17 == 0) goto Ld4
                int r5 = r17.getContentType()
                java.lang.Integer r6 = new java.lang.Integer
                r6.<init>(r5)
                goto Ld6
            Ld4:
                r6 = r16
            Ld6:
                boolean r5 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getContentTypeToLookInML(r12, r6)
                if (r3 == 0) goto Lf4
                int r6 = r3.length()
                if (r6 != 0) goto Le3
                goto Lf4
            Le3:
                if (r5 == 0) goto Lf4
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r14.getContent()
                r8.put(r3, r5)
                java.lang.Integer r5 = new java.lang.Integer
                r5.<init>(r13)
                r2.put(r3, r5)
            Lf4:
                r13 = r15
                r6 = 3
                goto La3
            Lf7:
                r16 = 0
                p042bi.o.z()
                throw r16
            Lfd:
                r16 = 0
                java.util.Collection r3 = r8.values()
                if (r3 == 0) goto L1f1
                boolean r3 = r3.isEmpty()
                if (r3 == 0) goto L10d
                goto L1f1
            L10d:
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r3 = com.apple.android.music.mediaapi.repository.Search2Utils.Companion
                java.util.Collection r5 = r8.values()
                java.lang.String r6 = "<get-values>(...)"
                kotlin.jvm.internal.l.f(r5, r6)
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.List r5 = p042bi.v.M0(r5)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r6 = r0.this$0
                Nj.G r6 = r6.getScope()
                r0.L$0 = r10
                r0.L$1 = r9
                r0.L$2 = r8
                r0.L$3 = r2
                r0.label = r7
                java.lang.Object r3 = r3.queryEntitiesInLibrary(r5, r6, r0)
                if (r3 != r1) goto L136
                goto L1ad
            L136:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r3
                if (r3 == 0) goto L13f
                com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getData()
                goto L141
            L13f:
                r3 = r16
            L141:
                if (r9 == 0) goto L14b
                r5 = r9
                java.util.Collection r5 = (java.util.Collection) r5
                java.util.ArrayList r5 = p042bi.v.O0(r5)
                goto L14d
            L14b:
                r5 = r16
            L14d:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                if (r3 == 0) goto L158
                int r6 = r3.length
                java.lang.Integer r11 = new java.lang.Integer
                r11.<init>(r6)
            L158:
                if (r3 == 0) goto L1dc
                int r6 = r3.length
                r11 = r2
                r2 = r6
                r12 = r8
                r13 = r9
                r14 = r10
                r9 = r3
                r10 = r5
                r5 = 0
            L163:
                if (r5 >= r2) goto L1da
                r3 = r9[r5]
                java.lang.String r6 = r3.getId()
                java.lang.Object r6 = r11.get(r6)
                r8 = r6
                java.lang.Integer r8 = (java.lang.Integer) r8
                java.lang.String r6 = r3.getId()
                java.lang.Object r6 = r12.get(r6)
                com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
                java.lang.Integer r15 = new java.lang.Integer
                r15.<init>(r4)
                r18 = r4
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r7)
                java.lang.Integer[] r4 = new java.lang.Integer[]{r15, r4}
                java.util.Set r4 = p042bi.n.q0(r4)
                r0.L$0 = r14
                r0.L$1 = r13
                r0.L$2 = r12
                r0.L$3 = r11
                r0.L$4 = r10
                r0.L$5 = r9
                r0.L$6 = r8
                r0.I$0 = r5
                r0.I$1 = r2
                r15 = 3
                r0.label = r15
                bi.z r7 = p042bi.z.f36260a
                java.io.Serializable r3 = C9.E.d(r6, r3, r4, r7, r0)
                if (r3 != r1) goto L1ae
            L1ad:
                return r1
            L1ae:
                com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
                if (r8 == 0) goto L1d4
                if (r13 == 0) goto L1bf
                int r4 = r8.intValue()
                java.lang.Object r4 = r13.get(r4)
                com.apple.android.music.mediaapi.models.Search2Hint r4 = (com.apple.android.music.mediaapi.models.Search2Hint) r4
                goto L1c1
            L1bf:
                r4 = r16
            L1c1:
                if (r4 == 0) goto L1d4
                if (r3 == 0) goto L1c8
                r4.setContent(r3)
            L1c8:
                if (r10 == 0) goto L1d4
                int r3 = r8.intValue()
                java.lang.Object r3 = r10.set(r3, r4)
                com.apple.android.music.mediaapi.models.Search2Hint r3 = (com.apple.android.music.mediaapi.models.Search2Hint) r3
            L1d4:
                int r5 = r5 + 1
                r4 = r18
                r7 = 2
                goto L163
            L1da:
                r5 = r10
                r10 = r14
            L1dc:
                r1 = r5
                java.util.Collection r1 = (java.util.Collection) r1
                if (r1 == 0) goto L1f1
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L1e8
                goto L1f1
            L1e8:
                com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse r1 = r10.getResults()
                if (r1 == 0) goto L1f1
                r1.setSuggestions(r5)
            L1f1:
                if (r10 == 0) goto L1f8
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r0.this$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$postHintsSearchValue(r0, r10)
            L1f8:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1", f = "MediaApiSearchSessionImpl.kt", l = {86}, m = "invokeSuspend")
    public static final class C38191 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary.e $entityType;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse $mediaApiSearchResultsResponse;
        final /* synthetic */ N6.g $mediaLibraryQueryParams;
        final /* synthetic */ java.lang.String $searchTerm;
        long J$0;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl this$0;

        public C38191(java.lang.String r1, N6.g r2, com.apple.android.medialibrary.library.MediaLibrary.e r3, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r4, com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r5, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38191> r6) {
                r0 = this;
                r0.$searchTerm = r1
                r0.$mediaLibraryQueryParams = r2
                r0.$entityType = r3
                r0.$mediaApiSearchResultsResponse = r4
                r0.this$0 = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        public static /* synthetic */ com.apple.android.medialibrary.results.n c(java.lang.Throwable r0) {
                com.apple.android.medialibrary.results.n r0 = invokeSuspend$lambda$0(r0)
                return r0
        }

        private static final com.apple.android.medialibrary.results.n invokeSuspend$lambda$0(java.lang.Throwable r0) {
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                r0 = 0
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1
                java.lang.String r1 = r7.$searchTerm
                N6.g r2 = r7.$mediaLibraryQueryParams
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = r7.$entityType
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r4 = r7.$mediaApiSearchResultsResponse
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r5 = r7.this$0
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38191) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.label
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r14)
                goto Lc0
            Lf:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L17:
                p020ai.r.b(r14)
                long r4 = java.lang.System.currentTimeMillis()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                N6.g r14 = r13.$mediaLibraryQueryParams
                java.util.Objects.toString(r14)
                com.apple.android.medialibrary.library.MediaLibrary r14 = com.apple.android.medialibrary.library.a.d0()
                if (r14 == 0) goto Laf
                java.lang.String r8 = r13.$searchTerm
                N6.g r9 = r13.$mediaLibraryQueryParams
                com.apple.android.medialibrary.library.MediaLibrary$e r12 = r13.$entityType
                r10 = r14
                com.apple.android.medialibrary.library.a r10 = (com.apple.android.medialibrary.library.a) r10
                boolean r14 = r10.r()
                if (r14 == 0) goto L95
                com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r7 = r10.f37778g
                int r14 = F6.o.f3942j
                java.lang.String r14 = "library"
                kotlin.jvm.internal.l.g(r7, r14)
                java.lang.String r14 = "searchPattern"
                kotlin.jvm.internal.l.g(r8, r14)
                java.lang.String r14 = "params"
                kotlin.jvm.internal.l.g(r9, r14)
                java.lang.String r14 = "idGenerator"
                E5.b r1 = r10.f37776e
                kotlin.jvm.internal.l.g(r1, r14)
                java.lang.String r14 = "entityType"
                kotlin.jvm.internal.l.g(r12, r14)
                F6.o r6 = new F6.o
                java.lang.Object r14 = r1.f3194a
                java.util.concurrent.atomic.AtomicInteger r14 = (java.util.concurrent.atomic.AtomicInteger) r14
                int r11 = r14.getAndIncrement()
                r6.<init>(r7, r8, r9, r10, r11, r12)
                java.util.concurrent.ExecutorService r14 = F6.n.f3939e
                Oh.o r1 = Wh.a.f25060a
                Oh.d r1 = new Oh.d
                r1.<init>(r14)
                Mh.o r14 = r6.l(r1)
                G6.i r1 = new G6.i
                E6.a r7 = r10.f37775d
                r1.<init>(r6, r7)
                Mh.f r8 = new Mh.f
                r8.<init>(r14, r1)
                G6.h r14 = new G6.h
                r14.<init>(r6, r7)
                Mh.d r1 = new Mh.d
                r1.<init>(r8, r14)
                G6.j r14 = new G6.j
                r14.<init>(r6, r7)
                Mh.g r6 = new Mh.g
                r6.<init>(r1, r14)
                goto Lb0
            L95:
                A6.b r14 = new A6.b
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r6 = "searchForPattern error, state = "
                r1.<init>(r6)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r6 = r10.f37779h
                r1.append(r6)
                java.lang.String r1 = r1.toString()
                r14.<init>(r1)
                Mh.h r6 = p522zh.m.e(r14)
                goto Lb0
            Laf:
                r6 = r3
            Lb0:
                com.apple.android.music.mediaapi.repository.a r14 = new com.apple.android.music.mediaapi.repository.a
                r14.<init>()
                r13.J$0 = r4
                r13.label = r2
                java.lang.Object r14 = p515z9.j.c(r6, r14, r13)
                if (r14 != r0) goto Lc0
                return r0
            Lc0:
                com.apple.android.medialibrary.results.n r14 = (com.apple.android.medialibrary.results.n) r14
                if (r14 != 0) goto Le9
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r14 = r13.$mediaApiSearchResultsResponse
                com.apple.android.music.mediaapi.models.Error r0 = new com.apple.android.music.mediaapi.models.Error
                r5 = 0
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r7 = 63
                r8 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                java.lang.String r1 = "Search For Pattern has failed"
                r0.setTitle(r1)
                r14.setError(r0)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r14 = r13.this$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r13 = r13.$mediaApiSearchResultsResponse
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$postSearchCatalogueResults(r14, r13)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            Le9:
                com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector r0 = r14.f37832b
                if (r0 == 0) goto Lf0
                r0.size()
            Lf0:
                java.lang.System.currentTimeMillis()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r13.this$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getLastSearchedTerm$p(r0)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r13.this$0
                java.lang.String r0 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getLastSearchedTerm$p(r0)
                java.lang.String r1 = r14.f37831a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto L183
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.Companion
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r0 = r0.transformSearchResultsToMediaApi(r14)
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1 = r13.$mediaApiSearchResultsResponse
                java.lang.String r2 = r13.$searchTerm
                r1.setSearchTerm(r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1 = r13.$mediaApiSearchResultsResponse
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r2 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LIBRARY
                r1.setSearchSessionType(r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1 = r13.$mediaApiSearchResultsResponse
                r1.setResults(r0)
                com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector r0 = r14.f37832b
                if (r0 == 0) goto L133
                r0.clear()
                com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector r0 = r14.f37832b
                r0.deallocate()
                r14.f37832b = r3
            L133:
                java.lang.System.currentTimeMillis()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r14 = r13.this$0
                Nj.r0 r14 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getLibraryResultsJob$p(r14)
                if (r14 == 0) goto L147
                r14.isActive()
            L147:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r14 = r13.this$0
                Nj.r0 r14 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getLibraryResultsJob$p(r14)
                if (r14 == 0) goto L175
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r14 = r13.this$0
                Nj.r0 r14 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getLibraryResultsJob$p(r14)
                if (r14 == 0) goto L15f
                boolean r14 = r14.isActive()
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r14)
            L15f:
                kotlin.jvm.internal.l.d(r3)
                boolean r14 = r3.booleanValue()
                if (r14 == 0) goto L175
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r14 = r13.this$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r13 = r13.$mediaApiSearchResultsResponse
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$postSearchCatalogueResults(r14, r13)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                goto L19c
            L175:
                java.lang.String r13 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                java.lang.String r14 = "search job has ben cancelled"
                int r13 = android.util.Log.e(r13, r14)
                Nj.K.c(r13)
                goto L19c
            L183:
                java.lang.String r13 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                java.lang.StringBuilder r14 = new java.lang.StringBuilder
                java.lang.String r0 = "Not processing old search results "
                r14.<init>(r0)
                r14.append(r1)
                java.lang.String r14 = r14.toString()
                int r13 = android.util.Log.e(r13, r14)
                Nj.K.c(r13)
            L19c:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1", f = "MediaApiSearchSessionImpl.kt", l = {163, 164, 177}, m = "invokeSuspend")
    public static final class C38201 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $searchTerm;
        final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> $socialQueryParams;
        final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> $storeQueryParams;
        long J$0;
        long J$1;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl this$0;

        public C38201(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1, java.lang.String r2, java.util.Map<java.lang.String, java.lang.String> r3, java.util.Map<java.lang.String, java.lang.String> r4, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38201> r5) {
                r0 = this;
                r0.this$0 = r1
                r0.$searchTerm = r2
                r0.$storeQueryParams = r3
                r0.$socialQueryParams = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1 = r6.this$0
                java.lang.String r2 = r6.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r3 = r6.$storeQueryParams
                java.util.Map<java.lang.String, java.lang.String> r4 = r6.$socialQueryParams
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.L$0 = r7
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.C38201) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.label
                r2 = 3
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L37
                if (r1 == r5) goto L2d
                if (r1 == r4) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r0 = r13.L$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r0
                p020ai.r.b(r14)
                r1 = r0
                goto L15b
            L1a:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L22:
                long r6 = r13.J$0
                java.lang.Object r1 = r13.L$0
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r1
                p020ai.r.b(r14)
                goto La4
            L2d:
                long r6 = r13.J$0
                java.lang.Object r1 = r13.L$0
                Nj.N r1 = (Nj.N) r1
                p020ai.r.b(r14)
                goto L91
            L37:
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.L$0
                Nj.G r14 = (Nj.G) r14
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                lb.b r1 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
                r1.isLoggedIn()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r1 = r13.this$0
                s9.c r1 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApiSharedPreferences$p(r1)
                if (r1 == 0) goto L57
                r1.d()
            L57:
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r1.getName()
                long r6 = java.lang.System.currentTimeMillis()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$storeSearchResponse$1 r1 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$storeSearchResponse$1
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r8 = r13.this$0
                java.lang.String r9 = r13.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r10 = r13.$storeQueryParams
                r1.<init>(r8, r9, r10, r3)
                Nj.O r1 = Nj.C1699g.a(r14, r3, r3, r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1 r8 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1$socialSearchResponse$1
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r9 = r13.this$0
                java.lang.String r10 = r13.$searchTerm
                java.util.Map<java.lang.String, java.lang.String> r11 = r13.$socialQueryParams
                r8.<init>(r9, r10, r11, r3)
                Nj.O r14 = Nj.C1699g.a(r14, r3, r3, r8, r2)
                r13.L$0 = r14
                r13.J$0 = r6
                r13.label = r5
                java.lang.Object r1 = r1.O(r13)
                if (r1 != r0) goto L8e
                goto L15a
            L8e:
                r12 = r1
                r1 = r14
                r14 = r12
            L91:
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r14
                r13.L$0 = r14
                r13.J$0 = r6
                r13.label = r4
                java.lang.Object r1 = r1.l(r13)
                if (r1 != r0) goto La1
                goto L15a
            La1:
                r12 = r1
                r1 = r14
                r14 = r12
            La4:
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r14 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r14
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                if (r14 == 0) goto Lc6
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r4 = r14.getResults()
                if (r4 == 0) goto Lc6
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r4 = r4.getProfile()
                if (r4 == 0) goto Lc6
                java.util.List r4 = r4.getData()
                if (r4 == 0) goto Lc6
                int r4 = r4.size()
                java.lang.Integer r8 = new java.lang.Integer
                r8.<init>(r4)
            Lc6:
                if (r14 == 0) goto Le3
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r4 = r14.getResults()
                if (r4 == 0) goto Le3
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r4 = r4.getPlaylist()
                if (r4 == 0) goto Le3
                java.util.List r4 = r4.getData()
                if (r4 == 0) goto Le3
                int r4 = r4.size()
                java.lang.Integer r8 = new java.lang.Integer
                r8.<init>(r4)
            Le3:
                boolean r4 = A.b.g()
                if (r4 == 0) goto L110
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r4 = r13.this$0
                s9.c r4 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getMediaApiSharedPreferences$p(r4)
                if (r4 == 0) goto L110
                boolean r4 = r4.d()
                if (r4 != r5) goto L110
                if (r1 == 0) goto L110
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r4 = r1.getResults()
                if (r4 == 0) goto L110
                if (r14 == 0) goto L10c
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = r14.getResults()
                if (r5 == 0) goto L10c
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r5.getTop()
                goto L10d
            L10c:
                r5 = r3
            L10d:
                r4.setShared_top(r5)
            L110:
                if (r1 == 0) goto L129
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r4 = r1.getResults()
                if (r4 == 0) goto L129
                if (r14 == 0) goto L125
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r5 = r14.getResults()
                if (r5 == 0) goto L125
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r5 = r5.getProfile()
                goto L126
            L125:
                r5 = r3
            L126:
                r4.setProfile(r5)
            L129:
                if (r1 == 0) goto L140
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r4 = r1.getResults()
                if (r4 == 0) goto L140
                if (r14 == 0) goto L13d
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r14 = r14.getResults()
                if (r14 == 0) goto L13d
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r3 = r14.getPlaylist()
            L13d:
                r4.setShared_playlist(r3)
            L140:
                long r3 = java.lang.System.currentTimeMillis()
                com.apple.android.music.mediaapi.repository.Search2Utils$Companion r14 = com.apple.android.music.mediaapi.repository.Search2Utils.Companion
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r5 = r13.this$0
                Nj.G r5 = r5.getScope()
                r13.L$0 = r1
                r13.J$0 = r6
                r13.J$1 = r3
                r13.label = r2
                java.lang.Object r14 = r14.mergeStoreResultsWithLibrary(r1, r5, r13)
                if (r14 != r0) goto L15b
            L15a:
                return r0
            L15b:
                r3 = r14
                com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r3
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                java.lang.System.currentTimeMillis()
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.access$getTAG$cp()
                java.lang.System.currentTimeMillis()
                if (r3 == 0) goto L17a
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r2 = r13.this$0
                z9.f r4 = p515z9.f.NONE
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r5 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.STORE
                r8 = 0
                r6 = 0
                r7 = 8
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.postSearchCatalogueResults$default(r2, r3, r4, r5, r6, r7, r8)
                goto L187
            L17a:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0 = r13.this$0
                z9.f r2 = p515z9.f.NONE
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r3 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.STORE
                r6 = 0
                r4 = 0
                r5 = 8
                com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.postSearchCatalogueResults$default(r0, r1, r2, r3, r4, r5, r6)
            L187:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$Companion r0 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.Companion = r0
            java.lang.String r0 = "MediaApiSearchSessionImpl"
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.TAG = r0
            return
    }

    public MediaApiSearchSessionImpl(com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType r2, p455w9.InterfaceC6589a r3, Nj.G r4) {
            r1 = this;
            java.lang.String r0 = "searchSessionType"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "mediaApi"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.searchSessionType = r2
            r1.mediaApi = r3
            r1.scope = r4
            java.lang.String r2 = ""
            r1.currentSearchQueryPattern = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.recentlySearchedList = r2
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            s9.c r2 = r2.getMediaApiSharedPreferences$SV_MediaApi_release()
            r1.mediaApiSharedPreferences = r2
            r2 = 0
            r3 = 0
            r4 = 7
            Qj.o0 r0 = Qj.q0.b(r2, r2, r3, r4)
            r1.recentlySearchedEvents = r0
            Qj.k0 r0 = com.apple.android.music.library3.Q0.e(r0)
            r1.recentSearchedSharedFlow = r0
            Qj.o0 r0 = Qj.q0.b(r2, r2, r3, r4)
            r1.hintsSearchEvents = r0
            Qj.k0 r0 = com.apple.android.music.library3.Q0.e(r0)
            r1.hintsSearchSharedFlow = r0
            Qj.o0 r0 = Qj.q0.b(r2, r2, r3, r4)
            r1.searchResultsEvents = r0
            Qj.k0 r0 = com.apple.android.music.library3.Q0.e(r0)
            r1.searchResultsSharedFlow = r0
            Qj.o0 r2 = Qj.q0.b(r2, r2, r3, r4)
            r1.searchResultsLoadMoreEvents = r2
            Qj.k0 r2 = com.apple.android.music.library3.Q0.e(r2)
            r1.searchResultsLoadMoreSharedFlow = r2
            return
    }

    public static final /* synthetic */ boolean access$getContentTypeToLookInML(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0, java.lang.Integer r1) {
            boolean r0 = r0.getContentTypeToLookInML(r1)
            return r0
    }

    public static final /* synthetic */ Qj.i0 access$getHintsSearchEvents$p(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0) {
            Qj.i0<com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse> r0 = r0.hintsSearchEvents
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getLastSearchedTerm$p(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0) {
            java.lang.String r0 = r0.lastSearchedTerm
            return r0
    }

    public static final /* synthetic */ Nj.InterfaceC1721r0 access$getLibraryResultsJob$p(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0) {
            Nj.r0 r0 = r0.libraryResultsJob
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi$p(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0) {
            w9.a r0 = r0.mediaApi
            return r0
    }

    public static final /* synthetic */ p380s9.c access$getMediaApiSharedPreferences$p(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0) {
            s9.c r0 = r0.mediaApiSharedPreferences
            return r0
    }

    public static final /* synthetic */ Qj.i0 access$getRecentlySearchedEvents$p(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0) {
            Qj.i0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r0 = r0.recentlySearchedEvents
            return r0
    }

    public static final /* synthetic */ java.util.List access$getRecentlySearchedList$p(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0) {
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.recentlySearchedList
            return r0
    }

    public static final /* synthetic */ Qj.i0 access$getSearchResultsEvents$p(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0) {
            Qj.i0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r0 = r0.searchResultsEvents
            return r0
    }

    public static final /* synthetic */ Qj.i0 access$getSearchResultsLoadMoreEvents$p(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0) {
            Qj.i0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r0 = r0.searchResultsLoadMoreEvents
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.TAG
            return r0
    }

    public static final /* synthetic */ void access$postHintsSearchValue(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0, com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r1) {
            r0.postHintsSearchValue(r1)
            return
    }

    public static final /* synthetic */ void access$postRecentlySearchedValue(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0) {
            r0.postRecentlySearchedValue()
            return
    }

    public static final /* synthetic */ void access$postSearchCatalogueResults(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1) {
            r0.postSearchCatalogueResults(r1)
            return
    }

    public static final /* synthetic */ boolean access$queryEntityForContentType(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0, int r1) {
            boolean r0 = r0.queryEntityForContentType(r1)
            return r0
    }

    public static final /* synthetic */ void access$setRecentlySearchedList$p(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0, java.util.List r1) {
            r0.recentlySearchedList = r1
            return
    }

    private final boolean getContentTypeToLookInML(java.lang.Integer r3) {
            r2 = this;
            r2 = 1
            if (r3 != 0) goto L4
            goto Lb
        L4:
            int r0 = r3.intValue()
            r1 = 6
            if (r0 == r1) goto L4a
        Lb:
            if (r3 != 0) goto Le
            goto L15
        Le:
            int r0 = r3.intValue()
            r1 = 4
            if (r0 == r1) goto L4a
        L15:
            if (r3 != 0) goto L18
            goto L1f
        L18:
            int r0 = r3.intValue()
            r1 = 3
            if (r0 == r1) goto L4a
        L1f:
            if (r3 != 0) goto L22
            goto L28
        L22:
            int r0 = r3.intValue()
            if (r0 == r2) goto L4a
        L28:
            if (r3 != 0) goto L2b
            goto L33
        L2b:
            int r0 = r3.intValue()
            r1 = 27
            if (r0 == r1) goto L4a
        L33:
            if (r3 != 0) goto L36
            goto L3e
        L36:
            int r0 = r3.intValue()
            r1 = 30
            if (r0 == r1) goto L4a
        L3e:
            if (r3 != 0) goto L41
            goto L49
        L41:
            int r3 = r3.intValue()
            r0 = 2
            if (r3 != r0) goto L49
            goto L4a
        L49:
            r2 = 0
        L4a:
            return r2
    }

    private final void postHintsSearchValue(com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse r4) {
            r3 = this;
            Nj.r0 r0 = r3.postHintsSearchJob
            r1 = 0
            if (r0 == 0) goto L13
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L13
            Nj.r0 r0 = r3.postHintsSearchJob
            if (r0 == 0) goto L13
            r0.a(r1)
        L13:
            Nj.G r0 = r3.scope
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postHintsSearchValue$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postHintsSearchValue$1
            r2.<init>(r3, r4, r1)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r1, r1, r2, r4)
            r3.postHintsSearchJob = r4
            return
    }

    private final void postRecentlySearchedValue() {
            r4 = this;
            Nj.r0 r0 = r4.postRecentlySearchedJob
            r1 = 0
            if (r0 == 0) goto L13
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L13
            Nj.r0 r0 = r4.postRecentlySearchedJob
            if (r0 == 0) goto L13
            r0.a(r1)
        L13:
            Nj.G r0 = r4.scope
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postRecentlySearchedValue$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postRecentlySearchedValue$1
            r2.<init>(r4, r1)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r1, r2, r3)
            r4.postRecentlySearchedJob = r0
            return
    }

    private final void postSearchCatalogueLoadMoreResults(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r4) {
            r3 = this;
            Nj.r0 r0 = r3.searchResultsLoadMoreJob
            r1 = 0
            if (r0 == 0) goto L13
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L13
            Nj.r0 r0 = r3.searchResultsLoadMoreJob
            if (r0 == 0) goto L13
            r0.a(r1)
        L13:
            Nj.G r0 = r3.scope
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1
            r2.<init>(r3, r4, r1)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r1, r1, r2, r4)
            r3.searchResultsLoadMoreJob = r4
            return
    }

    private final void postSearchCatalogueResults(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r4) {
            r3 = this;
            Nj.r0 r0 = r3.searchResultsJob
            r1 = 0
            if (r0 == 0) goto L13
            boolean r0 = r0.isActive()
            r2 = 1
            if (r0 != r2) goto L13
            Nj.r0 r0 = r3.searchResultsJob
            if (r0 == 0) goto L13
            r0.a(r1)
        L13:
            Nj.G r0 = r3.scope
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueResults$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$postSearchCatalogueResults$1
            r2.<init>(r3, r4, r1)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r1, r1, r2, r4)
            r3.searchResultsJob = r4
            return
    }

    private final void postSearchCatalogueResults(com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1, p515z9.f r2, com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE r3, com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType r4) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.setSearchSessionType(r4)
        L5:
            if (r1 == 0) goto La
            r1.setSearchSessionCatalogueType(r3)
        La:
            if (r1 == 0) goto Lf
            r1.setSearchSectionType(r2)
        Lf:
            if (r1 == 0) goto L14
            r0.postSearchCatalogueResults(r1)
        L14:
            return
    }

    public static /* synthetic */ void postSearchCatalogueResults$default(com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r0, com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r1, p515z9.f r2, com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE r3, com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType r4, int r5, java.lang.Object r6) {
            r5 = r5 & 8
            if (r5 == 0) goto L6
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r4 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.CATALOGUE
        L6:
            r0.postSearchCatalogueResults(r1, r2, r3, r4)
            return
    }

    private final boolean queryEntityForContentType(int r2) {
            r1 = this;
            r1 = 1
            if (r2 == r1) goto L18
            r0 = 2
            if (r2 == r0) goto L18
            r0 = 3
            if (r2 == r0) goto L18
            r0 = 4
            if (r2 == r0) goto L18
            r0 = 6
            if (r2 == r0) goto L18
            r0 = 27
            if (r2 == r0) goto L18
            r0 = 30
            if (r2 == r0) goto L18
            r1 = 0
        L18:
            return r1
    }

    private final void searchCatalogueHints(java.lang.String r5, java.util.Map<java.lang.String, java.lang.String> r6) {
            r4 = this;
            Nj.r0 r0 = r4.storeHintsJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            Nj.G r0 = r4.scope
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogueHints$1
            r3.<init>(r4, r5, r6, r1)
            r5 = 2
            Nj.J0 r5 = Nj.C1699g.c(r0, r2, r1, r3, r5)
            r4.storeHintsJob = r5
            return
    }

    public static final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse transformSearchResultsToMediaApi(com.apple.android.medialibrary.results.n r1) {
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl.Companion
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r1 = r0.transformSearchResultsToMediaApi(r1)
            return r1
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void addRecentlySearched(com.apple.android.music.mediaapi.models.MediaEntity r6) {
            r5 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r6, r0)
            s9.c r0 = r5.mediaApiSharedPreferences
            if (r0 == 0) goto Le
            java.util.ArrayList r0 = r0.e()
            goto L13
        Le:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L13:
            r5.recentlySearchedList = r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L22
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.recentlySearchedList = r0
        L22:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r5.recentlySearchedList
            r0.size()
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r5.recentlySearchedList
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L68
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r5.recentlySearchedList
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L3e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L5d
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            java.lang.String r3 = r3.getId()
            java.lang.String r4 = r6.getId()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L3e
            r1.add(r2)
            goto L3e
        L5d:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L68
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r5.recentlySearchedList
            r0.removeAll(r1)
        L68:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r5.recentlySearchedList
            r1 = 0
            r0.add(r1, r6)
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r6 = r5.recentlySearchedList
            int r6 = r6.size()
            r0 = 20
            if (r6 <= r0) goto L86
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r6 = r5.recentlySearchedList
            java.util.List r6 = p042bi.v.W(r6)
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.ArrayList r6 = p042bi.v.O0(r6)
            r5.recentlySearchedList = r6
        L86:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r6 = r5.recentlySearchedList
            r6.size()
            s9.c r6 = r5.mediaApiSharedPreferences
            if (r6 == 0) goto L94
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r5.recentlySearchedList
            r6.h(r0)
        L94:
            r5.postRecentlySearchedValue()
            return
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void cancelAllSearches() {
            r3 = this;
            Nj.r0 r0 = r3.genericStoreJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            Nj.r0 r0 = r3.storeHintsJob
            if (r0 == 0) goto Lf
            r0.a(r1)
        Lf:
            Nj.r0 r0 = r3.libraryResultsJob
            if (r0 == 0) goto L16
            r0.a(r1)
        L16:
            Nj.r0 r0 = r3.postRecentlySearchedJob
            r2 = 1
            if (r0 == 0) goto L28
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L28
            Nj.r0 r0 = r3.postRecentlySearchedJob
            if (r0 == 0) goto L28
            r0.a(r1)
        L28:
            Nj.r0 r0 = r3.postHintsSearchJob
            if (r0 == 0) goto L39
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L39
            Nj.r0 r0 = r3.postHintsSearchJob
            if (r0 == 0) goto L39
            r0.a(r1)
        L39:
            Nj.r0 r0 = r3.searchResultsJob
            if (r0 == 0) goto L4a
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L4a
            Nj.r0 r0 = r3.searchResultsJob
            if (r0 == 0) goto L4a
            r0.a(r1)
        L4a:
            Nj.r0 r0 = r3.searchResultsLoadMoreJob
            if (r0 == 0) goto L5b
            boolean r0 = r0.isActive()
            if (r0 != r2) goto L5b
            Nj.r0 r3 = r3.searchResultsLoadMoreJob
            if (r3 == 0) goto L5b
            r3.a(r1)
        L5b:
            return
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void clearRecentlySearched() {
            r1 = this;
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r1.recentlySearchedList
            r0.clear()
            s9.c r0 = r1.mediaApiSharedPreferences
            if (r0 == 0) goto Lc
            r0.c()
        Lc:
            r1.postRecentlySearchedValue()
            return
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public java.lang.String currentSearchQueryPattern() {
            r0 = this;
            java.lang.String r0 = r0.currentSearchQueryPattern
            return r0
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void getRecentlySearched() {
            r5 = this;
            Nj.r0 r0 = r5.genericStoreJob
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            Nj.G r0 = r5.scope
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$getRecentlySearched$1
            r3.<init>(r5, r1)
            r4 = 2
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r1, r3, r4)
            r5.genericStoreJob = r0
            return
    }

    public final Nj.G getScope() {
            r0 = this;
            Nj.G r0 = r0.scope
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType getSearchSessionType() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r0 = r0.searchSessionType
            return r0
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void searchCatalogue(java.lang.String r10, p515z9.f r11, com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE r12, java.util.Map<java.lang.String, java.lang.String> r13) {
            r9 = this;
            java.lang.String r0 = "searchTerm"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "sectionType"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "catalogueType"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "queryParams"
            kotlin.jvm.internal.l.g(r13, r0)
            com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.HINTS
            if (r12 != r0) goto L1c
            r9.searchCatalogueHints(r10, r13)
            return
        L1c:
            Nj.G r0 = r9.scope
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1
            r8 = 0
            r4 = r9
            r5 = r10
            r7 = r11
            r3 = r12
            r6 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r9 = 2
            r10 = 0
            Nj.J0 r9 = Nj.C1699g.c(r0, r1, r10, r2, r9)
            r4.genericStoreJob = r9
            return
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void searchLibrary(java.lang.String r11, N6.g r12, com.apple.android.medialibrary.library.MediaLibrary.e r13) {
            r10 = this;
            java.lang.String r0 = "searchTerm"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "mediaLibraryQueryParams"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "entityType"
            kotlin.jvm.internal.l.g(r13, r0)
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r5 = new com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse
            r5.<init>()
            Nj.r0 r0 = r10.libraryResultsJob
            java.util.Objects.toString(r0)
            Nj.r0 r0 = r10.libraryResultsJob
            r8 = 0
            if (r0 == 0) goto L21
            r0.a(r8)
        L21:
            r10.lastSearchedTerm = r11
            Nj.G r0 = r10.scope
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r9 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1 r1 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchLibrary$1
            r7 = 0
            r6 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r10 = 2
            Nj.J0 r10 = Nj.C1699g.c(r0, r9, r8, r1, r10)
            r6.libraryResultsJob = r10
            return
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchRecentlySearchedSharedFlow() {
            r0 = this;
            Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r0 = r0.recentSearchedSharedFlow
            return r0
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse> searchResultsHintsResponseSharedFlow() {
            r0 = this;
            Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchHintsResponse> r0 = r0.hintsSearchSharedFlow
            return r0
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultsLoadMoreResponseSharedFlow() {
            r0 = this;
            Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r0 = r0.searchResultsLoadMoreSharedFlow
            return r0
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> searchResultsResponseSharedFlow() {
            r0 = this;
            Qj.n0<com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse> r0 = r0.searchResultsSharedFlow
            return r0
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiSearchSession
    public void searchStoreWithSocial(java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10, java.util.Map<java.lang.String, java.lang.String> r11) {
            r8 = this;
            java.lang.String r0 = "searchTerm"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "storeQueryParams"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "socialQueryParams"
            kotlin.jvm.internal.l.g(r11, r0)
            Nj.G r0 = r8.scope
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchStoreWithSocial$1
            r7 = 0
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = 2
            r9 = 0
            Nj.J0 r8 = Nj.C1699g.c(r0, r1, r9, r2, r8)
            r3.genericStoreJob = r8
            return
    }
}
