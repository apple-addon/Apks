.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010%\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\"\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u000cH\u0096@\u00a2\u0006\u0004\u0008\r\u0010\u000eJ)\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J)\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ9\u0010\'\u001a\u00020&2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\u0008\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008,\u0010-J.\u00101\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0096@\u00a2\u0006\u0004\u00081\u00102J<\u00107\u001a\u0004\u0018\u00010\u00182\u0006\u00103\u001a\u00020/2\u000c\u00105\u001a\u0008\u0012\u0004\u0012\u00020/042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0096@\u00a2\u0006\u0004\u00087\u00108J\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0018092\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008:\u0010;J;\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u00103\u001a\u00020/2\u0006\u0010<\u001a\u00020/2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0016\u00a2\u0006\u0004\u0008=\u0010>JA\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180+2\u0006\u00103\u001a\u00020/2\u000c\u00105\u001a\u0008\u0012\u0004\u0012\u00020/042\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0.H\u0016\u00a2\u0006\u0004\u0008?\u0010@J>\u0010E\u001a\u00020\u000c2\u0006\u0010*\u001a\u00020)2$\u0010D\u001a \u0008\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0B\u0012\u0006\u0012\u0004\u0018\u00010C0AH\u0082@\u00a2\u0006\u0004\u0008E\u0010FJ\u001a\u0010G\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@\u00a2\u0006\u0004\u0008G\u0010HJ\u001a\u0010I\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@\u00a2\u0006\u0004\u0008I\u0010HJ\u001a\u0010J\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@\u00a2\u0006\u0004\u0008J\u0010HJ\u001a\u0010K\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@\u00a2\u0006\u0004\u0008K\u0010HJ\u0019\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008M\u0010NJ$\u0010R\u001a\u0004\u0018\u00010\u00182\u0008\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010Q\u001a\u00020\u001aH\u0082@\u00a2\u0006\u0004\u0008R\u0010SJ\u001a\u0010T\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@\u00a2\u0006\u0004\u0008T\u0010HJ\u001a\u0010W\u001a\u0004\u0018\u00010\u00182\u0006\u0010V\u001a\u00020UH\u0082@\u00a2\u0006\u0004\u0008W\u0010XJ\u001a\u0010Y\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@\u00a2\u0006\u0004\u0008Y\u0010HJ\u001a\u0010Z\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@\u00a2\u0006\u0004\u0008Z\u0010HJ.\u0010]\u001a\u0004\u0018\u00010\u00182\u0006\u0010V\u001a\u00020U2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0[H\u0082@\u00a2\u0006\u0004\u0008]\u0010^J\u001c\u0010`\u001a\u0004\u0018\u00010\u00182\u0008\u0010_\u001a\u0004\u0018\u00010\u0018H\u0082@\u00a2\u0006\u0004\u0008`\u0010aJ\u001a\u0010c\u001a\u0004\u0018\u00010\u00182\u0006\u0010b\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0004\u0008c\u0010aJ\u001c\u0010e\u001a\u0004\u0018\u00010\u00182\u0008\u0010d\u001a\u0004\u0018\u00010\u0018H\u0082@\u00a2\u0006\u0004\u0008e\u0010aJ\u0019\u0010h\u001a\u00020\u000c2\u0008\u0010g\u001a\u0004\u0018\u00010fH\u0002\u00a2\u0006\u0004\u0008h\u0010iJ\u0019\u0010j\u001a\u00020\u000c2\u0008\u0010g\u001a\u0004\u0018\u00010fH\u0002\u00a2\u0006\u0004\u0008j\u0010iJ#\u0010m\u001a\u00020\u000c2\u0008\u0010l\u001a\u0004\u0018\u00010k2\u0008\u0010$\u001a\u0004\u0018\u00010#H\u0002\u00a2\u0006\u0004\u0008m\u0010nJ\u001a\u0010o\u001a\u00020\u000c2\u0008\u0010l\u001a\u0004\u0018\u00010kH\u0082@\u00a2\u0006\u0004\u0008o\u0010pJ\u001a\u0010q\u001a\u00020\u000c2\u0008\u0010l\u001a\u0004\u0018\u00010kH\u0082@\u00a2\u0006\u0004\u0008q\u0010pJ#\u0010r\u001a\u00020\u000c2\u0008\u0010l\u001a\u0004\u0018\u00010k2\u0008\u0010$\u001a\u0004\u0018\u00010#H\u0002\u00a2\u0006\u0004\u0008r\u0010nJ\u001a\u0010s\u001a\u00020\u000c2\u0008\u0010l\u001a\u0004\u0018\u00010kH\u0082@\u00a2\u0006\u0004\u0008s\u0010pJ\u0019\u0010t\u001a\u00020\u000c2\u0008\u0010l\u001a\u0004\u0018\u00010kH\u0002\u00a2\u0006\u0004\u0008t\u0010uJ\u0019\u0010v\u001a\u00020\u000c2\u0008\u0010l\u001a\u0004\u0018\u00010kH\u0002\u00a2\u0006\u0004\u0008v\u0010uJ\"\u0010x\u001a\u00020\u000c2\u0008\u0010w\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0082@\u00a2\u0006\u0004\u0008x\u0010yJ&\u0010|\u001a\u00020\u000c2\u0006\u0010*\u001a\u00020)2\u000c\u0010{\u001a\u0008\u0012\u0004\u0012\u00020z04H\u0082@\u00a2\u0006\u0004\u0008|\u0010}J\u0010\u0010~\u001a\u00020\u000cH\u0082@\u00a2\u0006\u0004\u0008~\u0010\u000eJ\u001a\u0010\u007f\u001a\u00020\u000c2\u0008\u0010V\u001a\u0004\u0018\u00010UH\u0082@\u00a2\u0006\u0004\u0008\u007f\u0010XJ%\u0010\u0081\u0001\u001a\u00020\u000c2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0006\u0008\u0081\u0001\u0010\u0082\u0001J%\u0010\u0083\u0001\u001a\u00020\u000c2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00182\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0006\u0008\u0083\u0001\u0010\u0082\u0001J\u0012\u0010\u0084\u0001\u001a\u00020\u000cH\u0082@\u00a2\u0006\u0005\u0008\u0084\u0001\u0010\u000eJ\"\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0082@\u00a2\u0006\u0006\u0008\u0087\u0001\u0010\u0088\u0001J\u0012\u0010\u0089\u0001\u001a\u00020\u001aH\u0002\u00a2\u0006\u0006\u0008\u0089\u0001\u0010\u008a\u0001J\u0012\u0010\u008b\u0001\u001a\u00020\u0002H\u0002\u00a2\u0006\u0006\u0008\u008b\u0001\u0010\u008c\u0001J,\u0010\u008f\u0001\u001a\u00020\u001a2\u000e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060\u008d\u00012\u0008\u0010_\u001a\u0004\u0018\u00010\u0018H\u0002\u00a2\u0006\u0006\u0008\u008f\u0001\u0010\u0090\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0003\u0010\u0091\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0005\u0010\u0092\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u0007\u0010\u0093\u0001R\u0015\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\t\u0010\u0094\u0001R\u0017\u0010\u0095\u0001\u001a\u00020/8\u0002X\u0082D\u00a2\u0006\u0008\n\u0006\u0008\u0095\u0001\u0010\u0096\u0001R\u0017\u0010\u0097\u0001\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0097\u0001\u0010\u0093\u0001R\u001d\u0010\u009a\u0001\u001a\u00080\u0098\u0001j\u0003`\u0099\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009a\u0001\u0010\u009b\u0001\u00a8\u0006\u009c\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;",
        "Lw9/a;",
        "mediaApi",
        "Lcom/apple/android/music/mediaapi/cache/MediaApiCache;",
        "cache",
        "",
        "maxCacheSizeInBytes",
        "Ls9/a;",
        "errorReporter",
        "<init>",
        "(Lw9/a;Lcom/apple/android/music/mediaapi/cache/MediaApiCache;ILs9/a;)V",
        "",
        "reset",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "searchSessionType",
        "LNj/G;",
        "scope",
        "LN6/g;",
        "mediaLibraryQueryParams",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;",
        "createMediaApiSearchSession",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;LNj/G;LN6/g;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "mediaApiResponseForSearch",
        "",
        "onlyDownloads",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;",
        "createMediaApiPlaylistSearchSession",
        "(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;",
        "playlistEditSessionType",
        "",
        "playlistId",
        "Lcom/apple/android/medialibrary/results/l;",
        "svQueryResults",
        "parentPid",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;",
        "createMediaApiPlaylistEditSession",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;",
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
        "queryCmd",
        "Landroidx/lifecycle/H;",
        "queryEntity",
        "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;",
        "",
        "",
        "extendedParams",
        "getGroupResponse",
        "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "type",
        "",
        "ids",
        "queryParams",
        "getEntitiesWithIds",
        "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LQj/g;",
        "queryEntityWithFlow",
        "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;",
        "id",
        "getEntity",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroidx/lifecycle/H;",
        "getEntities",
        "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)Landroidx/lifecycle/H;",
        "Lkotlin/Function2;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "emitter",
        "performQuery",
        "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getMediaLibraryResponse",
        "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getLocalCacheResponse",
        "getCatalogResponse",
        "queryFromMediaLibrary",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "createLibraryMediaApiPageIfNeeded",
        "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "LM6/d;",
        "itemInfo",
        "withQueryResults",
        "queryLibraryEntityMetadata",
        "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "queryFromCache",
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        "recommendation",
        "queryRecommendationFromCache",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "queryFromCatalog",
        "queryCatalogRecommendations",
        "",
        "urlQueryParams",
        "refreshRecommendation",
        "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "catalogResponse",
        "adjustCatalogResponse",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "libraryResponse",
        "adjustLibraryResponse",
        "mergedResponse",
        "adjustMergedResponse",
        "Lcom/apple/android/music/mediaapi/models/Album;",
        "album",
        "adjustAlbumLibraryAttributes",
        "(Lcom/apple/android/music/mediaapi/models/Album;)V",
        "adjustAlbumRelationships",
        "Lcom/apple/android/music/mediaapi/models/Playlist;",
        "playlist",
        "adjustPlaylistRelationships",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/medialibrary/results/l;)V",
        "adjustPlaylistViews",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "adjustPlaylistItemsAssociations",
        "addTrackCountToPlaylistIfNeeded",
        "adjustPlaylistTracksIfNeeded",
        "adjustPlaylistViewsIfNeeded",
        "(Lcom/apple/android/music/mediaapi/models/Playlist;)V",
        "adjustFeaturedArtistView",
        "mediaApiResponse",
        "addToCache",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lp9/b;",
        "recommendations",
        "addRecommendationsToCache",
        "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "clearRecommendationsCache",
        "adjustRecommendationModuleIfNeeded",
        "response",
        "adjustQueryCmdStatus",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V",
        "adjustQueryCmdLibrarySourceIfNeeded",
        "trimCacheIfNeeded",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mediaEntity",
        "queryEntityLibraryMetadata",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "isLocalResourceCacheEnabled",
        "()Z",
        "getMediaApi",
        "()Lw9/a;",
        "",
        "sources",
        "checkIfCatalogueError",
        "(Ljava/util/Set;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z",
        "Lw9/a;",
        "Lcom/apple/android/music/mediaapi/cache/MediaApiCache;",
        "I",
        "Ls9/a;",
        "TAG",
        "Ljava/lang/String;",
        "kEvictionSizeInBytes",
        "LNj/i0;",
        "Lkotlinx/coroutines/CloseableCoroutineDispatcher;",
        "recommendationsCacheDispatcher",
        "LNj/i0;",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final cache:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

.field private final errorReporter:Ls9/a;

.field private final kEvictionSizeInBytes:I

.field private final maxCacheSizeInBytes:I

.field private final mediaApi:Lw9/a;

.field private final recommendationsCacheDispatcher:LNj/i0;


# direct methods
.method public constructor <init>(Lw9/a;Lcom/apple/android/music/mediaapi/cache/MediaApiCache;ILs9/a;)V
    .locals 1

    const-string v0, "mediaApi"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cache"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorReporter"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->mediaApi:Lw9/a;

    .line 2
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->cache:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 3
    iput p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->maxCacheSizeInBytes:I

    .line 4
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->errorReporter:Ls9/a;

    .line 5
    const-string p1, "MediaApiRepo"

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    int-to-double p1, p3

    const-wide/high16 p3, 0x3fd0000000000000L    # 0.25

    mul-double/2addr p1, p3

    double-to-int p1, p1

    .line 6
    iput p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->kEvictionSizeInBytes:I

    .line 7
    const-string p1, "CachedRecommendations"

    invoke-static {p1}, LGj/r;->h(Ljava/lang/String;)LNj/j0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->recommendationsCacheDispatcher:LNj/i0;

    return-void
.end method

