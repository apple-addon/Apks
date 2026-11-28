.class public final Lcom/apple/android/music/player/Q$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q;->onMetadataUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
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
    c = "com.apple.android.music.player.MediaPlaybackManager$onMetadataUpdated$1"
    f = "MediaPlaybackManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/model/PlayerQueueItem;

.field public final synthetic b:Lcom/apple/android/music/player/Q;

.field public final synthetic c:Lcom/apple/android/music/playback/controller/MediaPlayerController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            "Lcom/apple/android/music/player/Q;",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/Q$g;->a:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/Q$g;->b:Lcom/apple/android/music/player/Q;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/Q$g;->c:Lcom/apple/android/music/playback/controller/MediaPlayerController;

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
    new-instance p1, Lcom/apple/android/music/player/Q$g;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/Q$g;->b:Lcom/apple/android/music/player/Q;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/Q$g;->c:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/Q$g;->a:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/player/Q$g;-><init>(Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/Q$g;->a:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/player/Q$g;->b:Lcom/apple/android/music/player/Q;

    .line 12
    .line 13
    iget-object v1, v0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, Lz3/w;->a()Lz3/w$b;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sget-object v3, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/player/Q$g;->c:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {p0, p1}, Lcom/apple/android/music/player/P;->f(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)Lz3/y;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    iput-object p0, v1, Lz3/w$b;->k:Lz3/y;

    .line 34
    .line 35
    invoke-virtual {v1}, Lz3/w$b;->a()Lz3/w;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v0, p0, v2}, Lcom/apple/android/music/player/Q;->P(Lz3/w;I)V

    .line 40
    .line 41
    .line 42
    :cond_0
    sget-object p0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 43
    .line 44
    new-instance p1, LJ4/A1$a;

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    invoke-direct {p1, p0, v1, v2, v2}, LJ4/A1$a;-><init>(Landroid/os/Bundle;ZZZ)V

    .line 48
    .line 49
    .line 50
    iget-object p0, v0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 53
    .line 54
    if-eqz p0, :cond_1

    .line 55
    .line 56
    invoke-virtual {p0, v1, p1}, LJ4/A1$b;->f(ILJ4/A1$a;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0
.end method
