.class final Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryRecommendationFromCache(Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryRecommendationFromCache$2"
    f = "MediaApiRepositoryImpl.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "<anonymous>",
        "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getCache$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;->c()Lp9/k;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Recommendation;->useParentId()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p1, p0}, Lp9/k;->b(Ljava/lang/String;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-static {p0}, LC9/G;->r(Ljava/util/List;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const-string v1, ""

    .line 68
    .line 69
    if-nez v0, :cond_1

    .line 70
    .line 71
    move-object v0, v1

    .line 72
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryRecommendationFromCache$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-nez p0, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    move-object v1, p0

    .line 82
    :goto_0
    invoke-interface {p1, v0, v1}, Lp9/k;->c(Ljava/lang/String;Ljava/lang/String;)Lp9/b;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-static {p0}, LC9/G;->r(Ljava/util/List;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 96
    .line 97
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 98
    .line 99
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p0
.end method
