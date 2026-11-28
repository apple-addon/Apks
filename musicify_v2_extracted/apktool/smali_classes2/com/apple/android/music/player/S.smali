.class public final Lcom/apple/android/music/player/S;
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.MediaPlaybackManager$fetchBagParameters$1"
    f = "MediaPlaybackManager.kt"
    l = {
        0x560
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:I

.field public final synthetic f:Lcom/apple/android/music/player/U;

.field public final synthetic g:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/U;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/S;->f:Lcom/apple/android/music/player/U;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/S;->g:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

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
    new-instance p1, Lcom/apple/android/music/player/S;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/S;->f:Lcom/apple/android/music/player/U;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/S;->g:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/player/S;-><init>(Lcom/apple/android/music/player/U;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/S;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/S;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/S;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/S;->e:I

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
    iget-object v0, p0, Lcom/apple/android/music/player/S;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/player/S;->c:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/player/S;->b:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v3, p0, Lcom/apple/android/music/player/S;->a:Ljava/lang/String;

    .line 17
    .line 18
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :try_start_1
    const-string v3, "radio"

    .line 34
    .line 35
    const-string p1, "continue-listening"

    .line 36
    .line 37
    const-string v1, "max-queue-size-in-request"

    .line 38
    .line 39
    const-string v4, "max-upcoming-tracks-to-maintain"

    .line 40
    .line 41
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    iput-object v3, p0, Lcom/apple/android/music/player/S;->a:Ljava/lang/String;

    .line 46
    .line 47
    iput-object p1, p0, Lcom/apple/android/music/player/S;->b:Ljava/lang/String;

    .line 48
    .line 49
    iput-object v1, p0, Lcom/apple/android/music/player/S;->c:Ljava/lang/String;

    .line 50
    .line 51
    iput-object v4, p0, Lcom/apple/android/music/player/S;->d:Ljava/lang/String;

    .line 52
    .line 53
    iput v2, p0, Lcom/apple/android/music/player/S;->e:I

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    const/4 v6, 0x3

    .line 57
    invoke-static {v5, v2, p0, v6}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    if-ne v2, v0, :cond_2

    .line 62
    .line 63
    return-object v0

    .line 64
    :cond_2
    move-object v0, v2

    .line 65
    move-object v2, p1

    .line 66
    move-object p1, v0

    .line 67
    move-object v0, v4

    .line 68
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/Bag;

    .line 69
    .line 70
    filled-new-array {v3, v2, v1}, [Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const/4 v4, 0x5

    .line 75
    invoke-virtual {p1, v4, v1}, Lcom/apple/android/music/storeapi/model/Bag;->intFromPath(I[Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    filled-new-array {v3, v2, v0}, [Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p1, v4, v0}, Lcom/apple/android/music/storeapi/model/Bag;->intFromPath(I[Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    iget-object v0, p0, Lcom/apple/android/music/player/S;->f:Lcom/apple/android/music/player/U;

    .line 88
    .line 89
    new-instance v2, Ljava/lang/Integer;

    .line 90
    .line 91
    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 92
    .line 93
    .line 94
    new-instance v1, Ljava/lang/Integer;

    .line 95
    .line 96
    invoke-direct {v1, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/player/U;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :catch_0
    iget-object p0, p0, Lcom/apple/android/music/player/S;->g:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 104
    .line 105
    if-eqz p0, :cond_3

    .line 106
    .line 107
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;->cancel()V

    .line 108
    .line 109
    .line 110
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0

    .line 113
    :catch_1
    move-exception p0

    .line 114
    throw p0
.end method
