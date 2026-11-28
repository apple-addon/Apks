.class final Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->addRecommendationsToCache(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$addRecommendationsToCache$2"
    f = "MediaApiRepositoryImpl.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

.field final synthetic $recommendations:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lp9/b;",
            ">;"
        }
    .end annotation
.end field

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Ljava/util/List<",
            "Lp9/b;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->$recommendations:Ljava/util/List;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->$recommendations:Ljava/util/List;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_7

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getCache$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;->c()Lp9/k;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v0, v2

    .line 35
    :goto_0
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move-object v1, v2

    .line 43
    :goto_1
    if-eqz v1, :cond_5

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_2

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    if-eqz v0, :cond_3

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    :cond_3
    if-eqz v2, :cond_5

    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSeeAll()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_5

    .line 74
    .line 75
    const/4 v0, 0x1

    .line 76
    goto :goto_3

    .line 77
    :cond_5
    :goto_2
    const/4 v0, 0x0

    .line 78
    :goto_3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->$recommendations:Ljava/util/List;

    .line 79
    .line 80
    invoke-static {v1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Lp9/b;

    .line 85
    .line 86
    iget-object v1, v1, Lp9/b;->c:Ljava/lang/String;

    .line 87
    .line 88
    if-nez v0, :cond_6

    .line 89
    .line 90
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-lez v0, :cond_6

    .line 95
    .line 96
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->PERSONAL_RECOMMENDATIONS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 97
    .line 98
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-interface {p1, v1, v0}, Lp9/k;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$addRecommendationsToCache$2;->$recommendations:Ljava/util/List;

    .line 106
    .line 107
    invoke-interface {p1, p0}, Lp9/k;->d(Ljava/util/List;)V

    .line 108
    .line 109
    .line 110
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0

    .line 113
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 114
    .line 115
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 116
    .line 117
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p0
.end method
