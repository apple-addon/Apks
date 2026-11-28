.class public final Lcom/apple/android/music/player/Q$p;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q;->onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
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
    c = "com.apple.android.music.player.MediaPlaybackManager$onReadyToAddContinuousProvider$1"
    f = "MediaPlaybackManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lz3/y;

.field public final synthetic b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

.field public final synthetic c:Lcom/apple/android/music/player/Q;

.field public final synthetic d:Lcom/apple/android/music/playback/controller/MediaPlayerController;


# direct methods
.method public constructor <init>(Lz3/y;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz3/y;",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;",
            "Lcom/apple/android/music/player/Q;",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q$p;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/Q$p;->a:Lz3/y;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/Q$p;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/Q$p;->c:Lcom/apple/android/music/player/Q;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/Q$p;->d:Lcom/apple/android/music/playback/controller/MediaPlayerController;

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
    new-instance v0, Lcom/apple/android/music/player/Q$p;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/player/Q$p;->c:Lcom/apple/android/music/player/Q;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/player/Q$p;->d:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/Q$p;->a:Lz3/y;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/Q$p;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/Q$p;-><init>(Lz3/y;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q$p;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q$p;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q$p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q$p;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object p1, p0, Lcom/apple/android/music/player/Q$p;->a:Lz3/y;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/apple/android/music/player/P;->b(Lz3/y;)Lcom/apple/android/music/model/PlaybackItem;

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    new-instance v1, Lcom/apple/android/music/player/U;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/player/Q$p;->c:Lcom/apple/android/music/player/Q;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/player/Q$p;->d:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 19
    .line 20
    invoke-direct {v1, v0, v2, p1, p0}, Lcom/apple/android/music/player/U;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;Lcom/apple/android/music/player/Q;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 21
    .line 22
    .line 23
    new-instance p0, Lcom/apple/android/music/player/S;

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-direct {p0, v1, v0, p1}, Lcom/apple/android/music/player/S;-><init>(Lcom/apple/android/music/player/U;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x3

    .line 30
    iget-object v1, v2, Lcom/apple/android/music/player/Q;->i:LUj/d;

    .line 31
    .line 32
    invoke-static {v1, p1, p1, p0, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0

    .line 38
    :catchall_0
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;->cancel()V

    .line 41
    .line 42
    .line 43
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :catch_0
    move-exception p0

    .line 47
    throw p0
.end method
