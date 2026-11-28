.class final Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->fetchTracks(II)Ljava/util/List;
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
        "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1"
    f = "AutoPlayQueueSourceImpl.kt"
    l = {
        0x92
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;",
        "<anonymous>",
        "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $numOfItemsToFetch:Lkotlin/jvm/internal/D;

.field final synthetic $requestData:Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;Lkotlin/jvm/internal/D;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;",
            "Lkotlin/jvm/internal/D;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;->$requestData:Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;->$numOfItemsToFetch:Lkotlin/jvm/internal/D;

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
    new-instance p1, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;->$requestData:Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;->$numOfItemsToFetch:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;-><init>(Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;Lkotlin/jvm/internal/D;Lkotlin/coroutines/Continuation;)V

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
            "Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;->$requestData:Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

    .line 30
    .line 31
    new-instance v3, Lkotlin/Pair;

    .line 32
    .line 33
    const-string v4, "with"

    .line 34
    .line 35
    const-string v5, "tracks"

    .line 36
    .line 37
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;->$numOfItemsToFetch:Lkotlin/jvm/internal/D;

    .line 41
    .line 42
    iget v4, v4, Lkotlin/jvm/internal/D;->a:I

    .line 43
    .line 44
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    new-instance v5, Lkotlin/Pair;

    .line 49
    .line 50
    const-string v6, "limit[results:tracks]"

    .line 51
    .line 52
    invoke-direct {v5, v6, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance v4, Lkotlin/Pair;

    .line 56
    .line 57
    const-string v6, "extend[albums]"

    .line 58
    .line 59
    const-string v7, "editorialVideo"

    .line 60
    .line 61
    invoke-direct {v4, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    new-instance v6, Lkotlin/Pair;

    .line 65
    .line 66
    const-string v7, "include[songs]"

    .line 67
    .line 68
    const-string v8, "albums"

    .line 69
    .line 70
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    filled-new-array {v3, v5, v4, v6}, [Lkotlin/Pair;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-static {v3}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    iput v2, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;->label:I

    .line 82
    .line 83
    check-cast p1, Lw9/Q;

    .line 84
    .line 85
    invoke-virtual {p1, v1, v3, p0}, Lw9/Q;->u0(Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;Ljava/util/Map;Lgi/c;)Ljava/io/Serializable;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    if-ne p0, v0, :cond_2

    .line 90
    .line 91
    return-object v0

    .line 92
    :cond_2
    return-object p0
.end method
