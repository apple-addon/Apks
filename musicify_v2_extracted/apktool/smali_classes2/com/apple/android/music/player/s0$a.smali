.class public final Lcom/apple/android/music/player/s0$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/s0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Ljava/lang/Integer;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.MediaSessionManager$switchToCastController$disposable$1$1$1"
    f = "MediaSessionManager.kt"
    l = {
        0x23f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/player/m0;

.field public final synthetic c:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

.field public final synthetic d:Lkotlin/jvm/internal/B;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/m0;Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/s0$a;->b:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/s0$a;->c:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/s0$a;->d:Lkotlin/jvm/internal/B;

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
    new-instance p1, Lcom/apple/android/music/player/s0$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/s0$a;->c:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/s0$a;->d:Lkotlin/jvm/internal/B;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/s0$a;->b:Lcom/apple/android/music/player/m0;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/player/s0$a;-><init>(Lcom/apple/android/music/player/m0;Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/s0$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/s0$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/s0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/s0$a;->a:I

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
    iget-object p1, p0, Lcom/apple/android/music/player/s0$a;->c:Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 26
    .line 27
    iput v2, p0, Lcom/apple/android/music/player/s0$a;->a:I

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/player/s0$a;->b:Lcom/apple/android/music/player/m0;

    .line 30
    .line 31
    invoke-virtual {v1, p1, v2, p0}, Lcom/apple/android/music/player/m0;->h(Lcom/apple/android/music/playback/controller/MediaPlayerController;ZLgi/c;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-ne p1, v0, :cond_2

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_2
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/player/s0$a;->d:Lkotlin/jvm/internal/B;

    .line 39
    .line 40
    iput-boolean v2, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 41
    .line 42
    const-string p0, "m0"

    .line 43
    .line 44
    const-string p1, "switchToCastController() switch complete"

    .line 45
    .line 46
    invoke-static {p0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    new-instance p1, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 53
    .line 54
    .line 55
    return-object p1
.end method
