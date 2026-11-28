.class public final Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$Companion;,
        Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000e\n\u0002\u0010 \n\u0002\u0008\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u0000 ]2\u00020\u0001:\u0001]B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u001a\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\n\u0010\u0008J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u000b\u0010\u0008J\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u0011\u0010\u0008J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u0012\u0010\u0008J,\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u0016\u0010\u0010J,\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0004\u0008\u0017\u0010\u0015J\"\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u0018\u0010\u0010J\"\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u0019\u0010\u0010J\"\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u001a\u0010\u0010J\"\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u001b\u0010\u0010J\"\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u001c\u0010\u0010J(\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001a\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008!\u0010\u0008J\u001a\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\"\u0010\u0008J\"\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008#\u0010\u0010J\"\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008$\u0010\u0010J(\u0010(\u001a\u0004\u0018\u00010\u00062\u0014\u0010\'\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0004\u0018\u00010%H\u0086@\u00a2\u0006\u0004\u0008(\u0010)J \u0010+\u001a\u0004\u0018\u00010*2\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u001dH\u0086@\u00a2\u0006\u0004\u0008+\u0010,J0\u0010+\u001a\u0004\u0018\u00010*2\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u001d2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0086@\u00a2\u0006\u0004\u0008+\u00102J*\u00104\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00060%2\u000c\u00103\u001a\u0008\u0012\u0004\u0012\u00020&0\u001dH\u0086@\u00a2\u0006\u0004\u00084\u0010,J\u0015\u00107\u001a\u0002062\u0006\u00105\u001a\u00020\u000e\u00a2\u0006\u0004\u00087\u00108J\u0015\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u000109\u00a2\u0006\u0004\u0008;\u0010<J\u0015\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u000109\u00a2\u0006\u0004\u0008>\u0010<J\u0015\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u000109\u00a2\u0006\u0004\u0008@\u0010<J\u0015\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u000109\u00a2\u0006\u0004\u0008B\u0010<J\u0015\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u000109\u00a2\u0006\u0004\u0008D\u0010<J\u000f\u0010F\u001a\u0004\u0018\u00010E\u00a2\u0006\u0004\u0008F\u0010GJ6\u0010M\u001a\u00020\u00062\u0006\u0010I\u001a\u00020H2\u001c\u0010L\u001a\u0018\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060K\u0012\u0006\u0012\u0004\u0018\u00010\u00010JH\u0082@\u00a2\u0006\u0004\u0008M\u0010NJ\u0010\u0010O\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008O\u0010PJ\u0010\u0010Q\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008Q\u0010PJ\u0010\u0010R\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008R\u0010PJ\u0010\u0010S\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008S\u0010PJf\u0010V\u001a\u0004\u0018\u00010\u00062\u0006\u0010U\u001a\u00020T2\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0010\u0008\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u001d2\u0016\u0008\u0002\u0010\'\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0004\u0018\u00010%2\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0004\u0008V\u0010WR\"\u0010X\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008X\u0010Y\u001a\u0004\u0008Z\u0010[\"\u0004\u0008\\\u00108\u00a8\u0006^"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;",
        "",
        "<init>",
        "()V",
        "LN6/g;",
        "queryParams",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "queryItemsFromLibrary",
        "(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "queryAlbumsFromLibrary",
        "queryArtistsFromLibrary",
        "queryPlaylistFromLibrary",
        "LM6/d;",
        "itemInfo",
        "",
        "getLibraryContainerSize",
        "(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "queryGenresFromLibrary",
        "queryComposersFromLibrary",
        "offset",
        "queryItemsFromAlbum",
        "(LM6/d;LN6/g;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "queryItemsFromArtist",
        "queryItemsFromPlaylist",
        "queryAlbumsFromArtist",
        "queryAlbumsFromGenre",
        "queryAlbumsFromComposer",
        "queryItemsFromComposer",
        "queryItemMetadata",
        "",
        "itemInfoList",
        "queryItemsMetadata",
        "(Ljava/util/List;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "queryTVShowsFromLibrary",
        "queryTVSeasonsFromLibrary",
        "queryTVSeasonsFromShow",
        "queryTVEpisodesFromSeason",
        "",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
        "queryParamsMap",
        "queryEntitiesFromLibrary",
        "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lv6/a;",
        "queryArtworkForItems",
        "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "items",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$c;",
        "artworkType",
        "",
        "withUrlsFromCloud",
        "(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$c;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "entityTypes",
        "queryByRelevance",
        "pageSize",
        "",
        "setPageSize",
        "(I)V",
        "LQj/g;",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        "stateFlow",
        "()LQj/g;",
        "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
        "libraryLoadFlow",
        "Lw6/c;",
        "cloudServiceFlow",
        "Lcom/apple/android/medialibrary/results/l;",
        "playbackHistoryFlow",
        "Lv6/c;",
        "libraryEntityChangedFlow",
        "Lcom/apple/android/medialibrary/library/MediaLibrary;",
        "mlInstance",
        "()Lcom/apple/android/medialibrary/library/MediaLibrary;",
        "",
        "name",
        "Lkotlin/Function1;",
        "Lkotlin/coroutines/Continuation;",
        "block",
        "queryByRelevanceOrEmpty",
        "(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "queryAlbumsByRelevance",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "queryContainersByRelevance",
        "queryArtistsByRelevance",
        "queryTracksByRelevance",
        "LN6/h$b;",
        "queryType",
        "getMediaApiResponse",
        "(LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "defaultPageSize",
        "I",
        "getDefaultPageSize",
        "()I",
        "setDefaultPageSize",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$Companion;

.field private static final TAG:Ljava/lang/String;

.field private static instance:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;


