.class final Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->computeTransitionJob(Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;)LNj/r0;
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
    c = "com.apple.android.music.playback.player.PlayerAudioFadeControl$computeTransitionJob$1"
    f = "PlayerAudioFadeControl.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $fadeInPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

.field final synthetic $fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;",
            "Lcom/google/android/exoplayer2/MediaPeriodHolder;",
            "Lcom/google/android/exoplayer2/MediaPeriodHolder;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->this$0:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->$fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->$fadeInPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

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
    new-instance p1, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->this$0:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->$fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->$fadeInPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;-><init>(Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;Lcom/google/android/exoplayer2/MediaPeriodHolder;Lcom/google/android/exoplayer2/MediaPeriodHolder;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->this$0:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->$fadeOutPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 17
    .line 18
    invoke-static {p1, v2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->access$getPlayerMediaItemFromPeriodHolder(Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->this$0:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->$fadeInPeriodHolder:Lcom/google/android/exoplayer2/MediaPeriodHolder;

    .line 25
    .line 26
    invoke-static {v2, v3}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->access$getPlayerMediaItemFromPeriodHolder(Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;Lcom/google/android/exoplayer2/MediaPeriodHolder;)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v3, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->this$0:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;

    .line 31
    .line 32
    invoke-static {v3, p1, v2}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->access$setComposerTransition(Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    sub-long/2addr v2, v0

    .line 41
    new-instance v0, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    const-string v1, "computeTransitionJob ready? "

    .line 44
    .line 45
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string p1, " , time elapsed "

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v0, "PlayerAudioFadeControl"

    .line 64
    .line 65
    invoke-static {v0, p1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl$computeTransitionJob$1;->this$0:Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;

    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;->access$setComputeTransitionJobExecuted$p(Lcom/apple/android/music/playback/player/PlayerAudioFadeControl;Z)V

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0

    .line 77
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 80
    .line 81
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p0
.end method