.method public synthetic constructor <init>(Lw9/a;Lcom/apple/android/music/mediaapi/cache/MediaApiCache;ILs9/a;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_0

    const/high16 p3, 0xa00000

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;-><init>(Lw9/a;Lcom/apple/android/music/mediaapi/cache/MediaApiCache;ILs9/a;)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustRecommendationModuleIfNeeded$lambda$32$lambda$28(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$addRecommendationsToCache(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->addRecommendationsToCache(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$addToCache(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->addToCache(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$adjustCatalogResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustCatalogResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$adjustLibraryResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustLibraryResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$adjustMergedResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustMergedResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$adjustPlaylistItemsAssociations(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustPlaylistItemsAssociations(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$adjustPlaylistTracksIfNeeded(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustPlaylistTracksIfNeeded(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$adjustPlaylistViews(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustPlaylistViews(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$adjustRecommendationModuleIfNeeded(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustRecommendationModuleIfNeeded(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$clearRecommendationsCache(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->clearRecommendationsCache(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getCache$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Lcom/apple/android/music/mediaapi/cache/MediaApiCache;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->cache:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCatalogResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getCatalogResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getLocalCacheResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getLocalCacheResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMediaApi(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getMediaApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getMediaLibraryResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getMediaLibraryResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$performQuery(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->performQuery(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryCatalogRecommendations(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryCatalogRecommendations(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryEntityLibraryMetadata(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryEntityLibraryMetadata(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryFromCache(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryFromCache(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryFromCatalog(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryFromCatalog(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryFromMediaLibrary(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryFromMediaLibrary(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryLibraryEntityMetadata(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryRecommendationFromCache(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryRecommendationFromCache(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$refreshRecommendation(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->refreshRecommendation(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$trimCacheIfNeeded(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->trimCacheIfNeeded(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final addRecommendationsToCache(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Ljava/util/List<",
            "Lp9/b;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->recommendationsCacheDispatcher:LNj/i0;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0, v1, p3}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 14
    .line 15
    if-ne p0, p1, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method

.method private final addToCache(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;

    .line 13
    .line 14
    iget v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->label:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->label:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;

    .line 27
    .line 28
    invoke-direct {v3, v1, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->label:I

    .line 36
    .line 37
    const/4 v6, 0x1

    .line 38
    const/4 v7, 0x3

    .line 39
    const/4 v8, 0x2

    .line 40
    const/4 v9, 0x0

    .line 41
    if-eqz v5, :cond_4

    .line 42
    .line 43
    if-eq v5, v6, :cond_3

    .line 44
    .line 45
    if-eq v5, v8, :cond_2

    .line 46
    .line 47
    if-ne v5, v7, :cond_1

    .line 48
    .line 49
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$0:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 52
    .line 53
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_c

    .line 57
    .line 58
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_2
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$1:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ljava/util/List;

    .line 69
    .line 70
    iget-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$0:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 73
    .line 74
    :try_start_0
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 75
    .line 76
    .line 77
    goto/16 :goto_8

    .line 78
    .line 79
    :catch_0
    move-exception v0

    .line 80
    goto/16 :goto_a

    .line 81
    .line 82
    :cond_3
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$2:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 85
    .line 86
    iget-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$1:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 89
    .line 90
    iget-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$0:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 93
    .line 94
    :try_start_1
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 95
    .line 96
    .line 97
    move-object v2, v0

    .line 98
    move-object v0, v1

    .line 99
    move-object v1, v5

    .line 100
    goto :goto_2

    .line 101
    :catch_1
    move-exception v0

    .line 102
    move-object v1, v5

    .line 103
    goto/16 :goto_a

    .line 104
    .line 105
    :cond_4
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    if-eqz v0, :cond_5

    .line 109
    .line 110
    :try_start_2
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    goto :goto_1

    .line 115
    :cond_5
    move-object v2, v9

    .line 116
    :goto_1
    if-eqz v2, :cond_16

    .line 117
    .line 118
    array-length v2, v2

    .line 119
    if-nez v2, :cond_6

    .line 120
    .line 121
    goto/16 :goto_9

    .line 122
    .line 123
    :cond_6
    iput-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$0:Ljava/lang/Object;

    .line 124
    .line 125
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$1:Ljava/lang/Object;

    .line 126
    .line 127
    move-object/from16 v2, p2

    .line 128
    .line 129
    iput-object v2, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$2:Ljava/lang/Object;

    .line 130
    .line 131
    iput v6, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->label:I

    .line 132
    .line 133
    invoke-direct {v1, v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->trimCacheIfNeeded(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    if-ne v5, v4, :cond_7

    .line 138
    .line 139
    goto/16 :goto_b

    .line 140
    .line 141
    :cond_7
    :goto_2
    if-eqz v0, :cond_8

    .line 142
    .line 143
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    goto :goto_3

    .line 148
    :cond_8
    move-object v5, v9

    .line 149
    :goto_3
    new-instance v6, Ljava/util/ArrayList;

    .line 150
    .line 151
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 152
    .line 153
    .line 154
    new-instance v10, Ljava/util/ArrayList;

    .line 155
    .line 156
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 157
    .line 158
    .line 159
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    array-length v11, v5

    .line 163
    const/4 v12, 0x0

    .line 164
    :goto_4
    if-ge v12, v11, :cond_13

    .line 165
    .line 166
    aget-object v13, v5, v12

    .line 167
    .line 168
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v14

    .line 172
    if-eqz v14, :cond_12

    .line 173
    .line 174
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 175
    .line 176
    .line 177
    move-result v14

    .line 178
    if-nez v14, :cond_9

    .line 179
    .line 180
    goto/16 :goto_7

    .line 181
    .line 182
    :cond_9
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v14

    .line 186
    if-eqz v14, :cond_12

    .line 187
    .line 188
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 189
    .line 190
    .line 191
    move-result v14

    .line 192
    if-nez v14, :cond_a

    .line 193
    .line 194
    goto/16 :goto_7

    .line 195
    .line 196
    :cond_a
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v14

    .line 200
    sget-object v15, Lcom/apple/android/music/mediaapi/models/Type;->PERSONAL_RECOMMENDATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 201
    .line 202
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v15

    .line 206
    invoke-static {v14, v15}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v14

    .line 210
    if-eqz v14, :cond_11

    .line 211
    .line 212
    instance-of v14, v13, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 213
    .line 214
    if-eqz v14, :cond_b

    .line 215
    .line 216
    move-object v14, v13

    .line 217
    check-cast v14, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 218
    .line 219
    goto :goto_5

    .line 220
    :cond_b
    move-object v14, v9

    .line 221
    :goto_5
    iget-object v15, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 222
    .line 223
    if-eqz v14, :cond_c

    .line 224
    .line 225
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    :cond_c
    if-eqz v14, :cond_d

    .line 229
    .line 230
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    :cond_d
    if-eqz v14, :cond_e

    .line 234
    .line 235
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getIndex()Ljava/lang/Integer;

    .line 236
    .line 237
    .line 238
    move-result-object v14

    .line 239
    goto :goto_6

    .line 240
    :cond_e
    move-object v14, v9

    .line 241
    :goto_6
    if-eqz v14, :cond_f

    .line 242
    .line 243
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 244
    .line 245
    .line 246
    move-result v15

    .line 247
    if-gtz v15, :cond_10

    .line 248
    .line 249
    :cond_f
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 250
    .line 251
    .line 252
    move-result v14

    .line 253
    new-instance v15, Ljava/lang/Integer;

    .line 254
    .line 255
    invoke-direct {v15, v14}, Ljava/lang/Integer;-><init>(I)V

    .line 256
    .line 257
    .line 258
    move-object v14, v15

    .line 259
    :cond_10
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 260
    .line 261
    .line 262
    move-result v14

    .line 263
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getExpiration()Ljava/lang/Long;

    .line 264
    .line 265
    .line 266
    move-result-object v15

    .line 267
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getUrlQueryParams()Ljava/util/Map;

    .line 272
    .line 273
    .line 274
    move-result-object v8

    .line 275
    invoke-static {v13, v14, v15, v7, v8}, LD1/b;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/Long;Lcom/apple/android/music/mediaapi/models/internals/Meta;Ljava/util/Map;)Lp9/b;

    .line 276
    .line 277
    .line 278
    move-result-object v7

    .line 279
    if-eqz v7, :cond_12

    .line 280
    .line 281
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    goto :goto_7

    .line 285
    :cond_11
    iget-object v7, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 286
    .line 287
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getUrlQueryParams()Ljava/util/Map;

    .line 294
    .line 295
    .line 296
    move-result-object v7

    .line 297
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getExpiration()Ljava/lang/Long;

    .line 301
    .line 302
    .line 303
    move-result-object v7

    .line 304
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getUrlQueryParams()Ljava/util/Map;

    .line 305
    .line 306
    .line 307
    move-result-object v8

    .line 308
    invoke-static {v13, v7, v8}, LBi/e;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Long;Ljava/util/Map;)Lp9/a;

    .line 309
    .line 310
    .line 311
    move-result-object v7

    .line 312
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    :cond_12
    :goto_7
    add-int/lit8 v12, v12, 0x1

    .line 316
    .line 317
    const/4 v7, 0x3

    .line 318
    const/4 v8, 0x2

    .line 319
    goto/16 :goto_4

    .line 320
    .line 321
    :cond_13
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-nez v0, :cond_15

    .line 326
    .line 327
    iput-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$0:Ljava/lang/Object;

    .line 328
    .line 329
    iput-object v10, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$1:Ljava/lang/Object;

    .line 330
    .line 331
    iput-object v9, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$2:Ljava/lang/Object;

    .line 332
    .line 333
    const/4 v0, 0x2

    .line 334
    iput v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->label:I

    .line 335
    .line 336
    invoke-direct {v1, v2, v6, v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->addRecommendationsToCache(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    if-ne v0, v4, :cond_14

    .line 341
    .line 342
    goto :goto_b

    .line 343
    :cond_14
    move-object v0, v10

    .line 344
    :goto_8
    move-object v10, v0

    .line 345
    :cond_15
    move-object v0, v10

    .line 346
    check-cast v0, Ljava/util/Collection;

    .line 347
    .line 348
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 349
    .line 350
    .line 351
    move-result v0

    .line 352
    if-nez v0, :cond_18

    .line 353
    .line 354
    iget-object v0, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->cache:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 355
    .line 356
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;->b()Lp9/c;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-interface {v0, v10}, Lp9/c;->f(Ljava/util/List;)V

    .line 361
    .line 362
    .line 363
    goto :goto_d

    .line 364
    :cond_16
    :goto_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteFullException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 365
    .line 366
    return-object v0

    .line 367
    :catch_2
    move-exception v0

    .line 368
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 369
    .line 370
    .line 371
    goto :goto_d

    .line 372
    :goto_a
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 373
    .line 374
    .line 375
    iput-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$0:Ljava/lang/Object;

    .line 376
    .line 377
    iput-object v9, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$1:Ljava/lang/Object;

    .line 378
    .line 379
    iput-object v9, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->L$2:Ljava/lang/Object;

    .line 380
    .line 381
    const/4 v2, 0x3

    .line 382
    iput v2, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addToCache$1;->label:I

    .line 383
    .line 384
    invoke-direct {v1, v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->clearRecommendationsCache(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    if-ne v0, v4, :cond_17

    .line 389
    .line 390
    :goto_b
    return-object v4

    .line 391
    :cond_17
    move-object v0, v1

    .line 392
    :goto_c
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->cache:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 393
    .line 394
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;->b()Lp9/c;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    invoke-interface {v0}, Lp9/c;->clear()V

    .line 399
    .line 400
    .line 401
    :cond_18
    :goto_d
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 402
    .line 403
    return-object v0
.end method

.method private final addTrackCountToPlaylistIfNeeded(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/medialibrary/results/l;)V
    .locals 11

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p2, p0

    .line 22
    :goto_0
    invoke-virtual {v0, p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setTrackCount(Ljava/lang/Integer;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    if-eqz p1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    move-object p2, p0

    .line 33
    :goto_1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_3
    move-object p2, p0

    .line 41
    :goto_2
    if-eqz p2, :cond_c

    .line 42
    .line 43
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    const/4 v0, 0x1

    .line 48
    if-ne p2, v0, :cond_c

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    const-wide/16 v0, 0x0

    .line 55
    .line 56
    if-eqz p2, :cond_9

    .line 57
    .line 58
    const-string v2, "tracks"

    .line 59
    .line 60
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 65
    .line 66
    if-eqz p2, :cond_9

    .line 67
    .line 68
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    if-eqz p2, :cond_9

    .line 73
    .line 74
    array-length v2, p2

    .line 75
    const/4 v3, 0x0

    .line 76
    move-wide v4, v0

    .line 77
    :goto_3
    if-ge v3, v2, :cond_8

    .line 78
    .line 79
    aget-object v6, p2, v3

    .line 80
    .line 81
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    instance-of v8, v7, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 86
    .line 87
    if-eqz v8, :cond_4

    .line 88
    .line 89
    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_4
    move-object v7, p0

    .line 93
    :goto_4
    if-eqz v7, :cond_7

    .line 94
    .line 95
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getAssetAdamId()J

    .line 96
    .line 97
    .line 98
    move-result-wide v8

    .line 99
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    if-nez v7, :cond_5

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_5
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    const/4 v10, 0x3

    .line 111
    if-ne v7, v10, :cond_6

    .line 112
    .line 113
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    goto :goto_6

    .line 118
    :cond_6
    :goto_5
    move-object v6, p0

    .line 119
    :goto_6
    cmp-long v7, v8, v0

    .line 120
    .line 121
    if-nez v7, :cond_7

    .line 122
    .line 123
    if-nez v6, :cond_7

    .line 124
    .line 125
    const-wide/16 v6, 0x1

    .line 126
    .line 127
    add-long/2addr v4, v6

    .line 128
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_8
    move-wide v0, v4

    .line 132
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    if-eqz p2, :cond_a

    .line 137
    .line 138
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 139
    .line 140
    .line 141
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 146
    .line 147
    if-eqz p2, :cond_b

    .line 148
    .line 149
    move-object p0, p1

    .line 150
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 151
    .line 152
    :cond_b
    if-eqz p0, :cond_c

    .line 153
    .line 154
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->setNonCollaborativeTracksCount(J)V

    .line 155
    .line 156
    .line 157
    :cond_c
    return-void
.end method

.method private final adjustAlbumLibraryAttributes(Lcom/apple/android/music/mediaapi/models/Album;)V
    .locals 4

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v0, p0

    .line 10
    :goto_0
    if-eqz v0, :cond_5

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v1, v2

    .line 31
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    instance-of v3, p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    move-object p0, p1

    .line 40
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 41
    .line 42
    :cond_2
    if-eqz p0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    goto :goto_2

    .line 49
    :cond_3
    move p0, v2

    .line 50
    :goto_2
    if-ne v1, p0, :cond_4

    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    :cond_4
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 57
    .line 58
    .line 59
    :cond_5
    return-void
.end method

.method private final adjustAlbumRelationships(Lcom/apple/android/music/mediaapi/models/Album;)V
    .locals 205

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v1, v0

    .line 10
    :goto_0
    const-string v2, ""

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const-string v4, "tracks"

    .line 14
    .line 15
    if-eqz v1, :cond_c

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    move-object/from16 v1, p1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move-object v1, v0

    .line 23
    :goto_1
    if-eqz v1, :cond_c

    .line 24
    .line 25
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 26
    .line 27
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 31
    .line 32
    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    if-eqz v7, :cond_7

    .line 40
    .line 41
    invoke-interface {v7, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 46
    .line 47
    if-eqz v7, :cond_7

    .line 48
    .line 49
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    if-eqz v7, :cond_7

    .line 54
    .line 55
    array-length v8, v7

    .line 56
    move v9, v3

    .line 57
    :goto_2
    if-ge v9, v8, :cond_7

    .line 58
    .line 59
    aget-object v10, v7, v9

    .line 60
    .line 61
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 62
    .line 63
    .line 64
    move-result-object v11

    .line 65
    if-eqz v11, :cond_2

    .line 66
    .line 67
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getWorkName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v11

    .line 71
    if-nez v11, :cond_3

    .line 72
    .line 73
    :cond_2
    move-object v11, v2

    .line 74
    :cond_3
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 75
    .line 76
    .line 77
    move-result v12

    .line 78
    if-lez v12, :cond_6

    .line 79
    .line 80
    invoke-interface {v6, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v12

    .line 84
    if-nez v12, :cond_4

    .line 85
    .line 86
    new-instance v12, Lcom/apple/android/music/mediaapi/models/Work;

    .line 87
    .line 88
    invoke-direct {v12, v2}, Lcom/apple/android/music/mediaapi/models/Work;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    move-object v13, v12

    .line 92
    new-instance v12, Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 93
    .line 94
    const/16 v198, -0x1

    .line 95
    .line 96
    const/16 v199, -0x1

    .line 97
    .line 98
    const/16 v200, -0x1

    .line 99
    .line 100
    const/16 v201, -0x1

    .line 101
    .line 102
    const v202, 0xffffff

    .line 103
    .line 104
    .line 105
    const/16 v203, 0x0

    .line 106
    .line 107
    move-object v14, v13

    .line 108
    const/4 v13, 0x0

    .line 109
    move-object v15, v14

    .line 110
    const/4 v14, 0x0

    .line 111
    move-object/from16 v16, v15

    .line 112
    .line 113
    const/4 v15, 0x0

    .line 114
    const/16 v17, 0x0

    .line 115
    .line 116
    const/16 v18, 0x0

    .line 117
    .line 118
    const/16 v19, 0x0

    .line 119
    .line 120
    const/16 v20, 0x0

    .line 121
    .line 122
    const/16 v21, 0x0

    .line 123
    .line 124
    const/16 v22, 0x0

    .line 125
    .line 126
    const/16 v23, 0x0

    .line 127
    .line 128
    const/16 v24, 0x0

    .line 129
    .line 130
    const/16 v25, 0x0

    .line 131
    .line 132
    const/16 v26, 0x0

    .line 133
    .line 134
    const/16 v27, 0x0

    .line 135
    .line 136
    const/16 v28, 0x0

    .line 137
    .line 138
    const/16 v29, 0x0

    .line 139
    .line 140
    const/16 v30, 0x0

    .line 141
    .line 142
    const/16 v31, 0x0

    .line 143
    .line 144
    const/16 v32, 0x0

    .line 145
    .line 146
    const/16 v33, 0x0

    .line 147
    .line 148
    const/16 v34, 0x0

    .line 149
    .line 150
    const/16 v35, 0x0

    .line 151
    .line 152
    const/16 v36, 0x0

    .line 153
    .line 154
    const/16 v37, 0x0

    .line 155
    .line 156
    const/16 v38, 0x0

    .line 157
    .line 158
    const/16 v39, 0x0

    .line 159
    .line 160
    const/16 v40, 0x0

    .line 161
    .line 162
    const/16 v41, 0x0

    .line 163
    .line 164
    const/16 v42, 0x0

    .line 165
    .line 166
    const/16 v43, 0x0

    .line 167
    .line 168
    const/16 v44, 0x0

    .line 169
    .line 170
    const/16 v45, 0x0

    .line 171
    .line 172
    const/16 v46, 0x0

    .line 173
    .line 174
    const/16 v47, 0x0

    .line 175
    .line 176
    const/16 v48, 0x0

    .line 177
    .line 178
    const/16 v49, 0x0

    .line 179
    .line 180
    const/16 v50, 0x0

    .line 181
    .line 182
    const/16 v51, 0x0

    .line 183
    .line 184
    const/16 v52, 0x0

    .line 185
    .line 186
    const/16 v53, 0x0

    .line 187
    .line 188
    const/16 v54, 0x0

    .line 189
    .line 190
    const/16 v55, 0x0

    .line 191
    .line 192
    const/16 v56, 0x0

    .line 193
    .line 194
    const/16 v57, 0x0

    .line 195
    .line 196
    const/16 v58, 0x0

    .line 197
    .line 198
    const/16 v59, 0x0

    .line 199
    .line 200
    const/16 v60, 0x0

    .line 201
    .line 202
    const/16 v61, 0x0

    .line 203
    .line 204
    const/16 v62, 0x0

    .line 205
    .line 206
    const/16 v63, 0x0

    .line 207
    .line 208
    const/16 v64, 0x0

    .line 209
    .line 210
    const/16 v65, 0x0

    .line 211
    .line 212
    const/16 v66, 0x0

    .line 213
    .line 214
    const/16 v67, 0x0

    .line 215
    .line 216
    const/16 v68, 0x0

    .line 217
    .line 218
    const/16 v69, 0x0

    .line 219
    .line 220
    const/16 v70, 0x0

    .line 221
    .line 222
    const/16 v71, 0x0

    .line 223
    .line 224
    const/16 v72, 0x0

    .line 225
    .line 226
    const/16 v73, 0x0

    .line 227
    .line 228
    const/16 v74, 0x0

    .line 229
    .line 230
    const/16 v75, 0x0

    .line 231
    .line 232
    const/16 v76, 0x0

    .line 233
    .line 234
    const/16 v77, 0x0

    .line 235
    .line 236
    const/16 v78, 0x0

    .line 237
    .line 238
    const/16 v79, 0x0

    .line 239
    .line 240
    const/16 v80, 0x0

    .line 241
    .line 242
    const/16 v81, 0x0

    .line 243
    .line 244
    const/16 v82, 0x0

    .line 245
    .line 246
    const/16 v83, 0x0

    .line 247
    .line 248
    const/16 v84, 0x0

    .line 249
    .line 250
    const/16 v85, 0x0

    .line 251
    .line 252
    const/16 v86, 0x0

    .line 253
    .line 254
    const/16 v87, 0x0

    .line 255
    .line 256
    const/16 v88, 0x0

    .line 257
    .line 258
    const/16 v89, 0x0

    .line 259
    .line 260
    const/16 v90, 0x0

    .line 261
    .line 262
    const/16 v91, 0x0

    .line 263
    .line 264
    const/16 v92, 0x0

    .line 265
    .line 266
    const/16 v93, 0x0

    .line 267
    .line 268
    const/16 v94, 0x0

    .line 269
    .line 270
    const/16 v95, 0x0

    .line 271
    .line 272
    const/16 v96, 0x0

    .line 273
    .line 274
    const/16 v97, 0x0

    .line 275
    .line 276
    const/16 v98, 0x0

    .line 277
    .line 278
    const/16 v99, 0x0

    .line 279
    .line 280
    const/16 v100, 0x0

    .line 281
    .line 282
    const/16 v101, 0x0

    .line 283
    .line 284
    const/16 v102, 0x0

    .line 285
    .line 286
    const/16 v103, 0x0

    .line 287
    .line 288
    const/16 v104, 0x0

    .line 289
    .line 290
    const/16 v105, 0x0

    .line 291
    .line 292
    const/16 v106, 0x0

    .line 293
    .line 294
    const/16 v107, 0x0

    .line 295
    .line 296
    const/16 v108, 0x0

    .line 297
    .line 298
    const/16 v109, 0x0

    .line 299
    .line 300
    const/16 v110, 0x0

    .line 301
    .line 302
    const/16 v111, 0x0

    .line 303
    .line 304
    const/16 v112, 0x0

    .line 305
    .line 306
    const/16 v113, 0x0

    .line 307
    .line 308
    const/16 v114, 0x0

    .line 309
    .line 310
    const/16 v115, 0x0

    .line 311
    .line 312
    const/16 v116, 0x0

    .line 313
    .line 314
    const/16 v117, 0x0

    .line 315
    .line 316
    const/16 v118, 0x0

    .line 317
    .line 318
    const/16 v119, 0x0

    .line 319
    .line 320
    const/16 v120, 0x0

    .line 321
    .line 322
    const/16 v121, 0x0

    .line 323
    .line 324
    const/16 v122, 0x0

    .line 325
    .line 326
    const/16 v123, 0x0

    .line 327
    .line 328
    const/16 v124, 0x0

    .line 329
    .line 330
    const/16 v125, 0x0

    .line 331
    .line 332
    const/16 v126, 0x0

    .line 333
    .line 334
    const/16 v127, 0x0

    .line 335
    .line 336
    const/16 v128, 0x0

    .line 337
    .line 338
    const/16 v129, 0x0

    .line 339
    .line 340
    const/16 v130, 0x0

    .line 341
    .line 342
    const/16 v131, 0x0

    .line 343
    .line 344
    const/16 v132, 0x0

    .line 345
    .line 346
    const/16 v133, 0x0

    .line 347
    .line 348
    const/16 v134, 0x0

    .line 349
    .line 350
    const/16 v135, 0x0

    .line 351
    .line 352
    const/16 v136, 0x0

    .line 353
    .line 354
    const/16 v137, 0x0

    .line 355
    .line 356
    const/16 v138, 0x0

    .line 357
    .line 358
    const/16 v139, 0x0

    .line 359
    .line 360
    const/16 v140, 0x0

    .line 361
    .line 362
    const/16 v141, 0x0

    .line 363
    .line 364
    const/16 v142, 0x0

    .line 365
    .line 366
    const/16 v143, 0x0

    .line 367
    .line 368
    const/16 v144, 0x0

    .line 369
    .line 370
    const/16 v145, 0x0

    .line 371
    .line 372
    const/16 v146, 0x0

    .line 373
    .line 374
    const/16 v147, 0x0

    .line 375
    .line 376
    const/16 v148, 0x0

    .line 377
    .line 378
    const/16 v149, 0x0

    .line 379
    .line 380
    const/16 v150, 0x0

    .line 381
    .line 382
    const/16 v151, 0x0

    .line 383
    .line 384
    const/16 v152, 0x0

    .line 385
    .line 386
    const/16 v153, 0x0

    .line 387
    .line 388
    const/16 v154, 0x0

    .line 389
    .line 390
    const/16 v155, 0x0

    .line 391
    .line 392
    const/16 v156, 0x0

    .line 393
    .line 394
    const/16 v157, 0x0

    .line 395
    .line 396
    const/16 v158, 0x0

    .line 397
    .line 398
    const/16 v159, 0x0

    .line 399
    .line 400
    const/16 v160, 0x0

    .line 401
    .line 402
    const/16 v161, 0x0

    .line 403
    .line 404
    const/16 v162, 0x0

    .line 405
    .line 406
    const/16 v163, 0x0

    .line 407
    .line 408
    const/16 v164, 0x0

    .line 409
    .line 410
    const/16 v165, 0x0

    .line 411
    .line 412
    const/16 v166, 0x0

    .line 413
    .line 414
    const/16 v167, 0x0

    .line 415
    .line 416
    const/16 v168, 0x0

    .line 417
    .line 418
    const/16 v169, 0x0

    .line 419
    .line 420
    const/16 v170, 0x0

    .line 421
    .line 422
    const/16 v171, 0x0

    .line 423
    .line 424
    const/16 v172, 0x0

    .line 425
    .line 426
    const/16 v173, 0x0

    .line 427
    .line 428
    const/16 v174, 0x0

    .line 429
    .line 430
    const/16 v175, 0x0

    .line 431
    .line 432
    const/16 v176, 0x0

    .line 433
    .line 434
    const/16 v177, 0x0

    .line 435
    .line 436
    const/16 v178, 0x0

    .line 437
    .line 438
    const/16 v179, 0x0

    .line 439
    .line 440
    const/16 v180, 0x0

    .line 441
    .line 442
    const/16 v181, 0x0

    .line 443
    .line 444
    const/16 v182, 0x0

    .line 445
    .line 446
    const/16 v183, 0x0

    .line 447
    .line 448
    const/16 v184, 0x0

    .line 449
    .line 450
    const/16 v185, 0x0

    .line 451
    .line 452
    const/16 v186, 0x0

    .line 453
    .line 454
    const/16 v187, 0x0

    .line 455
    .line 456
    const/16 v188, 0x0

    .line 457
    .line 458
    const/16 v189, 0x0

    .line 459
    .line 460
    const/16 v190, 0x0

    .line 461
    .line 462
    const/16 v191, 0x0

    .line 463
    .line 464
    const/16 v192, 0x0

    .line 465
    .line 466
    const/16 v193, 0x0

    .line 467
    .line 468
    const/16 v194, 0x0

    .line 469
    .line 470
    const/16 v195, 0x0

    .line 471
    .line 472
    const/16 v196, 0x0

    .line 473
    .line 474
    const/16 v197, -0x9

    .line 475
    .line 476
    move-object/from16 v204, v16

    .line 477
    .line 478
    move-object/from16 v16, v11

    .line 479
    .line 480
    move-object/from16 v11, v204

    .line 481
    .line 482
    invoke-direct/range {v12 .. v203}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/PlayParams;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Description;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/AirTime;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Display;Lcom/apple/android/music/mediaapi/models/internals/Title;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Title;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Link;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Beats;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Key;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fades;[Lcom/apple/android/music/mediaapi/models/internals/MovieClip;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;[Lcom/apple/android/music/mediaapi/models/Link;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/Ticket;[Lcom/apple/android/music/mediaapi/models/DataProvider;Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;Lcom/apple/android/music/mediaapi/models/GeoLocation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/AiTrait;IIIIIILkotlin/jvm/internal/g;)V

    .line 483
    .line 484
    .line 485
    move-object v13, v12

    .line 486
    move-object/from16 v12, v16

    .line 487
    .line 488
    invoke-virtual {v11, v13}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setAttributes(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V

    .line 489
    .line 490
    .line 491
    invoke-interface {v6, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    goto :goto_3

    .line 495
    :cond_4
    move-object v12, v11

    .line 496
    :goto_3
    invoke-interface {v5, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    move-result v11

    .line 500
    if-nez v11, :cond_5

    .line 501
    .line 502
    new-instance v11, Ljava/util/ArrayList;

    .line 503
    .line 504
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 505
    .line 506
    .line 507
    invoke-interface {v5, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    :cond_5
    invoke-virtual {v5, v12}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v11

    .line 514
    check-cast v11, Ljava/util/List;

    .line 515
    .line 516
    if-eqz v11, :cond_6

    .line 517
    .line 518
    invoke-interface {v11, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 519
    .line 520
    .line 521
    :cond_6
    add-int/lit8 v9, v9, 0x1

    .line 522
    .line 523
    goto/16 :goto_2

    .line 524
    .line 525
    :cond_7
    invoke-interface {v6}, Ljava/util/Map;->isEmpty()Z

    .line 526
    .line 527
    .line 528
    move-result v7

    .line 529
    if-nez v7, :cond_c

    .line 530
    .line 531
    invoke-virtual {v6}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 532
    .line 533
    .line 534
    move-result-object v7

    .line 535
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 536
    .line 537
    .line 538
    move-result-object v7

    .line 539
    :cond_8
    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 540
    .line 541
    .line 542
    move-result v8

    .line 543
    if-eqz v8, :cond_a

    .line 544
    .line 545
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 546
    .line 547
    .line 548
    move-result-object v8

    .line 549
    check-cast v8, Ljava/lang/String;

    .line 550
    .line 551
    invoke-virtual {v6, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v9

    .line 555
    check-cast v9, Lcom/apple/android/music/mediaapi/models/Work;

    .line 556
    .line 557
    if-eqz v9, :cond_8

    .line 558
    .line 559
    new-instance v10, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 560
    .line 561
    invoke-virtual {v5, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object v8

    .line 565
    check-cast v8, Ljava/util/List;

    .line 566
    .line 567
    if-eqz v8, :cond_9

    .line 568
    .line 569
    check-cast v8, Ljava/util/Collection;

    .line 570
    .line 571
    new-array v11, v3, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 572
    .line 573
    invoke-interface {v8, v11}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 574
    .line 575
    .line 576
    move-result-object v8

    .line 577
    check-cast v8, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 578
    .line 579
    move-object/from16 v16, v8

    .line 580
    .line 581
    goto :goto_5

    .line 582
    :cond_9
    move-object/from16 v16, v0

    .line 583
    .line 584
    :goto_5
    const/16 v21, 0x3df

    .line 585
    .line 586
    const/16 v22, 0x0

    .line 587
    .line 588
    const/4 v11, 0x0

    .line 589
    const/4 v12, 0x0

    .line 590
    const/4 v13, 0x0

    .line 591
    const/4 v14, 0x0

    .line 592
    const/4 v15, 0x0

    .line 593
    const/16 v17, 0x0

    .line 594
    .line 595
    const/16 v18, 0x0

    .line 596
    .line 597
    const/16 v19, 0x0

    .line 598
    .line 599
    const/16 v20, 0x0

    .line 600
    .line 601
    invoke-direct/range {v10 .. v22}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 602
    .line 603
    .line 604
    new-instance v8, Lkotlin/Pair;

    .line 605
    .line 606
    invoke-direct {v8, v4, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 607
    .line 608
    .line 609
    invoke-static {v8}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 610
    .line 611
    .line 612
    move-result-object v8

    .line 613
    invoke-virtual {v9, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setRelationships(Ljava/util/Map;)V

    .line 614
    .line 615
    .line 616
    goto :goto_4

    .line 617
    :cond_a
    new-instance v10, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 618
    .line 619
    invoke-virtual {v6}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 620
    .line 621
    .line 622
    move-result-object v5

    .line 623
    new-array v6, v3, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 624
    .line 625
    invoke-interface {v5, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v5

    .line 629
    move-object/from16 v16, v5

    .line 630
    .line 631
    check-cast v16, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 632
    .line 633
    const/16 v21, 0x3df

    .line 634
    .line 635
    const/16 v22, 0x0

    .line 636
    .line 637
    const/4 v11, 0x0

    .line 638
    const/4 v12, 0x0

    .line 639
    const/4 v13, 0x0

    .line 640
    const/4 v14, 0x0

    .line 641
    const/4 v15, 0x0

    .line 642
    const/16 v17, 0x0

    .line 643
    .line 644
    const/16 v18, 0x0

    .line 645
    .line 646
    const/16 v19, 0x0

    .line 647
    .line 648
    const/16 v20, 0x0

    .line 649
    .line 650
    invoke-direct/range {v10 .. v22}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 651
    .line 652
    .line 653
    new-instance v5, Lkotlin/Pair;

    .line 654
    .line 655
    const-string v6, "works"

    .line 656
    .line 657
    invoke-direct {v5, v6, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 658
    .line 659
    .line 660
    invoke-static {v5}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 661
    .line 662
    .line 663
    move-result-object v5

    .line 664
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 665
    .line 666
    .line 667
    move-result-object v6

    .line 668
    if-eqz v6, :cond_b

    .line 669
    .line 670
    invoke-static {v6, v5}, Lbi/H;->v(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 671
    .line 672
    .line 673
    move-result-object v5

    .line 674
    goto :goto_6

    .line 675
    :cond_b
    move-object v5, v0

    .line 676
    :goto_6
    invoke-virtual {v1, v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setRelationships(Ljava/util/Map;)V

    .line 677
    .line 678
    .line 679
    :cond_c
    if-eqz p1, :cond_14

    .line 680
    .line 681
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 682
    .line 683
    .line 684
    move-result-object v1

    .line 685
    const/4 v5, 0x1

    .line 686
    if-eqz v1, :cond_d

    .line 687
    .line 688
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 689
    .line 690
    .line 691
    move-result-object v1

    .line 692
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 693
    .line 694
    if-eqz v1, :cond_d

    .line 695
    .line 696
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 697
    .line 698
    .line 699
    move-result-object v1

    .line 700
    if-eqz v1, :cond_d

    .line 701
    .line 702
    array-length v6, v1

    .line 703
    move v7, v3

    .line 704
    :goto_7
    if-ge v7, v6, :cond_d

    .line 705
    .line 706
    aget-object v5, v1, v7

    .line 707
    .line 708
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    .line 709
    .line 710
    .line 711
    move-result v5

    .line 712
    xor-int/lit8 v8, v5, 0x1

    .line 713
    .line 714
    if-eqz v5, :cond_e

    .line 715
    .line 716
    add-int/lit8 v7, v7, 0x1

    .line 717
    .line 718
    move v5, v8

    .line 719
    goto :goto_7

    .line 720
    :cond_d
    move v8, v5

    .line 721
    :cond_e
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 722
    .line 723
    .line 724
    move-result-object v1

    .line 725
    if-eqz v1, :cond_f

    .line 726
    .line 727
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 728
    .line 729
    .line 730
    move-result-object v5

    .line 731
    invoke-virtual {v1, v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setHasCleanTracks(Ljava/lang/Boolean;)V

    .line 732
    .line 733
    .line 734
    :cond_f
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 735
    .line 736
    .line 737
    move-result-object v1

    .line 738
    if-eqz v1, :cond_10

    .line 739
    .line 740
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 741
    .line 742
    .line 743
    move-result-object v1

    .line 744
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 745
    .line 746
    if-eqz v1, :cond_10

    .line 747
    .line 748
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 749
    .line 750
    .line 751
    move-result-object v0

    .line 752
    :cond_10
    if-eqz v0, :cond_14

    .line 753
    .line 754
    array-length v1, v0

    .line 755
    if-nez v1, :cond_11

    .line 756
    .line 757
    goto :goto_9

    .line 758
    :cond_11
    aget-object v0, v0, v3

    .line 759
    .line 760
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 761
    .line 762
    .line 763
    move-result-object v0

    .line 764
    if-eqz v0, :cond_13

    .line 765
    .line 766
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getWorkName()Ljava/lang/String;

    .line 767
    .line 768
    .line 769
    move-result-object v0

    .line 770
    if-nez v0, :cond_12

    .line 771
    .line 772
    goto :goto_8

    .line 773
    :cond_12
    move-object v2, v0

    .line 774
    :cond_13
    :goto_8
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 775
    .line 776
    .line 777
    move-result v0

    .line 778
    if-lez v0, :cond_14

    .line 779
    .line 780
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 781
    .line 782
    .line 783
    move-result-object v0

    .line 784
    if-eqz v0, :cond_14

    .line 785
    .line 786
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 787
    .line 788
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setClassicalAlbum(Ljava/lang/Boolean;)V

    .line 789
    .line 790
    .line 791
    :cond_14
    :goto_9
    return-void
.end method

.method private final adjustCatalogResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->I$1:I

    .line 38
    .line 39
    iget p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->I$0:I

    .line 40
    .line 41
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->L$4:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 44
    .line 45
    iget-object v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->L$3:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v5, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 48
    .line 49
    iget-object v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->L$2:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v5, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    iget-object v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->L$1:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v6, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 56
    .line 57
    iget-object v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->L$0:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v7, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 60
    .line 61
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 69
    .line 70
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p0

    .line 74
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    if-eqz p1, :cond_f

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    if-eqz p2, :cond_f

    .line 84
    .line 85
    array-length v2, p2

    .line 86
    const/4 v5, 0x0

    .line 87
    move-object v10, p1

    .line 88
    move-object p1, p0

    .line 89
    move p0, v2

    .line 90
    move-object v2, p2

    .line 91
    move-object p2, v10

    .line 92
    :goto_1
    if-ge v5, p0, :cond_e

    .line 93
    .line 94
    aget-object v6, v2, v5

    .line 95
    .line 96
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    sget-object v8, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 101
    .line 102
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    if-nez v8, :cond_b

    .line 111
    .line 112
    sget-object v8, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_ALBUM:Lcom/apple/android/music/mediaapi/models/Type;

    .line 113
    .line 114
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    if-eqz v8, :cond_3

    .line 123
    .line 124
    goto/16 :goto_6

    .line 125
    .line 126
    :cond_3
    sget-object v8, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 127
    .line 128
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v8

    .line 136
    if-nez v8, :cond_9

    .line 137
    .line 138
    sget-object v8, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 139
    .line 140
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v8

    .line 148
    if-eqz v8, :cond_4

    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_4
    sget-object v8, Lcom/apple/android/music/mediaapi/models/Type;->PERSONAL_RECOMMENDATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 152
    .line 153
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v8

    .line 157
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v7

    .line 161
    if-eqz v7, :cond_d

    .line 162
    .line 163
    instance-of v7, v6, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 164
    .line 165
    if-eqz v7, :cond_5

    .line 166
    .line 167
    check-cast v6, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 168
    .line 169
    goto :goto_2

    .line 170
    :cond_5
    move-object v6, v3

    .line 171
    :goto_2
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->L$0:Ljava/lang/Object;

    .line 172
    .line 173
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->L$1:Ljava/lang/Object;

    .line 174
    .line 175
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->L$2:Ljava/lang/Object;

    .line 176
    .line 177
    iput-object v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->L$3:Ljava/lang/Object;

    .line 178
    .line 179
    iput-object v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->L$4:Ljava/lang/Object;

    .line 180
    .line 181
    iput v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->I$0:I

    .line 182
    .line 183
    iput p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->I$1:I

    .line 184
    .line 185
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustCatalogResponse$1;->label:I

    .line 186
    .line 187
    invoke-direct {p1, v6, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustRecommendationModuleIfNeeded(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v7

    .line 191
    if-ne v7, v1, :cond_6

    .line 192
    .line 193
    return-object v1

    .line 194
    :cond_6
    move-object v7, p1

    .line 195
    move p1, v5

    .line 196
    move-object v5, v2

    .line 197
    move-object v2, v6

    .line 198
    move-object v6, p2

    .line 199
    :goto_3
    if-eqz v2, :cond_7

    .line 200
    .line 201
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    goto :goto_4

    .line 206
    :cond_7
    move-object p2, v3

    .line 207
    :goto_4
    if-nez p2, :cond_8

    .line 208
    .line 209
    if-eqz v2, :cond_8

    .line 210
    .line 211
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    invoke-virtual {v2, p2}, Lcom/apple/android/music/mediaapi/models/Recommendation;->setParentMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V

    .line 216
    .line 217
    .line 218
    :cond_8
    move-object v2, v5

    .line 219
    move-object p2, v6

    .line 220
    move v5, p1

    .line 221
    move-object p1, v7

    .line 222
    goto :goto_7

    .line 223
    :cond_9
    :goto_5
    invoke-static {v6}, LC9/G;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)J

    .line 224
    .line 225
    .line 226
    move-result-wide v7

    .line 227
    new-instance v9, Ljava/lang/Long;

    .line 228
    .line 229
    invoke-direct {v9, v7, v8}, Ljava/lang/Long;-><init>(J)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    if-eqz v7, :cond_a

    .line 237
    .line 238
    invoke-virtual {v7, v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDurationInMillis(Ljava/lang/Long;)V

    .line 239
    .line 240
    .line 241
    :cond_a
    invoke-static {v6}, LC9/G;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 242
    .line 243
    .line 244
    move-result v7

    .line 245
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    if-eqz v6, :cond_d

    .line 254
    .line 255
    invoke-virtual {v6, v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setHasExtendedUrls(Ljava/lang/Boolean;)V

    .line 256
    .line 257
    .line 258
    goto :goto_7

    .line 259
    :cond_b
    :goto_6
    invoke-static {v6}, LC9/G;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 260
    .line 261
    .line 262
    invoke-static {v6}, LC9/G;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)J

    .line 263
    .line 264
    .line 265
    move-result-wide v7

    .line 266
    new-instance v9, Ljava/lang/Long;

    .line 267
    .line 268
    invoke-direct {v9, v7, v8}, Ljava/lang/Long;-><init>(J)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 272
    .line 273
    .line 274
    move-result-object v7

    .line 275
    if-eqz v7, :cond_c

    .line 276
    .line 277
    invoke-virtual {v7, v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setDurationInMillis(Ljava/lang/Long;)V

    .line 278
    .line 279
    .line 280
    :cond_c
    invoke-static {v6}, LC9/G;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 281
    .line 282
    .line 283
    move-result v7

    .line 284
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 285
    .line 286
    .line 287
    move-result-object v7

    .line 288
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 289
    .line 290
    .line 291
    move-result-object v6

    .line 292
    if-eqz v6, :cond_d

    .line 293
    .line 294
    invoke-virtual {v6, v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setHasExtendedUrls(Ljava/lang/Boolean;)V

    .line 295
    .line 296
    .line 297
    :cond_d
    :goto_7
    add-int/2addr v5, v4

    .line 298
    goto/16 :goto_1

    .line 299
    .line 300
    :cond_e
    return-object p2

    .line 301
    :cond_f
    return-object p1
.end method

.method private final adjustFeaturedArtistView(Lcom/apple/android/music/mediaapi/models/Playlist;)V
    .locals 8

    .line 1
    const/4 p0, 0x0

    .line 2
    const/4 v0, 0x0

    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    const-string v2, "tracks"

    .line 12
    .line 13
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    new-instance v2, Ljava/util/ArrayList;

    .line 28
    .line 29
    array-length v3, v1

    .line 30
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 31
    .line 32
    .line 33
    array-length v3, v1

    .line 34
    move v4, p0

    .line 35
    :goto_0
    if-ge v4, v3, :cond_2

    .line 36
    .line 37
    aget-object v5, v1, v4

    .line 38
    .line 39
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    instance-of v6, v5, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 44
    .line 45
    if-eqz v6, :cond_0

    .line 46
    .line 47
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_0
    move-object v5, v0

    .line 51
    :goto_1
    if-eqz v5, :cond_1

    .line 52
    .line 53
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getArtistId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    goto :goto_2

    .line 58
    :cond_1
    move-object v5, v0

    .line 59
    :goto_2
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    add-int/lit8 v4, v4, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-static {v2}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    goto :goto_3

    .line 70
    :cond_3
    sget-object v1, Lbi/z;->a:Lbi/z;

    .line 71
    .line 72
    :goto_3
    if-eqz p1, :cond_4

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    const-string v2, "featured-artists"

    .line 81
    .line 82
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    move-object p1, v0

    .line 90
    :goto_4
    if-eqz p1, :cond_5

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    goto :goto_5

    .line 97
    :cond_5
    move-object v2, v0

    .line 98
    :goto_5
    if-eqz v2, :cond_7

    .line 99
    .line 100
    new-instance v3, Ljava/util/ArrayList;

    .line 101
    .line 102
    array-length v4, v2

    .line 103
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 104
    .line 105
    .line 106
    array-length v4, v2

    .line 107
    move v5, p0

    .line 108
    :goto_6
    if-ge v5, v4, :cond_6

    .line 109
    .line 110
    aget-object v6, v2, v5

    .line 111
    .line 112
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    add-int/lit8 v5, v5, 0x1

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_6
    invoke-static {v3}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    goto :goto_7

    .line 127
    :cond_7
    move-object v3, v0

    .line 128
    :goto_7
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 129
    .line 130
    .line 131
    if-eqz v3, :cond_8

    .line 132
    .line 133
    invoke-interface {v3}, Ljava/util/Set;->size()I

    .line 134
    .line 135
    .line 136
    :cond_8
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    if-eqz v4, :cond_9

    .line 141
    .line 142
    if-eqz p1, :cond_f

    .line 143
    .line 144
    new-array p0, p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 145
    .line 146
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :cond_9
    if-eqz v3, :cond_a

    .line 151
    .line 152
    check-cast v3, Ljava/lang/Iterable;

    .line 153
    .line 154
    check-cast v1, Ljava/lang/Iterable;

    .line 155
    .line 156
    invoke-static {v3, v1}, Lbi/v;->F0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    goto :goto_8

    .line 161
    :cond_a
    move-object v1, v0

    .line 162
    :goto_8
    if-eqz v2, :cond_e

    .line 163
    .line 164
    new-instance v0, Ljava/util/ArrayList;

    .line 165
    .line 166
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 167
    .line 168
    .line 169
    array-length v3, v2

    .line 170
    move v4, p0

    .line 171
    :goto_9
    if-ge v4, v3, :cond_d

    .line 172
    .line 173
    aget-object v5, v2, v4

    .line 174
    .line 175
    if-eqz v1, :cond_b

    .line 176
    .line 177
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    invoke-interface {v1, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v6

    .line 185
    const/4 v7, 0x1

    .line 186
    if-ne v6, v7, :cond_b

    .line 187
    .line 188
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    if-eqz v5, :cond_c

    .line 196
    .line 197
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    goto :goto_a

    .line 201
    :cond_b
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    :cond_c
    :goto_a
    add-int/lit8 v4, v4, 0x1

    .line 205
    .line 206
    goto :goto_9

    .line 207
    :cond_d
    new-array p0, p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 208
    .line 209
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    move-object v0, p0

    .line 214
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 215
    .line 216
    :cond_e
    if-eqz p1, :cond_f

    .line 217
    .line 218
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 219
    .line 220
    .line 221
    :cond_f
    return-void
.end method

.method private final adjustLibraryResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->I$1:I

    .line 41
    .line 42
    iget p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->I$0:I

    .line 43
    .line 44
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$2:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    iget-object v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$1:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v6, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 51
    .line 52
    iget-object v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$0:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v7, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 55
    .line 56
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_8

    .line 60
    .line 61
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    .line 65
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_2
    iget p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->I$1:I

    .line 70
    .line 71
    iget p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->I$0:I

    .line 72
    .line 73
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$3:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 76
    .line 77
    iget-object v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$2:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v6, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 80
    .line 81
    iget-object v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$1:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v7, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 84
    .line 85
    iget-object v8, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$0:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v8, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 88
    .line 89
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    move-object p2, v6

    .line 93
    move-object v6, v7

    .line 94
    move-object v7, v8

    .line 95
    goto/16 :goto_5

    .line 96
    .line 97
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    if-eqz p2, :cond_d

    .line 105
    .line 106
    array-length v2, p2

    .line 107
    const/4 v6, 0x0

    .line 108
    :goto_1
    if-ge v6, v2, :cond_d

    .line 109
    .line 110
    aget-object v7, p2, v6

    .line 111
    .line 112
    iget-object v8, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    sget-object v9, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_ALBUM:Lcom/apple/android/music/mediaapi/models/Type;

    .line 122
    .line 123
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v9

    .line 127
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v9

    .line 131
    if-eqz v9, :cond_5

    .line 132
    .line 133
    instance-of v8, v7, Lcom/apple/android/music/mediaapi/models/Album;

    .line 134
    .line 135
    if-eqz v8, :cond_4

    .line 136
    .line 137
    check-cast v7, Lcom/apple/android/music/mediaapi/models/Album;

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_4
    move-object v7, v5

    .line 141
    :goto_2
    invoke-direct {p0, v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustAlbumRelationships(Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 142
    .line 143
    .line 144
    goto/16 :goto_9

    .line 145
    .line 146
    :cond_5
    sget-object v9, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 147
    .line 148
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v9

    .line 156
    if-nez v9, :cond_6

    .line 157
    .line 158
    sget-object v9, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 159
    .line 160
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v9

    .line 164
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v8

    .line 168
    if-eqz v8, :cond_c

    .line 169
    .line 170
    :cond_6
    instance-of v8, v7, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 171
    .line 172
    if-eqz v8, :cond_7

    .line 173
    .line 174
    move-object v9, v7

    .line 175
    check-cast v9, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :cond_7
    move-object v9, v5

    .line 179
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSvQueryResults()Lcom/apple/android/medialibrary/results/l;

    .line 180
    .line 181
    .line 182
    move-result-object v10

    .line 183
    invoke-direct {p0, v9, v10}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustPlaylistRelationships(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/medialibrary/results/l;)V

    .line 184
    .line 185
    .line 186
    if-eqz v8, :cond_8

    .line 187
    .line 188
    move-object v8, v7

    .line 189
    check-cast v8, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 190
    .line 191
    goto :goto_4

    .line 192
    :cond_8
    move-object v8, v5

    .line 193
    :goto_4
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$0:Ljava/lang/Object;

    .line 194
    .line 195
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$1:Ljava/lang/Object;

    .line 196
    .line 197
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$2:Ljava/lang/Object;

    .line 198
    .line 199
    iput-object v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$3:Ljava/lang/Object;

    .line 200
    .line 201
    iput v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->I$0:I

    .line 202
    .line 203
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->I$1:I

    .line 204
    .line 205
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->label:I

    .line 206
    .line 207
    invoke-direct {p0, v8, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustPlaylistViews(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v8

    .line 211
    if-ne v8, v1, :cond_9

    .line 212
    .line 213
    goto :goto_7

    .line 214
    :cond_9
    move-object v11, v7

    .line 215
    move-object v7, p0

    .line 216
    move p0, v2

    .line 217
    move-object v2, v11

    .line 218
    move v11, v6

    .line 219
    move-object v6, p1

    .line 220
    move p1, v11

    .line 221
    :goto_5
    instance-of v8, v2, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 222
    .line 223
    if-eqz v8, :cond_a

    .line 224
    .line 225
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 226
    .line 227
    goto :goto_6

    .line 228
    :cond_a
    move-object v2, v5

    .line 229
    :goto_6
    iput-object v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$0:Ljava/lang/Object;

    .line 230
    .line 231
    iput-object v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$1:Ljava/lang/Object;

    .line 232
    .line 233
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$2:Ljava/lang/Object;

    .line 234
    .line 235
    iput-object v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->L$3:Ljava/lang/Object;

    .line 236
    .line 237
    iput p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->I$0:I

    .line 238
    .line 239
    iput p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->I$1:I

    .line 240
    .line 241
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustLibraryResponse$1;->label:I

    .line 242
    .line 243
    invoke-direct {v7, v2, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustPlaylistItemsAssociations(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v2

    .line 247
    if-ne v2, v1, :cond_b

    .line 248
    .line 249
    :goto_7
    return-object v1

    .line 250
    :cond_b
    move-object v2, p2

    .line 251
    :goto_8
    move-object p2, v6

    .line 252
    move v6, p1

    .line 253
    move-object p1, p2

    .line 254
    move-object p2, v2

    .line 255
    move v2, p0

    .line 256
    move-object p0, v7

    .line 257
    :cond_c
    :goto_9
    add-int/2addr v6, v4

    .line 258
    goto/16 :goto_1

    .line 259
    .line 260
    :cond_d
    return-object p1
.end method

.method private final adjustMergedResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->I$1:I

    .line 37
    .line 38
    iget p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->I$0:I

    .line 39
    .line 40
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->L$3:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    iget-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->L$2:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v4, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    iget-object v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->L$1:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 51
    .line 52
    iget-object v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->L$0:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 55
    .line 56
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_3

    .line 60
    .line 61
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    .line 65
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    if-eqz p1, :cond_a

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-eqz p2, :cond_a

    .line 79
    .line 80
    array-length v2, p2

    .line 81
    const/4 v4, 0x0

    .line 82
    move-object v9, p1

    .line 83
    move-object p1, p0

    .line 84
    move p0, v2

    .line 85
    move-object v2, p2

    .line 86
    move-object p2, v9

    .line 87
    :goto_1
    if-ge v4, p0, :cond_9

    .line 88
    .line 89
    aget-object v5, v2, v4

    .line 90
    .line 91
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    sget-object v7, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 99
    .line 100
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    const/4 v8, 0x0

    .line 109
    if-eqz v7, :cond_5

    .line 110
    .line 111
    instance-of v6, v5, Lcom/apple/android/music/mediaapi/models/Album;

    .line 112
    .line 113
    if-eqz v6, :cond_3

    .line 114
    .line 115
    move-object v7, v5

    .line 116
    check-cast v7, Lcom/apple/android/music/mediaapi/models/Album;

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_3
    move-object v7, v8

    .line 120
    :goto_2
    invoke-direct {p1, v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustAlbumLibraryAttributes(Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 121
    .line 122
    .line 123
    if-eqz v6, :cond_4

    .line 124
    .line 125
    move-object v8, v5

    .line 126
    check-cast v8, Lcom/apple/android/music/mediaapi/models/Album;

    .line 127
    .line 128
    :cond_4
    invoke-direct {p1, v8}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustAlbumRelationships(Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 129
    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_5
    sget-object v7, Lcom/apple/android/music/mediaapi/models/Type;->PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 133
    .line 134
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-eqz v6, :cond_8

    .line 143
    .line 144
    instance-of v6, v5, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 145
    .line 146
    if-eqz v6, :cond_6

    .line 147
    .line 148
    move-object v8, v5

    .line 149
    check-cast v8, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 150
    .line 151
    :cond_6
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->L$0:Ljava/lang/Object;

    .line 152
    .line 153
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->L$1:Ljava/lang/Object;

    .line 154
    .line 155
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->L$2:Ljava/lang/Object;

    .line 156
    .line 157
    iput-object v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->L$3:Ljava/lang/Object;

    .line 158
    .line 159
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->I$0:I

    .line 160
    .line 161
    iput p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->I$1:I

    .line 162
    .line 163
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustMergedResponse$1;->label:I

    .line 164
    .line 165
    invoke-direct {p1, v8, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustPlaylistTracksIfNeeded(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    if-ne v6, v1, :cond_7

    .line 170
    .line 171
    return-object v1

    .line 172
    :cond_7
    move-object v6, p1

    .line 173
    move p1, v4

    .line 174
    move-object v4, v2

    .line 175
    move-object v2, v5

    .line 176
    move-object v5, p2

    .line 177
    :goto_3
    const-string p2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist"

    .line 178
    .line 179
    invoke-static {v2, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 183
    .line 184
    invoke-direct {v6, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustPlaylistViewsIfNeeded(Lcom/apple/android/music/mediaapi/models/Playlist;)V

    .line 185
    .line 186
    .line 187
    move-object v2, v4

    .line 188
    move-object p2, v5

    .line 189
    move v4, p1

    .line 190
    move-object p1, v6

    .line 191
    :cond_8
    :goto_4
    add-int/2addr v4, v3

    .line 192
    goto :goto_1

    .line 193
    :cond_9
    return-object p2

    .line 194
    :cond_a
    return-object p1
.end method

.method private final adjustPlaylistItemsAssociations(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Playlist;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const-string v4, "tracks"

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x0

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;->L$2:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 43
    .line 44
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;->L$1:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;->L$0:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 51
    .line 52
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    move-object v12, p2

    .line 56
    move-object p2, p0

    .line 57
    move-object p0, v0

    .line 58
    move-object v0, v12

    .line 59
    goto/16 :goto_a

    .line 60
    .line 61
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 64
    .line 65
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-eqz p2, :cond_3

    .line 79
    .line 80
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    if-eqz p2, :cond_3

    .line 85
    .line 86
    const-string v2, "Friends Mix"

    .line 87
    .line 88
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    move p2, v5

    .line 94
    :goto_1
    if-eqz p1, :cond_4

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    goto :goto_2

    .line 101
    :cond_4
    move-object v2, v6

    .line 102
    :goto_2
    instance-of v7, v2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 103
    .line 104
    if-eqz v7, :cond_5

    .line 105
    .line 106
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_5
    move-object v2, v6

    .line 110
    :goto_3
    if-eqz v2, :cond_6

    .line 111
    .line 112
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    goto :goto_4

    .line 117
    :cond_6
    move v2, v5

    .line 118
    :goto_4
    if-eqz p1, :cond_7

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    :cond_7
    if-eqz p1, :cond_8

    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    if-eqz v7, :cond_8

    .line 130
    .line 131
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    :cond_8
    if-nez p2, :cond_9

    .line 135
    .line 136
    if-eqz v2, :cond_31

    .line 137
    .line 138
    :cond_9
    if-eqz p1, :cond_a

    .line 139
    .line 140
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    if-eqz p2, :cond_a

    .line 145
    .line 146
    invoke-interface {p2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 151
    .line 152
    goto :goto_5

    .line 153
    :cond_a
    move-object p2, v6

    .line 154
    :goto_5
    if-eqz p2, :cond_f

    .line 155
    .line 156
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    if-eqz v2, :cond_f

    .line 161
    .line 162
    array-length v7, v2

    .line 163
    move v8, v5

    .line 164
    :goto_6
    if-ge v8, v7, :cond_f

    .line 165
    .line 166
    aget-object v9, v2, v8

    .line 167
    .line 168
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 169
    .line 170
    .line 171
    move-result-object v10

    .line 172
    instance-of v11, v10, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 173
    .line 174
    if-eqz v11, :cond_b

    .line 175
    .line 176
    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_b
    move-object v10, v6

    .line 180
    :goto_7
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 181
    .line 182
    .line 183
    move-result-object v9

    .line 184
    if-eqz v9, :cond_c

    .line 185
    .line 186
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    :cond_c
    if-eqz v10, :cond_d

    .line 190
    .line 191
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPositionInPlaylist()I

    .line 192
    .line 193
    .line 194
    move-result v9

    .line 195
    new-instance v11, Ljava/lang/Integer;

    .line 196
    .line 197
    invoke-direct {v11, v9}, Ljava/lang/Integer;-><init>(I)V

    .line 198
    .line 199
    .line 200
    :cond_d
    if-eqz v10, :cond_e

    .line 201
    .line 202
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPlaylistItemPersistentId()Ljava/lang/Long;

    .line 203
    .line 204
    .line 205
    :cond_e
    add-int/lit8 v8, v8, 0x1

    .line 206
    .line 207
    goto :goto_6

    .line 208
    :cond_f
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    if-eqz v2, :cond_12

    .line 213
    .line 214
    invoke-static {p1}, LC9/G;->u(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    if-eqz v7, :cond_10

    .line 219
    .line 220
    invoke-static {v7}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    check-cast v7, LM6/d;

    .line 225
    .line 226
    goto :goto_8

    .line 227
    :cond_10
    move-object v7, v6

    .line 228
    :goto_8
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 229
    .line 230
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 231
    .line 232
    .line 233
    move-result v8

    .line 234
    if-eqz v8, :cond_11

    .line 235
    .line 236
    new-instance v8, LN6/f$a;

    .line 237
    .line 238
    invoke-direct {v8}, LN6/f$a;-><init>()V

    .line 239
    .line 240
    .line 241
    new-instance v9, LN6/f;

    .line 242
    .line 243
    invoke-direct {v9, v8}, LN6/f;-><init>(LN6/f$a;)V

    .line 244
    .line 245
    .line 246
    new-instance v8, Ljava/util/ArrayList;

    .line 247
    .line 248
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    invoke-virtual {v9, v8}, LN6/h;->l(Ljava/util/List;)V

    .line 255
    .line 256
    .line 257
    sget-object v7, LN6/h$b;->REACTIONS_FROM_PLAYLIST:LN6/h$b;

    .line 258
    .line 259
    iput-object v7, v9, LN6/h;->o:LN6/h$b;

    .line 260
    .line 261
    iget-object v7, v2, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 262
    .line 263
    iget-object v8, v2, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 264
    .line 265
    iget-object v10, v2, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 266
    .line 267
    invoke-static {v7, v9, v8, v2, v10}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    goto :goto_9

    .line 272
    :cond_11
    new-instance v7, LA6/b;

    .line 273
    .line 274
    new-instance v8, Ljava/lang/StringBuilder;

    .line 275
    .line 276
    const-string v9, "queryItemsFromPlaylist error, state = "

    .line 277
    .line 278
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    iget-object v2, v2, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 282
    .line 283
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    invoke-direct {v7, v2}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    invoke-static {v7}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    goto :goto_9

    .line 298
    :cond_12
    move-object v2, v6

    .line 299
    :goto_9
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/fragment/m0;

    .line 300
    .line 301
    const/4 v8, 0x1

    .line 302
    invoke-direct {v7, p0, v8}, Lcom/apple/android/music/collection/mediaapi/fragment/m0;-><init>(Ljava/lang/Object;I)V

    .line 303
    .line 304
    .line 305
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;->L$0:Ljava/lang/Object;

    .line 306
    .line 307
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;->L$1:Ljava/lang/Object;

    .line 308
    .line 309
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;->L$2:Ljava/lang/Object;

    .line 310
    .line 311
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistItemsAssociations$1;->label:I

    .line 312
    .line 313
    invoke-static {v2, v7, v0}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    if-ne v0, v1, :cond_13

    .line 318
    .line 319
    return-object v1

    .line 320
    :cond_13
    :goto_a
    check-cast v0, Lcom/apple/android/medialibrary/results/l;

    .line 321
    .line 322
    if-nez v0, :cond_14

    .line 323
    .line 324
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 325
    .line 326
    return-object p0

    .line 327
    :cond_14
    const/4 v1, 0x6

    .line 328
    :try_start_0
    invoke-static {v0, v5, v6, v1}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 329
    .line 330
    .line 331
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 332
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 333
    .line 334
    .line 335
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 336
    .line 337
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 338
    .line 339
    .line 340
    if-eqz p1, :cond_15

    .line 341
    .line 342
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 343
    .line 344
    .line 345
    move-result-object v2

    .line 346
    if-eqz v2, :cond_15

    .line 347
    .line 348
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 353
    .line 354
    goto :goto_b

    .line 355
    :cond_15
    move-object v2, v6

    .line 356
    :goto_b
    if-eqz v2, :cond_16

    .line 357
    .line 358
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 359
    .line 360
    .line 361
    move-result-object v2

    .line 362
    goto :goto_c

    .line 363
    :cond_16
    move-object v2, v6

    .line 364
    :goto_c
    if-eqz v2, :cond_19

    .line 365
    .line 366
    array-length v3, v2

    .line 367
    move v4, v5

    .line 368
    move v7, v4

    .line 369
    :goto_d
    if-ge v4, v3, :cond_19

    .line 370
    .line 371
    aget-object v8, v2, v4

    .line 372
    .line 373
    add-int/lit8 v9, v7, 0x1

    .line 374
    .line 375
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 376
    .line 377
    .line 378
    move-result-object v8

    .line 379
    instance-of v10, v8, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 380
    .line 381
    if-eqz v10, :cond_17

    .line 382
    .line 383
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 384
    .line 385
    goto :goto_e

    .line 386
    :cond_17
    move-object v8, v6

    .line 387
    :goto_e
    if-eqz v8, :cond_18

    .line 388
    .line 389
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPlaylistItemPersistentId()Ljava/lang/Long;

    .line 390
    .line 391
    .line 392
    move-result-object v10

    .line 393
    if-eqz v10, :cond_18

    .line 394
    .line 395
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 396
    .line 397
    .line 398
    move-result-object v7

    .line 399
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPlaylistItemPersistentId()Ljava/lang/Long;

    .line 400
    .line 401
    .line 402
    move-result-object v8

    .line 403
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 404
    .line 405
    .line 406
    invoke-interface {v0, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    :cond_18
    add-int/lit8 v4, v4, 0x1

    .line 410
    .line 411
    move v7, v9

    .line 412
    goto :goto_d

    .line 413
    :cond_19
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 414
    .line 415
    if-eqz p1, :cond_1a

    .line 416
    .line 417
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    :cond_1a
    if-eqz p1, :cond_1b

    .line 421
    .line 422
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 423
    .line 424
    .line 425
    move-result-object p0

    .line 426
    if-eqz p0, :cond_1b

    .line 427
    .line 428
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    :cond_1b
    if-eqz v1, :cond_1c

    .line 432
    .line 433
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 434
    .line 435
    .line 436
    move-result-object p0

    .line 437
    if-eqz p0, :cond_1c

    .line 438
    .line 439
    array-length p0, p0

    .line 440
    new-instance p1, Ljava/lang/Integer;

    .line 441
    .line 442
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 443
    .line 444
    .line 445
    :cond_1c
    if-eqz v1, :cond_31

    .line 446
    .line 447
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 448
    .line 449
    .line 450
    move-result-object p0

    .line 451
    if-eqz p0, :cond_31

    .line 452
    .line 453
    array-length p1, p0

    .line 454
    move v1, v5

    .line 455
    :goto_f
    if-ge v1, p1, :cond_31

    .line 456
    .line 457
    aget-object v2, p0, v1

    .line 458
    .line 459
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 460
    .line 461
    .line 462
    move-result-object v3

    .line 463
    instance-of v4, v3, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;

    .line 464
    .line 465
    if-eqz v4, :cond_1d

    .line 466
    .line 467
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;

    .line 468
    .line 469
    goto :goto_10

    .line 470
    :cond_1d
    move-object v3, v6

    .line 471
    :goto_10
    if-eqz v3, :cond_1e

    .line 472
    .line 473
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->getPlaylistItemPersistentId()J

    .line 474
    .line 475
    .line 476
    move-result-wide v7

    .line 477
    new-instance v4, Ljava/lang/Long;

    .line 478
    .line 479
    invoke-direct {v4, v7, v8}, Ljava/lang/Long;-><init>(J)V

    .line 480
    .line 481
    .line 482
    goto :goto_11

    .line 483
    :cond_1e
    move-object v4, v6

    .line 484
    :goto_11
    invoke-virtual {v0, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v4

    .line 488
    check-cast v4, Ljava/lang/Integer;

    .line 489
    .line 490
    if-eqz v4, :cond_1f

    .line 491
    .line 492
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 493
    .line 494
    .line 495
    move-result v4

    .line 496
    goto :goto_12

    .line 497
    :cond_1f
    const/4 v4, -0x1

    .line 498
    :goto_12
    if-eqz p2, :cond_20

    .line 499
    .line 500
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 501
    .line 502
    .line 503
    move-result-object v7

    .line 504
    if-eqz v7, :cond_20

    .line 505
    .line 506
    invoke-static {v4, v7}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object v4

    .line 510
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 511
    .line 512
    goto :goto_13

    .line 513
    :cond_20
    move-object v4, v6

    .line 514
    :goto_13
    if-eqz v4, :cond_2d

    .line 515
    .line 516
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 517
    .line 518
    .line 519
    move-result-object v7

    .line 520
    if-eqz v7, :cond_21

    .line 521
    .line 522
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 523
    .line 524
    .line 525
    move-result-object v7

    .line 526
    goto :goto_14

    .line 527
    :cond_21
    move-object v7, v6

    .line 528
    :goto_14
    if-nez v7, :cond_22

    .line 529
    .line 530
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 531
    .line 532
    .line 533
    move-result-object v7

    .line 534
    if-eqz v7, :cond_22

    .line 535
    .line 536
    sget-object v8, Lbi/y;->a:Lbi/y;

    .line 537
    .line 538
    invoke-virtual {v7, v8}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->setAssociations(Ljava/util/Map;)V

    .line 539
    .line 540
    .line 541
    :cond_22
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 542
    .line 543
    .line 544
    move-result-object v7

    .line 545
    const-string v8, "reactions"

    .line 546
    .line 547
    if-eqz v7, :cond_23

    .line 548
    .line 549
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 550
    .line 551
    .line 552
    move-result-object v7

    .line 553
    if-eqz v7, :cond_23

    .line 554
    .line 555
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v7

    .line 559
    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 560
    .line 561
    goto :goto_15

    .line 562
    :cond_23
    move-object v7, v6

    .line 563
    :goto_15
    if-nez v7, :cond_25

    .line 564
    .line 565
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 566
    .line 567
    .line 568
    move-result-object v7

    .line 569
    if-eqz v7, :cond_24

    .line 570
    .line 571
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 572
    .line 573
    .line 574
    move-result-object v7

    .line 575
    if-eqz v7, :cond_24

    .line 576
    .line 577
    invoke-static {v7}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 578
    .line 579
    .line 580
    move-result-object v7

    .line 581
    goto :goto_16

    .line 582
    :cond_24
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 583
    .line 584
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 585
    .line 586
    .line 587
    :goto_16
    new-instance v9, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 588
    .line 589
    const/4 v10, 0x3

    .line 590
    invoke-direct {v9, v6, v6, v10, v6}, Lcom/apple/android/music/mediaapi/models/internals/Association;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILkotlin/jvm/internal/g;)V

    .line 591
    .line 592
    .line 593
    invoke-interface {v7, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 597
    .line 598
    .line 599
    move-result-object v9

    .line 600
    if-eqz v9, :cond_25

    .line 601
    .line 602
    invoke-virtual {v9, v7}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->setAssociations(Ljava/util/Map;)V

    .line 603
    .line 604
    .line 605
    :cond_25
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 606
    .line 607
    .line 608
    move-result-object v7

    .line 609
    if-eqz v7, :cond_26

    .line 610
    .line 611
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 612
    .line 613
    .line 614
    move-result-object v7

    .line 615
    if-eqz v7, :cond_26

    .line 616
    .line 617
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 618
    .line 619
    .line 620
    move-result-object v7

    .line 621
    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 622
    .line 623
    if-eqz v7, :cond_26

    .line 624
    .line 625
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Association;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 626
    .line 627
    .line 628
    move-result-object v7

    .line 629
    if-eqz v7, :cond_26

    .line 630
    .line 631
    invoke-static {v7}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 632
    .line 633
    .line 634
    move-result-object v7

    .line 635
    goto :goto_17

    .line 636
    :cond_26
    new-instance v7, Ljava/util/ArrayList;

    .line 637
    .line 638
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 639
    .line 640
    .line 641
    :goto_17
    invoke-interface {v7, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 642
    .line 643
    .line 644
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 645
    .line 646
    .line 647
    move-result-object v9

    .line 648
    if-eqz v9, :cond_27

    .line 649
    .line 650
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getAssociations()Ljava/util/Map;

    .line 651
    .line 652
    .line 653
    move-result-object v9

    .line 654
    if-eqz v9, :cond_27

    .line 655
    .line 656
    invoke-interface {v9, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 657
    .line 658
    .line 659
    move-result-object v8

    .line 660
    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/Association;

    .line 661
    .line 662
    if-eqz v8, :cond_27

    .line 663
    .line 664
    new-array v9, v5, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 665
    .line 666
    invoke-interface {v7, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v9

    .line 670
    check-cast v9, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 671
    .line 672
    invoke-virtual {v8, v9}, Lcom/apple/android/music/mediaapi/models/internals/Association;->setEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 673
    .line 674
    .line 675
    :cond_27
    if-eqz v3, :cond_28

    .line 676
    .line 677
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->getPlaylistItemPersistentId()J

    .line 678
    .line 679
    .line 680
    move-result-wide v8

    .line 681
    new-instance v10, Ljava/lang/Long;

    .line 682
    .line 683
    invoke-direct {v10, v8, v9}, Ljava/lang/Long;-><init>(J)V

    .line 684
    .line 685
    .line 686
    :cond_28
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 687
    .line 688
    .line 689
    move-result-object v4

    .line 690
    if-eqz v4, :cond_29

    .line 691
    .line 692
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    :cond_29
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 696
    .line 697
    .line 698
    move-result-object v4

    .line 699
    if-eqz v4, :cond_2a

    .line 700
    .line 701
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 702
    .line 703
    .line 704
    :cond_2a
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 705
    .line 706
    .line 707
    move-result-object v2

    .line 708
    if-eqz v2, :cond_2b

    .line 709
    .line 710
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 711
    .line 712
    .line 713
    :cond_2b
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 714
    .line 715
    .line 716
    if-eqz v3, :cond_2c

    .line 717
    .line 718
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->getPlaylistItemPersistentId()J

    .line 719
    .line 720
    .line 721
    move-result-wide v7

    .line 722
    new-instance v2, Ljava/lang/Long;

    .line 723
    .line 724
    invoke-direct {v2, v7, v8}, Ljava/lang/Long;-><init>(J)V

    .line 725
    .line 726
    .line 727
    :cond_2c
    if-eqz v3, :cond_30

    .line 728
    .line 729
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->getPersonArtworkURL()Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    goto :goto_18

    .line 733
    :cond_2d
    if-eqz v3, :cond_2e

    .line 734
    .line 735
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->getPlaylistItemPersistentId()J

    .line 736
    .line 737
    .line 738
    move-result-wide v3

    .line 739
    new-instance v7, Ljava/lang/Long;

    .line 740
    .line 741
    invoke-direct {v7, v3, v4}, Ljava/lang/Long;-><init>(J)V

    .line 742
    .line 743
    .line 744
    :cond_2e
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 745
    .line 746
    .line 747
    move-result-object v3

    .line 748
    if-eqz v3, :cond_2f

    .line 749
    .line 750
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 751
    .line 752
    .line 753
    :cond_2f
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 754
    .line 755
    .line 756
    move-result-object v2

    .line 757
    if-eqz v2, :cond_30

    .line 758
    .line 759
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 760
    .line 761
    .line 762
    :cond_30
    :goto_18
    add-int/lit8 v1, v1, 0x1

    .line 763
    .line 764
    goto/16 :goto_f

    .line 765
    .line 766
    :cond_31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 767
    .line 768
    return-object p0

    .line 769
    :catchall_0
    move-exception p0

    .line 770
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 771
    .line 772
    .line 773
    throw p0
.end method

.method private static final adjustPlaylistItemsAssociations$lambda$16(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method private final adjustPlaylistRelationships(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/medialibrary/results/l;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-nez v0, :cond_2

    .line 16
    .line 17
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->addTrackCountToPlaylistIfNeeded(Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/medialibrary/results/l;)V

    .line 18
    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackCount()Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    :cond_1
    if-eqz p2, :cond_2

    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method private final adjustPlaylistTracksIfNeeded(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Playlist;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Ljava/util/List;

    .line 39
    .line 40
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 43
    .line 44
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    move-object v7, p0

    .line 48
    move-object p0, p1

    .line 49
    goto/16 :goto_4

    .line 50
    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 63
    .line 64
    .line 65
    move-result-wide v4

    .line 66
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    if-eqz p2, :cond_3

    .line 71
    .line 72
    check-cast p2, Lcom/apple/android/medialibrary/library/a;

    .line 73
    .line 74
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    const/4 p2, 0x0

    .line 80
    :goto_1
    if-eqz p2, :cond_9

    .line 81
    .line 82
    const/4 p2, 0x0

    .line 83
    if-eqz p1, :cond_4

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    goto :goto_2

    .line 90
    :cond_4
    move-object v2, p2

    .line 91
    :goto_2
    if-nez v2, :cond_9

    .line 92
    .line 93
    if-eqz p1, :cond_5

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    if-eqz v2, :cond_5

    .line 100
    .line 101
    const-string v6, "tracks"

    .line 102
    .line 103
    invoke-interface {v2, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 108
    .line 109
    move-object v8, v2

    .line 110
    goto :goto_3

    .line 111
    :cond_5
    move-object v8, p2

    .line 112
    :goto_3
    if-eqz v8, :cond_6

    .line 113
    .line 114
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    :cond_6
    invoke-static {p2}, LC9/G;->v([Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 123
    .line 124
    .line 125
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 126
    .line 127
    .line 128
    move-result p2

    .line 129
    if-nez p2, :cond_9

    .line 130
    .line 131
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 132
    .line 133
    sget-object p2, LXj/b;->b:LXj/b;

    .line 134
    .line 135
    new-instance v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2;

    .line 136
    .line 137
    const/4 v11, 0x0

    .line 138
    move-object v10, p0

    .line 139
    move-object v9, p1

    .line 140
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$2;-><init>(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 141
    .line 142
    .line 143
    iput-object v10, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;->L$0:Ljava/lang/Object;

    .line 144
    .line 145
    iput-object v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;->L$1:Ljava/lang/Object;

    .line 146
    .line 147
    iput-wide v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;->J$0:J

    .line 148
    .line 149
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistTracksIfNeeded$1;->label:I

    .line 150
    .line 151
    invoke-static {p2, v6, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    if-ne p0, v1, :cond_7

    .line 156
    .line 157
    return-object v1

    .line 158
    :cond_7
    move-object p0, v10

    .line 159
    :goto_4
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 160
    .line 161
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 162
    .line 163
    .line 164
    check-cast v7, Ljava/lang/Iterable;

    .line 165
    .line 166
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    :cond_8
    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    if-eqz p1, :cond_9

    .line 175
    .line 176
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    check-cast p1, LM6/d;

    .line 181
    .line 182
    if-eqz p1, :cond_8

    .line 183
    .line 184
    invoke-virtual {p1}, LM6/d;->d()V

    .line 185
    .line 186
    .line 187
    goto :goto_5

    .line 188
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    .line 190
    return-object p0
.end method

.method private final adjustPlaylistViews(Lcom/apple/android/music/mediaapi/models/Playlist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 38
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Playlist;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;

    .line 13
    .line 14
    iget v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;->label:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;->label:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;

    .line 27
    .line 28
    invoke-direct {v3, v1, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;->label:I

    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v7, 0x1

    .line 39
    const/4 v8, 0x0

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    if-ne v5, v7, :cond_1

    .line 43
    .line 44
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;->L$2:Ljava/lang/Object;

    .line 45
    .line 46
    move-object v1, v0

    .line 47
    check-cast v1, LM6/d;

    .line 48
    .line 49
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;->L$1:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 52
    .line 53
    iget-object v3, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;->L$0:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 56
    .line 57
    :try_start_0
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    .line 60
    move-object/from16 v37, v2

    .line 61
    .line 62
    move-object v2, v1

    .line 63
    move-object v1, v3

    .line 64
    move-object/from16 v3, v37

    .line 65
    .line 66
    goto/16 :goto_8

    .line 67
    .line 68
    :catch_0
    move-exception v0

    .line 69
    move-object v2, v1

    .line 70
    move-object v1, v3

    .line 71
    goto/16 :goto_15

    .line 72
    .line 73
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 74
    .line 75
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 76
    .line 77
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw v0

    .line 81
    :cond_2
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    goto :goto_1

    .line 91
    :cond_3
    move-object v2, v6

    .line 92
    :goto_1
    instance-of v5, v2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 93
    .line 94
    if-eqz v5, :cond_4

    .line 95
    .line 96
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_4
    move-object v2, v6

    .line 100
    :goto_2
    if-eqz v2, :cond_5

    .line 101
    .line 102
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    goto :goto_3

    .line 107
    :cond_5
    move v2, v8

    .line 108
    :goto_3
    if-eqz v0, :cond_6

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    goto :goto_4

    .line 115
    :cond_6
    move-object v5, v6

    .line 116
    :goto_4
    instance-of v9, v5, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 117
    .line 118
    if-eqz v9, :cond_7

    .line 119
    .line 120
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 121
    .line 122
    goto :goto_5

    .line 123
    :cond_7
    move-object v5, v6

    .line 124
    :goto_5
    if-eqz v5, :cond_8

    .line 125
    .line 126
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getContainerCollaboratorStatus()I

    .line 127
    .line 128
    .line 129
    :cond_8
    if-eqz v0, :cond_9

    .line 130
    .line 131
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    :cond_9
    if-eqz v0, :cond_a

    .line 135
    .line 136
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    if-eqz v5, :cond_a

    .line 141
    .line 142
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    :cond_a
    if-eqz v2, :cond_2b

    .line 146
    .line 147
    invoke-static {v0}, LC9/G;->u(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    if-eqz v2, :cond_b

    .line 152
    .line 153
    invoke-static {v2}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    check-cast v2, LM6/d;

    .line 158
    .line 159
    goto :goto_6

    .line 160
    :cond_b
    move-object v2, v6

    .line 161
    :goto_6
    :try_start_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    if-eqz v5, :cond_c

    .line 166
    .line 167
    check-cast v5, Lcom/apple/android/medialibrary/library/a;

    .line 168
    .line 169
    invoke-virtual {v5, v2, v7}, Lcom/apple/android/medialibrary/library/a;->m0(LM6/d;Z)Lzh/m;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    goto :goto_7

    .line 174
    :cond_c
    move-object v5, v6

    .line 175
    :goto_7
    iput-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;->L$0:Ljava/lang/Object;

    .line 176
    .line 177
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;->L$1:Ljava/lang/Object;

    .line 178
    .line 179
    iput-object v2, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;->L$2:Ljava/lang/Object;

    .line 180
    .line 181
    iput v7, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustPlaylistViews$1;->label:I

    .line 182
    .line 183
    invoke-static {v5, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    if-ne v3, v4, :cond_d

    .line 188
    .line 189
    return-object v4

    .line 190
    :cond_d
    :goto_8
    check-cast v3, Lcom/apple/android/medialibrary/results/l;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 191
    .line 192
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    const/4 v4, 0x6

    .line 196
    invoke-static {v3, v8, v6, v4}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    if-eqz v4, :cond_e

    .line 201
    .line 202
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    goto :goto_9

    .line 207
    :cond_e
    move-object v4, v6

    .line 208
    :goto_9
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 209
    .line 210
    .line 211
    if-eqz v2, :cond_f

    .line 212
    .line 213
    invoke-virtual {v2}, LM6/d;->d()V

    .line 214
    .line 215
    .line 216
    :cond_f
    iget-object v1, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 217
    .line 218
    if-eqz v0, :cond_10

    .line 219
    .line 220
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    :cond_10
    if-eqz v0, :cond_11

    .line 224
    .line 225
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    if-eqz v1, :cond_11

    .line 230
    .line 231
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    :cond_11
    if-eqz v4, :cond_12

    .line 235
    .line 236
    array-length v1, v4

    .line 237
    new-instance v2, Ljava/lang/Integer;

    .line 238
    .line 239
    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 240
    .line 241
    .line 242
    :cond_12
    if-eqz v4, :cond_16

    .line 243
    .line 244
    array-length v1, v4

    .line 245
    move v2, v8

    .line 246
    :goto_a
    if-ge v2, v1, :cond_16

    .line 247
    .line 248
    aget-object v3, v4, v2

    .line 249
    .line 250
    instance-of v5, v3, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 251
    .line 252
    if-eqz v5, :cond_13

    .line 253
    .line 254
    check-cast v3, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 255
    .line 256
    goto :goto_b

    .line 257
    :cond_13
    move-object v3, v6

    .line 258
    :goto_b
    if-eqz v3, :cond_14

    .line 259
    .line 260
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    if-eqz v5, :cond_14

    .line 265
    .line 266
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    :cond_14
    if-eqz v3, :cond_15

    .line 270
    .line 271
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    if-eqz v3, :cond_15

    .line 276
    .line 277
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRole()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    :cond_15
    add-int/lit8 v2, v2, 0x1

    .line 281
    .line 282
    goto :goto_a

    .line 283
    :cond_16
    const-string v1, "Pending"

    .line 284
    .line 285
    if-eqz v4, :cond_1a

    .line 286
    .line 287
    array-length v2, v4

    .line 288
    move v3, v8

    .line 289
    :goto_c
    if-ge v3, v2, :cond_19

    .line 290
    .line 291
    aget-object v5, v4, v3

    .line 292
    .line 293
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 294
    .line 295
    .line 296
    move-result-object v5

    .line 297
    if-eqz v5, :cond_17

    .line 298
    .line 299
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRole()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    goto :goto_d

    .line 304
    :cond_17
    move-object v5, v6

    .line 305
    :goto_d
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v5

    .line 309
    if-eqz v5, :cond_18

    .line 310
    .line 311
    move v2, v7

    .line 312
    goto :goto_e

    .line 313
    :cond_18
    add-int/lit8 v3, v3, 0x1

    .line 314
    .line 315
    goto :goto_c

    .line 316
    :cond_19
    move v2, v8

    .line 317
    :goto_e
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    move-object/from16 v25, v2

    .line 322
    .line 323
    goto :goto_f

    .line 324
    :cond_1a
    move-object/from16 v25, v6

    .line 325
    .line 326
    :goto_f
    if-eqz v0, :cond_1b

    .line 327
    .line 328
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    :cond_1b
    if-eqz v0, :cond_1c

    .line 332
    .line 333
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    if-eqz v2, :cond_1c

    .line 338
    .line 339
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    :cond_1c
    if-eqz v4, :cond_20

    .line 343
    .line 344
    new-instance v2, Ljava/util/ArrayList;

    .line 345
    .line 346
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 347
    .line 348
    .line 349
    array-length v3, v4

    .line 350
    move v5, v8

    .line 351
    :goto_10
    if-ge v5, v3, :cond_1f

    .line 352
    .line 353
    aget-object v9, v4, v5

    .line 354
    .line 355
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 356
    .line 357
    .line 358
    move-result-object v10

    .line 359
    if-eqz v10, :cond_1d

    .line 360
    .line 361
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRole()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v10

    .line 365
    goto :goto_11

    .line 366
    :cond_1d
    move-object v10, v6

    .line 367
    :goto_11
    invoke-static {v10, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v10

    .line 371
    if-nez v10, :cond_1e

    .line 372
    .line 373
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    :cond_1e
    add-int/lit8 v5, v5, 0x1

    .line 377
    .line 378
    goto :goto_10

    .line 379
    :cond_1f
    new-array v1, v8, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 380
    .line 381
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    check-cast v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 386
    .line 387
    move-object v15, v1

    .line 388
    goto :goto_12

    .line 389
    :cond_20
    move-object v15, v6

    .line 390
    :goto_12
    if-eqz v0, :cond_21

    .line 391
    .line 392
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    :cond_21
    if-eqz v0, :cond_22

    .line 396
    .line 397
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    if-eqz v1, :cond_22

    .line 402
    .line 403
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    :cond_22
    if-eqz v15, :cond_23

    .line 407
    .line 408
    array-length v1, v15

    .line 409
    new-instance v2, Ljava/lang/Integer;

    .line 410
    .line 411
    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 412
    .line 413
    .line 414
    :cond_23
    const-string v1, "collaborators"

    .line 415
    .line 416
    if-eqz v0, :cond_26

    .line 417
    .line 418
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 419
    .line 420
    .line 421
    move-result-object v2

    .line 422
    if-eqz v2, :cond_26

    .line 423
    .line 424
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 425
    .line 426
    .line 427
    move-result v2

    .line 428
    xor-int/2addr v2, v7

    .line 429
    if-ne v2, v7, :cond_26

    .line 430
    .line 431
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 432
    .line 433
    .line 434
    move-result-object v2

    .line 435
    if-eqz v2, :cond_24

    .line 436
    .line 437
    invoke-static {v2}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    goto :goto_13

    .line 442
    :cond_24
    move-object v2, v6

    .line 443
    :goto_13
    if-eqz v2, :cond_25

    .line 444
    .line 445
    invoke-static {v4, v6}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 446
    .line 447
    .line 448
    move-result-object v16

    .line 449
    new-instance v9, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 450
    .line 451
    const/16 v18, 0x0

    .line 452
    .line 453
    const/16 v19, 0x0

    .line 454
    .line 455
    const/4 v10, 0x0

    .line 456
    const/4 v11, 0x0

    .line 457
    const-string v12, "Collaborators"

    .line 458
    .line 459
    const/4 v13, 0x0

    .line 460
    const/4 v14, 0x0

    .line 461
    const/16 v17, 0x0

    .line 462
    .line 463
    const/16 v20, 0x39b

    .line 464
    .line 465
    const/16 v21, 0x0

    .line 466
    .line 467
    invoke-direct/range {v9 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 468
    .line 469
    .line 470
    invoke-interface {v2, v1, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    :cond_25
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setViews(Ljava/util/Map;)V

    .line 474
    .line 475
    .line 476
    goto :goto_14

    .line 477
    :cond_26
    move-object v2, v15

    .line 478
    invoke-static {v4, v6}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 479
    .line 480
    .line 481
    move-result-object v3

    .line 482
    new-instance v18, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 483
    .line 484
    const/16 v33, 0x0

    .line 485
    .line 486
    const/16 v34, 0x0

    .line 487
    .line 488
    const/4 v10, 0x0

    .line 489
    const/4 v11, 0x0

    .line 490
    const/4 v12, 0x0

    .line 491
    const/4 v13, 0x0

    .line 492
    const/4 v14, 0x0

    .line 493
    const/4 v15, 0x0

    .line 494
    const/16 v16, 0x0

    .line 495
    .line 496
    const/16 v17, 0x0

    .line 497
    .line 498
    move-object/from16 v9, v18

    .line 499
    .line 500
    const/16 v18, 0x0

    .line 501
    .line 502
    const/16 v19, 0x0

    .line 503
    .line 504
    const/16 v20, 0x0

    .line 505
    .line 506
    const/16 v21, 0x0

    .line 507
    .line 508
    const/16 v22, 0x0

    .line 509
    .line 510
    const/16 v23, 0x0

    .line 511
    .line 512
    const/16 v24, 0x0

    .line 513
    .line 514
    const/16 v26, 0x0

    .line 515
    .line 516
    const/16 v27, 0x0

    .line 517
    .line 518
    const/16 v28, 0x0

    .line 519
    .line 520
    const/16 v29, 0x0

    .line 521
    .line 522
    const/16 v30, 0x0

    .line 523
    .line 524
    const/16 v31, 0x0

    .line 525
    .line 526
    const/16 v32, 0x0

    .line 527
    .line 528
    const v35, 0x1ff7fff

    .line 529
    .line 530
    .line 531
    const/16 v36, 0x0

    .line 532
    .line 533
    invoke-direct/range {v9 .. v36}, Lcom/apple/android/music/mediaapi/models/internals/Meta;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 534
    .line 535
    .line 536
    new-instance v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 537
    .line 538
    const-string v12, "Collaborators"

    .line 539
    .line 540
    const/16 v20, 0x29b

    .line 541
    .line 542
    move-object v15, v2

    .line 543
    move-object/from16 v16, v3

    .line 544
    .line 545
    move-object/from16 v18, v9

    .line 546
    .line 547
    move-object v9, v4

    .line 548
    invoke-direct/range {v9 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    .line 549
    .line 550
    .line 551
    new-instance v2, Lkotlin/Pair;

    .line 552
    .line 553
    invoke-direct {v2, v1, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 554
    .line 555
    .line 556
    filled-new-array {v2}, [Lkotlin/Pair;

    .line 557
    .line 558
    .line 559
    move-result-object v1

    .line 560
    invoke-static {v1}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    if-eqz v0, :cond_27

    .line 565
    .line 566
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setViews(Ljava/util/Map;)V

    .line 567
    .line 568
    .line 569
    :cond_27
    :goto_14
    new-instance v9, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 570
    .line 571
    const/16 v33, 0x0

    .line 572
    .line 573
    const/16 v34, 0x0

    .line 574
    .line 575
    const/4 v10, 0x0

    .line 576
    const/4 v11, 0x0

    .line 577
    const/4 v12, 0x0

    .line 578
    const/4 v13, 0x0

    .line 579
    const/4 v14, 0x0

    .line 580
    const/4 v15, 0x0

    .line 581
    const/16 v16, 0x0

    .line 582
    .line 583
    const/16 v17, 0x0

    .line 584
    .line 585
    const/16 v18, 0x0

    .line 586
    .line 587
    const/16 v19, 0x0

    .line 588
    .line 589
    const/16 v20, 0x0

    .line 590
    .line 591
    const/16 v21, 0x0

    .line 592
    .line 593
    const/16 v22, 0x0

    .line 594
    .line 595
    const/16 v23, 0x0

    .line 596
    .line 597
    const/16 v24, 0x0

    .line 598
    .line 599
    const/16 v25, 0x0

    .line 600
    .line 601
    const/16 v26, 0x0

    .line 602
    .line 603
    const/16 v27, 0x0

    .line 604
    .line 605
    const/16 v28, 0x0

    .line 606
    .line 607
    const/16 v29, 0x0

    .line 608
    .line 609
    const/16 v30, 0x0

    .line 610
    .line 611
    const/16 v31, 0x0

    .line 612
    .line 613
    const/16 v32, 0x0

    .line 614
    .line 615
    const v35, 0x1ffffff

    .line 616
    .line 617
    .line 618
    const/16 v36, 0x0

    .line 619
    .line 620
    invoke-direct/range {v9 .. v36}, Lcom/apple/android/music/mediaapi/models/internals/Meta;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 621
    .line 622
    .line 623
    new-instance v1, Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 624
    .line 625
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/models/internals/Views;-><init>()V

    .line 626
    .line 627
    .line 628
    if-eqz v0, :cond_28

    .line 629
    .line 630
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 631
    .line 632
    .line 633
    move-result-object v2

    .line 634
    if-eqz v2, :cond_28

    .line 635
    .line 636
    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 637
    .line 638
    .line 639
    move-result-object v2

    .line 640
    if-eqz v2, :cond_28

    .line 641
    .line 642
    check-cast v2, Ljava/util/Collection;

    .line 643
    .line 644
    new-array v3, v8, [Ljava/lang/String;

    .line 645
    .line 646
    invoke-interface {v2, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v2

    .line 650
    move-object v6, v2

    .line 651
    check-cast v6, [Ljava/lang/String;

    .line 652
    .line 653
    :cond_28
    invoke-virtual {v1, v6}, Lcom/apple/android/music/mediaapi/models/internals/Views;->setOrder([Ljava/lang/String;)V

    .line 654
    .line 655
    .line 656
    invoke-virtual {v9, v1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->setViews(Lcom/apple/android/music/mediaapi/models/internals/Views;)V

    .line 657
    .line 658
    .line 659
    if-eqz v0, :cond_2b

    .line 660
    .line 661
    invoke-virtual {v0, v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V

    .line 662
    .line 663
    .line 664
    goto :goto_16

    .line 665
    :catch_1
    move-exception v0

    .line 666
    :goto_15
    instance-of v3, v0, Ljava/util/concurrent/CancellationException;

    .line 667
    .line 668
    if-nez v3, :cond_2a

    .line 669
    .line 670
    iget-object v0, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 671
    .line 672
    if-eqz v2, :cond_29

    .line 673
    .line 674
    invoke-virtual {v2}, LM6/d;->d()V

    .line 675
    .line 676
    .line 677
    :cond_29
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 678
    .line 679
    return-object v0

    .line 680
    :cond_2a
    throw v0

    .line 681
    :cond_2b
    :goto_16
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 682
    .line 683
    return-object v0
.end method

.method private final adjustPlaylistViewsIfNeeded(Lcom/apple/android/music/mediaapi/models/Playlist;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v1, v0

    .line 10
    :goto_0
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move-object v1, v0

    .line 18
    :goto_1
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move v3, v2

    .line 27
    :goto_2
    if-eqz v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getContainerCollaboratorStatus()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    goto :goto_3

    .line 34
    :cond_3
    move v1, v2

    .line 35
    :goto_3
    sget-object v4, LB6/a;->Host:LB6/a;

    .line 36
    .line 37
    invoke-virtual {v4}, LB6/a;->a()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eq v1, v4, :cond_4

    .line 42
    .line 43
    sget-object v4, LB6/a;->ActiveCollaborator:LB6/a;

    .line 44
    .line 45
    invoke-virtual {v4}, LB6/a;->a()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-ne v1, v4, :cond_5

    .line 50
    .line 51
    :cond_4
    const/4 v2, 0x1

    .line 52
    :cond_5
    if-eqz v3, :cond_7

    .line 53
    .line 54
    if-eqz v2, :cond_7

    .line 55
    .line 56
    if-eqz p1, :cond_6

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-eqz v1, :cond_6

    .line 63
    .line 64
    const-string v0, "featured-artists"

    .line 65
    .line 66
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 71
    .line 72
    :cond_6
    if-eqz v0, :cond_7

    .line 73
    .line 74
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustFeaturedArtistView(Lcom/apple/android/music/mediaapi/models/Playlist;)V

    .line 75
    .line 76
    .line 77
    :cond_7
    return-void
.end method

.method private final adjustQueryCmdLibrarySourceIfNeeded(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LC9/E;->c(Ljava/util/Set;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-nez p0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 v0, 0x2

    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {p0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    const/4 v1, 0x0

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-static {v1, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->adjustLibrarySource()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    :cond_0
    if-eqz p0, :cond_1

    .line 46
    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    filled-new-array {p0}, [Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {p0}, Lbi/L;->t([Ljava/lang/Object;)Ljava/util/Set;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Ljava/lang/Iterable;

    .line 66
    .line 67
    invoke-static {p1, p0}, Lbi/v;->F0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-interface {p0, p1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->setSources(Ljava/util/Set;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    :cond_1
    return-void
.end method

.method private final adjustQueryCmdStatus(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSources()Ljava/util/Set;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v0, p0

    .line 10
    :goto_0
    check-cast v0, Ljava/util/Collection;

    .line 11
    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    if-eqz p1, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSources()Ljava/util/Set;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    :cond_2
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Ljava/lang/Iterable;

    .line 35
    .line 36
    check-cast p0, Ljava/lang/Iterable;

    .line 37
    .line 38
    invoke-static {p0}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/lang/Iterable;

    .line 43
    .line 44
    invoke-static {p2, p0}, Lbi/v;->F0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-interface {p0}, Ljava/util/Set;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_3

    .line 53
    .line 54
    const/4 p0, 0x0

    .line 55
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setQueryCmdStatus(Ljava/lang/Integer;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    :goto_1
    return-void
.end method

.method private final adjustRecommendationModuleIfNeeded(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 50
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    instance-of v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;

    .line 5
    .line 6
    if-eqz v3, :cond_0

    .line 7
    .line 8
    move-object v3, v0

    .line 9
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;

    .line 10
    .line 11
    iget v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->label:I

    .line 12
    .line 13
    const/high16 v5, -0x80000000

    .line 14
    .line 15
    and-int v6, v4, v5

    .line 16
    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    sub-int/2addr v4, v5

    .line 20
    iput v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->label:I

    .line 21
    .line 22
    move-object/from16 v4, p0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;

    .line 26
    .line 27
    move-object/from16 v4, p0

    .line 28
    .line 29
    invoke-direct {v3, v4, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->result:Ljava/lang/Object;

    .line 33
    .line 34
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    iget v6, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->label:I

    .line 37
    .line 38
    const/4 v7, 0x2

    .line 39
    if-eqz v6, :cond_3

    .line 40
    .line 41
    if-eq v6, v2, :cond_2

    .line 42
    .line 43
    if-ne v6, v7, :cond_1

    .line 44
    .line 45
    iget-object v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$6:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v4, Ljava/util/Map;

    .line 48
    .line 49
    iget-object v6, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$5:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v6, Ljava/util/List;

    .line 52
    .line 53
    iget-object v10, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$4:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v10, Ljava/util/Map$Entry;

    .line 56
    .line 57
    iget-object v11, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$3:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v11, Ljava/util/Iterator;

    .line 60
    .line 61
    iget-object v12, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$2:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v12, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 64
    .line 65
    iget-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$1:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v13, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 68
    .line 69
    iget-object v14, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$0:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v14, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 72
    .line 73
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    move v8, v7

    .line 77
    const/4 v2, 0x0

    .line 78
    goto/16 :goto_1a

    .line 79
    .line 80
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 81
    .line 82
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 83
    .line 84
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw v0

    .line 88
    :cond_2
    iget-object v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$8:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v4, Ljava/util/Map;

    .line 91
    .line 92
    iget-object v6, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$7:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v6, Ljava/util/List;

    .line 95
    .line 96
    iget-object v10, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$6:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v10, Ljava/util/Map;

    .line 99
    .line 100
    iget-object v11, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$5:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v11, Ljava/util/List;

    .line 103
    .line 104
    iget-object v12, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$4:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v12, Ljava/util/Map$Entry;

    .line 107
    .line 108
    iget-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$3:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v13, Ljava/util/Iterator;

    .line 111
    .line 112
    iget-object v14, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$2:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v14, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 115
    .line 116
    iget-object v15, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$1:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v15, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 119
    .line 120
    iget-object v7, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$0:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v7, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 123
    .line 124
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    goto/16 :goto_5

    .line 128
    .line 129
    :cond_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_39

    .line 137
    .line 138
    move-object v6, v0

    .line 139
    check-cast v6, Lcom/apple/android/medialibrary/library/a;

    .line 140
    .line 141
    invoke-virtual {v6}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    if-nez v6, :cond_4

    .line 146
    .line 147
    goto/16 :goto_26

    .line 148
    .line 149
    :cond_4
    if-eqz p1, :cond_38

    .line 150
    .line 151
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    if-eqz v6, :cond_38

    .line 156
    .line 157
    invoke-interface {v6}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    move-object v14, v0

    .line 166
    move-object v13, v6

    .line 167
    move-object/from16 v0, p1

    .line 168
    .line 169
    :goto_1
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 170
    .line 171
    .line 172
    move-result v6

    .line 173
    if-eqz v6, :cond_37

    .line 174
    .line 175
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    move-object v12, v6

    .line 180
    check-cast v12, Ljava/util/Map$Entry;

    .line 181
    .line 182
    new-instance v11, Ljava/util/ArrayList;

    .line 183
    .line 184
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 185
    .line 186
    .line 187
    new-instance v10, Ljava/util/LinkedHashMap;

    .line 188
    .line 189
    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    .line 190
    .line 191
    .line 192
    new-instance v6, Ljava/util/ArrayList;

    .line 193
    .line 194
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 195
    .line 196
    .line 197
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 198
    .line 199
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 200
    .line 201
    .line 202
    invoke-interface {v12}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v15

    .line 206
    check-cast v15, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 207
    .line 208
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 209
    .line 210
    .line 211
    move-result-object v15

    .line 212
    if-eqz v15, :cond_9

    .line 213
    .line 214
    array-length v8, v15

    .line 215
    const/4 v1, 0x0

    .line 216
    const/4 v9, 0x0

    .line 217
    :goto_2
    if-ge v9, v8, :cond_8

    .line 218
    .line 219
    move/from16 v19, v2

    .line 220
    .line 221
    aget-object v2, v15, v9

    .line 222
    .line 223
    invoke-static {v2}, LC9/G;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 224
    .line 225
    .line 226
    move-result v20

    .line 227
    if-eqz v20, :cond_6

    .line 228
    .line 229
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 230
    .line 231
    .line 232
    move-result-object v20

    .line 233
    if-nez v20, :cond_6

    .line 234
    .line 235
    move/from16 v20, v8

    .line 236
    .line 237
    invoke-static {v2}, LC9/G;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LM6/d;

    .line 238
    .line 239
    .line 240
    move-result-object v8

    .line 241
    move/from16 p0, v9

    .line 242
    .line 243
    if-eqz v8, :cond_7

    .line 244
    .line 245
    instance-of v9, v2, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 246
    .line 247
    if-eqz v9, :cond_5

    .line 248
    .line 249
    invoke-virtual {v11, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    new-instance v8, Ljava/lang/Integer;

    .line 260
    .line 261
    invoke-direct {v8, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 262
    .line 263
    .line 264
    invoke-interface {v10, v2, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    goto :goto_3

    .line 268
    :cond_5
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    new-instance v8, Ljava/lang/Integer;

    .line 279
    .line 280
    invoke-direct {v8, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 281
    .line 282
    .line 283
    invoke-interface {v7, v2, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    goto :goto_3

    .line 287
    :cond_6
    move/from16 v20, v8

    .line 288
    .line 289
    move/from16 p0, v9

    .line 290
    .line 291
    :cond_7
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 292
    .line 293
    add-int/lit8 v9, p0, 0x1

    .line 294
    .line 295
    move/from16 v2, v19

    .line 296
    .line 297
    move/from16 v8, v20

    .line 298
    .line 299
    goto :goto_2

    .line 300
    :cond_8
    move/from16 v19, v2

    .line 301
    .line 302
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 303
    .line 304
    goto :goto_4

    .line 305
    :cond_9
    move/from16 v19, v2

    .line 306
    .line 307
    :goto_4
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    if-eqz v1, :cond_a

    .line 312
    .line 313
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    if-eqz v1, :cond_a

    .line 318
    .line 319
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    :cond_a
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    invoke-interface {v12}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 333
    .line 334
    .line 335
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 336
    .line 337
    .line 338
    invoke-interface {v12}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 343
    .line 344
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    if-eqz v2, :cond_b

    .line 349
    .line 350
    array-length v2, v2

    .line 351
    new-instance v8, Ljava/lang/Integer;

    .line 352
    .line 353
    invoke-direct {v8, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 354
    .line 355
    .line 356
    :cond_b
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    .line 360
    .line 361
    .line 362
    move-result v1

    .line 363
    if-nez v1, :cond_26

    .line 364
    .line 365
    new-instance v1, LN6/a$b;

    .line 366
    .line 367
    invoke-direct {v1}, LN6/a$b;-><init>()V

    .line 368
    .line 369
    .line 370
    move/from16 v2, v19

    .line 371
    .line 372
    iput-boolean v2, v1, LN6/h$a;->f:Z

    .line 373
    .line 374
    invoke-virtual {v1}, LN6/a$b;->a()LN6/g;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    invoke-interface {v14, v11, v1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->D(Ljava/util/List;LN6/g;)Lzh/m;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    new-instance v2, LS/o1;

    .line 383
    .line 384
    const/4 v8, 0x6

    .line 385
    invoke-direct {v2, v4, v8}, LS/o1;-><init>(Ljava/lang/Object;I)V

    .line 386
    .line 387
    .line 388
    iput-object v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$0:Ljava/lang/Object;

    .line 389
    .line 390
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$1:Ljava/lang/Object;

    .line 391
    .line 392
    iput-object v14, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$2:Ljava/lang/Object;

    .line 393
    .line 394
    iput-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$3:Ljava/lang/Object;

    .line 395
    .line 396
    iput-object v12, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$4:Ljava/lang/Object;

    .line 397
    .line 398
    iput-object v11, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$5:Ljava/lang/Object;

    .line 399
    .line 400
    iput-object v10, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$6:Ljava/lang/Object;

    .line 401
    .line 402
    iput-object v6, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$7:Ljava/lang/Object;

    .line 403
    .line 404
    iput-object v7, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$8:Ljava/lang/Object;

    .line 405
    .line 406
    const/4 v8, 0x1

    .line 407
    iput v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->label:I

    .line 408
    .line 409
    invoke-static {v1, v2, v3}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    if-ne v1, v5, :cond_c

    .line 414
    .line 415
    goto/16 :goto_19

    .line 416
    .line 417
    :cond_c
    move-object v15, v7

    .line 418
    move-object v7, v4

    .line 419
    move-object v4, v15

    .line 420
    move-object v15, v0

    .line 421
    move-object v0, v1

    .line 422
    :goto_5
    check-cast v0, Lcom/apple/android/medialibrary/results/l;

    .line 423
    .line 424
    if-eqz v0, :cond_d

    .line 425
    .line 426
    const/4 v1, 0x0

    .line 427
    const/4 v2, 0x0

    .line 428
    const/4 v8, 0x6

    .line 429
    invoke-static {v0, v1, v2, v8}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    move-object v2, v0

    .line 434
    goto :goto_6

    .line 435
    :cond_d
    const/4 v2, 0x0

    .line 436
    :goto_6
    iget-object v0, v7, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 437
    .line 438
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 439
    .line 440
    .line 441
    if-eqz v2, :cond_e

    .line 442
    .line 443
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    if-eqz v0, :cond_e

    .line 448
    .line 449
    array-length v0, v0

    .line 450
    new-instance v1, Ljava/lang/Integer;

    .line 451
    .line 452
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 453
    .line 454
    .line 455
    :cond_e
    if-eqz v2, :cond_25

    .line 456
    .line 457
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 458
    .line 459
    .line 460
    move-result-object v0

    .line 461
    if-eqz v0, :cond_25

    .line 462
    .line 463
    array-length v1, v0

    .line 464
    const/4 v2, 0x0

    .line 465
    :goto_7
    if-ge v2, v1, :cond_24

    .line 466
    .line 467
    aget-object v8, v0, v2

    .line 468
    .line 469
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 470
    .line 471
    .line 472
    move-result-object v9

    .line 473
    if-eqz v9, :cond_f

    .line 474
    .line 475
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getCloudId()Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v9

    .line 479
    goto :goto_8

    .line 480
    :cond_f
    const/4 v9, 0x0

    .line 481
    :goto_8
    invoke-interface {v10, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v11

    .line 485
    check-cast v11, Ljava/lang/Integer;

    .line 486
    .line 487
    if-eqz v11, :cond_22

    .line 488
    .line 489
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 490
    .line 491
    .line 492
    move-result-object v20

    .line 493
    if-eqz v20, :cond_10

    .line 494
    .line 495
    invoke-virtual/range {v20 .. v20}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getCloudId()Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    :cond_10
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 502
    .line 503
    .line 504
    move-result-object v20

    .line 505
    if-eqz v20, :cond_11

    .line 506
    .line 507
    invoke-virtual/range {v20 .. v20}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getCatalogIds()[Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    :cond_11
    invoke-interface {v12}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v20

    .line 514
    check-cast v20, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 515
    .line 516
    invoke-virtual/range {v20 .. v20}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 517
    .line 518
    .line 519
    move-result-object v20

    .line 520
    if-eqz v20, :cond_12

    .line 521
    .line 522
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 523
    .line 524
    .line 525
    move-result v21

    .line 526
    aget-object v20, v20, v21

    .line 527
    .line 528
    goto :goto_9

    .line 529
    :cond_12
    const/16 v20, 0x0

    .line 530
    .line 531
    :goto_9
    if-eqz v20, :cond_1f

    .line 532
    .line 533
    invoke-virtual/range {v20 .. v20}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 534
    .line 535
    .line 536
    move-result-object v21

    .line 537
    if-eqz v21, :cond_1f

    .line 538
    .line 539
    move-object/from16 p0, v0

    .line 540
    .line 541
    invoke-virtual/range {v21 .. v21}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getCatalogIds()[Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v0

    .line 545
    if-eqz v0, :cond_1e

    .line 546
    .line 547
    array-length v0, v0

    .line 548
    if-nez v0, :cond_13

    .line 549
    .line 550
    const/16 v19, 0x1

    .line 551
    .line 552
    :goto_a
    move/from16 v21, v1

    .line 553
    .line 554
    const/4 v0, 0x1

    .line 555
    goto :goto_b

    .line 556
    :cond_13
    const/16 v19, 0x0

    .line 557
    .line 558
    goto :goto_a

    .line 559
    :goto_b
    xor-int/lit8 v1, v19, 0x1

    .line 560
    .line 561
    if-ne v1, v0, :cond_15

    .line 562
    .line 563
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    if-eqz v0, :cond_14

    .line 568
    .line 569
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getCatalogIds()[Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    goto :goto_c

    .line 574
    :cond_14
    const/4 v0, 0x0

    .line 575
    :goto_c
    if-eqz v0, :cond_16

    .line 576
    .line 577
    array-length v0, v0

    .line 578
    if-nez v0, :cond_15

    .line 579
    .line 580
    goto :goto_e

    .line 581
    :cond_15
    :goto_d
    move/from16 v20, v2

    .line 582
    .line 583
    goto/16 :goto_13

    .line 584
    .line 585
    :cond_16
    :goto_e
    invoke-virtual/range {v20 .. v20}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 586
    .line 587
    .line 588
    move-result-object v0

    .line 589
    if-eqz v0, :cond_17

    .line 590
    .line 591
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getCatalogIds()[Ljava/lang/String;

    .line 592
    .line 593
    .line 594
    move-result-object v0

    .line 595
    goto :goto_f

    .line 596
    :cond_17
    const/4 v0, 0x0

    .line 597
    :goto_f
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 598
    .line 599
    .line 600
    move-result-object v1

    .line 601
    if-eqz v1, :cond_18

    .line 602
    .line 603
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getCatalogIds()[Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object v1

    .line 607
    goto :goto_10

    .line 608
    :cond_18
    const/4 v1, 0x0

    .line 609
    :goto_10
    if-nez v0, :cond_19

    .line 610
    .line 611
    move-object v0, v1

    .line 612
    move/from16 v20, v2

    .line 613
    .line 614
    goto :goto_11

    .line 615
    :cond_19
    move/from16 v20, v2

    .line 616
    .line 617
    if-eqz v1, :cond_1b

    .line 618
    .line 619
    array-length v2, v1

    .line 620
    if-nez v2, :cond_1a

    .line 621
    .line 622
    goto :goto_11

    .line 623
    :cond_1a
    invoke-static {v1, v0}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    move-result-object v0

    .line 627
    check-cast v0, [Ljava/lang/String;

    .line 628
    .line 629
    :cond_1b
    :goto_11
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 630
    .line 631
    .line 632
    move-result-object v1

    .line 633
    if-nez v1, :cond_1c

    .line 634
    .line 635
    new-instance v22, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 636
    .line 637
    const/16 v46, 0x0

    .line 638
    .line 639
    const/16 v47, 0x0

    .line 640
    .line 641
    const/16 v23, 0x0

    .line 642
    .line 643
    const/16 v24, 0x0

    .line 644
    .line 645
    const/16 v25, 0x0

    .line 646
    .line 647
    const/16 v26, 0x0

    .line 648
    .line 649
    const/16 v27, 0x0

    .line 650
    .line 651
    const/16 v28, 0x0

    .line 652
    .line 653
    const/16 v29, 0x0

    .line 654
    .line 655
    const/16 v30, 0x0

    .line 656
    .line 657
    const/16 v31, 0x0

    .line 658
    .line 659
    const/16 v32, 0x0

    .line 660
    .line 661
    const/16 v33, 0x0

    .line 662
    .line 663
    const/16 v34, 0x0

    .line 664
    .line 665
    const/16 v35, 0x0

    .line 666
    .line 667
    const/16 v36, 0x0

    .line 668
    .line 669
    const/16 v37, 0x0

    .line 670
    .line 671
    const/16 v38, 0x0

    .line 672
    .line 673
    const/16 v39, 0x0

    .line 674
    .line 675
    const/16 v40, 0x0

    .line 676
    .line 677
    const/16 v41, 0x0

    .line 678
    .line 679
    const/16 v42, 0x0

    .line 680
    .line 681
    const/16 v43, 0x0

    .line 682
    .line 683
    const/16 v44, 0x0

    .line 684
    .line 685
    const/16 v45, 0x0

    .line 686
    .line 687
    const v48, 0x1ffffff

    .line 688
    .line 689
    .line 690
    const/16 v49, 0x0

    .line 691
    .line 692
    invoke-direct/range {v22 .. v49}, Lcom/apple/android/music/mediaapi/models/internals/Meta;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 693
    .line 694
    .line 695
    move-object/from16 v1, v22

    .line 696
    .line 697
    invoke-virtual {v8, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V

    .line 698
    .line 699
    .line 700
    :cond_1c
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 701
    .line 702
    .line 703
    move-result-object v1

    .line 704
    if-eqz v1, :cond_1d

    .line 705
    .line 706
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->setCatalogIds([Ljava/lang/String;)V

    .line 707
    .line 708
    .line 709
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 710
    .line 711
    :cond_1d
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    if-eqz v0, :cond_20

    .line 716
    .line 717
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getCatalogIds()[Ljava/lang/String;

    .line 718
    .line 719
    .line 720
    goto :goto_13

    .line 721
    :cond_1e
    :goto_12
    move/from16 v21, v1

    .line 722
    .line 723
    goto/16 :goto_d

    .line 724
    .line 725
    :cond_1f
    move-object/from16 p0, v0

    .line 726
    .line 727
    goto :goto_12

    .line 728
    :cond_20
    :goto_13
    invoke-interface {v12}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 729
    .line 730
    .line 731
    move-result-object v0

    .line 732
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 733
    .line 734
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 735
    .line 736
    .line 737
    move-result-object v0

    .line 738
    if-eqz v0, :cond_21

    .line 739
    .line 740
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 741
    .line 742
    .line 743
    move-result v1

    .line 744
    aput-object v8, v0, v1

    .line 745
    .line 746
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 747
    .line 748
    :cond_21
    invoke-static {v10}, Lkotlin/jvm/internal/J;->b(Ljava/lang/Object;)Ljava/util/Map;

    .line 749
    .line 750
    .line 751
    move-result-object v0

    .line 752
    invoke-interface {v0, v9}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 753
    .line 754
    .line 755
    move-result-object v0

    .line 756
    check-cast v0, Ljava/lang/Integer;

    .line 757
    .line 758
    :goto_14
    const/16 v19, 0x1

    .line 759
    .line 760
    goto :goto_16

    .line 761
    :cond_22
    move-object/from16 p0, v0

    .line 762
    .line 763
    move/from16 v21, v1

    .line 764
    .line 765
    move/from16 v20, v2

    .line 766
    .line 767
    iget-object v0, v7, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 768
    .line 769
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 770
    .line 771
    .line 772
    move-result-object v1

    .line 773
    if-eqz v1, :cond_23

    .line 774
    .line 775
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getCloudId()Ljava/lang/String;

    .line 776
    .line 777
    .line 778
    move-result-object v2

    .line 779
    goto :goto_15

    .line 780
    :cond_23
    const/4 v2, 0x0

    .line 781
    :goto_15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 782
    .line 783
    const-string v8, "adjustRecommendationModuleIfNeeded() ALBUMS NOT FOUND uid: "

    .line 784
    .line 785
    invoke-direct {v1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 786
    .line 787
    .line 788
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 789
    .line 790
    .line 791
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 792
    .line 793
    .line 794
    move-result-object v1

    .line 795
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 796
    .line 797
    .line 798
    move-result v0

    .line 799
    invoke-static {v0}, LNj/K;->c(I)V

    .line 800
    .line 801
    .line 802
    goto :goto_14

    .line 803
    :goto_16
    add-int/lit8 v2, v20, 0x1

    .line 804
    .line 805
    move-object/from16 v0, p0

    .line 806
    .line 807
    move/from16 v1, v21

    .line 808
    .line 809
    goto/16 :goto_7

    .line 810
    .line 811
    :cond_24
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 812
    .line 813
    :cond_25
    move-object v11, v13

    .line 814
    move-object v13, v15

    .line 815
    goto :goto_17

    .line 816
    :cond_26
    move-object v11, v7

    .line 817
    move-object v7, v4

    .line 818
    move-object v4, v11

    .line 819
    move-object v11, v13

    .line 820
    move-object v13, v0

    .line 821
    :goto_17
    invoke-interface {v10}, Ljava/util/Map;->isEmpty()Z

    .line 822
    .line 823
    .line 824
    move-result v0

    .line 825
    if-nez v0, :cond_27

    .line 826
    .line 827
    invoke-interface {v10}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 828
    .line 829
    .line 830
    move-result-object v0

    .line 831
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 832
    .line 833
    .line 834
    move-result-object v0

    .line 835
    :goto_18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 836
    .line 837
    .line 838
    move-result v1

    .line 839
    if-eqz v1, :cond_27

    .line 840
    .line 841
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 842
    .line 843
    .line 844
    move-result-object v1

    .line 845
    check-cast v1, Ljava/util/Map$Entry;

    .line 846
    .line 847
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    move-result-object v2

    .line 851
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 852
    .line 853
    .line 854
    move-result-object v1

    .line 855
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 856
    .line 857
    .line 858
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 859
    .line 860
    .line 861
    goto :goto_18

    .line 862
    :cond_27
    move-object v0, v6

    .line 863
    check-cast v0, Ljava/util/Collection;

    .line 864
    .line 865
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 866
    .line 867
    .line 868
    move-result v0

    .line 869
    if-nez v0, :cond_35

    .line 870
    .line 871
    new-instance v0, LN6/i$a;

    .line 872
    .line 873
    invoke-direct {v0}, LN6/i$a;-><init>()V

    .line 874
    .line 875
    .line 876
    const/4 v2, 0x1

    .line 877
    iput-boolean v2, v0, LN6/h$a;->f:Z

    .line 878
    .line 879
    invoke-virtual {v0}, LN6/i$a;->a()LN6/g;

    .line 880
    .line 881
    .line 882
    move-result-object v0

    .line 883
    invoke-interface {v14, v6, v0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->D(Ljava/util/List;LN6/g;)Lzh/m;

    .line 884
    .line 885
    .line 886
    move-result-object v0

    .line 887
    new-instance v1, LR4/n;

    .line 888
    .line 889
    const/4 v2, 0x7

    .line 890
    invoke-direct {v1, v7, v2}, LR4/n;-><init>(Ljava/lang/Object;I)V

    .line 891
    .line 892
    .line 893
    iput-object v7, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$0:Ljava/lang/Object;

    .line 894
    .line 895
    iput-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$1:Ljava/lang/Object;

    .line 896
    .line 897
    iput-object v14, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$2:Ljava/lang/Object;

    .line 898
    .line 899
    iput-object v11, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$3:Ljava/lang/Object;

    .line 900
    .line 901
    iput-object v12, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$4:Ljava/lang/Object;

    .line 902
    .line 903
    iput-object v6, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$5:Ljava/lang/Object;

    .line 904
    .line 905
    iput-object v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$6:Ljava/lang/Object;

    .line 906
    .line 907
    const/4 v2, 0x0

    .line 908
    iput-object v2, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$7:Ljava/lang/Object;

    .line 909
    .line 910
    iput-object v2, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->L$8:Ljava/lang/Object;

    .line 911
    .line 912
    const/4 v8, 0x2

    .line 913
    iput v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$adjustRecommendationModuleIfNeeded$1;->label:I

    .line 914
    .line 915
    invoke-static {v0, v1, v3}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 916
    .line 917
    .line 918
    move-result-object v0

    .line 919
    if-ne v0, v5, :cond_28

    .line 920
    .line 921
    :goto_19
    return-object v5

    .line 922
    :cond_28
    move-object v10, v12

    .line 923
    move-object v12, v14

    .line 924
    move-object v14, v7

    .line 925
    :goto_1a
    check-cast v0, Lcom/apple/android/medialibrary/results/l;

    .line 926
    .line 927
    const/4 v1, 0x0

    .line 928
    const/4 v9, 0x6

    .line 929
    if-eqz v0, :cond_29

    .line 930
    .line 931
    invoke-static {v0, v1, v2, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 932
    .line 933
    .line 934
    move-result-object v0

    .line 935
    goto :goto_1b

    .line 936
    :cond_29
    move-object v0, v2

    .line 937
    :goto_1b
    iget-object v7, v14, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 938
    .line 939
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 940
    .line 941
    .line 942
    if-eqz v0, :cond_2a

    .line 943
    .line 944
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 945
    .line 946
    .line 947
    move-result-object v6

    .line 948
    if-eqz v6, :cond_2a

    .line 949
    .line 950
    array-length v6, v6

    .line 951
    new-instance v7, Ljava/lang/Integer;

    .line 952
    .line 953
    invoke-direct {v7, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 954
    .line 955
    .line 956
    :cond_2a
    if-eqz v0, :cond_34

    .line 957
    .line 958
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 959
    .line 960
    .line 961
    move-result-object v0

    .line 962
    if-eqz v0, :cond_34

    .line 963
    .line 964
    array-length v6, v0

    .line 965
    move v7, v1

    .line 966
    :goto_1c
    if-ge v7, v6, :cond_33

    .line 967
    .line 968
    aget-object v15, v0, v7

    .line 969
    .line 970
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 971
    .line 972
    .line 973
    move-result-object v16

    .line 974
    if-eqz v16, :cond_2b

    .line 975
    .line 976
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getUniversalCloudId()Ljava/lang/String;

    .line 977
    .line 978
    .line 979
    move-result-object v16

    .line 980
    move-object/from16 v1, v16

    .line 981
    .line 982
    goto :goto_1d

    .line 983
    :cond_2b
    move-object v1, v2

    .line 984
    :goto_1d
    invoke-interface {v4, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 985
    .line 986
    .line 987
    move-result-object v17

    .line 988
    check-cast v17, Ljava/lang/Integer;

    .line 989
    .line 990
    if-eqz v17, :cond_31

    .line 991
    .line 992
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 993
    .line 994
    .line 995
    move-result-object v18

    .line 996
    if-eqz v18, :cond_2c

    .line 997
    .line 998
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getUniversalCloudId()Ljava/lang/String;

    .line 999
    .line 1000
    .line 1001
    :cond_2c
    invoke-interface {v10}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v18

    .line 1005
    check-cast v18, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1006
    .line 1007
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v18

    .line 1011
    if-eqz v18, :cond_2d

    .line 1012
    .line 1013
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 1014
    .line 1015
    .line 1016
    move-result v20

    .line 1017
    aget-object v18, v18, v20

    .line 1018
    .line 1019
    goto :goto_1e

    .line 1020
    :cond_2d
    move-object/from16 v18, v2

    .line 1021
    .line 1022
    :goto_1e
    if-eqz v18, :cond_2e

    .line 1023
    .line 1024
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v20

    .line 1028
    goto :goto_1f

    .line 1029
    :cond_2e
    move-object/from16 v20, v2

    .line 1030
    .line 1031
    :goto_1f
    if-eqz v20, :cond_2f

    .line 1032
    .line 1033
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 1034
    .line 1035
    .line 1036
    move-result-object v20

    .line 1037
    if-nez v20, :cond_2f

    .line 1038
    .line 1039
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v2

    .line 1043
    invoke-virtual {v15, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V

    .line 1044
    .line 1045
    .line 1046
    :cond_2f
    invoke-interface {v10}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v2

    .line 1050
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 1051
    .line 1052
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v2

    .line 1056
    if-eqz v2, :cond_30

    .line 1057
    .line 1058
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 1059
    .line 1060
    .line 1061
    move-result v17

    .line 1062
    aput-object v15, v2, v17

    .line 1063
    .line 1064
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1065
    .line 1066
    :cond_30
    invoke-static {v4}, Lkotlin/jvm/internal/J;->b(Ljava/lang/Object;)Ljava/util/Map;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v2

    .line 1070
    invoke-interface {v2, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v1

    .line 1074
    check-cast v1, Ljava/lang/Integer;

    .line 1075
    .line 1076
    :goto_20
    const/16 v19, 0x1

    .line 1077
    .line 1078
    goto :goto_22

    .line 1079
    :cond_31
    iget-object v1, v14, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 1080
    .line 1081
    invoke-virtual {v15}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v2

    .line 1085
    if-eqz v2, :cond_32

    .line 1086
    .line 1087
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getUniversalCloudId()Ljava/lang/String;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v2

    .line 1091
    goto :goto_21

    .line 1092
    :cond_32
    const/4 v2, 0x0

    .line 1093
    :goto_21
    new-instance v15, Ljava/lang/StringBuilder;

    .line 1094
    .line 1095
    const-string v8, "adjustRecommendationModuleIfNeeded() PLAYLIST NOT FOUND uid: "

    .line 1096
    .line 1097
    invoke-direct {v15, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1098
    .line 1099
    .line 1100
    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1101
    .line 1102
    .line 1103
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v2

    .line 1107
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1108
    .line 1109
    .line 1110
    move-result v1

    .line 1111
    invoke-static {v1}, LNj/K;->c(I)V

    .line 1112
    .line 1113
    .line 1114
    goto :goto_20

    .line 1115
    :goto_22
    add-int/lit8 v7, v7, 0x1

    .line 1116
    .line 1117
    const/4 v1, 0x0

    .line 1118
    const/4 v2, 0x0

    .line 1119
    const/4 v8, 0x2

    .line 1120
    goto/16 :goto_1c

    .line 1121
    .line 1122
    :cond_33
    const/16 v19, 0x1

    .line 1123
    .line 1124
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1125
    .line 1126
    goto :goto_23

    .line 1127
    :cond_34
    const/16 v19, 0x1

    .line 1128
    .line 1129
    :goto_23
    move-object v0, v13

    .line 1130
    move-object v13, v11

    .line 1131
    goto :goto_24

    .line 1132
    :cond_35
    const/4 v9, 0x6

    .line 1133
    const/16 v19, 0x1

    .line 1134
    .line 1135
    move-object v12, v14

    .line 1136
    move-object v14, v7

    .line 1137
    goto :goto_23

    .line 1138
    :goto_24
    invoke-interface {v4}, Ljava/util/Map;->isEmpty()Z

    .line 1139
    .line 1140
    .line 1141
    move-result v1

    .line 1142
    if-nez v1, :cond_36

    .line 1143
    .line 1144
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v1

    .line 1148
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v1

    .line 1152
    :goto_25
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1153
    .line 1154
    .line 1155
    move-result v2

    .line 1156
    if-eqz v2, :cond_36

    .line 1157
    .line 1158
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v2

    .line 1162
    check-cast v2, Ljava/util/Map$Entry;

    .line 1163
    .line 1164
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v4

    .line 1168
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v2

    .line 1172
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1173
    .line 1174
    .line 1175
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1176
    .line 1177
    .line 1178
    goto :goto_25

    .line 1179
    :cond_36
    move-object v4, v14

    .line 1180
    move/from16 v2, v19

    .line 1181
    .line 1182
    move-object v14, v12

    .line 1183
    goto/16 :goto_1

    .line 1184
    .line 1185
    :cond_37
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1186
    .line 1187
    :cond_38
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1188
    .line 1189
    return-object v0

    .line 1190
    :cond_39
    :goto_26
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1191
    .line 1192
    return-object v0
.end method

.method private static final adjustRecommendationModuleIfNeeded$lambda$32$lambda$24(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method private static final adjustRecommendationModuleIfNeeded$lambda$32$lambda$28(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustPlaylistItemsAssociations$lambda$16(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustRecommendationModuleIfNeeded$lambda$32$lambda$24(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final checkIfCatalogueError(Ljava/util/Set;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LC9/E;->c(Ljava/util/Set;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, p1

    .line 14
    :goto_0
    const/4 v1, 0x1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    move v0, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move v0, v2

    .line 21
    :goto_1
    if-eqz p0, :cond_5

    .line 22
    .line 23
    if-eqz v0, :cond_5

    .line 24
    .line 25
    if-eqz p2, :cond_2

    .line 26
    .line 27
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    array-length p0, p0

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    move p0, v2

    .line 36
    :goto_2
    if-lez p0, :cond_5

    .line 37
    .line 38
    if-eqz p2, :cond_3

    .line 39
    .line 40
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-eqz p0, :cond_3

    .line 45
    .line 46
    aget-object p1, p0, v2

    .line 47
    .line 48
    :cond_3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    if-eqz p1, :cond_4

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_4

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    goto :goto_3

    .line 64
    :cond_4
    move p0, v2

    .line 65
    :goto_3
    const/16 p1, 0x194

    .line 66
    .line 67
    if-ne p0, p1, :cond_5

    .line 68
    .line 69
    return v1

    .line 70
    :cond_5
    return v2
.end method

.method private final clearRecommendationsCache(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->recommendationsCacheDispatcher:LNj/i0;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$clearRecommendationsCache$2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$clearRecommendationsCache$2;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0, v1, p1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 14
    .line 15
    if-ne p0, p1, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method

.method private final createLibraryMediaApiPageIfNeeded(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaLibraryQueryParams()LN6/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, LN6/g;->g()LN6/j;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaLibraryQueryParams()LN6/g;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 p1, 0x0

    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    invoke-interface {p0}, LN6/g;->g()LN6/j;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    iget p0, p0, LN6/j;->a:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move p0, p1

    .line 28
    :goto_0
    if-lez p0, :cond_2

    .line 29
    .line 30
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 31
    .line 32
    invoke-direct {v0, p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(II)V

    .line 33
    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_2
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public static synthetic d(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryLibraryEntityMetadata$lambda$3(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getCatalogResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;->L$0:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 55
    .line 56
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    new-instance v2, Ljava/lang/Integer;

    .line 68
    .line 69
    invoke-direct {v2, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {p2, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-eqz p2, :cond_7

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;->L$0:Ljava/lang/Object;

    .line 86
    .line 87
    iput v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;->label:I

    .line 88
    .line 89
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryFromCatalog(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    if-ne p2, v1, :cond_4

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    :goto_1
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 97
    .line 98
    iput-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;->L$0:Ljava/lang/Object;

    .line 99
    .line 100
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getCatalogResponse$1;->label:I

    .line 101
    .line 102
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustCatalogResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    if-ne p2, v1, :cond_5

    .line 107
    .line 108
    :goto_2
    return-object v1

    .line 109
    :cond_5
    :goto_3
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 110
    .line 111
    if-eqz p2, :cond_6

    .line 112
    .line 113
    new-instance p0, Ljava/lang/Integer;

    .line 114
    .line 115
    invoke-direct {p0, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 116
    .line 117
    .line 118
    invoke-static {p0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p2, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setSources(Ljava/util/Set;)V

    .line 123
    .line 124
    .line 125
    :cond_6
    return-object p2

    .line 126
    :cond_7
    return-object v3
.end method

.method private final getLocalCacheResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v6, :cond_3

    .line 38
    .line 39
    if-eq v2, v4, :cond_2

    .line 40
    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_5

    .line 47
    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->L$0:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 59
    .line 60
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :catch_0
    move-exception p1

    .line 65
    goto :goto_3

    .line 66
    :cond_3
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->L$0:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 69
    .line 70
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :try_start_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    new-instance v2, Ljava/lang/Integer;

    .line 82
    .line 83
    invoke-direct {v2, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 84
    .line 85
    .line 86
    invoke-interface {p2, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_8

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getIgnoreCache()Z

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    if-nez p2, :cond_8

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->L$0:Ljava/lang/Object;

    .line 106
    .line 107
    iput v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->label:I

    .line 108
    .line 109
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryFromCache(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    if-ne p2, v1, :cond_5

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_5
    :goto_1
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 117
    .line 118
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->L$0:Ljava/lang/Object;

    .line 119
    .line 120
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->label:I

    .line 121
    .line 122
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustCatalogResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    if-ne p2, v1, :cond_6

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_6
    :goto_2
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 130
    .line 131
    if-eqz p2, :cond_7

    .line 132
    .line 133
    new-instance p1, Ljava/lang/Integer;

    .line 134
    .line 135
    invoke-direct {p1, v6}, Ljava/lang/Integer;-><init>(I)V

    .line 136
    .line 137
    .line 138
    invoke-static {p1}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p2, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setSources(Ljava/util/Set;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 143
    .line 144
    .line 145
    :cond_7
    return-object p2

    .line 146
    :cond_8
    return-object v5

    .line 147
    :goto_3
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->cache:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 153
    .line 154
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;->b()Lp9/c;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-interface {p1}, Lp9/c;->clear()V

    .line 159
    .line 160
    .line 161
    iput-object v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->L$0:Ljava/lang/Object;

    .line 162
    .line 163
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getLocalCacheResponse$1;->label:I

    .line 164
    .line 165
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->clearRecommendationsCache(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    if-ne p0, v1, :cond_9

    .line 170
    .line 171
    :goto_4
    return-object v1

    .line 172
    :cond_9
    :goto_5
    return-object v5
.end method

.method private final getMediaApi()Lw9/a;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->isLocalResourceCacheEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->mediaApi:Lw9/a;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-static {}, LE/a;->i()Lw9/a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method private final getMediaLibraryResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getMediaLibraryResponse$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getMediaLibraryResponse$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getMediaLibraryResponse$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getMediaLibraryResponse$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getMediaLibraryResponse$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getMediaLibraryResponse$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getMediaLibraryResponse$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getMediaLibraryResponse$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    new-instance v2, Ljava/lang/Integer;

    .line 57
    .line 58
    invoke-direct {v2, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 59
    .line 60
    .line 61
    invoke-interface {p2, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    const/4 v2, 0x0

    .line 66
    if-eqz p2, :cond_7

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-eqz p2, :cond_6

    .line 80
    .line 81
    check-cast p2, Lcom/apple/android/medialibrary/library/a;

    .line 82
    .line 83
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_5

    .line 88
    .line 89
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getMediaLibraryResponse$1;->label:I

    .line 90
    .line 91
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryFromMediaLibrary(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    if-ne p2, v1, :cond_3

    .line 96
    .line 97
    return-object v1

    .line 98
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 99
    .line 100
    if-eqz p2, :cond_4

    .line 101
    .line 102
    new-instance p0, Ljava/lang/Integer;

    .line 103
    .line 104
    invoke-direct {p0, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 105
    .line 106
    .line 107
    invoke-static {p0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {p2, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setSources(Ljava/util/Set;)V

    .line 112
    .line 113
    .line 114
    :cond_4
    return-object p2

    .line 115
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 116
    .line 117
    iget-object p1, p2, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 118
    .line 119
    new-instance p2, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    const-string v0, "getMediaLibraryResponse() ERROR SOURCE_LIBRARY MediaLibrary state: "

    .line 122
    .line 123
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    move-result p0

    .line 137
    invoke-static {p0}, LNj/K;->c(I)V

    .line 138
    .line 139
    .line 140
    return-object v2

    .line 141
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 142
    .line 143
    const-string p1, "getMediaLibraryResponse() ERROR SOURCE_LIBRARY MediaLibrary is not instantiated"

    .line 144
    .line 145
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    invoke-static {p0}, LNj/K;->c(I)V

    .line 150
    .line 151
    .line 152
    :cond_7
    return-object v2
.end method

.method private final isLocalResourceCacheEnabled()Z
    .locals 0

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isResourceCacheEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x1

    .line 13
    return p0
.end method

.method private final performQuery(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Loi/p<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    packed-switch v2, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :pswitch_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_12

    .line 48
    .line 49
    :pswitch_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_10

    .line 53
    .line 54
    :pswitch_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_f

    .line 58
    .line 59
    :pswitch_3
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p0, Loi/p;

    .line 62
    .line 63
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 66
    .line 67
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 70
    .line 71
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_e

    .line 75
    .line 76
    :pswitch_4
    iget-wide p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->J$0:J

    .line 77
    .line 78
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 81
    .line 82
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v2, Loi/p;

    .line 85
    .line 86
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 89
    .line 90
    iget-object v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 93
    .line 94
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    move-object v9, v2

    .line 98
    move-object v2, p3

    .line 99
    move-object p3, v5

    .line 100
    move-wide v5, p0

    .line 101
    move-object p0, v9

    .line 102
    move-object p1, v3

    .line 103
    goto/16 :goto_d

    .line 104
    .line 105
    :pswitch_5
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$4:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 108
    .line 109
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 112
    .line 113
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast p2, Loi/p;

    .line 116
    .line 117
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 120
    .line 121
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 124
    .line 125
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    move-object p3, p2

    .line 129
    move-object p2, v3

    .line 130
    goto/16 :goto_c

    .line 131
    .line 132
    :pswitch_6
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 135
    .line 136
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast p1, Loi/p;

    .line 139
    .line 140
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 143
    .line 144
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 145
    .line 146
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 147
    .line 148
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    move-object v9, p1

    .line 152
    move-object p1, p0

    .line 153
    move-object p0, p2

    .line 154
    move-object p2, v9

    .line 155
    goto/16 :goto_b

    .line 156
    .line 157
    :pswitch_7
    iget-boolean p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->Z$0:Z

    .line 158
    .line 159
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 162
    .line 163
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast p2, Loi/p;

    .line 166
    .line 167
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 170
    .line 171
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 174
    .line 175
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    goto/16 :goto_8

    .line 179
    .line 180
    :pswitch_8
    iget-boolean p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->Z$0:Z

    .line 181
    .line 182
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 185
    .line 186
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast p2, Loi/p;

    .line 189
    .line 190
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 191
    .line 192
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 193
    .line 194
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 197
    .line 198
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    goto/16 :goto_7

    .line 202
    .line 203
    :pswitch_9
    iget-boolean p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->Z$0:Z

    .line 204
    .line 205
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$4:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 208
    .line 209
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 210
    .line 211
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 212
    .line 213
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 214
    .line 215
    check-cast v2, Loi/p;

    .line 216
    .line 217
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 218
    .line 219
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 220
    .line 221
    iget-object v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 222
    .line 223
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 224
    .line 225
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    goto/16 :goto_6

    .line 229
    .line 230
    :pswitch_a
    iget-boolean p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->Z$0:Z

    .line 231
    .line 232
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 235
    .line 236
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast p2, Loi/p;

    .line 239
    .line 240
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 241
    .line 242
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 243
    .line 244
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 247
    .line 248
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    move-object v9, p2

    .line 252
    move-object p2, p1

    .line 253
    move-object p1, v3

    .line 254
    move-object v3, v2

    .line 255
    move-object v2, v9

    .line 256
    goto/16 :goto_4

    .line 257
    .line 258
    :pswitch_b
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 259
    .line 260
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 261
    .line 262
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 263
    .line 264
    check-cast p1, Loi/p;

    .line 265
    .line 266
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 267
    .line 268
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 269
    .line 270
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 273
    .line 274
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    goto/16 :goto_3

    .line 278
    .line 279
    :pswitch_c
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 280
    .line 281
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 282
    .line 283
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 284
    .line 285
    check-cast p1, Loi/p;

    .line 286
    .line 287
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 288
    .line 289
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 290
    .line 291
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 292
    .line 293
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 294
    .line 295
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 296
    .line 297
    .line 298
    goto :goto_2

    .line 299
    :pswitch_d
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 300
    .line 301
    move-object p2, p0

    .line 302
    check-cast p2, Loi/p;

    .line 303
    .line 304
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 305
    .line 306
    move-object p1, p0

    .line 307
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 308
    .line 309
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 310
    .line 311
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 312
    .line 313
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    goto :goto_1

    .line 317
    :pswitch_e
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 321
    .line 322
    .line 323
    move-result-object p3

    .line 324
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getForceRefresh()Z

    .line 325
    .line 326
    .line 327
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    if-eqz v2, :cond_1

    .line 332
    .line 333
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    :cond_1
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 340
    .line 341
    .line 342
    move-result-wide v5

    .line 343
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 344
    .line 345
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 346
    .line 347
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 348
    .line 349
    iput-wide v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->J$0:J

    .line 350
    .line 351
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 352
    .line 353
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getMediaLibraryResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object p3

    .line 357
    if-ne p3, v1, :cond_2

    .line 358
    .line 359
    goto/16 :goto_11

    .line 360
    .line 361
    :cond_2
    :goto_1
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 362
    .line 363
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 364
    .line 365
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 366
    .line 367
    .line 368
    if-eqz p3, :cond_5

    .line 369
    .line 370
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 371
    .line 372
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 373
    .line 374
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 375
    .line 376
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 377
    .line 378
    const/4 v2, 0x2

    .line 379
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 380
    .line 381
    invoke-direct {p0, p3, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustLibraryResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v2

    .line 385
    if-ne v2, v1, :cond_3

    .line 386
    .line 387
    goto/16 :goto_11

    .line 388
    .line 389
    :cond_3
    move-object v2, p2

    .line 390
    move-object p2, p1

    .line 391
    move-object p1, v2

    .line 392
    move-object v2, p0

    .line 393
    move-object p0, p3

    .line 394
    :goto_2
    invoke-direct {v2, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustQueryCmdStatus(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V

    .line 395
    .line 396
    .line 397
    invoke-direct {v2, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustQueryCmdLibrarySourceIfNeeded(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V

    .line 398
    .line 399
    .line 400
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 401
    .line 402
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 403
    .line 404
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 405
    .line 406
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 407
    .line 408
    const/4 p3, 0x3

    .line 409
    iput p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 410
    .line 411
    invoke-interface {p1, p0, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object p3

    .line 415
    if-ne p3, v1, :cond_4

    .line 416
    .line 417
    goto/16 :goto_11

    .line 418
    .line 419
    :cond_4
    :goto_3
    move-object p3, p2

    .line 420
    move-object p2, p1

    .line 421
    move-object p1, p3

    .line 422
    move-object p3, p0

    .line 423
    move-object p0, v2

    .line 424
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    new-instance v5, Ljava/lang/Integer;

    .line 429
    .line 430
    invoke-direct {v5, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 431
    .line 432
    .line 433
    invoke-interface {v2, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-result v2

    .line 437
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->isLocalResourceCacheEnabled()Z

    .line 438
    .line 439
    .line 440
    move-result v3

    .line 441
    if-eqz v3, :cond_d

    .line 442
    .line 443
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 444
    .line 445
    .line 446
    move-result-wide v5

    .line 447
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 448
    .line 449
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 450
    .line 451
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 452
    .line 453
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 454
    .line 455
    iput-boolean v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->Z$0:Z

    .line 456
    .line 457
    iput-wide v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->J$0:J

    .line 458
    .line 459
    const/4 v3, 0x4

    .line 460
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 461
    .line 462
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getLocalCacheResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v3

    .line 466
    if-ne v3, v1, :cond_6

    .line 467
    .line 468
    goto/16 :goto_11

    .line 469
    .line 470
    :cond_6
    move-object v9, p1

    .line 471
    move-object p1, p0

    .line 472
    move p0, v2

    .line 473
    move-object v2, p2

    .line 474
    move-object p2, p3

    .line 475
    move-object p3, v3

    .line 476
    move-object v3, v9

    .line 477
    :goto_4
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 478
    .line 479
    iget-object v5, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 480
    .line 481
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 482
    .line 483
    .line 484
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    if-eqz p3, :cond_7

    .line 488
    .line 489
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isExpired()Z

    .line 490
    .line 491
    .line 492
    move-result p0

    .line 493
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getShouldEmitExpired()Z

    .line 494
    .line 495
    .line 496
    if-eqz p0, :cond_8

    .line 497
    .line 498
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getShouldEmitExpired()Z

    .line 499
    .line 500
    .line 501
    move-result v5

    .line 502
    if-eqz v5, :cond_7

    .line 503
    .line 504
    goto :goto_5

    .line 505
    :cond_7
    move-object p3, p2

    .line 506
    move-object p2, v2

    .line 507
    move-object v2, p1

    .line 508
    move-object p1, v3

    .line 509
    goto/16 :goto_9

    .line 510
    .line 511
    :cond_8
    :goto_5
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMergeStrategy()Ljava/util/Set;

    .line 512
    .line 513
    .line 514
    move-result-object v5

    .line 515
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 516
    .line 517
    .line 518
    move-result-object v6

    .line 519
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 520
    .line 521
    iput-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 522
    .line 523
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 524
    .line 525
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 526
    .line 527
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$4:Ljava/lang/Object;

    .line 528
    .line 529
    iput-boolean p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->Z$0:Z

    .line 530
    .line 531
    const/4 v7, 0x5

    .line 532
    iput v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 533
    .line 534
    invoke-static {p2, p3, v5, v6, v0}, LC9/E;->r(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object p3

    .line 538
    if-ne p3, v1, :cond_9

    .line 539
    .line 540
    goto/16 :goto_11

    .line 541
    .line 542
    :cond_9
    move-object v5, p1

    .line 543
    :goto_6
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 544
    .line 545
    iput-object v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 546
    .line 547
    iput-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 548
    .line 549
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 550
    .line 551
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 552
    .line 553
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$4:Ljava/lang/Object;

    .line 554
    .line 555
    iput-boolean p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->Z$0:Z

    .line 556
    .line 557
    const/4 v6, 0x6

    .line 558
    iput v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 559
    .line 560
    invoke-direct {p1, p3, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustMergedResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object p3

    .line 564
    if-ne p3, v1, :cond_a

    .line 565
    .line 566
    goto/16 :goto_11

    .line 567
    .line 568
    :cond_a
    move-object p1, p2

    .line 569
    move-object p2, v2

    .line 570
    move-object v2, v3

    .line 571
    move-object v3, v5

    .line 572
    :goto_7
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 573
    .line 574
    if-nez p0, :cond_b

    .line 575
    .line 576
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getForceRefresh()Z

    .line 577
    .line 578
    .line 579
    move-result v5

    .line 580
    if-nez v5, :cond_b

    .line 581
    .line 582
    invoke-direct {v3, p3, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustQueryCmdStatus(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V

    .line 583
    .line 584
    .line 585
    :cond_b
    iget-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 586
    .line 587
    iput-object v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 588
    .line 589
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 590
    .line 591
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 592
    .line 593
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 594
    .line 595
    iput-boolean p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->Z$0:Z

    .line 596
    .line 597
    const/4 v5, 0x7

    .line 598
    iput v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 599
    .line 600
    invoke-interface {p2, p3, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 601
    .line 602
    .line 603
    move-result-object p3

    .line 604
    if-ne p3, v1, :cond_c

    .line 605
    .line 606
    goto/16 :goto_11

    .line 607
    .line 608
    :cond_c
    :goto_8
    move-object p3, p1

    .line 609
    move-object p1, v2

    .line 610
    move-object v2, v3

    .line 611
    goto :goto_9

    .line 612
    :cond_d
    move v9, v2

    .line 613
    move-object v2, p0

    .line 614
    move p0, v9

    .line 615
    :goto_9
    iget-object v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 616
    .line 617
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getForceRefresh()Z

    .line 618
    .line 619
    .line 620
    if-nez p0, :cond_f

    .line 621
    .line 622
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getForceRefresh()Z

    .line 623
    .line 624
    .line 625
    move-result p0

    .line 626
    if-eqz p0, :cond_e

    .line 627
    .line 628
    goto :goto_a

    .line 629
    :cond_e
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 630
    .line 631
    return-object p0

    .line 632
    :cond_f
    :goto_a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 633
    .line 634
    .line 635
    move-result-wide v5

    .line 636
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 637
    .line 638
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 639
    .line 640
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 641
    .line 642
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 643
    .line 644
    iput-wide v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->J$0:J

    .line 645
    .line 646
    const/16 p0, 0x8

    .line 647
    .line 648
    iput p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 649
    .line 650
    invoke-direct {v2, p1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getCatalogResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object p0

    .line 654
    if-ne p0, v1, :cond_10

    .line 655
    .line 656
    goto/16 :goto_11

    .line 657
    .line 658
    :cond_10
    move-object v9, p3

    .line 659
    move-object p3, p0

    .line 660
    move-object p0, p1

    .line 661
    move-object p1, v9

    .line 662
    :goto_b
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 663
    .line 664
    iget-object v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 665
    .line 666
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 667
    .line 668
    .line 669
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 670
    .line 671
    .line 672
    move-result-object v3

    .line 673
    invoke-direct {v2, v3, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->checkIfCatalogueError(Ljava/util/Set;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z

    .line 674
    .line 675
    .line 676
    move-result v3

    .line 677
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 678
    .line 679
    .line 680
    move-result-object v5

    .line 681
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 682
    .line 683
    .line 684
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 685
    .line 686
    .line 687
    if-eqz p3, :cond_15

    .line 688
    .line 689
    if-nez v3, :cond_15

    .line 690
    .line 691
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 692
    .line 693
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 694
    .line 695
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 696
    .line 697
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 698
    .line 699
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$4:Ljava/lang/Object;

    .line 700
    .line 701
    const/16 v3, 0x9

    .line 702
    .line 703
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 704
    .line 705
    invoke-direct {v2, p3, p0, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->addToCache(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 706
    .line 707
    .line 708
    move-result-object v3

    .line 709
    if-ne v3, v1, :cond_11

    .line 710
    .line 711
    goto/16 :goto_11

    .line 712
    .line 713
    :cond_11
    move-object v9, v2

    .line 714
    move-object v2, p0

    .line 715
    move-object p0, p3

    .line 716
    move-object p3, p2

    .line 717
    move-object p2, v9

    .line 718
    :goto_c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 719
    .line 720
    .line 721
    move-result-wide v5

    .line 722
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMergeStrategy()Ljava/util/Set;

    .line 723
    .line 724
    .line 725
    move-result-object v3

    .line 726
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 727
    .line 728
    .line 729
    move-result-object v7

    .line 730
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 731
    .line 732
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 733
    .line 734
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 735
    .line 736
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 737
    .line 738
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$4:Ljava/lang/Object;

    .line 739
    .line 740
    iput-wide v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->J$0:J

    .line 741
    .line 742
    const/16 v8, 0xa

    .line 743
    .line 744
    iput v8, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 745
    .line 746
    invoke-static {p1, p0, v3, v7, v0}, LC9/E;->r(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/util/Set;Ljava/util/Set;Lgi/c;)Ljava/lang/Object;

    .line 747
    .line 748
    .line 749
    move-result-object p0

    .line 750
    if-ne p0, v1, :cond_12

    .line 751
    .line 752
    goto/16 :goto_11

    .line 753
    .line 754
    :cond_12
    move-object p1, v2

    .line 755
    move-object v2, p0

    .line 756
    move-object p0, p3

    .line 757
    move-object p3, p2

    .line 758
    :goto_d
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 759
    .line 760
    iput-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 761
    .line 762
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 763
    .line 764
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 765
    .line 766
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 767
    .line 768
    iput-wide v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->J$0:J

    .line 769
    .line 770
    const/16 v3, 0xb

    .line 771
    .line 772
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 773
    .line 774
    invoke-direct {p2, v2, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustMergedResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 775
    .line 776
    .line 777
    move-result-object p2

    .line 778
    if-ne p2, v1, :cond_13

    .line 779
    .line 780
    goto :goto_11

    .line 781
    :cond_13
    move-object v9, p3

    .line 782
    move-object p3, p2

    .line 783
    move-object p2, v9

    .line 784
    :goto_e
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 785
    .line 786
    iget-object v2, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 787
    .line 788
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 789
    .line 790
    .line 791
    invoke-direct {p2, p3, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->adjustQueryCmdStatus(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V

    .line 792
    .line 793
    .line 794
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 795
    .line 796
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 797
    .line 798
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 799
    .line 800
    const/16 p1, 0xc

    .line 801
    .line 802
    iput p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 803
    .line 804
    invoke-interface {p0, p3, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    move-result-object p0

    .line 808
    if-ne p0, v1, :cond_14

    .line 809
    .line 810
    goto :goto_11

    .line 811
    :cond_14
    :goto_f
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 812
    .line 813
    return-object p0

    .line 814
    :cond_15
    if-eqz p1, :cond_17

    .line 815
    .line 816
    new-instance p0, Ljava/lang/Integer;

    .line 817
    .line 818
    const/4 p3, 0x0

    .line 819
    invoke-direct {p0, p3}, Ljava/lang/Integer;-><init>(I)V

    .line 820
    .line 821
    .line 822
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setQueryCmdStatus(Ljava/lang/Integer;)V

    .line 823
    .line 824
    .line 825
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 826
    .line 827
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 828
    .line 829
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 830
    .line 831
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 832
    .line 833
    const/16 p0, 0xd

    .line 834
    .line 835
    iput p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 836
    .line 837
    invoke-interface {p2, p1, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 838
    .line 839
    .line 840
    move-result-object p0

    .line 841
    if-ne p0, v1, :cond_16

    .line 842
    .line 843
    goto :goto_11

    .line 844
    :cond_16
    :goto_10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 845
    .line 846
    return-object p0

    .line 847
    :cond_17
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 848
    .line 849
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 850
    .line 851
    .line 852
    new-instance p1, Ljava/lang/Integer;

    .line 853
    .line 854
    const/4 p3, -0x1

    .line 855
    invoke-direct {p1, p3}, Ljava/lang/Integer;-><init>(I)V

    .line 856
    .line 857
    .line 858
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setQueryCmdStatus(Ljava/lang/Integer;)V

    .line 859
    .line 860
    .line 861
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$0:Ljava/lang/Object;

    .line 862
    .line 863
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$1:Ljava/lang/Object;

    .line 864
    .line 865
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$2:Ljava/lang/Object;

    .line 866
    .line 867
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->L$3:Ljava/lang/Object;

    .line 868
    .line 869
    const/16 p1, 0xe

    .line 870
    .line 871
    iput p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$performQuery$1;->label:I

    .line 872
    .line 873
    invoke-interface {p2, p0, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 874
    .line 875
    .line 876
    move-result-object p0

    .line 877
    if-ne p0, v1, :cond_18

    .line 878
    .line 879
    :goto_11
    return-object v1

    .line 880
    :cond_18
    :goto_12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 881
    .line 882
    return-object p0

    .line 883
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final queryCatalogRecommendations(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->label:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x4

    .line 37
    const/4 v7, 0x3

    .line 38
    const/4 v8, 0x2

    .line 39
    if-eqz v4, :cond_5

    .line 40
    .line 41
    if-eq v4, v5, :cond_4

    .line 42
    .line 43
    if-eq v4, v8, :cond_3

    .line 44
    .line 45
    if-eq v4, v7, :cond_2

    .line 46
    .line 47
    if-ne v4, v6, :cond_1

    .line 48
    .line 49
    iget-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$1:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 52
    .line 53
    iget-object v2, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$0:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 56
    .line 57
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_6

    .line 61
    .line 62
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_2
    iget-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$1:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 73
    .line 74
    iget-object v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$0:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v4, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 77
    .line 78
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    move-object/from16 v16, v4

    .line 82
    .line 83
    move-object v4, v0

    .line 84
    move-object/from16 v0, v16

    .line 85
    .line 86
    goto/16 :goto_3

    .line 87
    .line 88
    :cond_3
    iget-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$0:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 91
    .line 92
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_2

    .line 96
    .line 97
    :cond_4
    iget-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$0:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 100
    .line 101
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Recommendation"

    .line 113
    .line 114
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 118
    .line 119
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getUrlQueryParams()Ljava/util/Map;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-static {v4}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/gson/MediaApiGsonKt;->getMEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v9

    .line 131
    move-object v10, v9

    .line 132
    check-cast v10, Ljava/lang/Iterable;

    .line 133
    .line 134
    const/4 v13, 0x0

    .line 135
    const/4 v14, 0x0

    .line 136
    const-string v11, ","

    .line 137
    .line 138
    const/4 v12, 0x0

    .line 139
    const/16 v15, 0x3e

    .line 140
    .line 141
    invoke-static/range {v10 .. v15}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    const-string v10, "types"

    .line 146
    .line 147
    invoke-interface {v4, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    if-eqz v9, :cond_9

    .line 161
    .line 162
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    if-eqz v9, :cond_9

    .line 167
    .line 168
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSeeAll()Z

    .line 169
    .line 170
    .line 171
    move-result v6

    .line 172
    if-eqz v6, :cond_7

    .line 173
    .line 174
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getMediaApi()Lw9/a;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getUrlQueryParams()Ljava/util/Map;

    .line 186
    .line 187
    .line 188
    move-result-object v6

    .line 189
    iput-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$0:Ljava/lang/Object;

    .line 190
    .line 191
    iput v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->label:I

    .line 192
    .line 193
    invoke-interface {v0, v2, v4, v6}, Lw9/a;->L(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    if-ne v0, v3, :cond_6

    .line 198
    .line 199
    goto :goto_5

    .line 200
    :cond_6
    move-object/from16 v16, v1

    .line 201
    .line 202
    move-object v1, v0

    .line 203
    move-object/from16 v0, v16

    .line 204
    .line 205
    :goto_1
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 206
    .line 207
    goto :goto_8

    .line 208
    :cond_7
    iput-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$0:Ljava/lang/Object;

    .line 209
    .line 210
    iput v8, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->label:I

    .line 211
    .line 212
    invoke-direct {v0, v1, v4, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->refreshRecommendation(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    if-ne v0, v3, :cond_8

    .line 217
    .line 218
    goto :goto_5

    .line 219
    :cond_8
    move-object/from16 v16, v1

    .line 220
    .line 221
    move-object v1, v0

    .line 222
    move-object/from16 v0, v16

    .line 223
    .line 224
    :goto_2
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 225
    .line 226
    goto :goto_8

    .line 227
    :cond_9
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getMediaApi()Lw9/a;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    iput-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$0:Ljava/lang/Object;

    .line 232
    .line 233
    iput-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$1:Ljava/lang/Object;

    .line 234
    .line 235
    iput v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->label:I

    .line 236
    .line 237
    invoke-interface {v5, v4, v2}, Lw9/a;->b(Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v4

    .line 241
    if-ne v4, v3, :cond_a

    .line 242
    .line 243
    goto :goto_5

    .line 244
    :cond_a
    move-object/from16 v16, v4

    .line 245
    .line 246
    move-object v4, v1

    .line 247
    move-object/from16 v1, v16

    .line 248
    .line 249
    :goto_3
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 250
    .line 251
    if-eqz v1, :cond_b

    .line 252
    .line 253
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    goto :goto_4

    .line 258
    :cond_b
    const/4 v5, 0x0

    .line 259
    :goto_4
    if-eqz v5, :cond_e

    .line 260
    .line 261
    array-length v5, v5

    .line 262
    if-nez v5, :cond_c

    .line 263
    .line 264
    goto :goto_7

    .line 265
    :cond_c
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    if-eqz v5, :cond_e

    .line 270
    .line 271
    iget-object v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 272
    .line 273
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    iput-object v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$0:Ljava/lang/Object;

    .line 277
    .line 278
    iput-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->L$1:Ljava/lang/Object;

    .line 279
    .line 280
    iput v6, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryCatalogRecommendations$1;->label:I

    .line 281
    .line 282
    invoke-direct {v0, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->clearRecommendationsCache(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    if-ne v0, v3, :cond_d

    .line 287
    .line 288
    :goto_5
    return-object v3

    .line 289
    :cond_d
    move-object v0, v1

    .line 290
    move-object v2, v4

    .line 291
    :goto_6
    move-object v1, v0

    .line 292
    move-object v0, v2

    .line 293
    goto :goto_8

    .line 294
    :cond_e
    :goto_7
    move-object v0, v4

    .line 295
    :goto_8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    if-eqz v1, :cond_10

    .line 300
    .line 301
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    if-eqz v2, :cond_10

    .line 306
    .line 307
    array-length v3, v2

    .line 308
    const/4 v4, 0x0

    .line 309
    :goto_9
    if-ge v4, v3, :cond_10

    .line 310
    .line 311
    aget-object v5, v2, v4

    .line 312
    .line 313
    instance-of v6, v5, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 314
    .line 315
    if-eqz v6, :cond_f

    .line 316
    .line 317
    check-cast v5, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 318
    .line 319
    invoke-virtual {v5, v0}, Lcom/apple/android/music/mediaapi/models/Recommendation;->setParentId(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    :cond_f
    add-int/lit8 v4, v4, 0x1

    .line 323
    .line 324
    goto :goto_9

    .line 325
    :cond_10
    return-object v1
.end method

.method private final queryEntityLibraryMetadata(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityLibraryMetadata$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityLibraryMetadata$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityLibraryMetadata$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityLibraryMetadata$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityLibraryMetadata$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityLibraryMetadata$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityLibraryMetadata$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityLibraryMetadata$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityLibraryMetadata$1;->L$0:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 41
    .line 42
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_9

    .line 46
    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    if-eqz p1, :cond_13

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    if-eqz p2, :cond_3

    .line 65
    .line 66
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getPersistentId()J

    .line 67
    .line 68
    .line 69
    move-result-wide v6

    .line 70
    new-instance p2, Ljava/lang/Long;

    .line 71
    .line 72
    invoke-direct {p2, v6, v7}, Ljava/lang/Long;-><init>(J)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    move-object p2, v5

    .line 77
    :goto_1
    if-eqz p2, :cond_4

    .line 78
    .line 79
    move p2, v3

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    move p2, v4

    .line 82
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    if-eqz v2, :cond_5

    .line 87
    .line 88
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getCloudId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    goto :goto_3

    .line 93
    :cond_5
    move-object v2, v5

    .line 94
    :goto_3
    if-eqz v2, :cond_6

    .line 95
    .line 96
    move v2, v3

    .line 97
    goto :goto_4

    .line 98
    :cond_6
    move v2, v4

    .line 99
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    invoke-static {p1}, LC9/G;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    if-nez v6, :cond_8

    .line 107
    .line 108
    if-nez p2, :cond_8

    .line 109
    .line 110
    if-eqz v2, :cond_7

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_7
    move p2, v4

    .line 114
    goto :goto_6

    .line 115
    :cond_8
    :goto_5
    move p2, v3

    .line 116
    :goto_6
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    if-eqz v2, :cond_9

    .line 121
    .line 122
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    goto :goto_7

    .line 129
    :cond_9
    move v2, v4

    .line 130
    :goto_7
    if-eqz v2, :cond_12

    .line 131
    .line 132
    if-eqz p2, :cond_12

    .line 133
    .line 134
    invoke-static {p1}, LC9/G;->u(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-eqz p1, :cond_a

    .line 139
    .line 140
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    check-cast p1, LM6/d;

    .line 145
    .line 146
    goto :goto_8

    .line 147
    :cond_a
    move-object p1, v5

    .line 148
    :goto_8
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityLibraryMetadata$1;->L$0:Ljava/lang/Object;

    .line 149
    .line 150
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityLibraryMetadata$1;->label:I

    .line 151
    .line 152
    invoke-direct {p0, p1, v4, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    if-ne p2, v1, :cond_b

    .line 157
    .line 158
    return-object v1

    .line 159
    :cond_b
    :goto_9
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 160
    .line 161
    if-eqz p2, :cond_c

    .line 162
    .line 163
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    goto :goto_a

    .line 168
    :cond_c
    move-object p1, v5

    .line 169
    :goto_a
    if-eqz p1, :cond_f

    .line 170
    .line 171
    array-length p1, p1

    .line 172
    if-nez p1, :cond_d

    .line 173
    .line 174
    move p1, v3

    .line 175
    goto :goto_b

    .line 176
    :cond_d
    move p1, v4

    .line 177
    :goto_b
    if-eqz p1, :cond_e

    .line 178
    .line 179
    goto :goto_c

    .line 180
    :cond_e
    move v3, v4

    .line 181
    :cond_f
    :goto_c
    if-nez v3, :cond_11

    .line 182
    .line 183
    if-eqz p2, :cond_10

    .line 184
    .line 185
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    if-eqz p0, :cond_10

    .line 190
    .line 191
    aget-object v5, p0, v4

    .line 192
    .line 193
    :cond_10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object v5

    .line 196
    :cond_11
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 197
    .line 198
    const-string p1, "queryEntityLibraryMetadata() ERROR MediaLibrary could not find the correct id"

    .line 199
    .line 200
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 201
    .line 202
    .line 203
    move-result p0

    .line 204
    invoke-static {p0}, LNj/K;->c(I)V

    .line 205
    .line 206
    .line 207
    return-object v5

    .line 208
    :cond_12
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 209
    .line 210
    const-string p1, "queryEntityLibraryMetadata() ERROR invalid id"

    .line 211
    .line 212
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    move-result p0

    .line 216
    invoke-static {p0}, LNj/K;->c(I)V

    .line 217
    .line 218
    .line 219
    :cond_13
    return-object v5
.end method

.method private final queryFromCache(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->L$2:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Ljava/lang/String;

    .line 43
    .line 44
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->L$1:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->L$0:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 51
    .line 52
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    move-object v4, p0

    .line 56
    move-object p0, v0

    .line 57
    goto/16 :goto_4

    .line 58
    .line 59
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-object p2

    .line 71
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-nez p2, :cond_4

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->isCustomPath()Z

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    if-nez p2, :cond_4

    .line 85
    .line 86
    goto/16 :goto_6

    .line 87
    .line 88
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    if-eqz p2, :cond_5

    .line 93
    .line 94
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    :cond_5
    if-eqz p2, :cond_6

    .line 98
    .line 99
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getPath()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->cache:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 106
    .line 107
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;->b()Lp9/c;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    instance-of v6, p2, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 112
    .line 113
    if-eqz v6, :cond_8

    .line 114
    .line 115
    check-cast p2, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 116
    .line 117
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->label:I

    .line 118
    .line 119
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryRecommendationFromCache(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    if-ne p0, v1, :cond_7

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_7
    return-object p0

    .line 127
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->isCustomPath()Z

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-eqz v4, :cond_9

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getPath()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getUrlQueryParams()Ljava/util/Map;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    invoke-interface {v2, p1, p0}, Lp9/c;->h(ILjava/lang/String;)Lp9/a;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-static {p0}, LC9/G;->b(Ljava/util/List;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    return-object p0

    .line 158
    :cond_9
    if-eqz p2, :cond_a

    .line 159
    .line 160
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    goto :goto_1

    .line 165
    :cond_a
    move-object v2, v5

    .line 166
    :goto_1
    if-eqz p2, :cond_b

    .line 167
    .line 168
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    goto :goto_2

    .line 173
    :cond_b
    move-object v4, v5

    .line 174
    :goto_2
    invoke-static {v2}, LC9/G;->i(Ljava/lang/String;)Z

    .line 175
    .line 176
    .line 177
    move-result v6

    .line 178
    if-eqz v6, :cond_e

    .line 179
    .line 180
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->L$0:Ljava/lang/Object;

    .line 181
    .line 182
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->L$1:Ljava/lang/Object;

    .line 183
    .line 184
    iput-object v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->L$2:Ljava/lang/Object;

    .line 185
    .line 186
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCache$1;->label:I

    .line 187
    .line 188
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryEntityLibraryMetadata(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    if-ne p2, v1, :cond_c

    .line 193
    .line 194
    :goto_3
    return-object v1

    .line 195
    :cond_c
    :goto_4
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 196
    .line 197
    if-eqz p2, :cond_d

    .line 198
    .line 199
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    move-object v2, p2

    .line 204
    goto :goto_5

    .line 205
    :cond_d
    move-object v2, v5

    .line 206
    :cond_e
    :goto_5
    invoke-static {v2}, LC9/G;->i(Ljava/lang/String;)Z

    .line 207
    .line 208
    .line 209
    move-result p2

    .line 210
    if-eqz p2, :cond_f

    .line 211
    .line 212
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 213
    .line 214
    return-object v5

    .line 215
    :cond_f
    if-nez v4, :cond_10

    .line 216
    .line 217
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 218
    .line 219
    return-object v5

    .line 220
    :cond_10
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 221
    .line 222
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->cache:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;->b()Lp9/c;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getUrlQueryParams()Ljava/util/Map;

    .line 232
    .line 233
    .line 234
    move-result-object p2

    .line 235
    invoke-virtual {p2}, Ljava/lang/Object;->hashCode()I

    .line 236
    .line 237
    .line 238
    move-result p2

    .line 239
    invoke-interface {p0, p2, v2, v4}, Lp9/c;->e(ILjava/lang/String;Ljava/lang/String;)Lp9/a;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getUrlQueryParams()Ljava/util/Map;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 248
    .line 249
    .line 250
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object p0

    .line 254
    invoke-static {p0}, LC9/G;->b(Ljava/util/List;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 255
    .line 256
    .line 257
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 258
    return-object p0

    .line 259
    :catch_0
    move-exception p0

    .line 260
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    :goto_6
    return-object v5
.end method

.method private final queryFromCatalog(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->label:I

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    const/4 v3, 0x3

    .line 35
    const/4 v4, 0x2

    .line 36
    const/4 v5, 0x1

    .line 37
    const/4 v7, 0x0

    .line 38
    if-eqz v1, :cond_5

    .line 39
    .line 40
    if-eq v1, v5, :cond_4

    .line 41
    .line 42
    if-eq v1, v4, :cond_3

    .line 43
    .line 44
    if-eq v1, v3, :cond_2

    .line 45
    .line 46
    if-ne v1, v2, :cond_1

    .line 47
    .line 48
    iget-object p0, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$2:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, Ljava/lang/String;

    .line 51
    .line 52
    iget-object p0, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$1:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p0, Ljava/lang/String;

    .line 55
    .line 56
    iget-object p0, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$0:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 59
    .line 60
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_7

    .line 64
    .line 65
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 66
    .line 67
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 68
    .line 69
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p0

    .line 73
    :cond_2
    iget-object p0, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$2:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p0, Ljava/lang/String;

    .line 76
    .line 77
    iget-object p1, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$1:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 80
    .line 81
    iget-object v1, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$0:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 84
    .line 85
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    move-object v9, v1

    .line 89
    move-object v1, p0

    .line 90
    move-object p0, v9

    .line 91
    goto/16 :goto_4

    .line 92
    .line 93
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    return-object p2

    .line 97
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    return-object p2

    .line 101
    :cond_5
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    if-nez p2, :cond_6

    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->isCustomPath()Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-nez p2, :cond_6

    .line 115
    .line 116
    goto/16 :goto_8

    .line 117
    .line 118
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->isCustomPath()Z

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    if-eqz p2, :cond_8

    .line 123
    .line 124
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getMediaApi()Lw9/a;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getPath()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getUrlQueryParams()Ljava/util/Map;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    iput v5, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->label:I

    .line 137
    .line 138
    invoke-interface {p0, p2, p1, v6}, Lw9/a;->G(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    if-ne p0, v0, :cond_7

    .line 143
    .line 144
    goto/16 :goto_6

    .line 145
    .line 146
    :cond_7
    return-object p0

    .line 147
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    if-eqz p2, :cond_9

    .line 152
    .line 153
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    goto :goto_2

    .line 158
    :cond_9
    move-object p2, v7

    .line 159
    :goto_2
    if-eqz p2, :cond_14

    .line 160
    .line 161
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 162
    .line 163
    .line 164
    move-result p2

    .line 165
    if-nez p2, :cond_a

    .line 166
    .line 167
    goto/16 :goto_8

    .line 168
    .line 169
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    if-eqz p2, :cond_b

    .line 174
    .line 175
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    goto :goto_3

    .line 180
    :cond_b
    move-object v1, v7

    .line 181
    :goto_3
    if-eqz v1, :cond_14

    .line 182
    .line 183
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    if-nez v5, :cond_c

    .line 188
    .line 189
    goto/16 :goto_8

    .line 190
    .line 191
    :cond_c
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    sget-object v8, Lcom/apple/android/music/mediaapi/models/Type;->PERSONAL_RECOMMENDATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 196
    .line 197
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v8

    .line 201
    invoke-virtual {v1, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v8

    .line 205
    if-eqz v8, :cond_e

    .line 206
    .line 207
    iput v4, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->label:I

    .line 208
    .line 209
    invoke-direct {p0, p1, v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryCatalogRecommendations(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    if-ne p0, v0, :cond_d

    .line 214
    .line 215
    goto :goto_6

    .line 216
    :cond_d
    return-object p0

    .line 217
    :cond_e
    invoke-static {v5}, LC9/G;->i(Ljava/lang/String;)Z

    .line 218
    .line 219
    .line 220
    move-result v4

    .line 221
    if-eqz v4, :cond_11

    .line 222
    .line 223
    iput-object p0, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$0:Ljava/lang/Object;

    .line 224
    .line 225
    iput-object p1, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$1:Ljava/lang/Object;

    .line 226
    .line 227
    iput-object v1, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$2:Ljava/lang/Object;

    .line 228
    .line 229
    iput v3, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->label:I

    .line 230
    .line 231
    invoke-direct {p0, p2, v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryEntityLibraryMetadata(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object p2

    .line 235
    if-ne p2, v0, :cond_f

    .line 236
    .line 237
    goto :goto_6

    .line 238
    :cond_f
    :goto_4
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 239
    .line 240
    if-eqz p2, :cond_10

    .line 241
    .line 242
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    move-object v5, p2

    .line 247
    goto :goto_5

    .line 248
    :cond_10
    move-object v5, v7

    .line 249
    :cond_11
    :goto_5
    move-object v3, v5

    .line 250
    invoke-static {v3}, LC9/G;->i(Ljava/lang/String;)Z

    .line 251
    .line 252
    .line 253
    move-result p2

    .line 254
    if-nez p2, :cond_13

    .line 255
    .line 256
    move p2, v2

    .line 257
    move-object v2, v1

    .line 258
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getMediaApi()Lw9/a;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getPath()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getUrlQueryParams()Ljava/util/Map;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    iput-object p0, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$0:Ljava/lang/Object;

    .line 274
    .line 275
    iput-object v2, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$1:Ljava/lang/Object;

    .line 276
    .line 277
    iput-object v3, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->L$2:Ljava/lang/Object;

    .line 278
    .line 279
    iput p2, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromCatalog$1;->label:I

    .line 280
    .line 281
    invoke-interface/range {v1 .. v6}, Lw9/a;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object p2

    .line 285
    if-ne p2, v0, :cond_12

    .line 286
    .line 287
    :goto_6
    return-object v0

    .line 288
    :cond_12
    :goto_7
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 289
    .line 290
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 291
    .line 292
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    return-object p2

    .line 296
    :cond_13
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 297
    .line 298
    :cond_14
    :goto_8
    return-object v7
.end method

.method private final queryFromMediaLibrary(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    instance-of v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    move-object v2, v0

    .line 9
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;

    .line 10
    .line 11
    iget v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->label:I

    .line 12
    .line 13
    const/high16 v4, -0x80000000

    .line 14
    .line 15
    and-int v5, v3, v4

    .line 16
    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    sub-int/2addr v3, v4

    .line 20
    iput v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->label:I

    .line 21
    .line 22
    move-object/from16 v3, p0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;

    .line 26
    .line 27
    move-object/from16 v3, p0

    .line 28
    .line 29
    invoke-direct {v2, v3, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->result:Ljava/lang/Object;

    .line 33
    .line 34
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    iget v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->label:I

    .line 37
    .line 38
    const-string v6, " "

    .line 39
    .line 40
    const-string v7, "queryFromMediaLibrary exception MediaAPIRepository + "

    .line 41
    .line 42
    const-string v8, "toSuspendable(...)"

    .line 43
    .line 44
    const/4 v9, 0x5

    .line 45
    const/4 v10, 0x3

    .line 46
    const/4 v11, 0x2

    .line 47
    const/4 v12, 0x4

    .line 48
    const/4 v14, 0x0

    .line 49
    if-eqz v5, :cond_6

    .line 50
    .line 51
    if-eq v5, v1, :cond_5

    .line 52
    .line 53
    if-eq v5, v11, :cond_4

    .line 54
    .line 55
    if-eq v5, v10, :cond_3

    .line 56
    .line 57
    if-eq v5, v12, :cond_2

    .line 58
    .line 59
    if-ne v5, v9, :cond_1

    .line 60
    .line 61
    iget v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->I$0:I

    .line 62
    .line 63
    iget-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$5:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v5, LM6/d;

    .line 66
    .line 67
    iget-object v15, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$4:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v15, Ljava/util/List;

    .line 70
    .line 71
    iget-object v13, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$3:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v13, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 74
    .line 75
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$2:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v9, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 78
    .line 79
    iget-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$1:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v10, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 82
    .line 83
    iget-object v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$0:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v12, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 86
    .line 87
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    .line 89
    .line 90
    const/4 v1, 0x5

    .line 91
    goto/16 :goto_11

    .line 92
    .line 93
    :catch_0
    move-exception v0

    .line 94
    :goto_1
    move-object/from16 v18, v14

    .line 95
    .line 96
    const/4 v14, 0x3

    .line 97
    goto/16 :goto_1a

    .line 98
    .line 99
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 100
    .line 101
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 102
    .line 103
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v0

    .line 107
    :cond_2
    iget v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->I$0:I

    .line 108
    .line 109
    iget-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$5:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v5, LM6/d;

    .line 112
    .line 113
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$4:Ljava/lang/Object;

    .line 114
    .line 115
    move-object v15, v9

    .line 116
    check-cast v15, Ljava/util/List;

    .line 117
    .line 118
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$3:Ljava/lang/Object;

    .line 119
    .line 120
    move-object v13, v9

    .line 121
    check-cast v13, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 122
    .line 123
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$2:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v9, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 126
    .line 127
    iget-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$1:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v10, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 130
    .line 131
    iget-object v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$0:Ljava/lang/Object;

    .line 132
    .line 133
    check-cast v12, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 134
    .line 135
    :try_start_1
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 136
    .line 137
    .line 138
    const/4 v11, 0x4

    .line 139
    goto/16 :goto_15

    .line 140
    .line 141
    :cond_3
    iget v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->I$0:I

    .line 142
    .line 143
    iget-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$5:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v5, LM6/d;

    .line 146
    .line 147
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$4:Ljava/lang/Object;

    .line 148
    .line 149
    move-object v15, v9

    .line 150
    check-cast v15, Ljava/util/List;

    .line 151
    .line 152
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$3:Ljava/lang/Object;

    .line 153
    .line 154
    move-object v13, v9

    .line 155
    check-cast v13, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 156
    .line 157
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$2:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v9, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 160
    .line 161
    iget-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$1:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v10, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 164
    .line 165
    iget-object v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$0:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v12, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 168
    .line 169
    :try_start_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 170
    .line 171
    .line 172
    move-object/from16 v18, v14

    .line 173
    .line 174
    const/4 v14, 0x3

    .line 175
    goto/16 :goto_17

    .line 176
    .line 177
    :cond_4
    iget v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->I$0:I

    .line 178
    .line 179
    iget-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$5:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v5, LM6/d;

    .line 182
    .line 183
    iget-object v9, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$4:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast v9, Ljava/util/List;

    .line 186
    .line 187
    iget-object v10, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$3:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast v10, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 190
    .line 191
    iget-object v12, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$2:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast v12, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 194
    .line 195
    iget-object v13, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$1:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v13, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 198
    .line 199
    iget-object v15, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$0:Ljava/lang/Object;

    .line 200
    .line 201
    check-cast v15, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 202
    .line 203
    :try_start_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 204
    .line 205
    .line 206
    goto/16 :goto_4

    .line 207
    .line 208
    :catch_1
    move-exception v0

    .line 209
    goto/16 :goto_6

    .line 210
    .line 211
    :cond_5
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_6
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    if-eqz v0, :cond_7

    .line 223
    .line 224
    move-object v5, v0

    .line 225
    check-cast v5, Lcom/apple/android/medialibrary/library/a;

    .line 226
    .line 227
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 228
    .line 229
    .line 230
    move-result v5

    .line 231
    if-nez v5, :cond_8

    .line 232
    .line 233
    :cond_7
    move-object/from16 v18, v14

    .line 234
    .line 235
    goto/16 :goto_1e

    .line 236
    .line 237
    :cond_8
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getOfflineMode()Ljava/lang/Boolean;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 242
    .line 243
    invoke-static {v5, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v5

    .line 247
    if-eqz v5, :cond_a

    .line 248
    .line 249
    iput v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->label:I

    .line 250
    .line 251
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 252
    .line 253
    sget-object v0, LXj/b;->b:LXj/b;

    .line 254
    .line 255
    new-instance v1, LC9/j;

    .line 256
    .line 257
    invoke-direct {v1, v11, v14}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 258
    .line 259
    .line 260
    invoke-static {v0, v1, v2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    if-ne v0, v4, :cond_9

    .line 265
    .line 266
    goto/16 :goto_16

    .line 267
    .line 268
    :cond_9
    :goto_2
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 269
    .line 270
    return-object v0

    .line 271
    :cond_a
    invoke-virtual/range {p1 .. p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    invoke-static {v5}, LC9/G;->u(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 276
    .line 277
    .line 278
    move-result-object v5

    .line 279
    if-eqz v5, :cond_7

    .line 280
    .line 281
    move-object v10, v0

    .line 282
    move-object v15, v5

    .line 283
    move-object v13, v14

    .line 284
    const/4 v9, 0x0

    .line 285
    move-object v5, v2

    .line 286
    move-object/from16 v2, p1

    .line 287
    .line 288
    :goto_3
    :try_start_4
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-ge v9, v0, :cond_1f

    .line 293
    .line 294
    invoke-interface {v15, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    move-object v12, v0

    .line 299
    check-cast v12, LM6/d;

    .line 300
    .line 301
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getQueryOnlyEntityMetadata()Z

    .line 302
    .line 303
    .line 304
    move-result v0

    .line 305
    if-eqz v0, :cond_d

    .line 306
    .line 307
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 308
    .line 309
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_4

    .line 310
    .line 311
    .line 312
    :try_start_5
    invoke-interface {v10, v12}, Lcom/apple/android/medialibrary/library/MediaLibrary;->P(LM6/d;)Lzh/m;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    iput-object v3, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$0:Ljava/lang/Object;

    .line 317
    .line 318
    iput-object v2, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$1:Ljava/lang/Object;

    .line 319
    .line 320
    iput-object v10, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$2:Ljava/lang/Object;

    .line 321
    .line 322
    iput-object v13, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$3:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v15, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$4:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v12, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$5:Ljava/lang/Object;

    .line 327
    .line 328
    iput v9, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->I$0:I

    .line 329
    .line 330
    iput v11, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->label:I

    .line 331
    .line 332
    invoke-static {v0, v5}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    .line 336
    if-ne v0, v4, :cond_b

    .line 337
    .line 338
    goto/16 :goto_16

    .line 339
    .line 340
    :cond_b
    move-object/from16 v19, v13

    .line 341
    .line 342
    move-object v13, v2

    .line 343
    move-object v2, v5

    .line 344
    move-object v5, v12

    .line 345
    move-object v12, v10

    .line 346
    move-object/from16 v10, v19

    .line 347
    .line 348
    move-object/from16 v19, v15

    .line 349
    .line 350
    move-object v15, v3

    .line 351
    move v3, v9

    .line 352
    move-object/from16 v9, v19

    .line 353
    .line 354
    :goto_4
    :try_start_6
    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    check-cast v0, Lcom/apple/android/medialibrary/results/l;

    .line 358
    .line 359
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getQueryResults()Z

    .line 360
    .line 361
    .line 362
    move-result v11

    .line 363
    const/4 v1, 0x4

    .line 364
    invoke-static {v0, v11, v14, v1}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 365
    .line 366
    .line 367
    move-result-object v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    .line 368
    move-object v10, v13

    .line 369
    move-object v13, v0

    .line 370
    move-object v0, v2

    .line 371
    move-object v2, v10

    .line 372
    move-object v10, v9

    .line 373
    move v9, v3

    .line 374
    move-object v3, v15

    .line 375
    move-object v15, v10

    .line 376
    move-object v10, v12

    .line 377
    move-object/from16 v18, v14

    .line 378
    .line 379
    const/4 v14, 0x3

    .line 380
    goto/16 :goto_1b

    .line 381
    .line 382
    :goto_5
    move-object/from16 v19, v13

    .line 383
    .line 384
    move-object v13, v2

    .line 385
    move-object v2, v5

    .line 386
    move-object v5, v12

    .line 387
    move-object v12, v10

    .line 388
    move-object/from16 v10, v19

    .line 389
    .line 390
    move-object/from16 v19, v15

    .line 391
    .line 392
    move-object v15, v3

    .line 393
    move v3, v9

    .line 394
    move-object/from16 v9, v19

    .line 395
    .line 396
    goto :goto_6

    .line 397
    :catch_2
    move-exception v0

    .line 398
    goto :goto_5

    .line 399
    :goto_6
    :try_start_7
    instance-of v1, v0, Ljava/util/concurrent/CancellationException;

    .line 400
    .line 401
    if-nez v1, :cond_c

    .line 402
    .line 403
    iget-object v1, v15, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->errorReporter:Ls9/a;

    .line 404
    .line 405
    new-instance v11, Ljava/lang/StringBuilder;

    .line 406
    .line 407
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 414
    .line 415
    .line 416
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    invoke-interface {v1, v0}, Ls9/a;->a(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    move-object v0, v9

    .line 427
    move v9, v3

    .line 428
    move-object v3, v15

    .line 429
    move-object v15, v0

    .line 430
    move-object v0, v2

    .line 431
    move-object v2, v13

    .line 432
    move-object/from16 v18, v14

    .line 433
    .line 434
    const/4 v14, 0x3

    .line 435
    move-object v13, v10

    .line 436
    move-object v10, v12

    .line 437
    goto/16 :goto_1b

    .line 438
    .line 439
    :catch_3
    move-exception v0

    .line 440
    move-object v15, v9

    .line 441
    const/16 v17, 0x1

    .line 442
    .line 443
    move v9, v3

    .line 444
    goto/16 :goto_1c

    .line 445
    .line 446
    :cond_c
    throw v0
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_3

    .line 447
    :catch_4
    move-exception v0

    .line 448
    :goto_7
    const/16 v17, 0x1

    .line 449
    .line 450
    goto/16 :goto_1c

    .line 451
    .line 452
    :cond_d
    if-eqz v12, :cond_e

    .line 453
    .line 454
    :try_start_8
    invoke-virtual {v12}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    goto :goto_8

    .line 459
    :cond_e
    move-object v0, v14

    .line 460
    :goto_8
    if-nez v0, :cond_f

    .line 461
    .line 462
    const/4 v0, -0x1

    .line 463
    :goto_9
    const/4 v11, 0x1

    .line 464
    goto :goto_a

    .line 465
    :cond_f
    sget-object v11, LC9/G$a;->a:[I

    .line 466
    .line 467
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 468
    .line 469
    .line 470
    move-result v0

    .line 471
    aget v0, v11, v0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_9

    .line 472
    .line 473
    goto :goto_9

    .line 474
    :goto_a
    if-eq v0, v11, :cond_1a

    .line 475
    .line 476
    const/4 v11, 0x2

    .line 477
    if-eq v0, v11, :cond_1a

    .line 478
    .line 479
    if-eqz v12, :cond_10

    .line 480
    .line 481
    :try_start_9
    invoke-virtual {v12}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    goto :goto_b

    .line 486
    :cond_10
    move-object v0, v14

    .line 487
    :goto_b
    if-nez v0, :cond_11

    .line 488
    .line 489
    const/4 v0, -0x1

    .line 490
    :goto_c
    const/4 v1, 0x3

    .line 491
    goto :goto_d

    .line 492
    :cond_11
    sget-object v16, LC9/G$a;->a:[I

    .line 493
    .line 494
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 495
    .line 496
    .line 497
    move-result v0

    .line 498
    aget v0, v16, v0
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_6

    .line 499
    .line 500
    goto :goto_c

    .line 501
    :goto_d
    if-eq v0, v1, :cond_17

    .line 502
    .line 503
    const/4 v1, 0x4

    .line 504
    if-eq v0, v1, :cond_17

    .line 505
    .line 506
    const/4 v1, 0x5

    .line 507
    if-eq v0, v1, :cond_17

    .line 508
    .line 509
    const/4 v1, 0x6

    .line 510
    if-eq v0, v1, :cond_17

    .line 511
    .line 512
    if-eqz v12, :cond_12

    .line 513
    .line 514
    :try_start_a
    invoke-virtual {v12}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    goto :goto_e

    .line 519
    :cond_12
    move-object v0, v14

    .line 520
    :goto_e
    if-nez v0, :cond_13

    .line 521
    .line 522
    const/4 v1, -0x1

    .line 523
    goto :goto_f

    .line 524
    :cond_13
    sget-object v1, LC9/G$a;->a:[I

    .line 525
    .line 526
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    aget v1, v1, v0

    .line 531
    .line 532
    :goto_f
    const/4 v0, 0x7

    .line 533
    if-ne v1, v0, :cond_14

    .line 534
    .line 535
    const/4 v0, 0x1

    .line 536
    goto :goto_10

    .line 537
    :cond_14
    const/4 v0, 0x0

    .line 538
    :goto_10
    if-eqz v0, :cond_16

    .line 539
    .line 540
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 541
    .line 542
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    invoke-interface {v10, v12}, Lcom/apple/android/medialibrary/library/MediaLibrary;->P(LM6/d;)Lzh/m;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    iput-object v3, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$0:Ljava/lang/Object;

    .line 550
    .line 551
    iput-object v2, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$1:Ljava/lang/Object;

    .line 552
    .line 553
    iput-object v10, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$2:Ljava/lang/Object;

    .line 554
    .line 555
    iput-object v13, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$3:Ljava/lang/Object;

    .line 556
    .line 557
    iput-object v15, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$4:Ljava/lang/Object;

    .line 558
    .line 559
    iput-object v12, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$5:Ljava/lang/Object;

    .line 560
    .line 561
    iput v9, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->I$0:I

    .line 562
    .line 563
    const/4 v1, 0x5

    .line 564
    iput v1, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->label:I

    .line 565
    .line 566
    invoke-static {v0, v5}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v0
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_5

    .line 570
    if-ne v0, v4, :cond_15

    .line 571
    .line 572
    goto/16 :goto_16

    .line 573
    .line 574
    :cond_15
    move-object/from16 v19, v10

    .line 575
    .line 576
    move-object v10, v2

    .line 577
    move-object v2, v5

    .line 578
    move-object v5, v12

    .line 579
    move-object v12, v3

    .line 580
    move v3, v9

    .line 581
    move-object/from16 v9, v19

    .line 582
    .line 583
    :goto_11
    :try_start_b
    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    check-cast v0, Lcom/apple/android/medialibrary/results/l;

    .line 587
    .line 588
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getQueryResults()Z

    .line 589
    .line 590
    .line 591
    move-result v1

    .line 592
    const/4 v11, 0x4

    .line 593
    invoke-static {v0, v1, v14, v11}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 594
    .line 595
    .line 596
    move-result-object v0
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_0

    .line 597
    :goto_12
    move-object/from16 v18, v5

    .line 598
    .line 599
    move-object v5, v2

    .line 600
    move-object v2, v10

    .line 601
    move-object v10, v9

    .line 602
    move v9, v3

    .line 603
    move-object v3, v12

    .line 604
    move-object/from16 v12, v18

    .line 605
    .line 606
    move-object/from16 v18, v14

    .line 607
    .line 608
    :goto_13
    const/4 v14, 0x3

    .line 609
    goto/16 :goto_18

    .line 610
    .line 611
    :goto_14
    move-object/from16 v18, v10

    .line 612
    .line 613
    move-object v10, v2

    .line 614
    move-object v2, v5

    .line 615
    move-object v5, v12

    .line 616
    move-object v12, v3

    .line 617
    move v3, v9

    .line 618
    move-object/from16 v9, v18

    .line 619
    .line 620
    goto/16 :goto_1

    .line 621
    .line 622
    :catch_5
    move-exception v0

    .line 623
    goto :goto_14

    .line 624
    :cond_16
    :try_start_c
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 625
    .line 626
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_5

    .line 634
    .line 635
    .line 636
    move-object v0, v14

    .line 637
    move-object/from16 v18, v0

    .line 638
    .line 639
    goto :goto_13

    .line 640
    :cond_17
    :try_start_d
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 641
    .line 642
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 643
    .line 644
    .line 645
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaLibraryQueryParams()LN6/g;

    .line 646
    .line 647
    .line 648
    move-result-object v0
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_6

    .line 649
    if-nez v0, :cond_18

    .line 650
    .line 651
    :try_start_e
    new-instance v0, LN6/a$b;

    .line 652
    .line 653
    invoke-direct {v0}, LN6/a$b;-><init>()V

    .line 654
    .line 655
    .line 656
    sget-object v1, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 657
    .line 658
    invoke-virtual {v0, v1}, LN6/a$b;->b(LN6/a$a;)V

    .line 659
    .line 660
    .line 661
    const/4 v1, 0x0

    .line 662
    iput-boolean v1, v0, LN6/h$a;->f:Z

    .line 663
    .line 664
    invoke-virtual {v0}, LN6/a$b;->a()LN6/g;

    .line 665
    .line 666
    .line 667
    move-result-object v0
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_5

    .line 668
    :cond_18
    :try_start_f
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getQueryResults()Z

    .line 669
    .line 670
    .line 671
    move-result v1

    .line 672
    iput-object v3, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$0:Ljava/lang/Object;

    .line 673
    .line 674
    iput-object v2, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$1:Ljava/lang/Object;

    .line 675
    .line 676
    iput-object v10, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$2:Ljava/lang/Object;

    .line 677
    .line 678
    iput-object v13, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$3:Ljava/lang/Object;

    .line 679
    .line 680
    iput-object v15, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$4:Ljava/lang/Object;

    .line 681
    .line 682
    iput-object v12, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$5:Ljava/lang/Object;

    .line 683
    .line 684
    iput v9, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->I$0:I
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_6

    .line 685
    .line 686
    const/4 v11, 0x4

    .line 687
    :try_start_10
    iput v11, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->label:I

    .line 688
    .line 689
    invoke-static {v12, v0, v1, v5}, LC9/e;->f(LM6/d;LN6/g;ZLgi/c;)Ljava/lang/Object;

    .line 690
    .line 691
    .line 692
    move-result-object v0
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_5

    .line 693
    if-ne v0, v4, :cond_19

    .line 694
    .line 695
    goto :goto_16

    .line 696
    :cond_19
    move-object/from16 v19, v10

    .line 697
    .line 698
    move-object v10, v2

    .line 699
    move-object v2, v5

    .line 700
    move-object v5, v12

    .line 701
    move-object v12, v3

    .line 702
    move v3, v9

    .line 703
    move-object/from16 v9, v19

    .line 704
    .line 705
    :goto_15
    :try_start_11
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_0

    .line 706
    .line 707
    goto :goto_12

    .line 708
    :catch_6
    move-exception v0

    .line 709
    const/4 v11, 0x4

    .line 710
    goto :goto_14

    .line 711
    :cond_1a
    const/4 v11, 0x4

    .line 712
    :try_start_12
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 713
    .line 714
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 715
    .line 716
    .line 717
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaLibraryQueryParams()LN6/g;

    .line 718
    .line 719
    .line 720
    move-result-object v0
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_9

    .line 721
    if-nez v0, :cond_1b

    .line 722
    .line 723
    :try_start_13
    new-instance v0, LN6/f$a;

    .line 724
    .line 725
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 726
    .line 727
    .line 728
    const/4 v1, 0x0

    .line 729
    iput-boolean v1, v0, LN6/h$a;->f:Z

    .line 730
    .line 731
    new-instance v1, LN6/f;

    .line 732
    .line 733
    invoke-direct {v1, v0}, LN6/f;-><init>(LN6/f$a;)V
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_5

    .line 734
    .line 735
    .line 736
    move-object v0, v1

    .line 737
    :cond_1b
    :try_start_14
    invoke-direct {v3, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->createLibraryMediaApiPageIfNeeded(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 738
    .line 739
    .line 740
    move-result-object v1

    .line 741
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getQueryResults()Z

    .line 742
    .line 743
    .line 744
    move-result v11

    .line 745
    iput-object v3, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$0:Ljava/lang/Object;

    .line 746
    .line 747
    iput-object v2, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$1:Ljava/lang/Object;

    .line 748
    .line 749
    iput-object v10, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$2:Ljava/lang/Object;

    .line 750
    .line 751
    iput-object v13, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$3:Ljava/lang/Object;

    .line 752
    .line 753
    iput-object v15, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$4:Ljava/lang/Object;

    .line 754
    .line 755
    iput-object v12, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->L$5:Ljava/lang/Object;

    .line 756
    .line 757
    iput v9, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->I$0:I
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_9

    .line 758
    .line 759
    move-object/from16 v18, v14

    .line 760
    .line 761
    const/4 v14, 0x3

    .line 762
    :try_start_15
    iput v14, v5, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryFromMediaLibrary$1;->label:I

    .line 763
    .line 764
    invoke-static {v12, v0, v11, v1, v5}, LC9/e;->g(LM6/d;LN6/g;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;Lgi/c;)Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-result-object v0
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_8

    .line 768
    if-ne v0, v4, :cond_1c

    .line 769
    .line 770
    :goto_16
    return-object v4

    .line 771
    :cond_1c
    move-object/from16 v19, v10

    .line 772
    .line 773
    move-object v10, v2

    .line 774
    move-object v2, v5

    .line 775
    move-object v5, v12

    .line 776
    move-object v12, v3

    .line 777
    move v3, v9

    .line 778
    move-object/from16 v9, v19

    .line 779
    .line 780
    :goto_17
    :try_start_16
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_7

    .line 781
    .line 782
    move-object/from16 v19, v5

    .line 783
    .line 784
    move-object v5, v2

    .line 785
    move-object v2, v10

    .line 786
    move-object v10, v9

    .line 787
    move v9, v3

    .line 788
    move-object v3, v12

    .line 789
    move-object/from16 v12, v19

    .line 790
    .line 791
    :goto_18
    move-object v13, v0

    .line 792
    move-object v0, v5

    .line 793
    move-object v5, v12

    .line 794
    goto :goto_1b

    .line 795
    :catch_7
    move-exception v0

    .line 796
    goto :goto_1a

    .line 797
    :goto_19
    move-object/from16 v19, v10

    .line 798
    .line 799
    move-object v10, v2

    .line 800
    move-object v2, v5

    .line 801
    move-object v5, v12

    .line 802
    move-object v12, v3

    .line 803
    move v3, v9

    .line 804
    move-object/from16 v9, v19

    .line 805
    .line 806
    goto :goto_1a

    .line 807
    :catch_8
    move-exception v0

    .line 808
    goto :goto_19

    .line 809
    :catch_9
    move-exception v0

    .line 810
    move-object/from16 v18, v14

    .line 811
    .line 812
    const/4 v14, 0x3

    .line 813
    goto :goto_19

    .line 814
    :goto_1a
    :try_start_17
    instance-of v1, v0, Ljava/util/concurrent/CancellationException;

    .line 815
    .line 816
    if-nez v1, :cond_1e

    .line 817
    .line 818
    iget-object v1, v12, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->errorReporter:Ls9/a;

    .line 819
    .line 820
    new-instance v11, Ljava/lang/StringBuilder;

    .line 821
    .line 822
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 823
    .line 824
    .line 825
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 826
    .line 827
    .line 828
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 829
    .line 830
    .line 831
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 832
    .line 833
    .line 834
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 835
    .line 836
    .line 837
    move-result-object v0

    .line 838
    invoke-interface {v1, v0}, Ls9/a;->a(Ljava/lang/String;)V
    :try_end_17
    .catch Ljava/util/concurrent/CancellationException; {:try_start_17 .. :try_end_17} :catch_a

    .line 839
    .line 840
    .line 841
    move-object v0, v2

    .line 842
    move-object v2, v10

    .line 843
    move-object v10, v9

    .line 844
    move v9, v3

    .line 845
    move-object v3, v12

    .line 846
    :goto_1b
    if-eqz v5, :cond_1d

    .line 847
    .line 848
    :try_start_18
    invoke-virtual {v5}, LM6/d;->d()V
    :try_end_18
    .catch Ljava/util/concurrent/CancellationException; {:try_start_18 .. :try_end_18} :catch_4

    .line 849
    .line 850
    .line 851
    :cond_1d
    const/16 v17, 0x1

    .line 852
    .line 853
    add-int/lit8 v9, v9, 0x1

    .line 854
    .line 855
    move-object v5, v0

    .line 856
    move-object/from16 v14, v18

    .line 857
    .line 858
    const/4 v1, 0x1

    .line 859
    const/4 v11, 0x2

    .line 860
    goto/16 :goto_3

    .line 861
    .line 862
    :catch_a
    move-exception v0

    .line 863
    move v9, v3

    .line 864
    goto/16 :goto_7

    .line 865
    .line 866
    :cond_1e
    :try_start_19
    throw v0
    :try_end_19
    .catch Ljava/util/concurrent/CancellationException; {:try_start_19 .. :try_end_19} :catch_a

    .line 867
    :cond_1f
    return-object v13

    .line 868
    :goto_1c
    add-int/lit8 v9, v9, 0x1

    .line 869
    .line 870
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 871
    .line 872
    .line 873
    move-result v1

    .line 874
    :goto_1d
    if-ge v9, v1, :cond_21

    .line 875
    .line 876
    invoke-interface {v15, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 877
    .line 878
    .line 879
    move-result-object v2

    .line 880
    check-cast v2, LM6/d;

    .line 881
    .line 882
    if-eqz v2, :cond_20

    .line 883
    .line 884
    invoke-virtual {v2}, LM6/d;->d()V

    .line 885
    .line 886
    .line 887
    :cond_20
    add-int/lit8 v9, v9, 0x1

    .line 888
    .line 889
    goto :goto_1d

    .line 890
    :cond_21
    throw v0

    .line 891
    :goto_1e
    return-object v18
.end method

.method private final queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryLibraryEntityMetadata$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryLibraryEntityMetadata$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryLibraryEntityMetadata$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryLibraryEntityMetadata$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryLibraryEntityMetadata$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryLibraryEntityMetadata$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryLibraryEntityMetadata$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryLibraryEntityMetadata$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    iget-boolean p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryLibraryEntityMetadata$1;->Z$0:Z

    .line 38
    .line 39
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    if-eqz p3, :cond_6

    .line 62
    .line 63
    check-cast p3, Lcom/apple/android/medialibrary/library/a;

    .line 64
    .line 65
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-nez v2, :cond_3

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-virtual {p3, p1, v3}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance p3, LCk/v;

    .line 77
    .line 78
    const/4 v2, 0x4

    .line 79
    invoke-direct {p3, p0, v2}, LCk/v;-><init>(Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    iput-boolean p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryLibraryEntityMetadata$1;->Z$0:Z

    .line 83
    .line 84
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryLibraryEntityMetadata$1;->label:I

    .line 85
    .line 86
    invoke-static {p1, p3, v0}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    if-ne p3, v1, :cond_4

    .line 91
    .line 92
    return-object v1

    .line 93
    :cond_4
    :goto_1
    check-cast p3, Lcom/apple/android/medialibrary/results/l;

    .line 94
    .line 95
    if-nez p3, :cond_5

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    const/4 p0, 0x4

    .line 99
    invoke-static {p3, p2, v3, p0}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :cond_6
    :goto_2
    return-object v3
.end method

.method private static final queryLibraryEntityMetadata$lambda$3(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method private final queryRecommendationFromCache(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->recommendationsCacheDispatcher:LNj/i0;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0, v1, p2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private final refreshRecommendation(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->recommendationsCacheDispatcher:LNj/i0;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p2, p0, p1, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;-><init>(Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0, v1, p3}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private final trimCacheIfNeeded(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->cache:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;->b()Lp9/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lp9/c;->b()Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    :goto_0
    iget p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->maxCacheSizeInBytes:I

    .line 21
    .line 22
    int-to-long v2, p0

    .line 23
    cmp-long p0, v0, v2

    .line 24
    .line 25
    if-ltz p0, :cond_5

    .line 26
    .line 27
    invoke-interface {p1}, Lp9/c;->g()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 34
    .line 35
    .line 36
    check-cast p0, Ljava/lang/Iterable;

    .line 37
    .line 38
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    :cond_1
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_4

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Lp9/a;

    .line 53
    .line 54
    invoke-virtual {v1}, Lp9/a;->a()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_2

    .line 63
    .line 64
    invoke-virtual {v1}, Lp9/a;->a()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    new-instance v3, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    :cond_2
    invoke-virtual {v1}, Lp9/a;->a()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Ljava/util/List;

    .line 85
    .line 86
    if-eqz v2, :cond_1

    .line 87
    .line 88
    iget-object v1, v1, Lp9/a;->a:Ljava/lang/String;

    .line 89
    .line 90
    if-eqz v1, :cond_3

    .line 91
    .line 92
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    const-string p0, "id"

    .line 97
    .line 98
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const/4 p0, 0x0

    .line 102
    throw p0

    .line 103
    :cond_4
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_5

    .line 116
    .line 117
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Ljava/util/Map$Entry;

    .line 122
    .line 123
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    check-cast v1, Ljava/util/List;

    .line 128
    .line 129
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Ljava/lang/String;

    .line 134
    .line 135
    invoke-interface {p1, v0, v1}, Lp9/c;->c(Ljava/lang/String;Ljava/util/List;)V

    .line 136
    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0
.end method


# virtual methods
.method public createMediaApiPlaylistEditSession(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;
    .locals 8

    .line 1
    const-string p0, "playlistEditSessionType"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "scope"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;

    .line 12
    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-wide v3, p3

    .line 16
    move-object v5, p5

    .line 17
    move-wide v6, p6

    .line 18
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public createMediaApiPlaylistSearchSession(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;
    .locals 0

    .line 1
    const-string p0, "scope"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "mediaApiResponseForSearch"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;-><init>(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public createMediaApiSearchSession(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;LNj/G;LN6/g;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;
    .locals 0

    .line 1
    const-string p3, "searchSessionType"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "scope"

    .line 7
    .line 8
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p3, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->mediaApi:Lw9/a;

    .line 14
    .line 15
    invoke-direct {p3, p1, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;Lw9/a;LNj/G;)V

    .line 16
    .line 17
    .line 18
    return-object p3
.end method

.method public getEntities(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)Landroidx/lifecycle/H;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "ids"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "queryParams"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 17
    .line 18
    sget-object v0, LXj/b;->b:LXj/b;

    .line 19
    .line 20
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    move-object v3, p0

    .line 24
    move-object v4, p1

    .line 25
    move-object v2, p2

    .line 26
    move-object v5, p3

    .line 27
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntities$1;-><init>(Ljava/util/List;Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0, v1}, Landroidx/lifecycle/CoroutineLiveDataKt;->a(LXj/b;Loi/p;)Landroidx/lifecycle/CoroutineLiveData;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public getEntitiesWithIds(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x4

    .line 32
    const/4 v4, 0x3

    .line 33
    const/4 v5, 0x2

    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v2, :cond_5

    .line 36
    .line 37
    if-eq v2, v6, :cond_4

    .line 38
    .line 39
    if-eq v2, v5, :cond_3

    .line 40
    .line 41
    if-eq v2, v4, :cond_2

    .line 42
    .line 43
    if-ne v2, v3, :cond_1

    .line 44
    .line 45
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$2:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 48
    .line 49
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$1:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, Ljava/lang/String;

    .line 52
    .line 53
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$0:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 56
    .line 57
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_7

    .line 61
    .line 62
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p0

    .line 70
    :cond_2
    iget-wide p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->J$0:J

    .line 71
    .line 72
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$1:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p2, Ljava/lang/String;

    .line 75
    .line 76
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$0:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 79
    .line 80
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-wide v7, p0

    .line 84
    move-object p1, p2

    .line 85
    move-object p0, p3

    .line 86
    goto/16 :goto_4

    .line 87
    .line 88
    :cond_3
    iget-wide p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->J$0:J

    .line 89
    .line 90
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$1:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p2, Ljava/lang/String;

    .line 93
    .line 94
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$0:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 97
    .line 98
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    move-wide v7, p0

    .line 102
    move-object p1, p2

    .line 103
    move-object p0, p3

    .line 104
    goto/16 :goto_3

    .line 105
    .line 106
    :cond_4
    iget-wide p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->J$0:J

    .line 107
    .line 108
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$1:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast p2, Ljava/lang/String;

    .line 111
    .line 112
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$0:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast p3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 115
    .line 116
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    move-wide v7, p0

    .line 120
    move-object p1, p2

    .line 121
    move-object p0, p3

    .line 122
    goto :goto_1

    .line 123
    :cond_5
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 127
    .line 128
    .line 129
    move-result-wide v7

    .line 130
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getMediaApi()Lw9/a;

    .line 131
    .line 132
    .line 133
    move-result-object p4

    .line 134
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->EDITORIAL_ITEMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 135
    .line 136
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_7

    .line 145
    .line 146
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$0:Ljava/lang/Object;

    .line 147
    .line 148
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$1:Ljava/lang/Object;

    .line 149
    .line 150
    iput-wide v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->J$0:J

    .line 151
    .line 152
    iput v6, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->label:I

    .line 153
    .line 154
    invoke-interface {p4, p2, p3, v0}, Lw9/a;->e(Ljava/util/List;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p4

    .line 158
    if-ne p4, v1, :cond_6

    .line 159
    .line 160
    goto :goto_6

    .line 161
    :cond_6
    :goto_1
    check-cast p4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 162
    .line 163
    :goto_2
    move-object p2, p1

    .line 164
    move-object p1, p0

    .line 165
    move-object p0, p4

    .line 166
    goto :goto_5

    .line 167
    :cond_7
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->SOCIAL_PROFILES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 168
    .line 169
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    if-eqz v2, :cond_9

    .line 178
    .line 179
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 180
    .line 181
    .line 182
    move-result-object p3

    .line 183
    invoke-virtual {p3}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 184
    .line 185
    .line 186
    move-result-object p3

    .line 187
    invoke-virtual {p3}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p3

    .line 191
    check-cast p2, Ljava/lang/Iterable;

    .line 192
    .line 193
    invoke-static {p2}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$0:Ljava/lang/Object;

    .line 198
    .line 199
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$1:Ljava/lang/Object;

    .line 200
    .line 201
    iput-wide v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->J$0:J

    .line 202
    .line 203
    iput v5, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->label:I

    .line 204
    .line 205
    invoke-interface {p4, p2, p3, v0}, Lw9/a;->i(Ljava/util/Set;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p4

    .line 209
    if-ne p4, v1, :cond_8

    .line 210
    .line 211
    goto :goto_6

    .line 212
    :cond_8
    :goto_3
    check-cast p4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_9
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$0:Ljava/lang/Object;

    .line 216
    .line 217
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$1:Ljava/lang/Object;

    .line 218
    .line 219
    iput-wide v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->J$0:J

    .line 220
    .line 221
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->label:I

    .line 222
    .line 223
    invoke-interface {p4, p1, p2, p3, v0}, Lw9/a;->H(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object p4

    .line 227
    if-ne p4, v1, :cond_a

    .line 228
    .line 229
    goto :goto_6

    .line 230
    :cond_a
    :goto_4
    check-cast p4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 231
    .line 232
    goto :goto_2

    .line 233
    :goto_5
    if-eqz p0, :cond_b

    .line 234
    .line 235
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 236
    .line 237
    .line 238
    move-result-object p3

    .line 239
    if-eqz p3, :cond_b

    .line 240
    .line 241
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$0:Ljava/lang/Object;

    .line 242
    .line 243
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$1:Ljava/lang/Object;

    .line 244
    .line 245
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->L$2:Ljava/lang/Object;

    .line 246
    .line 247
    iput-wide v7, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->J$0:J

    .line 248
    .line 249
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntitiesWithIds$1;->label:I

    .line 250
    .line 251
    invoke-static {p3, v0}, LC9/E;->i([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    if-ne p2, v1, :cond_b

    .line 256
    .line 257
    :goto_6
    return-object v1

    .line 258
    :cond_b
    :goto_7
    iget-object p1, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->TAG:Ljava/lang/String;

    .line 259
    .line 260
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 261
    .line 262
    .line 263
    return-object p0
.end method

.method public getEntity(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroidx/lifecycle/H;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "id"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "queryParams"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 17
    .line 18
    sget-object v0, LXj/b;->b:LXj/b;

    .line 19
    .line 20
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    move-object v2, p0

    .line 24
    move-object v4, p1

    .line 25
    move-object v3, p2

    .line 26
    move-object v5, p3

    .line 27
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getEntity$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0, v1}, Landroidx/lifecycle/CoroutineLiveDataKt;->a(LXj/b;Loi/p;)Landroidx/lifecycle/CoroutineLiveData;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public getGroupResponse(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->label:I

    .line 30
    .line 31
    packed-switch v1, :pswitch_data_0

    .line 32
    .line 33
    .line 34
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :pswitch_0
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->L$0:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 45
    .line 46
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-object p1

    .line 50
    :pswitch_1
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :pswitch_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_3

    .line 58
    .line 59
    :pswitch_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_4

    .line 63
    .line 64
    :pswitch_4
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    goto/16 :goto_5

    .line 68
    .line 69
    :pswitch_5
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_6

    .line 73
    .line 74
    :pswitch_6
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getGroupType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getGroupingId()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    invoke-static {}, LE/a;->i()Lw9/a;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getGroupingId()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    if-eqz v1, :cond_e

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getGroupType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    if-nez v1, :cond_1

    .line 102
    .line 103
    goto/16 :goto_9

    .line 104
    .line 105
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getGroupType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    if-nez v1, :cond_2

    .line 110
    .line 111
    const/4 v1, -0x1

    .line 112
    goto :goto_1

    .line 113
    :cond_2
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    aget v1, v2, v1

    .line 120
    .line 121
    :goto_1
    const/4 v2, 0x1

    .line 122
    if-eq v1, v2, :cond_b

    .line 123
    .line 124
    const/4 v2, 0x2

    .line 125
    if-eq v1, v2, :cond_9

    .line 126
    .line 127
    const/4 v2, 0x3

    .line 128
    if-eq v1, v2, :cond_7

    .line 129
    .line 130
    const/4 v2, 0x4

    .line 131
    if-eq v1, v2, :cond_5

    .line 132
    .line 133
    const/4 v2, 0x5

    .line 134
    if-ne v1, v2, :cond_4

    .line 135
    .line 136
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getGroupingId()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->label:I

    .line 141
    .line 142
    check-cast p0, Lw9/Q;

    .line 143
    .line 144
    invoke-virtual {p0, v0, p1, p2}, Lw9/Q;->T(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    if-ne p0, p3, :cond_3

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_3
    :goto_2
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 152
    .line 153
    goto :goto_7

    .line 154
    :cond_4
    new-instance p0, Lai/n;

    .line 155
    .line 156
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 157
    .line 158
    .line 159
    throw p0

    .line 160
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getGroupingId()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->label:I

    .line 165
    .line 166
    check-cast p0, Lw9/Q;

    .line 167
    .line 168
    invoke-virtual {p0, v0, p1, p2}, Lw9/Q;->o0(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    if-ne p0, p3, :cond_6

    .line 173
    .line 174
    goto :goto_8

    .line 175
    :cond_6
    :goto_3
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 176
    .line 177
    goto :goto_7

    .line 178
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getGroupingId()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->label:I

    .line 183
    .line 184
    check-cast p0, Lw9/Q;

    .line 185
    .line 186
    invoke-virtual {p0, v0, p1, p2}, Lw9/Q;->d0(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    if-ne p0, p3, :cond_8

    .line 191
    .line 192
    goto :goto_8

    .line 193
    :cond_8
    :goto_4
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 194
    .line 195
    goto :goto_7

    .line 196
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getGroupingId()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->label:I

    .line 201
    .line 202
    check-cast p0, Lw9/Q;

    .line 203
    .line 204
    invoke-virtual {p0, v0, p1, p2}, Lw9/Q;->x0(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    if-ne p0, p3, :cond_a

    .line 209
    .line 210
    goto :goto_8

    .line 211
    :cond_a
    :goto_5
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 212
    .line 213
    goto :goto_7

    .line 214
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getGroupingId()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->label:I

    .line 219
    .line 220
    check-cast p0, Lw9/Q;

    .line 221
    .line 222
    invoke-virtual {p0, v0, p1, p2}, Lw9/Q;->w(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    if-ne p0, p3, :cond_c

    .line 227
    .line 228
    goto :goto_8

    .line 229
    :cond_c
    :goto_6
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 230
    .line 231
    :goto_7
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->L$0:Ljava/lang/Object;

    .line 232
    .line 233
    const/4 p1, 0x6

    .line 234
    iput p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$getGroupResponse$1;->label:I

    .line 235
    .line 236
    invoke-static {p0, v0}, LC9/E;->e(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lgi/c;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    if-ne p1, p3, :cond_d

    .line 241
    .line 242
    :goto_8
    return-object p3

    .line 243
    :cond_d
    return-object p0

    .line 244
    :cond_e
    :goto_9
    const/4 p0, 0x0

    .line 245
    return-object p0

    .line 246
    nop

    .line 247
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            ")",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "queryCmd"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 7
    .line 8
    sget-object v0, LXj/b;->b:LXj/b;

    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Landroidx/lifecycle/CoroutineLiveDataKt;->a(LXj/b;Loi/p;)Landroidx/lifecycle/CoroutineLiveData;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            ")",
            "LQj/g<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "queryCmd"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityWithFlow$1;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, p0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityWithFlow$1;-><init>(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    new-instance p1, LQj/m0;

    .line 13
    .line 14
    invoke-direct {p1, v0}, LQj/m0;-><init>(Loi/p;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityWithFlow$2;

    .line 18
    .line 19
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntityWithFlow$2;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    new-instance p0, LQj/z;

    .line 23
    .line 24
    invoke-direct {p0, p1, v0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 28
    .line 29
    sget-object p1, LXj/b;->b:LXj/b;

    .line 30
    .line 31
    invoke-static {p0, p1}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public reset(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;->L$0:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 54
    .line 55
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;->L$0:Ljava/lang/Object;

    .line 63
    .line 64
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;->label:I

    .line 65
    .line 66
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->clearRecommendationsCache(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v1, :cond_4

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->getMediaApi()Lw9/a;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    const/4 p1, 0x0

    .line 78
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;->L$0:Ljava/lang/Object;

    .line 79
    .line 80
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$reset$1;->label:I

    .line 81
    .line 82
    invoke-interface {p0, v0}, Lw9/a;->j0(Lgi/c;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-ne p0, v1, :cond_5

    .line 87
    .line 88
    :goto_2
    return-object v1

    .line 89
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0
.end method
