.class public final Lcom/apple/android/music/player/Q$z;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q;->R(II)V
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
    c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceVolume$1$1"
    f = "MediaPlaybackManager.kt"
    l = {
        0x32b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

.field public final synthetic d:Lcom/apple/android/music/player/Q;


# direct methods
.method public constructor <init>(ILcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;",
            "Lcom/apple/android/music/player/Q;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q$z;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/Q$z;->b:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/Q$z;->c:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/Q$z;->d:Lcom/apple/android/music/player/Q;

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
    new-instance p1, Lcom/apple/android/music/player/Q$z;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/Q$z;->c:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/Q$z;->d:Lcom/apple/android/music/player/Q;

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/android/music/player/Q$z;->b:I

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/player/Q$z;-><init>(ILcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q$z;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q$z;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q$z;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/Q$z;->a:I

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
    goto :goto_0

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
    new-instance p1, Lui/f;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    const/16 v3, 0x14

    .line 29
    .line 30
    invoke-direct {p1, v1, v3, v2}, Lui/d;-><init>(III)V

    .line 31
    .line 32
    .line 33
    iget v1, p0, Lcom/apple/android/music/player/Q$z;->b:I

    .line 34
    .line 35
    invoke-static {v1, p1}, Lui/j;->i(ILui/f;)I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iget-object v1, p0, Lcom/apple/android/music/player/Q$z;->c:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getVolume()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eq v3, p1, :cond_2

    .line 46
    .line 47
    int-to-float v3, p1

    .line 48
    const/high16 v4, 0x41a00000    # 20.0f

    .line 49
    .line 50
    div-float/2addr v3, v4

    .line 51
    new-instance v4, Ljava/lang/Float;

    .line 52
    .line 53
    invoke-direct {v4, v3}, Ljava/lang/Float;-><init>(F)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v4}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->setVolume(Ljava/lang/Float;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/apple/android/music/player/Q$z;->d:Lcom/apple/android/music/player/Q;

    .line 60
    .line 61
    iget-object v3, v1, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 62
    .line 63
    iget-object v3, v3, Lcom/apple/android/music/player/m0;->y:LOj/d;

    .line 64
    .line 65
    new-instance v4, Lcom/apple/android/music/player/Q$z$a;

    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    invoke-direct {v4, v1, p1, v5}, Lcom/apple/android/music/player/Q$z$a;-><init>(Lcom/apple/android/music/player/Q;ILkotlin/coroutines/Continuation;)V

    .line 69
    .line 70
    .line 71
    iput v2, p0, Lcom/apple/android/music/player/Q$z;->a:I

    .line 72
    .line 73
    invoke-static {v3, v4, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    if-ne p0, v0, :cond_2

    .line 78
    .line 79
    return-object v0

    .line 80
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0
.end method
