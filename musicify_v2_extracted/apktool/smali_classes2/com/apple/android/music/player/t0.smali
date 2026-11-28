.class public final Lcom/apple/android/music/player/t0;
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
    c = "com.apple.android.music.player.MediaSessionManager$switchToLocalController$1"
    f = "MediaSessionManager.kt"
    l = {
        0x211
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

.field public c:I

.field public final synthetic d:Z

.field public final synthetic e:Lcom/apple/android/music/player/m0;

.field public final synthetic f:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public constructor <init>(ZLcom/apple/android/music/player/m0;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IILkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/player/t0;->d:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/t0;->e:Lcom/apple/android/music/player/m0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/t0;->f:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/player/t0;->g:I

    .line 8
    .line 9
    iput p5, p0, Lcom/apple/android/music/player/t0;->h:I

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/android/music/player/t0;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/player/t0;->f:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 4
    .line 5
    iget v4, p0, Lcom/apple/android/music/player/t0;->g:I

    .line 6
    .line 7
    iget-boolean v1, p0, Lcom/apple/android/music/player/t0;->d:Z

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/t0;->e:Lcom/apple/android/music/player/m0;

    .line 10
    .line 11
    iget v5, p0, Lcom/apple/android/music/player/t0;->h:I

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player/t0;-><init>(ZLcom/apple/android/music/player/m0;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/t0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/t0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/t0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/player/t0;->c:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    iget-object v4, p0, Lcom/apple/android/music/player/t0;->e:Lcom/apple/android/music/player/m0;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget v0, p0, Lcom/apple/android/music/player/t0;->a:I

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/player/t0;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, v4, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 33
    .line 34
    instance-of v1, p1, LY9/f;

    .line 35
    .line 36
    if-nez v1, :cond_3

    .line 37
    .line 38
    instance-of v1, p1, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    move v1, v3

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    :goto_0
    move v1, v2

    .line 46
    :goto_1
    if-eqz v1, :cond_5

    .line 47
    .line 48
    iget-object p1, v4, Lcom/apple/android/music/player/m0;->a:Landroid/os/Handler;

    .line 49
    .line 50
    invoke-static {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerControllerFactory;->createLocalController(Landroid/os/Handler;)Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object v5, v4, Lcom/apple/android/music/player/m0;->k:Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;

    .line 55
    .line 56
    invoke-interface {p1, v5}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lcom/apple/android/music/player/t0;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 60
    .line 61
    iput v1, p0, Lcom/apple/android/music/player/t0;->a:I

    .line 62
    .line 63
    iput v2, p0, Lcom/apple/android/music/player/t0;->c:I

    .line 64
    .line 65
    iget-boolean v5, p0, Lcom/apple/android/music/player/t0;->d:Z

    .line 66
    .line 67
    invoke-virtual {v4, p1, v5, p0}, Lcom/apple/android/music/player/m0;->h(Lcom/apple/android/music/playback/controller/MediaPlayerController;ZLgi/c;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    if-ne v5, v0, :cond_4

    .line 72
    .line 73
    return-object v0

    .line 74
    :cond_4
    move v0, v1

    .line 75
    move-object v1, p1

    .line 76
    :goto_2
    move-object p1, v1

    .line 77
    move v1, v0

    .line 78
    :cond_5
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/apple/android/music/player/t0;->f:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 82
    .line 83
    if-eqz v0, :cond_7

    .line 84
    .line 85
    const/4 v5, -0x1

    .line 86
    iget v6, p0, Lcom/apple/android/music/player/t0;->h:I

    .line 87
    .line 88
    iget p0, p0, Lcom/apple/android/music/player/t0;->g:I

    .line 89
    .line 90
    if-eq p0, v5, :cond_6

    .line 91
    .line 92
    invoke-interface {p1, v0, v6, v2, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V

    .line 93
    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_6
    invoke-interface {p1, v0, v6, v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V

    .line 97
    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_7
    invoke-interface {p1, v2, v3}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->restoreState(ZZ)V

    .line 101
    .line 102
    .line 103
    :goto_3
    if-eqz v1, :cond_a

    .line 104
    .line 105
    iget-object p0, v4, Lcom/apple/android/music/player/m0;->i:LY9/f;

    .line 106
    .line 107
    if-eqz p0, :cond_8

    .line 108
    .line 109
    invoke-virtual {p0}, LY9/f;->release()V

    .line 110
    .line 111
    .line 112
    :cond_8
    const/4 p0, 0x0

    .line 113
    iput-object p0, v4, Lcom/apple/android/music/player/m0;->i:LY9/f;

    .line 114
    .line 115
    new-instance p0, Landroid/os/Bundle;

    .line 116
    .line 117
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 118
    .line 119
    .line 120
    iget-object p1, v4, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 121
    .line 122
    if-eqz p1, :cond_9

    .line 123
    .line 124
    iget-object p1, p1, LJ4/q2;->a:LJ4/G2;

    .line 125
    .line 126
    iget-object p1, p1, LJ4/G2;->D:Landroid/os/Bundle;

    .line 127
    .line 128
    if-eqz p1, :cond_9

    .line 129
    .line 130
    invoke-virtual {p0, p1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 131
    .line 132
    .line 133
    :cond_9
    const-string p1, "com.apple.android.music.EXTRA_REMOTE_PARTY_CONNECTED"

    .line 134
    .line 135
    invoke-virtual {p0, p1, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 136
    .line 137
    .line 138
    const-string p1, "com.apple.android.music.IS_REMOTE_PLAYBACK"

    .line 139
    .line 140
    invoke-virtual {p0, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    const-string p1, "com.apple.android.music.EXTRA_REMOTE_PARTY_ROUTE_TYPE"

    .line 144
    .line 145
    invoke-virtual {p0, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    iget-object p1, v4, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 149
    .line 150
    if-eqz p1, :cond_a

    .line 151
    .line 152
    invoke-virtual {p1, p0}, LJ4/q2;->e(Landroid/os/Bundle;)V

    .line 153
    .line 154
    .line 155
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 156
    .line 157
    return-object p0
.end method
