.class final Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "RecentlyPlayedCache"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00082\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0082@\u00a2\u0006\u0004\u0008\r\u0010\u000eJ$\u0010\u0013\u001a\u00020\u00082\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0082@\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J2\u0010\u0019\u001a\u00020\u00082\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u000fH\u0082@\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001cJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000bH\u0086@\u00a2\u0006\u0004\u0008!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000bH\u0086@\u00a2\u0006\u0004\u0008#\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010\u000bH\u0007\u00a2\u0006\u0004\u0008$\u0010%J\r\u0010&\u001a\u00020\u0008\u00a2\u0006\u0004\u0008&\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\'R\u0018\u0010(\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010/R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103\u00a8\u00065"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;",
        "",
        "Lw9/a;",
        "mediaApi",
        "<init>",
        "(Lw9/a;)V",
        "",
        "ignoreCache",
        "",
        "queryRecentlyPlayed",
        "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "response",
        "appendLibraryAttributesForLibraryItems",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "LM6/d;",
        "entityToItemInfoMap",
        "queryAndAppendArtworkUrls",
        "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "itemInfos",
        "",
        "cloudIdToEntityMap",
        "queryAndAppendLibraryAttributes",
        "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "waitForMediaLibrary",
        "()V",
        "waitForMediaLibraryInitialization",
        "entity",
        "getCloudIdFromEntity",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;",
        "getData",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "refreshAndGetData",
        "getDataFromCache",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "invalidate",
        "Lw9/a;",
        "data",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;",
        "cacheState",
        "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;",
        "LAh/b;",
        "libraryCreationDisposable",
        "LAh/b;",
        "libraryStateDisposable",
        "LZj/a;",
        "queryMutex",
        "LZj/a;",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$Companion;

.field private static final QUERY_PARAMS:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private volatile cacheState:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

.field private data:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field private libraryCreationDisposable:LAh/b;

.field private libraryStateDisposable:LAh/b;

.field private final mediaApi:Lw9/a;

