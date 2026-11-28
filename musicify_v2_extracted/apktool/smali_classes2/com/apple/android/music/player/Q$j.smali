.class public final Lcom/apple/android/music/player/Q$j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q;->onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V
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
    c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackError$2"
    f = "MediaPlaybackManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/model/MediaPlayerException;

.field public final synthetic b:Lcom/apple/android/music/player/Q;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/MediaPlayerException;Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/model/MediaPlayerException;",
            "Lcom/apple/android/music/player/Q;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q$j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/Q$j;->a:Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/Q$j;->b:Lcom/apple/android/music/player/Q;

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
    new-instance p1, Lcom/apple/android/music/player/Q$j;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/Q$j;->a:Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/Q$j;->b:Lcom/apple/android/music/player/Q;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/player/Q$j;-><init>(Lcom/apple/android/music/playback/model/MediaPlayerException;Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q$j;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q$j;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/Q$j;->a:Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getExtraParams()Ljava/util/Map;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    instance-of v1, v0, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/player/Q$j;->b:Lcom/apple/android/music/player/Q;

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 39
    .line 40
    iget-object v1, v1, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 41
    .line 42
    new-instance v2, Landroid/os/Bundle;

    .line 43
    .line 44
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 45
    .line 46
    .line 47
    check-cast v0, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;->getQueueItemProvider()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    const-string v4, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"

    .line 54
    .line 55
    invoke-virtual {v2, v4, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 56
    .line 57
    .line 58
    const-string v3, "com.apple.android.music.playback.event.EXTRA_QUEUE_REPLACE_REMAINING_COUNT"

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;->getRemainingItemCount()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    new-instance v0, LJ4/r4;

    .line 70
    .line 71
    const-string v3, "com.apple.android.music.playback.event.EVENT_QUEUE_REPLACE_EXCEPTION"

    .line 72
    .line 73
    sget-object v4, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 74
    .line 75
    invoke-direct {v0, v3, v4}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v0, v2}, LJ4/q2;->a(LJ4/r4;Landroid/os/Bundle;)V

    .line 79
    .line 80
    .line 81
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    const/16 v1, 0xe

    .line 86
    .line 87
    if-ne v0, v1, :cond_2

    .line 88
    .line 89
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 90
    .line 91
    if-eqz v0, :cond_2

    .line 92
    .line 93
    iget-object v0, v0, Lz3/w;->d:Lz3/y;

    .line 94
    .line 95
    if-eqz v0, :cond_2

    .line 96
    .line 97
    iget-object v0, v0, Lz3/y;->J:Landroid/os/Bundle;

    .line 98
    .line 99
    if-eqz v0, :cond_2

    .line 100
    .line 101
    const-string v2, "com.apple.android.music.playback.metadata.IS_LIVE_RADIO_STATION"

    .line 102
    .line 103
    const/4 v3, 0x0

    .line 104
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    const/4 v2, 0x1

    .line 109
    if-ne v0, v2, :cond_2

    .line 110
    .line 111
    new-instance v0, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 112
    .line 113
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    new-instance v3, Lcom/apple/android/music/playback/util/FailedActionException;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    if-nez v4, :cond_1

    .line 124
    .line 125
    const-string v4, "Radio station playback failed"

    .line 126
    .line 127
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    invoke-direct {v3, v4, v5}, Lcom/apple/android/music/playback/util/FailedActionException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    invoke-direct {v0, v2, v3}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 135
    .line 136
    .line 137
    move-object v8, v0

    .line 138
    goto :goto_0

    .line 139
    :cond_2
    move-object v8, p1

    .line 140
    :goto_0
    new-instance v6, Lz3/D;

    .line 141
    .line 142
    sget-object v10, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 143
    .line 144
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 145
    .line 146
    .line 147
    move-result-wide v11

    .line 148
    const-string v7, "com.apple.android.music.playback.event.PLAYBACK_ERROR"

    .line 149
    .line 150
    const/16 v9, 0x3e8

    .line 151
    .line 152
    invoke-direct/range {v6 .. v12}, Lz3/D;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILandroid/os/Bundle;J)V

    .line 153
    .line 154
    .line 155
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->c:Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 162
    .line 163
    .line 164
    move-result v3

    .line 165
    if-eqz v3, :cond_3

    .line 166
    .line 167
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v3

    .line 171
    check-cast v3, Lz3/F$c;

    .line 172
    .line 173
    invoke-interface {v3, v6}, Lz3/F$c;->onPlayerError(Lz3/D;)V

    .line 174
    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    if-ne p1, v1, :cond_4

    .line 182
    .line 183
    iget-object p1, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 184
    .line 185
    iget-object p1, p1, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 186
    .line 187
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    if-nez p1, :cond_4

    .line 192
    .line 193
    const/4 p1, 0x0

    .line 194
    iput-object p1, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 195
    .line 196
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 201
    .line 202
    .line 203
    move-result p1

    .line 204
    if-eqz p1, :cond_4

    .line 205
    .line 206
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    check-cast p1, Lz3/F$c;

    .line 211
    .line 212
    sget-object v0, Lz3/y;->L:Lz3/y;

    .line 213
    .line 214
    invoke-interface {p1, v0}, Lz3/F$c;->onMediaMetadataChanged(Lz3/y;)V

    .line 215
    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 219
    .line 220
    return-object p0
.end method
