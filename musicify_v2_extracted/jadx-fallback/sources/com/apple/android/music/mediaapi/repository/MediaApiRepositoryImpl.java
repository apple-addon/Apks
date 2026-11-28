package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J.\u00101\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0096@¢\u0006\u0004\b1\u00102J<\u00107\u001a\u0004\u0018\u00010\u00182\u0006\u00103\u001a\u00020/2\f\u00105\u001a\b\u0012\u0004\u0012\u00020/042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0096@¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0018092\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b:\u0010;J;\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u00103\u001a\u00020/2\u0006\u0010<\u001a\u00020/2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b=\u0010>JA\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u00103\u001a\u00020/2\f\u00105\u001a\b\u0012\u0004\u0012\u00020/042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b?\u0010@J>\u0010E\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2$\u0010D\u001a \b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0B\u0012\u0006\u0012\u0004\u0018\u00010C0AH\u0082@¢\u0006\u0004\bE\u0010FJ\u001a\u0010G\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bG\u0010HJ\u001a\u0010I\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bI\u0010HJ\u001a\u0010J\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bJ\u0010HJ\u001a\u0010K\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bK\u0010HJ\u0019\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bM\u0010NJ$\u0010R\u001a\u0004\u0018\u00010\u00182\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010Q\u001a\u00020\u001aH\u0082@¢\u0006\u0004\bR\u0010SJ\u001a\u0010T\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bT\u0010HJ\u001a\u0010W\u001a\u0004\u0018\u00010\u00182\u0006\u0010V\u001a\u00020UH\u0082@¢\u0006\u0004\bW\u0010XJ\u001a\u0010Y\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bY\u0010HJ\u001a\u0010Z\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bZ\u0010HJ.\u0010]\u001a\u0004\u0018\u00010\u00182\u0006\u0010V\u001a\u00020U2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0[H\u0082@¢\u0006\u0004\b]\u0010^J\u001c\u0010`\u001a\u0004\u0018\u00010\u00182\b\u0010_\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\b`\u0010aJ\u001a\u0010c\u001a\u0004\u0018\u00010\u00182\u0006\u0010b\u001a\u00020\u0018H\u0082@¢\u0006\u0004\bc\u0010aJ\u001c\u0010e\u001a\u0004\u0018\u00010\u00182\b\u0010d\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\be\u0010aJ\u0019\u0010h\u001a\u00020\f2\b\u0010g\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0004\bh\u0010iJ\u0019\u0010j\u001a\u00020\f2\b\u0010g\u001a\u0004\u0018\u00010fH\u0002¢\u0006\u0004\bj\u0010iJ#\u0010m\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010k2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\bm\u0010nJ\u001a\u0010o\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0082@¢\u0006\u0004\bo\u0010pJ\u001a\u0010q\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0082@¢\u0006\u0004\bq\u0010pJ#\u0010r\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010k2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\br\u0010nJ\u001a\u0010s\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0082@¢\u0006\u0004\bs\u0010pJ\u0019\u0010t\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0002¢\u0006\u0004\bt\u0010uJ\u0019\u0010v\u001a\u00020\f2\b\u0010l\u001a\u0004\u0018\u00010kH\u0002¢\u0006\u0004\bv\u0010uJ\"\u0010x\u001a\u00020\f2\b\u0010w\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@¢\u0006\u0004\bx\u0010yJ&\u0010|\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020z04H\u0082@¢\u0006\u0004\b|\u0010}J\u0010\u0010~\u001a\u00020\fH\u0082@¢\u0006\u0004\b~\u0010\u000eJ\u001a\u0010\u007f\u001a\u00020\f2\b\u0010V\u001a\u0004\u0018\u00010UH\u0082@¢\u0006\u0004\b\u007f\u0010XJ%\u0010\u0081\u0001\u001a\u00020\f2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J%\u0010\u0083\u0001\u001a\u00020\f2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0082\u0001J\u0012\u0010\u0084\u0001\u001a\u00020\fH\u0082@¢\u0006\u0005\b\u0084\u0001\u0010\u000eJ\"\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0082@¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0012\u0010\u0089\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0012\u0010\u008b\u0001\u001a\u00020\u0002H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J,\u0010\u008f\u0001\u001a\u00020\u001a2\u000e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00012\b\u0010_\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0091\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0092\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0093\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0094\u0001R\u0017\u0010\u0095\u0001\u001a\u00020/8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0017\u0010\u0097\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0093\u0001R\u001d\u0010\u009a\u0001\u001a\b0\u0098\u0001j\u0003`\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001¨\u0006\u009c\u0001"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "Lw9/a;", "mediaApi", "Lcom/apple/android/music/mediaapi/cache/MediaApiCache;", "cache", "", "maxCacheSizeInBytes", "Ls9/a;", "errorReporter", "<init>", "(Lw9/a;Lcom/apple/android/music/mediaapi/cache/MediaApiCache;ILs9/a;)V", "", "reset", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "searchSessionType", "LNj/G;", "scope", "LN6/g;", "mediaLibraryQueryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "createMediaApiSearchSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;LNj/G;LN6/g;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mediaApiResponseForSearch", "", "onlyDownloads", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "createMediaApiPlaylistSearchSession", "(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "playlistEditSessionType", "", "playlistId", "Lcom/apple/android/medialibrary/results/l;", "svQueryResults", "parentPid", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "createMediaApiPlaylistEditSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "queryCmd", "Landroidx/lifecycle/H;", "queryEntity", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;", "", "", "extendedParams", "getGroupResponse", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "", "ids", "queryParams", "getEntitiesWithIds", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQj/g;", "queryEntityWithFlow", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;", "id", "getEntity", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroidx/lifecycle/H;", "getEntities", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)Landroidx/lifecycle/H;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "emitter", "performQuery", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMediaLibraryResponse", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalCacheResponse", "getCatalogResponse", "queryFromMediaLibrary", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "createLibraryMediaApiPageIfNeeded", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "LM6/d;", "itemInfo", "withQueryResults", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryFromCache", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "recommendation", "queryRecommendationFromCache", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryFromCatalog", "queryCatalogRecommendations", "", "urlQueryParams", "refreshRecommendation", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "catalogResponse", "adjustCatalogResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libraryResponse", "adjustLibraryResponse", "mergedResponse", "adjustMergedResponse", "Lcom/apple/android/music/mediaapi/models/Album;", "album", "adjustAlbumLibraryAttributes", "(Lcom/apple/android/music/mediaapi/models/Album;)V", "adjustAlbumRelationships", "Lcom/apple/android/music/mediaapi/models/Playlist;", "playlist", "adjustPlaylistRelationships", "(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/medialibrary/results/l;)V", "adjustPlaylistViews", "(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adjustPlaylistItemsAssociations", "addTrackCountToPlaylistIfNeeded", "adjustPlaylistTracksIfNeeded", "adjustPlaylistViewsIfNeeded", "(Lcom/apple/android/music/mediaapi/models/Playlist;)V", "adjustFeaturedArtistView", "mediaApiResponse", "addToCache", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp9/b;", "recommendations", "addRecommendationsToCache", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearRecommendationsCache", "adjustRecommendationModuleIfNeeded", "response", "adjustQueryCmdStatus", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V", "adjustQueryCmdLibrarySourceIfNeeded", "trimCacheIfNeeded", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "queryEntityLibraryMetadata", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLocalResourceCacheEnabled", "()Z", "getMediaApi", "()Lw9/a;", "", "sources", "checkIfCatalogueError", "(Ljava/util/Set;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z", "Lw9/a;", "Lcom/apple/android/music/mediaapi/cache/MediaApiCache;", "I", "Ls9/a;", "TAG", "Ljava/lang/String;", "kEvictionSizeInBytes", "LNj/i0;", "Lkotlinx/coroutines/CloseableCoroutineDispatcher;", "recommendationsCacheDispatcher", "LNj/i0;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiRepositoryImpl implements com.apple.android.music.mediaapi.repository.MediaApiRepository {
    private final java.lang.String TAG;
    private final com.apple.android.music.mediaapi.cache.MediaApiCache cache;
    private final p380s9.a errorReporter;
    private final int kEvictionSizeInBytes;
    private final int maxCacheSizeInBytes;
    private final p455w9.InterfaceC6589a mediaApi;
    private final Nj.AbstractC1704i0 recommendationsCacheDispatcher;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType[] r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.EDITORIAL_GROUPING     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.EDITORIAL_GROUPING_BY_ID     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.APPLE_CURATOR_ID     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.ROOM_ID     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.FROM_PATH     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2", f = "MediaApiRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd $queryCmd;
        final /* synthetic */ java.util.List<p319p9.b> $recommendations;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public AnonymousClass2(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2, java.util.List<p319p9.b> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.AnonymousClass2> r4) {
                r0 = this;
                r0.this$0 = r1
                r0.$queryCmd = r2
                r0.$recommendations = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2 r3 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = r2.this$0
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r2.$queryCmd
                java.util.List<p9.b> r2 = r2.$recommendations
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.AnonymousClass2) r0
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
                int r0 = r3.label
                if (r0 != 0) goto L70
                p020ai.r.b(r4)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r4 = r3.this$0
                com.apple.android.music.mediaapi.cache.MediaApiCache r4 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getCache$p(r4)
                p9.k r4 = r4.c()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r0 = r3.$queryCmd
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getMediaEntity()
                boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.Recommendation
                r2 = 0
                if (r1 == 0) goto L21
                com.apple.android.music.mediaapi.models.Recommendation r0 = (com.apple.android.music.mediaapi.models.Recommendation) r0
                goto L22
            L21:
                r0 = r2
            L22:
                if (r0 == 0) goto L29
                java.lang.String r1 = r0.getId()
                goto L2a
            L29:
                r1 = r2
            L2a:
                if (r1 == 0) goto L4c
                int r1 = r1.length()
                if (r1 != 0) goto L33
                goto L4c
            L33:
                if (r0 == 0) goto L39
                java.lang.String r2 = r0.getParentId()
            L39:
                if (r2 == 0) goto L4c
                int r0 = r2.length()
                if (r0 != 0) goto L42
                goto L4c
            L42:
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r0 = r3.$queryCmd
                boolean r0 = r0.getSeeAll()
                if (r0 != 0) goto L4c
                r0 = 1
                goto L4d
            L4c:
                r0 = 0
            L4d:
                java.util.List<p9.b> r1 = r3.$recommendations
                java.lang.Object r1 = p042bi.v.b0(r1)
                p9.b r1 = (p319p9.b) r1
                java.lang.String r1 = r1.f68168c
                if (r0 != 0) goto L68
                int r0 = r1.length()
                if (r0 <= 0) goto L68
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.PERSONAL_RECOMMENDATIONS
                java.lang.String r0 = r0.getType()
                r4.e(r1, r0)
            L68:
                java.util.List<p9.b> r3 = r3.$recommendations
                r4.d(r3)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L70:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addToCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {1038, 1071, 1082}, m = "addToCache")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public AnonymousClass1(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$addToCache(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustCatalogResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {661}, m = "adjustCatalogResponse")
    public static final class C37801 extends p150gi.c {
        int I$0;
        int I$1;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37801(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37801> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$adjustCatalogResponse(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustLibraryResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {683, 684}, m = "adjustLibraryResponse")
    public static final class C37811 extends p150gi.c {
        int I$0;
        int I$1;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37811(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37811> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$adjustLibraryResponse(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustMergedResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {700}, m = "adjustMergedResponse")
    public static final class C37821 extends p150gi.c {
        int I$0;
        int I$1;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37821(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37821> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$adjustMergedResponse(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {828}, m = "adjustPlaylistItemsAssociations")
    public static final class C37831 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37831(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37831> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$adjustPlaylistItemsAssociations(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {933}, m = "adjustPlaylistTracksIfNeeded")
    public static final class C37841 extends p150gi.c {
        long J$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37841(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37841> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$adjustPlaylistTracksIfNeeded(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2", f = "MediaApiRepositoryImpl.kt", l = {945, 949}, m = "invokeSuspend")
    public static final class C37852 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.mediaapi.models.internals.Relationship $catalogTracksRelationship;
        final /* synthetic */ com.apple.android.music.mediaapi.models.Playlist $playlist;
        final /* synthetic */ java.util.List<M6.d> $tracksItemInfo;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37852(java.util.List<? extends M6.d> r1, com.apple.android.music.mediaapi.models.internals.Relationship r2, com.apple.android.music.mediaapi.models.Playlist r3, com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r4, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37852> r5) {
                r0 = this;
                r0.$tracksItemInfo = r1
                r0.$catalogTracksRelationship = r2
                r0.$playlist = r3
                r0.this$0 = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2
                java.util.List<M6.d> r1 = r6.$tracksItemInfo
                com.apple.android.music.mediaapi.models.internals.Relationship r2 = r6.$catalogTracksRelationship
                com.apple.android.music.mediaapi.models.Playlist r3 = r6.$playlist
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r4 = r6.this$0
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.L$0 = r7
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37852) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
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
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L28
                if (r2 == r4) goto L22
                if (r2 != r3) goto L1a
                java.lang.Object r1 = r0.L$0
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                p020ai.r.b(r20)
                r3 = r20
                goto L93
            L1a:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L22:
                p020ai.r.b(r20)
                r2 = r20
                goto L5f
            L28:
                p020ai.r.b(r20)
                java.lang.Object r2 = r0.L$0
                Nj.G r2 = (Nj.G) r2
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.List<M6.d> r7 = r0.$tracksItemInfo
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                r8 = 25
                java.util.ArrayList r7 = p042bi.v.S(r7, r8)
                java.util.Iterator r7 = r7.iterator()
            L42:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto L56
                java.lang.Object r8 = r7.next()
                java.util.List r8 = (java.util.List) r8
                Nj.O r8 = C9.C1012e.d(r2, r8)
                r6.add(r8)
                goto L42
            L56:
                r0.label = r4
                java.lang.Object r2 = C9.E.b(r6, r0)
                if (r2 != r1) goto L5f
                goto L91
            L5f:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
                com.apple.android.music.mediaapi.models.internals.Relationship r6 = new com.apple.android.music.mediaapi.models.internals.Relationship
                if (r2 == 0) goto L6b
                com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r2.getData()
                r12 = r4
                goto L6c
            L6b:
                r12 = r5
            L6c:
                if (r2 == 0) goto L74
                java.util.Map r4 = r2.getIdsToIndex()
                r13 = r4
                goto L75
            L74:
                r13 = r5
            L75:
                r15 = 0
                r16 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r14 = 0
                r17 = 927(0x39f, float:1.299E-42)
                r18 = 0
                r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
                com.apple.android.music.mediaapi.models.internals.Relationship r4 = r0.$catalogTracksRelationship
                r0.L$0 = r2
                r0.label = r3
                java.io.Serializable r3 = C9.E.p(r4, r6, r0)
                if (r3 != r1) goto L92
            L91:
                return r1
            L92:
                r1 = r2
            L93:
                com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
                if (r3 == 0) goto Lb1
                com.apple.android.music.mediaapi.models.Playlist r2 = r0.$playlist
                if (r2 == 0) goto Lb1
                java.util.Map r4 = r2.getRelationships()
                if (r4 == 0) goto La6
                java.util.LinkedHashMap r4 = p042bi.H.B(r4)
                goto La7
            La6:
                r4 = r5
            La7:
                if (r4 == 0) goto Lae
                java.lang.String r6 = "tracks"
                r4.put(r6, r3)
            Lae:
                r2.setRelationships(r4)
            Lb1:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = r0.this$0
                java.lang.String r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r0)
                if (r1 == 0) goto Lc5
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getData()
                if (r1 == 0) goto Lc5
                int r1 = r1.length
                java.lang.Integer r5 = new java.lang.Integer
                r5.<init>(r1)
            Lc5:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "adjustPlaylistTracksIfNeeded() IO PLAYLISTS COMPLETE trackCount: "
                r1.<init>(r2)
                r1.append(r5)
                java.lang.String r1 = r1.toString()
                int r0 = android.util.Log.d(r0, r1)
                java.lang.Integer r1 = new java.lang.Integer
                r1.<init>(r0)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistViews$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {750}, m = "adjustPlaylistViews")
    public static final class C37861 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37861(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37861> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$adjustPlaylistViews(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {1165, 1210}, m = "adjustRecommendationModuleIfNeeded")
    public static final class C37871 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        java.lang.Object L$7;
        java.lang.Object L$8;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37871(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37871> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$adjustRecommendationModuleIfNeeded(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$clearRecommendationsCache$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$clearRecommendationsCache$2", f = "MediaApiRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    public static final class C37882 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37882(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37882> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$clearRecommendationsCache$2 r1 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$clearRecommendationsCache$2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$clearRecommendationsCache$2 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37882) r0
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
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r1.label
                if (r0 != 0) goto L26
                p020ai.r.b(r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                com.apple.android.music.mediaapi.cache.MediaApiCache r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getCache$p(r2)
                p9.c r2 = r2.b()
                r2.clear()
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r1.this$0
                com.apple.android.music.mediaapi.cache.MediaApiCache r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getCache$p(r1)
                p9.k r1 = r1.c()
                r1.clear()
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
            L26:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getCatalogResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {371, 374}, m = "getCatalogResponse")
    public static final class C37891 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37891(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37891> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getCatalogResponse(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(Landroidx/lifecycle/I;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1", f = "MediaApiRepositoryImpl.kt", l = {1389, 1402, 1415, 1418}, m = "invokeSuspend")
    public static final class C37901 extends p150gi.i implements p308oi.p<androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.util.List<java.lang.String> $ids;
        final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> $queryParams;
        final /* synthetic */ java.lang.String $type;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37901(java.util.List<java.lang.String> r1, com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2, java.lang.String r3, java.util.Map<java.lang.String, java.lang.String> r4, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37901> r5) {
                r0 = this;
                r0.$ids = r1
                r0.this$0 = r2
                r0.$type = r3
                r0.$queryParams = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1
                java.util.List<java.lang.String> r1 = r6.$ids
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r6.this$0
                java.lang.String r3 = r6.$type
                java.util.Map<java.lang.String, java.lang.String> r4 = r6.$queryParams
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.L$0 = r7
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37901) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                androidx.lifecycle.I r1 = (androidx.lifecycle.I) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r14.label
                r2 = 1
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 0
                r7 = 0
                if (r1 == 0) goto L5d
                if (r1 == r2) goto L48
                if (r1 == r5) goto L37
                if (r1 == r4) goto L29
                if (r1 != r3) goto L21
                java.lang.Object r0 = r14.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
                java.lang.Object r14 = r14.L$0
                p9.c r14 = (p319p9.c) r14
                p020ai.r.b(r15)
                goto L1a4
            L21:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L29:
                java.lang.Object r1 = r14.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                java.lang.Object r2 = r14.L$0
                p9.c r2 = (p319p9.c) r2
                p020ai.r.b(r15)
                r15 = r1
                goto L193
            L37:
                java.lang.Object r1 = r14.L$2
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                java.lang.Object r2 = r14.L$1
                p9.c r2 = (p319p9.c) r2
                java.lang.Object r5 = r14.L$0
                androidx.lifecycle.I r5 = (androidx.lifecycle.I) r5
                p020ai.r.b(r15)
                goto L140
            L48:
                java.lang.Object r1 = r14.L$3
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                java.lang.Object r2 = r14.L$2
                p9.c r2 = (p319p9.c) r2
                java.lang.Object r8 = r14.L$1
                java.util.List r8 = (java.util.List) r8
                java.lang.Object r9 = r14.L$0
                androidx.lifecycle.I r9 = (androidx.lifecycle.I) r9
                p020ai.r.b(r15)
                goto Ld8
            L5d:
                p020ai.r.b(r15)
                java.lang.Object r15 = r14.L$0
                r9 = r15
                androidx.lifecycle.I r9 = (androidx.lifecycle.I) r9
                java.util.ArrayList r8 = new java.util.ArrayList
                r8.<init>()
                java.util.List<java.lang.String> r15 = r14.$ids
                java.lang.Iterable r15 = (java.lang.Iterable) r15
                java.util.Iterator r15 = r15.iterator()
            L72:
                boolean r1 = r15.hasNext()
                if (r1 == 0) goto L82
                java.lang.Object r1 = r15.next()
                java.lang.String r1 = (java.lang.String) r1
                r8.add(r1)
                goto L72
            L82:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r15 = r14.this$0
                com.apple.android.music.mediaapi.cache.MediaApiCache r15 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getCache$p(r15)
                p9.c r15 = r15.b()
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r14.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r1)
                r8.size()
                java.util.List<java.lang.String> r1 = r14.$ids
                java.lang.String r10 = r14.$type
                java.util.List r1 = r15.d(r10, r1)
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = C9.G.b(r1)
                if (r1 == 0) goto L11a
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r10 = r14.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r10)
                com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r1.getData()
                if (r10 == 0) goto Lb3
                int r10 = r10.length
                java.lang.Integer r11 = new java.lang.Integer
                r11.<init>(r10)
            Lb3:
                com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r1.getData()
                if (r10 == 0) goto Ldc
                int r10 = r10.length
                int r11 = r8.size()
                if (r10 != r11) goto Ldc
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r10 = r14.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r10)
                r14.L$0 = r9
                r14.L$1 = r8
                r14.L$2 = r15
                r14.L$3 = r1
                r14.label = r2
                java.lang.Object r2 = r9.emit(r1, r14)
                if (r2 != r0) goto Ld7
                goto L1a1
            Ld7:
                r2 = r15
            Ld8:
                r8.clear()
                goto L11b
            Ldc:
                com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r1.getData()
                if (r2 == 0) goto Lf6
                int r10 = r2.length
                r11 = r7
            Le4:
                if (r11 >= r10) goto Lf6
                r12 = r2[r11]
                java.lang.String r12 = r12.getId()
                java.util.Collection r13 = kotlin.jvm.internal.J.a(r8)
                r13.remove(r12)
                int r11 = r11 + 1
                goto Le4
            Lf6:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r14.this$0
                java.lang.String r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r2)
                int r10 = r8.size()
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                java.lang.String r12 = "getEntities() missing "
                r11.<init>(r12)
                r11.append(r10)
                java.lang.String r10 = " ids"
                r11.append(r10)
                java.lang.String r10 = r11.toString()
                int r2 = android.util.Log.d(r2, r10)
                Nj.K.c(r2)
            L11a:
                r2 = r15
            L11b:
                r15 = r8
                java.util.Collection r15 = (java.util.Collection) r15
                boolean r15 = r15.isEmpty()
                if (r15 != 0) goto L1bc
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r15 = r14.this$0
                w9.a r15 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getMediaApi(r15)
                java.lang.String r10 = r14.$type
                java.util.Map<java.lang.String, java.lang.String> r11 = r14.$queryParams
                r14.L$0 = r9
                r14.L$1 = r2
                r14.L$2 = r1
                r14.L$3 = r6
                r14.label = r5
                java.lang.Object r15 = r15.H(r10, r8, r11, r14)
                if (r15 != r0) goto L13f
                goto L1a1
            L13f:
                r5 = r9
            L140:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r15 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r15
                java.util.ArrayList r8 = new java.util.ArrayList
                r8.<init>()
                if (r15 == 0) goto L15b
                com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r15.getData()
                if (r9 == 0) goto L15b
                int r10 = r9.length
                r11 = r7
            L151:
                if (r11 >= r10) goto L15b
                r12 = r9[r11]
                r8.add(r12)
                int r11 = r11 + 1
                goto L151
            L15b:
                if (r1 == 0) goto L16f
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getData()
                if (r1 == 0) goto L16f
                int r9 = r1.length
                r10 = r7
            L165:
                if (r10 >= r9) goto L16f
                r11 = r1[r10]
                r8.add(r11)
                int r10 = r10 + 1
                goto L165
            L16f:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
                r1.<init>()
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = new com.apple.android.music.mediaapi.models.MediaEntity[r7]
                java.lang.Object[] r7 = r8.toArray(r7)
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r7
                r1.setData(r7)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r7 = r14.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r7)
                r14.L$0 = r2
                r14.L$1 = r15
                r14.L$2 = r6
                r14.label = r4
                java.lang.Object r1 = r5.emit(r1, r14)
                if (r1 != r0) goto L193
                goto L1a1
            L193:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r14.this$0
                r14.L$0 = r2
                r14.L$1 = r15
                r14.label = r3
                java.lang.Object r14 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$trimCacheIfNeeded(r1, r14)
                if (r14 != r0) goto L1a2
            L1a1:
                return r0
            L1a2:
                r0 = r15
                r14 = r2
            L1a4:
                java.util.ArrayList r15 = C9.G.s(r0)
                java.util.Iterator r15 = r15.iterator()
            L1ac:
                boolean r0 = r15.hasNext()
                if (r0 == 0) goto L1bc
                java.lang.Object r0 = r15.next()
                p9.a r0 = (p319p9.a) r0
                r14.a(r0)
                goto L1ac
            L1bc:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntitiesWithIds$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {201, 206, 211, 215}, m = "getEntitiesWithIds")
    public static final class C37911 extends p150gi.c {
        long J$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37911(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37911> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.getEntitiesWithIds(r0, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(Landroidx/lifecycle/I;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1", f = "MediaApiRepositoryImpl.kt", l = {1345, 1353, 1356, 1359}, m = "invokeSuspend")
    public static final class C37921 extends p150gi.i implements p308oi.p<androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ java.lang.String $id;
        final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> $queryParams;
        final /* synthetic */ java.lang.String $type;
        int I$0;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37921(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, java.lang.String r2, java.lang.String r3, java.util.Map<java.lang.String, java.lang.String> r4, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37921> r5) {
                r0 = this;
                r0.this$0 = r1
                r0.$id = r2
                r0.$type = r3
                r0.$queryParams = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r6.this$0
                java.lang.String r2 = r6.$id
                java.lang.String r3 = r6.$type
                java.util.Map<java.lang.String, java.lang.String> r4 = r6.$queryParams
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.L$0 = r7
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37921) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                androidx.lifecycle.I r1 = (androidx.lifecycle.I) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r16) {
                r15 = this;
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r15.label
                r7 = 4
                r8 = 3
                r1 = 0
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L57
                if (r0 == r3) goto L45
                if (r0 == r2) goto L35
                if (r0 == r8) goto L28
                if (r0 != r7) goto L20
                java.lang.Object r0 = r15.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
                java.lang.Object r1 = r15.L$0
                p9.c r1 = (p319p9.c) r1
                p020ai.r.b(r16)
                goto Lf8
            L20:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L28:
                java.lang.Object r0 = r15.L$1
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
                java.lang.Object r1 = r15.L$0
                p9.c r1 = (p319p9.c) r1
                p020ai.r.b(r16)
                goto Le9
            L35:
                java.lang.Object r0 = r15.L$1
                p9.c r0 = (p319p9.c) r0
                java.lang.Object r1 = r15.L$0
                androidx.lifecycle.I r1 = (androidx.lifecycle.I) r1
                p020ai.r.b(r16)
                r9 = r0
                r0 = r16
                goto Ld4
            L45:
                int r0 = r15.I$0
                java.lang.Object r4 = r15.L$2
                com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
                java.lang.Object r9 = r15.L$1
                p9.c r9 = (p319p9.c) r9
                java.lang.Object r10 = r15.L$0
                androidx.lifecycle.I r10 = (androidx.lifecycle.I) r10
                p020ai.r.b(r16)
                goto L98
            L57:
                p020ai.r.b(r16)
                java.lang.Object r0 = r15.L$0
                r10 = r0
                androidx.lifecycle.I r10 = (androidx.lifecycle.I) r10
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = r15.this$0
                com.apple.android.music.mediaapi.cache.MediaApiCache r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getCache$p(r0)
                p9.c r9 = r0.b()
                java.lang.String r0 = r15.$id
                java.lang.String r4 = r15.$type
                java.util.Map<java.lang.String, java.lang.String> r11 = r15.$queryParams
                int r11 = r11.hashCode()
                p9.a r0 = r9.e(r11, r0, r4)
                java.util.List r0 = Bd.c.l(r0)
                com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = C9.G.b(r0)
                if (r4 == 0) goto Laf
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = r15.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r0)
                r15.L$0 = r10
                r15.L$1 = r9
                r15.L$2 = r4
                r15.I$0 = r1
                r15.label = r3
                java.lang.Object r0 = r10.emit(r4, r15)
                if (r0 != r6) goto L97
                goto Lf7
            L97:
                r0 = r1
            L98:
                java.lang.Long r4 = r4.getExpiration()
                if (r4 == 0) goto La3
                long r11 = r4.longValue()
                goto La5
            La3:
                r11 = 0
            La5:
                long r13 = C9.G.e()
                int r4 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r4 >= 0) goto Lae
                r1 = r3
            Lae:
                r3 = r0
            Laf:
                if (r1 != 0) goto Lb3
                if (r3 == 0) goto L110
            Lb3:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = r15.this$0
                w9.a r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getMediaApi(r0)
                java.lang.String r1 = r15.$type
                java.lang.String r3 = r15.$id
                java.util.Map<java.lang.String, java.lang.String> r4 = r15.$queryParams
                r15.L$0 = r10
                r15.L$1 = r9
                r11 = 0
                r15.L$2 = r11
                r15.label = r2
                r2 = r3
                java.lang.String r3 = ""
                r5 = r15
                java.lang.Object r0 = r0.f(r1, r2, r3, r4, r5)
                if (r0 != r6) goto Ld3
                goto Lf7
            Ld3:
                r1 = r10
            Ld4:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r15.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r2)
                r15.L$0 = r9
                r15.L$1 = r0
                r15.label = r8
                java.lang.Object r1 = r1.emit(r0, r15)
                if (r1 != r6) goto Le8
                goto Lf7
            Le8:
                r1 = r9
            Le9:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r15.this$0
                r15.L$0 = r1
                r15.L$1 = r0
                r15.label = r7
                java.lang.Object r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$trimCacheIfNeeded(r2, r15)
                if (r2 != r6) goto Lf8
            Lf7:
                return r6
            Lf8:
                java.util.ArrayList r0 = C9.G.s(r0)
                java.util.Iterator r0 = r0.iterator()
            L100:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L110
                java.lang.Object r2 = r0.next()
                p9.a r2 = (p319p9.a) r2
                r1.a(r2)
                goto L100
            L110:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getGroupResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {165, 169, 173, 177, 181, 184}, m = "getGroupResponse")
    public static final class C37931 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37931(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37931> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.getGroupResponse(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getLocalCacheResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {352, 355, 361}, m = "getLocalCacheResponse")
    public static final class C37941 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37941(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37941> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getLocalCacheResponse(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getMediaLibraryResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {335}, m = "getMediaLibraryResponse")
    public static final class C37951 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37951(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37951> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getMediaLibraryResponse(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$performQuery$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {244, 249, 252, 261, 271, 270, 285, 294, 301, 304, 304, 311, 316, 320}, m = "performQuery")
    public static final class C37961 extends p150gi.c {
        long J$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37961(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37961> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$performQuery(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryCatalogRecommendations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {604, 607, 610, 614}, m = "queryCatalogRecommendations")
    public static final class C37971 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37971(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37971> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$queryCatalogRecommendations(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/I;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(Landroidx/lifecycle/I;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1", f = "MediaApiRepositoryImpl.kt", l = {138, 146, 154}, m = "invokeSuspend")
    public static final class C37981 extends p150gi.i implements p308oi.p<androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd $queryCmd;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1", f = "MediaApiRepositoryImpl.kt", l = {147}, m = "invokeSuspend")
        public static final class C05431 extends p150gi.i implements p308oi.p<com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse> $$this$liveData;
            /* synthetic */ java.lang.Object L$0;
            int label;

            public C05431(androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37981.C05431> r2) {
                    r0 = this;
                    r0.$$this$liveData = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1
                    androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1 = r1.$$this$liveData
                    r0.<init>(r1, r3)
                    r0.L$0 = r2
                    return r0
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37981.C05431) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ java.lang.Object invoke(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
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
                    goto L27
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    java.lang.Object r4 = r3.L$0
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
                    androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1 = r3.$$this$liveData
                    r3.label = r2
                    java.lang.Object r3 = r1.emit(r4, r3)
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public C37981(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37981> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$queryCmd = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r2.this$0
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2 = r2.$queryCmd
                r0.<init>(r1, r2, r4)
                r0.L$0 = r3
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37981) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.lifecycle.I<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                androidx.lifecycle.I r1 = (androidx.lifecycle.I) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2a
                if (r1 == r4) goto L26
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                p020ai.r.b(r8)
                goto L9c
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1d:
                java.lang.Object r1 = r7.L$0
                androidx.lifecycle.I r1 = (androidx.lifecycle.I) r1
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> L85
                goto L9c
            L26:
                p020ai.r.b(r8)
                goto L6e
            L2a:
                p020ai.r.b(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                androidx.lifecycle.I r1 = (androidx.lifecycle.I) r1
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r8 = r7.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r8)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r7.$queryCmd
                java.util.Set r8 = r8.getSources()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r6 = r7.$queryCmd
                r6.getForceRefresh()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r6 = r7.$queryCmd
                com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.getMediaEntity()
                if (r6 == 0) goto L4d
                r6.getId()
            L4d:
                java.util.Objects.toString(r8)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r7.$queryCmd
                com.apple.android.music.mediaapi.models.MediaEntity r8 = r8.getMediaEntity()
                if (r8 != 0) goto L71
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r7.$queryCmd
                boolean r8 = r8.isCustomPath()
                if (r8 != 0) goto L71
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r8 = r7.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r8)
                r7.label = r4
                java.lang.Object r7 = r1.emit(r5, r7)
                if (r7 != r0) goto L6e
                goto L9b
            L6e:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L71:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r8 = r7.this$0     // Catch: java.lang.Exception -> L85
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r4 = r7.$queryCmd     // Catch: java.lang.Exception -> L85
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1 r6 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1$1     // Catch: java.lang.Exception -> L85
                r6.<init>(r1, r5)     // Catch: java.lang.Exception -> L85
                r7.L$0 = r1     // Catch: java.lang.Exception -> L85
                r7.label = r3     // Catch: java.lang.Exception -> L85
                java.lang.Object r7 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$performQuery(r8, r4, r6, r7)     // Catch: java.lang.Exception -> L85
                if (r7 != r0) goto L9c
                goto L9b
            L85:
                ei.e r8 = r7.getContext()
                Nj.C1727u0.i(r8)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r8 = r7.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r8)
                r7.L$0 = r5
                r7.label = r2
                java.lang.Object r7 = r1.emit(r5, r7)
                if (r7 != r0) goto L9c
            L9b:
                return r0
            L9c:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityLibraryMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {1310}, m = "queryEntityLibraryMetadata")
    public static final class C37991 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C37991(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37991> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$queryEntityLibraryMetadata(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LQj/h;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<anonymous>", "(LQj/h;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1", f = "MediaApiRepositoryImpl.kt", l = {224, 228}, m = "invokeSuspend")
    public static final class C38001 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd $queryCmd;
        private /* synthetic */ java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1", f = "MediaApiRepositoryImpl.kt", l = {229}, m = "invokeSuspend")
        public static final class C05441 extends p150gi.i implements p308oi.p<com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ Qj.InterfaceC1833h<com.apple.android.music.mediaapi.repository.MediaApiResponse> $$this$flow;
            /* synthetic */ java.lang.Object L$0;
            int label;

            public C05441(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38001.C05441> r2) {
                    r0 = this;
                    r0.$$this$flow = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1
                    Qj.h<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1 = r1.$$this$flow
                    r0.<init>(r1, r3)
                    r0.L$0 = r2
                    return r0
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38001.C05441) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ java.lang.Object invoke(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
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
                    goto L27
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    java.lang.Object r4 = r3.L$0
                    com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
                    Qj.h<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1 = r3.$$this$flow
                    r3.label = r2
                    java.lang.Object r3 = r1.emit(r4, r3)
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public C38001(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38001> r3) {
                r0 = this;
                r0.$queryCmd = r1
                r0.this$0 = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r2.$queryCmd
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r2.this$0
                r0.<init>(r1, r2, r4)
                r0.L$0 = r3
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38001) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)
                goto L57
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                p020ai.r.b(r7)
                goto L42
            L1c:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.L$0
                Qj.h r7 = (Qj.InterfaceC1833h) r7
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r6.$queryCmd
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getMediaEntity()
                r4 = 0
                if (r1 != 0) goto L45
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r6.$queryCmd
                boolean r1 = r1.isCustomPath()
                if (r1 != 0) goto L45
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r6.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r1)
                r6.label = r3
                java.lang.Object r6 = r7.emit(r4, r6)
                if (r6 != r0) goto L42
                goto L56
            L42:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L45:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r6.this$0
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r3 = r6.$queryCmd
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1 r5 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1$1
                r5.<init>(r7, r4)
                r6.label = r2
                java.lang.Object r6 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$performQuery(r1, r3, r5, r6)
                if (r6 != r0) goto L57
            L56:
                return r0
            L57:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LQj/h;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "e", "", "<anonymous>", "(LQj/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$2", f = "MediaApiRepositoryImpl.kt", l = {236}, m = "invokeSuspend")
    public static final class C38012 extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        private /* synthetic */ java.lang.Object L$0;
        /* synthetic */ java.lang.Object L$1;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C38012(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38012> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2, java.lang.Throwable r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$2 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r1.this$0
                r0.<init>(r1, r4)
                r0.L$0 = r2
                r0.L$1 = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p308oi.q
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                java.lang.Object r0 = r0.invoke2(r1, r2, r3)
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
                goto L31
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.L$0
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                java.lang.Object r1 = r3.L$1
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r3.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r1)
                r1 = 0
                r3.L$0 = r1
                r3.label = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L31
                return r0
            L31:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {502, 515}, m = "queryFromCache")
    public static final class C38021 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C38021(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38021> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$queryFromCache(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCatalog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {559, 577, 581, 584}, m = "queryFromCatalog")
    public static final class C38031 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C38031(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38031> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$queryFromCatalog(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromMediaLibrary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {389, 406, 423, 428, 433}, m = "queryFromMediaLibrary")
    public static final class C38041 extends p150gi.c {
        int I$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C38041(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38041> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$queryFromMediaLibrary(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryLibraryEntityMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {480}, m = "queryLibraryEntityMetadata")
    public static final class C38051 extends p150gi.c {
        boolean Z$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C38051(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38051> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.result = r3
                int r3 = r2.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.label = r3
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r3 = r2.this$0
                r0 = 0
                r1 = 0
                java.lang.Object r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$queryLibraryEntityMetadata(r3, r0, r1, r2)
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2", f = "MediaApiRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    public static final class C38062 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation $recommendation;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C38062(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, com.apple.android.music.mediaapi.models.Recommendation r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38062> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.$recommendation = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2 r2 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = r1.this$0
                com.apple.android.music.mediaapi.models.Recommendation r1 = r1.$recommendation
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38062) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r0 = r2.label
                if (r0 != 0) goto L5e
                p020ai.r.b(r3)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r3 = r2.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r3)
                com.apple.android.music.mediaapi.models.Recommendation r3 = r2.$recommendation
                r3.getId()
                com.apple.android.music.mediaapi.models.Recommendation r3 = r2.$recommendation
                r3.getParentId()
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r3 = r2.this$0
                com.apple.android.music.mediaapi.cache.MediaApiCache r3 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getCache$p(r3)
                p9.k r3 = r3.c()
                com.apple.android.music.mediaapi.models.Recommendation r0 = r2.$recommendation
                boolean r0 = r0.useParentId()
                if (r0 == 0) goto L3c
                com.apple.android.music.mediaapi.models.Recommendation r2 = r2.$recommendation
                java.lang.String r2 = r2.getParentId()
                kotlin.jvm.internal.l.d(r2)
                java.util.List r2 = r3.b(r2)
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = C9.G.r(r2)
                return r2
            L3c:
                com.apple.android.music.mediaapi.models.Recommendation r0 = r2.$recommendation
                java.lang.String r0 = r0.getId()
                java.lang.String r1 = ""
                if (r0 != 0) goto L47
                r0 = r1
            L47:
                com.apple.android.music.mediaapi.models.Recommendation r2 = r2.$recommendation
                java.lang.String r2 = r2.getParentId()
                if (r2 != 0) goto L50
                goto L51
            L50:
                r1 = r2
            L51:
                p9.b r2 = r3.c(r0, r1)
                java.util.List r2 = Bd.c.l(r2)
                com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = C9.G.r(r2)
                return r2
            L5e:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                r2.<init>(r3)
                throw r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "<anonymous>", "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2", f = "MediaApiRepositoryImpl.kt", l = {630}, m = "invokeSuspend")
    public static final class C38072 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {
        final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation $recommendation;
        final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> $urlQueryParams;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C38072(java.util.Map<java.lang.String, java.lang.String> r1, com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2, com.apple.android.music.mediaapi.models.Recommendation r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38072> r4) {
                r0 = this;
                r0.$urlQueryParams = r1
                r0.this$0 = r2
                r0.$recommendation = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2 r3 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2
                java.util.Map<java.lang.String, java.lang.String> r0 = r2.$urlQueryParams
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r2.this$0
                com.apple.android.music.mediaapi.models.Recommendation r2 = r2.$recommendation
                r3.<init>(r0, r1, r2, r4)
                return r3
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38072) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L3b
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                java.util.Map<java.lang.String, java.lang.String> r6 = r5.$urlQueryParams
                java.lang.String r1 = "action"
                java.lang.String r3 = "refresh"
                r6.put(r1, r3)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r6 = r5.this$0
                w9.a r6 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getMediaApi(r6)
                com.apple.android.music.mediaapi.models.Recommendation r1 = r5.$recommendation
                java.lang.String r1 = r1.getId()
                kotlin.jvm.internal.l.d(r1)
                java.util.Map<java.lang.String, java.lang.String> r3 = r5.$urlQueryParams
                r5.label = r2
                java.lang.Object r6 = r6.P(r5, r1, r3)
                if (r6 != r0) goto L3b
                return r0
            L3b:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
                r0 = 0
                if (r6 == 0) goto L45
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r6.getData()
                goto L46
            L45:
                r1 = r0
            L46:
                if (r1 == 0) goto Lb4
                int r1 = r1.length
                if (r1 != 0) goto L4c
                goto Lb4
            L4c:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = r5.this$0
                com.apple.android.music.mediaapi.cache.MediaApiCache r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getCache$p(r1)
                p9.k r1 = r1.c()
                com.apple.android.music.mediaapi.models.Recommendation r2 = r5.$recommendation
                java.lang.String r2 = r2.getId()
                kotlin.jvm.internal.l.d(r2)
                com.apple.android.music.mediaapi.models.Recommendation r3 = r5.$recommendation
                java.lang.String r3 = r3.getParentId()
                kotlin.jvm.internal.l.d(r3)
                p9.b r2 = r1.c(r2, r3)
                r3 = 0
                if (r6 == 0) goto L77
                com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r6.getData()
                if (r4 == 0) goto L77
                r0 = r4[r3]
            L77:
                java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Recommendation"
                kotlin.jvm.internal.l.e(r0, r4)
                com.apple.android.music.mediaapi.models.Recommendation r0 = (com.apple.android.music.mediaapi.models.Recommendation) r0
                if (r2 == 0) goto L88
                int r3 = r2.f68169d
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r3)
                goto L8d
            L88:
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r3)
            L8d:
                r0.setIndex(r4)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = r5.this$0
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.access$getTAG$p(r0)
                com.apple.android.music.mediaapi.models.Recommendation r0 = r5.$recommendation
                r0.getId()
                com.apple.android.music.mediaapi.models.Recommendation r0 = r5.$recommendation
                r0.getParentId()
                if (r2 == 0) goto La8
                int r0 = r2.f68169d
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r0)
            La8:
                com.apple.android.music.mediaapi.models.Recommendation r5 = r5.$recommendation
                java.lang.String r5 = r5.getId()
                kotlin.jvm.internal.l.d(r5)
                r1.a(r5)
            Lb4:
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$reset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl", f = "MediaApiRepositoryImpl.kt", l = {113, 114}, m = "reset")
    public static final class C38081 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl this$0;

        public C38081(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38081> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = r1.this$0
                java.lang.Object r1 = r2.reset(r1)
                return r1
        }
    }

    public MediaApiRepositoryImpl(p455w9.InterfaceC6589a r2, com.apple.android.music.mediaapi.cache.MediaApiCache r3, int r4, p380s9.a r5) {
            r1 = this;
            java.lang.String r0 = "mediaApi"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "cache"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "errorReporter"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.mediaApi = r2
            r1.cache = r3
            r1.maxCacheSizeInBytes = r4
            r1.errorReporter = r5
            java.lang.String r2 = "MediaApiRepo"
            r1.TAG = r2
            double r2 = (double) r4
            r4 = 4598175219545276416(0x3fd0000000000000, double:0.25)
            double r2 = r2 * r4
            int r2 = (int) r2
            r1.kEvictionSizeInBytes = r2
            java.lang.String r2 = "CachedRecommendations"
            Nj.j0 r2 = Gj.r.h(r2)
            r1.recommendationsCacheDispatcher = r2
            return
    }

    public /* synthetic */ MediaApiRepositoryImpl(p455w9.InterfaceC6589a r1, com.apple.android.music.mediaapi.cache.MediaApiCache r2, int r3, p380s9.a r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r0 = this;
            r5 = r5 & 4
            if (r5 == 0) goto L6
            r3 = 10485760(0xa00000, float:1.469368E-38)
        L6:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ com.apple.android.medialibrary.results.l a(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, java.lang.Throwable r1) {
            com.apple.android.medialibrary.results.l r0 = adjustRecommendationModuleIfNeeded$lambda$32$lambda$28(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$addRecommendationsToCache(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, java.util.List r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.addRecommendationsToCache(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$addToCache(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.addToCache(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$adjustCatalogResponse(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.adjustCatalogResponse(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$adjustLibraryResponse(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.adjustLibraryResponse(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$adjustMergedResponse(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.adjustMergedResponse(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$adjustPlaylistItemsAssociations(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.models.Playlist r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.adjustPlaylistItemsAssociations(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$adjustPlaylistTracksIfNeeded(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.models.Playlist r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.adjustPlaylistTracksIfNeeded(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$adjustPlaylistViews(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.models.Playlist r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.adjustPlaylistViews(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$adjustRecommendationModuleIfNeeded(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.models.Recommendation r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.adjustRecommendationModuleIfNeeded(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$clearRecommendationsCache(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.clearRecommendationsCache(r1)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.cache.MediaApiCache access$getCache$p(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0) {
            com.apple.android.music.mediaapi.cache.MediaApiCache r0 = r0.cache
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getCatalogResponse(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.getCatalogResponse(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getLocalCacheResponse(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.getLocalCacheResponse(r1, r2)
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0) {
            w9.a r0 = r0.getMediaApi()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getMediaLibraryResponse(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.getMediaLibraryResponse(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$performQuery(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, p308oi.p r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.performQuery(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryCatalogRecommendations(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.queryCatalogRecommendations(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryEntityLibraryMetadata(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.models.MediaEntity r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.queryEntityLibraryMetadata(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryFromCache(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.queryFromCache(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryFromCatalog(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.queryFromCatalog(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryFromMediaLibrary(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.queryFromMediaLibrary(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryLibraryEntityMetadata(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, M6.d r1, boolean r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.queryLibraryEntityMetadata(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryRecommendationFromCache(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.models.Recommendation r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.queryRecommendationFromCache(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$refreshRecommendation(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, com.apple.android.music.mediaapi.models.Recommendation r1, java.util.Map r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.refreshRecommendation(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$trimCacheIfNeeded(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.trimCacheIfNeeded(r1)
            return r0
    }

    private final java.lang.Object addRecommendationsToCache(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r4, java.util.List<p319p9.b> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r3 = this;
            Nj.i0 r0 = r3.recommendationsCacheDispatcher
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2 r1 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r6)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L11
            return r3
        L11:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private final java.lang.Object addToCache(com.apple.android.music.mediaapi.repository.MediaApiResponse r17, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r19
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.AnonymousClass1
            if (r3 == 0) goto L19
            r3 = r2
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addToCache$1 r3 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.AnonymousClass1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.label = r4
            goto L1e
        L19:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addToCache$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addToCache$1
            r3.<init>(r1, r2)
        L1e:
            java.lang.Object r2 = r3.result
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 1
            r7 = 3
            r8 = 2
            r9 = 0
            if (r5 == 0) goto L68
            if (r5 == r6) goto L51
            if (r5 == r8) goto L41
            if (r5 != r7) goto L39
            java.lang.Object r0 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r0
            p020ai.r.b(r2)
            goto L187
        L39:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.Object r0 = r3.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r1 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r1
            p020ai.r.b(r2)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            goto L157
        L4e:
            r0 = move-exception
            goto L173
        L51:
            java.lang.Object r0 = r3.L$2
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r0 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r0
            java.lang.Object r1 = r3.L$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            java.lang.Object r5 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r5 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r5
            p020ai.r.b(r2)     // Catch: android.database.sqlite.SQLiteFullException -> L64 java.lang.Exception -> L16e
            r2 = r0
            r0 = r1
            r1 = r5
            goto L8c
        L64:
            r0 = move-exception
            r1 = r5
            goto L173
        L68:
            p020ai.r.b(r2)
            if (r0 == 0) goto L72
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r0.getData()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            goto L73
        L72:
            r2 = r9
        L73:
            if (r2 == 0) goto L16b
            int r2 = r2.length     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r2 != 0) goto L7a
            goto L16b
        L7a:
            r3.L$0 = r1     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r3.L$1 = r0     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r2 = r18
            r3.L$2 = r2     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r3.label = r6     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.lang.Object r5 = r1.trimCacheIfNeeded(r3)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r5 != r4) goto L8c
            goto L185
        L8c:
            if (r0 == 0) goto L93
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r0.getData()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            goto L94
        L93:
            r5 = r9
        L94:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r6.<init>()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r10.<init>()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            kotlin.jvm.internal.l.d(r5)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            int r11 = r5.length     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r12 = 0
        La3:
            if (r12 >= r11) goto L140
            r13 = r5[r12]     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.lang.String r14 = r13.getId()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r14 == 0) goto L13a
            int r14 = r14.length()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r14 != 0) goto Lb5
            goto L13a
        Lb5:
            java.lang.String r14 = r13.getType()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r14 == 0) goto L13a
            int r14 = r14.length()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r14 != 0) goto Lc3
            goto L13a
        Lc3:
            java.lang.String r14 = r13.getType()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            com.apple.android.music.mediaapi.models.Type r15 = com.apple.android.music.mediaapi.models.Type.PERSONAL_RECOMMENDATIONS     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.lang.String r15 = r15.getType()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            boolean r14 = kotlin.jvm.internal.l.c(r14, r15)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r14 == 0) goto L11c
            boolean r14 = r13 instanceof com.apple.android.music.mediaapi.models.Recommendation     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r14 == 0) goto Ldb
            r14 = r13
            com.apple.android.music.mediaapi.models.Recommendation r14 = (com.apple.android.music.mediaapi.models.Recommendation) r14     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            goto Ldc
        Ldb:
            r14 = r9
        Ldc:
            java.lang.String r15 = r1.TAG     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r14 == 0) goto Le3
            r14.getId()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
        Le3:
            if (r14 == 0) goto Le8
            r14.getParentId()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
        Le8:
            if (r14 == 0) goto Lef
            java.lang.Integer r14 = r14.getIndex()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            goto Lf0
        Lef:
            r14 = r9
        Lf0:
            if (r14 == 0) goto Lf8
            int r15 = r14.intValue()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r15 > 0) goto L102
        Lf8:
            int r14 = r6.size()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.lang.Integer r15 = new java.lang.Integer     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r15.<init>(r14)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r14 = r15
        L102:
            int r14 = r14.intValue()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.lang.Long r15 = r0.getExpiration()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            com.apple.android.music.mediaapi.models.internals.Meta r7 = r0.getMeta()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.util.Map r8 = r2.getUrlQueryParams()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            p9.b r7 = D1.b.d(r13, r14, r15, r7, r8)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r7 == 0) goto L13a
            r6.add(r7)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            goto L13a
        L11c:
            java.lang.String r7 = r1.TAG     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r13.getType()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r13.getId()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.util.Map r7 = r2.getUrlQueryParams()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.util.Objects.toString(r7)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.lang.Long r7 = r0.getExpiration()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.util.Map r8 = r2.getUrlQueryParams()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            p9.a r7 = Bi.e.k(r13, r7, r8)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r10.add(r7)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
        L13a:
            int r12 = r12 + 1
            r7 = 3
            r8 = 2
            goto La3
        L140:
            boolean r0 = r6.isEmpty()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r0 != 0) goto L158
            r3.L$0 = r1     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r3.L$1 = r10     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r3.L$2 = r9     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r0 = 2
            r3.label = r0     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            java.lang.Object r0 = r1.addRecommendationsToCache(r2, r6, r3)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r0 != r4) goto L156
            goto L185
        L156:
            r0 = r10
        L157:
            r10 = r0
        L158:
            r0 = r10
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            boolean r0 = r0.isEmpty()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            if (r0 != 0) goto L190
            com.apple.android.music.mediaapi.cache.MediaApiCache r0 = r1.cache     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            p9.c r0 = r0.b()     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            r0.f(r10)     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            goto L190
        L16b:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: android.database.sqlite.SQLiteFullException -> L4e java.lang.Exception -> L16e
            return r0
        L16e:
            r0 = move-exception
            r0.printStackTrace()
            goto L190
        L173:
            r0.printStackTrace()
            r3.L$0 = r1
            r3.L$1 = r9
            r3.L$2 = r9
            r2 = 3
            r3.label = r2
            java.lang.Object r0 = r1.clearRecommendationsCache(r3)
            if (r0 != r4) goto L186
        L185:
            return r4
        L186:
            r0 = r1
        L187:
            com.apple.android.music.mediaapi.cache.MediaApiCache r0 = r0.cache
            p9.c r0 = r0.b()
            r0.clear()
        L190:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final void addTrackCountToPlaylistIfNeeded(com.apple.android.music.mediaapi.models.Playlist r12, com.apple.android.medialibrary.results.l r13) {
            r11 = this;
            r11 = 0
            if (r12 == 0) goto L18
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r12.getAttributes()
            if (r0 == 0) goto L18
            if (r13 == 0) goto L14
            int r13 = r13.getItemCount()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            goto L15
        L14:
            r13 = r11
        L15:
            r0.setTrackCount(r13)
        L18:
            if (r12 == 0) goto L1f
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r13 = r12.getLibraryAttributes()
            goto L20
        L1f:
            r13 = r11
        L20:
            boolean r0 = r13 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r0 == 0) goto L27
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r13 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r13
            goto L28
        L27:
            r13 = r11
        L28:
            if (r13 == 0) goto L9c
            boolean r13 = r13.isSmart()
            r0 = 1
            if (r13 != r0) goto L9c
            java.util.Map r13 = r12.getRelationships()
            r0 = 0
            if (r13 == 0) goto L83
            java.lang.String r2 = "tracks"
            java.lang.Object r13 = r13.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r13 = (com.apple.android.music.mediaapi.models.internals.Relationship) r13
            if (r13 == 0) goto L83
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r13.getEntities()
            if (r13 == 0) goto L83
            int r2 = r13.length
            r3 = 0
            r4 = r0
        L4c:
            if (r3 >= r2) goto L82
            r6 = r13[r3]
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r6.getLibraryAttributes()
            boolean r8 = r7 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r8 == 0) goto L5b
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r7
            goto L5c
        L5b:
            r7 = r11
        L5c:
            if (r7 == 0) goto L7f
            long r8 = r7.getAssetAdamId()
            java.lang.Integer r7 = r7.getEndPointType()
            if (r7 != 0) goto L69
            goto L75
        L69:
            int r7 = r7.intValue()
            r10 = 3
            if (r7 != r10) goto L75
            java.lang.String r6 = r6.getId()
            goto L76
        L75:
            r6 = r11
        L76:
            int r7 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r7 != 0) goto L7f
            if (r6 != 0) goto L7f
            r6 = 1
            long r4 = r4 + r6
        L7f:
            int r3 = r3 + 1
            goto L4c
        L82:
            r0 = r4
        L83:
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r12.getAttributes()
            if (r13 == 0) goto L8c
            r13.getTrackCount()
        L8c:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r12.getLibraryAttributes()
            boolean r13 = r12 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r13 == 0) goto L97
            r11 = r12
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r11
        L97:
            if (r11 == 0) goto L9c
            r11.setNonCollaborativeTracksCount(r0)
        L9c:
            return
    }

    private final void adjustAlbumLibraryAttributes(com.apple.android.music.mediaapi.models.Album r5) {
            r4 = this;
            r4 = 0
            if (r5 == 0) goto L8
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r5.getLibraryAttributes()
            goto L9
        L8:
            r0 = r4
        L9:
            if (r0 == 0) goto L3a
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r5.getAttributes()
            r2 = 0
            if (r1 == 0) goto L1d
            java.lang.Integer r1 = r1.getTrackCount()
            if (r1 == 0) goto L1d
            int r1 = r1.intValue()
            goto L1e
        L1d:
            r1 = r2
        L1e:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            boolean r3 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r3 == 0) goto L29
            r4 = r5
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
        L29:
            if (r4 == 0) goto L30
            int r4 = r4.getLibraryItemCount()
            goto L31
        L30:
            r4 = r2
        L31:
            if (r1 != r4) goto L34
            r2 = 1
        L34:
            r0.setInMyLibrary(r2)
            r0.getInMyLibrary()
        L3a:
            return
    }

    private final void adjustAlbumRelationships(com.apple.android.music.mediaapi.models.Album r206) {
            r205 = this;
            r0 = 0
            if (r206 == 0) goto L8
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r206.getLibraryAttributes()
            goto L9
        L8:
            r1 = r0
        L9:
            java.lang.String r2 = ""
            r3 = 0
            java.lang.String r4 = "tracks"
            if (r1 == 0) goto L2a6
            if (r206 == 0) goto L15
            r1 = r206
            goto L16
        L15:
            r1 = r0
        L16:
            if (r1 == 0) goto L2a6
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.util.Map r7 = r1.getRelationships()
            if (r7 == 0) goto L20c
            java.lang.Object r7 = r7.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
            if (r7 == 0) goto L20c
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
            if (r7 == 0) goto L20c
            int r8 = r7.length
            r9 = r3
        L38:
            if (r9 >= r8) goto L20c
            r10 = r7[r9]
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L48
            java.lang.String r11 = r11.getWorkName()
            if (r11 != 0) goto L49
        L48:
            r11 = r2
        L49:
            int r12 = r11.length()
            if (r12 <= 0) goto L208
            boolean r12 = r6.containsKey(r11)
            if (r12 != 0) goto L1ee
            com.apple.android.music.mediaapi.models.Work r12 = new com.apple.android.music.mediaapi.models.Work
            r12.<init>(r2)
            r13 = r12
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = new com.apple.android.music.mediaapi.models.internals.Attributes
            r198 = -1
            r199 = -1
            r200 = -1
            r201 = -1
            r202 = 16777215(0xffffff, float:2.3509886E-38)
            r203 = 0
            r14 = r13
            r13 = 0
            r15 = r14
            r14 = 0
            r16 = r15
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r64 = 0
            r65 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r83 = 0
            r84 = 0
            r85 = 0
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r92 = 0
            r93 = 0
            r94 = 0
            r95 = 0
            r96 = 0
            r97 = 0
            r98 = 0
            r99 = 0
            r100 = 0
            r101 = 0
            r102 = 0
            r103 = 0
            r104 = 0
            r105 = 0
            r106 = 0
            r107 = 0
            r108 = 0
            r109 = 0
            r110 = 0
            r111 = 0
            r112 = 0
            r113 = 0
            r114 = 0
            r115 = 0
            r116 = 0
            r117 = 0
            r118 = 0
            r119 = 0
            r120 = 0
            r121 = 0
            r122 = 0
            r123 = 0
            r124 = 0
            r125 = 0
            r126 = 0
            r127 = 0
            r128 = 0
            r129 = 0
            r130 = 0
            r131 = 0
            r132 = 0
            r133 = 0
            r134 = 0
            r135 = 0
            r136 = 0
            r137 = 0
            r138 = 0
            r139 = 0
            r140 = 0
            r141 = 0
            r142 = 0
            r143 = 0
            r144 = 0
            r145 = 0
            r146 = 0
            r147 = 0
            r148 = 0
            r149 = 0
            r150 = 0
            r151 = 0
            r152 = 0
            r153 = 0
            r154 = 0
            r155 = 0
            r156 = 0
            r157 = 0
            r158 = 0
            r159 = 0
            r160 = 0
            r161 = 0
            r162 = 0
            r163 = 0
            r164 = 0
            r165 = 0
            r166 = 0
            r167 = 0
            r168 = 0
            r169 = 0
            r170 = 0
            r171 = 0
            r172 = 0
            r173 = 0
            r174 = 0
            r175 = 0
            r176 = 0
            r177 = 0
            r178 = 0
            r179 = 0
            r180 = 0
            r181 = 0
            r182 = 0
            r183 = 0
            r184 = 0
            r185 = 0
            r186 = 0
            r187 = 0
            r188 = 0
            r189 = 0
            r190 = 0
            r191 = 0
            r192 = 0
            r193 = 0
            r194 = 0
            r195 = 0
            r196 = 0
            r197 = -9
            r204 = r16
            r16 = r11
            r11 = r204
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185, r186, r187, r188, r189, r190, r191, r192, r193, r194, r195, r196, r197, r198, r199, r200, r201, r202, r203)
            r13 = r12
            r12 = r16
            r11.setAttributes(r13)
            r6.put(r12, r11)
            goto L1ef
        L1ee:
            r12 = r11
        L1ef:
            boolean r11 = r5.containsKey(r12)
            if (r11 != 0) goto L1fd
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r5.put(r12, r11)
        L1fd:
            java.lang.Object r11 = r5.get(r12)
            java.util.List r11 = (java.util.List) r11
            if (r11 == 0) goto L208
            r11.add(r10)
        L208:
            int r9 = r9 + 1
            goto L38
        L20c:
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L2a6
            java.util.Set r7 = r6.keySet()
            java.util.Iterator r7 = r7.iterator()
        L21a:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L268
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r6.get(r8)
            com.apple.android.music.mediaapi.models.Work r9 = (com.apple.android.music.mediaapi.models.Work) r9
            if (r9 == 0) goto L21a
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = new com.apple.android.music.mediaapi.models.internals.Relationship
            java.lang.Object r8 = r5.get(r8)
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L245
            java.util.Collection r8 = (java.util.Collection) r8
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = new com.apple.android.music.mediaapi.models.MediaEntity[r3]
            java.lang.Object[] r8 = r8.toArray(r11)
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r8
            r16 = r8
            goto L247
        L245:
            r16 = r0
        L247:
            r21 = 991(0x3df, float:1.389E-42)
            r22 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r4, r10)
            java.util.Map r8 = p042bi.G.o(r8)
            r9.setRelationships(r8)
            goto L21a
        L268:
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = new com.apple.android.music.mediaapi.models.internals.Relationship
            java.util.Collection r5 = r6.values()
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = new com.apple.android.music.mediaapi.models.MediaEntity[r3]
            java.lang.Object[] r5 = r5.toArray(r6)
            r16 = r5
            com.apple.android.music.mediaapi.models.MediaEntity[] r16 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r16
            r21 = 991(0x3df, float:1.389E-42)
            r22 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "works"
            r5.<init>(r6, r10)
            java.util.Map r5 = p042bi.G.o(r5)
            java.util.Map r6 = r1.getRelationships()
            if (r6 == 0) goto L2a2
            java.util.LinkedHashMap r5 = p042bi.H.v(r6, r5)
            goto L2a3
        L2a2:
            r5 = r0
        L2a3:
            r1.setRelationships(r5)
        L2a6:
            if (r206 == 0) goto L316
            java.util.Map r1 = r206.getRelationships()
            r5 = 1
            if (r1 == 0) goto L2cf
            java.lang.Object r1 = r1.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L2cf
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L2cf
            int r6 = r1.length
            r7 = r3
        L2bf:
            if (r7 >= r6) goto L2cf
            r5 = r1[r7]
            boolean r5 = r5.isExplicit()
            r8 = r5 ^ 1
            if (r5 == 0) goto L2d0
            int r7 = r7 + 1
            r5 = r8
            goto L2bf
        L2cf:
            r8 = r5
        L2d0:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r206.getAttributes()
            if (r1 == 0) goto L2dd
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r8)
            r1.setHasCleanTracks(r5)
        L2dd:
            java.util.Map r1 = r206.getRelationships()
            if (r1 == 0) goto L2ef
            java.lang.Object r1 = r1.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L2ef
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r1.getEntities()
        L2ef:
            if (r0 == 0) goto L316
            int r1 = r0.length
            if (r1 != 0) goto L2f5
            goto L316
        L2f5:
            r0 = r0[r3]
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L305
            java.lang.String r0 = r0.getWorkName()
            if (r0 != 0) goto L304
            goto L305
        L304:
            r2 = r0
        L305:
            int r0 = r2.length()
            if (r0 <= 0) goto L316
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r206.getAttributes()
            if (r0 == 0) goto L316
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setClassicalAlbum(r1)
        L316:
            return
    }

    private final java.lang.Object adjustCatalogResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
            r11 = this;
            boolean r0 = r13 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37801
            if (r0 == 0) goto L13
            r0 = r13
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustCatalogResponse$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37801) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustCatalogResponse$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustCatalogResponse$1
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L49
            if (r2 != r4) goto L41
            int r11 = r0.I$1
            int r12 = r0.I$0
            java.lang.Object r2 = r0.L$4
            com.apple.android.music.mediaapi.models.Recommendation r2 = (com.apple.android.music.mediaapi.models.Recommendation) r2
            java.lang.Object r5 = r0.L$3
            com.apple.android.music.mediaapi.models.Recommendation r5 = (com.apple.android.music.mediaapi.models.Recommendation) r5
            java.lang.Object r5 = r0.L$2
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r5
            java.lang.Object r6 = r0.L$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r7 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r7
            p020ai.r.b(r13)
            goto Lc6
        L41:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L49:
            p020ai.r.b(r13)
            if (r12 == 0) goto L12c
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r12.getData()
            if (r13 == 0) goto L12c
            int r2 = r13.length
            r5 = 0
            r10 = r12
            r12 = r11
            r11 = r2
            r2 = r13
            r13 = r10
        L5b:
            if (r5 >= r11) goto L12b
            r6 = r2[r5]
            java.lang.String r7 = r6.getType()
            com.apple.android.music.mediaapi.models.Type r8 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r8 = r8.getType()
            boolean r8 = kotlin.jvm.internal.l.c(r7, r8)
            if (r8 != 0) goto L102
            com.apple.android.music.mediaapi.models.Type r8 = com.apple.android.music.mediaapi.models.Type.LIBRARY_ALBUM
            java.lang.String r8 = r8.getType()
            boolean r8 = kotlin.jvm.internal.l.c(r7, r8)
            if (r8 == 0) goto L7d
            goto L102
        L7d:
            com.apple.android.music.mediaapi.models.Type r8 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r8 = r8.getType()
            boolean r8 = kotlin.jvm.internal.l.c(r7, r8)
            if (r8 != 0) goto Lde
            com.apple.android.music.mediaapi.models.Type r8 = com.apple.android.music.mediaapi.models.Type.LIBRARY_PLAYLISTS
            java.lang.String r8 = r8.getType()
            boolean r8 = kotlin.jvm.internal.l.c(r7, r8)
            if (r8 == 0) goto L96
            goto Lde
        L96:
            com.apple.android.music.mediaapi.models.Type r8 = com.apple.android.music.mediaapi.models.Type.PERSONAL_RECOMMENDATIONS
            java.lang.String r8 = r8.getType()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L128
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r7 == 0) goto La9
            com.apple.android.music.mediaapi.models.Recommendation r6 = (com.apple.android.music.mediaapi.models.Recommendation) r6
            goto Laa
        La9:
            r6 = r3
        Laa:
            r0.L$0 = r12
            r0.L$1 = r13
            r0.L$2 = r2
            r0.L$3 = r6
            r0.L$4 = r6
            r0.I$0 = r5
            r0.I$1 = r11
            r0.label = r4
            java.lang.Object r7 = r12.adjustRecommendationModuleIfNeeded(r6, r0)
            if (r7 != r1) goto Lc1
            return r1
        Lc1:
            r7 = r12
            r12 = r5
            r5 = r2
            r2 = r6
            r6 = r13
        Lc6:
            if (r2 == 0) goto Lcd
            com.apple.android.music.mediaapi.models.internals.Meta r13 = r2.getParentMeta()
            goto Lce
        Lcd:
            r13 = r3
        Lce:
            if (r13 != 0) goto Ld9
            if (r2 == 0) goto Ld9
            com.apple.android.music.mediaapi.models.internals.Meta r13 = r6.getMeta()
            r2.setParentMeta(r13)
        Ld9:
            r2 = r5
            r13 = r6
            r5 = r12
            r12 = r7
            goto L128
        Lde:
            long r7 = C9.G.d(r6)
            java.lang.Long r9 = new java.lang.Long
            r9.<init>(r7)
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r6.getAttributes()
            if (r7 == 0) goto Lf0
            r7.setDurationInMillis(r9)
        Lf0:
            boolean r7 = C9.G.g(r6)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L128
            r6.setHasExtendedUrls(r7)
            goto L128
        L102:
            C9.G.a(r6)
            long r7 = C9.G.d(r6)
            java.lang.Long r9 = new java.lang.Long
            r9.<init>(r7)
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r6.getAttributes()
            if (r7 == 0) goto L117
            r7.setDurationInMillis(r9)
        L117:
            boolean r7 = C9.G.g(r6)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L128
            r6.setHasExtendedUrls(r7)
        L128:
            int r5 = r5 + r4
            goto L5b
        L12b:
            return r13
        L12c:
            return r12
    }

    private final void adjustFeaturedArtistView(com.apple.android.music.mediaapi.models.Playlist r9) {
            r8 = this;
            r8 = 0
            r0 = 0
            if (r9 == 0) goto L45
            java.util.Map r1 = r9.getRelationships()
            if (r1 == 0) goto L45
            java.lang.String r2 = "tracks"
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L45
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L45
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.length
            r2.<init>(r3)
            int r3 = r1.length
            r4 = r8
        L22:
            if (r4 >= r3) goto L40
            r5 = r1[r4]
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r6 == 0) goto L31
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r5
            goto L32
        L31:
            r5 = r0
        L32:
            if (r5 == 0) goto L39
            java.lang.String r5 = r5.getArtistId()
            goto L3a
        L39:
            r5 = r0
        L3a:
            r2.add(r5)
            int r4 = r4 + 1
            goto L22
        L40:
            java.util.Set r1 = p042bi.v.R0(r2)
            goto L47
        L45:
            bi.z r1 = p042bi.z.f36260a
        L47:
            if (r9 == 0) goto L58
            java.util.Map r9 = r9.getViews()
            if (r9 == 0) goto L58
            java.lang.String r2 = "featured-artists"
            java.lang.Object r9 = r9.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            goto L59
        L58:
            r9 = r0
        L59:
            if (r9 == 0) goto L60
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r9.getEntities()
            goto L61
        L60:
            r2 = r0
        L61:
            if (r2 == 0) goto L7e
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r2.length
            r3.<init>(r4)
            int r4 = r2.length
            r5 = r8
        L6b:
            if (r5 >= r4) goto L79
            r6 = r2[r5]
            java.lang.String r6 = r6.getId()
            r3.add(r6)
            int r5 = r5 + 1
            goto L6b
        L79:
            java.util.Set r3 = p042bi.v.R0(r3)
            goto L7f
        L7e:
            r3 = r0
        L7f:
            r1.size()
            if (r3 == 0) goto L87
            r3.size()
        L87:
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L95
            if (r9 == 0) goto Ldc
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = new com.apple.android.music.mediaapi.models.MediaEntity[r8]
            r9.setEntities(r8)
            return
        L95:
            if (r3 == 0) goto La0
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = p042bi.v.F0(r3, r1)
            goto La1
        La0:
            r1 = r0
        La1:
            if (r2 == 0) goto Ld7
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r3 = r2.length
            r4 = r8
        Laa:
            if (r4 >= r3) goto Lce
            r5 = r2[r4]
            if (r1 == 0) goto Lc8
            java.lang.String r6 = r5.getId()
            boolean r6 = r1.contains(r6)
            r7 = 1
            if (r6 != r7) goto Lc8
            r5.getId()
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r5.getAttributes()
            if (r5 == 0) goto Lcb
            r5.getName()
            goto Lcb
        Lc8:
            r0.add(r5)
        Lcb:
            int r4 = r4 + 1
            goto Laa
        Lce:
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = new com.apple.android.music.mediaapi.models.MediaEntity[r8]
            java.lang.Object[] r8 = r0.toArray(r8)
            r0 = r8
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r0
        Ld7:
            if (r9 == 0) goto Ldc
            r9.setEntities(r0)
        Ldc:
            return
    }

    private final java.lang.Object adjustLibraryResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r13, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r14) {
            r12 = this;
            boolean r0 = r14 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37811
            if (r0 == 0) goto L13
            r0 = r14
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustLibraryResponse$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37811) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustLibraryResponse$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustLibraryResponse$1
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L60
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            int r12 = r0.I$1
            int r13 = r0.I$0
            java.lang.Object r2 = r0.L$2
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r2
            java.lang.Object r6 = r0.L$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r7 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r7
            p020ai.r.b(r14)
            goto Lfa
        L3c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L44:
            int r12 = r0.I$1
            int r13 = r0.I$0
            java.lang.Object r2 = r0.L$3
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            java.lang.Object r6 = r0.L$2
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r6
            java.lang.Object r7 = r0.L$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
            java.lang.Object r8 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r8 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r8
            p020ai.r.b(r14)
            r14 = r6
            r6 = r7
            r7 = r8
            goto Ldc
        L60:
            p020ai.r.b(r14)
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r13.getData()
            if (r14 == 0) goto L103
            int r2 = r14.length
            r6 = 0
        L6b:
            if (r6 >= r2) goto L103
            r7 = r14[r6]
            java.lang.String r8 = r12.TAG
            r7.getType()
            java.lang.String r8 = r7.getType()
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.LIBRARY_ALBUM
            java.lang.String r9 = r9.getType()
            boolean r9 = kotlin.jvm.internal.l.c(r8, r9)
            if (r9 == 0) goto L91
            boolean r8 = r7 instanceof com.apple.android.music.mediaapi.models.Album
            if (r8 == 0) goto L8b
            com.apple.android.music.mediaapi.models.Album r7 = (com.apple.android.music.mediaapi.models.Album) r7
            goto L8c
        L8b:
            r7 = r5
        L8c:
            r12.adjustAlbumRelationships(r7)
            goto L100
        L91:
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.LIBRARY_PLAYLISTS
            java.lang.String r9 = r9.getType()
            boolean r9 = kotlin.jvm.internal.l.c(r8, r9)
            if (r9 != 0) goto La9
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r9 = r9.getType()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L100
        La9:
            boolean r8 = r7 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r8 == 0) goto Lb1
            r9 = r7
            com.apple.android.music.mediaapi.models.Playlist r9 = (com.apple.android.music.mediaapi.models.Playlist) r9
            goto Lb2
        Lb1:
            r9 = r5
        Lb2:
            com.apple.android.medialibrary.results.l r10 = r13.getSvQueryResults()
            r12.adjustPlaylistRelationships(r9, r10)
            if (r8 == 0) goto Lbf
            r8 = r7
            com.apple.android.music.mediaapi.models.Playlist r8 = (com.apple.android.music.mediaapi.models.Playlist) r8
            goto Lc0
        Lbf:
            r8 = r5
        Lc0:
            r0.L$0 = r12
            r0.L$1 = r13
            r0.L$2 = r14
            r0.L$3 = r7
            r0.I$0 = r6
            r0.I$1 = r2
            r0.label = r4
            java.lang.Object r8 = r12.adjustPlaylistViews(r8, r0)
            if (r8 != r1) goto Ld5
            goto Lf8
        Ld5:
            r11 = r7
            r7 = r12
            r12 = r2
            r2 = r11
            r11 = r6
            r6 = r13
            r13 = r11
        Ldc:
            boolean r8 = r2 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r8 == 0) goto Le3
            com.apple.android.music.mediaapi.models.Playlist r2 = (com.apple.android.music.mediaapi.models.Playlist) r2
            goto Le4
        Le3:
            r2 = r5
        Le4:
            r0.L$0 = r7
            r0.L$1 = r6
            r0.L$2 = r14
            r0.L$3 = r5
            r0.I$0 = r13
            r0.I$1 = r12
            r0.label = r3
            java.lang.Object r2 = r7.adjustPlaylistItemsAssociations(r2, r0)
            if (r2 != r1) goto Lf9
        Lf8:
            return r1
        Lf9:
            r2 = r14
        Lfa:
            r14 = r6
            r6 = r13
            r13 = r14
            r14 = r2
            r2 = r12
            r12 = r7
        L100:
            int r6 = r6 + r4
            goto L6b
        L103:
            return r13
    }

    private final java.lang.Object adjustMergedResponse(com.apple.android.music.mediaapi.repository.MediaApiResponse r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37821
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustMergedResponse$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37821) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustMergedResponse$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustMergedResponse$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            int r10 = r0.I$1
            int r11 = r0.I$0
            java.lang.Object r2 = r0.L$3
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            java.lang.Object r4 = r0.L$2
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r4
            java.lang.Object r5 = r0.L$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            java.lang.Object r6 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r6 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r6
            p020ai.r.b(r12)
            goto Lb0
        L3c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L44:
            p020ai.r.b(r12)
            if (r11 == 0) goto Lc1
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r11.getData()
            if (r12 == 0) goto Lc1
            int r2 = r12.length
            r4 = 0
            r9 = r11
            r11 = r10
            r10 = r2
            r2 = r12
            r12 = r9
        L56:
            if (r4 >= r10) goto Lc0
            r5 = r2[r4]
            r5.getType()
            java.lang.String r6 = r5.getType()
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r7 = r7.getType()
            boolean r7 = kotlin.jvm.internal.l.c(r6, r7)
            r8 = 0
            if (r7 == 0) goto L83
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.Album
            if (r6 == 0) goto L76
            r7 = r5
            com.apple.android.music.mediaapi.models.Album r7 = (com.apple.android.music.mediaapi.models.Album) r7
            goto L77
        L76:
            r7 = r8
        L77:
            r11.adjustAlbumLibraryAttributes(r7)
            if (r6 == 0) goto L7f
            r8 = r5
            com.apple.android.music.mediaapi.models.Album r8 = (com.apple.android.music.mediaapi.models.Album) r8
        L7f:
            r11.adjustAlbumRelationships(r8)
            goto Lbe
        L83:
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r7 = r7.getType()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 == 0) goto Lbe
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r6 == 0) goto L96
            r8 = r5
            com.apple.android.music.mediaapi.models.Playlist r8 = (com.apple.android.music.mediaapi.models.Playlist) r8
        L96:
            r0.L$0 = r11
            r0.L$1 = r12
            r0.L$2 = r2
            r0.L$3 = r5
            r0.I$0 = r4
            r0.I$1 = r10
            r0.label = r3
            java.lang.Object r6 = r11.adjustPlaylistTracksIfNeeded(r8, r0)
            if (r6 != r1) goto Lab
            return r1
        Lab:
            r6 = r11
            r11 = r4
            r4 = r2
            r2 = r5
            r5 = r12
        Lb0:
            java.lang.String r12 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist"
            kotlin.jvm.internal.l.e(r2, r12)
            com.apple.android.music.mediaapi.models.Playlist r2 = (com.apple.android.music.mediaapi.models.Playlist) r2
            r6.adjustPlaylistViewsIfNeeded(r2)
            r2 = r4
            r12 = r5
            r4 = r11
            r11 = r6
        Lbe:
            int r4 = r4 + r3
            goto L56
        Lc0:
            return r12
        Lc1:
            return r11
    }

    private final java.lang.Object adjustPlaylistItemsAssociations(com.apple.android.music.mediaapi.models.Playlist r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            r13 = this;
            boolean r0 = r15 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37831
            if (r0 == 0) goto L13
            r0 = r15
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37831) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            java.lang.String r4 = "tracks"
            r5 = 0
            r6 = 0
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r13 = r0.L$2
            com.apple.android.music.mediaapi.models.internals.Relationship r13 = (com.apple.android.music.mediaapi.models.internals.Relationship) r13
            java.lang.Object r14 = r0.L$1
            com.apple.android.music.mediaapi.models.Playlist r14 = (com.apple.android.music.mediaapi.models.Playlist) r14
            java.lang.Object r0 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r0
            p020ai.r.b(r15)
            r12 = r15
            r15 = r13
            r13 = r0
            r0 = r12
            goto L13f
        L3c:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L44:
            p020ai.r.b(r15)
            if (r14 == 0) goto L5c
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r14.getAttributes()
            if (r15 == 0) goto L5c
            java.lang.String r15 = r15.getName()
            if (r15 == 0) goto L5c
            java.lang.String r2 = "Friends Mix"
            boolean r15 = r15.equals(r2)
            goto L5d
        L5c:
            r15 = r5
        L5d:
            if (r14 == 0) goto L64
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r14.getLibraryAttributes()
            goto L65
        L64:
            r2 = r6
        L65:
            boolean r7 = r2 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r7 == 0) goto L6c
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r2
            goto L6d
        L6c:
            r2 = r6
        L6d:
            if (r2 == 0) goto L74
            boolean r2 = r2.isCollaborative()
            goto L75
        L74:
            r2 = r5
        L75:
            if (r14 == 0) goto L7a
            r14.getId()
        L7a:
            if (r14 == 0) goto L85
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r14.getAttributes()
            if (r7 == 0) goto L85
            r7.getName()
        L85:
            if (r15 != 0) goto L89
            if (r2 == 0) goto L2fd
        L89:
            if (r14 == 0) goto L98
            java.util.Map r15 = r14.getRelationships()
            if (r15 == 0) goto L98
            java.lang.Object r15 = r15.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r15 = (com.apple.android.music.mediaapi.models.internals.Relationship) r15
            goto L99
        L98:
            r15 = r6
        L99:
            if (r15 == 0) goto Lcf
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r15.getEntities()
            if (r2 == 0) goto Lcf
            int r7 = r2.length
            r8 = r5
        La3:
            if (r8 >= r7) goto Lcf
            r9 = r2[r8]
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r9.getLibraryAttributes()
            boolean r11 = r10 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r11 == 0) goto Lb2
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r10 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r10
            goto Lb3
        Lb2:
            r10 = r6
        Lb3:
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto Lbc
            r9.getName()
        Lbc:
            if (r10 == 0) goto Lc7
            int r9 = r10.getPositionInPlaylist()
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r9)
        Lc7:
            if (r10 == 0) goto Lcc
            r10.getPlaylistItemPersistentId()
        Lcc:
            int r8 = r8 + 1
            goto La3
        Lcf:
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L129
            java.util.ArrayList r7 = C9.G.u(r14)
            if (r7 == 0) goto Le2
            java.lang.Object r7 = p042bi.v.d0(r7)
            M6.d r7 = (M6.d) r7
            goto Le3
        Le2:
            r7 = r6
        Le3:
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r8 = r2.r()
            if (r8 == 0) goto L10f
            N6.f$a r8 = new N6.f$a
            r8.<init>()
            N6.f r9 = new N6.f
            r9.<init>(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r8.add(r7)
            r9.l(r8)
            N6.h$b r7 = N6.h.b.REACTIONS_FROM_PLAYLIST
            r9.f13175o = r7
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r7 = r2.f37778g
            E6.a r8 = r2.f37775d
            E5.b r10 = r2.f37776e
            Mh.g r2 = F6.g.u(r7, r9, r8, r2, r10)
            goto L12a
        L10f:
            A6.b r7 = new A6.b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "queryItemsFromPlaylist error, state = "
            r8.<init>(r9)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = r2.f37779h
            r8.append(r2)
            java.lang.String r2 = r8.toString()
            r7.<init>(r2)
            Mh.h r2 = p522zh.m.e(r7)
            goto L12a
        L129:
            r2 = r6
        L12a:
            com.apple.android.music.collection.mediaapi.fragment.m0 r7 = new com.apple.android.music.collection.mediaapi.fragment.m0
            r8 = 1
            r7.<init>(r13, r8)
            r0.L$0 = r13
            r0.L$1 = r14
            r0.L$2 = r15
            r0.label = r3
            java.lang.Object r0 = p515z9.j.c(r2, r7, r0)
            if (r0 != r1) goto L13f
            return r1
        L13f:
            com.apple.android.medialibrary.results.l r0 = (com.apple.android.medialibrary.results.l) r0
            if (r0 != 0) goto L146
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L146:
            r1 = 6
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = C9.G.p(r0, r5, r6, r1)     // Catch: java.lang.Throwable -> L300
            r0.release()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            if (r14 == 0) goto L162
            java.util.Map r2 = r14.getRelationships()
            if (r2 == 0) goto L162
            java.lang.Object r2 = r2.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            goto L163
        L162:
            r2 = r6
        L163:
            if (r2 == 0) goto L16a
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            goto L16b
        L16a:
            r2 = r6
        L16b:
            if (r2 == 0) goto L19c
            int r3 = r2.length
            r4 = r5
            r7 = r4
        L170:
            if (r4 >= r3) goto L19c
            r8 = r2[r4]
            int r9 = r7 + 1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r8.getLibraryAttributes()
            boolean r10 = r8 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r10 == 0) goto L181
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r8 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r8
            goto L182
        L181:
            r8 = r6
        L182:
            if (r8 == 0) goto L198
            java.lang.Long r10 = r8.getPlaylistItemPersistentId()
            if (r10 == 0) goto L198
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Long r8 = r8.getPlaylistItemPersistentId()
            kotlin.jvm.internal.l.d(r8)
            r0.put(r8, r7)
        L198:
            int r4 = r4 + 1
            r7 = r9
            goto L170
        L19c:
            java.lang.String r13 = r13.TAG
            if (r14 == 0) goto L1a3
            r14.getId()
        L1a3:
            if (r14 == 0) goto L1ae
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r14.getAttributes()
            if (r13 == 0) goto L1ae
            r13.getName()
        L1ae:
            if (r1 == 0) goto L1bc
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r1.getData()
            if (r13 == 0) goto L1bc
            int r13 = r13.length
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r13)
        L1bc:
            if (r1 == 0) goto L2fd
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r1.getData()
            if (r13 == 0) goto L2fd
            int r14 = r13.length
            r1 = r5
        L1c6:
            if (r1 >= r14) goto L2fd
            r2 = r13[r1]
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
            boolean r4 = r3 instanceof com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes
            if (r4 == 0) goto L1d5
            com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes) r3
            goto L1d6
        L1d5:
            r3 = r6
        L1d6:
            if (r3 == 0) goto L1e2
            long r7 = r3.getPlaylistItemPersistentId()
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r7)
            goto L1e3
        L1e2:
            r4 = r6
        L1e3:
            java.lang.Object r4 = r0.get(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L1f0
            int r4 = r4.intValue()
            goto L1f1
        L1f0:
            r4 = -1
        L1f1:
            if (r15 == 0) goto L200
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r15.getEntities()
            if (r7 == 0) goto L200
            java.lang.Object r4 = p042bi.n.W(r4, r7)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            goto L201
        L200:
            r4 = r6
        L201:
            if (r4 == 0) goto L2dc
            com.apple.android.music.mediaapi.models.internals.Meta r7 = r4.getMeta()
            if (r7 == 0) goto L20e
            java.util.Map r7 = r7.getAssociations()
            goto L20f
        L20e:
            r7 = r6
        L20f:
            if (r7 != 0) goto L21c
            com.apple.android.music.mediaapi.models.internals.Meta r7 = r4.getMeta()
            if (r7 == 0) goto L21c
            bi.y r8 = p042bi.y.f36259a
            r7.setAssociations(r8)
        L21c:
            com.apple.android.music.mediaapi.models.internals.Meta r7 = r4.getMeta()
            java.lang.String r8 = "reactions"
            if (r7 == 0) goto L231
            java.util.Map r7 = r7.getAssociations()
            if (r7 == 0) goto L231
            java.lang.Object r7 = r7.get(r8)
            com.apple.android.music.mediaapi.models.internals.Association r7 = (com.apple.android.music.mediaapi.models.internals.Association) r7
            goto L232
        L231:
            r7 = r6
        L232:
            if (r7 != 0) goto L25c
            com.apple.android.music.mediaapi.models.internals.Meta r7 = r4.getMeta()
            if (r7 == 0) goto L245
            java.util.Map r7 = r7.getAssociations()
            if (r7 == 0) goto L245
            java.util.LinkedHashMap r7 = p042bi.H.B(r7)
            goto L24a
        L245:
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
        L24a:
            com.apple.android.music.mediaapi.models.internals.Association r9 = new com.apple.android.music.mediaapi.models.internals.Association
            r10 = 3
            r9.<init>(r6, r6, r10, r6)
            r7.put(r8, r9)
            com.apple.android.music.mediaapi.models.internals.Meta r9 = r4.getMeta()
            if (r9 == 0) goto L25c
            r9.setAssociations(r7)
        L25c:
            com.apple.android.music.mediaapi.models.internals.Meta r7 = r4.getMeta()
            if (r7 == 0) goto L27b
            java.util.Map r7 = r7.getAssociations()
            if (r7 == 0) goto L27b
            java.lang.Object r7 = r7.get(r8)
            com.apple.android.music.mediaapi.models.internals.Association r7 = (com.apple.android.music.mediaapi.models.internals.Association) r7
            if (r7 == 0) goto L27b
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
            if (r7 == 0) goto L27b
            java.util.ArrayList r7 = p042bi.n.p0(r7)
            goto L280
        L27b:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L280:
            r7.add(r2)
            com.apple.android.music.mediaapi.models.internals.Meta r9 = r4.getMeta()
            if (r9 == 0) goto L2a2
            java.util.Map r9 = r9.getAssociations()
            if (r9 == 0) goto L2a2
            java.lang.Object r8 = r9.get(r8)
            com.apple.android.music.mediaapi.models.internals.Association r8 = (com.apple.android.music.mediaapi.models.internals.Association) r8
            if (r8 == 0) goto L2a2
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = new com.apple.android.music.mediaapi.models.MediaEntity[r5]
            java.lang.Object[] r9 = r7.toArray(r9)
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r9
            r8.setEntities(r9)
        L2a2:
            if (r3 == 0) goto L2ad
            long r8 = r3.getPlaylistItemPersistentId()
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r8)
        L2ad:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L2b6
            r4.getName()
        L2b6:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r2.getAttributes()
            if (r4 == 0) goto L2bf
            r4.getName()
        L2bf:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L2c8
            r2.getReaction()
        L2c8:
            r7.size()
            if (r3 == 0) goto L2d6
            long r7 = r3.getPlaylistItemPersistentId()
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r7)
        L2d6:
            if (r3 == 0) goto L2f9
            r3.getPersonArtworkURL()
            goto L2f9
        L2dc:
            if (r3 == 0) goto L2e7
            long r3 = r3.getPlaylistItemPersistentId()
            java.lang.Long r7 = new java.lang.Long
            r7.<init>(r3)
        L2e7:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L2f0
            r3.getName()
        L2f0:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L2f9
            r2.getReaction()
        L2f9:
            int r1 = r1 + 1
            goto L1c6
        L2fd:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L300:
            r13 = move-exception
            r0.release()
            throw r13
    }

    private static final com.apple.android.medialibrary.results.l adjustPlaylistItemsAssociations$lambda$16(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, java.lang.Throwable r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r1 = r1.TAG
            r1 = 0
            return r1
    }

    private final void adjustPlaylistRelationships(com.apple.android.music.mediaapi.models.Playlist r2, com.apple.android.medialibrary.results.l r3) {
            r1 = this;
            if (r2 == 0) goto Ld
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto Ld
            java.lang.Integer r0 = r0.getTrackCount()
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 != 0) goto L23
            r1.addTrackCountToPlaylistIfNeeded(r2, r3)
            if (r2 == 0) goto L1e
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
            if (r1 == 0) goto L1e
            r1.getTrackCount()
        L1e:
            if (r3 == 0) goto L23
            r3.getItemCount()
        L23:
            return
    }

    private final java.lang.Object adjustPlaylistTracksIfNeeded(com.apple.android.music.mediaapi.models.Playlist r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
            r12 = this;
            boolean r0 = r14 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37841
            if (r0 == 0) goto L13
            r0 = r14
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37841) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r12 = r0.L$1
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r13 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r13 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r13
            p020ai.r.b(r14)
            r7 = r12
            r12 = r13
            goto L9e
        L32:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3a:
            p020ai.r.b(r14)
            long r4 = java.lang.System.currentTimeMillis()
            com.apple.android.medialibrary.library.MediaLibrary r14 = com.apple.android.medialibrary.library.a.d0()
            if (r14 == 0) goto L4e
            com.apple.android.medialibrary.library.a r14 = (com.apple.android.medialibrary.library.a) r14
            boolean r14 = r14.r()
            goto L4f
        L4e:
            r14 = 0
        L4f:
            if (r14 == 0) goto Lbb
            r14 = 0
            if (r13 == 0) goto L59
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r13.getLibraryAttributes()
            goto L5a
        L59:
            r2 = r14
        L5a:
            if (r2 != 0) goto Lbb
            if (r13 == 0) goto L6e
            java.util.Map r2 = r13.getRelationships()
            if (r2 == 0) goto L6e
            java.lang.String r6 = "tracks"
            java.lang.Object r2 = r2.get(r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            r8 = r2
            goto L6f
        L6e:
            r8 = r14
        L6f:
            if (r8 == 0) goto L75
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r8.getEntities()
        L75:
            java.util.ArrayList r7 = C9.G.v(r14)
            r7.size()
            boolean r14 = r7.isEmpty()
            if (r14 != 0) goto Lbb
            Xj.c r14 = Nj.Y.f13596a
            Xj.b r14 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2 r6 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2
            r11 = 0
            r10 = r12
            r9 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            r0.L$0 = r10
            r0.L$1 = r7
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r12 = Nj.C1699g.f(r14, r6, r0)
            if (r12 != r1) goto L9d
            return r1
        L9d:
            r12 = r10
        L9e:
            java.lang.String r12 = r12.TAG
            java.lang.System.currentTimeMillis()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r12 = r7.iterator()
        La9:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto Lbb
            java.lang.Object r13 = r12.next()
            M6.d r13 = (M6.d) r13
            if (r13 == 0) goto La9
            r13.d()
            goto La9
        Lbb:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }

    private final java.lang.Object adjustPlaylistViews(com.apple.android.music.mediaapi.models.Playlist r39, kotlin.coroutines.Continuation<? super kotlin.Unit> r40) {
            r38 = this;
            r1 = r38
            r0 = r39
            r2 = r40
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37861
            if (r3 == 0) goto L19
            r3 = r2
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistViews$1 r3 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37861) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.label = r4
            goto L1e
        L19:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistViews$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustPlaylistViews$1
            r3.<init>(r1, r2)
        L1e:
            java.lang.Object r2 = r3.result
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 0
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L50
            if (r5 != r7) goto L48
            java.lang.Object r0 = r3.L$2
            r1 = r0
            M6.d r1 = (M6.d) r1
            java.lang.Object r0 = r3.L$1
            com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
            java.lang.Object r3 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r3 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r3
            p020ai.r.b(r2)     // Catch: java.lang.Exception -> L43
            r37 = r2
            r2 = r1
            r1 = r3
            r3 = r37
            goto Lbd
        L43:
            r0 = move-exception
            r2 = r1
            r1 = r3
            goto L299
        L48:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L50:
            p020ai.r.b(r2)
            if (r0 == 0) goto L5a
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r0.getLibraryAttributes()
            goto L5b
        L5a:
            r2 = r6
        L5b:
            boolean r5 = r2 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r5 == 0) goto L62
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r2
            goto L63
        L62:
            r2 = r6
        L63:
            if (r2 == 0) goto L6a
            boolean r2 = r2.isCollaborative()
            goto L6b
        L6a:
            r2 = r8
        L6b:
            if (r0 == 0) goto L72
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r0.getLibraryAttributes()
            goto L73
        L72:
            r5 = r6
        L73:
            boolean r9 = r5 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r9 == 0) goto L7a
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r5
            goto L7b
        L7a:
            r5 = r6
        L7b:
            if (r5 == 0) goto L80
            r5.getContainerCollaboratorStatus()
        L80:
            if (r0 == 0) goto L85
            r0.getId()
        L85:
            if (r0 == 0) goto L90
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r0.getAttributes()
            if (r5 == 0) goto L90
            r5.getName()
        L90:
            if (r2 == 0) goto L2a8
            java.util.ArrayList r2 = C9.G.u(r0)
            if (r2 == 0) goto L9f
            java.lang.Object r2 = p042bi.v.b0(r2)
            M6.d r2 = (M6.d) r2
            goto La0
        L9f:
            r2 = r6
        La0:
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()     // Catch: java.lang.Exception -> L298
            if (r5 == 0) goto Lad
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5     // Catch: java.lang.Exception -> L298
            zh.m r5 = r5.m0(r2, r7)     // Catch: java.lang.Exception -> L298
            goto Lae
        Lad:
            r5 = r6
        Lae:
            r3.L$0 = r1     // Catch: java.lang.Exception -> L298
            r3.L$1 = r0     // Catch: java.lang.Exception -> L298
            r3.L$2 = r2     // Catch: java.lang.Exception -> L298
            r3.label = r7     // Catch: java.lang.Exception -> L298
            java.lang.Object r3 = p515z9.j.b(r5, r3)     // Catch: java.lang.Exception -> L298
            if (r3 != r4) goto Lbd
            return r4
        Lbd:
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3     // Catch: java.lang.Exception -> L298
            kotlin.jvm.internal.l.d(r3)
            r4 = 6
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = C9.G.p(r3, r8, r6, r4)
            if (r4 == 0) goto Lce
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()
            goto Lcf
        Lce:
            r4 = r6
        Lcf:
            r3.release()
            if (r2 == 0) goto Ld7
            r2.d()
        Ld7:
            java.lang.String r1 = r1.TAG
            if (r0 == 0) goto Lde
            r0.getId()
        Lde:
            if (r0 == 0) goto Le9
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
            if (r1 == 0) goto Le9
            r1.getName()
        Le9:
            if (r4 == 0) goto Lf1
            int r1 = r4.length
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
        Lf1:
            if (r4 == 0) goto L11a
            int r1 = r4.length
            r2 = r8
        Lf5:
            if (r2 >= r1) goto L11a
            r3 = r4[r2]
            boolean r5 = r3 instanceof com.apple.android.music.mediaapi.models.SocialProfile
            if (r5 == 0) goto L100
            com.apple.android.music.mediaapi.models.SocialProfile r3 = (com.apple.android.music.mediaapi.models.SocialProfile) r3
            goto L101
        L100:
            r3 = r6
        L101:
            if (r3 == 0) goto L10c
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r3.getAttributes()
            if (r5 == 0) goto L10c
            r5.getName()
        L10c:
            if (r3 == 0) goto L117
            com.apple.android.music.mediaapi.models.internals.Meta r3 = r3.getMeta()
            if (r3 == 0) goto L117
            r3.getRole()
        L117:
            int r2 = r2 + 1
            goto Lf5
        L11a:
            java.lang.String r1 = "Pending"
            if (r4 == 0) goto L143
            int r2 = r4.length
            r3 = r8
        L120:
            if (r3 >= r2) goto L13b
            r5 = r4[r3]
            com.apple.android.music.mediaapi.models.internals.Meta r5 = r5.getMeta()
            if (r5 == 0) goto L12f
            java.lang.String r5 = r5.getRole()
            goto L130
        L12f:
            r5 = r6
        L130:
            boolean r5 = kotlin.jvm.internal.l.c(r5, r1)
            if (r5 == 0) goto L138
            r2 = r7
            goto L13c
        L138:
            int r3 = r3 + 1
            goto L120
        L13b:
            r2 = r8
        L13c:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r25 = r2
            goto L145
        L143:
            r25 = r6
        L145:
            if (r0 == 0) goto L14a
            r0.getId()
        L14a:
            if (r0 == 0) goto L155
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r0.getAttributes()
            if (r2 == 0) goto L155
            r2.getName()
        L155:
            if (r4 == 0) goto L184
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r4.length
            r5 = r8
        L15e:
            if (r5 >= r3) goto L17a
            r9 = r4[r5]
            com.apple.android.music.mediaapi.models.internals.Meta r10 = r9.getMeta()
            if (r10 == 0) goto L16d
            java.lang.String r10 = r10.getRole()
            goto L16e
        L16d:
            r10 = r6
        L16e:
            boolean r10 = kotlin.jvm.internal.l.c(r10, r1)
            if (r10 != 0) goto L177
            r2.add(r9)
        L177:
            int r5 = r5 + 1
            goto L15e
        L17a:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r8]
            java.lang.Object[] r1 = r2.toArray(r1)
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r1
            r15 = r1
            goto L185
        L184:
            r15 = r6
        L185:
            if (r0 == 0) goto L18a
            r0.getId()
        L18a:
            if (r0 == 0) goto L195
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
            if (r1 == 0) goto L195
            r1.getName()
        L195:
            if (r15 == 0) goto L19d
            int r1 = r15.length
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
        L19d:
            java.lang.String r1 = "collaborators"
            if (r0 == 0) goto L1dc
            java.util.Map r2 = r0.getViews()
            if (r2 == 0) goto L1dc
            boolean r2 = r2.isEmpty()
            r2 = r2 ^ r7
            if (r2 != r7) goto L1dc
            java.util.Map r2 = r0.getViews()
            if (r2 == 0) goto L1b9
            java.util.LinkedHashMap r2 = p042bi.H.B(r2)
            goto L1ba
        L1b9:
            r2 = r6
        L1ba:
            if (r2 == 0) goto L1d8
            java.util.LinkedHashMap r16 = C9.G.h(r4, r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = new com.apple.android.music.mediaapi.models.internals.Relationship
            r18 = 0
            r19 = 0
            r10 = 0
            r11 = 0
            java.lang.String r12 = "Collaborators"
            r13 = 0
            r14 = 0
            r17 = 0
            r20 = 923(0x39b, float:1.293E-42)
            r21 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r2.put(r1, r9)
        L1d8:
            r0.setViews(r2)
            goto L238
        L1dc:
            r2 = r15
            java.util.LinkedHashMap r3 = C9.G.h(r4, r6)
            com.apple.android.music.mediaapi.models.internals.Meta r18 = new com.apple.android.music.mediaapi.models.internals.Meta
            r33 = 0
            r34 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r9 = r18
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r35 = 33521663(0x1ff7fff, float:9.385587E-38)
            r36 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = new com.apple.android.music.mediaapi.models.internals.Relationship
            java.lang.String r12 = "Collaborators"
            r20 = 667(0x29b, float:9.35E-43)
            r15 = r2
            r16 = r3
            r18 = r9
            r9 = r4
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r1, r9)
            kotlin.Pair[] r1 = new kotlin.Pair[]{r2}
            java.util.LinkedHashMap r1 = p042bi.H.t(r1)
            if (r0 == 0) goto L238
            r0.setViews(r1)
        L238:
            com.apple.android.music.mediaapi.models.internals.Meta r9 = new com.apple.android.music.mediaapi.models.internals.Meta
            r33 = 0
            r34 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r35 = 33554431(0x1ffffff, float:9.403954E-38)
            r36 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
            com.apple.android.music.mediaapi.models.internals.Views r1 = new com.apple.android.music.mediaapi.models.internals.Views
            r1.<init>()
            if (r0 == 0) goto L28c
            java.util.Map r2 = r0.getViews()
            if (r2 == 0) goto L28c
            java.util.Set r2 = r2.keySet()
            if (r2 == 0) goto L28c
            java.util.Collection r2 = (java.util.Collection) r2
            java.lang.String[] r3 = new java.lang.String[r8]
            java.lang.Object[] r2 = r2.toArray(r3)
            r6 = r2
            java.lang.String[] r6 = (java.lang.String[]) r6
        L28c:
            r1.setOrder(r6)
            r9.setViews(r1)
            if (r0 == 0) goto L2a8
            r0.setMeta(r9)
            goto L2a8
        L298:
            r0 = move-exception
        L299:
            boolean r3 = r0 instanceof java.util.concurrent.CancellationException
            if (r3 != 0) goto L2a7
            java.lang.String r0 = r1.TAG
            if (r2 == 0) goto L2a4
            r2.d()
        L2a4:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L2a7:
            throw r0
        L2a8:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final void adjustPlaylistViewsIfNeeded(com.apple.android.music.mediaapi.models.Playlist r6) {
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L8
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r6.getLibraryAttributes()
            goto L9
        L8:
            r1 = r0
        L9:
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r2 == 0) goto L10
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            goto L11
        L10:
            r1 = r0
        L11:
            r2 = 0
            if (r1 == 0) goto L19
            boolean r3 = r1.isCollaborative()
            goto L1a
        L19:
            r3 = r2
        L1a:
            if (r1 == 0) goto L21
            int r1 = r1.getContainerCollaboratorStatus()
            goto L22
        L21:
            r1 = r2
        L22:
            B6.a r4 = B6.a.Host
            int r4 = r4.a()
            if (r1 == r4) goto L32
            B6.a r4 = B6.a.ActiveCollaborator
            int r4 = r4.a()
            if (r1 != r4) goto L33
        L32:
            r2 = 1
        L33:
            if (r3 == 0) goto L4c
            if (r2 == 0) goto L4c
            if (r6 == 0) goto L47
            java.util.Map r1 = r6.getViews()
            if (r1 == 0) goto L47
            java.lang.String r0 = "featured-artists"
            java.lang.Object r0 = r1.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
        L47:
            if (r0 == 0) goto L4c
            r5.adjustFeaturedArtistView(r6)
        L4c:
            return
    }

    private final void adjustQueryCmdLibrarySourceIfNeeded(com.apple.android.music.mediaapi.repository.MediaApiResponse r3, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r4) {
            r2 = this;
            java.util.Set r2 = r4.getSources()
            boolean r2 = C9.E.c(r2)
            if (r2 != 0) goto L4f
            java.util.Set r2 = r4.getSources()
            r0 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            boolean r2 = r2.contains(r1)
            r1 = 0
            if (r3 == 0) goto L2c
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getData()
            if (r3 == 0) goto L2c
            java.lang.Object r3 = p042bi.n.W(r1, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            if (r3 == 0) goto L2c
            boolean r1 = r3.adjustLibrarySource()
        L2c:
            if (r2 == 0) goto L4f
            if (r1 == 0) goto L4f
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Integer[] r2 = new java.lang.Integer[]{r2}
            java.util.Set r2 = p042bi.L.t(r2)
            java.util.Set r3 = r4.getSources()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Set r3 = p042bi.v.F0(r3, r2)
            r2.addAll(r3)
            r4.setSources(r2)
            r2.toString()
        L4f:
            return
    }

    private final void adjustQueryCmdStatus(com.apple.android.music.mediaapi.repository.MediaApiResponse r2, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r3) {
            r1 = this;
            r1 = 0
            if (r2 == 0) goto L8
            java.util.Set r0 = r2.getSources()
            goto L9
        L8:
            r0 = r1
        L9:
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L3d
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L14
            goto L3d
        L14:
            if (r2 == 0) goto L1a
            java.util.Set r1 = r2.getSources()
        L1a:
            kotlin.jvm.internal.l.d(r1)
            java.util.Set r3 = r3.getSources()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = p042bi.v.R0(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = p042bi.v.F0(r3, r1)
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L3d
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.setQueryCmdStatus(r1)
        L3d:
            return
    }

    private final java.lang.Object adjustRecommendationModuleIfNeeded(com.apple.android.music.mediaapi.models.Recommendation r51, kotlin.coroutines.Continuation<? super kotlin.Unit> r52) {
            r50 = this;
            r0 = r52
            r2 = 1
            boolean r3 = r0 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37871
            if (r3 == 0) goto L18
            r3 = r0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1 r3 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37871) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L18
            int r4 = r4 - r5
            r3.label = r4
            r4 = r50
            goto L1f
        L18:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1 r3 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1
            r4 = r50
            r3.<init>(r4, r0)
        L1f:
            java.lang.Object r0 = r3.result
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r3.label
            r7 = 2
            if (r6 == 0) goto L80
            if (r6 == r2) goto L57
            if (r6 != r7) goto L4f
            java.lang.Object r4 = r3.L$6
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r6 = r3.L$5
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r10 = r3.L$4
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10
            java.lang.Object r11 = r3.L$3
            java.util.Iterator r11 = (java.util.Iterator) r11
            java.lang.Object r12 = r3.L$2
            com.apple.android.medialibrary.library.MediaLibrary r12 = (com.apple.android.medialibrary.library.MediaLibrary) r12
            java.lang.Object r13 = r3.L$1
            com.apple.android.music.mediaapi.models.Recommendation r13 = (com.apple.android.music.mediaapi.models.Recommendation) r13
            java.lang.Object r14 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r14 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r14
            p020ai.r.b(r0)
            r8 = r7
            r2 = 0
            goto L39c
        L4f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L57:
            java.lang.Object r4 = r3.L$8
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r6 = r3.L$7
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r10 = r3.L$6
            java.util.Map r10 = (java.util.Map) r10
            java.lang.Object r11 = r3.L$5
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r12 = r3.L$4
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r13 = r3.L$3
            java.util.Iterator r13 = (java.util.Iterator) r13
            java.lang.Object r14 = r3.L$2
            com.apple.android.medialibrary.library.MediaLibrary r14 = (com.apple.android.medialibrary.library.MediaLibrary) r14
            java.lang.Object r15 = r3.L$1
            com.apple.android.music.mediaapi.models.Recommendation r15 = (com.apple.android.music.mediaapi.models.Recommendation) r15
            java.lang.Object r7 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r7 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r7
            p020ai.r.b(r0)
            goto L1a5
        L80:
            p020ai.r.b(r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L4a5
            r6 = r0
            com.apple.android.medialibrary.library.a r6 = (com.apple.android.medialibrary.library.a) r6
            boolean r6 = r6.r()
            if (r6 != 0) goto L94
            goto L4a5
        L94:
            if (r51 == 0) goto L4a2
            java.util.Map r6 = r51.getRelationships()
            if (r6 == 0) goto L4a2
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
            r14 = r0
            r13 = r6
            r0 = r51
        La8:
            boolean r6 = r13.hasNext()
            if (r6 == 0) goto L4a0
            java.lang.Object r6 = r13.next()
            r12 = r6
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            java.lang.Object r15 = r12.getValue()
            com.apple.android.music.mediaapi.models.internals.Relationship r15 = (com.apple.android.music.mediaapi.models.internals.Relationship) r15
            com.apple.android.music.mediaapi.models.MediaEntity[] r15 = r15.getEntities()
            if (r15 == 0) goto L130
            int r8 = r15.length
            r1 = 0
            r9 = 0
        Ld8:
            if (r9 >= r8) goto L12b
            r19 = r2
            r2 = r15[r9]
            boolean r20 = C9.G.j(r2)
            if (r20 == 0) goto L11e
            com.apple.android.music.mediaapi.models.internals.Attributes r20 = r2.getAttributes()
            if (r20 != 0) goto L11e
            r20 = r8
            M6.d r8 = C9.G.t(r2)
            r50 = r9
            if (r8 == 0) goto L122
            boolean r9 = r2 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r9 == 0) goto L10b
            r11.add(r8)
            java.lang.String r2 = r2.getId()
            kotlin.jvm.internal.l.d(r2)
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r1)
            r10.put(r2, r8)
            goto L122
        L10b:
            r6.add(r8)
            java.lang.String r2 = r2.getId()
            kotlin.jvm.internal.l.d(r2)
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r1)
            r7.put(r2, r8)
            goto L122
        L11e:
            r20 = r8
            r50 = r9
        L122:
            int r1 = r1 + 1
            int r9 = r50 + 1
            r2 = r19
            r8 = r20
            goto Ld8
        L12b:
            r19 = r2
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L132
        L130:
            r19 = r2
        L132:
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.getAttributes()
            if (r1 == 0) goto L141
            com.apple.android.music.mediaapi.models.internals.Title r1 = r1.getTitle()
            if (r1 == 0) goto L141
            r1.getStringForDisplay()
        L141:
            r0.getId()
            r0.getParentId()
            java.lang.Object r1 = r12.getKey()
            r11.size()
            r6.size()
            java.lang.Object r2 = r12.getValue()
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L163
            int r2 = r2.length
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r2)
        L163:
            java.util.Objects.toString(r1)
            boolean r1 = r11.isEmpty()
            if (r1 != 0) goto L32f
            N6.a$b r1 = new N6.a$b
            r1.<init>()
            r2 = r19
            r1.f13181f = r2
            N6.g r1 = r1.a()
            zh.m r1 = r14.D(r11, r1)
            S.o1 r2 = new S.o1
            r8 = 6
            r2.<init>(r4, r8)
            r3.L$0 = r4
            r3.L$1 = r0
            r3.L$2 = r14
            r3.L$3 = r13
            r3.L$4 = r12
            r3.L$5 = r11
            r3.L$6 = r10
            r3.L$7 = r6
            r3.L$8 = r7
            r8 = 1
            r3.label = r8
            java.lang.Object r1 = p515z9.j.c(r1, r2, r3)
            if (r1 != r5) goto L1a0
            goto L398
        L1a0:
            r15 = r7
            r7 = r4
            r4 = r15
            r15 = r0
            r0 = r1
        L1a5:
            com.apple.android.medialibrary.results.l r0 = (com.apple.android.medialibrary.results.l) r0
            if (r0 == 0) goto L1b2
            r1 = 0
            r2 = 0
            r8 = 6
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = C9.G.p(r0, r1, r2, r8)
            r2 = r0
            goto L1b3
        L1b2:
            r2 = 0
        L1b3:
            java.lang.String r0 = r7.TAG
            r11.size()
            if (r2 == 0) goto L1c6
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r2.getData()
            if (r0 == 0) goto L1c6
            int r0 = r0.length
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r0)
        L1c6:
            if (r2 == 0) goto L32c
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r2.getData()
            if (r0 == 0) goto L32c
            int r1 = r0.length
            r2 = 0
        L1d0:
            if (r2 >= r1) goto L32a
            r8 = r0[r2]
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r8.getLibraryAttributes()
            if (r9 == 0) goto L1df
            java.lang.String r9 = r9.getCloudId()
            goto L1e0
        L1df:
            r9 = 0
        L1e0:
            java.lang.Object r11 = r10.get(r9)
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 == 0) goto L2f8
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r20 = r8.getLibraryAttributes()
            if (r20 == 0) goto L1f1
            r20.getCloudId()
        L1f1:
            r8.catalogId()
            com.apple.android.music.mediaapi.models.internals.Meta r20 = r8.getMeta()
            if (r20 == 0) goto L1fd
            r20.getCatalogIds()
        L1fd:
            java.lang.Object r20 = r12.getValue()
            com.apple.android.music.mediaapi.models.internals.Relationship r20 = (com.apple.android.music.mediaapi.models.internals.Relationship) r20
            com.apple.android.music.mediaapi.models.MediaEntity[] r20 = r20.getEntities()
            if (r20 == 0) goto L210
            int r21 = r11.intValue()
            r20 = r20[r21]
            goto L212
        L210:
            r20 = 0
        L212:
            if (r20 == 0) goto L2d4
            com.apple.android.music.mediaapi.models.internals.Meta r21 = r20.getMeta()
            if (r21 == 0) goto L2d4
            r50 = r0
            java.lang.String[] r0 = r21.getCatalogIds()
            if (r0 == 0) goto L2d0
            int r0 = r0.length
            if (r0 != 0) goto L22b
            r19 = 1
        L227:
            r21 = r1
            r0 = 1
            goto L22e
        L22b:
            r19 = 0
            goto L227
        L22e:
            r1 = r19 ^ 1
            if (r1 != r0) goto L244
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r8.getMeta()
            if (r0 == 0) goto L23d
            java.lang.String[] r0 = r0.getCatalogIds()
            goto L23e
        L23d:
            r0 = 0
        L23e:
            if (r0 == 0) goto L248
            int r0 = r0.length
            if (r0 != 0) goto L244
            goto L248
        L244:
            r20 = r2
            goto L2d7
        L248:
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r20.getMeta()
            if (r0 == 0) goto L253
            java.lang.String[] r0 = r0.getCatalogIds()
            goto L254
        L253:
            r0 = 0
        L254:
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r8.getMeta()
            if (r1 == 0) goto L25f
            java.lang.String[] r1 = r1.getCatalogIds()
            goto L260
        L25f:
            r1 = 0
        L260:
            if (r0 != 0) goto L266
            r0 = r1
            r20 = r2
            goto L274
        L266:
            r20 = r2
            if (r1 == 0) goto L274
            int r2 = r1.length
            if (r2 != 0) goto L26e
            goto L274
        L26e:
            java.lang.Object[] r0 = p242la.C5335f0.F(r1, r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
        L274:
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r8.getMeta()
            if (r1 != 0) goto L2bb
            com.apple.android.music.mediaapi.models.internals.Meta r22 = new com.apple.android.music.mediaapi.models.internals.Meta
            r46 = 0
            r47 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r48 = 33554431(0x1ffffff, float:9.403954E-38)
            r49 = 0
            r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49)
            r1 = r22
            r8.setMeta(r1)
        L2bb:
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r8.getMeta()
            if (r1 == 0) goto L2c6
            r1.setCatalogIds(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L2c6:
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r8.getMeta()
            if (r0 == 0) goto L2d7
            r0.getCatalogIds()
            goto L2d7
        L2d0:
            r21 = r1
            goto L244
        L2d4:
            r50 = r0
            goto L2d0
        L2d7:
            java.lang.Object r0 = r12.getValue()
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L2eb
            int r1 = r11.intValue()
            r0[r1] = r8
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L2eb:
            java.util.Map r0 = kotlin.jvm.internal.J.b(r10)
            java.lang.Object r0 = r0.remove(r9)
            java.lang.Integer r0 = (java.lang.Integer) r0
        L2f5:
            r19 = 1
            goto L322
        L2f8:
            r50 = r0
            r21 = r1
            r20 = r2
            java.lang.String r0 = r7.TAG
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r8.getLibraryAttributes()
            if (r1 == 0) goto L30b
            java.lang.String r2 = r1.getCloudId()
            goto L30c
        L30b:
            r2 = 0
        L30c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r8 = "adjustRecommendationModuleIfNeeded() ALBUMS NOT FOUND uid: "
            r1.<init>(r8)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            int r0 = android.util.Log.e(r0, r1)
            Nj.K.c(r0)
            goto L2f5
        L322:
            int r2 = r20 + 1
            r0 = r50
            r1 = r21
            goto L1d0
        L32a:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L32c:
            r11 = r13
            r13 = r15
            goto L334
        L32f:
            r11 = r7
            r7 = r4
            r4 = r11
            r11 = r13
            r13 = r0
        L334:
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto L35d
            java.util.Set r0 = r10.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L342:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L35d
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.util.Objects.toString(r2)
            java.util.Objects.toString(r1)
            goto L342
        L35d:
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L46b
            N6.i$a r0 = new N6.i$a
            r0.<init>()
            r2 = 1
            r0.f13181f = r2
            N6.g r0 = r0.a()
            zh.m r0 = r14.D(r6, r0)
            R4.n r1 = new R4.n
            r2 = 7
            r1.<init>(r7, r2)
            r3.L$0 = r7
            r3.L$1 = r13
            r3.L$2 = r14
            r3.L$3 = r11
            r3.L$4 = r12
            r3.L$5 = r6
            r3.L$6 = r4
            r2 = 0
            r3.L$7 = r2
            r3.L$8 = r2
            r8 = 2
            r3.label = r8
            java.lang.Object r0 = p515z9.j.c(r0, r1, r3)
            if (r0 != r5) goto L399
        L398:
            return r5
        L399:
            r10 = r12
            r12 = r14
            r14 = r7
        L39c:
            com.apple.android.medialibrary.results.l r0 = (com.apple.android.medialibrary.results.l) r0
            r1 = 0
            r9 = 6
            if (r0 == 0) goto L3a7
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = C9.G.p(r0, r1, r2, r9)
            goto L3a8
        L3a7:
            r0 = r2
        L3a8:
            java.lang.String r7 = r14.TAG
            r6.size()
            if (r0 == 0) goto L3bb
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r0.getData()
            if (r6 == 0) goto L3bb
            int r6 = r6.length
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
        L3bb:
            if (r0 == 0) goto L466
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
            if (r0 == 0) goto L466
            int r6 = r0.length
            r7 = r1
        L3c5:
            if (r7 >= r6) goto L461
            r15 = r0[r7]
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r16 = r15.getLibraryAttributes()
            if (r16 == 0) goto L3d6
            java.lang.String r16 = r16.getUniversalCloudId()
            r1 = r16
            goto L3d7
        L3d6:
            r1 = r2
        L3d7:
            java.lang.Object r17 = r4.get(r1)
            java.lang.Integer r17 = (java.lang.Integer) r17
            if (r17 == 0) goto L436
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r18 = r15.getLibraryAttributes()
            if (r18 == 0) goto L3e8
            r18.getUniversalCloudId()
        L3e8:
            java.lang.Object r18 = r10.getValue()
            com.apple.android.music.mediaapi.models.internals.Relationship r18 = (com.apple.android.music.mediaapi.models.internals.Relationship) r18
            com.apple.android.music.mediaapi.models.MediaEntity[] r18 = r18.getEntities()
            if (r18 == 0) goto L3fb
            int r20 = r17.intValue()
            r18 = r18[r20]
            goto L3fd
        L3fb:
            r18 = r2
        L3fd:
            if (r18 == 0) goto L404
            com.apple.android.music.mediaapi.models.internals.Meta r20 = r18.getMeta()
            goto L406
        L404:
            r20 = r2
        L406:
            if (r20 == 0) goto L415
            com.apple.android.music.mediaapi.models.internals.Meta r20 = r15.getMeta()
            if (r20 != 0) goto L415
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r18.getMeta()
            r15.setMeta(r2)
        L415:
            java.lang.Object r2 = r10.getValue()
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L429
            int r17 = r17.intValue()
            r2[r17] = r15
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L429:
            java.util.Map r2 = kotlin.jvm.internal.J.b(r4)
            java.lang.Object r1 = r2.remove(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
        L433:
            r19 = 1
            goto L45a
        L436:
            java.lang.String r1 = r14.TAG
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r15.getLibraryAttributes()
            if (r2 == 0) goto L443
            java.lang.String r2 = r2.getUniversalCloudId()
            goto L444
        L443:
            r2 = 0
        L444:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r8 = "adjustRecommendationModuleIfNeeded() PLAYLIST NOT FOUND uid: "
            r15.<init>(r8)
            r15.append(r2)
            java.lang.String r2 = r15.toString()
            int r1 = android.util.Log.e(r1, r2)
            Nj.K.c(r1)
            goto L433
        L45a:
            int r7 = r7 + 1
            r1 = 0
            r2 = 0
            r8 = 2
            goto L3c5
        L461:
            r19 = 1
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L468
        L466:
            r19 = 1
        L468:
            r0 = r13
            r13 = r11
            goto L471
        L46b:
            r9 = 6
            r19 = 1
            r12 = r14
            r14 = r7
            goto L468
        L471:
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L49a
            java.util.Set r1 = r4.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L47f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L49a
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            java.util.Objects.toString(r4)
            java.util.Objects.toString(r2)
            goto L47f
        L49a:
            r4 = r14
            r2 = r19
            r14 = r12
            goto La8
        L4a0:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L4a2:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L4a5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final com.apple.android.medialibrary.results.l adjustRecommendationModuleIfNeeded$lambda$32$lambda$24(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, java.lang.Throwable r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r1 = r1.TAG
            r1 = 0
            return r1
    }

    private static final com.apple.android.medialibrary.results.l adjustRecommendationModuleIfNeeded$lambda$32$lambda$28(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, java.lang.Throwable r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r1 = r1.TAG
            r1 = 0
            return r1
    }

    public static /* synthetic */ com.apple.android.medialibrary.results.l b(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, java.lang.Throwable r1) {
            com.apple.android.medialibrary.results.l r0 = adjustPlaylistItemsAssociations$lambda$16(r0, r1)
            return r0
    }

    public static /* synthetic */ com.apple.android.medialibrary.results.l c(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, java.lang.Throwable r1) {
            com.apple.android.medialibrary.results.l r0 = adjustRecommendationModuleIfNeeded$lambda$32$lambda$24(r0, r1)
            return r0
    }

    private final boolean checkIfCatalogueError(java.util.Set<java.lang.Integer> r4, com.apple.android.music.mediaapi.repository.MediaApiResponse r5) {
            r3 = this;
            boolean r3 = C9.E.c(r4)
            r4 = 0
            if (r5 == 0) goto Lc
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r5.getData()
            goto Ld
        Lc:
            r0 = r4
        Ld:
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L13
            r0 = r1
            goto L14
        L13:
            r0 = r2
        L14:
            if (r3 == 0) goto L45
            if (r0 == 0) goto L45
            if (r5 == 0) goto L22
            com.apple.android.music.mediaapi.models.Error[] r3 = r5.getErrors()
            if (r3 == 0) goto L22
            int r3 = r3.length
            goto L23
        L22:
            r3 = r2
        L23:
            if (r3 <= 0) goto L45
            if (r5 == 0) goto L2f
            com.apple.android.music.mediaapi.models.Error[] r3 = r5.getErrors()
            if (r3 == 0) goto L2f
            r4 = r3[r2]
        L2f:
            java.util.Objects.toString(r4)
            if (r4 == 0) goto L3f
            java.lang.Integer r3 = r4.getStatus()
            if (r3 == 0) goto L3f
            int r3 = r3.intValue()
            goto L40
        L3f:
            r3 = r2
        L40:
            r4 = 404(0x194, float:5.66E-43)
            if (r3 != r4) goto L45
            return r1
        L45:
            return r2
    }

    private final java.lang.Object clearRecommendationsCache(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            Nj.i0 r0 = r3.recommendationsCacheDispatcher
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$clearRecommendationsCache$2 r1 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$clearRecommendationsCache$2
            r2 = 0
            r1.<init>(r3, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r4)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L11
            return r3
        L11:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private final com.apple.android.music.mediaapi.repository.MediaApiPage createLibraryMediaApiPageIfNeeded(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2) {
            r1 = this;
            N6.g r1 = r2.getMediaLibraryQueryParams()
            if (r1 == 0) goto La
            N6.j r1 = r1.g()
        La:
            N6.g r1 = r2.getMediaLibraryQueryParams()
            r2 = 0
            if (r1 == 0) goto L1a
            N6.j r1 = r1.g()
            if (r1 == 0) goto L1a
            int r1 = r1.f13201a
            goto L1b
        L1a:
            r1 = r2
        L1b:
            if (r1 <= 0) goto L23
            com.apple.android.music.mediaapi.repository.MediaApiPage r0 = new com.apple.android.music.mediaapi.repository.MediaApiPage
            r0.<init>(r2, r1)
            return r0
        L23:
            r1 = 0
            return r1
    }

    public static /* synthetic */ com.apple.android.medialibrary.results.l d(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0, java.lang.Throwable r1) {
            com.apple.android.medialibrary.results.l r0 = queryLibraryEntityMetadata$lambda$3(r0, r1)
            return r0
    }

    private final java.lang.Object getCatalogResponse(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r7, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r8) {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37891
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getCatalogResponse$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37891) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getCatalogResponse$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getCatalogResponse$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            p020ai.r.b(r8)
            goto L6c
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            java.lang.Object r6 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r6 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r6
            p020ai.r.b(r8)
            goto L5f
        L3b:
            p020ai.r.b(r8)
            java.util.Set r8 = r7.getSources()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r5)
            boolean r8 = r8.contains(r2)
            if (r8 == 0) goto L7d
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r7.getMediaEntity()
            java.util.Objects.toString(r8)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r8 = r6.queryFromCatalog(r7, r0)
            if (r8 != r1) goto L5f
            goto L6b
        L5f:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r8 = r6.adjustCatalogResponse(r8, r0)
            if (r8 != r1) goto L6c
        L6b:
            return r1
        L6c:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto L7c
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            java.util.Set r6 = G.b.m(r6)
            r8.setSources(r6)
        L7c:
            return r8
        L7d:
            return r3
    }

    private final java.lang.Object getLocalCacheResponse(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r9) {
            r7 = this;
            boolean r0 = r9 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37941
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getLocalCacheResponse$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37941) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getLocalCacheResponse$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getLocalCacheResponse$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L49
            if (r2 == r6) goto L41
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            p020ai.r.b(r9)
            goto Lab
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r7 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r7
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L3f
            goto L80
        L3f:
            r8 = move-exception
            goto L92
        L41:
            java.lang.Object r7 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r7 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r7
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L3f
            goto L73
        L49:
            p020ai.r.b(r9)
            java.util.Set r9 = r8.getSources()     // Catch: java.lang.Exception -> L3f
            java.lang.Integer r2 = new java.lang.Integer     // Catch: java.lang.Exception -> L3f
            r2.<init>(r6)     // Catch: java.lang.Exception -> L3f
            boolean r9 = r9.contains(r2)     // Catch: java.lang.Exception -> L3f
            if (r9 == 0) goto L91
            boolean r9 = r8.getIgnoreCache()     // Catch: java.lang.Exception -> L3f
            if (r9 != 0) goto L91
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r8.getMediaEntity()     // Catch: java.lang.Exception -> L3f
            java.util.Objects.toString(r9)     // Catch: java.lang.Exception -> L3f
            r0.L$0 = r7     // Catch: java.lang.Exception -> L3f
            r0.label = r6     // Catch: java.lang.Exception -> L3f
            java.lang.Object r9 = r7.queryFromCache(r8, r0)     // Catch: java.lang.Exception -> L3f
            if (r9 != r1) goto L73
            goto Laa
        L73:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9     // Catch: java.lang.Exception -> L3f
            r0.L$0 = r7     // Catch: java.lang.Exception -> L3f
            r0.label = r4     // Catch: java.lang.Exception -> L3f
            java.lang.Object r9 = r7.adjustCatalogResponse(r9, r0)     // Catch: java.lang.Exception -> L3f
            if (r9 != r1) goto L80
            goto Laa
        L80:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9     // Catch: java.lang.Exception -> L3f
            if (r9 == 0) goto L90
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.lang.Exception -> L3f
            r8.<init>(r6)     // Catch: java.lang.Exception -> L3f
            java.util.Set r8 = G.b.m(r8)     // Catch: java.lang.Exception -> L3f
            r9.setSources(r8)     // Catch: java.lang.Exception -> L3f
        L90:
            return r9
        L91:
            return r5
        L92:
            java.lang.String r9 = r7.TAG
            r8.getMessage()
            com.apple.android.music.mediaapi.cache.MediaApiCache r8 = r7.cache
            p9.c r8 = r8.b()
            r8.clear()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r7 = r7.clearRecommendationsCache(r0)
            if (r7 != r1) goto Lab
        Laa:
            return r1
        Lab:
            return r5
    }

    private final p455w9.InterfaceC6589a getMediaApi() {
            r1 = this;
            boolean r0 = r1.isLocalResourceCacheEnabled()
            if (r0 == 0) goto L9
            w9.a r1 = r1.mediaApi
            return r1
        L9:
            w9.a r1 = E.a.i()
            return r1
    }

    private final java.lang.Object getMediaLibraryResponse(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r7, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r8) {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37951
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getMediaLibraryResponse$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37951) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getMediaLibraryResponse$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getMediaLibraryResponse$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L28
            p020ai.r.b(r8)
            goto L61
        L28:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L30:
            p020ai.r.b(r8)
            java.util.Set r8 = r7.getSources()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r3)
            boolean r8 = r8.contains(r2)
            r2 = 0
            if (r8 == 0) goto L97
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r7.getMediaEntity()
            java.util.Objects.toString(r8)
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
            if (r8 == 0) goto L8c
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
            boolean r5 = r8.r()
            if (r5 == 0) goto L72
            r0.label = r4
            java.lang.Object r8 = r6.queryFromMediaLibrary(r7, r0)
            if (r8 != r1) goto L61
            return r1
        L61:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto L71
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r3)
            java.util.Set r6 = G.b.m(r6)
            r8.setSources(r6)
        L71:
            return r8
        L72:
            java.lang.String r6 = r6.TAG
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r7 = r8.f37779h
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "getMediaLibraryResponse() ERROR SOURCE_LIBRARY MediaLibrary state: "
            r8.<init>(r0)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            int r6 = android.util.Log.e(r6, r7)
            Nj.K.c(r6)
            return r2
        L8c:
            java.lang.String r6 = r6.TAG
            java.lang.String r7 = "getMediaLibraryResponse() ERROR SOURCE_LIBRARY MediaLibrary is not instantiated"
            int r6 = android.util.Log.e(r6, r7)
            Nj.K.c(r6)
        L97:
            return r2
    }

    private final boolean isLocalResourceCacheEnabled() {
            r0 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto Lb
            boolean r0 = r0.isResourceCacheEnabled()
            return r0
        Lb:
            r0 = 1
            return r0
    }

    private final java.lang.Object performQuery(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r11, p308oi.p<? super com.apple.android.music.mediaapi.repository.MediaApiResponse, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            r10 = this;
            boolean r0 = r13 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37961
            if (r0 == 0) goto L13
            r0 = r13
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$performQuery$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37961) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$performQuery$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$performQuery$1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            switch(r2) {
                case 0: goto L13c;
                case 1: goto L12a;
                case 2: goto L116;
                case 3: goto L101;
                case 4: goto Le5;
                case 5: goto Lca;
                case 6: goto Lb3;
                case 7: goto L9c;
                case 8: goto L83;
                case 9: goto L68;
                case 10: goto L4b;
                case 11: goto L3a;
                case 12: goto L35;
                case 13: goto L30;
                case 14: goto L2b;
                default: goto L23;
            }
        L23:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L2b:
            p020ai.r.b(r13)
            goto L36f
        L30:
            p020ai.r.b(r13)
            goto L34b
        L35:
            p020ai.r.b(r13)
            goto L32a
        L3a:
            java.lang.Object r10 = r0.L$2
            oi.p r10 = (p308oi.p) r10
            java.lang.Object r11 = r0.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r11 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r11
            java.lang.Object r12 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r12 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r12
            p020ai.r.b(r13)
            goto L30f
        L4b:
            long r10 = r0.J$0
            java.lang.Object r12 = r0.L$3
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r12 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r12
            java.lang.Object r2 = r0.L$2
            oi.p r2 = (p308oi.p) r2
            java.lang.Object r3 = r0.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r3 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r3
            java.lang.Object r5 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r5 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r5
            p020ai.r.b(r13)
            r9 = r2
            r2 = r13
            r13 = r5
            r5 = r10
            r10 = r9
            r11 = r3
            goto L2f5
        L68:
            java.lang.Object r10 = r0.L$4
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            java.lang.Object r11 = r0.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r11
            java.lang.Object r12 = r0.L$2
            oi.p r12 = (p308oi.p) r12
            java.lang.Object r2 = r0.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r2
            java.lang.Object r3 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r3 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r3
            p020ai.r.b(r13)
            r13 = r12
            r12 = r3
            goto L2cd
        L83:
            java.lang.Object r10 = r0.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            java.lang.Object r11 = r0.L$2
            oi.p r11 = (p308oi.p) r11
            java.lang.Object r12 = r0.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r12 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r12
            java.lang.Object r2 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r2
            p020ai.r.b(r13)
            r9 = r11
            r11 = r10
            r10 = r12
            r12 = r9
            goto L295
        L9c:
            boolean r10 = r0.Z$0
            java.lang.Object r11 = r0.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r11
            java.lang.Object r12 = r0.L$2
            oi.p r12 = (p308oi.p) r12
            java.lang.Object r2 = r0.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r2
            java.lang.Object r3 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r3 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r3
            p020ai.r.b(r13)
            goto L25f
        Lb3:
            boolean r10 = r0.Z$0
            java.lang.Object r11 = r0.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r11
            java.lang.Object r12 = r0.L$2
            oi.p r12 = (p308oi.p) r12
            java.lang.Object r2 = r0.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r2
            java.lang.Object r3 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r3 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r3
            p020ai.r.b(r13)
            goto L23b
        Lca:
            boolean r10 = r0.Z$0
            java.lang.Object r11 = r0.L$4
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r11 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r11
            java.lang.Object r12 = r0.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
            java.lang.Object r2 = r0.L$2
            oi.p r2 = (p308oi.p) r2
            java.lang.Object r3 = r0.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r3 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r3
            java.lang.Object r5 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r5 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r5
            p020ai.r.b(r13)
            goto L21e
        Le5:
            boolean r10 = r0.Z$0
            java.lang.Object r11 = r0.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r11
            java.lang.Object r12 = r0.L$2
            oi.p r12 = (p308oi.p) r12
            java.lang.Object r2 = r0.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r2 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r2
            java.lang.Object r3 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r3 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r3
            p020ai.r.b(r13)
            r9 = r12
            r12 = r11
            r11 = r3
            r3 = r2
            r2 = r9
            goto L1dc
        L101:
            java.lang.Object r10 = r0.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            java.lang.Object r11 = r0.L$2
            oi.p r11 = (p308oi.p) r11
            java.lang.Object r12 = r0.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r12 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r12
            java.lang.Object r2 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r2
            p020ai.r.b(r13)
            goto L1a2
        L116:
            java.lang.Object r10 = r0.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            java.lang.Object r11 = r0.L$2
            oi.p r11 = (p308oi.p) r11
            java.lang.Object r12 = r0.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r12 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r12
            java.lang.Object r2 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r2
            p020ai.r.b(r13)
            goto L189
        L12a:
            java.lang.Object r10 = r0.L$2
            r12 = r10
            oi.p r12 = (p308oi.p) r12
            java.lang.Object r10 = r0.L$1
            r11 = r10
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r11 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r11
            java.lang.Object r10 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r10 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r10
            p020ai.r.b(r13)
            goto L168
        L13c:
            p020ai.r.b(r13)
            java.util.Set r13 = r11.getSources()
            r11.getForceRefresh()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r11.getMediaEntity()
            if (r2 == 0) goto L14f
            r2.getId()
        L14f:
            java.util.Objects.toString(r13)
            long r5 = java.lang.System.currentTimeMillis()
            r0.L$0 = r10
            r0.L$1 = r11
            r0.L$2 = r12
            r0.J$0 = r5
            r0.label = r3
            java.lang.Object r13 = r10.getMediaLibraryResponse(r11, r0)
            if (r13 != r1) goto L168
            goto L36e
        L168:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            java.lang.String r2 = r10.TAG
            java.lang.System.currentTimeMillis()
            if (r13 == 0) goto L1a7
            r0.L$0 = r10
            r0.L$1 = r11
            r0.L$2 = r12
            r0.L$3 = r13
            r2 = 2
            r0.label = r2
            java.lang.Object r2 = r10.adjustLibraryResponse(r13, r0)
            if (r2 != r1) goto L184
            goto L36e
        L184:
            r2 = r12
            r12 = r11
            r11 = r2
            r2 = r10
            r10 = r13
        L189:
            r2.adjustQueryCmdStatus(r10, r12)
            r2.adjustQueryCmdLibrarySourceIfNeeded(r10, r12)
            r0.L$0 = r2
            r0.L$1 = r12
            r0.L$2 = r11
            r0.L$3 = r10
            r13 = 3
            r0.label = r13
            java.lang.Object r13 = r11.invoke(r10, r0)
            if (r13 != r1) goto L1a2
            goto L36e
        L1a2:
            r13 = r12
            r12 = r11
            r11 = r13
            r13 = r10
            r10 = r2
        L1a7:
            java.util.Set r2 = r11.getSources()
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r3)
            boolean r2 = r2.contains(r5)
            boolean r3 = r10.isLocalResourceCacheEnabled()
            if (r3 == 0) goto L263
            long r5 = java.lang.System.currentTimeMillis()
            r0.L$0 = r10
            r0.L$1 = r11
            r0.L$2 = r12
            r0.L$3 = r13
            r0.Z$0 = r2
            r0.J$0 = r5
            r3 = 4
            r0.label = r3
            java.lang.Object r3 = r10.getLocalCacheResponse(r11, r0)
            if (r3 != r1) goto L1d5
            goto L36e
        L1d5:
            r9 = r11
            r11 = r10
            r10 = r2
            r2 = r12
            r12 = r13
            r13 = r3
            r3 = r9
        L1dc:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            java.lang.String r5 = r11.TAG
            java.lang.System.currentTimeMillis()
            java.util.Objects.toString(r13)
            if (r13 == 0) goto L1f8
            boolean r10 = r13.isExpired()
            r3.getShouldEmitExpired()
            if (r10 == 0) goto L1fe
            boolean r5 = r3.getShouldEmitExpired()
            if (r5 == 0) goto L1f8
            goto L1fe
        L1f8:
            r13 = r12
            r12 = r2
            r2 = r11
            r11 = r3
            goto L266
        L1fe:
            java.util.Set r5 = r3.getMergeStrategy()
            java.util.Set r6 = r3.getSources()
            r0.L$0 = r11
            r0.L$1 = r3
            r0.L$2 = r2
            r0.L$3 = r12
            r0.L$4 = r11
            r0.Z$0 = r10
            r7 = 5
            r0.label = r7
            java.lang.Object r13 = C9.E.r(r12, r13, r5, r6, r0)
            if (r13 != r1) goto L21d
            goto L36e
        L21d:
            r5 = r11
        L21e:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            r0.L$0 = r5
            r0.L$1 = r3
            r0.L$2 = r2
            r0.L$3 = r12
            r0.L$4 = r4
            r0.Z$0 = r10
            r6 = 6
            r0.label = r6
            java.lang.Object r13 = r11.adjustMergedResponse(r13, r0)
            if (r13 != r1) goto L237
            goto L36e
        L237:
            r11 = r12
            r12 = r2
            r2 = r3
            r3 = r5
        L23b:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            if (r10 != 0) goto L248
            boolean r5 = r2.getForceRefresh()
            if (r5 != 0) goto L248
            r3.adjustQueryCmdStatus(r13, r2)
        L248:
            java.lang.String r5 = r3.TAG
            r0.L$0 = r3
            r0.L$1 = r2
            r0.L$2 = r12
            r0.L$3 = r11
            r0.Z$0 = r10
            r5 = 7
            r0.label = r5
            java.lang.Object r13 = r12.invoke(r13, r0)
            if (r13 != r1) goto L25f
            goto L36e
        L25f:
            r13 = r11
            r11 = r2
            r2 = r3
            goto L266
        L263:
            r9 = r2
            r2 = r10
            r10 = r9
        L266:
            java.lang.String r3 = r2.TAG
            r11.getForceRefresh()
            if (r10 != 0) goto L277
            boolean r10 = r11.getForceRefresh()
            if (r10 == 0) goto L274
            goto L277
        L274:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L277:
            long r5 = java.lang.System.currentTimeMillis()
            r0.L$0 = r2
            r0.L$1 = r11
            r0.L$2 = r12
            r0.L$3 = r13
            r0.J$0 = r5
            r10 = 8
            r0.label = r10
            java.lang.Object r10 = r2.getCatalogResponse(r11, r0)
            if (r10 != r1) goto L291
            goto L36e
        L291:
            r9 = r13
            r13 = r10
            r10 = r11
            r11 = r9
        L295:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            java.lang.String r3 = r2.TAG
            java.lang.System.currentTimeMillis()
            java.util.Set r3 = r10.getSources()
            boolean r3 = r2.checkIfCatalogueError(r3, r13)
            java.util.Set r5 = r10.getSources()
            java.util.Objects.toString(r13)
            java.util.Objects.toString(r5)
            if (r13 == 0) goto L32d
            if (r3 != 0) goto L32d
            r0.L$0 = r2
            r0.L$1 = r10
            r0.L$2 = r12
            r0.L$3 = r11
            r0.L$4 = r13
            r3 = 9
            r0.label = r3
            java.lang.Object r3 = r2.addToCache(r13, r10, r0)
            if (r3 != r1) goto L2c8
            goto L36e
        L2c8:
            r9 = r2
            r2 = r10
            r10 = r13
            r13 = r12
            r12 = r9
        L2cd:
            long r5 = java.lang.System.currentTimeMillis()
            java.util.Set r3 = r2.getMergeStrategy()
            java.util.Set r7 = r2.getSources()
            r0.L$0 = r12
            r0.L$1 = r2
            r0.L$2 = r13
            r0.L$3 = r12
            r0.L$4 = r4
            r0.J$0 = r5
            r8 = 10
            r0.label = r8
            java.lang.Object r10 = C9.E.r(r11, r10, r3, r7, r0)
            if (r10 != r1) goto L2f1
            goto L36e
        L2f1:
            r11 = r2
            r2 = r10
            r10 = r13
            r13 = r12
        L2f5:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
            r0.L$0 = r13
            r0.L$1 = r11
            r0.L$2 = r10
            r0.L$3 = r4
            r0.J$0 = r5
            r3 = 11
            r0.label = r3
            java.lang.Object r12 = r12.adjustMergedResponse(r2, r0)
            if (r12 != r1) goto L30c
            goto L36e
        L30c:
            r9 = r13
            r13 = r12
            r12 = r9
        L30f:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            java.lang.String r2 = r12.TAG
            java.lang.System.currentTimeMillis()
            r12.adjustQueryCmdStatus(r13, r11)
            r0.L$0 = r4
            r0.L$1 = r4
            r0.L$2 = r4
            r11 = 12
            r0.label = r11
            java.lang.Object r10 = r10.invoke(r13, r0)
            if (r10 != r1) goto L32a
            goto L36e
        L32a:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L32d:
            if (r11 == 0) goto L34e
            java.lang.Integer r10 = new java.lang.Integer
            r13 = 0
            r10.<init>(r13)
            r11.setQueryCmdStatus(r10)
            r0.L$0 = r4
            r0.L$1 = r4
            r0.L$2 = r4
            r0.L$3 = r4
            r10 = 13
            r0.label = r10
            java.lang.Object r10 = r12.invoke(r11, r0)
            if (r10 != r1) goto L34b
            goto L36e
        L34b:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L34e:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r10.<init>()
            java.lang.Integer r11 = new java.lang.Integer
            r13 = -1
            r11.<init>(r13)
            r10.setQueryCmdStatus(r11)
            r0.L$0 = r4
            r0.L$1 = r4
            r0.L$2 = r4
            r0.L$3 = r4
            r11 = 14
            r0.label = r11
            java.lang.Object r10 = r12.invoke(r10, r0)
            if (r10 != r1) goto L36f
        L36e:
            return r1
        L36f:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }

    private final java.lang.Object queryCatalogRecommendations(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r18, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r19) {
            r17 = this;
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37971
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryCatalogRecommendations$1 r2 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37971) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryCatalogRecommendations$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryCatalogRecommendations$1
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.result
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 1
            r6 = 4
            r7 = 3
            r8 = 2
            if (r4 == 0) goto L68
            if (r4 == r5) goto L60
            if (r4 == r8) goto L57
            if (r4 == r7) goto L45
            if (r4 != r6) goto L3d
            java.lang.Object r0 = r2.L$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r2 = r2.L$0
            com.apple.android.music.mediaapi.models.Recommendation r2 = (com.apple.android.music.mediaapi.models.Recommendation) r2
            p020ai.r.b(r1)
            goto L122
        L3d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L45:
            java.lang.Object r0 = r2.L$1
            com.apple.android.music.mediaapi.models.Recommendation r0 = (com.apple.android.music.mediaapi.models.Recommendation) r0
            java.lang.Object r4 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r4 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r4
            p020ai.r.b(r1)
            r16 = r4
            r4 = r0
            r0 = r16
            goto Lf8
        L57:
            java.lang.Object r0 = r2.L$0
            com.apple.android.music.mediaapi.models.Recommendation r0 = (com.apple.android.music.mediaapi.models.Recommendation) r0
            p020ai.r.b(r1)
            goto Ldf
        L60:
            java.lang.Object r0 = r2.L$0
            com.apple.android.music.mediaapi.models.Recommendation r0 = (com.apple.android.music.mediaapi.models.Recommendation) r0
            p020ai.r.b(r1)
            goto Lcc
        L68:
            p020ai.r.b(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r18.getMediaEntity()
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Recommendation"
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.Recommendation r1 = (com.apple.android.music.mediaapi.models.Recommendation) r1
            java.util.Map r4 = r18.getUrlQueryParams()
            java.util.LinkedHashMap r4 = p042bi.H.B(r4)
            java.util.List r9 = com.apple.android.music.mediaapi.models.gson.MediaApiGsonKt.getMEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES()
            r10 = r9
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            r13 = 0
            r14 = 0
            java.lang.String r11 = ","
            r12 = 0
            r15 = 62
            java.lang.String r9 = p042bi.v.j0(r10, r11, r12, r13, r14, r15)
            java.lang.String r10 = "types"
            r4.put(r10, r9)
            r1.getId()
            r1.getParentId()
            java.lang.String r9 = r1.getId()
            if (r9 == 0) goto Le2
            java.lang.String r9 = r1.getParentId()
            if (r9 == 0) goto Le2
            boolean r6 = r18.getSeeAll()
            if (r6 == 0) goto Lcf
            w9.a r0 = r0.getMediaApi()
            java.lang.String r4 = r1.getId()
            kotlin.jvm.internal.l.d(r4)
            java.util.Map r6 = r18.getUrlQueryParams()
            r2.L$0 = r1
            r2.label = r5
            java.lang.Object r0 = r0.L(r2, r4, r6)
            if (r0 != r3) goto Lc7
            goto L11f
        Lc7:
            r16 = r1
            r1 = r0
            r0 = r16
        Lcc:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            goto L126
        Lcf:
            r2.L$0 = r1
            r2.label = r8
            java.lang.Object r0 = r0.refreshRecommendation(r1, r4, r2)
            if (r0 != r3) goto Lda
            goto L11f
        Lda:
            r16 = r1
            r1 = r0
            r0 = r16
        Ldf:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            goto L126
        Le2:
            w9.a r5 = r0.getMediaApi()
            r2.L$0 = r0
            r2.L$1 = r1
            r2.label = r7
            java.lang.Object r4 = r5.b(r4, r2)
            if (r4 != r3) goto Lf3
            goto L11f
        Lf3:
            r16 = r4
            r4 = r1
            r1 = r16
        Lf8:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            if (r1 == 0) goto L101
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r1.getData()
            goto L102
        L101:
            r5 = 0
        L102:
            if (r5 == 0) goto L125
            int r5 = r5.length
            if (r5 != 0) goto L108
            goto L125
        L108:
            java.lang.String r5 = r4.getParentId()
            if (r5 == 0) goto L125
            java.lang.String r5 = r0.TAG
            r4.getParentId()
            r2.L$0 = r4
            r2.L$1 = r1
            r2.label = r6
            java.lang.Object r0 = r0.clearRecommendationsCache(r2)
            if (r0 != r3) goto L120
        L11f:
            return r3
        L120:
            r0 = r1
            r2 = r4
        L122:
            r1 = r0
            r0 = r2
            goto L126
        L125:
            r0 = r4
        L126:
            java.lang.String r0 = r0.getParentId()
            if (r1 == 0) goto L144
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r1.getData()
            if (r2 == 0) goto L144
            int r3 = r2.length
            r4 = 0
        L134:
            if (r4 >= r3) goto L144
            r5 = r2[r4]
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r6 == 0) goto L141
            com.apple.android.music.mediaapi.models.Recommendation r5 = (com.apple.android.music.mediaapi.models.Recommendation) r5
            r5.setParentId(r0)
        L141:
            int r4 = r4 + 1
            goto L134
        L144:
            return r1
    }

    private final java.lang.Object queryEntityLibraryMetadata(com.apple.android.music.mediaapi.models.MediaEntity r9, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.MediaEntity> r10) {
            r8 = this;
            boolean r0 = r10 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37991
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityLibraryMetadata$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37991) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityLibraryMetadata$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityLibraryMetadata$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r8 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r8 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r8
            p020ai.r.b(r10)
            goto L9e
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            p020ai.r.b(r10)
            if (r9 == 0) goto Lda
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r9.getLibraryAttributes()
            if (r10 == 0) goto L4b
            long r6 = r10.getPersistentId()
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r6)
            goto L4c
        L4b:
            r10 = r5
        L4c:
            if (r10 == 0) goto L50
            r10 = r3
            goto L51
        L50:
            r10 = r4
        L51:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r9.getLibraryAttributes()
            if (r2 == 0) goto L5c
            java.lang.String r2 = r2.getCloudId()
            goto L5d
        L5c:
            r2 = r5
        L5d:
            if (r2 == 0) goto L61
            r2 = r3
            goto L62
        L61:
            r2 = r4
        L62:
            r9.getType()
            boolean r6 = C9.G.j(r9)
            if (r6 != 0) goto L72
            if (r10 != 0) goto L72
            if (r2 == 0) goto L70
            goto L72
        L70:
            r10 = r4
            goto L73
        L72:
            r10 = r3
        L73:
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L80
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r2 = r2.r()
            goto L81
        L80:
            r2 = r4
        L81:
            if (r2 == 0) goto Lcf
            if (r10 == 0) goto Lcf
            java.util.ArrayList r9 = C9.G.u(r9)
            if (r9 == 0) goto L92
            java.lang.Object r9 = p042bi.v.b0(r9)
            M6.d r9 = (M6.d) r9
            goto L93
        L92:
            r9 = r5
        L93:
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r10 = r8.queryLibraryEntityMetadata(r9, r4, r0)
            if (r10 != r1) goto L9e
            return r1
        L9e:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            if (r10 == 0) goto La7
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r10.getData()
            goto La8
        La7:
            r9 = r5
        La8:
            if (r9 == 0) goto Lb4
            int r9 = r9.length
            if (r9 != 0) goto Laf
            r9 = r3
            goto Lb0
        Laf:
            r9 = r4
        Lb0:
            if (r9 == 0) goto Lb3
            goto Lb4
        Lb3:
            r3 = r4
        Lb4:
            if (r3 != 0) goto Lc3
            if (r10 == 0) goto Lc0
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r10.getData()
            if (r8 == 0) goto Lc0
            r5 = r8[r4]
        Lc0:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r5
        Lc3:
            java.lang.String r8 = r8.TAG
            java.lang.String r9 = "queryEntityLibraryMetadata() ERROR MediaLibrary could not find the correct id"
            int r8 = android.util.Log.e(r8, r9)
            Nj.K.c(r8)
            return r5
        Lcf:
            java.lang.String r8 = r8.TAG
            java.lang.String r9 = "queryEntityLibraryMetadata() ERROR invalid id"
            int r8 = android.util.Log.e(r8, r9)
            Nj.K.c(r8)
        Lda:
            return r5
    }

    private final java.lang.Object queryFromCache(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r9) {
            r7 = this;
            boolean r0 = r9 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38021
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCache$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38021) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCache$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCache$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L46
            if (r2 == r4) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r7 = r0.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r0.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r8
            java.lang.Object r0 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r0
            p020ai.r.b(r9)
            r4 = r7
            r7 = r0
            goto Lc2
        L3a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L42:
            p020ai.r.b(r9)
            return r9
        L46:
            p020ai.r.b(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r8.getMediaEntity()
            if (r9 != 0) goto L57
            boolean r9 = r8.isCustomPath()
            if (r9 != 0) goto L57
            goto L106
        L57:
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r8.getMediaEntity()
            if (r9 == 0) goto L60
            r9.getType()
        L60:
            if (r9 == 0) goto L65
            r9.getId()
        L65:
            r8.getPath()
            com.apple.android.music.mediaapi.cache.MediaApiCache r2 = r7.cache
            p9.c r2 = r2.b()
            boolean r6 = r9 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r6 == 0) goto L7e
            com.apple.android.music.mediaapi.models.Recommendation r9 = (com.apple.android.music.mediaapi.models.Recommendation) r9
            r0.label = r4
            java.lang.Object r7 = r7.queryRecommendationFromCache(r9, r0)
            if (r7 != r1) goto L7d
            goto Lc1
        L7d:
            return r7
        L7e:
            boolean r4 = r8.isCustomPath()
            if (r4 == 0) goto L9d
            java.lang.String r7 = r8.getPath()
            java.util.Map r8 = r8.getUrlQueryParams()
            int r8 = r8.hashCode()
            p9.a r7 = r2.h(r8, r7)
            java.util.List r7 = Bd.c.l(r7)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = C9.G.b(r7)
            return r7
        L9d:
            if (r9 == 0) goto La4
            java.lang.String r2 = r9.getId()
            goto La5
        La4:
            r2 = r5
        La5:
            if (r9 == 0) goto Lac
            java.lang.String r4 = r9.getType()
            goto Lad
        Lac:
            r4 = r5
        Lad:
            boolean r6 = C9.G.i(r2)
            if (r6 == 0) goto Lcd
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r4
            r0.label = r3
            java.lang.Object r9 = r7.queryEntityLibraryMetadata(r9, r0)
            if (r9 != r1) goto Lc2
        Lc1:
            return r1
        Lc2:
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto Lcc
            java.lang.String r9 = r9.catalogId()
            r2 = r9
            goto Lcd
        Lcc:
            r2 = r5
        Lcd:
            boolean r9 = C9.G.i(r2)
            if (r9 == 0) goto Ld6
            java.lang.String r7 = r7.TAG
            return r5
        Ld6:
            if (r4 != 0) goto Ldb
            java.lang.String r7 = r7.TAG
            return r5
        Ldb:
            java.lang.String r9 = r7.TAG
            com.apple.android.music.mediaapi.cache.MediaApiCache r7 = r7.cache     // Catch: java.lang.Exception -> L102
            p9.c r7 = r7.b()     // Catch: java.lang.Exception -> L102
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Exception -> L102
            java.util.Map r9 = r8.getUrlQueryParams()     // Catch: java.lang.Exception -> L102
            int r9 = r9.hashCode()     // Catch: java.lang.Exception -> L102
            p9.a r7 = r7.e(r9, r2, r4)     // Catch: java.lang.Exception -> L102
            java.util.Map r8 = r8.getUrlQueryParams()     // Catch: java.lang.Exception -> L102
            r8.hashCode()     // Catch: java.lang.Exception -> L102
            java.util.List r7 = Bd.c.l(r7)     // Catch: java.lang.Exception -> L102
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = C9.G.b(r7)     // Catch: java.lang.Exception -> L102
            return r7
        L102:
            r7 = move-exception
            r7.toString()
        L106:
            return r5
    }

    private final java.lang.Object queryFromCatalog(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38031
            if (r0 == 0) goto L14
            r0 = r12
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCatalog$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38031) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCatalog$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromCatalog$1
            r0.<init>(r10, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r7 = 0
            if (r1 == 0) goto L64
            if (r1 == r5) goto L60
            if (r1 == r4) goto L5c
            if (r1 == r3) goto L48
            if (r1 != r2) goto L40
            java.lang.Object r10 = r6.L$2
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r10 = r6.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r10 = r6.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r10 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r10
            p020ai.r.b(r12)
            goto L11f
        L40:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L48:
            java.lang.Object r10 = r6.L$2
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r6.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r11 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r11
            java.lang.Object r1 = r6.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r1
            p020ai.r.b(r12)
            r9 = r1
            r1 = r10
            r10 = r9
            goto Led
        L5c:
            p020ai.r.b(r12)
            return r12
        L60:
            p020ai.r.b(r12)
            return r12
        L64:
            p020ai.r.b(r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = r11.getMediaEntity()
            if (r12 != 0) goto L75
            boolean r12 = r11.isCustomPath()
            if (r12 != 0) goto L75
            goto L129
        L75:
            boolean r12 = r11.isCustomPath()
            if (r12 == 0) goto L92
            w9.a r10 = r10.getMediaApi()
            java.lang.String r12 = r11.getPath()
            java.util.Map r11 = r11.getUrlQueryParams()
            r6.label = r5
            java.lang.Object r10 = r10.G(r12, r11, r6)
            if (r10 != r0) goto L91
            goto L11e
        L91:
            return r10
        L92:
            com.apple.android.music.mediaapi.models.MediaEntity r12 = r11.getMediaEntity()
            if (r12 == 0) goto L9d
            java.lang.String r12 = r12.getType()
            goto L9e
        L9d:
            r12 = r7
        L9e:
            if (r12 == 0) goto L129
            int r12 = r12.length()
            if (r12 != 0) goto La8
            goto L129
        La8:
            com.apple.android.music.mediaapi.models.MediaEntity r12 = r11.getMediaEntity()
            if (r12 == 0) goto Lb3
            java.lang.String r1 = r12.getType()
            goto Lb4
        Lb3:
            r1 = r7
        Lb4:
            if (r1 == 0) goto L129
            int r5 = r1.length()
            if (r5 != 0) goto Lbe
            goto L129
        Lbe:
            java.lang.String r5 = r12.getId()
            com.apple.android.music.mediaapi.models.Type r8 = com.apple.android.music.mediaapi.models.Type.PERSONAL_RECOMMENDATIONS
            java.lang.String r8 = r8.getType()
            boolean r8 = r1.equals(r8)
            if (r8 == 0) goto Ld8
            r6.label = r4
            java.lang.Object r10 = r10.queryCatalogRecommendations(r11, r6)
            if (r10 != r0) goto Ld7
            goto L11e
        Ld7:
            return r10
        Ld8:
            boolean r4 = C9.G.i(r5)
            if (r4 == 0) goto Lf8
            r6.L$0 = r10
            r6.L$1 = r11
            r6.L$2 = r1
            r6.label = r3
            java.lang.Object r12 = r10.queryEntityLibraryMetadata(r12, r6)
            if (r12 != r0) goto Led
            goto L11e
        Led:
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            if (r12 == 0) goto Lf7
            java.lang.String r12 = r12.catalogId()
            r5 = r12
            goto Lf8
        Lf7:
            r5 = r7
        Lf8:
            r3 = r5
            boolean r12 = C9.G.i(r3)
            if (r12 != 0) goto L127
            r12 = r2
            r2 = r1
            w9.a r1 = r10.getMediaApi()
            kotlin.jvm.internal.l.d(r3)
            java.lang.String r4 = r11.getPath()
            java.util.Map r5 = r11.getUrlQueryParams()
            r6.L$0 = r10
            r6.L$1 = r2
            r6.L$2 = r3
            r6.label = r12
            java.lang.Object r12 = r1.f(r2, r3, r4, r5, r6)
            if (r12 != r0) goto L11f
        L11e:
            return r0
        L11f:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
            java.lang.String r10 = r10.TAG
            java.util.Objects.toString(r12)
            return r12
        L127:
            java.lang.String r10 = r10.TAG
        L129:
            return r7
    }

    private final java.lang.Object queryFromMediaLibrary(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r21, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r22) {
            r20 = this;
            r0 = r22
            r1 = 1
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38041
            if (r2 == 0) goto L18
            r2 = r0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromMediaLibrary$1 r2 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38041) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.label = r3
            r3 = r20
            goto L1f
        L18:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromMediaLibrary$1 r2 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryFromMediaLibrary$1
            r3 = r20
            r2.<init>(r3, r0)
        L1f:
            java.lang.Object r0 = r2.result
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r2.label
            java.lang.String r6 = " "
            java.lang.String r7 = "queryFromMediaLibrary exception MediaAPIRepository + "
            java.lang.String r8 = "toSuspendable(...)"
            r9 = 5
            r10 = 3
            r11 = 2
            r12 = 4
            r14 = 0
            if (r5 == 0) goto Ld6
            if (r5 == r1) goto Ld2
            if (r5 == r11) goto Lb0
            if (r5 == r10) goto L8c
            if (r5 == r12) goto L6a
            if (r5 != r9) goto L62
            int r3 = r2.I$0
            java.lang.Object r5 = r2.L$5
            M6.d r5 = (M6.d) r5
            java.lang.Object r15 = r2.L$4
            java.util.List r15 = (java.util.List) r15
            java.lang.Object r13 = r2.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            java.lang.Object r9 = r2.L$2
            com.apple.android.medialibrary.library.MediaLibrary r9 = (com.apple.android.medialibrary.library.MediaLibrary) r9
            java.lang.Object r10 = r2.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r10 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r10
            java.lang.Object r12 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r12 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r12
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L5c
            r1 = 5
            goto L246
        L5c:
            r0 = move-exception
        L5d:
            r18 = r14
            r14 = 3
            goto L32d
        L62:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L6a:
            int r3 = r2.I$0
            java.lang.Object r5 = r2.L$5
            M6.d r5 = (M6.d) r5
            java.lang.Object r9 = r2.L$4
            r15 = r9
            java.util.List r15 = (java.util.List) r15
            java.lang.Object r9 = r2.L$3
            r13 = r9
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            java.lang.Object r9 = r2.L$2
            com.apple.android.medialibrary.library.MediaLibrary r9 = (com.apple.android.medialibrary.library.MediaLibrary) r9
            java.lang.Object r10 = r2.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r10 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r10
            java.lang.Object r12 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r12 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r12
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L5c
            r11 = 4
            goto L2c0
        L8c:
            int r3 = r2.I$0
            java.lang.Object r5 = r2.L$5
            M6.d r5 = (M6.d) r5
            java.lang.Object r9 = r2.L$4
            r15 = r9
            java.util.List r15 = (java.util.List) r15
            java.lang.Object r9 = r2.L$3
            r13 = r9
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            java.lang.Object r9 = r2.L$2
            com.apple.android.medialibrary.library.MediaLibrary r9 = (com.apple.android.medialibrary.library.MediaLibrary) r9
            java.lang.Object r10 = r2.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r10 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r10
            java.lang.Object r12 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r12 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r12
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L5c
            r18 = r14
            r14 = 3
            goto L30b
        Lb0:
            int r3 = r2.I$0
            java.lang.Object r5 = r2.L$5
            M6.d r5 = (M6.d) r5
            java.lang.Object r9 = r2.L$4
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r10 = r2.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            java.lang.Object r12 = r2.L$2
            com.apple.android.medialibrary.library.MediaLibrary r12 = (com.apple.android.medialibrary.library.MediaLibrary) r12
            java.lang.Object r13 = r2.L$1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r13 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r13
            java.lang.Object r15 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r15 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r15
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> Lcf
            goto L161
        Lcf:
            r0 = move-exception
            goto L18e
        Ld2:
            p020ai.r.b(r0)
            goto L10b
        Ld6:
            p020ai.r.b(r0)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto Le8
            r5 = r0
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            boolean r5 = r5.r()
            if (r5 != 0) goto Lec
        Le8:
            r18 = r14
            goto L37a
        Lec:
            java.lang.Boolean r5 = r21.getOfflineMode()
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r5 = kotlin.jvm.internal.l.c(r5, r9)
            if (r5 == 0) goto L10e
            r2.label = r1
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            C9.j r1 = new C9.j
            r1.<init>(r11, r14)
            java.lang.Object r0 = Nj.C1699g.f(r0, r1, r2)
            if (r0 != r4) goto L10b
            goto L301
        L10b:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            return r0
        L10e:
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r21.getMediaEntity()
            java.util.ArrayList r5 = C9.G.u(r5)
            if (r5 == 0) goto Le8
            r10 = r0
            r15 = r5
            r13 = r14
            r9 = 0
            r5 = r2
            r2 = r21
        L11f:
            int r0 = r15.size()     // Catch: java.util.concurrent.CancellationException -> L1be
            if (r9 >= r0) goto L362
            java.lang.Object r0 = r15.get(r9)     // Catch: java.util.concurrent.CancellationException -> L1be
            r12 = r0
            M6.d r12 = (M6.d) r12     // Catch: java.util.concurrent.CancellationException -> L1be
            boolean r0 = r2.getQueryOnlyEntityMetadata()     // Catch: java.util.concurrent.CancellationException -> L1be
            if (r0 == 0) goto L1c3
            java.lang.String r0 = r3.TAG     // Catch: java.util.concurrent.CancellationException -> L1be
            java.util.Objects.toString(r12)     // Catch: java.util.concurrent.CancellationException -> L1be
            zh.m r0 = r10.P(r12)     // Catch: java.lang.Exception -> L18c
            r5.L$0 = r3     // Catch: java.lang.Exception -> L18c
            r5.L$1 = r2     // Catch: java.lang.Exception -> L18c
            r5.L$2 = r10     // Catch: java.lang.Exception -> L18c
            r5.L$3 = r13     // Catch: java.lang.Exception -> L18c
            r5.L$4 = r15     // Catch: java.lang.Exception -> L18c
            r5.L$5 = r12     // Catch: java.lang.Exception -> L18c
            r5.I$0 = r9     // Catch: java.lang.Exception -> L18c
            r5.label = r11     // Catch: java.lang.Exception -> L18c
            java.lang.Object r0 = p515z9.j.b(r0, r5)     // Catch: java.lang.Exception -> L18c
            if (r0 != r4) goto L153
            goto L301
        L153:
            r19 = r13
            r13 = r2
            r2 = r5
            r5 = r12
            r12 = r10
            r10 = r19
            r19 = r15
            r15 = r3
            r3 = r9
            r9 = r19
        L161:
            kotlin.jvm.internal.l.f(r0, r8)     // Catch: java.lang.Exception -> Lcf
            com.apple.android.medialibrary.results.l r0 = (com.apple.android.medialibrary.results.l) r0     // Catch: java.lang.Exception -> Lcf
            boolean r11 = r13.getQueryResults()     // Catch: java.lang.Exception -> Lcf
            r1 = 4
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = C9.G.p(r0, r11, r14, r1)     // Catch: java.lang.Exception -> Lcf
            r10 = r13
            r13 = r0
            r0 = r2
            r2 = r10
            r10 = r9
            r9 = r3
            r3 = r15
            r15 = r10
            r10 = r12
            r18 = r14
            r14 = 3
            goto L34d
        L17d:
            r19 = r13
            r13 = r2
            r2 = r5
            r5 = r12
            r12 = r10
            r10 = r19
            r19 = r15
            r15 = r3
            r3 = r9
            r9 = r19
            goto L18e
        L18c:
            r0 = move-exception
            goto L17d
        L18e:
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException     // Catch: java.util.concurrent.CancellationException -> L1b6
            if (r1 != 0) goto L1bd
            s9.a r1 = r15.errorReporter     // Catch: java.util.concurrent.CancellationException -> L1b6
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.util.concurrent.CancellationException -> L1b6
            r11.<init>()     // Catch: java.util.concurrent.CancellationException -> L1b6
            r11.append(r7)     // Catch: java.util.concurrent.CancellationException -> L1b6
            r11.append(r0)     // Catch: java.util.concurrent.CancellationException -> L1b6
            r11.append(r6)     // Catch: java.util.concurrent.CancellationException -> L1b6
            java.lang.String r0 = r11.toString()     // Catch: java.util.concurrent.CancellationException -> L1b6
            r1.a(r0)     // Catch: java.util.concurrent.CancellationException -> L1b6
            r0 = r9
            r9 = r3
            r3 = r15
            r15 = r0
            r0 = r2
            r2 = r13
            r18 = r14
            r14 = 3
            r13 = r10
            r10 = r12
            goto L34d
        L1b6:
            r0 = move-exception
            r15 = r9
            r17 = 1
            r9 = r3
            goto L363
        L1bd:
            throw r0     // Catch: java.util.concurrent.CancellationException -> L1b6
        L1be:
            r0 = move-exception
        L1bf:
            r17 = 1
            goto L363
        L1c3:
            if (r12 == 0) goto L1ca
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = r12.c()     // Catch: java.lang.Exception -> L328
            goto L1cb
        L1ca:
            r0 = r14
        L1cb:
            if (r0 != 0) goto L1d0
            r0 = -1
        L1ce:
            r11 = 1
            goto L1d9
        L1d0:
            int[] r11 = C9.G.a.f1988a     // Catch: java.lang.Exception -> L328
            int r0 = r0.ordinal()     // Catch: java.lang.Exception -> L328
            r0 = r11[r0]     // Catch: java.lang.Exception -> L328
            goto L1ce
        L1d9:
            if (r0 == r11) goto L2c6
            r11 = 2
            if (r0 == r11) goto L2c6
            if (r12 == 0) goto L1e5
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = r12.c()     // Catch: java.lang.Exception -> L2c3
            goto L1e6
        L1e5:
            r0 = r14
        L1e6:
            if (r0 != 0) goto L1eb
            r0 = -1
        L1e9:
            r1 = 3
            goto L1f4
        L1eb:
            int[] r16 = C9.G.a.f1988a     // Catch: java.lang.Exception -> L2c3
            int r0 = r0.ordinal()     // Catch: java.lang.Exception -> L2c3
            r0 = r16[r0]     // Catch: java.lang.Exception -> L2c3
            goto L1e9
        L1f4:
            if (r0 == r1) goto L27f
            r1 = 4
            if (r0 == r1) goto L27f
            r1 = 5
            if (r0 == r1) goto L27f
            r1 = 6
            if (r0 == r1) goto L27f
            if (r12 == 0) goto L206
            com.apple.android.medialibrary.library.MediaLibrary$e r0 = r12.c()     // Catch: java.lang.Exception -> L26d
            goto L207
        L206:
            r0 = r14
        L207:
            if (r0 != 0) goto L20b
            r1 = -1
            goto L213
        L20b:
            int[] r1 = C9.G.a.f1988a     // Catch: java.lang.Exception -> L26d
            int r0 = r0.ordinal()     // Catch: java.lang.Exception -> L26d
            r1 = r1[r0]     // Catch: java.lang.Exception -> L26d
        L213:
            r0 = 7
            if (r1 != r0) goto L218
            r0 = 1
            goto L219
        L218:
            r0 = 0
        L219:
            if (r0 == 0) goto L26f
            java.lang.String r0 = r3.TAG     // Catch: java.lang.Exception -> L26d
            java.util.Objects.toString(r12)     // Catch: java.lang.Exception -> L26d
            zh.m r0 = r10.P(r12)     // Catch: java.lang.Exception -> L26d
            r5.L$0 = r3     // Catch: java.lang.Exception -> L26d
            r5.L$1 = r2     // Catch: java.lang.Exception -> L26d
            r5.L$2 = r10     // Catch: java.lang.Exception -> L26d
            r5.L$3 = r13     // Catch: java.lang.Exception -> L26d
            r5.L$4 = r15     // Catch: java.lang.Exception -> L26d
            r5.L$5 = r12     // Catch: java.lang.Exception -> L26d
            r5.I$0 = r9     // Catch: java.lang.Exception -> L26d
            r1 = 5
            r5.label = r1     // Catch: java.lang.Exception -> L26d
            java.lang.Object r0 = p515z9.j.b(r0, r5)     // Catch: java.lang.Exception -> L26d
            if (r0 != r4) goto L23d
            goto L301
        L23d:
            r19 = r10
            r10 = r2
            r2 = r5
            r5 = r12
            r12 = r3
            r3 = r9
            r9 = r19
        L246:
            kotlin.jvm.internal.l.f(r0, r8)     // Catch: java.lang.Exception -> L5c
            com.apple.android.medialibrary.results.l r0 = (com.apple.android.medialibrary.results.l) r0     // Catch: java.lang.Exception -> L5c
            boolean r1 = r10.getQueryResults()     // Catch: java.lang.Exception -> L5c
            r11 = 4
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = C9.G.p(r0, r1, r14, r11)     // Catch: java.lang.Exception -> L5c
        L254:
            r18 = r5
            r5 = r2
            r2 = r10
            r10 = r9
            r9 = r3
            r3 = r12
            r12 = r18
            r18 = r14
        L25f:
            r14 = 3
            goto L316
        L262:
            r18 = r10
            r10 = r2
            r2 = r5
            r5 = r12
            r12 = r3
            r3 = r9
            r9 = r18
            goto L5d
        L26d:
            r0 = move-exception
            goto L262
        L26f:
            java.lang.String r0 = r3.TAG     // Catch: java.lang.Exception -> L26d
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.getMediaEntity()     // Catch: java.lang.Exception -> L26d
            java.util.Objects.toString(r12)     // Catch: java.lang.Exception -> L26d
            java.util.Objects.toString(r0)     // Catch: java.lang.Exception -> L26d
            r0 = r14
            r18 = r0
            goto L25f
        L27f:
            java.lang.String r0 = r3.TAG     // Catch: java.lang.Exception -> L2c3
            java.util.Objects.toString(r12)     // Catch: java.lang.Exception -> L2c3
            N6.g r0 = r2.getMediaLibraryQueryParams()     // Catch: java.lang.Exception -> L2c3
            if (r0 != 0) goto L29b
            N6.a$b r0 = new N6.a$b     // Catch: java.lang.Exception -> L26d
            r0.<init>()     // Catch: java.lang.Exception -> L26d
            N6.a$a r1 = N6.a.EnumC0127a.COMPILATION     // Catch: java.lang.Exception -> L26d
            r0.b(r1)     // Catch: java.lang.Exception -> L26d
            r1 = 0
            r0.f13181f = r1     // Catch: java.lang.Exception -> L26d
            N6.g r0 = r0.a()     // Catch: java.lang.Exception -> L26d
        L29b:
            boolean r1 = r2.getQueryResults()     // Catch: java.lang.Exception -> L2c3
            r5.L$0 = r3     // Catch: java.lang.Exception -> L2c3
            r5.L$1 = r2     // Catch: java.lang.Exception -> L2c3
            r5.L$2 = r10     // Catch: java.lang.Exception -> L2c3
            r5.L$3 = r13     // Catch: java.lang.Exception -> L2c3
            r5.L$4 = r15     // Catch: java.lang.Exception -> L2c3
            r5.L$5 = r12     // Catch: java.lang.Exception -> L2c3
            r5.I$0 = r9     // Catch: java.lang.Exception -> L2c3
            r11 = 4
            r5.label = r11     // Catch: java.lang.Exception -> L26d
            java.lang.Object r0 = C9.C1012e.f(r12, r0, r1, r5)     // Catch: java.lang.Exception -> L26d
            if (r0 != r4) goto L2b7
            goto L301
        L2b7:
            r19 = r10
            r10 = r2
            r2 = r5
            r5 = r12
            r12 = r3
            r3 = r9
            r9 = r19
        L2c0:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0     // Catch: java.lang.Exception -> L5c
            goto L254
        L2c3:
            r0 = move-exception
            r11 = 4
            goto L262
        L2c6:
            r11 = 4
            java.lang.String r0 = r3.TAG     // Catch: java.lang.Exception -> L328
            java.util.Objects.toString(r12)     // Catch: java.lang.Exception -> L328
            N6.g r0 = r2.getMediaLibraryQueryParams()     // Catch: java.lang.Exception -> L328
            if (r0 != 0) goto L2e0
            N6.f$a r0 = new N6.f$a     // Catch: java.lang.Exception -> L26d
            r0.<init>()     // Catch: java.lang.Exception -> L26d
            r1 = 0
            r0.f13181f = r1     // Catch: java.lang.Exception -> L26d
            N6.f r1 = new N6.f     // Catch: java.lang.Exception -> L26d
            r1.<init>(r0)     // Catch: java.lang.Exception -> L26d
            r0 = r1
        L2e0:
            com.apple.android.music.mediaapi.repository.MediaApiPage r1 = r3.createLibraryMediaApiPageIfNeeded(r2)     // Catch: java.lang.Exception -> L328
            boolean r11 = r2.getQueryResults()     // Catch: java.lang.Exception -> L328
            r5.L$0 = r3     // Catch: java.lang.Exception -> L328
            r5.L$1 = r2     // Catch: java.lang.Exception -> L328
            r5.L$2 = r10     // Catch: java.lang.Exception -> L328
            r5.L$3 = r13     // Catch: java.lang.Exception -> L328
            r5.L$4 = r15     // Catch: java.lang.Exception -> L328
            r5.L$5 = r12     // Catch: java.lang.Exception -> L328
            r5.I$0 = r9     // Catch: java.lang.Exception -> L328
            r18 = r14
            r14 = 3
            r5.label = r14     // Catch: java.lang.Exception -> L326
            java.lang.Object r0 = C9.C1012e.g(r12, r0, r11, r1, r5)     // Catch: java.lang.Exception -> L326
            if (r0 != r4) goto L302
        L301:
            return r4
        L302:
            r19 = r10
            r10 = r2
            r2 = r5
            r5 = r12
            r12 = r3
            r3 = r9
            r9 = r19
        L30b:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0     // Catch: java.lang.Exception -> L31a
            r19 = r5
            r5 = r2
            r2 = r10
            r10 = r9
            r9 = r3
            r3 = r12
            r12 = r19
        L316:
            r13 = r0
            r0 = r5
            r5 = r12
            goto L34d
        L31a:
            r0 = move-exception
            goto L32d
        L31c:
            r19 = r10
            r10 = r2
            r2 = r5
            r5 = r12
            r12 = r3
            r3 = r9
            r9 = r19
            goto L32d
        L326:
            r0 = move-exception
            goto L31c
        L328:
            r0 = move-exception
            r18 = r14
            r14 = 3
            goto L31c
        L32d:
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException     // Catch: java.util.concurrent.CancellationException -> L35d
            if (r1 != 0) goto L361
            s9.a r1 = r12.errorReporter     // Catch: java.util.concurrent.CancellationException -> L35d
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.util.concurrent.CancellationException -> L35d
            r11.<init>()     // Catch: java.util.concurrent.CancellationException -> L35d
            r11.append(r7)     // Catch: java.util.concurrent.CancellationException -> L35d
            r11.append(r0)     // Catch: java.util.concurrent.CancellationException -> L35d
            r11.append(r6)     // Catch: java.util.concurrent.CancellationException -> L35d
            java.lang.String r0 = r11.toString()     // Catch: java.util.concurrent.CancellationException -> L35d
            r1.a(r0)     // Catch: java.util.concurrent.CancellationException -> L35d
            r0 = r2
            r2 = r10
            r10 = r9
            r9 = r3
            r3 = r12
        L34d:
            if (r5 == 0) goto L352
            r5.d()     // Catch: java.util.concurrent.CancellationException -> L1be
        L352:
            r17 = 1
            int r9 = r9 + 1
            r5 = r0
            r14 = r18
            r1 = 1
            r11 = 2
            goto L11f
        L35d:
            r0 = move-exception
            r9 = r3
            goto L1bf
        L361:
            throw r0     // Catch: java.util.concurrent.CancellationException -> L35d
        L362:
            return r13
        L363:
            int r9 = r9 + 1
            int r1 = r15.size()
        L369:
            if (r9 >= r1) goto L379
            java.lang.Object r2 = r15.get(r9)
            M6.d r2 = (M6.d) r2
            if (r2 == 0) goto L376
            r2.d()
        L376:
            int r9 = r9 + 1
            goto L369
        L379:
            throw r0
        L37a:
            return r18
    }

    private final java.lang.Object queryLibraryEntityMetadata(M6.d r6, boolean r7, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r8) {
            r5 = this;
            boolean r0 = r8 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38051
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryLibraryEntityMetadata$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38051) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryLibraryEntityMetadata$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryLibraryEntityMetadata$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            boolean r7 = r0.Z$0
            p020ai.r.b(r8)
            goto L5c
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r8)
            java.util.Objects.toString(r6)
            com.apple.android.medialibrary.library.MediaLibrary r8 = com.apple.android.medialibrary.library.a.d0()
            if (r8 == 0) goto L67
            com.apple.android.medialibrary.library.a r8 = (com.apple.android.medialibrary.library.a) r8
            boolean r2 = r8.r()
            if (r2 != 0) goto L47
            goto L67
        L47:
            zh.m r6 = r8.C(r6, r3)
            Ck.v r8 = new Ck.v
            r2 = 4
            r8.<init>(r5, r2)
            r0.Z$0 = r7
            r0.label = r4
            java.lang.Object r8 = p515z9.j.c(r6, r8, r0)
            if (r8 != r1) goto L5c
            return r1
        L5c:
            com.apple.android.medialibrary.results.l r8 = (com.apple.android.medialibrary.results.l) r8
            if (r8 != 0) goto L61
            goto L67
        L61:
            r5 = 4
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.p(r8, r7, r3, r5)
            return r5
        L67:
            return r3
    }

    private static final com.apple.android.medialibrary.results.l queryLibraryEntityMetadata$lambda$3(com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r1, java.lang.Throwable r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r1 = r1.TAG
            r1 = 0
            return r1
    }

    private final java.lang.Object queryRecommendationFromCache(com.apple.android.music.mediaapi.models.Recommendation r4, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r5) {
            r3 = this;
            Nj.i0 r0 = r3.recommendationsCacheDispatcher
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2 r1 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2
            r2 = 0
            r1.<init>(r3, r4, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r5)
            return r3
    }

    private final java.lang.Object refreshRecommendation(com.apple.android.music.mediaapi.models.Recommendation r4, java.util.Map<java.lang.String, java.lang.String> r5, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r6) {
            r3 = this;
            Nj.i0 r0 = r3.recommendationsCacheDispatcher
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2 r1 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2
            r2 = 0
            r1.<init>(r5, r3, r4, r2)
            java.lang.Object r3 = Nj.C1699g.f(r0, r1, r6)
            return r3
    }

    private final java.lang.Object trimCacheIfNeeded(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r4 = this;
            com.apple.android.music.mediaapi.cache.MediaApiCache r5 = r4.cache
            p9.c r5 = r5.b()
            java.lang.Long r0 = r5.b()
            if (r0 == 0) goto L11
            long r0 = r0.longValue()
            goto L13
        L11:
            r0 = 0
        L13:
            int r4 = r4.maxCacheSizeInBytes
            long r2 = (long) r4
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L8a
            java.util.List r4 = r5.g()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L29:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L66
            java.lang.Object r1 = r4.next()
            p9.a r1 = (p319p9.a) r1
            java.lang.String r2 = r1.a()
            boolean r2 = r0.containsKey(r2)
            if (r2 != 0) goto L4b
            java.lang.String r2 = r1.a()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r0.put(r2, r3)
        L4b:
            java.lang.String r2 = r1.a()
            java.lang.Object r2 = r0.get(r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L29
            java.lang.String r1 = r1.f68159a
            if (r1 == 0) goto L5f
            r2.add(r1)
            goto L29
        L5f:
            java.lang.String r4 = "id"
            kotlin.jvm.internal.l.m(r4)
            r4 = 0
            throw r4
        L66:
            java.util.Set r4 = r0.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L6e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r0 = r0.getKey()
            java.lang.String r0 = (java.lang.String) r0
            r5.c(r0, r1)
            goto L6e
        L8a:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession createMediaApiPlaylistEditSession(com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType r9, Nj.G r10, long r11, com.apple.android.medialibrary.results.l r13, long r14) {
            r8 = this;
            java.lang.String r8 = "playlistEditSessionType"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r8 = "scope"
            kotlin.jvm.internal.l.g(r10, r8)
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession r0 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r5, r6)
            return r0
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession createMediaApiPlaylistSearchSession(Nj.G r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2, java.lang.Boolean r3) {
            r0 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "mediaApiResponseForSearch"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl r0 = new com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public com.apple.android.music.mediaapi.repository.MediaApiSearchSession createMediaApiSearchSession(com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType r1, Nj.G r2, N6.g r3) {
            r0 = this;
            java.lang.String r3 = "searchSessionType"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "scope"
            kotlin.jvm.internal.l.g(r2, r3)
            com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl r3 = new com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl
            w9.a r0 = r0.mediaApi
            r3.<init>(r1, r0, r2)
            return r3
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> getEntities(java.lang.String r8, java.util.List<java.lang.String> r9, java.util.Map<java.lang.String, java.lang.String> r10) {
            r7 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "ids"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "queryParams"
            kotlin.jvm.internal.l.g(r10, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1 r1 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntities$1
            r6 = 0
            r3 = r7
            r4 = r8
            r2 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.lifecycle.CoroutineLiveData r7 = androidx.lifecycle.CoroutineLiveDataKt.a(r0, r1)
            return r7
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public java.lang.Object getEntitiesWithIds(java.lang.String r10, java.util.List<java.lang.String> r11, java.util.Map<java.lang.String, java.lang.String> r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
            r9 = this;
            boolean r0 = r13 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37911
            if (r0 == 0) goto L13
            r0 = r13
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntitiesWithIds$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37911) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntitiesWithIds$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntitiesWithIds$1
            r0.<init>(r9, r13)
        L18:
            java.lang.Object r13 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L7a
            if (r2 == r6) goto L69
            if (r2 == r5) goto L57
            if (r2 == r4) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r9 = r0.L$2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9
            java.lang.Object r10 = r0.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r10 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r10 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r10
            p020ai.r.b(r13)
            goto L101
        L3d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L45:
            long r9 = r0.J$0
            java.lang.Object r11 = r0.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r12 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r12
            p020ai.r.b(r13)
            r7 = r9
            r10 = r11
            r9 = r12
            goto Le5
        L57:
            long r9 = r0.J$0
            java.lang.Object r11 = r0.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r12 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r12
            p020ai.r.b(r13)
            r7 = r9
            r10 = r11
            r9 = r12
            goto Ld3
        L69:
            long r9 = r0.J$0
            java.lang.Object r11 = r0.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r12 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r12
            p020ai.r.b(r13)
            r7 = r9
            r10 = r11
            r9 = r12
            goto La0
        L7a:
            p020ai.r.b(r13)
            long r7 = java.lang.System.currentTimeMillis()
            w9.a r13 = r9.getMediaApi()
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.EDITORIAL_ITEMS
            java.lang.String r2 = r2.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r10, r2)
            if (r2 == 0) goto La6
            r0.L$0 = r9
            r0.L$1 = r10
            r0.J$0 = r7
            r0.label = r6
            java.lang.Object r13 = r13.e(r11, r12, r0)
            if (r13 != r1) goto La0
            goto L100
        La0:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
        La2:
            r11 = r10
            r10 = r9
            r9 = r13
            goto Le8
        La6:
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.SOCIAL_PROFILES
            java.lang.String r2 = r2.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r10, r2)
            if (r2 == 0) goto Ld6
            lb.b r12 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r12 = r12.d()
            java.lang.String r12 = r12.storeFrontLanguageOrDefault()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Set r11 = p042bi.v.R0(r11)
            r0.L$0 = r9
            r0.L$1 = r10
            r0.J$0 = r7
            r0.label = r5
            java.lang.Object r13 = r13.i(r11, r12, r0)
            if (r13 != r1) goto Ld3
            goto L100
        Ld3:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            goto La2
        Ld6:
            r0.L$0 = r9
            r0.L$1 = r10
            r0.J$0 = r7
            r0.label = r4
            java.lang.Object r13 = r13.H(r10, r11, r12, r0)
            if (r13 != r1) goto Le5
            goto L100
        Le5:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
            goto La2
        Le8:
            if (r9 == 0) goto L101
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r9.getData()
            if (r12 == 0) goto L101
            r0.L$0 = r10
            r0.L$1 = r11
            r0.L$2 = r9
            r0.J$0 = r7
            r0.label = r3
            java.lang.Object r11 = C9.E.i(r12, r0)
            if (r11 != r1) goto L101
        L100:
            return r1
        L101:
            java.lang.String r10 = r10.TAG
            java.lang.System.currentTimeMillis()
            return r9
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> getEntity(java.lang.String r8, java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10) {
            r7 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "queryParams"
            kotlin.jvm.internal.l.g(r10, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1 r1 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getEntity$1
            r6 = 0
            r2 = r7
            r4 = r8
            r3 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.lifecycle.CoroutineLiveData r7 = androidx.lifecycle.CoroutineLiveDataKt.a(r0, r1)
            return r7
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public java.lang.Object getGroupResponse(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r5, java.util.Map<java.lang.String, java.lang.String> r6, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37931
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getGroupResponse$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C37931) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getGroupResponse$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$getGroupResponse$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            switch(r1) {
                case 0: goto L49;
                case 1: goto L44;
                case 2: goto L3f;
                case 3: goto L3a;
                case 4: goto L35;
                case 5: goto L31;
                case 6: goto L29;
                default: goto L21;
            }
        L21:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L29:
            java.lang.Object r5 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            p020ai.r.b(r4)
            return r5
        L31:
            p020ai.r.b(r4)
            goto L96
        L35:
            p020ai.r.b(r4)
            goto Lae
        L3a:
            p020ai.r.b(r4)
            goto Lc0
        L3f:
            p020ai.r.b(r4)
            goto Ld2
        L44:
            p020ai.r.b(r4)
            goto Le4
        L49:
            p020ai.r.b(r4)
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r4 = r5.getGroupType()
            r5.getGroupingId()
            java.util.Objects.toString(r4)
            w9.a r4 = E.a.i()
            java.lang.String r1 = r5.getGroupingId()
            if (r1 == 0) goto Lf3
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r1 = r5.getGroupType()
            if (r1 != 0) goto L68
            goto Lf3
        L68:
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r1 = r5.getGroupType()
            if (r1 != 0) goto L70
            r1 = -1
            goto L78
        L70:
            int[] r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L78:
            r2 = 1
            if (r1 == r2) goto Ld5
            r2 = 2
            if (r1 == r2) goto Lc3
            r2 = 3
            if (r1 == r2) goto Lb1
            r2 = 4
            if (r1 == r2) goto L9f
            r2 = 5
            if (r1 != r2) goto L99
            java.lang.String r5 = r5.getGroupingId()
            r0.label = r2
            w9.Q r4 = (p455w9.Q) r4
            java.lang.Object r4 = r4.T(r0, r5, r6)
            if (r4 != r7) goto L96
            goto Lf1
        L96:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            goto Le6
        L99:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L9f:
            java.lang.String r5 = r5.getGroupingId()
            r0.label = r2
            w9.Q r4 = (p455w9.Q) r4
            java.lang.Object r4 = r4.o0(r0, r5, r6)
            if (r4 != r7) goto Lae
            goto Lf1
        Lae:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            goto Le6
        Lb1:
            java.lang.String r5 = r5.getGroupingId()
            r0.label = r2
            w9.Q r4 = (p455w9.Q) r4
            java.lang.Object r4 = r4.d0(r0, r5, r6)
            if (r4 != r7) goto Lc0
            goto Lf1
        Lc0:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            goto Le6
        Lc3:
            java.lang.String r5 = r5.getGroupingId()
            r0.label = r2
            w9.Q r4 = (p455w9.Q) r4
            java.lang.Object r4 = r4.x0(r0, r5, r6)
            if (r4 != r7) goto Ld2
            goto Lf1
        Ld2:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            goto Le6
        Ld5:
            java.lang.String r5 = r5.getGroupingId()
            r0.label = r2
            w9.Q r4 = (p455w9.Q) r4
            java.lang.Object r4 = r4.w(r0, r5, r6)
            if (r4 != r7) goto Le4
            goto Lf1
        Le4:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
        Le6:
            r0.L$0 = r4
            r5 = 6
            r0.label = r5
            java.lang.Object r5 = C9.E.e(r4, r0)
            if (r5 != r7) goto Lf2
        Lf1:
            return r7
        Lf2:
            return r4
        Lf3:
            r4 = 0
            return r4
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> queryEntity(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r4) {
            r3 = this;
            java.lang.String r0 = "queryCmd"
            kotlin.jvm.internal.l.g(r4, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1 r1 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1
            r2 = 0
            r1.<init>(r3, r4, r2)
            androidx.lifecycle.CoroutineLiveData r3 = androidx.lifecycle.CoroutineLiveDataKt.a(r0, r1)
            return r3
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public Qj.InterfaceC1832g<com.apple.android.music.mediaapi.repository.MediaApiResponse> queryEntityWithFlow(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r3) {
            r2 = this;
            java.lang.String r0 = "queryCmd"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$1
            r1 = 0
            r0.<init>(r3, r2, r1)
            Qj.m0 r3 = new Qj.m0
            r3.<init>(r0)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$2 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntityWithFlow$2
            r0.<init>(r2, r1)
            Qj.z r2 = new Qj.z
            r2.<init>(r3, r0)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            Qj.g r2 = com.apple.android.music.library3.Q0.z(r2, r3)
            return r2
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiRepository
    public java.lang.Object reset(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38081
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$reset$1 r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.C38081) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$reset$1 r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$reset$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r6)
            goto L58
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            java.lang.Object r5 = r0.L$0
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r5 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r5
            p020ai.r.b(r6)
            goto L48
        L3a:
            p020ai.r.b(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.clearRecommendationsCache(r0)
            if (r6 != r1) goto L48
            goto L57
        L48:
            w9.a r5 = r5.getMediaApi()
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r5 = r5.j0(r0)
            if (r5 != r1) goto L58
        L57:
            return r1
        L58:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