.field private final queryMutex:LZj/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->Companion:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$Companion;

    .line 8
    .line 9
    const-class v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->TAG:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v0, Lkotlin/Pair;

    .line 18
    .line 19
    const-string v1, "limit"

    .line 20
    .line 21
    const-string v2, "20"

    .line 22
    .line 23
    invoke-direct {v0, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lkotlin/Pair;

    .line 27
    .line 28
    const-string v2, "types"

    .line 29
    .line 30
    const-string v3, "albums,playlists,library-albums,library-playlists,stations"

    .line 31
    .line 32
    invoke-direct {v1, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    filled-new-array {v0, v1}, [Lkotlin/Pair;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->QUERY_PARAMS:Ljava/util/Map;

    .line 44
    .line 45
    return-void
.end method

.method public constructor <init>(Lw9/a;)V
    .locals 1

    .line 1
    const-string v0, "mediaApi"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->mediaApi:Lw9/a;

    .line 10
    .line 11
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;->INVALID:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->cacheState:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 14
    .line 15
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->queryMutex:LZj/a;

    .line 20
    .line 21
    return-void
.end method

.method public static synthetic a(Ljava/lang/Throwable;)Lv6/a;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->queryAndAppendArtworkUrls$lambda$4(Ljava/lang/Throwable;)Lv6/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$appendLibraryAttributesForLibraryItems(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->appendLibraryAttributesForLibraryItems(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$queryAndAppendArtworkUrls(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->queryAndAppendArtworkUrls(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryAndAppendLibraryAttributes(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->queryAndAppendLibraryAttributes(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryRecentlyPlayed(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->queryRecentlyPlayed(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$waitForMediaLibraryInitialization(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->waitForMediaLibraryInitialization()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final appendLibraryAttributesForLibraryItems(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;-><init>(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->label:I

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_5

    .line 44
    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->L$2:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p0, Ljava/util/List;

    .line 56
    .line 57
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->L$1:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p1, Ljava/util/Map;

    .line 60
    .line 61
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->L$0:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 64
    .line 65
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_3

    .line 69
    .line 70
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 74
    .line 75
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 76
    .line 77
    .line 78
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 79
    .line 80
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 81
    .line 82
    .line 83
    new-instance v6, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    if-eqz p1, :cond_7

    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-eqz p1, :cond_7

    .line 95
    .line 96
    array-length v7, p1

    .line 97
    const/4 v8, 0x0

    .line 98
    :goto_1
    if-ge v8, v7, :cond_7

    .line 99
    .line 100
    aget-object v9, p1, v8

    .line 101
    .line 102
    instance-of v10, v9, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 103
    .line 104
    if-eqz v10, :cond_5

    .line 105
    .line 106
    invoke-direct {p0, v9}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->getCloudIdFromEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    if-eqz v10, :cond_4

    .line 111
    .line 112
    sget-object v11, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 113
    .line 114
    invoke-static {v11, v10}, LM6/d;->b(Lcom/apple/android/medialibrary/library/MediaLibrary$e;Ljava/lang/String;)LM6/d;

    .line 115
    .line 116
    .line 117
    move-result-object v10

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    move-object v10, v5

    .line 120
    goto :goto_2

    .line 121
    :cond_5
    instance-of v10, v9, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 122
    .line 123
    if-eqz v10, :cond_4

    .line 124
    .line 125
    invoke-direct {p0, v9}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->getCloudIdFromEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v10

    .line 129
    if-eqz v10, :cond_4

    .line 130
    .line 131
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    sget-object v11, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 135
    .line 136
    invoke-static {v11, v10}, LM6/d;->b(Lcom/apple/android/medialibrary/library/MediaLibrary$e;Ljava/lang/String;)LM6/d;

    .line 137
    .line 138
    .line 139
    move-result-object v10

    .line 140
    invoke-interface {v6, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    :goto_2
    if-eqz v10, :cond_6

    .line 144
    .line 145
    invoke-interface {p2, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    :cond_6
    add-int/lit8 v8, v8, 0x1

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_7
    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-nez p1, :cond_9

    .line 156
    .line 157
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->L$0:Ljava/lang/Object;

    .line 158
    .line 159
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->L$1:Ljava/lang/Object;

    .line 160
    .line 161
    iput-object v6, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->L$2:Ljava/lang/Object;

    .line 162
    .line 163
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->label:I

    .line 164
    .line 165
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->queryAndAppendArtworkUrls(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    if-ne p1, v1, :cond_8

    .line 170
    .line 171
    goto :goto_4

    .line 172
    :cond_8
    move-object p1, v2

    .line 173
    move-object v2, p0

    .line 174
    move-object p0, v6

    .line 175
    :goto_3
    move-object v6, p0

    .line 176
    move-object p0, v2

    .line 177
    move-object v2, p1

    .line 178
    :cond_9
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    if-nez p1, :cond_b

    .line 183
    .line 184
    move-object p1, v6

    .line 185
    check-cast p1, Ljava/util/Collection;

    .line 186
    .line 187
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    if-nez p1, :cond_b

    .line 192
    .line 193
    iput-object v5, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->L$0:Ljava/lang/Object;

    .line 194
    .line 195
    iput-object v5, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->L$1:Ljava/lang/Object;

    .line 196
    .line 197
    iput-object v5, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->L$2:Ljava/lang/Object;

    .line 198
    .line 199
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$appendLibraryAttributesForLibraryItems$1;->label:I

    .line 200
    .line 201
    invoke-direct {p0, v6, v2, v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->queryAndAppendLibraryAttributes(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    if-ne p0, v1, :cond_a

    .line 206
    .line 207
    :goto_4
    return-object v1

    .line 208
    :cond_a
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    .line 210
    return-object p0

    .line 211
    :cond_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 212
    .line 213
    return-object p0
.end method

.method private final getCloudIdFromEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object p0

    .line 19
    :cond_1
    :goto_0
    if-eqz p1, :cond_3

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-nez p0, :cond_2

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    return-object p1

    .line 29
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 30
    return-object p0
.end method

.method private final queryAndAppendArtworkUrls(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "LM6/d;",
            ">;",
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
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;

    .line 9
    .line 10
    iget v2, v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;->label:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;->label:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;

    .line 23
    .line 24
    move-object/from16 v2, p0

    .line 25
    .line 26
    invoke-direct {v1, v2, v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;-><init>(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v3, v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;->label:I

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    if-ne v3, v4, :cond_1

    .line 39
    .line 40
    iget-object v1, v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, Ljava/util/Map;

    .line 43
    .line 44
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-eqz v0, :cond_15

    .line 64
    .line 65
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_3

    .line 72
    .line 73
    goto/16 :goto_e

    .line 74
    .line 75
    :cond_3
    invoke-interface/range {p1 .. p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Ljava/lang/Iterable;

    .line 80
    .line 81
    invoke-static {v3}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v0, v3}, Lcom/apple/android/medialibrary/library/a;->q(Ljava/util/List;)Lzh/m;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/c;

    .line 90
    .line 91
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 92
    .line 93
    .line 94
    move-object/from16 v5, p1

    .line 95
    .line 96
    iput-object v5, v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;->L$0:Ljava/lang/Object;

    .line 97
    .line 98
    iput v4, v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendArtworkUrls$1;->label:I

    .line 99
    .line 100
    invoke-static {v0, v3, v1}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-ne v0, v2, :cond_4

    .line 105
    .line 106
    return-object v2

    .line 107
    :cond_4
    move-object v1, v5

    .line 108
    :goto_1
    check-cast v0, Lv6/a;

    .line 109
    .line 110
    if-nez v0, :cond_5

    .line 111
    .line 112
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object v0

    .line 115
    :cond_5
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    :cond_6
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_14

    .line 128
    .line 129
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    check-cast v2, Ljava/util/Map$Entry;

    .line 134
    .line 135
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    check-cast v3, LM6/d;

    .line 140
    .line 141
    invoke-virtual {v0, v3}, Lv6/a;->a(LM6/d;)Ljava/util/Vector;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    if-eqz v3, :cond_13

    .line 146
    .line 147
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-eqz v4, :cond_7

    .line 152
    .line 153
    goto/16 :goto_d

    .line 154
    .line 155
    :cond_7
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 160
    .line 161
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    const/4 v5, 0x0

    .line 166
    if-eqz v4, :cond_8

    .line 167
    .line 168
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    goto :goto_3

    .line 173
    :cond_8
    move-object v4, v5

    .line 174
    :goto_3
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 179
    .line 180
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    if-eqz v2, :cond_6

    .line 185
    .line 186
    new-instance v6, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 187
    .line 188
    if-eqz v4, :cond_9

    .line 189
    .line 190
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getWidth()Ljava/lang/Integer;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    goto :goto_4

    .line 195
    :cond_9
    move-object v7, v5

    .line 196
    :goto_4
    if-eqz v4, :cond_a

    .line 197
    .line 198
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getHeight()Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    goto :goto_5

    .line 203
    :cond_a
    move-object v8, v5

    .line 204
    :goto_5
    const/4 v9, 0x0

    .line 205
    invoke-virtual {v3, v9}, Ljava/util/Vector;->get(I)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    check-cast v3, Lv6/a$a;

    .line 210
    .line 211
    iget-object v9, v3, Lv6/a$a;->b:Ljava/lang/String;

    .line 212
    .line 213
    if-eqz v4, :cond_b

    .line 214
    .line 215
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    move-object v10, v3

    .line 220
    goto :goto_6

    .line 221
    :cond_b
    move-object v10, v5

    .line 222
    :goto_6
    if-eqz v4, :cond_c

    .line 223
    .line 224
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor1()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    move-object v11, v3

    .line 229
    goto :goto_7

    .line 230
    :cond_c
    move-object v11, v5

    .line 231
    :goto_7
    if-eqz v4, :cond_d

    .line 232
    .line 233
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor2()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    move-object v12, v3

    .line 238
    goto :goto_8

    .line 239
    :cond_d
    move-object v12, v5

    .line 240
    :goto_8
    if-eqz v4, :cond_e

    .line 241
    .line 242
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor3()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    move-object v13, v3

    .line 247
    goto :goto_9

    .line 248
    :cond_e
    move-object v13, v5

    .line 249
    :goto_9
    if-eqz v4, :cond_f

    .line 250
    .line 251
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextColor4()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    move-object v14, v3

    .line 256
    goto :goto_a

    .line 257
    :cond_f
    move-object v14, v5

    .line 258
    :goto_a
    if-eqz v4, :cond_10

    .line 259
    .line 260
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getImageTraits()[Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    move-object v15, v3

    .line 265
    goto :goto_b

    .line 266
    :cond_10
    move-object v15, v5

    .line 267
    :goto_b
    if-eqz v4, :cond_11

    .line 268
    .line 269
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getTextGradient()[Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    move-object/from16 v16, v3

    .line 274
    .line 275
    goto :goto_c

    .line 276
    :cond_11
    move-object/from16 v16, v5

    .line 277
    .line 278
    :goto_c
    if-eqz v4, :cond_12

    .line 279
    .line 280
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getGradient()Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 281
    .line 282
    .line 283
    move-result-object v5

    .line 284
    :cond_12
    move-object/from16 v17, v5

    .line 285
    .line 286
    const/16 v20, 0x0

    .line 287
    .line 288
    const/16 v21, 0x0

    .line 289
    .line 290
    const/16 v18, 0x0

    .line 291
    .line 292
    const/16 v19, 0x0

    .line 293
    .line 294
    const/16 v22, 0x7800

    .line 295
    .line 296
    const/16 v23, 0x0

    .line 297
    .line 298
    invoke-direct/range {v6 .. v23}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v2, v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V

    .line 302
    .line 303
    .line 304
    goto/16 :goto_2

    .line 305
    .line 306
    :cond_13
    :goto_d
    sget-object v3, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->TAG:Ljava/lang/String;

    .line 307
    .line 308
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 313
    .line 314
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    new-instance v4, Ljava/lang/StringBuilder;

    .line 319
    .line 320
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    const-string v2, " doesn\'t have artworkInfo in ML"

    .line 327
    .line 328
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    invoke-static {v3, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 336
    .line 337
    .line 338
    move-result v2

    .line 339
    invoke-static {v2}, LNj/K;->c(I)V

    .line 340
    .line 341
    .line 342
    goto/16 :goto_2

    .line 343
    .line 344
    :cond_14
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 345
    .line 346
    return-object v0

    .line 347
    :cond_15
    :goto_e
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 348
    .line 349
    return-object v0
.end method

.method private static final queryAndAppendArtworkUrls$lambda$4(Ljava/lang/Throwable;)Lv6/a;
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

.method private final queryAndAppendLibraryAttributes(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LM6/d;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;-><init>(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;->label:I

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
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    move-object p2, p1

    .line 39
    check-cast p2, Ljava/util/Map;

    .line 40
    .line 41
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    if-eqz p0, :cond_8

    .line 61
    .line 62
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_3

    .line 69
    .line 70
    goto :goto_5

    .line 71
    :cond_3
    :try_start_1
    new-instance v1, LN6/i$a;

    .line 72
    .line 73
    invoke-direct {v1}, LN6/i$a;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1}, LN6/i$a;->a()LN6/g;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {p0, p1, v1}, Lcom/apple/android/medialibrary/library/a;->D(Ljava/util/List;LN6/g;)Lzh/m;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;->L$0:Ljava/lang/Object;

    .line 85
    .line 86
    iput v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryAndAppendLibraryAttributes$1;->label:I

    .line 87
    .line 88
    invoke-static {p0, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    if-ne p0, p3, :cond_4

    .line 93
    .line 94
    return-object p3

    .line 95
    :cond_4
    :goto_1
    check-cast p0, Lcom/apple/android/medialibrary/results/l;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 96
    .line 97
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    const/4 p1, 0x6

    .line 101
    const/4 p3, 0x0

    .line 102
    const/4 v0, 0x0

    .line 103
    :try_start_2
    invoke-static {p0, p3, v0, p1}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-eqz p1, :cond_7

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-eqz p1, :cond_7

    .line 114
    .line 115
    array-length v1, p1

    .line 116
    :goto_2
    if-ge p3, v1, :cond_7

    .line 117
    .line 118
    aget-object v2, p1, p3

    .line 119
    .line 120
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    if-eqz v3, :cond_5

    .line 125
    .line 126
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getUniversalCloudId()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    goto :goto_3

    .line 131
    :catchall_0
    move-exception p1

    .line 132
    goto :goto_4

    .line 133
    :cond_5
    move-object v3, v0

    .line 134
    :goto_3
    if-eqz v3, :cond_6

    .line 135
    .line 136
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 141
    .line 142
    if-eqz v3, :cond_6

    .line 143
    .line 144
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v3, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 149
    .line 150
    .line 151
    :cond_6
    add-int/lit8 p3, p3, 0x1

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 155
    .line 156
    .line 157
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    return-object p0

    .line 160
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 161
    .line 162
    .line 163
    throw p1

    .line 164
    :catch_0
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    invoke-static {p0}, LNj/u0;->i(Lei/e;)V

    .line 169
    .line 170
    .line 171
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 172
    .line 173
    return-object p0

    .line 174
    :cond_8
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    .line 176
    return-object p0
.end method

.method private final queryRecentlyPlayed(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;-><init>(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->label:I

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
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$3:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 43
    .line 44
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$2:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 47
    .line 48
    iget-object v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$1:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 51
    .line 52
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$0:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 55
    .line 56
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    move-object v3, v1

    .line 60
    goto :goto_4

    .line 61
    :catch_0
    move-object p0, p1

    .line 62
    goto :goto_3

    .line 63
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$2:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 74
    .line 75
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$1:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 78
    .line 79
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$0:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 82
    .line 83
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->cacheState:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 91
    .line 92
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->waitForMediaLibrary()V

    .line 96
    .line 97
    .line 98
    sget-object p2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;->REFRESH_IN_PROGRESS:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 99
    .line 100
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->cacheState:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 101
    .line 102
    :try_start_2
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->mediaApi:Lw9/a;

    .line 103
    .line 104
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->QUERY_PARAMS:Ljava/util/Map;

    .line 105
    .line 106
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$0:Ljava/lang/Object;

    .line 107
    .line 108
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$1:Ljava/lang/Object;

    .line 109
    .line 110
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$2:Ljava/lang/Object;

    .line 111
    .line 112
    iput v5, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->label:I

    .line 113
    .line 114
    invoke-interface {p2, v2, p1, v0}, Lw9/a;->B(Ljava/util/Map;ZLgi/c;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 118
    if-ne p2, v1, :cond_4

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_4
    move-object p1, p0

    .line 122
    move-object v2, p1

    .line 123
    :goto_1
    :try_start_3
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 124
    .line 125
    if-eqz p2, :cond_6

    .line 126
    .line 127
    iput-object v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$0:Ljava/lang/Object;

    .line 128
    .line 129
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$1:Ljava/lang/Object;

    .line 130
    .line 131
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$2:Ljava/lang/Object;

    .line 132
    .line 133
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->L$3:Ljava/lang/Object;

    .line 134
    .line 135
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$queryRecentlyPlayed$1;->label:I

    .line 136
    .line 137
    invoke-direct {v2, p2, v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->appendLibraryAttributesForLibraryItems(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p1
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 141
    if-ne p1, v1, :cond_5

    .line 142
    .line 143
    :goto_2
    return-object v1

    .line 144
    :cond_5
    move-object v3, p2

    .line 145
    goto :goto_4

    .line 146
    :catch_1
    move-object v2, p0

    .line 147
    :goto_3
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-static {p1}, LNj/u0;->i(Lei/e;)V

    .line 152
    .line 153
    .line 154
    :cond_6
    :goto_4
    iput-object v3, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->data:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 155
    .line 156
    iget-object p0, v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->data:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 157
    .line 158
    if-nez p0, :cond_7

    .line 159
    .line 160
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;->INVALID:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 161
    .line 162
    goto :goto_5

    .line 163
    :cond_7
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;->VALID:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 164
    .line 165
    :goto_5
    iput-object p0, v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->cacheState:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 166
    .line 167
    iget-object p0, v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->cacheState:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 168
    .line 169
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object p0
.end method

.method private final waitForMediaLibrary()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    sget-object v0, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 18
    .line 19
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$1;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$1;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lzh/i;->f(LDh/h;)LKh/j;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 26
    .line 27
    const-wide/16 v1, 0xa

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Lzh/i;->o(J)LKh/y;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$2;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$2;-><init>(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;)V

    .line 36
    .line 37
    .line 38
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$3;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibrary$3;

    .line 39
    .line 40
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->libraryCreationDisposable:LAh/b;

    .line 45
    .line 46
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method private final waitForMediaLibraryInitialization()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$1;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$1;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, v1, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lzh/i;->f(LDh/h;)LKh/j;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 23
    .line 24
    const-wide/16 v2, 0xa

    .line 25
    .line 26
    invoke-virtual {v1, v2, v3}, Lzh/i;->o(J)LKh/y;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$2;

    .line 31
    .line 32
    invoke-direct {v2, v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$2;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;)V

    .line 33
    .line 34
    .line 35
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$3;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$waitForMediaLibraryInitialization$3;

    .line 36
    .line 37
    invoke-virtual {v1, v2, v0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->libraryStateDisposable:LAh/b;

    .line 42
    .line 43
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final getData(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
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
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;-><init>(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->label:I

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
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->L$1:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LZj/a;

    .line 43
    .line 44
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->L$0:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 47
    .line 48
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_5

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->L$1:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, LZj/a;

    .line 65
    .line 66
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->L$0:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 69
    .line 70
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    move-object p1, p0

    .line 74
    move-object p0, v2

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->queryMutex:LZj/a;

    .line 80
    .line 81
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->L$0:Ljava/lang/Object;

    .line 82
    .line 83
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->L$1:Ljava/lang/Object;

    .line 84
    .line 85
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->label:I

    .line 86
    .line 87
    invoke-interface {p1, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    if-ne v2, v1, :cond_4

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    :goto_1
    :try_start_1
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->TAG:Ljava/lang/String;

    .line 95
    .line 96
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->cacheState:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 97
    .line 98
    invoke-virtual {v4}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->cacheState:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 102
    .line 103
    sget-object v6, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;->VALID:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 104
    .line 105
    if-eq v4, v6, :cond_6

    .line 106
    .line 107
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->L$0:Ljava/lang/Object;

    .line 108
    .line 109
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->L$1:Ljava/lang/Object;

    .line 110
    .line 111
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$getData$1;->label:I

    .line 112
    .line 113
    const/4 v2, 0x0

    .line 114
    invoke-direct {p0, v2, v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->queryRecentlyPlayed(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-ne v0, v1, :cond_5

    .line 119
    .line 120
    :goto_2
    return-object v1

    .line 121
    :cond_5
    move-object v0, p0

    .line 122
    move-object p0, p1

    .line 123
    :goto_3
    move-object p1, p0

    .line 124
    move-object p0, v0

    .line 125
    goto :goto_4

    .line 126
    :catchall_1
    move-exception p0

    .line 127
    move-object v7, p1

    .line 128
    move-object p1, p0

    .line 129
    move-object p0, v7

    .line 130
    goto :goto_5

    .line 131
    :cond_6
    const-string v0, "getData(), data is valid. returning"

    .line 132
    .line 133
    invoke-static {v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    invoke-static {v0}, LNj/K;->c(I)V

    .line 138
    .line 139
    .line 140
    :goto_4
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->data:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 141
    .line 142
    invoke-interface {p1, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    return-object p0

    .line 146
    :goto_5
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    throw p1
.end method

.method public final getDataFromCache()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->data:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final invalidate()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->data:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;->INVALID:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->cacheState:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->libraryStateDisposable:LAh/b;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->libraryCreationDisposable:LAh/b;

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final refreshAndGetData(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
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
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;-><init>(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->label:I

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
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->L$1:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LZj/a;

    .line 43
    .line 44
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->L$0:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 47
    .line 48
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto :goto_3

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_4

    .line 54
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->L$1:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, LZj/a;

    .line 65
    .line 66
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->L$0:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 69
    .line 70
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    move-object p1, p0

    .line 74
    move-object p0, v2

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->queryMutex:LZj/a;

    .line 80
    .line 81
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->L$0:Ljava/lang/Object;

    .line 82
    .line 83
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->L$1:Ljava/lang/Object;

    .line 84
    .line 85
    iput v4, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->label:I

    .line 86
    .line 87
    invoke-interface {p1, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    if-ne v2, v1, :cond_4

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    :goto_1
    :try_start_1
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->cacheState:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;

    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->L$0:Ljava/lang/Object;

    .line 100
    .line 101
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->L$1:Ljava/lang/Object;

    .line 102
    .line 103
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache$refreshAndGetData$1;->label:I

    .line 104
    .line 105
    invoke-direct {p0, v4, v0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->queryRecentlyPlayed(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 109
    if-ne v0, v1, :cond_5

    .line 110
    .line 111
    :goto_2
    return-object v1

    .line 112
    :cond_5
    move-object v0, p0

    .line 113
    move-object p0, p1

    .line 114
    :goto_3
    :try_start_2
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->data:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 115
    .line 116
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    return-object p1

    .line 120
    :catchall_1
    move-exception p0

    .line 121
    move-object v6, p1

    .line 122
    move-object p1, p0

    .line 123
    move-object p0, v6

    .line 124
    :goto_4
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    throw p1
.end method
