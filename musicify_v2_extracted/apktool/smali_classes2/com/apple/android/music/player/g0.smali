.class public final Lcom/apple/android/music/player/g0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "LJ4/q2$f;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.MediaSessionCallbacks$onSetMediaItems$1"
    f = "MediaSessionCallbacks.kt"
    l = {
        0x150
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/player/e0;

.field public final synthetic c:Lz3/w;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/e0;Lz3/w;IIJLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/e0;",
            "Lz3/w;",
            "IIJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/g0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/g0;->b:Lcom/apple/android/music/player/e0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/g0;->c:Lz3/w;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/android/music/player/g0;->d:I

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/player/g0;->e:I

    .line 8
    .line 9
    iput-wide p5, p0, Lcom/apple/android/music/player/g0;->f:J

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/android/music/player/g0;

    .line 2
    .line 3
    iget v4, p0, Lcom/apple/android/music/player/g0;->e:I

    .line 4
    .line 5
    iget-wide v5, p0, Lcom/apple/android/music/player/g0;->f:J

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/g0;->b:Lcom/apple/android/music/player/e0;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/g0;->c:Lz3/w;

    .line 10
    .line 11
    iget v3, p0, Lcom/apple/android/music/player/g0;->d:I

    .line 12
    .line 13
    move-object v7, p2

    .line 14
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/player/g0;-><init>(Lcom/apple/android/music/player/e0;Lz3/w;IIJLkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/g0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/g0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/g0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/player/g0;->a:I

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/player/g0;->c:Lz3/w;

    .line 7
    .line 8
    iget-object v4, p0, Lcom/apple/android/music/player/g0;->b:Lcom/apple/android/music/player/e0;

    .line 9
    .line 10
    iget-object v5, v3, Lz3/w;->a:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    if-ne v2, v0, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, v4, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/apple/android/music/player/m0;->l:[Lcom/apple/android/music/playback/BrowserMediaProvider;

    .line 34
    .line 35
    new-instance v2, Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 38
    .line 39
    .line 40
    array-length v6, p1

    .line 41
    const/4 v7, 0x0

    .line 42
    :goto_0
    if-ge v7, v6, :cond_3

    .line 43
    .line 44
    aget-object v8, p1, v7

    .line 45
    .line 46
    instance-of v9, v8, Lcom/apple/android/music/playback/PlaybackMediaIdHandler;

    .line 47
    .line 48
    if-eqz v9, :cond_2

    .line 49
    .line 50
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    :cond_2
    add-int/2addr v7, v0

    .line 54
    goto :goto_0

    .line 55
    :cond_3
    invoke-static {v2}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Lcom/apple/android/music/playback/PlaybackMediaIdHandler;

    .line 60
    .line 61
    if-eqz p1, :cond_5

    .line 62
    .line 63
    const-string v2, "mediaId"

    .line 64
    .line 65
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iput v0, p0, Lcom/apple/android/music/player/g0;->a:I

    .line 69
    .line 70
    invoke-interface {p1, v5, p0}, Lcom/apple/android/music/playback/PlaybackMediaIdHandler;->createProviderForMediaId(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v1, :cond_4

    .line 75
    .line 76
    return-object v1

    .line 77
    :cond_4
    :goto_1
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 78
    .line 79
    if-eqz p1, :cond_5

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    new-instance p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;

    .line 83
    .line 84
    filled-new-array {v5}, [Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-direct {p1, v1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;-><init>([Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    :goto_2
    iget-object v1, v4, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 96
    .line 97
    iget-object v1, v1, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 98
    .line 99
    iget v2, p0, Lcom/apple/android/music/player/g0;->d:I

    .line 100
    .line 101
    iget v4, p0, Lcom/apple/android/music/player/g0;->e:I

    .line 102
    .line 103
    invoke-interface {v1, p1, v2, v0, v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V

    .line 104
    .line 105
    .line 106
    new-instance p1, LJ4/q2$f;

    .line 107
    .line 108
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iget-wide v1, p0, Lcom/apple/android/music/player/g0;->f:J

    .line 113
    .line 114
    invoke-direct {p1, v0, v4, v1, v2}, LJ4/q2$f;-><init>(Ljava/util/List;IJ)V

    .line 115
    .line 116
    .line 117
    return-object p1
.end method