# instance fields
.field private defaultPageSize:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$Companion;

    .line 8
    .line 9
    const-string v0, "MediaLibraryFacadeHolder"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x64

    .line 5
    .line 6
    iput v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->defaultPageSize:I

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Ljava/lang/Throwable;)Lv6/a;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryArtworkForItems$lambda$1(Ljava/lang/Throwable;)Lv6/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getInstance$cp()Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->instance:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getMediaApiResponse(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse(LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$queryAlbumsByRelevance(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryAlbumsByRelevance(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryArtistsByRelevance(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryArtistsByRelevance(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryByRelevanceOrEmpty(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryByRelevanceOrEmpty(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryContainersByRelevance(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryContainersByRelevance(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryTracksByRelevance(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryTracksByRelevance(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setInstance$cp(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->instance:Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic b(LN6/h$b;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$lambda$44(LN6/h$b;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Ljava/lang/Throwable;)Lv6/a;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryArtworkForItems$lambda$0(Ljava/lang/Throwable;)Lv6/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getMediaApiResponse(LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/h$b;",
            "LN6/g;",
            "LM6/d;",
            "Ljava/util/List<",
            "+",
            "LM6/d;",
            ">;",
            "Ljava/util/Map<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "+",
            "LN6/g;",
            ">;I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p6, p7, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    move-object p6, p7

    .line 6
    check-cast p6, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;

    .line 7
    .line 8
    iget v0, p6, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->label:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p6, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p6, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;

    .line 21
    .line 22
    invoke-direct {p6, p0, p7}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p7, p6, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, p6, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const/4 v3, 0x0

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v2, :cond_1

    .line 36
    .line 37
    iget-object p0, p6, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->L$0:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 40
    .line 41
    invoke-static {p7}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_5

    .line 45
    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p7}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 58
    .line 59
    .line 60
    move-result-object p7

    .line 61
    if-nez p7, :cond_3

    .line 62
    .line 63
    goto/16 :goto_6

    .line 64
    .line 65
    :cond_3
    sget-object p7, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$WhenMappings;->$EnumSwitchMapping$1:[I

    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    aget p7, p7, v1

    .line 72
    .line 73
    packed-switch p7, :pswitch_data_0

    .line 74
    .line 75
    .line 76
    sget-object p2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->TAG:Ljava/lang/String;

    .line 77
    .line 78
    new-instance p3, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const-string p4, "No query type supported "

    .line 81
    .line 82
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    invoke-static {p2, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    invoke-static {p2}, LNj/K;->c(I)V

    .line 97
    .line 98
    .line 99
    :cond_4
    move-object p2, v3

    .line 100
    goto/16 :goto_4

    .line 101
    .line 102
    :pswitch_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    if-eqz p2, :cond_4

    .line 107
    .line 108
    invoke-interface {p2, p5}, Lcom/apple/android/medialibrary/library/MediaLibrary;->j(Ljava/util/Map;)Lzh/m;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    goto/16 :goto_4

    .line 113
    .line 114
    :pswitch_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 115
    .line 116
    .line 117
    move-result-object p4

    .line 118
    if-eqz p4, :cond_4

    .line 119
    .line 120
    invoke-interface {p4, p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->Q(LM6/d;LN6/g;)Lzh/m;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    goto/16 :goto_4

    .line 125
    .line 126
    :pswitch_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 127
    .line 128
    .line 129
    move-result-object p4

    .line 130
    if-eqz p4, :cond_4

    .line 131
    .line 132
    invoke-interface {p4, p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->F(LM6/d;LN6/g;)Lzh/m;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    goto/16 :goto_4

    .line 137
    .line 138
    :pswitch_3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 139
    .line 140
    .line 141
    move-result-object p3

    .line 142
    if-eqz p3, :cond_4

    .line 143
    .line 144
    invoke-interface {p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->G(LN6/g;)Lzh/m;

    .line 145
    .line 146
    .line 147
    move-result-object p2

    .line 148
    goto/16 :goto_4

    .line 149
    .line 150
    :pswitch_4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 151
    .line 152
    .line 153
    move-result-object p3

    .line 154
    if-eqz p3, :cond_4

    .line 155
    .line 156
    invoke-interface {p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->K(LN6/g;)Lzh/m;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    goto/16 :goto_4

    .line 161
    .line 162
    :pswitch_5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 163
    .line 164
    .line 165
    move-result-object p3

    .line 166
    if-eqz p3, :cond_4

    .line 167
    .line 168
    invoke-interface {p3, p4, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->D(Ljava/util/List;LN6/g;)Lzh/m;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    goto/16 :goto_4

    .line 173
    .line 174
    :pswitch_6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 175
    .line 176
    .line 177
    move-result-object p4

    .line 178
    if-eqz p4, :cond_4

    .line 179
    .line 180
    invoke-interface {p4, p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->C(LM6/d;LN6/g;)Lzh/m;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    goto/16 :goto_4

    .line 185
    .line 186
    :pswitch_7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 187
    .line 188
    .line 189
    move-result-object p4

    .line 190
    if-eqz p4, :cond_4

    .line 191
    .line 192
    invoke-interface {p4, p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->N(LM6/d;LN6/g;)Lzh/m;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    goto/16 :goto_4

    .line 197
    .line 198
    :pswitch_8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 199
    .line 200
    .line 201
    move-result-object p4

    .line 202
    if-eqz p4, :cond_5

    .line 203
    .line 204
    invoke-interface {p4, p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->H(LM6/d;LN6/g;)Lzh/m;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    goto :goto_1

    .line 209
    :cond_5
    move-object p2, v3

    .line 210
    :goto_1
    sget-object p3, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_ALBUM:Lcom/apple/android/music/mediaapi/models/Type;

    .line 211
    .line 212
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    goto/16 :goto_4

    .line 216
    .line 217
    :pswitch_9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 218
    .line 219
    .line 220
    move-result-object p4

    .line 221
    if-eqz p4, :cond_6

    .line 222
    .line 223
    invoke-interface {p4, p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->M(LM6/d;LN6/g;)Lzh/m;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    goto :goto_2

    .line 228
    :cond_6
    move-object p2, v3

    .line 229
    :goto_2
    sget-object p3, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_ALBUM:Lcom/apple/android/music/mediaapi/models/Type;

    .line 230
    .line 231
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    goto/16 :goto_4

    .line 235
    .line 236
    :pswitch_a
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 237
    .line 238
    .line 239
    move-result-object p4

    .line 240
    if-eqz p4, :cond_7

    .line 241
    .line 242
    invoke-interface {p4, p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->t(LM6/d;LN6/g;)Lzh/m;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    goto :goto_3

    .line 247
    :cond_7
    move-object p2, v3

    .line 248
    :goto_3
    sget-object p3, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_ALBUM:Lcom/apple/android/music/mediaapi/models/Type;

    .line 249
    .line 250
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    goto :goto_4

    .line 254
    :pswitch_b
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 255
    .line 256
    .line 257
    move-result-object p4

    .line 258
    if-eqz p4, :cond_4

    .line 259
    .line 260
    invoke-interface {p4, p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->e(LM6/d;LN6/g;)Lzh/m;

    .line 261
    .line 262
    .line 263
    move-result-object p2

    .line 264
    goto :goto_4

    .line 265
    :pswitch_c
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 266
    .line 267
    .line 268
    move-result-object p4

    .line 269
    if-eqz p4, :cond_4

    .line 270
    .line 271
    invoke-interface {p4, p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->k(LM6/d;LN6/g;)Lzh/m;

    .line 272
    .line 273
    .line 274
    move-result-object p2

    .line 275
    goto :goto_4

    .line 276
    :pswitch_d
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 277
    .line 278
    .line 279
    move-result-object p4

    .line 280
    if-eqz p4, :cond_4

    .line 281
    .line 282
    invoke-interface {p4, p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->d(LM6/d;LN6/g;)Lzh/m;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    goto :goto_4

    .line 287
    :pswitch_e
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 288
    .line 289
    .line 290
    move-result-object p3

    .line 291
    if-eqz p3, :cond_4

    .line 292
    .line 293
    invoke-interface {p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->L(LN6/g;)Lzh/m;

    .line 294
    .line 295
    .line 296
    move-result-object p2

    .line 297
    goto :goto_4

    .line 298
    :pswitch_f
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 299
    .line 300
    .line 301
    move-result-object p3

    .line 302
    if-eqz p3, :cond_4

    .line 303
    .line 304
    invoke-interface {p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->O(LN6/g;)Lzh/m;

    .line 305
    .line 306
    .line 307
    move-result-object p2

    .line 308
    goto :goto_4

    .line 309
    :pswitch_10
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 310
    .line 311
    .line 312
    move-result-object p3

    .line 313
    if-eqz p3, :cond_4

    .line 314
    .line 315
    invoke-interface {p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->R(LN6/g;)Lzh/m;

    .line 316
    .line 317
    .line 318
    move-result-object p2

    .line 319
    goto :goto_4

    .line 320
    :pswitch_11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 321
    .line 322
    .line 323
    move-result-object p3

    .line 324
    if-eqz p3, :cond_4

    .line 325
    .line 326
    invoke-interface {p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->h(LN6/g;)Lzh/m;

    .line 327
    .line 328
    .line 329
    move-result-object p2

    .line 330
    goto :goto_4

    .line 331
    :pswitch_12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 332
    .line 333
    .line 334
    move-result-object p3

    .line 335
    if-eqz p3, :cond_4

    .line 336
    .line 337
    invoke-interface {p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->v(LN6/g;)Lzh/m;

    .line 338
    .line 339
    .line 340
    move-result-object p2

    .line 341
    goto :goto_4

    .line 342
    :pswitch_13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 343
    .line 344
    .line 345
    move-result-object p3

    .line 346
    if-eqz p3, :cond_4

    .line 347
    .line 348
    invoke-interface {p3, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->g(LN6/g;)Lzh/m;

    .line 349
    .line 350
    .line 351
    move-result-object p2

    .line 352
    :goto_4
    if-eqz p2, :cond_b

    .line 353
    .line 354
    new-instance p3, LBa/X;

    .line 355
    .line 356
    const/4 p4, 0x6

    .line 357
    invoke-direct {p3, p1, p4}, LBa/X;-><init>(Ljava/lang/Object;I)V

    .line 358
    .line 359
    .line 360
    iput-object p0, p6, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->L$0:Ljava/lang/Object;

    .line 361
    .line 362
    iput v2, p6, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getMediaApiResponse$1;->label:I

    .line 363
    .line 364
    invoke-static {p2, p3, p6}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object p7

    .line 368
    if-ne p7, v0, :cond_8

    .line 369
    .line 370
    return-object v0

    .line 371
    :cond_8
    :goto_5
    check-cast p7, Lcom/apple/android/medialibrary/results/l;

    .line 372
    .line 373
    if-nez p7, :cond_9

    .line 374
    .line 375
    goto :goto_6

    .line 376
    :cond_9
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 377
    .line 378
    const/4 p2, 0x0

    .line 379
    iget p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->defaultPageSize:I

    .line 380
    .line 381
    invoke-direct {p1, p2, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(II)V

    .line 382
    .line 383
    .line 384
    invoke-static {p7, v2, p1}, LC9/G;->o(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 385
    .line 386
    .line 387
    move-result-object p0

    .line 388
    if-eqz p0, :cond_a

    .line 389
    .line 390
    new-instance p1, Ljava/lang/Integer;

    .line 391
    .line 392
    const/4 p2, 0x2

    .line 393
    invoke-direct {p1, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 394
    .line 395
    .line 396
    invoke-static {p1}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 397
    .line 398
    .line 399
    move-result-object p1

    .line 400
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setSources(Ljava/util/Set;)V

    .line 401
    .line 402
    .line 403
    :cond_a
    return-object p0

    .line 404
    :cond_b
    :goto_6
    return-object v3

    .line 405
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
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

.method public static synthetic getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    and-int/lit8 p9, p8, 0x2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p9, :cond_0

    .line 5
    .line 6
    move-object p2, v0

    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x4

    .line 8
    .line 9
    if-eqz p9, :cond_1

    .line 10
    .line 11
    move-object p3, v0

    .line 12
    :cond_1
    and-int/lit8 p9, p8, 0x8

    .line 13
    .line 14
    if-eqz p9, :cond_2

    .line 15
    .line 16
    sget-object p4, Lbi/x;->a:Lbi/x;

    .line 17
    .line 18
    :cond_2
    and-int/lit8 p9, p8, 0x10

    .line 19
    .line 20
    if-eqz p9, :cond_3

    .line 21
    .line 22
    sget-object p5, Lbi/y;->a:Lbi/y;

    .line 23
    .line 24
    :cond_3
    and-int/lit8 p8, p8, 0x20

    .line 25
    .line 26
    if-eqz p8, :cond_4

    .line 27
    .line 28
    const/4 p6, 0x0

    .line 29
    :cond_4
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse(LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method private static final getMediaApiResponse$lambda$44(LN6/h$b;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/l;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0
.end method

.method private final queryAlbumsByRelevance(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->label:I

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
    iput v3, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->label:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x3

    .line 37
    const/4 v7, 0x2

    .line 38
    const/4 v8, 0x6

    .line 39
    const-string v9, "toSuspendable(...)"

    .line 40
    .line 41
    const/4 v10, 0x0

    .line 42
    const/4 v11, 0x0

    .line 43
    if-eqz v4, :cond_4

    .line 44
    .line 45
    if-eq v4, v5, :cond_3

    .line 46
    .line 47
    if-eq v4, v7, :cond_2

    .line 48
    .line 49
    if-ne v4, v6, :cond_1

    .line 50
    .line 51
    iget-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 54
    .line 55
    iget-object v2, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 58
    .line 59
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_7

    .line 63
    .line 64
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 67
    .line 68
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw v0

    .line 72
    :cond_2
    iget-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$2:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 75
    .line 76
    iget-object v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v4, LN6/a$b;

    .line 79
    .line 80
    iget-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 83
    .line 84
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto/16 :goto_4

    .line 88
    .line 89
    :cond_3
    iget-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, LN6/a$b;

    .line 92
    .line 93
    iget-object v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v4, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 96
    .line 97
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    move-object/from16 v24, v4

    .line 101
    .line 102
    move-object v4, v0

    .line 103
    move-object/from16 v0, v24

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_4
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    new-instance v1, LN6/a$b;

    .line 110
    .line 111
    invoke-direct {v1}, LN6/a$b;-><init>()V

    .line 112
    .line 113
    .line 114
    sget-object v4, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 115
    .line 116
    invoke-virtual {v1, v4}, LN6/a$b;->e(LN6/g$c;)V

    .line 117
    .line 118
    .line 119
    sget-object v4, LN6/l$a;->BY_RECENTLY_ADDED:LN6/l$a;

    .line 120
    .line 121
    sget-object v12, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 122
    .line 123
    new-instance v13, LN6/l;

    .line 124
    .line 125
    invoke-direct {v13, v4, v12}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 126
    .line 127
    .line 128
    iput-object v13, v1, LN6/h$a;->a:LN6/l;

    .line 129
    .line 130
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    if-eqz v4, :cond_5

    .line 135
    .line 136
    invoke-virtual {v1}, LN6/a$b;->a()LN6/g;

    .line 137
    .line 138
    .line 139
    move-result-object v12

    .line 140
    invoke-interface {v4, v12}, Lcom/apple/android/medialibrary/library/MediaLibrary;->v(LN6/g;)Lzh/m;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    goto :goto_1

    .line 145
    :cond_5
    move-object v4, v11

    .line 146
    :goto_1
    iput-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 147
    .line 148
    iput-object v1, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 149
    .line 150
    iput v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->label:I

    .line 151
    .line 152
    invoke-static {v4, v2}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    if-ne v4, v3, :cond_6

    .line 157
    .line 158
    goto/16 :goto_6

    .line 159
    .line 160
    :cond_6
    move-object/from16 v24, v4

    .line 161
    .line 162
    move-object v4, v1

    .line 163
    move-object/from16 v1, v24

    .line 164
    .line 165
    :goto_2
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 169
    .line 170
    :try_start_0
    invoke-static {v1, v10, v11, v8}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 171
    .line 172
    .line 173
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 174
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 175
    .line 176
    .line 177
    sget-object v1, LN6/l$a;->BY_DATE_PLAYED:LN6/l$a;

    .line 178
    .line 179
    sget-object v12, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 180
    .line 181
    new-instance v13, LN6/l;

    .line 182
    .line 183
    invoke-direct {v13, v1, v12}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 184
    .line 185
    .line 186
    iput-object v13, v4, LN6/h$a;->a:LN6/l;

    .line 187
    .line 188
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    if-eqz v1, :cond_7

    .line 193
    .line 194
    invoke-virtual {v4}, LN6/a$b;->a()LN6/g;

    .line 195
    .line 196
    .line 197
    move-result-object v12

    .line 198
    invoke-interface {v1, v12}, Lcom/apple/android/medialibrary/library/MediaLibrary;->v(LN6/g;)Lzh/m;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    goto :goto_3

    .line 203
    :cond_7
    move-object v1, v11

    .line 204
    :goto_3
    iput-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 205
    .line 206
    iput-object v4, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 207
    .line 208
    iput-object v5, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$2:Ljava/lang/Object;

    .line 209
    .line 210
    iput v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->label:I

    .line 211
    .line 212
    invoke-static {v1, v2}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    if-ne v1, v3, :cond_8

    .line 217
    .line 218
    goto :goto_6

    .line 219
    :cond_8
    move-object/from16 v24, v5

    .line 220
    .line 221
    move-object v5, v0

    .line 222
    move-object/from16 v0, v24

    .line 223
    .line 224
    :goto_4
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 228
    .line 229
    :try_start_1
    invoke-static {v1, v10, v11, v8}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 230
    .line 231
    .line 232
    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 233
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 234
    .line 235
    .line 236
    sget-object v1, LN6/l$a;->BY_PLAYBACK_INFO:LN6/l$a;

    .line 237
    .line 238
    sget-object v12, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 239
    .line 240
    new-instance v13, LN6/l;

    .line 241
    .line 242
    invoke-direct {v13, v1, v12}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 243
    .line 244
    .line 245
    iput-object v13, v4, LN6/h$a;->a:LN6/l;

    .line 246
    .line 247
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    if-eqz v1, :cond_9

    .line 252
    .line 253
    invoke-virtual {v4}, LN6/a$b;->a()LN6/g;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    invoke-interface {v1, v4}, Lcom/apple/android/medialibrary/library/MediaLibrary;->v(LN6/g;)Lzh/m;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    goto :goto_5

    .line 262
    :cond_9
    move-object v1, v11

    .line 263
    :goto_5
    iput-object v0, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 264
    .line 265
    iput-object v7, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 266
    .line 267
    iput-object v11, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->L$2:Ljava/lang/Object;

    .line 268
    .line 269
    iput v6, v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$1;->label:I

    .line 270
    .line 271
    invoke-static {v1, v2}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    if-ne v1, v3, :cond_a

    .line 276
    .line 277
    :goto_6
    return-object v3

    .line 278
    :cond_a
    move-object v2, v0

    .line 279
    move-object v0, v7

    .line 280
    :goto_7
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 284
    .line 285
    :try_start_2
    invoke-static {v1, v10, v11, v8}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 286
    .line 287
    .line 288
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 289
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 290
    .line 291
    .line 292
    if-eqz v2, :cond_b

    .line 293
    .line 294
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    if-nez v1, :cond_c

    .line 299
    .line 300
    :cond_b
    new-array v1, v10, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 301
    .line 302
    :cond_c
    if-eqz v0, :cond_d

    .line 303
    .line 304
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    if-nez v0, :cond_e

    .line 309
    .line 310
    :cond_d
    new-array v0, v10, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 311
    .line 312
    :cond_e
    invoke-static {v1, v0}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    if-eqz v3, :cond_f

    .line 317
    .line 318
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    if-nez v1, :cond_10

    .line 323
    .line 324
    :cond_f
    new-array v1, v10, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 325
    .line 326
    :cond_10
    invoke-static {v0, v1}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    new-instance v1, Ljava/util/HashSet;

    .line 331
    .line 332
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 333
    .line 334
    .line 335
    new-instance v2, Ljava/util/ArrayList;

    .line 336
    .line 337
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 338
    .line 339
    .line 340
    array-length v3, v0

    .line 341
    move v4, v10

    .line 342
    :goto_8
    if-ge v4, v3, :cond_12

    .line 343
    .line 344
    aget-object v5, v0, v4

    .line 345
    .line 346
    move-object v6, v5

    .line 347
    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 348
    .line 349
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v6

    .line 353
    invoke-virtual {v1, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 354
    .line 355
    .line 356
    move-result v6

    .line 357
    if-eqz v6, :cond_11

    .line 358
    .line 359
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    :cond_11
    add-int/lit8 v4, v4, 0x1

    .line 363
    .line 364
    goto :goto_8

    .line 365
    :cond_12
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 370
    .line 371
    .line 372
    move-result v1

    .line 373
    if-eqz v1, :cond_24

    .line 374
    .line 375
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 380
    .line 381
    const-string v3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album"

    .line 382
    .line 383
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 387
    .line 388
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes"

    .line 393
    .line 394
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 395
    .line 396
    .line 397
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 398
    .line 399
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDateAdded()J

    .line 400
    .line 401
    .line 402
    move-result-wide v5

    .line 403
    :goto_9
    move-wide v14, v5

    .line 404
    :cond_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    if-eqz v1, :cond_14

    .line 409
    .line 410
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 415
    .line 416
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 420
    .line 421
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 422
    .line 423
    .line 424
    move-result-object v1

    .line 425
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 429
    .line 430
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDateAdded()J

    .line 431
    .line 432
    .line 433
    move-result-wide v5

    .line 434
    cmp-long v1, v14, v5

    .line 435
    .line 436
    if-gez v1, :cond_13

    .line 437
    .line 438
    goto :goto_9

    .line 439
    :cond_14
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 444
    .line 445
    .line 446
    move-result v1

    .line 447
    if-eqz v1, :cond_23

    .line 448
    .line 449
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v1

    .line 453
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 454
    .line 455
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 459
    .line 460
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 461
    .line 462
    .line 463
    move-result-object v1

    .line 464
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 468
    .line 469
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDateAdded()J

    .line 470
    .line 471
    .line 472
    move-result-wide v5

    .line 473
    :goto_a
    move-wide v12, v5

    .line 474
    :cond_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 475
    .line 476
    .line 477
    move-result v1

    .line 478
    if-eqz v1, :cond_16

    .line 479
    .line 480
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 485
    .line 486
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 490
    .line 491
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 492
    .line 493
    .line 494
    move-result-object v1

    .line 495
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 499
    .line 500
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDateAdded()J

    .line 501
    .line 502
    .line 503
    move-result-wide v5

    .line 504
    cmp-long v1, v12, v5

    .line 505
    .line 506
    if-lez v1, :cond_15

    .line 507
    .line 508
    goto :goto_a

    .line 509
    :cond_16
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 514
    .line 515
    .line 516
    move-result v1

    .line 517
    if-eqz v1, :cond_22

    .line 518
    .line 519
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v1

    .line 523
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 524
    .line 525
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 529
    .line 530
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 531
    .line 532
    .line 533
    move-result-object v1

    .line 534
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 538
    .line 539
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDatePlayed()J

    .line 540
    .line 541
    .line 542
    move-result-wide v5

    .line 543
    :goto_b
    move-wide/from16 v18, v5

    .line 544
    .line 545
    :cond_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 546
    .line 547
    .line 548
    move-result v1

    .line 549
    if-eqz v1, :cond_18

    .line 550
    .line 551
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v1

    .line 555
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 556
    .line 557
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 561
    .line 562
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 563
    .line 564
    .line 565
    move-result-object v1

    .line 566
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 570
    .line 571
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDatePlayed()J

    .line 572
    .line 573
    .line 574
    move-result-wide v5

    .line 575
    cmp-long v1, v18, v5

    .line 576
    .line 577
    if-gez v1, :cond_17

    .line 578
    .line 579
    goto :goto_b

    .line 580
    :cond_18
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 581
    .line 582
    .line 583
    move-result-object v0

    .line 584
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 585
    .line 586
    .line 587
    move-result v1

    .line 588
    if-eqz v1, :cond_21

    .line 589
    .line 590
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v1

    .line 594
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 595
    .line 596
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 597
    .line 598
    .line 599
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 600
    .line 601
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 602
    .line 603
    .line 604
    move-result-object v1

    .line 605
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 606
    .line 607
    .line 608
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 609
    .line 610
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDatePlayed()J

    .line 611
    .line 612
    .line 613
    move-result-wide v5

    .line 614
    :goto_c
    move-wide/from16 v16, v5

    .line 615
    .line 616
    :cond_19
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 617
    .line 618
    .line 619
    move-result v1

    .line 620
    if-eqz v1, :cond_1a

    .line 621
    .line 622
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 623
    .line 624
    .line 625
    move-result-object v1

    .line 626
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 627
    .line 628
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 629
    .line 630
    .line 631
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 632
    .line 633
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 634
    .line 635
    .line 636
    move-result-object v1

    .line 637
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 638
    .line 639
    .line 640
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 641
    .line 642
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLatestItemDatePlayed()J

    .line 643
    .line 644
    .line 645
    move-result-wide v5

    .line 646
    cmp-long v1, v16, v5

    .line 647
    .line 648
    if-lez v1, :cond_19

    .line 649
    .line 650
    goto :goto_c

    .line 651
    :cond_1a
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 652
    .line 653
    .line 654
    move-result-object v0

    .line 655
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 656
    .line 657
    .line 658
    move-result v1

    .line 659
    if-eqz v1, :cond_20

    .line 660
    .line 661
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 662
    .line 663
    .line 664
    move-result-object v1

    .line 665
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 666
    .line 667
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 668
    .line 669
    .line 670
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 671
    .line 672
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 673
    .line 674
    .line 675
    move-result-object v1

    .line 676
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 677
    .line 678
    .line 679
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 680
    .line 681
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getItemPlayCount()J

    .line 682
    .line 683
    .line 684
    move-result-wide v5

    .line 685
    :goto_d
    move-wide/from16 v22, v5

    .line 686
    .line 687
    :cond_1b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 688
    .line 689
    .line 690
    move-result v1

    .line 691
    if-eqz v1, :cond_1c

    .line 692
    .line 693
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v1

    .line 697
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 698
    .line 699
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 700
    .line 701
    .line 702
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 703
    .line 704
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 705
    .line 706
    .line 707
    move-result-object v1

    .line 708
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 709
    .line 710
    .line 711
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 712
    .line 713
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getItemPlayCount()J

    .line 714
    .line 715
    .line 716
    move-result-wide v5

    .line 717
    cmp-long v1, v22, v5

    .line 718
    .line 719
    if-gez v1, :cond_1b

    .line 720
    .line 721
    goto :goto_d

    .line 722
    :cond_1c
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 723
    .line 724
    .line 725
    move-result-object v0

    .line 726
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 727
    .line 728
    .line 729
    move-result v1

    .line 730
    if-eqz v1, :cond_1f

    .line 731
    .line 732
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v1

    .line 736
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 737
    .line 738
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 739
    .line 740
    .line 741
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 742
    .line 743
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 744
    .line 745
    .line 746
    move-result-object v1

    .line 747
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 748
    .line 749
    .line 750
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 751
    .line 752
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getItemPlayCount()J

    .line 753
    .line 754
    .line 755
    move-result-wide v5

    .line 756
    :goto_e
    move-wide/from16 v20, v5

    .line 757
    .line 758
    :cond_1d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 759
    .line 760
    .line 761
    move-result v1

    .line 762
    if-eqz v1, :cond_1e

    .line 763
    .line 764
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 765
    .line 766
    .line 767
    move-result-object v1

    .line 768
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 769
    .line 770
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 771
    .line 772
    .line 773
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 774
    .line 775
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 776
    .line 777
    .line 778
    move-result-object v1

    .line 779
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 780
    .line 781
    .line 782
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 783
    .line 784
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getItemPlayCount()J

    .line 785
    .line 786
    .line 787
    move-result-wide v5

    .line 788
    cmp-long v1, v20, v5

    .line 789
    .line 790
    if-lez v1, :cond_1d

    .line 791
    .line 792
    goto :goto_e

    .line 793
    :cond_1e
    new-instance v11, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;

    .line 794
    .line 795
    invoke-direct/range {v11 .. v23}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1;-><init>(JJJJJJ)V

    .line 796
    .line 797
    .line 798
    invoke-static {v2, v11}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 799
    .line 800
    .line 801
    move-result-object v0

    .line 802
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 803
    .line 804
    .line 805
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 806
    .line 807
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 808
    .line 809
    .line 810
    check-cast v0, Ljava/util/Collection;

    .line 811
    .line 812
    new-array v2, v10, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 813
    .line 814
    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 815
    .line 816
    .line 817
    move-result-object v0

    .line 818
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 819
    .line 820
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 821
    .line 822
    .line 823
    return-object v1

    .line 824
    :cond_1f
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 825
    .line 826
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 827
    .line 828
    .line 829
    throw v0

    .line 830
    :cond_20
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 831
    .line 832
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 833
    .line 834
    .line 835
    throw v0

    .line 836
    :cond_21
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 837
    .line 838
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 839
    .line 840
    .line 841
    throw v0

    .line 842
    :cond_22
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 843
    .line 844
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 845
    .line 846
    .line 847
    throw v0

    .line 848
    :cond_23
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 849
    .line 850
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 851
    .line 852
    .line 853
    throw v0

    .line 854
    :cond_24
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 855
    .line 856
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 857
    .line 858
    .line 859
    throw v0

    .line 860
    :catchall_0
    move-exception v0

    .line 861
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 862
    .line 863
    .line 864
    throw v0

    .line 865
    :catchall_1
    move-exception v0

    .line 866
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 867
    .line 868
    .line 869
    throw v0

    .line 870
    :catchall_2
    move-exception v0

    .line 871
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 872
    .line 873
    .line 874
    throw v0
.end method

.method private final queryArtistsByRelevance(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 30
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    instance-of v3, v1, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;

    .line 7
    .line 8
    if-eqz v3, :cond_0

    .line 9
    .line 10
    move-object v3, v1

    .line 11
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;

    .line 12
    .line 13
    iget v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->label:I

    .line 14
    .line 15
    const/high16 v5, -0x80000000

    .line 16
    .line 17
    and-int v6, v4, v5

    .line 18
    .line 19
    if-eqz v6, :cond_0

    .line 20
    .line 21
    sub-int/2addr v4, v5

    .line 22
    iput v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->label:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;

    .line 26
    .line 27
    invoke-direct {v3, v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->result:Ljava/lang/Object;

    .line 31
    .line 32
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 33
    .line 34
    iget v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->label:I

    .line 35
    .line 36
    const/4 v6, 0x4

    .line 37
    const/4 v7, 0x3

    .line 38
    const/4 v8, 0x2

    .line 39
    const/4 v9, 0x6

    .line 40
    const-string v10, "toSuspendable(...)"

    .line 41
    .line 42
    const/4 v11, 0x0

    .line 43
    const/4 v12, 0x0

    .line 44
    if-eqz v5, :cond_5

    .line 45
    .line 46
    if-eq v5, v2, :cond_4

    .line 47
    .line 48
    if-eq v5, v8, :cond_3

    .line 49
    .line 50
    if-eq v5, v7, :cond_2

    .line 51
    .line 52
    if-ne v5, v6, :cond_1

    .line 53
    .line 54
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$2:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 57
    .line 58
    iget-object v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 61
    .line 62
    iget-object v3, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 65
    .line 66
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_9

    .line 70
    .line 71
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_2
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$3:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 82
    .line 83
    iget-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$2:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 86
    .line 87
    iget-object v7, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v7, LN6/b$a;

    .line 90
    .line 91
    iget-object v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v8, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 94
    .line 95
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    move-object v13, v0

    .line 99
    move-object v0, v5

    .line 100
    goto/16 :goto_6

    .line 101
    .line 102
    :cond_3
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$2:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 105
    .line 106
    iget-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v5, LN6/b$a;

    .line 109
    .line 110
    iget-object v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v8, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 113
    .line 114
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    goto/16 :goto_4

    .line 118
    .line 119
    :cond_4
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v0, LN6/b$a;

    .line 122
    .line 123
    iget-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 126
    .line 127
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    move-object/from16 v29, v1

    .line 131
    .line 132
    move-object v1, v0

    .line 133
    move-object v0, v5

    .line 134
    move-object/from16 v5, v29

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    new-instance v1, LN6/b$a;

    .line 141
    .line 142
    invoke-direct {v1}, LN6/b$a;-><init>()V

    .line 143
    .line 144
    .line 145
    sget-object v5, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 146
    .line 147
    invoke-virtual {v5}, LN6/g$c;->a()I

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    iput v5, v1, LN6/b$a;->m:I

    .line 152
    .line 153
    sget-object v5, LN6/l$a;->BY_RECENTLY_ADDED:LN6/l$a;

    .line 154
    .line 155
    sget-object v13, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 156
    .line 157
    new-instance v14, LN6/l;

    .line 158
    .line 159
    invoke-direct {v14, v5, v13}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 160
    .line 161
    .line 162
    iput-object v14, v1, LN6/h$a;->a:LN6/l;

    .line 163
    .line 164
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    if-eqz v5, :cond_6

    .line 169
    .line 170
    new-instance v13, LN6/b;

    .line 171
    .line 172
    invoke-direct {v13, v1}, LN6/b;-><init>(LN6/b$a;)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v5, v13}, Lcom/apple/android/medialibrary/library/MediaLibrary;->h(LN6/g;)Lzh/m;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    goto :goto_1

    .line 180
    :cond_6
    move-object v5, v12

    .line 181
    :goto_1
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 182
    .line 183
    iput-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 184
    .line 185
    iput v2, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->label:I

    .line 186
    .line 187
    invoke-static {v5, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    if-ne v5, v4, :cond_7

    .line 192
    .line 193
    goto/16 :goto_8

    .line 194
    .line 195
    :cond_7
    :goto_2
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    check-cast v5, Lcom/apple/android/medialibrary/results/l;

    .line 199
    .line 200
    :try_start_0
    invoke-static {v5, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 201
    .line 202
    .line 203
    move-result-object v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 204
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 205
    .line 206
    .line 207
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 208
    .line 209
    sget-object v5, LN6/l$a;->BY_DATE_PLAYED:LN6/l$a;

    .line 210
    .line 211
    sget-object v14, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 212
    .line 213
    new-instance v15, LN6/l;

    .line 214
    .line 215
    invoke-direct {v15, v5, v14}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 216
    .line 217
    .line 218
    iput-object v15, v1, LN6/h$a;->a:LN6/l;

    .line 219
    .line 220
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    if-eqz v5, :cond_8

    .line 225
    .line 226
    new-instance v14, LN6/b;

    .line 227
    .line 228
    invoke-direct {v14, v1}, LN6/b;-><init>(LN6/b$a;)V

    .line 229
    .line 230
    .line 231
    invoke-interface {v5, v14}, Lcom/apple/android/medialibrary/library/MediaLibrary;->h(LN6/g;)Lzh/m;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    goto :goto_3

    .line 236
    :cond_8
    move-object v5, v12

    .line 237
    :goto_3
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 238
    .line 239
    iput-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 240
    .line 241
    iput-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$2:Ljava/lang/Object;

    .line 242
    .line 243
    iput v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->label:I

    .line 244
    .line 245
    invoke-static {v5, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    if-ne v5, v4, :cond_9

    .line 250
    .line 251
    goto/16 :goto_8

    .line 252
    .line 253
    :cond_9
    move-object v8, v5

    .line 254
    move-object v5, v1

    .line 255
    move-object v1, v8

    .line 256
    move-object v8, v0

    .line 257
    move-object v0, v13

    .line 258
    :goto_4
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 262
    .line 263
    :try_start_1
    invoke-static {v1, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 264
    .line 265
    .line 266
    move-result-object v13
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 267
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 268
    .line 269
    .line 270
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 271
    .line 272
    sget-object v1, LN6/l$a;->BY_PLAYBACK_INFO:LN6/l$a;

    .line 273
    .line 274
    sget-object v14, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 275
    .line 276
    new-instance v15, LN6/l;

    .line 277
    .line 278
    invoke-direct {v15, v1, v14}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 279
    .line 280
    .line 281
    iput-object v15, v5, LN6/h$a;->a:LN6/l;

    .line 282
    .line 283
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    if-eqz v1, :cond_a

    .line 288
    .line 289
    new-instance v14, LN6/b;

    .line 290
    .line 291
    invoke-direct {v14, v5}, LN6/b;-><init>(LN6/b$a;)V

    .line 292
    .line 293
    .line 294
    invoke-interface {v1, v14}, Lcom/apple/android/medialibrary/library/MediaLibrary;->h(LN6/g;)Lzh/m;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    goto :goto_5

    .line 299
    :cond_a
    move-object v1, v12

    .line 300
    :goto_5
    iput-object v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 301
    .line 302
    iput-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 303
    .line 304
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$2:Ljava/lang/Object;

    .line 305
    .line 306
    iput-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$3:Ljava/lang/Object;

    .line 307
    .line 308
    iput v7, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->label:I

    .line 309
    .line 310
    invoke-static {v1, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    if-ne v1, v4, :cond_b

    .line 315
    .line 316
    goto :goto_8

    .line 317
    :cond_b
    move-object v7, v5

    .line 318
    :goto_6
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 322
    .line 323
    :try_start_2
    invoke-static {v1, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 324
    .line 325
    .line 326
    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 327
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 328
    .line 329
    .line 330
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 331
    .line 332
    sget-object v1, LN6/l$a;->BY_RECENTLY_DOWNLOADED:LN6/l$a;

    .line 333
    .line 334
    sget-object v14, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 335
    .line 336
    new-instance v15, LN6/l;

    .line 337
    .line 338
    invoke-direct {v15, v1, v14}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 339
    .line 340
    .line 341
    iput-object v15, v7, LN6/h$a;->a:LN6/l;

    .line 342
    .line 343
    sget-object v1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 344
    .line 345
    iput-object v1, v7, LN6/h$a;->c:LN6/g$a;

    .line 346
    .line 347
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    if-eqz v1, :cond_c

    .line 352
    .line 353
    new-instance v8, LN6/b;

    .line 354
    .line 355
    invoke-direct {v8, v7}, LN6/b;-><init>(LN6/b$a;)V

    .line 356
    .line 357
    .line 358
    invoke-interface {v1, v8}, Lcom/apple/android/medialibrary/library/MediaLibrary;->h(LN6/g;)Lzh/m;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    goto :goto_7

    .line 363
    :cond_c
    move-object v1, v12

    .line 364
    :goto_7
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$0:Ljava/lang/Object;

    .line 365
    .line 366
    iput-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$1:Ljava/lang/Object;

    .line 367
    .line 368
    iput-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$2:Ljava/lang/Object;

    .line 369
    .line 370
    iput-object v12, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->L$3:Ljava/lang/Object;

    .line 371
    .line 372
    iput v6, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$1;->label:I

    .line 373
    .line 374
    invoke-static {v1, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    if-ne v1, v4, :cond_d

    .line 379
    .line 380
    :goto_8
    return-object v4

    .line 381
    :cond_d
    move-object v3, v0

    .line 382
    move-object v0, v5

    .line 383
    move-object v4, v13

    .line 384
    :goto_9
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 388
    .line 389
    :try_start_3
    invoke-static {v1, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 390
    .line 391
    .line 392
    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 393
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 394
    .line 395
    .line 396
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 397
    .line 398
    if-eqz v3, :cond_e

    .line 399
    .line 400
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    if-nez v1, :cond_f

    .line 405
    .line 406
    :cond_e
    new-array v1, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 407
    .line 408
    :cond_f
    if-eqz v4, :cond_10

    .line 409
    .line 410
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 411
    .line 412
    .line 413
    move-result-object v3

    .line 414
    if-nez v3, :cond_11

    .line 415
    .line 416
    :cond_10
    new-array v3, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 417
    .line 418
    :cond_11
    invoke-static {v1, v3}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    if-eqz v0, :cond_12

    .line 423
    .line 424
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    if-nez v0, :cond_13

    .line 429
    .line 430
    :cond_12
    new-array v0, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 431
    .line 432
    :cond_13
    invoke-static {v1, v0}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    if-eqz v5, :cond_14

    .line 437
    .line 438
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 439
    .line 440
    .line 441
    move-result-object v1

    .line 442
    if-nez v1, :cond_15

    .line 443
    .line 444
    :cond_14
    new-array v1, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 445
    .line 446
    :cond_15
    invoke-static {v0, v1}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    move-result-object v0

    .line 450
    new-instance v1, Ljava/util/HashSet;

    .line 451
    .line 452
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 453
    .line 454
    .line 455
    new-instance v3, Ljava/util/ArrayList;

    .line 456
    .line 457
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 458
    .line 459
    .line 460
    array-length v4, v0

    .line 461
    move v5, v11

    .line 462
    :goto_a
    if-ge v5, v4, :cond_17

    .line 463
    .line 464
    aget-object v6, v0, v5

    .line 465
    .line 466
    move-object v7, v6

    .line 467
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 468
    .line 469
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v7

    .line 473
    invoke-virtual {v1, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    move-result v7

    .line 477
    if-eqz v7, :cond_16

    .line 478
    .line 479
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    :cond_16
    add-int/2addr v5, v2

    .line 483
    goto :goto_a

    .line 484
    :cond_17
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 489
    .line 490
    .line 491
    move-result v1

    .line 492
    if-eqz v1, :cond_2f

    .line 493
    .line 494
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v1

    .line 498
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 499
    .line 500
    const-string v2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist"

    .line 501
    .line 502
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 503
    .line 504
    .line 505
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 506
    .line 507
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 508
    .line 509
    .line 510
    move-result-object v1

    .line 511
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes"

    .line 512
    .line 513
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 514
    .line 515
    .line 516
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 517
    .line 518
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDateAdded()J

    .line 519
    .line 520
    .line 521
    move-result-wide v5

    .line 522
    :goto_b
    move-wide v15, v5

    .line 523
    :cond_18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 524
    .line 525
    .line 526
    move-result v1

    .line 527
    if-eqz v1, :cond_19

    .line 528
    .line 529
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object v1

    .line 533
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 534
    .line 535
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 536
    .line 537
    .line 538
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 539
    .line 540
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 541
    .line 542
    .line 543
    move-result-object v1

    .line 544
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 548
    .line 549
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDateAdded()J

    .line 550
    .line 551
    .line 552
    move-result-wide v5

    .line 553
    cmp-long v1, v15, v5

    .line 554
    .line 555
    if-gez v1, :cond_18

    .line 556
    .line 557
    goto :goto_b

    .line 558
    :cond_19
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 559
    .line 560
    .line 561
    move-result-object v0

    .line 562
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 563
    .line 564
    .line 565
    move-result v1

    .line 566
    if-eqz v1, :cond_2e

    .line 567
    .line 568
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    move-result-object v1

    .line 572
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 573
    .line 574
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 575
    .line 576
    .line 577
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 578
    .line 579
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 580
    .line 581
    .line 582
    move-result-object v1

    .line 583
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 587
    .line 588
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDateAdded()J

    .line 589
    .line 590
    .line 591
    move-result-wide v5

    .line 592
    :goto_c
    move-wide v13, v5

    .line 593
    :cond_1a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 594
    .line 595
    .line 596
    move-result v1

    .line 597
    if-eqz v1, :cond_1b

    .line 598
    .line 599
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 604
    .line 605
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 606
    .line 607
    .line 608
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 609
    .line 610
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 611
    .line 612
    .line 613
    move-result-object v1

    .line 614
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 615
    .line 616
    .line 617
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 618
    .line 619
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDateAdded()J

    .line 620
    .line 621
    .line 622
    move-result-wide v5

    .line 623
    cmp-long v1, v13, v5

    .line 624
    .line 625
    if-lez v1, :cond_1a

    .line 626
    .line 627
    goto :goto_c

    .line 628
    :cond_1b
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 629
    .line 630
    .line 631
    move-result-object v0

    .line 632
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 633
    .line 634
    .line 635
    move-result v1

    .line 636
    if-eqz v1, :cond_2d

    .line 637
    .line 638
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 639
    .line 640
    .line 641
    move-result-object v1

    .line 642
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 643
    .line 644
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 648
    .line 649
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 650
    .line 651
    .line 652
    move-result-object v1

    .line 653
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 654
    .line 655
    .line 656
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 657
    .line 658
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDatePlayed()J

    .line 659
    .line 660
    .line 661
    move-result-wide v5

    .line 662
    :goto_d
    move-wide/from16 v19, v5

    .line 663
    .line 664
    :cond_1c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 665
    .line 666
    .line 667
    move-result v1

    .line 668
    if-eqz v1, :cond_1d

    .line 669
    .line 670
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    move-result-object v1

    .line 674
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 675
    .line 676
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 677
    .line 678
    .line 679
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 680
    .line 681
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 682
    .line 683
    .line 684
    move-result-object v1

    .line 685
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 686
    .line 687
    .line 688
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 689
    .line 690
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDatePlayed()J

    .line 691
    .line 692
    .line 693
    move-result-wide v5

    .line 694
    cmp-long v1, v19, v5

    .line 695
    .line 696
    if-gez v1, :cond_1c

    .line 697
    .line 698
    goto :goto_d

    .line 699
    :cond_1d
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 700
    .line 701
    .line 702
    move-result-object v0

    .line 703
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 704
    .line 705
    .line 706
    move-result v1

    .line 707
    if-eqz v1, :cond_2c

    .line 708
    .line 709
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 710
    .line 711
    .line 712
    move-result-object v1

    .line 713
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 714
    .line 715
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 716
    .line 717
    .line 718
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 719
    .line 720
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 721
    .line 722
    .line 723
    move-result-object v1

    .line 724
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 725
    .line 726
    .line 727
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 728
    .line 729
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDatePlayed()J

    .line 730
    .line 731
    .line 732
    move-result-wide v5

    .line 733
    :goto_e
    move-wide/from16 v17, v5

    .line 734
    .line 735
    :cond_1e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 736
    .line 737
    .line 738
    move-result v1

    .line 739
    if-eqz v1, :cond_1f

    .line 740
    .line 741
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 742
    .line 743
    .line 744
    move-result-object v1

    .line 745
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 746
    .line 747
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 748
    .line 749
    .line 750
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 751
    .line 752
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 753
    .line 754
    .line 755
    move-result-object v1

    .line 756
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 757
    .line 758
    .line 759
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 760
    .line 761
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDatePlayed()J

    .line 762
    .line 763
    .line 764
    move-result-wide v5

    .line 765
    cmp-long v1, v17, v5

    .line 766
    .line 767
    if-lez v1, :cond_1e

    .line 768
    .line 769
    goto :goto_e

    .line 770
    :cond_1f
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 771
    .line 772
    .line 773
    move-result-object v0

    .line 774
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 775
    .line 776
    .line 777
    move-result v1

    .line 778
    if-eqz v1, :cond_2b

    .line 779
    .line 780
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 781
    .line 782
    .line 783
    move-result-object v1

    .line 784
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 785
    .line 786
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 787
    .line 788
    .line 789
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 790
    .line 791
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 792
    .line 793
    .line 794
    move-result-object v1

    .line 795
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 796
    .line 797
    .line 798
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 799
    .line 800
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getItemPlayCount()J

    .line 801
    .line 802
    .line 803
    move-result-wide v5

    .line 804
    :goto_f
    move-wide/from16 v23, v5

    .line 805
    .line 806
    :cond_20
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 807
    .line 808
    .line 809
    move-result v1

    .line 810
    if-eqz v1, :cond_21

    .line 811
    .line 812
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 813
    .line 814
    .line 815
    move-result-object v1

    .line 816
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 817
    .line 818
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 819
    .line 820
    .line 821
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 822
    .line 823
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 824
    .line 825
    .line 826
    move-result-object v1

    .line 827
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 828
    .line 829
    .line 830
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 831
    .line 832
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getItemPlayCount()J

    .line 833
    .line 834
    .line 835
    move-result-wide v5

    .line 836
    cmp-long v1, v23, v5

    .line 837
    .line 838
    if-gez v1, :cond_20

    .line 839
    .line 840
    goto :goto_f

    .line 841
    :cond_21
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 842
    .line 843
    .line 844
    move-result-object v0

    .line 845
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 846
    .line 847
    .line 848
    move-result v1

    .line 849
    if-eqz v1, :cond_2a

    .line 850
    .line 851
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 852
    .line 853
    .line 854
    move-result-object v1

    .line 855
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 856
    .line 857
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 858
    .line 859
    .line 860
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 861
    .line 862
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 863
    .line 864
    .line 865
    move-result-object v1

    .line 866
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 867
    .line 868
    .line 869
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 870
    .line 871
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getItemPlayCount()J

    .line 872
    .line 873
    .line 874
    move-result-wide v5

    .line 875
    :goto_10
    move-wide/from16 v21, v5

    .line 876
    .line 877
    :cond_22
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 878
    .line 879
    .line 880
    move-result v1

    .line 881
    if-eqz v1, :cond_23

    .line 882
    .line 883
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 884
    .line 885
    .line 886
    move-result-object v1

    .line 887
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 888
    .line 889
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 890
    .line 891
    .line 892
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 893
    .line 894
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 895
    .line 896
    .line 897
    move-result-object v1

    .line 898
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 899
    .line 900
    .line 901
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 902
    .line 903
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getItemPlayCount()J

    .line 904
    .line 905
    .line 906
    move-result-wide v5

    .line 907
    cmp-long v1, v21, v5

    .line 908
    .line 909
    if-lez v1, :cond_22

    .line 910
    .line 911
    goto :goto_10

    .line 912
    :cond_23
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 913
    .line 914
    .line 915
    move-result-object v0

    .line 916
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 917
    .line 918
    .line 919
    move-result v1

    .line 920
    if-eqz v1, :cond_29

    .line 921
    .line 922
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 923
    .line 924
    .line 925
    move-result-object v1

    .line 926
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 927
    .line 928
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 929
    .line 930
    .line 931
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 932
    .line 933
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 934
    .line 935
    .line 936
    move-result-object v1

    .line 937
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 938
    .line 939
    .line 940
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 941
    .line 942
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDateDownloaded()J

    .line 943
    .line 944
    .line 945
    move-result-wide v5

    .line 946
    :goto_11
    move-wide/from16 v27, v5

    .line 947
    .line 948
    :cond_24
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 949
    .line 950
    .line 951
    move-result v1

    .line 952
    if-eqz v1, :cond_25

    .line 953
    .line 954
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 955
    .line 956
    .line 957
    move-result-object v1

    .line 958
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 959
    .line 960
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 961
    .line 962
    .line 963
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 964
    .line 965
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 966
    .line 967
    .line 968
    move-result-object v1

    .line 969
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 970
    .line 971
    .line 972
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 973
    .line 974
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDateDownloaded()J

    .line 975
    .line 976
    .line 977
    move-result-wide v5

    .line 978
    cmp-long v1, v27, v5

    .line 979
    .line 980
    if-gez v1, :cond_24

    .line 981
    .line 982
    goto :goto_11

    .line 983
    :cond_25
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 984
    .line 985
    .line 986
    move-result-object v0

    .line 987
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 988
    .line 989
    .line 990
    move-result v1

    .line 991
    if-eqz v1, :cond_28

    .line 992
    .line 993
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 994
    .line 995
    .line 996
    move-result-object v1

    .line 997
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 998
    .line 999
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1000
    .line 1001
    .line 1002
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 1003
    .line 1004
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v1

    .line 1008
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1009
    .line 1010
    .line 1011
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 1012
    .line 1013
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDateDownloaded()J

    .line 1014
    .line 1015
    .line 1016
    move-result-wide v5

    .line 1017
    :goto_12
    move-wide/from16 v25, v5

    .line 1018
    .line 1019
    :cond_26
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1020
    .line 1021
    .line 1022
    move-result v1

    .line 1023
    if-eqz v1, :cond_27

    .line 1024
    .line 1025
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1026
    .line 1027
    .line 1028
    move-result-object v1

    .line 1029
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1030
    .line 1031
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1032
    .line 1033
    .line 1034
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 1035
    .line 1036
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v1

    .line 1040
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1041
    .line 1042
    .line 1043
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;

    .line 1044
    .line 1045
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;->getLatestItemDateDownloaded()J

    .line 1046
    .line 1047
    .line 1048
    move-result-wide v5

    .line 1049
    cmp-long v1, v25, v5

    .line 1050
    .line 1051
    if-lez v1, :cond_26

    .line 1052
    .line 1053
    goto :goto_12

    .line 1054
    :cond_27
    new-instance v12, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$$inlined$sortedByDescending$1;

    .line 1055
    .line 1056
    invoke-direct/range {v12 .. v28}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryArtistsByRelevance$$inlined$sortedByDescending$1;-><init>(JJJJJJJJ)V

    .line 1057
    .line 1058
    .line 1059
    invoke-static {v3, v12}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v0

    .line 1063
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1064
    .line 1065
    .line 1066
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 1067
    .line 1068
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 1069
    .line 1070
    .line 1071
    check-cast v0, Ljava/util/Collection;

    .line 1072
    .line 1073
    new-array v2, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1074
    .line 1075
    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v0

    .line 1079
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1080
    .line 1081
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 1082
    .line 1083
    .line 1084
    return-object v1

    .line 1085
    :cond_28
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1086
    .line 1087
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1088
    .line 1089
    .line 1090
    throw v0

    .line 1091
    :cond_29
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1092
    .line 1093
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1094
    .line 1095
    .line 1096
    throw v0

    .line 1097
    :cond_2a
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1098
    .line 1099
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1100
    .line 1101
    .line 1102
    throw v0

    .line 1103
    :cond_2b
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1104
    .line 1105
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1106
    .line 1107
    .line 1108
    throw v0

    .line 1109
    :cond_2c
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1110
    .line 1111
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1112
    .line 1113
    .line 1114
    throw v0

    .line 1115
    :cond_2d
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1116
    .line 1117
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1118
    .line 1119
    .line 1120
    throw v0

    .line 1121
    :cond_2e
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1122
    .line 1123
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1124
    .line 1125
    .line 1126
    throw v0

    .line 1127
    :cond_2f
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1128
    .line 1129
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1130
    .line 1131
    .line 1132
    throw v0

    .line 1133
    :catchall_0
    move-exception v0

    .line 1134
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1135
    .line 1136
    .line 1137
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1138
    .line 1139
    throw v0

    .line 1140
    :catchall_1
    move-exception v0

    .line 1141
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1142
    .line 1143
    .line 1144
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1145
    .line 1146
    throw v0

    .line 1147
    :catchall_2
    move-exception v0

    .line 1148
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1149
    .line 1150
    .line 1151
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1152
    .line 1153
    throw v0

    .line 1154
    :catchall_3
    move-exception v0

    .line 1155
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1156
    .line 1157
    .line 1158
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1159
    .line 1160
    throw v0
.end method

.method private static final queryArtworkForItems$lambda$0(Ljava/lang/Throwable;)Lv6/a;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method private static final queryArtworkForItems$lambda$1(Ljava/lang/Throwable;)Lv6/a;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method private final queryByRelevanceOrEmpty(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Ljava/lang/String;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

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
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :try_start_1
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1;->L$0:Ljava/lang/Object;

    .line 56
    .line 57
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1;->label:I

    .line 58
    .line 59
    invoke-interface {p2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-ne p0, p3, :cond_3

    .line 64
    .line 65
    return-object p3

    .line 66
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 67
    .line 68
    return-object p0

    .line 69
    :catch_0
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-static {p0}, LNj/u0;->i(Lei/e;)V

    .line 74
    .line 75
    .line 76
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 77
    .line 78
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 79
    .line 80
    .line 81
    return-object p0
.end method

.method private final queryContainersByRelevance(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 30
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    instance-of v3, v1, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;

    .line 7
    .line 8
    if-eqz v3, :cond_0

    .line 9
    .line 10
    move-object v3, v1

    .line 11
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;

    .line 12
    .line 13
    iget v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->label:I

    .line 14
    .line 15
    const/high16 v5, -0x80000000

    .line 16
    .line 17
    and-int v6, v4, v5

    .line 18
    .line 19
    if-eqz v6, :cond_0

    .line 20
    .line 21
    sub-int/2addr v4, v5

    .line 22
    iput v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->label:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;

    .line 26
    .line 27
    invoke-direct {v3, v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->result:Ljava/lang/Object;

    .line 31
    .line 32
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 33
    .line 34
    iget v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->label:I

    .line 35
    .line 36
    const/4 v6, 0x4

    .line 37
    const/4 v7, 0x3

    .line 38
    const/4 v8, 0x2

    .line 39
    const/4 v9, 0x6

    .line 40
    const-string v10, "toSuspendable(...)"

    .line 41
    .line 42
    const/4 v11, 0x0

    .line 43
    const/4 v12, 0x0

    .line 44
    if-eqz v5, :cond_5

    .line 45
    .line 46
    if-eq v5, v2, :cond_4

    .line 47
    .line 48
    if-eq v5, v8, :cond_3

    .line 49
    .line 50
    if-eq v5, v7, :cond_2

    .line 51
    .line 52
    if-ne v5, v6, :cond_1

    .line 53
    .line 54
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$2:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 57
    .line 58
    iget-object v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$1:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 61
    .line 62
    iget-object v3, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$0:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 65
    .line 66
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_9

    .line 70
    .line 71
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_2
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$3:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 82
    .line 83
    iget-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$2:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 86
    .line 87
    iget-object v7, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$1:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v7, LN6/i$a;

    .line 90
    .line 91
    iget-object v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v8, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 94
    .line 95
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    move-object v13, v0

    .line 99
    move-object v0, v5

    .line 100
    goto/16 :goto_6

    .line 101
    .line 102
    :cond_3
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$2:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 105
    .line 106
    iget-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$1:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v5, LN6/i$a;

    .line 109
    .line 110
    iget-object v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$0:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v8, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 113
    .line 114
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    goto/16 :goto_4

    .line 118
    .line 119
    :cond_4
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$1:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v0, LN6/i$a;

    .line 122
    .line 123
    iget-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$0:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 126
    .line 127
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    move-object/from16 v29, v1

    .line 131
    .line 132
    move-object v1, v0

    .line 133
    move-object v0, v5

    .line 134
    move-object/from16 v5, v29

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    new-instance v1, LN6/i$a;

    .line 141
    .line 142
    invoke-direct {v1}, LN6/i$a;-><init>()V

    .line 143
    .line 144
    .line 145
    iput-boolean v2, v1, LN6/i$a;->p:Z

    .line 146
    .line 147
    sget-object v5, LN6/l$a;->BY_DATE_ADDED:LN6/l$a;

    .line 148
    .line 149
    sget-object v13, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 150
    .line 151
    new-instance v14, LN6/l;

    .line 152
    .line 153
    invoke-direct {v14, v5, v13}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 154
    .line 155
    .line 156
    iput-object v14, v1, LN6/h$a;->a:LN6/l;

    .line 157
    .line 158
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    if-eqz v5, :cond_6

    .line 163
    .line 164
    invoke-virtual {v1}, LN6/i$a;->a()LN6/g;

    .line 165
    .line 166
    .line 167
    move-result-object v13

    .line 168
    invoke-interface {v5, v13}, Lcom/apple/android/medialibrary/library/MediaLibrary;->R(LN6/g;)Lzh/m;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    goto :goto_1

    .line 173
    :cond_6
    move-object v5, v12

    .line 174
    :goto_1
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$0:Ljava/lang/Object;

    .line 175
    .line 176
    iput-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$1:Ljava/lang/Object;

    .line 177
    .line 178
    iput v2, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->label:I

    .line 179
    .line 180
    invoke-static {v5, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    if-ne v5, v4, :cond_7

    .line 185
    .line 186
    goto/16 :goto_8

    .line 187
    .line 188
    :cond_7
    :goto_2
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    check-cast v5, Lcom/apple/android/medialibrary/results/l;

    .line 192
    .line 193
    :try_start_0
    invoke-static {v5, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 194
    .line 195
    .line 196
    move-result-object v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 197
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 198
    .line 199
    .line 200
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 201
    .line 202
    sget-object v5, LN6/l$a;->BY_DATE_PLAYED:LN6/l$a;

    .line 203
    .line 204
    sget-object v14, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 205
    .line 206
    new-instance v15, LN6/l;

    .line 207
    .line 208
    invoke-direct {v15, v5, v14}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 209
    .line 210
    .line 211
    iput-object v15, v1, LN6/h$a;->a:LN6/l;

    .line 212
    .line 213
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    if-eqz v5, :cond_8

    .line 218
    .line 219
    invoke-virtual {v1}, LN6/i$a;->a()LN6/g;

    .line 220
    .line 221
    .line 222
    move-result-object v14

    .line 223
    invoke-interface {v5, v14}, Lcom/apple/android/medialibrary/library/MediaLibrary;->R(LN6/g;)Lzh/m;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    goto :goto_3

    .line 228
    :cond_8
    move-object v5, v12

    .line 229
    :goto_3
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$0:Ljava/lang/Object;

    .line 230
    .line 231
    iput-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$1:Ljava/lang/Object;

    .line 232
    .line 233
    iput-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$2:Ljava/lang/Object;

    .line 234
    .line 235
    iput v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->label:I

    .line 236
    .line 237
    invoke-static {v5, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    if-ne v5, v4, :cond_9

    .line 242
    .line 243
    goto/16 :goto_8

    .line 244
    .line 245
    :cond_9
    move-object v8, v5

    .line 246
    move-object v5, v1

    .line 247
    move-object v1, v8

    .line 248
    move-object v8, v0

    .line 249
    move-object v0, v13

    .line 250
    :goto_4
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 254
    .line 255
    :try_start_1
    invoke-static {v1, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 256
    .line 257
    .line 258
    move-result-object v13
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 259
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 260
    .line 261
    .line 262
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 263
    .line 264
    sget-object v1, LN6/l$a;->BY_DATE_MODIFIED:LN6/l$a;

    .line 265
    .line 266
    sget-object v14, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 267
    .line 268
    new-instance v15, LN6/l;

    .line 269
    .line 270
    invoke-direct {v15, v1, v14}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 271
    .line 272
    .line 273
    iput-object v15, v5, LN6/h$a;->a:LN6/l;

    .line 274
    .line 275
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    if-eqz v1, :cond_a

    .line 280
    .line 281
    invoke-virtual {v5}, LN6/i$a;->a()LN6/g;

    .line 282
    .line 283
    .line 284
    move-result-object v14

    .line 285
    invoke-interface {v1, v14}, Lcom/apple/android/medialibrary/library/MediaLibrary;->R(LN6/g;)Lzh/m;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    goto :goto_5

    .line 290
    :cond_a
    move-object v1, v12

    .line 291
    :goto_5
    iput-object v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$0:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$1:Ljava/lang/Object;

    .line 294
    .line 295
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$2:Ljava/lang/Object;

    .line 296
    .line 297
    iput-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$3:Ljava/lang/Object;

    .line 298
    .line 299
    iput v7, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->label:I

    .line 300
    .line 301
    invoke-static {v1, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    if-ne v1, v4, :cond_b

    .line 306
    .line 307
    goto :goto_8

    .line 308
    :cond_b
    move-object v7, v5

    .line 309
    :goto_6
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 313
    .line 314
    :try_start_2
    invoke-static {v1, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 315
    .line 316
    .line 317
    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 318
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 319
    .line 320
    .line 321
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 322
    .line 323
    sget-object v1, LN6/l$a;->BY_PLAYBACK_INFO:LN6/l$a;

    .line 324
    .line 325
    sget-object v14, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 326
    .line 327
    new-instance v15, LN6/l;

    .line 328
    .line 329
    invoke-direct {v15, v1, v14}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 330
    .line 331
    .line 332
    iput-object v15, v7, LN6/h$a;->a:LN6/l;

    .line 333
    .line 334
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    if-eqz v1, :cond_c

    .line 339
    .line 340
    invoke-virtual {v7}, LN6/i$a;->a()LN6/g;

    .line 341
    .line 342
    .line 343
    move-result-object v7

    .line 344
    invoke-interface {v1, v7}, Lcom/apple/android/medialibrary/library/MediaLibrary;->R(LN6/g;)Lzh/m;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    goto :goto_7

    .line 349
    :cond_c
    move-object v1, v12

    .line 350
    :goto_7
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$0:Ljava/lang/Object;

    .line 351
    .line 352
    iput-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$1:Ljava/lang/Object;

    .line 353
    .line 354
    iput-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$2:Ljava/lang/Object;

    .line 355
    .line 356
    iput-object v12, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->L$3:Ljava/lang/Object;

    .line 357
    .line 358
    iput v6, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$1;->label:I

    .line 359
    .line 360
    invoke-static {v1, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    if-ne v1, v4, :cond_d

    .line 365
    .line 366
    :goto_8
    return-object v4

    .line 367
    :cond_d
    move-object v3, v0

    .line 368
    move-object v0, v5

    .line 369
    move-object v4, v13

    .line 370
    :goto_9
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 374
    .line 375
    :try_start_3
    invoke-static {v1, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 376
    .line 377
    .line 378
    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 379
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 380
    .line 381
    .line 382
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 383
    .line 384
    if-eqz v3, :cond_e

    .line 385
    .line 386
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 387
    .line 388
    .line 389
    move-result-object v1

    .line 390
    if-nez v1, :cond_f

    .line 391
    .line 392
    :cond_e
    new-array v1, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 393
    .line 394
    :cond_f
    if-eqz v4, :cond_10

    .line 395
    .line 396
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 397
    .line 398
    .line 399
    move-result-object v3

    .line 400
    if-nez v3, :cond_11

    .line 401
    .line 402
    :cond_10
    new-array v3, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 403
    .line 404
    :cond_11
    invoke-static {v1, v3}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    if-eqz v0, :cond_12

    .line 409
    .line 410
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    if-nez v0, :cond_13

    .line 415
    .line 416
    :cond_12
    new-array v0, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 417
    .line 418
    :cond_13
    invoke-static {v1, v0}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    if-eqz v5, :cond_14

    .line 423
    .line 424
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 425
    .line 426
    .line 427
    move-result-object v1

    .line 428
    if-nez v1, :cond_15

    .line 429
    .line 430
    :cond_14
    new-array v1, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 431
    .line 432
    :cond_15
    invoke-static {v0, v1}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    new-instance v1, Ljava/util/HashSet;

    .line 437
    .line 438
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 439
    .line 440
    .line 441
    new-instance v3, Ljava/util/ArrayList;

    .line 442
    .line 443
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 444
    .line 445
    .line 446
    array-length v4, v0

    .line 447
    move v5, v11

    .line 448
    :goto_a
    if-ge v5, v4, :cond_17

    .line 449
    .line 450
    aget-object v6, v0, v5

    .line 451
    .line 452
    move-object v7, v6

    .line 453
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 454
    .line 455
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v7

    .line 459
    invoke-virtual {v1, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    move-result v7

    .line 463
    if-eqz v7, :cond_16

    .line 464
    .line 465
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    :cond_16
    add-int/2addr v5, v2

    .line 469
    goto :goto_a

    .line 470
    :cond_17
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 475
    .line 476
    .line 477
    move-result v1

    .line 478
    if-eqz v1, :cond_2f

    .line 479
    .line 480
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 485
    .line 486
    const-string v2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist"

    .line 487
    .line 488
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 492
    .line 493
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes"

    .line 498
    .line 499
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 503
    .line 504
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getDateCreated()J

    .line 505
    .line 506
    .line 507
    move-result-wide v5

    .line 508
    :goto_b
    move-wide v15, v5

    .line 509
    :cond_18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 510
    .line 511
    .line 512
    move-result v1

    .line 513
    if-eqz v1, :cond_19

    .line 514
    .line 515
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 520
    .line 521
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 522
    .line 523
    .line 524
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 525
    .line 526
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 534
    .line 535
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getDateCreated()J

    .line 536
    .line 537
    .line 538
    move-result-wide v5

    .line 539
    cmp-long v1, v15, v5

    .line 540
    .line 541
    if-gez v1, :cond_18

    .line 542
    .line 543
    goto :goto_b

    .line 544
    :cond_19
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 545
    .line 546
    .line 547
    move-result-object v0

    .line 548
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 549
    .line 550
    .line 551
    move-result v1

    .line 552
    if-eqz v1, :cond_2e

    .line 553
    .line 554
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v1

    .line 558
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 559
    .line 560
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 561
    .line 562
    .line 563
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 564
    .line 565
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 566
    .line 567
    .line 568
    move-result-object v1

    .line 569
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 570
    .line 571
    .line 572
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 573
    .line 574
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getDateCreated()J

    .line 575
    .line 576
    .line 577
    move-result-wide v5

    .line 578
    :goto_c
    move-wide v13, v5

    .line 579
    :cond_1a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 580
    .line 581
    .line 582
    move-result v1

    .line 583
    if-eqz v1, :cond_1b

    .line 584
    .line 585
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v1

    .line 589
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 590
    .line 591
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 592
    .line 593
    .line 594
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 595
    .line 596
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 597
    .line 598
    .line 599
    move-result-object v1

    .line 600
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 601
    .line 602
    .line 603
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 604
    .line 605
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getDateCreated()J

    .line 606
    .line 607
    .line 608
    move-result-wide v5

    .line 609
    cmp-long v1, v13, v5

    .line 610
    .line 611
    if-lez v1, :cond_1a

    .line 612
    .line 613
    goto :goto_c

    .line 614
    :cond_1b
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 619
    .line 620
    .line 621
    move-result v1

    .line 622
    if-eqz v1, :cond_2d

    .line 623
    .line 624
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 625
    .line 626
    .line 627
    move-result-object v1

    .line 628
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 629
    .line 630
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 631
    .line 632
    .line 633
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 634
    .line 635
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 636
    .line 637
    .line 638
    move-result-object v1

    .line 639
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 643
    .line 644
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastDatePlayed()J

    .line 645
    .line 646
    .line 647
    move-result-wide v5

    .line 648
    :goto_d
    move-wide/from16 v19, v5

    .line 649
    .line 650
    :cond_1c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 651
    .line 652
    .line 653
    move-result v1

    .line 654
    if-eqz v1, :cond_1d

    .line 655
    .line 656
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 657
    .line 658
    .line 659
    move-result-object v1

    .line 660
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 661
    .line 662
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 663
    .line 664
    .line 665
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 666
    .line 667
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 668
    .line 669
    .line 670
    move-result-object v1

    .line 671
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 675
    .line 676
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastDatePlayed()J

    .line 677
    .line 678
    .line 679
    move-result-wide v5

    .line 680
    cmp-long v1, v19, v5

    .line 681
    .line 682
    if-gez v1, :cond_1c

    .line 683
    .line 684
    goto :goto_d

    .line 685
    :cond_1d
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 686
    .line 687
    .line 688
    move-result-object v0

    .line 689
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 690
    .line 691
    .line 692
    move-result v1

    .line 693
    if-eqz v1, :cond_2c

    .line 694
    .line 695
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 696
    .line 697
    .line 698
    move-result-object v1

    .line 699
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 700
    .line 701
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 702
    .line 703
    .line 704
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 705
    .line 706
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 707
    .line 708
    .line 709
    move-result-object v1

    .line 710
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 711
    .line 712
    .line 713
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 714
    .line 715
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastDatePlayed()J

    .line 716
    .line 717
    .line 718
    move-result-wide v5

    .line 719
    :goto_e
    move-wide/from16 v17, v5

    .line 720
    .line 721
    :cond_1e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 722
    .line 723
    .line 724
    move-result v1

    .line 725
    if-eqz v1, :cond_1f

    .line 726
    .line 727
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    move-result-object v1

    .line 731
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 732
    .line 733
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 734
    .line 735
    .line 736
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 737
    .line 738
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 739
    .line 740
    .line 741
    move-result-object v1

    .line 742
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 743
    .line 744
    .line 745
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 746
    .line 747
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastDatePlayed()J

    .line 748
    .line 749
    .line 750
    move-result-wide v5

    .line 751
    cmp-long v1, v17, v5

    .line 752
    .line 753
    if-lez v1, :cond_1e

    .line 754
    .line 755
    goto :goto_e

    .line 756
    :cond_1f
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 757
    .line 758
    .line 759
    move-result-object v0

    .line 760
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 761
    .line 762
    .line 763
    move-result v1

    .line 764
    if-eqz v1, :cond_2b

    .line 765
    .line 766
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 767
    .line 768
    .line 769
    move-result-object v1

    .line 770
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 771
    .line 772
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 773
    .line 774
    .line 775
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 776
    .line 777
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 778
    .line 779
    .line 780
    move-result-object v1

    .line 781
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 782
    .line 783
    .line 784
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 785
    .line 786
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getPlayCount()J

    .line 787
    .line 788
    .line 789
    move-result-wide v5

    .line 790
    :goto_f
    move-wide/from16 v23, v5

    .line 791
    .line 792
    :cond_20
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 793
    .line 794
    .line 795
    move-result v1

    .line 796
    if-eqz v1, :cond_21

    .line 797
    .line 798
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 799
    .line 800
    .line 801
    move-result-object v1

    .line 802
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 803
    .line 804
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 805
    .line 806
    .line 807
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 808
    .line 809
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 810
    .line 811
    .line 812
    move-result-object v1

    .line 813
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 814
    .line 815
    .line 816
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 817
    .line 818
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getPlayCount()J

    .line 819
    .line 820
    .line 821
    move-result-wide v5

    .line 822
    cmp-long v1, v23, v5

    .line 823
    .line 824
    if-gez v1, :cond_20

    .line 825
    .line 826
    goto :goto_f

    .line 827
    :cond_21
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 828
    .line 829
    .line 830
    move-result-object v0

    .line 831
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 832
    .line 833
    .line 834
    move-result v1

    .line 835
    if-eqz v1, :cond_2a

    .line 836
    .line 837
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 838
    .line 839
    .line 840
    move-result-object v1

    .line 841
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 842
    .line 843
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 844
    .line 845
    .line 846
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 847
    .line 848
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 849
    .line 850
    .line 851
    move-result-object v1

    .line 852
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 853
    .line 854
    .line 855
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 856
    .line 857
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getPlayCount()J

    .line 858
    .line 859
    .line 860
    move-result-wide v5

    .line 861
    :goto_10
    move-wide/from16 v21, v5

    .line 862
    .line 863
    :cond_22
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 864
    .line 865
    .line 866
    move-result v1

    .line 867
    if-eqz v1, :cond_23

    .line 868
    .line 869
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 870
    .line 871
    .line 872
    move-result-object v1

    .line 873
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 874
    .line 875
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 876
    .line 877
    .line 878
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 879
    .line 880
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 881
    .line 882
    .line 883
    move-result-object v1

    .line 884
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 885
    .line 886
    .line 887
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 888
    .line 889
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getPlayCount()J

    .line 890
    .line 891
    .line 892
    move-result-wide v5

    .line 893
    cmp-long v1, v21, v5

    .line 894
    .line 895
    if-lez v1, :cond_22

    .line 896
    .line 897
    goto :goto_10

    .line 898
    :cond_23
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 899
    .line 900
    .line 901
    move-result-object v0

    .line 902
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 903
    .line 904
    .line 905
    move-result v1

    .line 906
    if-eqz v1, :cond_29

    .line 907
    .line 908
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 909
    .line 910
    .line 911
    move-result-object v1

    .line 912
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 913
    .line 914
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 915
    .line 916
    .line 917
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 918
    .line 919
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 920
    .line 921
    .line 922
    move-result-object v1

    .line 923
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 924
    .line 925
    .line 926
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 927
    .line 928
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastModifiedDate()J

    .line 929
    .line 930
    .line 931
    move-result-wide v5

    .line 932
    :goto_11
    move-wide/from16 v27, v5

    .line 933
    .line 934
    :cond_24
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 935
    .line 936
    .line 937
    move-result v1

    .line 938
    if-eqz v1, :cond_25

    .line 939
    .line 940
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 941
    .line 942
    .line 943
    move-result-object v1

    .line 944
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 945
    .line 946
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 947
    .line 948
    .line 949
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 950
    .line 951
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 952
    .line 953
    .line 954
    move-result-object v1

    .line 955
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 956
    .line 957
    .line 958
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 959
    .line 960
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastModifiedDate()J

    .line 961
    .line 962
    .line 963
    move-result-wide v5

    .line 964
    cmp-long v1, v27, v5

    .line 965
    .line 966
    if-gez v1, :cond_24

    .line 967
    .line 968
    goto :goto_11

    .line 969
    :cond_25
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 970
    .line 971
    .line 972
    move-result-object v0

    .line 973
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 974
    .line 975
    .line 976
    move-result v1

    .line 977
    if-eqz v1, :cond_28

    .line 978
    .line 979
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 980
    .line 981
    .line 982
    move-result-object v1

    .line 983
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 984
    .line 985
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 986
    .line 987
    .line 988
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 989
    .line 990
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 991
    .line 992
    .line 993
    move-result-object v1

    .line 994
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 995
    .line 996
    .line 997
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 998
    .line 999
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastModifiedDate()J

    .line 1000
    .line 1001
    .line 1002
    move-result-wide v5

    .line 1003
    :goto_12
    move-wide/from16 v25, v5

    .line 1004
    .line 1005
    :cond_26
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1006
    .line 1007
    .line 1008
    move-result v1

    .line 1009
    if-eqz v1, :cond_27

    .line 1010
    .line 1011
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v1

    .line 1015
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1016
    .line 1017
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1018
    .line 1019
    .line 1020
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 1021
    .line 1022
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v1

    .line 1026
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1027
    .line 1028
    .line 1029
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 1030
    .line 1031
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->getLastModifiedDate()J

    .line 1032
    .line 1033
    .line 1034
    move-result-wide v5

    .line 1035
    cmp-long v1, v25, v5

    .line 1036
    .line 1037
    if-lez v1, :cond_26

    .line 1038
    .line 1039
    goto :goto_12

    .line 1040
    :cond_27
    new-instance v12, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;

    .line 1041
    .line 1042
    invoke-direct/range {v12 .. v28}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1;-><init>(JJJJJJJJ)V

    .line 1043
    .line 1044
    .line 1045
    invoke-static {v3, v12}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v0

    .line 1049
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1050
    .line 1051
    .line 1052
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 1053
    .line 1054
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 1055
    .line 1056
    .line 1057
    check-cast v0, Ljava/util/Collection;

    .line 1058
    .line 1059
    new-array v2, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1060
    .line 1061
    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v0

    .line 1065
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1066
    .line 1067
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 1068
    .line 1069
    .line 1070
    return-object v1

    .line 1071
    :cond_28
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1072
    .line 1073
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1074
    .line 1075
    .line 1076
    throw v0

    .line 1077
    :cond_29
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1078
    .line 1079
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1080
    .line 1081
    .line 1082
    throw v0

    .line 1083
    :cond_2a
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1084
    .line 1085
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1086
    .line 1087
    .line 1088
    throw v0

    .line 1089
    :cond_2b
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1090
    .line 1091
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1092
    .line 1093
    .line 1094
    throw v0

    .line 1095
    :cond_2c
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1096
    .line 1097
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1098
    .line 1099
    .line 1100
    throw v0

    .line 1101
    :cond_2d
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1102
    .line 1103
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1104
    .line 1105
    .line 1106
    throw v0

    .line 1107
    :cond_2e
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1108
    .line 1109
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1110
    .line 1111
    .line 1112
    throw v0

    .line 1113
    :cond_2f
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1114
    .line 1115
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1116
    .line 1117
    .line 1118
    throw v0

    .line 1119
    :catchall_0
    move-exception v0

    .line 1120
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1121
    .line 1122
    .line 1123
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1124
    .line 1125
    throw v0

    .line 1126
    :catchall_1
    move-exception v0

    .line 1127
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1128
    .line 1129
    .line 1130
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1131
    .line 1132
    throw v0

    .line 1133
    :catchall_2
    move-exception v0

    .line 1134
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1135
    .line 1136
    .line 1137
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1138
    .line 1139
    throw v0

    .line 1140
    :catchall_3
    move-exception v0

    .line 1141
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1142
    .line 1143
    .line 1144
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1145
    .line 1146
    throw v0
.end method

.method public static synthetic queryItemsFromAlbum$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LM6/d;LN6/g;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryItemsFromAlbum(LM6/d;LN6/g;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic queryItemsFromPlaylist$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LM6/d;LN6/g;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->queryItemsFromPlaylist(LM6/d;LN6/g;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final queryTracksByRelevance(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 30
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    instance-of v3, v1, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;

    .line 7
    .line 8
    if-eqz v3, :cond_0

    .line 9
    .line 10
    move-object v3, v1

    .line 11
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;

    .line 12
    .line 13
    iget v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->label:I

    .line 14
    .line 15
    const/high16 v5, -0x80000000

    .line 16
    .line 17
    and-int v6, v4, v5

    .line 18
    .line 19
    if-eqz v6, :cond_0

    .line 20
    .line 21
    sub-int/2addr v4, v5

    .line 22
    iput v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->label:I

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;

    .line 26
    .line 27
    invoke-direct {v3, v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->result:Ljava/lang/Object;

    .line 31
    .line 32
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 33
    .line 34
    iget v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->label:I

    .line 35
    .line 36
    const/4 v6, 0x4

    .line 37
    const/4 v7, 0x3

    .line 38
    const/4 v8, 0x2

    .line 39
    const/4 v9, 0x6

    .line 40
    const-string v10, "toSuspendable(...)"

    .line 41
    .line 42
    const/4 v11, 0x0

    .line 43
    const/4 v12, 0x0

    .line 44
    if-eqz v5, :cond_5

    .line 45
    .line 46
    if-eq v5, v2, :cond_4

    .line 47
    .line 48
    if-eq v5, v8, :cond_3

    .line 49
    .line 50
    if-eq v5, v7, :cond_2

    .line 51
    .line 52
    if-ne v5, v6, :cond_1

    .line 53
    .line 54
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$2:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 57
    .line 58
    iget-object v4, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$1:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 61
    .line 62
    iget-object v3, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$0:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 65
    .line 66
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_9

    .line 70
    .line 71
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_2
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$3:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 82
    .line 83
    iget-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$2:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 86
    .line 87
    iget-object v7, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$1:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v7, LN6/f$a;

    .line 90
    .line 91
    iget-object v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v8, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 94
    .line 95
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    move-object v13, v0

    .line 99
    move-object v0, v5

    .line 100
    goto/16 :goto_6

    .line 101
    .line 102
    :cond_3
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$2:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 105
    .line 106
    iget-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$1:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v5, LN6/f$a;

    .line 109
    .line 110
    iget-object v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$0:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v8, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 113
    .line 114
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    goto/16 :goto_4

    .line 118
    .line 119
    :cond_4
    iget-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$1:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v0, LN6/f$a;

    .line 122
    .line 123
    iget-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$0:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast v5, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 126
    .line 127
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    move-object/from16 v29, v1

    .line 131
    .line 132
    move-object v1, v0

    .line 133
    move-object v0, v5

    .line 134
    move-object/from16 v5, v29

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    new-instance v1, LN6/f$a;

    .line 141
    .line 142
    invoke-direct {v1}, LN6/f$a;-><init>()V

    .line 143
    .line 144
    .line 145
    sget-object v5, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 146
    .line 147
    invoke-virtual {v1, v5}, LN6/f$a;->c(LN6/g$c;)V

    .line 148
    .line 149
    .line 150
    sget-object v5, LN6/l$a;->BY_RECENTLY_ADDED:LN6/l$a;

    .line 151
    .line 152
    sget-object v13, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 153
    .line 154
    new-instance v14, LN6/l;

    .line 155
    .line 156
    invoke-direct {v14, v5, v13}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 157
    .line 158
    .line 159
    iput-object v14, v1, LN6/h$a;->a:LN6/l;

    .line 160
    .line 161
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    if-eqz v5, :cond_6

    .line 166
    .line 167
    new-instance v13, LN6/f;

    .line 168
    .line 169
    invoke-direct {v13, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 170
    .line 171
    .line 172
    invoke-interface {v5, v13}, Lcom/apple/android/medialibrary/library/MediaLibrary;->g(LN6/g;)Lzh/m;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    goto :goto_1

    .line 177
    :cond_6
    move-object v5, v12

    .line 178
    :goto_1
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$0:Ljava/lang/Object;

    .line 179
    .line 180
    iput-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$1:Ljava/lang/Object;

    .line 181
    .line 182
    iput v2, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->label:I

    .line 183
    .line 184
    invoke-static {v5, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    if-ne v5, v4, :cond_7

    .line 189
    .line 190
    goto/16 :goto_8

    .line 191
    .line 192
    :cond_7
    :goto_2
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    check-cast v5, Lcom/apple/android/medialibrary/results/l;

    .line 196
    .line 197
    :try_start_0
    invoke-static {v5, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 198
    .line 199
    .line 200
    move-result-object v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 201
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 202
    .line 203
    .line 204
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    sget-object v5, LN6/l$a;->BY_DATE_PLAYED:LN6/l$a;

    .line 207
    .line 208
    sget-object v14, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 209
    .line 210
    new-instance v15, LN6/l;

    .line 211
    .line 212
    invoke-direct {v15, v5, v14}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 213
    .line 214
    .line 215
    iput-object v15, v1, LN6/h$a;->a:LN6/l;

    .line 216
    .line 217
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 218
    .line 219
    .line 220
    move-result-object v5

    .line 221
    if-eqz v5, :cond_8

    .line 222
    .line 223
    new-instance v14, LN6/f;

    .line 224
    .line 225
    invoke-direct {v14, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 226
    .line 227
    .line 228
    invoke-interface {v5, v14}, Lcom/apple/android/medialibrary/library/MediaLibrary;->g(LN6/g;)Lzh/m;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    goto :goto_3

    .line 233
    :cond_8
    move-object v5, v12

    .line 234
    :goto_3
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$0:Ljava/lang/Object;

    .line 235
    .line 236
    iput-object v1, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$1:Ljava/lang/Object;

    .line 237
    .line 238
    iput-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$2:Ljava/lang/Object;

    .line 239
    .line 240
    iput v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->label:I

    .line 241
    .line 242
    invoke-static {v5, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    if-ne v5, v4, :cond_9

    .line 247
    .line 248
    goto/16 :goto_8

    .line 249
    .line 250
    :cond_9
    move-object v8, v5

    .line 251
    move-object v5, v1

    .line 252
    move-object v1, v8

    .line 253
    move-object v8, v0

    .line 254
    move-object v0, v13

    .line 255
    :goto_4
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 259
    .line 260
    :try_start_1
    invoke-static {v1, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 261
    .line 262
    .line 263
    move-result-object v13
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 264
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 265
    .line 266
    .line 267
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 268
    .line 269
    sget-object v1, LN6/l$a;->BY_PLAYBACK_INFO:LN6/l$a;

    .line 270
    .line 271
    sget-object v14, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 272
    .line 273
    new-instance v15, LN6/l;

    .line 274
    .line 275
    invoke-direct {v15, v1, v14}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 276
    .line 277
    .line 278
    iput-object v15, v5, LN6/h$a;->a:LN6/l;

    .line 279
    .line 280
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    if-eqz v1, :cond_a

    .line 285
    .line 286
    new-instance v14, LN6/f;

    .line 287
    .line 288
    invoke-direct {v14, v5}, LN6/f;-><init>(LN6/f$a;)V

    .line 289
    .line 290
    .line 291
    invoke-interface {v1, v14}, Lcom/apple/android/medialibrary/library/MediaLibrary;->g(LN6/g;)Lzh/m;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    goto :goto_5

    .line 296
    :cond_a
    move-object v1, v12

    .line 297
    :goto_5
    iput-object v8, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$0:Ljava/lang/Object;

    .line 298
    .line 299
    iput-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$1:Ljava/lang/Object;

    .line 300
    .line 301
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$2:Ljava/lang/Object;

    .line 302
    .line 303
    iput-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$3:Ljava/lang/Object;

    .line 304
    .line 305
    iput v7, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->label:I

    .line 306
    .line 307
    invoke-static {v1, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    if-ne v1, v4, :cond_b

    .line 312
    .line 313
    goto :goto_8

    .line 314
    :cond_b
    move-object v7, v5

    .line 315
    :goto_6
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 319
    .line 320
    :try_start_2
    invoke-static {v1, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 321
    .line 322
    .line 323
    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 324
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 325
    .line 326
    .line 327
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 328
    .line 329
    sget-object v1, LN6/l$a;->BY_RECENTLY_DOWNLOADED:LN6/l$a;

    .line 330
    .line 331
    sget-object v14, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 332
    .line 333
    new-instance v15, LN6/l;

    .line 334
    .line 335
    invoke-direct {v15, v1, v14}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 336
    .line 337
    .line 338
    iput-object v15, v7, LN6/h$a;->a:LN6/l;

    .line 339
    .line 340
    sget-object v1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 341
    .line 342
    iput-object v1, v7, LN6/h$a;->c:LN6/g$a;

    .line 343
    .line 344
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    if-eqz v1, :cond_c

    .line 349
    .line 350
    new-instance v8, LN6/f;

    .line 351
    .line 352
    invoke-direct {v8, v7}, LN6/f;-><init>(LN6/f$a;)V

    .line 353
    .line 354
    .line 355
    invoke-interface {v1, v8}, Lcom/apple/android/medialibrary/library/MediaLibrary;->g(LN6/g;)Lzh/m;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    goto :goto_7

    .line 360
    :cond_c
    move-object v1, v12

    .line 361
    :goto_7
    iput-object v0, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$0:Ljava/lang/Object;

    .line 362
    .line 363
    iput-object v13, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$1:Ljava/lang/Object;

    .line 364
    .line 365
    iput-object v5, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$2:Ljava/lang/Object;

    .line 366
    .line 367
    iput-object v12, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->L$3:Ljava/lang/Object;

    .line 368
    .line 369
    iput v6, v3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$1;->label:I

    .line 370
    .line 371
    invoke-static {v1, v3}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    if-ne v1, v4, :cond_d

    .line 376
    .line 377
    :goto_8
    return-object v4

    .line 378
    :cond_d
    move-object v3, v0

    .line 379
    move-object v0, v5

    .line 380
    move-object v4, v13

    .line 381
    :goto_9
    invoke-static {v1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    check-cast v1, Lcom/apple/android/medialibrary/results/l;

    .line 385
    .line 386
    :try_start_3
    invoke-static {v1, v11, v12, v9}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 387
    .line 388
    .line 389
    move-result-object v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 390
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 391
    .line 392
    .line 393
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 394
    .line 395
    if-eqz v3, :cond_e

    .line 396
    .line 397
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    if-nez v1, :cond_f

    .line 402
    .line 403
    :cond_e
    new-array v1, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 404
    .line 405
    :cond_f
    if-eqz v4, :cond_10

    .line 406
    .line 407
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 408
    .line 409
    .line 410
    move-result-object v3

    .line 411
    if-nez v3, :cond_11

    .line 412
    .line 413
    :cond_10
    new-array v3, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 414
    .line 415
    :cond_11
    invoke-static {v1, v3}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    if-eqz v0, :cond_12

    .line 420
    .line 421
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    if-nez v0, :cond_13

    .line 426
    .line 427
    :cond_12
    new-array v0, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 428
    .line 429
    :cond_13
    invoke-static {v1, v0}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    if-eqz v5, :cond_14

    .line 434
    .line 435
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    if-nez v1, :cond_15

    .line 440
    .line 441
    :cond_14
    new-array v1, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 442
    .line 443
    :cond_15
    invoke-static {v0, v1}, Lla/f0;->F([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    new-instance v1, Ljava/util/HashSet;

    .line 448
    .line 449
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 450
    .line 451
    .line 452
    new-instance v3, Ljava/util/ArrayList;

    .line 453
    .line 454
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 455
    .line 456
    .line 457
    array-length v4, v0

    .line 458
    move v5, v11

    .line 459
    :goto_a
    if-ge v5, v4, :cond_17

    .line 460
    .line 461
    aget-object v6, v0, v5

    .line 462
    .line 463
    move-object v7, v6

    .line 464
    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 465
    .line 466
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v7

    .line 470
    invoke-virtual {v1, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 471
    .line 472
    .line 473
    move-result v7

    .line 474
    if-eqz v7, :cond_16

    .line 475
    .line 476
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    :cond_16
    add-int/2addr v5, v2

    .line 480
    goto :goto_a

    .line 481
    :cond_17
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 486
    .line 487
    .line 488
    move-result v1

    .line 489
    if-eqz v1, :cond_2f

    .line 490
    .line 491
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v1

    .line 495
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 496
    .line 497
    const-string v2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song"

    .line 498
    .line 499
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 503
    .line 504
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 505
    .line 506
    .line 507
    move-result-object v1

    .line 508
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes"

    .line 509
    .line 510
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 514
    .line 515
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDateAdded()J

    .line 516
    .line 517
    .line 518
    move-result-wide v5

    .line 519
    :goto_b
    move-wide v15, v5

    .line 520
    :cond_18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 521
    .line 522
    .line 523
    move-result v1

    .line 524
    if-eqz v1, :cond_19

    .line 525
    .line 526
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 531
    .line 532
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 536
    .line 537
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 538
    .line 539
    .line 540
    move-result-object v1

    .line 541
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 545
    .line 546
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDateAdded()J

    .line 547
    .line 548
    .line 549
    move-result-wide v5

    .line 550
    cmp-long v1, v15, v5

    .line 551
    .line 552
    if-gez v1, :cond_18

    .line 553
    .line 554
    goto :goto_b

    .line 555
    :cond_19
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 560
    .line 561
    .line 562
    move-result v1

    .line 563
    if-eqz v1, :cond_2e

    .line 564
    .line 565
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    move-result-object v1

    .line 569
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 570
    .line 571
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 575
    .line 576
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 577
    .line 578
    .line 579
    move-result-object v1

    .line 580
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 581
    .line 582
    .line 583
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 584
    .line 585
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDateAdded()J

    .line 586
    .line 587
    .line 588
    move-result-wide v5

    .line 589
    :goto_c
    move-wide v13, v5

    .line 590
    :cond_1a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 591
    .line 592
    .line 593
    move-result v1

    .line 594
    if-eqz v1, :cond_1b

    .line 595
    .line 596
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v1

    .line 600
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 601
    .line 602
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 603
    .line 604
    .line 605
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 606
    .line 607
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 608
    .line 609
    .line 610
    move-result-object v1

    .line 611
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 615
    .line 616
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDateAdded()J

    .line 617
    .line 618
    .line 619
    move-result-wide v5

    .line 620
    cmp-long v1, v13, v5

    .line 621
    .line 622
    if-lez v1, :cond_1a

    .line 623
    .line 624
    goto :goto_c

    .line 625
    :cond_1b
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 626
    .line 627
    .line 628
    move-result-object v0

    .line 629
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 630
    .line 631
    .line 632
    move-result v1

    .line 633
    if-eqz v1, :cond_2d

    .line 634
    .line 635
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 636
    .line 637
    .line 638
    move-result-object v1

    .line 639
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 640
    .line 641
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 642
    .line 643
    .line 644
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 645
    .line 646
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 647
    .line 648
    .line 649
    move-result-object v1

    .line 650
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 651
    .line 652
    .line 653
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 654
    .line 655
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDatePlayed()J

    .line 656
    .line 657
    .line 658
    move-result-wide v5

    .line 659
    :goto_d
    move-wide/from16 v19, v5

    .line 660
    .line 661
    :cond_1c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 662
    .line 663
    .line 664
    move-result v1

    .line 665
    if-eqz v1, :cond_1d

    .line 666
    .line 667
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 668
    .line 669
    .line 670
    move-result-object v1

    .line 671
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 672
    .line 673
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 674
    .line 675
    .line 676
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 677
    .line 678
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 679
    .line 680
    .line 681
    move-result-object v1

    .line 682
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 683
    .line 684
    .line 685
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 686
    .line 687
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDatePlayed()J

    .line 688
    .line 689
    .line 690
    move-result-wide v5

    .line 691
    cmp-long v1, v19, v5

    .line 692
    .line 693
    if-gez v1, :cond_1c

    .line 694
    .line 695
    goto :goto_d

    .line 696
    :cond_1d
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 697
    .line 698
    .line 699
    move-result-object v0

    .line 700
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 701
    .line 702
    .line 703
    move-result v1

    .line 704
    if-eqz v1, :cond_2c

    .line 705
    .line 706
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 707
    .line 708
    .line 709
    move-result-object v1

    .line 710
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 711
    .line 712
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 713
    .line 714
    .line 715
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 716
    .line 717
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 718
    .line 719
    .line 720
    move-result-object v1

    .line 721
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 722
    .line 723
    .line 724
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 725
    .line 726
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDatePlayed()J

    .line 727
    .line 728
    .line 729
    move-result-wide v5

    .line 730
    :goto_e
    move-wide/from16 v17, v5

    .line 731
    .line 732
    :cond_1e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 733
    .line 734
    .line 735
    move-result v1

    .line 736
    if-eqz v1, :cond_1f

    .line 737
    .line 738
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 739
    .line 740
    .line 741
    move-result-object v1

    .line 742
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 743
    .line 744
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 745
    .line 746
    .line 747
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 748
    .line 749
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 750
    .line 751
    .line 752
    move-result-object v1

    .line 753
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 754
    .line 755
    .line 756
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 757
    .line 758
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDatePlayed()J

    .line 759
    .line 760
    .line 761
    move-result-wide v5

    .line 762
    cmp-long v1, v17, v5

    .line 763
    .line 764
    if-lez v1, :cond_1e

    .line 765
    .line 766
    goto :goto_e

    .line 767
    :cond_1f
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 768
    .line 769
    .line 770
    move-result-object v0

    .line 771
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 772
    .line 773
    .line 774
    move-result v1

    .line 775
    if-eqz v1, :cond_2b

    .line 776
    .line 777
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 778
    .line 779
    .line 780
    move-result-object v1

    .line 781
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 782
    .line 783
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 784
    .line 785
    .line 786
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 787
    .line 788
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 789
    .line 790
    .line 791
    move-result-object v1

    .line 792
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 793
    .line 794
    .line 795
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 796
    .line 797
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPlayCount()J

    .line 798
    .line 799
    .line 800
    move-result-wide v5

    .line 801
    :goto_f
    move-wide/from16 v23, v5

    .line 802
    .line 803
    :cond_20
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 804
    .line 805
    .line 806
    move-result v1

    .line 807
    if-eqz v1, :cond_21

    .line 808
    .line 809
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 810
    .line 811
    .line 812
    move-result-object v1

    .line 813
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 814
    .line 815
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 816
    .line 817
    .line 818
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 819
    .line 820
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 821
    .line 822
    .line 823
    move-result-object v1

    .line 824
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 825
    .line 826
    .line 827
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 828
    .line 829
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPlayCount()J

    .line 830
    .line 831
    .line 832
    move-result-wide v5

    .line 833
    cmp-long v1, v23, v5

    .line 834
    .line 835
    if-gez v1, :cond_20

    .line 836
    .line 837
    goto :goto_f

    .line 838
    :cond_21
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 839
    .line 840
    .line 841
    move-result-object v0

    .line 842
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 843
    .line 844
    .line 845
    move-result v1

    .line 846
    if-eqz v1, :cond_2a

    .line 847
    .line 848
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 849
    .line 850
    .line 851
    move-result-object v1

    .line 852
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 853
    .line 854
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 855
    .line 856
    .line 857
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 858
    .line 859
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 860
    .line 861
    .line 862
    move-result-object v1

    .line 863
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 864
    .line 865
    .line 866
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 867
    .line 868
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPlayCount()J

    .line 869
    .line 870
    .line 871
    move-result-wide v5

    .line 872
    :goto_10
    move-wide/from16 v21, v5

    .line 873
    .line 874
    :cond_22
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 875
    .line 876
    .line 877
    move-result v1

    .line 878
    if-eqz v1, :cond_23

    .line 879
    .line 880
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 881
    .line 882
    .line 883
    move-result-object v1

    .line 884
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 885
    .line 886
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 887
    .line 888
    .line 889
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 890
    .line 891
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 892
    .line 893
    .line 894
    move-result-object v1

    .line 895
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 896
    .line 897
    .line 898
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 899
    .line 900
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPlayCount()J

    .line 901
    .line 902
    .line 903
    move-result-wide v5

    .line 904
    cmp-long v1, v21, v5

    .line 905
    .line 906
    if-lez v1, :cond_22

    .line 907
    .line 908
    goto :goto_10

    .line 909
    :cond_23
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 910
    .line 911
    .line 912
    move-result-object v0

    .line 913
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 914
    .line 915
    .line 916
    move-result v1

    .line 917
    if-eqz v1, :cond_29

    .line 918
    .line 919
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 920
    .line 921
    .line 922
    move-result-object v1

    .line 923
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 924
    .line 925
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 926
    .line 927
    .line 928
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 929
    .line 930
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 931
    .line 932
    .line 933
    move-result-object v1

    .line 934
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 935
    .line 936
    .line 937
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 938
    .line 939
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDateDownloaded()J

    .line 940
    .line 941
    .line 942
    move-result-wide v5

    .line 943
    :goto_11
    move-wide/from16 v27, v5

    .line 944
    .line 945
    :cond_24
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 946
    .line 947
    .line 948
    move-result v1

    .line 949
    if-eqz v1, :cond_25

    .line 950
    .line 951
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 952
    .line 953
    .line 954
    move-result-object v1

    .line 955
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 956
    .line 957
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 958
    .line 959
    .line 960
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 961
    .line 962
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 963
    .line 964
    .line 965
    move-result-object v1

    .line 966
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 967
    .line 968
    .line 969
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 970
    .line 971
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDateDownloaded()J

    .line 972
    .line 973
    .line 974
    move-result-wide v5

    .line 975
    cmp-long v1, v27, v5

    .line 976
    .line 977
    if-gez v1, :cond_24

    .line 978
    .line 979
    goto :goto_11

    .line 980
    :cond_25
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 981
    .line 982
    .line 983
    move-result-object v0

    .line 984
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 985
    .line 986
    .line 987
    move-result v1

    .line 988
    if-eqz v1, :cond_28

    .line 989
    .line 990
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 991
    .line 992
    .line 993
    move-result-object v1

    .line 994
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 995
    .line 996
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 997
    .line 998
    .line 999
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 1000
    .line 1001
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v1

    .line 1005
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1006
    .line 1007
    .line 1008
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1009
    .line 1010
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDateDownloaded()J

    .line 1011
    .line 1012
    .line 1013
    move-result-wide v5

    .line 1014
    :goto_12
    move-wide/from16 v25, v5

    .line 1015
    .line 1016
    :cond_26
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 1017
    .line 1018
    .line 1019
    move-result v1

    .line 1020
    if-eqz v1, :cond_27

    .line 1021
    .line 1022
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v1

    .line 1026
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1027
    .line 1028
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1029
    .line 1030
    .line 1031
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Song;

    .line 1032
    .line 1033
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 1034
    .line 1035
    .line 1036
    move-result-object v1

    .line 1037
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1038
    .line 1039
    .line 1040
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 1041
    .line 1042
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getDateDownloaded()J

    .line 1043
    .line 1044
    .line 1045
    move-result-wide v5

    .line 1046
    cmp-long v1, v25, v5

    .line 1047
    .line 1048
    if-lez v1, :cond_26

    .line 1049
    .line 1050
    goto :goto_12

    .line 1051
    :cond_27
    new-instance v12, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$$inlined$sortedByDescending$1;

    .line 1052
    .line 1053
    invoke-direct/range {v12 .. v28}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryTracksByRelevance$$inlined$sortedByDescending$1;-><init>(JJJJJJJJ)V

    .line 1054
    .line 1055
    .line 1056
    invoke-static {v3, v12}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v0

    .line 1060
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1061
    .line 1062
    .line 1063
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 1064
    .line 1065
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>()V

    .line 1066
    .line 1067
    .line 1068
    check-cast v0, Ljava/util/Collection;

    .line 1069
    .line 1070
    new-array v2, v11, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1071
    .line 1072
    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v0

    .line 1076
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 1077
    .line 1078
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setData([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 1079
    .line 1080
    .line 1081
    return-object v1

    .line 1082
    :cond_28
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1083
    .line 1084
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1085
    .line 1086
    .line 1087
    throw v0

    .line 1088
    :cond_29
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1089
    .line 1090
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1091
    .line 1092
    .line 1093
    throw v0

    .line 1094
    :cond_2a
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1095
    .line 1096
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1097
    .line 1098
    .line 1099
    throw v0

    .line 1100
    :cond_2b
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1101
    .line 1102
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1103
    .line 1104
    .line 1105
    throw v0

    .line 1106
    :cond_2c
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1107
    .line 1108
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1109
    .line 1110
    .line 1111
    throw v0

    .line 1112
    :cond_2d
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1113
    .line 1114
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1115
    .line 1116
    .line 1117
    throw v0

    .line 1118
    :cond_2e
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1119
    .line 1120
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1121
    .line 1122
    .line 1123
    throw v0

    .line 1124
    :cond_2f
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 1125
    .line 1126
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 1127
    .line 1128
    .line 1129
    throw v0

    .line 1130
    :catchall_0
    move-exception v0

    .line 1131
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1132
    .line 1133
    .line 1134
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1135
    .line 1136
    throw v0

    .line 1137
    :catchall_1
    move-exception v0

    .line 1138
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1139
    .line 1140
    .line 1141
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1142
    .line 1143
    throw v0

    .line 1144
    :catchall_2
    move-exception v0

    .line 1145
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1146
    .line 1147
    .line 1148
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1149
    .line 1150
    throw v0

    .line 1151
    :catchall_3
    move-exception v0

    .line 1152
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 1153
    .line 1154
    .line 1155
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1156
    .line 1157
    throw v0
.end method


# virtual methods
.method public final cloudServiceFlow()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lw6/c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->A()LXh/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lz9/j;->a(Lzh/i;)LQj/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final getDefaultPageSize()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->defaultPageSize:I

    .line 2
    .line 3
    return p0
.end method

.method public final getLibraryContainerSize(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getLibraryContainerSize$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getLibraryContainerSize$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getLibraryContainerSize$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getLibraryContainerSize$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getLibraryContainerSize$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getLibraryContainerSize$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getLibraryContainerSize$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getLibraryContainerSize$1;->label:I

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
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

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
    goto :goto_4

    .line 55
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    if-nez p3, :cond_4

    .line 63
    .line 64
    const/4 p3, -0x1

    .line 65
    goto :goto_1

    .line 66
    :cond_4
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 67
    .line 68
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 69
    .line 70
    .line 71
    move-result p3

    .line 72
    aget p3, v2, p3

    .line 73
    .line 74
    :goto_1
    const/4 v2, 0x0

    .line 75
    if-eq p3, v4, :cond_8

    .line 76
    .line 77
    if-eq p3, v3, :cond_5

    .line 78
    .line 79
    return-object v2

    .line 80
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    if-eqz p0, :cond_6

    .line 85
    .line 86
    invoke-interface {p0, p1, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->d(LM6/d;LN6/g;)Lzh/m;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    :cond_6
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getLibraryContainerSize$1;->label:I

    .line 91
    .line 92
    invoke-static {v2, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    if-ne p3, v1, :cond_7

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_7
    :goto_2
    check-cast p3, Lcom/apple/android/medialibrary/results/l;

    .line 100
    .line 101
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    new-instance p1, Ljava/lang/Integer;

    .line 106
    .line 107
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 108
    .line 109
    .line 110
    return-object p1

    .line 111
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-eqz p0, :cond_9

    .line 116
    .line 117
    invoke-interface {p0, p1, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->e(LM6/d;LN6/g;)Lzh/m;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    :cond_9
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$getLibraryContainerSize$1;->label:I

    .line 122
    .line 123
    invoke-static {v2, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    if-ne p3, v1, :cond_a

    .line 128
    .line 129
    :goto_3
    return-object v1

    .line 130
    :cond_a
    :goto_4
    check-cast p3, Lcom/apple/android/medialibrary/results/l;

    .line 131
    .line 132
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    new-instance p1, Ljava/lang/Integer;

    .line 137
    .line 138
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 139
    .line 140
    .line 141
    return-object p1
.end method

.method public final libraryEntityChangedFlow()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lv6/c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->y()LXh/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lz9/j;->a(Lzh/i;)LQj/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final libraryLoadFlow()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->i()LXh/c;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lz9/j;->a(Lzh/i;)LQj/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final playbackHistoryFlow()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->S()LXh/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lz9/j;->a(Lzh/i;)LQj/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final queryAlbumsFromArtist(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ALBUMS_FROM_ARTIST:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x38

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v3, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v7, p3

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryAlbumsFromComposer(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ALBUMS_FROM_COMPOSER:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x38

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v3, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v7, p3

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryAlbumsFromGenre(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ALBUMS_FROM_GENRE:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x38

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v3, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v7, p3

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryAlbumsFromLibrary(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ALBUMS_FROM_LIBRARY:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x3c

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v7, p2

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryArtistsFromLibrary(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ARTISTS_FROM_LIBRARY:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x3c

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v7, p2

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryArtworkForItems(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$c;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LM6/d;",
            ">;",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$c;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lv6/a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-interface {p0, p1, p2, p3}, Lcom/apple/android/medialibrary/library/MediaLibrary;->w(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$c;Z)Lzh/m;

    move-result-object p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    new-instance p1, LDc/a;

    const/4 p2, 0x6

    invoke-direct {p1, p2}, LDc/a;-><init>(I)V

    invoke-static {p0, p1, p4}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final queryArtworkForItems(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LM6/d;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lv6/a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->q(Ljava/util/List;)Lzh/m;

    move-result-object p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    new-instance p1, LS/z1;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, LS/z1;-><init>(I)V

    invoke-static {p0, p1, p2}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final queryByRelevance(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/Map<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$1;->label:I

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
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$1;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lkotlin/jvm/internal/F;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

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
    invoke-static {p2}, LJ3/y;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/F;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 57
    .line 58
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object p2, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 62
    .line 63
    new-instance v6, Lkotlin/jvm/internal/F;

    .line 64
    .line 65
    invoke-direct {v6}, Lkotlin/jvm/internal/F;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 69
    .line 70
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p2, v6, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p1, Ljava/lang/Iterable;

    .line 76
    .line 77
    invoke-static {p1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Ljava/lang/Iterable;

    .line 82
    .line 83
    invoke-static {p1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    new-instance v4, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;

    .line 88
    .line 89
    const/4 v9, 0x0

    .line 90
    move-object v7, p0

    .line 91
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$2;-><init>(Ljava/util/List;Lkotlin/jvm/internal/F;Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 92
    .line 93
    .line 94
    iput-object v8, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$1;->L$0:Ljava/lang/Object;

    .line 95
    .line 96
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$queryByRelevance$1;->label:I

    .line 97
    .line 98
    invoke-static {v4, v0}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-ne p0, v1, :cond_3

    .line 103
    .line 104
    return-object v1

    .line 105
    :cond_3
    move-object p0, v8

    .line 106
    :goto_1
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 107
    .line 108
    return-object p0
.end method

.method public final queryComposersFromLibrary(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->COMPOSERS_FROM_LIBRARY:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x3c

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v7, p2

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryEntitiesFromLibrary(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "+",
            "LN6/g;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->NONE:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x2e

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v5, p1

    .line 12
    move-object v7, p2

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryGenresFromLibrary(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->GENRES_FROM_LIBRARY:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x3c

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v7, p2

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryItemMetadata(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ITEM_METADATA:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x38

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v3, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v7, p3

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryItemsFromAlbum(LM6/d;LN6/g;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ITEMS_FROM_ALBUM:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x18

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v3, p1

    .line 10
    move-object v2, p2

    .line 11
    move v6, p3

    .line 12
    move-object v7, p4

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryItemsFromArtist(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ITEMS_FROM_ARTIST:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x38

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v3, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v7, p3

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryItemsFromComposer(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ITEMS_FROM_COMPOSER:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x38

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v3, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v7, p3

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryItemsFromLibrary(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ITEMS_FROM_LIBRARY:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x3c

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v7, p2

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryItemsFromPlaylist(LM6/d;LN6/g;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ITEMS_FROM_PLAYLIST:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x18

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v3, p1

    .line 10
    move-object v2, p2

    .line 11
    move v6, p3

    .line 12
    move-object v7, p4

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryItemsMetadata(Ljava/util/List;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LM6/d;",
            ">;",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->ITEMS_METADATA:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x34

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v4, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v7, p3

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryPlaylistFromLibrary(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->PLAYLISTS_FROM_LIBRARY:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x3c

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v7, p2

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryTVEpisodesFromSeason(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->TVEPISODES_FROM_SEASON:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x38

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v3, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v7, p3

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryTVSeasonsFromLibrary(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->TVSEASONS_FROM_LIBRARY:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x3c

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v7, p2

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryTVSeasonsFromShow(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->TVSEASONS_FROM_SHOW:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x38

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v3, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v7, p3

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final queryTVShowsFromLibrary(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v1, LN6/h$b;->TVSHOWS_FROM_LIBRARY:LN6/h$b;

    .line 2
    .line 3
    const/16 v8, 0x3c

    .line 4
    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v7, p2

    .line 13
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->getMediaApiResponse$default(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final setDefaultPageSize(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->defaultPageSize:I

    .line 2
    .line 3
    return-void
.end method

.method public final setPageSize(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->defaultPageSize:I

    .line 2
    .line 3
    return-void
.end method

.method public final stateFlow()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->mlInstance()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->f()LXh/c;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lz9/j;->a(Lzh/i;)LQj/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method
