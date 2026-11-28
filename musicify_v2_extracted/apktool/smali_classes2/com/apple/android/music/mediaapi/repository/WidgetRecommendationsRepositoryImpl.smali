.class public final Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$CacheState;,
        Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$Companion;,
        Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;,
        Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001c\u001d\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J.\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0008H\u0082@\u00a2\u0006\u0004\u0008\u000c\u0010\rJ.\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0008H\u0096@\u00a2\u0006\u0004\u0008\u000e\u0010\rJ.\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0008H\u0096@\u00a2\u0006\u0004\u0008\u000f\u0010\rJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J&\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0008H\u0096@\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;",
        "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepository;",
        "Lw9/a;",
        "mediaApi",
        "<init>",
        "(Lw9/a;)V",
        "Lcom/apple/android/music/mediaapi/repository/RecommendationType;",
        "recommendationType",
        "",
        "",
        "queryParams",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "queryRecommendationModules",
        "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "queryRecommendationsByType",
        "refreshRecommendationsByType",
        "queryRecommendationByTypeFromCache",
        "(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;",
        "queryTopCharts",
        "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "reset",
        "()V",
        "Lw9/a;",
        "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;",
        "recentlyPlayedCache",
        "Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;",
        "Companion",
        "RecentlyPlayedCache",
        "CacheState",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final mediaApi:Lw9/a;

.field private final recentlyPlayedCache:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->Companion:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$Companion;

    .line 8
    .line 9
    const-string v0, "WidgetRecommendationsRepositoryImpl"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->TAG:Ljava/lang/String;

    .line 12
    .line 13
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
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->mediaApi:Lw9/a;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 12
    .line 13
    invoke-direct {v0, p1}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;-><init>(Lw9/a;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->recentlyPlayedCache:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic access$queryRecommendationModules(Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->queryRecommendationModules(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final queryRecommendationModules(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/RecommendationType;",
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
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->mediaApi:Lw9/a;

    .line 2
    .line 3
    invoke-static {p2}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const-string v0, "modules"

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->getModuleName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p2, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    const-string p1, "platform"

    .line 17
    .line 18
    const-string v0, "android"

    .line 19
    .line 20
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    const-string p1, "timezone"

    .line 24
    .line 25
    invoke-static {}, LC9/G;->f()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    invoke-interface {p0, p2, p3}, Lw9/a;->S(Ljava/util/LinkedHashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method


# virtual methods
.method public queryRecommendationByTypeFromCache(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/RecommendationType;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p2, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, p2, p1

    .line 8
    .line 9
    const/4 p2, 0x1

    .line 10
    if-ne p1, p2, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->recentlyPlayedCache:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->getDataFromCache()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public queryRecommendationsByType(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/RecommendationType;",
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
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->getModuleName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    aget v0, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->recentlyPlayedCache:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 16
    .line 17
    invoke-virtual {p0, p3}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->getData(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->queryRecommendationModules(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public queryTopCharts(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->mediaApi:Lw9/a;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lw9/a;->F(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public refreshRecommendationsByType(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/RecommendationType;",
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
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/RecommendationType;->getModuleName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    aget v0, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->recentlyPlayedCache:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 16
    .line 17
    invoke-virtual {p0, p3}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->refreshAndGetData(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->queryRecommendationModules(Lcom/apple/android/music/mediaapi/repository/RecommendationType;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public reset()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl;->recentlyPlayedCache:Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/WidgetRecommendationsRepositoryImpl$RecentlyPlayedCache;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
