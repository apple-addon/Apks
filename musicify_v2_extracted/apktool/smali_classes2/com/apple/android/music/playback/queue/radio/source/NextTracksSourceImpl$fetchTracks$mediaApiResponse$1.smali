.class final Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->fetchTracks(I)Ljava/util/List;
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
    c = "com.apple.android.music.playback.queue.radio.source.NextTracksSourceImpl$fetchTracks$mediaApiResponse$1"
    f = "NextTracksSourceImpl.kt"
    l = {
        0x4e,
        0x53
    }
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
.field final synthetic $continuePlayback:Z

.field final synthetic $requestCount:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $requestStationId:Ljava/lang/String;

.field final synthetic $stationIdToFetch:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field label:I


# direct methods
.method public constructor <init>(ZLjava/lang/String;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/String;",
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$continuePlayback:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$requestStationId:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$stationIdToFetch:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$requestCount:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$continuePlayback:Z

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$requestStationId:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$stationIdToFetch:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$requestCount:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;-><init>(ZLjava/lang/String;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-boolean p1, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$continuePlayback:Z

    .line 33
    .line 34
    if-nez p1, :cond_4

    .line 35
    .line 36
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$requestStationId:Ljava/lang/String;

    .line 41
    .line 42
    iput v3, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->label:I

    .line 43
    .line 44
    check-cast p1, Lw9/Q;

    .line 45
    .line 46
    invoke-virtual {p1, v1, p0}, Lw9/Q;->s0(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-ne p1, v0, :cond_3

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 54
    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    invoke-static {p1}, Lbi/n;->Q([Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 68
    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$stationIdToFetch:Lkotlin/jvm/internal/F;

    .line 78
    .line 79
    iput-object p1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 80
    .line 81
    :cond_4
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$stationIdToFetch:Lkotlin/jvm/internal/F;

    .line 86
    .line 87
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v1, Ljava/lang/String;

    .line 90
    .line 91
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->$requestCount:Lkotlin/jvm/internal/F;

    .line 92
    .line 93
    iget-object v3, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v3, Ljava/lang/Integer;

    .line 96
    .line 97
    iput v2, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$fetchTracks$mediaApiResponse$1;->label:I

    .line 98
    .line 99
    check-cast p1, Lw9/Q;

    .line 100
    .line 101
    invoke-virtual {p1, v1, v3, p0}, Lw9/Q;->y0(Ljava/lang/String;Ljava/lang/Integer;Lgi/c;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    if-ne p0, v0, :cond_5

    .line 106
    .line 107
    :goto_1
    return-object v0

    .line 108
    :cond_5
    return-object p0
.end method
