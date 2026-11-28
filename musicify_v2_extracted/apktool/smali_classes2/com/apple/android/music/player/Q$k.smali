.class public final Lcom/apple/android/music/player/Q$k;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q;->onPlaybackModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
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
    c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackModeChanged$1"
    f = "MediaPlaybackManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/Q;

.field public final synthetic b:Lcom/apple/android/music/playback/queue/PlaybackModeContainer;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/Q;",
            "Lcom/apple/android/music/playback/queue/PlaybackModeContainer;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q$k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/Q$k;->a:Lcom/apple/android/music/player/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/Q$k;->b:Lcom/apple/android/music/playback/queue/PlaybackModeContainer;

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
    new-instance p1, Lcom/apple/android/music/player/Q$k;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/Q$k;->a:Lcom/apple/android/music/player/Q;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/Q$k;->b:Lcom/apple/android/music/playback/queue/PlaybackModeContainer;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/player/Q$k;-><init>(Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q$k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q$k;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/Q$k;->a:Lcom/apple/android/music/player/Q;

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
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_a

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
    const/4 v2, 0x1

    .line 27
    const/4 v3, 0x0

    .line 28
    iget-object v4, p0, Lcom/apple/android/music/player/Q$k;->b:Lcom/apple/android/music/playback/queue/PlaybackModeContainer;

    .line 29
    .line 30
    if-eqz v4, :cond_2

    .line 31
    .line 32
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->didShuffleModeChange()Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-ne v5, v2, :cond_2

    .line 37
    .line 38
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getShuffleMode()I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-ne v5, v2, :cond_1

    .line 43
    .line 44
    move v5, v2

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move v5, v3

    .line 47
    :goto_1
    invoke-interface {v1, v5}, Lz3/F$c;->onShuffleModeEnabledChanged(Z)V

    .line 48
    .line 49
    .line 50
    :cond_2
    if-eqz v4, :cond_6

    .line 51
    .line 52
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->didRepeatModeChanged()Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-ne v5, v2, :cond_6

    .line 57
    .line 58
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getRepeatMode()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_4

    .line 63
    .line 64
    if-eq v5, v2, :cond_3

    .line 65
    .line 66
    const/4 v6, 0x2

    .line 67
    if-eq v5, v6, :cond_5

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    move v6, v2

    .line 71
    goto :goto_3

    .line 72
    :cond_4
    :goto_2
    move v6, v3

    .line 73
    :cond_5
    :goto_3
    invoke-interface {v1, v6}, Lz3/F$c;->onRepeatModeChanged(I)V

    .line 74
    .line 75
    .line 76
    :cond_6
    if-eqz v4, :cond_0

    .line 77
    .line 78
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->didContinuousPlaybackModeChanged()Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-ne v5, v2, :cond_0

    .line 83
    .line 84
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getContinuousPlaybackMode()I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-ne v4, v2, :cond_0

    .line 89
    .line 90
    iget-object v2, p1, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 91
    .line 92
    iget-object v2, v2, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 93
    .line 94
    invoke-interface {v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-nez v2, :cond_7

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_7
    new-instance v4, Lcom/apple/android/music/player/Z0;

    .line 102
    .line 103
    invoke-direct {v4}, Lcom/apple/android/music/player/Z0;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Ljava/util/Collection;

    .line 111
    .line 112
    iget-object v5, p1, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 113
    .line 114
    iget-object v6, v5, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 115
    .line 116
    invoke-interface {v6}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getQueueItems()Ljava/util/List;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    const-string v7, "getQueueItems(...)"

    .line 121
    .line 122
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    check-cast v6, Ljava/lang/Iterable;

    .line 126
    .line 127
    invoke-static {v6, v2}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    new-instance v6, Ljava/util/ArrayList;

    .line 132
    .line 133
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    :cond_8
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    if-eqz v7, :cond_9

    .line 145
    .line 146
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    check-cast v7, Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 151
    .line 152
    sget-object v8, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 153
    .line 154
    iget-object v9, v5, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 155
    .line 156
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    invoke-static {v9, v7}, Lcom/apple/android/music/player/P;->e(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)Lz3/w;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    if-eqz v7, :cond_8

    .line 164
    .line 165
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_9
    iput-object v6, v4, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 170
    .line 171
    iput-object v4, p1, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 172
    .line 173
    invoke-interface {v1, v4, v3}, Lz3/F$c;->onTimelineChanged(Lz3/M;I)V

    .line 174
    .line 175
    .line 176
    goto/16 :goto_0

    .line 177
    .line 178
    :cond_a
    iget-object p0, p1, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 179
    .line 180
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->g()V

    .line 181
    .line 182
    .line 183
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 184
    .line 185
    return-object p0
.end method
