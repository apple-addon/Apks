.class public final Lcom/apple/android/music/player/s0;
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
    c = "com.apple.android.music.player.MediaSessionManager$switchToCastController$disposable$1$1"
    f = "MediaSessionManager.kt"
    l = {
        0x23d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

.field public b:Lkotlin/jvm/internal/B;

.field public c:I

.field public final synthetic d:Lcom/apple/android/music/player/m0;

.field public final synthetic e:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/m0;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/m0;",
            "Lorg/json/JSONObject;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/s0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/s0;->d:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/s0;->e:Lorg/json/JSONObject;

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
    new-instance p1, Lcom/apple/android/music/player/s0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/s0;->d:Lcom/apple/android/music/player/m0;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/s0;->e:Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/player/s0;-><init>(Lcom/apple/android/music/player/m0;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/s0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/s0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/s0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/player/s0;->c:I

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
    iget-object v0, p0, Lcom/apple/android/music/player/s0;->b:Lkotlin/jvm/internal/B;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/s0;->a:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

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
    iget-object p1, p0, Lcom/apple/android/music/player/s0;->d:Lcom/apple/android/music/player/m0;

    .line 32
    .line 33
    iget-object v1, p1, Lcom/apple/android/music/player/m0;->a:Landroid/os/Handler;

    .line 34
    .line 35
    new-instance v3, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 36
    .line 37
    iget-object v4, p0, Lcom/apple/android/music/player/s0;->e:Lorg/json/JSONObject;

    .line 38
    .line 39
    invoke-direct {v3, v1, v4}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;-><init>(Landroid/os/Handler;Lorg/json/JSONObject;)V

    .line 40
    .line 41
    .line 42
    new-instance v1, Lkotlin/jvm/internal/B;

    .line 43
    .line 44
    invoke-direct {v1}, Lkotlin/jvm/internal/B;-><init>()V

    .line 45
    .line 46
    .line 47
    :try_start_1
    iget-object v4, p1, Lcom/apple/android/music/player/m0;->y:LOj/d;

    .line 48
    .line 49
    new-instance v5, Lcom/apple/android/music/player/s0$a;

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    invoke-direct {v5, p1, v3, v1, v6}, Lcom/apple/android/music/player/s0$a;-><init>(Lcom/apple/android/music/player/m0;Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V

    .line 53
    .line 54
    .line 55
    iput-object v3, p0, Lcom/apple/android/music/player/s0;->a:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 56
    .line 57
    iput-object v1, p0, Lcom/apple/android/music/player/s0;->b:Lkotlin/jvm/internal/B;

    .line 58
    .line 59
    iput v2, p0, Lcom/apple/android/music/player/s0;->c:I

    .line 60
    .line 61
    invoke-static {v4, v5, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 65
    if-ne p1, v0, :cond_2

    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_2
    move-object v0, v1

    .line 69
    move-object p0, v3

    .line 70
    :goto_0
    :try_start_2
    check-cast p1, Ljava/lang/Number;

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 73
    .line 74
    .line 75
    iget-boolean p1, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 76
    .line 77
    if-nez p1, :cond_3

    .line 78
    .line 79
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->release()V

    .line 80
    .line 81
    .line 82
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :catchall_1
    move-exception p1

    .line 86
    move-object v0, v1

    .line 87
    move-object p0, v3

    .line 88
    :goto_1
    iget-boolean v0, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 89
    .line 90
    if-nez v0, :cond_4

    .line 91
    .line 92
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->release()V

    .line 93
    .line 94
    .line 95
    :cond_4
    throw p1
.end method
