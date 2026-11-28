.class public final Lcom/apple/android/music/player/Q$s;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q;->onVideoSizeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;IIF)V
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
    c = "com.apple.android.music.player.MediaPlaybackManager$onVideoSizeChanged$1"
    f = "MediaPlaybackManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lcom/apple/android/music/player/Q;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public constructor <init>(FLcom/apple/android/music/player/Q;IILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Lcom/apple/android/music/player/Q;",
            "II",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q$s;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/Q$s;->a:F

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/Q$s;->b:Lcom/apple/android/music/player/Q;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/android/music/player/Q$s;->c:I

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/player/Q$s;->d:I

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
    new-instance v0, Lcom/apple/android/music/player/Q$s;

    .line 2
    .line 3
    iget v3, p0, Lcom/apple/android/music/player/Q$s;->c:I

    .line 4
    .line 5
    iget v4, p0, Lcom/apple/android/music/player/Q$s;->d:I

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/player/Q$s;->a:F

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/Q$s;->b:Lcom/apple/android/music/player/Q;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/Q$s;-><init>(FLcom/apple/android/music/player/Q;IILkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q$s;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q$s;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q$s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget p1, p0, Lcom/apple/android/music/player/Q$s;->a:F

    .line 7
    .line 8
    float-to-double v0, p1

    .line 9
    const-wide/16 v2, 0x0

    .line 10
    .line 11
    cmpl-double v0, v0, v2

    .line 12
    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Lz3/W;

    .line 16
    .line 17
    iget v1, p0, Lcom/apple/android/music/player/Q$s;->c:I

    .line 18
    .line 19
    iget v2, p0, Lcom/apple/android/music/player/Q$s;->d:I

    .line 20
    .line 21
    invoke-direct {v0, p1, v1, v2}, Lz3/W;-><init>(FII)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/player/Q$s;->b:Lcom/apple/android/music/player/Q;

    .line 25
    .line 26
    iput-object v0, p0, Lcom/apple/android/music/player/Q;->e:Lz3/W;

    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/player/Q;->c:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lz3/F$c;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/apple/android/music/player/Q;->e:Lz3/W;

    .line 47
    .line 48
    invoke-interface {v0, v1}, Lz3/F$c;->onVideoSizeChanged(Lz3/W;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0
.end method
