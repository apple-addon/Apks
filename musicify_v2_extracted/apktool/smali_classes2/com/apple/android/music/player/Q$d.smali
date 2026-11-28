.class public final Lcom/apple/android/music/player/Q$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q;->onBufferingStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Z)V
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
    c = "com.apple.android.music.player.MediaPlaybackManager$onBufferingStateChanged$1"
    f = "MediaPlaybackManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/controller/MediaPlayerController;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/player/Q;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/controller/MediaPlayerController;ZLcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Z",
            "Lcom/apple/android/music/player/Q;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/Q$d;->a:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/player/Q$d;->b:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/Q$d;->c:Lcom/apple/android/music/player/Q;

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
    new-instance p1, Lcom/apple/android/music/player/Q$d;

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/player/Q$d;->b:Z

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/Q$d;->c:Lcom/apple/android/music/player/Q;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/Q$d;->a:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/player/Q$d;-><init>(Lcom/apple/android/music/playback/controller/MediaPlayerController;ZLcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/android/music/player/Q$d;->a:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackState()I

    .line 9
    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/apple/android/music/player/Q$d;->b:Z

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    const/4 v2, 0x1

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackState()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eq v0, v2, :cond_2

    .line 23
    .line 24
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackState()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-ne p1, v1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move v1, v2

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    :goto_0
    const/4 v1, 0x3

    .line 34
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/player/Q$d;->c:Lcom/apple/android/music/player/Q;

    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/player/Q;->c:Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lz3/F$c;

    .line 53
    .line 54
    invoke-interface {v0, v1}, Lz3/F$c;->onPlaybackStateChanged(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/player/Q;->getPlayWhenReady()Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-interface {v0, v3, v2}, Lz3/F$c;->onPlayWhenReadyChanged(ZI)V

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0
.end method
