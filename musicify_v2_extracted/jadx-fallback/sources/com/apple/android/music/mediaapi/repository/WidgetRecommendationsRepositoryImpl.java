package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001c\u001d\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0082@¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\u000e\u0010\rJ.\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;", "Lw9/a;", "mediaApi", "<init>", "(Lw9/a;)V", "Lcom/apple/android/music/mediaapi/repository/RecommendationType;", "recommendationType", "", "", "queryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryRecommendationModules", "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryRecommendationsByType", "refreshRecommendationsByType", "queryRecommendationByTypeFromCache", "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;", "queryTopCharts", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "reset", "()V", "Lw9/a;", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;", "recentlyPlayedCache", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;", "Companion", "RecentlyPlayedCache", "CacheState", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WidgetRecommendationsRepositoryImpl implements com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository {
    public static final com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final p455w9.InterfaceC6589a mediaApi;
    private final com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache recentlyPlayedCache;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;", "", "<init>", "(Ljava/lang/String;I)V", "INVALID", "REFRESH_IN_PROGRESS", "VALID", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum CacheState extends java.lang.Enum<com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState[] $VALUES = null;
        public static final com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState INVALID = null;
        public static final com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState REFRESH_IN_PROGRESS = null;
        public static final com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState VALID = null;

        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState[] $values() {
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r0 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.INVALID
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r1 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.REFRESH_IN_PROGRESS
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r2 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.VALID
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState[] r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState
                java.lang.String r1 = "INVALID"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.INVALID = r0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState
                java.lang.String r1 = "REFRESH_IN_PROGRESS"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.REFRESH_IN_PROGRESS = r0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState
                java.lang.String r1 = "VALID"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.VALID = r0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState[] r0 = $values()
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.$ENTRIES = r0
                return
        }

        private CacheState(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState> getEntries() {
                hi.a r0 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.$ENTRIES
                return r0
        }

        public static com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState> r0 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r1 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState) r1
                return r1
        }

        public static com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState[] values() {
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState[] r0 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState[] r0 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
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
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u0013\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u0019\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u000fH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b#\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;", "", "Lw9/a;", "mediaApi", "<init>", "(Lw9/a;)V", "", "ignoreCache", "", "queryRecentlyPlayed", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "response", "appendLibraryAttributesForLibraryItems", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LM6/d;", "entityToItemInfoMap", "queryAndAppendArtworkUrls", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "itemInfos", "", "cloudIdToEntityMap", "queryAndAppendLibraryAttributes", "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForMediaLibrary", "()V", "waitForMediaLibraryInitialization", "entity", "getCloudIdFromEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "getData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshAndGetData", "getDataFromCache", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "invalidate", "Lw9/a;", "data", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;", "cacheState", "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;", "LAh/b;", "libraryCreationDisposable", "LAh/b;", "libraryStateDisposable", "LZj/a;", "queryMutex", "LZj/a;", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RecentlyPlayedCache {
        public static final com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.Companion Companion = null;
        private static final java.util.Map<java.lang.String, java.lang.String> QUERY_PARAMS = null;
        private static final java.lang.String TAG = null;
        private volatile com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState cacheState;
        private com.apple.android.music.mediaapi.repository.MediaApiResponse data;
        private Ah.b libraryCreationDisposable;
        private Ah.b libraryStateDisposable;
        private final p455w9.InterfaceC6589a mediaApi;
        private final Zj.a queryMutex;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "QUERY_PARAMS", "", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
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
        }

        static {
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$Companion r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.Companion = r0
                java.lang.Class<com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache> r0 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.class
                java.lang.String r0 = r0.getSimpleName()
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG = r0
                kotlin.Pair r0 = new kotlin.Pair
                java.lang.String r1 = "limit"
                java.lang.String r2 = "20"
                r0.<init>(r1, r2)
                kotlin.Pair r1 = new kotlin.Pair
                java.lang.String r2 = "types"
                java.lang.String r3 = "albums,playlists,library-albums,library-playlists,stations"
                r1.<init>(r2, r3)
                kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1}
                java.util.Map r0 = p042bi.H.s(r0)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.QUERY_PARAMS = r0
                return
        }

        public RecentlyPlayedCache(p455w9.InterfaceC6589a r2) {
                r1 = this;
                java.lang.String r0 = "mediaApi"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.mediaApi = r2
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r2 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.INVALID
                r1.cacheState = r2
                Zj.c r2 = Zj.d.a()
                r1.queryMutex = r2
                return
        }

        public static /* synthetic */ p434v6.a a(java.lang.Throwable r0) {
                v6.a r0 = queryAndAppendArtworkUrls$lambda$4(r0)
                return r0
        }

        public static final /* synthetic */ java.lang.Object access$appendLibraryAttributesForLibraryItems(com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation r2) {
                java.lang.Object r0 = r0.appendLibraryAttributesForLibraryItems(r1, r2)
                return r0
        }

        public static final /* synthetic */ java.lang.String access$getTAG$cp() {
                java.lang.String r0 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG
                return r0
        }

        public static final /* synthetic */ java.lang.Object access$queryAndAppendArtworkUrls(com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache r0, java.util.Map r1, kotlin.coroutines.Continuation r2) {
                java.lang.Object r0 = r0.queryAndAppendArtworkUrls(r1, r2)
                return r0
        }

        public static final /* synthetic */ java.lang.Object access$queryAndAppendLibraryAttributes(com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache r0, java.util.List r1, java.util.Map r2, kotlin.coroutines.Continuation r3) {
                java.lang.Object r0 = r0.queryAndAppendLibraryAttributes(r1, r2, r3)
                return r0
        }

        public static final /* synthetic */ java.lang.Object access$queryRecentlyPlayed(com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache r0, boolean r1, kotlin.coroutines.Continuation r2) {
                java.lang.Object r0 = r0.queryRecentlyPlayed(r1, r2)
                return r0
        }

        public static final /* synthetic */ void access$waitForMediaLibraryInitialization(com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache r0) {
                r0.waitForMediaLibraryInitialization()
                return
        }

        private final java.lang.Object appendLibraryAttributesForLibraryItems(com.apple.android.music.mediaapi.repository.MediaApiResponse r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
                r12 = this;
                boolean r0 = r14 instanceof com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1
                if (r0 == 0) goto L13
                r0 = r14
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1 r0 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1 r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1
                r0.<init>(r12, r14)
            L18:
                java.lang.Object r14 = r0.result
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L45
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                p020ai.r.b(r14)
                goto Lcf
            L2c:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L34:
                java.lang.Object r12 = r0.L$2
                java.util.List r12 = (java.util.List) r12
                java.lang.Object r13 = r0.L$1
                java.util.Map r13 = (java.util.Map) r13
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r2 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache) r2
                p020ai.r.b(r14)
                goto Lae
            L45:
                p020ai.r.b(r14)
                java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
                r14.<init>()
                java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                r2.<init>()
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                if (r13 == 0) goto L96
                com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r13.getData()
                if (r13 == 0) goto L96
                int r7 = r13.length
                r8 = 0
            L61:
                if (r8 >= r7) goto L96
                r9 = r13[r8]
                boolean r10 = r9 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
                if (r10 == 0) goto L78
                java.lang.String r10 = r12.getCloudIdFromEntity(r9)
                if (r10 == 0) goto L76
                com.apple.android.medialibrary.library.MediaLibrary$e r11 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
                M6.d r10 = M6.d.b(r11, r10)
                goto L8e
            L76:
                r10 = r5
                goto L8e
            L78:
                boolean r10 = r9 instanceof com.apple.android.music.mediaapi.models.LibraryPlaylist
                if (r10 == 0) goto L76
                java.lang.String r10 = r12.getCloudIdFromEntity(r9)
                if (r10 == 0) goto L76
                r2.put(r10, r9)
                com.apple.android.medialibrary.library.MediaLibrary$e r11 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d r10 = M6.d.b(r11, r10)
                r6.add(r10)
            L8e:
                if (r10 == 0) goto L93
                r14.put(r9, r10)
            L93:
                int r8 = r8 + 1
                goto L61
            L96:
                boolean r13 = r14.isEmpty()
                if (r13 != 0) goto Lb1
                r0.L$0 = r12
                r0.L$1 = r2
                r0.L$2 = r6
                r0.label = r4
                java.lang.Object r13 = r12.queryAndAppendArtworkUrls(r14, r0)
                if (r13 != r1) goto Lab
                goto Lce
            Lab:
                r13 = r2
                r2 = r12
                r12 = r6
            Lae:
                r6 = r12
                r12 = r2
                r2 = r13
            Lb1:
                boolean r13 = r2.isEmpty()
                if (r13 != 0) goto Ld2
                r13 = r6
                java.util.Collection r13 = (java.util.Collection) r13
                boolean r13 = r13.isEmpty()
                if (r13 != 0) goto Ld2
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.label = r3
                java.lang.Object r12 = r12.queryAndAppendLibraryAttributes(r6, r2, r0)
                if (r12 != r1) goto Lcf
            Lce:
                return r1
            Lcf:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            Ld2:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }

        private final java.lang.String getCloudIdFromEntity(com.apple.android.music.mediaapi.models.MediaEntity r2) {
                r1 = this;
                java.lang.String r1 = r2.getUniversalCloudLibraryId()
                java.lang.String r2 = r2.getId()
                if (r1 == 0) goto L12
                int r0 = r1.length()
                if (r0 != 0) goto L11
                goto L12
            L11:
                return r1
            L12:
                if (r2 == 0) goto L1c
                int r1 = r2.length()
                if (r1 != 0) goto L1b
                goto L1c
            L1b:
                return r2
            L1c:
                r1 = 0
                return r1
        }

        private final java.lang.Object queryAndAppendArtworkUrls(java.util.Map<com.apple.android.music.mediaapi.models.MediaEntity, M6.d> r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
                r24 = this;
                r0 = r26
                boolean r1 = r0 instanceof com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1
                if (r1 == 0) goto L15
                r1 = r0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1 r1 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1c
            L15:
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1 r1 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1
                r2 = r24
                r1.<init>(r2, r0)
            L1c:
                java.lang.Object r0 = r1.result
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L37
                if (r3 != r4) goto L2f
                java.lang.Object r1 = r1.L$0
                java.util.Map r1 = (java.util.Map) r1
                p020ai.r.b(r0)
                goto L6b
            L2f:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L37:
                p020ai.r.b(r0)
                com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
                if (r0 == 0) goto L15a
                com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
                boolean r3 = r0.r()
                if (r3 != 0) goto L4a
                goto L15a
            L4a:
                java.util.Collection r3 = r25.values()
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.List r3 = p042bi.v.M0(r3)
                zh.m r0 = r0.q(r3)
                com.apple.android.music.mediaapi.repository.c r3 = new com.apple.android.music.mediaapi.repository.c
                r3.<init>()
                r5 = r25
                r1.L$0 = r5
                r1.label = r4
                java.lang.Object r0 = p515z9.j.c(r0, r3, r1)
                if (r0 != r2) goto L6a
                return r2
            L6a:
                r1 = r5
            L6b:
                v6.a r0 = (p434v6.a) r0
                if (r0 != 0) goto L72
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L72:
                java.util.Set r1 = r1.entrySet()
                java.util.Iterator r1 = r1.iterator()
            L7a:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L157
                java.lang.Object r2 = r1.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getValue()
                M6.d r3 = (M6.d) r3
                java.util.Vector r3 = r0.a(r3)
                if (r3 == 0) goto L131
                boolean r4 = r3.isEmpty()
                if (r4 == 0) goto L9a
                goto L131
            L9a:
                java.lang.Object r4 = r2.getKey()
                com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
                com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
                r5 = 0
                if (r4 == 0) goto Lac
                com.apple.android.music.mediaapi.models.internals.Artwork r4 = r4.getArtwork()
                goto Lad
            Lac:
                r4 = r5
            Lad:
                java.lang.Object r2 = r2.getKey()
                com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
                com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
                if (r2 == 0) goto L7a
                com.apple.android.music.mediaapi.models.internals.Artwork r6 = new com.apple.android.music.mediaapi.models.internals.Artwork
                if (r4 == 0) goto Lc2
                java.lang.Integer r7 = r4.getWidth()
                goto Lc3
            Lc2:
                r7 = r5
            Lc3:
                if (r4 == 0) goto Lca
                java.lang.Integer r8 = r4.getHeight()
                goto Lcb
            Lca:
                r8 = r5
            Lcb:
                r9 = 0
                java.lang.Object r3 = r3.get(r9)
                v6.a$a r3 = (p434v6.a.C0853a) r3
                java.lang.String r9 = r3.f77396b
                if (r4 == 0) goto Ldc
                java.lang.String r3 = r4.getBgColor()
                r10 = r3
                goto Ldd
            Ldc:
                r10 = r5
            Ldd:
                if (r4 == 0) goto Le5
                java.lang.String r3 = r4.getTextColor1()
                r11 = r3
                goto Le6
            Le5:
                r11 = r5
            Le6:
                if (r4 == 0) goto Lee
                java.lang.String r3 = r4.getTextColor2()
                r12 = r3
                goto Lef
            Lee:
                r12 = r5
            Lef:
                if (r4 == 0) goto Lf7
                java.lang.String r3 = r4.getTextColor3()
                r13 = r3
                goto Lf8
            Lf7:
                r13 = r5
            Lf8:
                if (r4 == 0) goto L100
                java.lang.String r3 = r4.getTextColor4()
                r14 = r3
                goto L101
            L100:
                r14 = r5
            L101:
                if (r4 == 0) goto L109
                java.lang.String[] r3 = r4.getImageTraits()
                r15 = r3
                goto L10a
            L109:
                r15 = r5
            L10a:
                if (r4 == 0) goto L113
                java.lang.String[] r3 = r4.getTextGradient()
                r16 = r3
                goto L115
            L113:
                r16 = r5
            L115:
                if (r4 == 0) goto L11b
                com.apple.android.music.mediaapi.models.internals.Gradient r5 = r4.getGradient()
            L11b:
                r17 = r5
                r20 = 0
                r21 = 0
                r18 = 0
                r19 = 0
                r22 = 30720(0x7800, float:4.3048E-41)
                r23 = 0
                r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                r2.setArtwork(r6)
                goto L7a
            L131:
                java.lang.String r3 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG
                java.lang.Object r2 = r2.getKey()
                com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
                java.lang.String r2 = r2.getTitle()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r4.append(r2)
                java.lang.String r2 = " doesn't have artworkInfo in ML"
                r4.append(r2)
                java.lang.String r2 = r4.toString()
                int r2 = android.util.Log.w(r3, r2)
                Nj.K.c(r2)
                goto L7a
            L157:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L15a:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        private static final p434v6.a queryAndAppendArtworkUrls$lambda$4(java.lang.Throwable r1) {
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                r1 = 0
                return r1
        }

        private final java.lang.Object queryAndAppendLibraryAttributes(java.util.List<? extends M6.d> r5, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                r4 = this;
                boolean r0 = r7 instanceof com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1
                if (r0 == 0) goto L13
                r0 = r7
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1 r0 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1 r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1
                r0.<init>(r4, r7)
            L18:
                java.lang.Object r4 = r0.result
                fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r0.label
                r2 = 1
                if (r1 == 0) goto L34
                if (r1 != r2) goto L2c
                java.lang.Object r5 = r0.L$0
                r6 = r5
                java.util.Map r6 = (java.util.Map) r6
                p020ai.r.b(r4)     // Catch: java.lang.Exception -> La3
                goto L5e
            L2c:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L34:
                p020ai.r.b(r4)
                com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
                if (r4 == 0) goto Lad
                com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
                boolean r1 = r4.r()
                if (r1 != 0) goto L46
                goto Lad
            L46:
                N6.i$a r1 = new N6.i$a     // Catch: java.lang.Exception -> La3
                r1.<init>()     // Catch: java.lang.Exception -> La3
                N6.g r1 = r1.a()     // Catch: java.lang.Exception -> La3
                zh.m r4 = r4.D(r5, r1)     // Catch: java.lang.Exception -> La3
                r0.L$0 = r6     // Catch: java.lang.Exception -> La3
                r0.label = r2     // Catch: java.lang.Exception -> La3
                java.lang.Object r4 = p515z9.j.b(r4, r0)     // Catch: java.lang.Exception -> La3
                if (r4 != r7) goto L5e
                return r7
            L5e:
                com.apple.android.medialibrary.results.l r4 = (com.apple.android.medialibrary.results.l) r4     // Catch: java.lang.Exception -> La3
                kotlin.jvm.internal.l.d(r4)
                r5 = 6
                r7 = 0
                r0 = 0
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.p(r4, r7, r0, r5)     // Catch: java.lang.Throwable -> L82
                if (r5 == 0) goto L99
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()     // Catch: java.lang.Throwable -> L82
                if (r5 == 0) goto L99
                int r1 = r5.length     // Catch: java.lang.Throwable -> L82
            L73:
                if (r7 >= r1) goto L99
                r2 = r5[r7]     // Catch: java.lang.Throwable -> L82
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()     // Catch: java.lang.Throwable -> L82
                if (r3 == 0) goto L84
                java.lang.String r3 = r3.getUniversalCloudId()     // Catch: java.lang.Throwable -> L82
                goto L85
            L82:
                r5 = move-exception
                goto L9f
            L84:
                r3 = r0
            L85:
                if (r3 == 0) goto L96
                java.lang.Object r3 = r6.get(r3)     // Catch: java.lang.Throwable -> L82
                com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3     // Catch: java.lang.Throwable -> L82
                if (r3 == 0) goto L96
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r2.getLibraryAttributes()     // Catch: java.lang.Throwable -> L82
                r3.setLibraryAttributes(r2)     // Catch: java.lang.Throwable -> L82
            L96:
                int r7 = r7 + 1
                goto L73
            L99:
                r4.release()
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L9f:
                r4.release()
                throw r5
            La3:
                ei.e r4 = r0.getContext()
                Nj.C1727u0.i(r4)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            Lad:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }

        private final java.lang.Object queryRecentlyPlayed(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                r6 = this;
                boolean r0 = r8 instanceof com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1
                if (r0 == 0) goto L13
                r0 = r8
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1 r0 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1 r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.result
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L56
                if (r2 == r5) goto L46
                if (r2 != r4) goto L3e
                java.lang.Object r6 = r0.L$3
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r6 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache) r6
                java.lang.Object r7 = r0.L$2
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r7 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache) r7
                java.lang.Object r1 = r0.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r2 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache) r2
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> L3c
                r3 = r1
                goto L99
            L3c:
                r6 = r7
                goto L92
            L3e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L46:
                java.lang.Object r6 = r0.L$2
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r6 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache) r6
                java.lang.Object r7 = r0.L$1
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r7 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache) r7
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r2 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache) r2
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> L3c
                goto L7a
            L56:
                p020ai.r.b(r8)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r8 = r6.cacheState
                java.util.Objects.toString(r8)
                r6.waitForMediaLibrary()
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r8 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.REFRESH_IN_PROGRESS
                r6.cacheState = r8
                w9.a r8 = r6.mediaApi     // Catch: java.lang.Exception -> L91
                java.util.Map<java.lang.String, java.lang.String> r2 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.QUERY_PARAMS     // Catch: java.lang.Exception -> L91
                r0.L$0 = r6     // Catch: java.lang.Exception -> L91
                r0.L$1 = r6     // Catch: java.lang.Exception -> L91
                r0.L$2 = r6     // Catch: java.lang.Exception -> L91
                r0.label = r5     // Catch: java.lang.Exception -> L91
                java.lang.Object r8 = r8.B(r2, r7, r0)     // Catch: java.lang.Exception -> L91
                if (r8 != r1) goto L78
                goto L8e
            L78:
                r7 = r6
                r2 = r7
            L7a:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8     // Catch: java.lang.Exception -> L3c
                if (r8 == 0) goto L99
                r0.L$0 = r2     // Catch: java.lang.Exception -> L3c
                r0.L$1 = r8     // Catch: java.lang.Exception -> L3c
                r0.L$2 = r7     // Catch: java.lang.Exception -> L3c
                r0.L$3 = r6     // Catch: java.lang.Exception -> L3c
                r0.label = r4     // Catch: java.lang.Exception -> L3c
                java.lang.Object r7 = r2.appendLibraryAttributesForLibraryItems(r8, r0)     // Catch: java.lang.Exception -> L3c
                if (r7 != r1) goto L8f
            L8e:
                return r1
            L8f:
                r3 = r8
                goto L99
            L91:
                r2 = r6
            L92:
                ei.e r7 = r0.getContext()
                Nj.C1727u0.i(r7)
            L99:
                r6.data = r3
                com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = r2.data
                if (r6 != 0) goto La2
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r6 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.INVALID
                goto La4
            La2:
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r6 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.VALID
            La4:
                r2.cacheState = r6
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r6 = r2.cacheState
                java.util.Objects.toString(r6)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }

        private final void waitForMediaLibrary() {
                r3 = this;
                com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
                if (r0 == 0) goto L10
                com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
                boolean r0 = r0.r()
                r1 = 1
                if (r0 != r1) goto L10
                return
            L10:
                Xh.c r0 = com.apple.android.medialibrary.library.a.f37767F
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$1<T> r1 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$1.INSTANCE
                Kh.j r0 = r0.f(r1)
                java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
                r1 = 10
                Kh.y r0 = r0.o(r1)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$2 r1 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$2
                r1.<init>(r3)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$3<T> r2 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$3.INSTANCE
                Hh.i r0 = r0.j(r1, r2)
                r3.libraryCreationDisposable = r0
                Eh.b.a(r0)
                return
        }

        private final void waitForMediaLibraryInitialization() {
                r4 = this;
                com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
                kotlin.jvm.internal.l.d(r0)
                r1 = r0
                com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$1 r2 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$1
                r2.<init>(r0)
                Xh.c r1 = r1.f37786p
                Kh.j r1 = r1.f(r2)
                java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
                r2 = 10
                Kh.y r1 = r1.o(r2)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$2 r2 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$2
                r2.<init>(r0)
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$3<T> r0 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$3.INSTANCE
                Hh.i r0 = r1.j(r2, r0)
                r4.libraryStateDisposable = r0
                Eh.b.a(r0)
                return
        }

        public final java.lang.Object getData(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r9) {
                r8 = this;
                boolean r0 = r9 instanceof com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1
                if (r0 == 0) goto L13
                r0 = r9
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1 r0 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1 r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1
                r0.<init>(r8, r9)
            L18:
                java.lang.Object r9 = r0.result
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L4b
                if (r2 == r4) goto L3d
                if (r2 != r3) goto L35
                java.lang.Object r8 = r0.L$1
                Zj.a r8 = (Zj.a) r8
                java.lang.Object r0 = r0.L$0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r0 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache) r0
                p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L33
                goto L7a
            L33:
                r9 = move-exception
                goto L91
            L35:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3d:
                java.lang.Object r8 = r0.L$1
                Zj.a r8 = (Zj.a) r8
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r2 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache) r2
                p020ai.r.b(r9)
                r9 = r8
                r8 = r2
                goto L5d
            L4b:
                p020ai.r.b(r9)
                Zj.a r9 = r8.queryMutex
                r0.L$0 = r8
                r0.L$1 = r9
                r0.label = r4
                java.lang.Object r2 = r9.a(r0)
                if (r2 != r1) goto L5d
                goto L77
            L5d:
                java.lang.String r2 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache.TAG     // Catch: java.lang.Throwable -> L7d
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r4 = r8.cacheState     // Catch: java.lang.Throwable -> L7d
                r4.name()     // Catch: java.lang.Throwable -> L7d
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r4 = r8.cacheState     // Catch: java.lang.Throwable -> L7d
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r6 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.VALID     // Catch: java.lang.Throwable -> L7d
                if (r4 == r6) goto L82
                r0.L$0 = r8     // Catch: java.lang.Throwable -> L7d
                r0.L$1 = r9     // Catch: java.lang.Throwable -> L7d
                r0.label = r3     // Catch: java.lang.Throwable -> L7d
                r2 = 0
                java.lang.Object r0 = r8.queryRecentlyPlayed(r2, r0)     // Catch: java.lang.Throwable -> L7d
                if (r0 != r1) goto L78
            L77:
                return r1
            L78:
                r0 = r8
                r8 = r9
            L7a:
                r9 = r8
                r8 = r0
                goto L8b
            L7d:
                r8 = move-exception
                r7 = r9
                r9 = r8
                r8 = r7
                goto L91
            L82:
                java.lang.String r0 = "getData(), data is valid. returning"
                int r0 = android.util.Log.i(r2, r0)     // Catch: java.lang.Throwable -> L7d
                Nj.K.c(r0)     // Catch: java.lang.Throwable -> L7d
            L8b:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = r8.data     // Catch: java.lang.Throwable -> L7d
                r9.b(r5)
                return r8
            L91:
                r8.b(r5)
                throw r9
        }

        public final com.apple.android.music.mediaapi.repository.MediaApiResponse getDataFromCache() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r0.data
                return r0
        }

        public final void invalidate() {
                r1 = this;
                r0 = 0
                r1.data = r0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r0 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.CacheState.INVALID
                r1.cacheState = r0
                Ah.b r0 = r1.libraryStateDisposable
                if (r0 == 0) goto Le
                r0.dispose()
            Le:
                Ah.b r1 = r1.libraryCreationDisposable
                if (r1 == 0) goto L15
                r1.dispose()
            L15:
                return
        }

        public final java.lang.Object refreshAndGetData(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r8) {
                r7 = this;
                boolean r0 = r8 instanceof com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1
                if (r0 == 0) goto L13
                r0 = r8
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1 r0 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1 r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1
                r0.<init>(r7, r8)
            L18:
                java.lang.Object r8 = r0.result
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L4b
                if (r2 == r4) goto L3d
                if (r2 != r3) goto L35
                java.lang.Object r7 = r0.L$1
                Zj.a r7 = (Zj.a) r7
                java.lang.Object r0 = r0.L$0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r0 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache) r0
                p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L33
                goto L71
            L33:
                r8 = move-exception
                goto L7b
            L35:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3d:
                java.lang.Object r7 = r0.L$1
                Zj.a r7 = (Zj.a) r7
                java.lang.Object r2 = r0.L$0
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r2 = (com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.RecentlyPlayedCache) r2
                p020ai.r.b(r8)
                r8 = r7
                r7 = r2
                goto L5d
            L4b:
                p020ai.r.b(r8)
                Zj.a r8 = r7.queryMutex
                r0.L$0 = r7
                r0.L$1 = r8
                r0.label = r4
                java.lang.Object r2 = r8.a(r0)
                if (r2 != r1) goto L5d
                goto L6e
            L5d:
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$CacheState r2 = r7.cacheState     // Catch: java.lang.Throwable -> L77
                r2.name()     // Catch: java.lang.Throwable -> L77
                r0.L$0 = r7     // Catch: java.lang.Throwable -> L77
                r0.L$1 = r8     // Catch: java.lang.Throwable -> L77
                r0.label = r3     // Catch: java.lang.Throwable -> L77
                java.lang.Object r0 = r7.queryRecentlyPlayed(r4, r0)     // Catch: java.lang.Throwable -> L77
                if (r0 != r1) goto L6f
            L6e:
                return r1
            L6f:
                r0 = r7
                r7 = r8
            L71:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = r0.data     // Catch: java.lang.Throwable -> L33
                r7.b(r5)
                return r8
            L77:
                r7 = move-exception
                r6 = r8
                r8 = r7
                r7 = r6
            L7b:
                r7.b(r5)
                throw r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.mediaapi.repository.RecommendationType[] r0 = com.apple.android.music.mediaapi.repository.RecommendationType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.mediaapi.repository.RecommendationType r1 = com.apple.android.music.mediaapi.repository.RecommendationType.RECENTLY_PLAYED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$Companion r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.Companion = r0
            java.lang.String r0 = "WidgetRecommendationsRepositoryImpl"
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.TAG = r0
            return
    }

    public WidgetRecommendationsRepositoryImpl(p455w9.InterfaceC6589a r2) {
            r1 = this;
            java.lang.String r0 = "mediaApi"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.mediaApi = r2
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r0 = new com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache
            r0.<init>(r2)
            r1.recentlyPlayedCache = r0
            return
    }

    public static final /* synthetic */ java.lang.Object access$queryRecommendationModules(com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl r0, com.apple.android.music.mediaapi.repository.RecommendationType r1, java.util.Map r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.queryRecommendationModules(r1, r2, r3)
            return r0
    }

    private final java.lang.Object queryRecommendationModules(com.apple.android.music.mediaapi.repository.RecommendationType r2, java.util.Map<java.lang.String, java.lang.String> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r4) {
            r1 = this;
            w9.a r1 = r1.mediaApi
            java.util.LinkedHashMap r3 = p042bi.H.B(r3)
            java.lang.String r0 = "modules"
            java.lang.String r2 = r2.getModuleName()
            r3.put(r0, r2)
            java.lang.String r2 = "platform"
            java.lang.String r0 = "android"
            r3.put(r2, r0)
            java.lang.String r2 = "timezone"
            java.lang.String r0 = C9.G.f()
            r3.put(r2, r0)
            java.lang.Object r1 = r1.S(r3, r4)
            return r1
    }

    @Override // com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository
    public java.lang.Object queryRecommendationByTypeFromCache(com.apple.android.music.mediaapi.repository.RecommendationType r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
            r0 = this;
            int[] r2 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 != r2) goto L12
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r0 = r0.recentlyPlayedCache
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r0.getDataFromCache()
            return r0
        L12:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository
    public java.lang.Object queryRecommendationsByType(com.apple.android.music.mediaapi.repository.RecommendationType r3, java.util.Map<java.lang.String, java.lang.String> r4, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r5) {
            r2 = this;
            r3.getModuleName()
            int[] r0 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.WhenMappings.$EnumSwitchMapping$0
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 != r1) goto L15
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r2 = r2.recentlyPlayedCache
            java.lang.Object r2 = r2.getData(r5)
            return r2
        L15:
            java.lang.Object r2 = r2.queryRecommendationModules(r3, r4, r5)
            return r2
    }

    @Override // com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository
    public java.lang.Object queryTopCharts(java.util.Map<java.lang.String, java.lang.String> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse> r2) {
            r0 = this;
            w9.a r0 = r0.mediaApi
            java.lang.Object r0 = r0.F(r1, r2)
            return r0
    }

    @Override // com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository
    public java.lang.Object refreshRecommendationsByType(com.apple.android.music.mediaapi.repository.RecommendationType r3, java.util.Map<java.lang.String, java.lang.String> r4, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r5) {
            r2 = this;
            r3.getModuleName()
            int[] r0 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl.WhenMappings.$EnumSwitchMapping$0
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 != r1) goto L15
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r2 = r2.recentlyPlayedCache
            java.lang.Object r2 = r2.refreshAndGetData(r5)
            return r2
        L15:
            java.lang.Object r2 = r2.queryRecommendationModules(r3, r4, r5)
            return r2
    }

    @Override // com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository
    public void reset() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache r0 = r0.recentlyPlayedCache
            r0.invalidate()
            return
    }
}
