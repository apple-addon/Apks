.class public final Lcom/apple/android/music/player/Q$m;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q;->onPlaybackStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V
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
    c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackStateChanged$1"
    f = "MediaPlaybackManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/Q;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/playback/controller/MediaPlayerController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/Q;ILcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/Q;",
            "I",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q$m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/Q$m;->a:Lcom/apple/android/music/player/Q;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/android/music/player/Q$m;->b:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/Q$m;->c:Lcom/apple/android/music/playback/controller/MediaPlayerController;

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
    new-instance p1, Lcom/apple/android/music/player/Q$m;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/player/Q$m;->b:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/Q$m;->c:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/Q$m;->a:Lcom/apple/android/music/player/Q;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/player/Q$m;-><init>(Lcom/apple/android/music/player/Q;ILcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q$m;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q$m;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q$m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/android/music/player/Q$m;->a:Lcom/apple/android/music/player/Q;

    .line 7
    .line 8
    iget-object v0, p1, Lcom/apple/android/music/player/Q;->c:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lz3/F$c;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/apple/android/music/player/Q;->isPlaying()Z

    .line 27
    .line 28
    .line 29
    iget-object v2, p0, Lcom/apple/android/music/player/Q$m;->c:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 30
    .line 31
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->isBuffering()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    iget v3, p0, Lcom/apple/android/music/player/Q$m;->b:I

    .line 36
    .line 37
    invoke-static {v3, v2}, Lcom/apple/android/music/player/Q$a;->a(IZ)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-interface {v1, v2}, Lz3/F$c;->onPlaybackStateChanged(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/music/player/Q;->getPlayWhenReady()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    const/4 v3, 0x1

    .line 49
    invoke-interface {v1, v2, v3}, Lz3/F$c;->onPlayWhenReadyChanged(ZI)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0
.end method
