.class public final LY9/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/controller/MediaPlayerController;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY9/f$a;,
        LY9/f$b;,
        LY9/f$c;
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Landroid/os/Handler;

.field public c:Ljava/util/AbstractSet;

.field public final d:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field public final e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

.field public f:Lpa/e;

.field public final g:LY9/f$b;

.field public h:LZ9/a;

.field public j:Z

.field public k:Z

.field public l:Z

.field public final x:LBa/c0;

.field public y:Z


# direct methods
.method public constructor <init>(Landroid/os/Handler;)V
    .locals 5

    .line 1
    const-string v0, "eventHandler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    const-class v0, LY9/f;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LY9/f;->a:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, LY9/f;->c:Ljava/util/AbstractSet;

    .line 23
    .line 24
    new-instance v0, LY9/f$b;

    .line 25
    .line 26
    invoke-direct {v0, p0}, LY9/f$b;-><init>(LY9/f;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LY9/f;->g:LY9/f$b;

    .line 30
    .line 31
    new-instance v1, Laa/b;

    .line 32
    .line 33
    invoke-direct {v1}, Laa/b;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v1, p0, LY9/f;->h:LZ9/a;

    .line 37
    .line 38
    new-instance v1, Landroid/os/HandlerThread;

    .line 39
    .line 40
    const-string v2, "WranglerPlayerController:Handler"

    .line 41
    .line 42
    invoke-direct {v1, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 46
    .line 47
    .line 48
    new-instance v2, Landroid/os/Handler;

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-direct {v2, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 55
    .line 56
    .line 57
    iput-object v2, p0, LY9/f;->b:Landroid/os/Handler;

    .line 58
    .line 59
    invoke-static {}, Lcom/apple/android/music/playback/player/MediaPlayerContextFactory;->createPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iput-object v1, p0, LY9/f;->d:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 64
    .line 65
    new-instance v3, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 66
    .line 67
    const/4 v4, 0x0

    .line 68
    invoke-direct {v3, v1, v2, p1, v4}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Landroid/os/Handler;Landroid/os/Handler;I)V

    .line 69
    .line 70
    .line 71
    iput-object v3, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 72
    .line 73
    invoke-interface {v3, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->addListener(Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;)V

    .line 74
    .line 75
    .line 76
    new-instance p1, Lpa/e;

    .line 77
    .line 78
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 79
    .line 80
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, LY9/e;

    .line 85
    .line 86
    invoke-direct {v1, v4}, LY9/e;-><init>(I)V

    .line 87
    .line 88
    .line 89
    invoke-direct {p1, v0, p0, v1}, Lpa/e;-><init>(Landroid/content/Context;LY9/f;LY9/e;)V

    .line 90
    .line 91
    .line 92
    iput-object p1, p0, LY9/f;->f:Lpa/e;

    .line 93
    .line 94
    new-instance p1, LBa/c0;

    .line 95
    .line 96
    const/4 v0, 0x2

    .line 97
    invoke-direct {p1, p0, v0}, LBa/c0;-><init>(Ljava/lang/Object;I)V

    .line 98
    .line 99
    .line 100
    iput-object p1, p0, LY9/f;->x:LBa/c0;

    .line 101
    .line 102
    return-void
.end method


# virtual methods
.method public final a(Loi/l;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LK/x;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, v1, p1}, LK/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LY9/f;->b:Landroid/os/Handler;

    .line 8
    .line 9
    sget p1, LOj/f;->a:I

    .line 10
    .line 11
    new-instance p1, LOj/d;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const-string v3, "WranglerPlayerController"

    .line 15
    .line 16
    invoke-direct {p1, p0, v3, v2}, LOj/d;-><init>(Landroid/os/Handler;Ljava/lang/String;Z)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    new-instance v2, LU3/f;

    .line 24
    .line 25
    invoke-direct {v2, v0, v1}, LU3/f;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, LUj/d;->a:Lei/e;

    .line 29
    .line 30
    invoke-virtual {p1, p0, v2}, LOj/d;->c0(Lei/e;Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LY9/f;->c:Ljava/util/AbstractSet;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lbi/L;->v(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LY9/f;->c:Ljava/util/AbstractSet;

    .line 13
    .line 14
    return-void
.end method

.method public final addQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
    .locals 1

    .line 1
    const-string v0, "queueProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 7
    .line 8
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->addItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final b(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    new-instance v0, LBa/d0;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, p1, v1, p0}, LBa/d0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, LY9/f;->a(Loi/l;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final c(Ljava/lang/String;Ljava/util/ArrayList;Lgi/c;)Ljava/io/Serializable;
    .locals 5

    .line 1
    instance-of v0, p3, LY9/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LY9/l;

    .line 7
    .line 8
    iget v1, v0, LY9/l;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LY9/l;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LY9/l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LY9/l;-><init>(LY9/f;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LY9/l;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LY9/l;->c:I

    .line 30
    .line 31
    sget-object v2, Lbi/y;->a:Lbi/y;

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, 0x0

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    if-ne v1, v3, :cond_1

    .line 38
    .line 39
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 55
    .line 56
    .line 57
    new-instance p0, Lw9/Q;

    .line 58
    .line 59
    invoke-direct {p0, v4}, Lw9/Q;-><init>(Z)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->storeFrontLanguageOrDefault()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    iput v3, v0, LY9/l;->c:I

    .line 74
    .line 75
    invoke-virtual {p0, p1, p2, v2, v0}, Lw9/Q;->H(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-ne p0, p3, :cond_3

    .line 80
    .line 81
    return-object p3

    .line 82
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 83
    .line 84
    if-eqz p0, :cond_a

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-eqz p0, :cond_a

    .line 91
    .line 92
    new-instance p1, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    array-length p2, p0

    .line 98
    :goto_2
    const/4 p3, 0x0

    .line 99
    if-ge v4, p2, :cond_6

    .line 100
    .line 101
    aget-object v0, p0, v4

    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    if-eqz v1, :cond_5

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    if-eqz v1, :cond_4

    .line 114
    .line 115
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 116
    .line 117
    .line 118
    move-result-object p3

    .line 119
    :cond_4
    if-eqz p3, :cond_5

    .line 120
    .line 121
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_6
    const/16 p0, 0xa

    .line 128
    .line 129
    invoke-static {p1, p0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    invoke-static {p0}, Lbi/G;->n(I)I

    .line 134
    .line 135
    .line 136
    move-result p0

    .line 137
    const/16 p2, 0x10

    .line 138
    .line 139
    if-ge p0, p2, :cond_7

    .line 140
    .line 141
    move p0, p2

    .line 142
    :cond_7
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 143
    .line 144
    invoke-direct {p2, p0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_9

    .line 156
    .line 157
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 162
    .line 163
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    if-eqz p1, :cond_8

    .line 175
    .line 176
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    goto :goto_4

    .line 181
    :cond_8
    move-object p1, p3

    .line 182
    :goto_4
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    new-instance v1, Lkotlin/Pair;

    .line 186
    .line 187
    invoke-direct {v1, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_9
    return-object p2

    .line 203
    :cond_a
    return-object v2
.end method

.method public final canAddToQueueSection()Z
    .locals 1

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    const/16 v0, 0xa

    .line 4
    .line 5
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canAddItems(I)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final canAppendToPlaybackQueue()Z
    .locals 1

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canAddItems(I)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public final canEditPlaybackQueue()Z
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canEdit()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final canPrependToPlaybackQueue()Z
    .locals 1

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canAddItems(I)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public final canSeek()Z
    .locals 3

    .line 1
    iget-object p0, p0, LY9/f;->f:Lpa/e;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 7
    .line 8
    iget-object p0, p0, Lsa/f;->f:Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 9
    .line 10
    const-string v1, "supportedCommands"

    .line 11
    .line 12
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_SeekToPlaybackPosition:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 16
    .line 17
    const-string v2, "command"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0, v1}, LGj/f;->e(Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getEnabled()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0

    .line 33
    :cond_0
    return v0
.end method

.method public final canSetContinuousPlaybackMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetContinuousPlaybackMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final canSetCrossFadeMode()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final canSetRadioLikeState()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final canSetRepeatMode()Z
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->canSetRepeatMode()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final canSetShuffleMode()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final canSkipToNextItem()Z
    .locals 1

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->nextItemIndexForIndex(I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/4 v0, -0x1

    .line 12
    if-eq p0, v0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public final canSkipToPreviousItem()Z
    .locals 3

    .line 1
    iget-object p0, p0, LY9/f;->f:Lpa/e;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 7
    .line 8
    iget-object p0, p0, Lsa/f;->f:Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;

    .line 9
    .line 10
    const-string v1, "supportedCommands"

    .line 11
    .line 12
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_PreviousTrack:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 16
    .line 17
    const-string v2, "command"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0, v1}, LGj/f;->e(Lcom/apple/android/music/remoteclient/generated/SupportedCommandsProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;->getEnabled()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0

    .line 33
    :cond_0
    return v0
.end method

.method public final canSkipToQueueItem()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final clearQueueSection()V
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->clearQueueSection()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d(ILgi/c;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, LY9/m;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, LY9/m;

    .line 11
    .line 12
    iget v3, v2, LY9/m;->j:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, LY9/m;->j:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, LY9/m;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, LY9/m;-><init>(LY9/f;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, LY9/m;->g:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, LY9/m;->j:I

    .line 34
    .line 35
    sget-object v5, Lbi/y;->a:Lbi/y;

    .line 36
    .line 37
    const/4 v6, 0x4

    .line 38
    const/4 v7, 0x3

    .line 39
    const/4 v8, 0x2

    .line 40
    const/4 v9, 0x1

    .line 41
    if-eqz v4, :cond_5

    .line 42
    .line 43
    if-eq v4, v9, :cond_4

    .line 44
    .line 45
    if-eq v4, v8, :cond_3

    .line 46
    .line 47
    if-eq v4, v7, :cond_2

    .line 48
    .line 49
    if-ne v4, v6, :cond_1

    .line 50
    .line 51
    iget-object v0, v2, LY9/m;->f:Ljava/util/Map;

    .line 52
    .line 53
    check-cast v0, Ljava/util/Map;

    .line 54
    .line 55
    iget-object v3, v2, LY9/m;->e:Ljava/util/Map;

    .line 56
    .line 57
    check-cast v3, Ljava/util/Map;

    .line 58
    .line 59
    iget-object v4, v2, LY9/m;->d:Ljava/util/List;

    .line 60
    .line 61
    check-cast v4, Ljava/util/List;

    .line 62
    .line 63
    iget-object v6, v2, LY9/m;->c:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 64
    .line 65
    iget-object v7, v2, LY9/m;->b:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 66
    .line 67
    iget-object v2, v2, LY9/m;->a:LY9/f;

    .line 68
    .line 69
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_1d

    .line 73
    .line 74
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 75
    .line 76
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 77
    .line 78
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :cond_2
    iget-object v0, v2, LY9/m;->f:Ljava/util/Map;

    .line 83
    .line 84
    check-cast v0, Ljava/util/Map;

    .line 85
    .line 86
    iget-object v4, v2, LY9/m;->e:Ljava/util/Map;

    .line 87
    .line 88
    check-cast v4, Ljava/util/Map;

    .line 89
    .line 90
    iget-object v7, v2, LY9/m;->d:Ljava/util/List;

    .line 91
    .line 92
    check-cast v7, Ljava/util/List;

    .line 93
    .line 94
    iget-object v8, v2, LY9/m;->c:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 95
    .line 96
    iget-object v9, v2, LY9/m;->b:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 97
    .line 98
    iget-object v10, v2, LY9/m;->a:LY9/f;

    .line 99
    .line 100
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    goto/16 :goto_16

    .line 104
    .line 105
    :cond_3
    iget-object v0, v2, LY9/m;->e:Ljava/util/Map;

    .line 106
    .line 107
    check-cast v0, Ljava/util/Map;

    .line 108
    .line 109
    iget-object v4, v2, LY9/m;->d:Ljava/util/List;

    .line 110
    .line 111
    check-cast v4, Ljava/util/List;

    .line 112
    .line 113
    iget-object v8, v2, LY9/m;->c:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 114
    .line 115
    iget-object v9, v2, LY9/m;->b:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 116
    .line 117
    iget-object v10, v2, LY9/m;->a:LY9/f;

    .line 118
    .line 119
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    goto/16 :goto_11

    .line 123
    .line 124
    :cond_4
    iget-object v0, v2, LY9/m;->a:LY9/f;

    .line 125
    .line 126
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iget-object v1, v0, LY9/f;->f:Lpa/e;

    .line 134
    .line 135
    if-eqz v1, :cond_8

    .line 136
    .line 137
    iput-object v0, v2, LY9/m;->a:LY9/f;

    .line 138
    .line 139
    iput v9, v2, LY9/m;->j:I

    .line 140
    .line 141
    move/from16 v4, p1

    .line 142
    .line 143
    invoke-virtual {v1, v4, v2}, Lpa/e;->e(ILgi/c;)Ljava/io/Serializable;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    if-ne v1, v3, :cond_6

    .line 148
    .line 149
    goto/16 :goto_1c

    .line 150
    .line 151
    :cond_6
    :goto_1
    check-cast v1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 152
    .line 153
    if-nez v1, :cond_7

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_7
    :goto_2
    move-object v10, v0

    .line 157
    move-object v9, v1

    .line 158
    goto :goto_4

    .line 159
    :cond_8
    :goto_3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    goto :goto_2

    .line 168
    :goto_4
    iget-object v0, v10, LY9/f;->f:Lpa/e;

    .line 169
    .line 170
    if-eqz v0, :cond_9

    .line 171
    .line 172
    iget-object v0, v0, Lpa/e;->e:Lsa/f;

    .line 173
    .line 174
    iget-object v0, v0, Lsa/f;->l:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 175
    .line 176
    const-string v4, "queueAttributions"

    .line 177
    .line 178
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_9
    const/4 v0, 0x0

    .line 183
    :goto_5
    if-eqz v9, :cond_15

    .line 184
    .line 185
    invoke-virtual {v9}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    if-eqz v4, :cond_15

    .line 190
    .line 191
    check-cast v4, Ljava/lang/Iterable;

    .line 192
    .line 193
    new-instance v11, Ljava/util/ArrayList;

    .line 194
    .line 195
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 196
    .line 197
    .line 198
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    :cond_a
    :goto_6
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 203
    .line 204
    .line 205
    move-result v12

    .line 206
    if-eqz v12, :cond_b

    .line 207
    .line 208
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v12

    .line 212
    move-object v13, v12

    .line 213
    check-cast v13, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 214
    .line 215
    invoke-virtual {v13}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->hasAssociatedParticipantIdentifier()Z

    .line 216
    .line 217
    .line 218
    move-result v13

    .line 219
    if-eqz v13, :cond_a

    .line 220
    .line 221
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    goto :goto_6

    .line 225
    :cond_b
    new-instance v4, Ljava/util/HashSet;

    .line 226
    .line 227
    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 228
    .line 229
    .line 230
    new-instance v12, Ljava/util/ArrayList;

    .line 231
    .line 232
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 236
    .line 237
    .line 238
    move-result-object v11

    .line 239
    :cond_c
    :goto_7
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 240
    .line 241
    .line 242
    move-result v13

    .line 243
    if-eqz v13, :cond_d

    .line 244
    .line 245
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v13

    .line 249
    move-object v14, v13

    .line 250
    check-cast v14, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 251
    .line 252
    invoke-virtual {v14}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v14

    .line 256
    invoke-virtual {v4, v14}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v14

    .line 260
    if-eqz v14, :cond_c

    .line 261
    .line 262
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 263
    .line 264
    .line 265
    goto :goto_7

    .line 266
    :cond_d
    new-instance v4, Ljava/util/ArrayList;

    .line 267
    .line 268
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 272
    .line 273
    .line 274
    move-result-object v11

    .line 275
    :goto_8
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 276
    .line 277
    .line 278
    move-result v12

    .line 279
    if-eqz v12, :cond_16

    .line 280
    .line 281
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v12

    .line 285
    check-cast v12, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 286
    .line 287
    if-eqz v0, :cond_11

    .line 288
    .line 289
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->getParticipantsList()Ljava/util/List;

    .line 290
    .line 291
    .line 292
    move-result-object v13

    .line 293
    if-eqz v13, :cond_11

    .line 294
    .line 295
    check-cast v13, Ljava/lang/Iterable;

    .line 296
    .line 297
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 298
    .line 299
    .line 300
    move-result-object v13

    .line 301
    :goto_9
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 302
    .line 303
    .line 304
    move-result v14

    .line 305
    if-eqz v14, :cond_f

    .line 306
    .line 307
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v14

    .line 311
    move-object v15, v14

    .line 312
    check-cast v15, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;

    .line 313
    .line 314
    invoke-virtual {v15}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentity()Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;

    .line 315
    .line 316
    .line 317
    move-result-object v16

    .line 318
    invoke-virtual/range {v16 .. v16}, Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;->getIdentifier()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    invoke-virtual {v12}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v6

    .line 326
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v1

    .line 330
    if-nez v1, :cond_10

    .line 331
    .line 332
    invoke-virtual {v15}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {v12}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v6

    .line 340
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    if-eqz v1, :cond_e

    .line 345
    .line 346
    goto :goto_a

    .line 347
    :cond_e
    const/4 v6, 0x4

    .line 348
    goto :goto_9

    .line 349
    :cond_f
    const/4 v14, 0x0

    .line 350
    :cond_10
    :goto_a
    check-cast v14, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;

    .line 351
    .line 352
    goto :goto_b

    .line 353
    :cond_11
    const/4 v14, 0x0

    .line 354
    :goto_b
    if-eqz v14, :cond_12

    .line 355
    .line 356
    invoke-virtual {v14}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentity()Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    if-eqz v1, :cond_12

    .line 361
    .line 362
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;->getIdentifier()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    goto :goto_c

    .line 367
    :cond_12
    const/4 v1, 0x0

    .line 368
    :goto_c
    if-nez v1, :cond_13

    .line 369
    .line 370
    invoke-virtual {v12}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getAssociatedParticipantIdentifier()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v1

    .line 374
    :cond_13
    if-eqz v1, :cond_14

    .line 375
    .line 376
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    :cond_14
    const/4 v6, 0x4

    .line 380
    goto :goto_8

    .line 381
    :cond_15
    const/4 v4, 0x0

    .line 382
    :cond_16
    if-eqz v9, :cond_1d

    .line 383
    .line 384
    invoke-virtual {v9}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    if-eqz v1, :cond_1d

    .line 389
    .line 390
    check-cast v1, Ljava/lang/Iterable;

    .line 391
    .line 392
    new-instance v6, Ljava/util/ArrayList;

    .line 393
    .line 394
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 395
    .line 396
    .line 397
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    :cond_17
    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 402
    .line 403
    .line 404
    move-result v11

    .line 405
    if-eqz v11, :cond_19

    .line 406
    .line 407
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v11

    .line 411
    move-object v12, v11

    .line 412
    check-cast v12, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 413
    .line 414
    if-eqz v12, :cond_18

    .line 415
    .line 416
    invoke-virtual {v12}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getRemoteArtworksList()Ljava/util/List;

    .line 417
    .line 418
    .line 419
    move-result-object v12

    .line 420
    if-eqz v12, :cond_18

    .line 421
    .line 422
    invoke-static {v12}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object v12

    .line 426
    check-cast v12, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;

    .line 427
    .line 428
    if-eqz v12, :cond_18

    .line 429
    .line 430
    invoke-virtual {v12}, Lcom/apple/android/music/remoteclient/generated/RemoteArtworkProtobuf;->getArtworkURLTemplateData()Lcom/google/protobuf/h;

    .line 431
    .line 432
    .line 433
    move-result-object v12

    .line 434
    goto :goto_e

    .line 435
    :cond_18
    const/4 v12, 0x0

    .line 436
    :goto_e
    if-nez v12, :cond_17

    .line 437
    .line 438
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    goto :goto_d

    .line 442
    :cond_19
    new-instance v1, Ljava/util/HashSet;

    .line 443
    .line 444
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 445
    .line 446
    .line 447
    new-instance v11, Ljava/util/ArrayList;

    .line 448
    .line 449
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    :cond_1a
    :goto_f
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 457
    .line 458
    .line 459
    move-result v12

    .line 460
    if-eqz v12, :cond_1b

    .line 461
    .line 462
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v12

    .line 466
    move-object v13, v12

    .line 467
    check-cast v13, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 468
    .line 469
    invoke-virtual {v13}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 470
    .line 471
    .line 472
    move-result-object v13

    .line 473
    invoke-virtual {v13}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreIdentifier()J

    .line 474
    .line 475
    .line 476
    move-result-wide v13

    .line 477
    new-instance v15, Ljava/lang/Long;

    .line 478
    .line 479
    invoke-direct {v15, v13, v14}, Ljava/lang/Long;-><init>(J)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v1, v15}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 483
    .line 484
    .line 485
    move-result v13

    .line 486
    if-eqz v13, :cond_1a

    .line 487
    .line 488
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 489
    .line 490
    .line 491
    goto :goto_f

    .line 492
    :cond_1b
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 493
    .line 494
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v11}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 498
    .line 499
    .line 500
    move-result-object v6

    .line 501
    :goto_10
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 502
    .line 503
    .line 504
    move-result v11

    .line 505
    if-eqz v11, :cond_1e

    .line 506
    .line 507
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 508
    .line 509
    .line 510
    move-result-object v11

    .line 511
    check-cast v11, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 512
    .line 513
    invoke-virtual {v11}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 514
    .line 515
    .line 516
    move-result-object v12

    .line 517
    invoke-virtual {v12}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaType()I

    .line 518
    .line 519
    .line 520
    move-result v12

    .line 521
    new-instance v13, Ljava/lang/Integer;

    .line 522
    .line 523
    invoke-direct {v13, v12}, Ljava/lang/Integer;-><init>(I)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v1, v13}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v12

    .line 530
    if-nez v12, :cond_1c

    .line 531
    .line 532
    new-instance v12, Ljava/util/ArrayList;

    .line 533
    .line 534
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 535
    .line 536
    .line 537
    invoke-interface {v1, v13, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 538
    .line 539
    .line 540
    :cond_1c
    check-cast v12, Ljava/util/List;

    .line 541
    .line 542
    invoke-virtual {v11}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 543
    .line 544
    .line 545
    move-result-object v11

    .line 546
    invoke-virtual {v11}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getITunesStoreIdentifier()J

    .line 547
    .line 548
    .line 549
    move-result-wide v13

    .line 550
    invoke-static {v13, v14}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v11

    .line 554
    invoke-interface {v12, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 555
    .line 556
    .line 557
    goto :goto_10

    .line 558
    :cond_1d
    const/4 v1, 0x0

    .line 559
    :cond_1e
    if-eqz v4, :cond_21

    .line 560
    .line 561
    sget-object v6, LXa/h;->a:LXa/h$a;

    .line 562
    .line 563
    iput-object v10, v2, LY9/m;->a:LY9/f;

    .line 564
    .line 565
    iput-object v9, v2, LY9/m;->b:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 566
    .line 567
    iput-object v0, v2, LY9/m;->c:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 568
    .line 569
    iput-object v4, v2, LY9/m;->d:Ljava/util/List;

    .line 570
    .line 571
    iput-object v1, v2, LY9/m;->e:Ljava/util/Map;

    .line 572
    .line 573
    iput v8, v2, LY9/m;->j:I

    .line 574
    .line 575
    invoke-virtual {v6, v4, v2}, LXa/h$a;->b(Ljava/util/ArrayList;Lgi/c;)Ljava/io/Serializable;

    .line 576
    .line 577
    .line 578
    move-result-object v6

    .line 579
    if-ne v6, v3, :cond_1f

    .line 580
    .line 581
    goto/16 :goto_1c

    .line 582
    .line 583
    :cond_1f
    move-object v8, v0

    .line 584
    move-object v0, v1

    .line 585
    move-object v1, v6

    .line 586
    :goto_11
    check-cast v1, Ljava/util/Map;

    .line 587
    .line 588
    if-nez v1, :cond_20

    .line 589
    .line 590
    move-object v1, v0

    .line 591
    move-object v0, v8

    .line 592
    goto :goto_12

    .line 593
    :cond_20
    move-object/from16 v17, v4

    .line 594
    .line 595
    move-object v4, v0

    .line 596
    move-object v0, v1

    .line 597
    move-object/from16 v1, v17

    .line 598
    .line 599
    goto :goto_13

    .line 600
    :cond_21
    :goto_12
    move-object v8, v4

    .line 601
    move-object v4, v1

    .line 602
    move-object v1, v8

    .line 603
    move-object v8, v0

    .line 604
    move-object v0, v5

    .line 605
    :goto_13
    if-eqz v4, :cond_27

    .line 606
    .line 607
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 608
    .line 609
    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    .line 610
    .line 611
    .line 612
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 613
    .line 614
    .line 615
    move-result-object v11

    .line 616
    invoke-interface {v11}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 617
    .line 618
    .line 619
    move-result-object v11

    .line 620
    :cond_22
    :goto_14
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 621
    .line 622
    .line 623
    move-result v12

    .line 624
    if-eqz v12, :cond_23

    .line 625
    .line 626
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v12

    .line 630
    check-cast v12, Ljava/util/Map$Entry;

    .line 631
    .line 632
    invoke-interface {v12}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    move-result-object v13

    .line 636
    check-cast v13, Ljava/lang/Number;

    .line 637
    .line 638
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 639
    .line 640
    .line 641
    move-result v13

    .line 642
    sget-object v14, Lcom/apple/android/music/remoteclient/generated/Item$MediaType;->SONG:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 643
    .line 644
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 645
    .line 646
    .line 647
    move-result v14

    .line 648
    if-ne v13, v14, :cond_22

    .line 649
    .line 650
    invoke-interface {v12}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object v13

    .line 654
    invoke-interface {v12}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    move-result-object v12

    .line 658
    invoke-interface {v6, v13, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 659
    .line 660
    .line 661
    goto :goto_14

    .line 662
    :cond_23
    new-instance v11, Ljava/util/ArrayList;

    .line 663
    .line 664
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v6}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 668
    .line 669
    .line 670
    move-result-object v6

    .line 671
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 672
    .line 673
    .line 674
    move-result-object v6

    .line 675
    :goto_15
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 676
    .line 677
    .line 678
    move-result v12

    .line 679
    if-eqz v12, :cond_24

    .line 680
    .line 681
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 682
    .line 683
    .line 684
    move-result-object v12

    .line 685
    check-cast v12, Ljava/util/Map$Entry;

    .line 686
    .line 687
    invoke-interface {v12}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 688
    .line 689
    .line 690
    move-result-object v12

    .line 691
    check-cast v12, Ljava/lang/Iterable;

    .line 692
    .line 693
    invoke-static {v12, v11}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 694
    .line 695
    .line 696
    goto :goto_15

    .line 697
    :cond_24
    iput-object v10, v2, LY9/m;->a:LY9/f;

    .line 698
    .line 699
    iput-object v9, v2, LY9/m;->b:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 700
    .line 701
    iput-object v8, v2, LY9/m;->c:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 702
    .line 703
    move-object v6, v1

    .line 704
    check-cast v6, Ljava/util/List;

    .line 705
    .line 706
    iput-object v6, v2, LY9/m;->d:Ljava/util/List;

    .line 707
    .line 708
    move-object v6, v4

    .line 709
    check-cast v6, Ljava/util/Map;

    .line 710
    .line 711
    iput-object v6, v2, LY9/m;->e:Ljava/util/Map;

    .line 712
    .line 713
    move-object v6, v0

    .line 714
    check-cast v6, Ljava/util/Map;

    .line 715
    .line 716
    iput-object v6, v2, LY9/m;->f:Ljava/util/Map;

    .line 717
    .line 718
    iput v7, v2, LY9/m;->j:I

    .line 719
    .line 720
    const-string v6, "songs"

    .line 721
    .line 722
    invoke-virtual {v10, v6, v11, v2}, LY9/f;->c(Ljava/lang/String;Ljava/util/ArrayList;Lgi/c;)Ljava/io/Serializable;

    .line 723
    .line 724
    .line 725
    move-result-object v6

    .line 726
    if-ne v6, v3, :cond_25

    .line 727
    .line 728
    goto/16 :goto_1c

    .line 729
    .line 730
    :cond_25
    move-object v7, v1

    .line 731
    move-object v1, v6

    .line 732
    :goto_16
    check-cast v1, Ljava/util/Map;

    .line 733
    .line 734
    if-nez v1, :cond_26

    .line 735
    .line 736
    move-object v1, v7

    .line 737
    goto :goto_18

    .line 738
    :cond_26
    move-object v6, v1

    .line 739
    move-object v1, v0

    .line 740
    move-object v0, v6

    .line 741
    :goto_17
    move-object v6, v8

    .line 742
    goto :goto_19

    .line 743
    :cond_27
    :goto_18
    move-object v7, v1

    .line 744
    move-object v1, v0

    .line 745
    move-object v0, v5

    .line 746
    goto :goto_17

    .line 747
    :goto_19
    if-eqz v4, :cond_2d

    .line 748
    .line 749
    new-instance v8, Ljava/util/LinkedHashMap;

    .line 750
    .line 751
    invoke-direct {v8}, Ljava/util/LinkedHashMap;-><init>()V

    .line 752
    .line 753
    .line 754
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 755
    .line 756
    .line 757
    move-result-object v4

    .line 758
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 759
    .line 760
    .line 761
    move-result-object v4

    .line 762
    :cond_28
    :goto_1a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 763
    .line 764
    .line 765
    move-result v11

    .line 766
    if-eqz v11, :cond_29

    .line 767
    .line 768
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 769
    .line 770
    .line 771
    move-result-object v11

    .line 772
    check-cast v11, Ljava/util/Map$Entry;

    .line 773
    .line 774
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 775
    .line 776
    .line 777
    move-result-object v12

    .line 778
    check-cast v12, Ljava/lang/Number;

    .line 779
    .line 780
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 781
    .line 782
    .line 783
    move-result v12

    .line 784
    sget-object v13, Lcom/apple/android/music/remoteclient/generated/Item$MediaType;->SONG:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 785
    .line 786
    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    .line 787
    .line 788
    .line 789
    move-result v13

    .line 790
    if-eq v12, v13, :cond_28

    .line 791
    .line 792
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-result-object v12

    .line 796
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 797
    .line 798
    .line 799
    move-result-object v11

    .line 800
    invoke-interface {v8, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 801
    .line 802
    .line 803
    goto :goto_1a

    .line 804
    :cond_29
    new-instance v4, Ljava/util/ArrayList;

    .line 805
    .line 806
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 807
    .line 808
    .line 809
    invoke-virtual {v8}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 810
    .line 811
    .line 812
    move-result-object v8

    .line 813
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 814
    .line 815
    .line 816
    move-result-object v8

    .line 817
    :goto_1b
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 818
    .line 819
    .line 820
    move-result v11

    .line 821
    if-eqz v11, :cond_2a

    .line 822
    .line 823
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 824
    .line 825
    .line 826
    move-result-object v11

    .line 827
    check-cast v11, Ljava/util/Map$Entry;

    .line 828
    .line 829
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 830
    .line 831
    .line 832
    move-result-object v11

    .line 833
    check-cast v11, Ljava/lang/Iterable;

    .line 834
    .line 835
    invoke-static {v11, v4}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 836
    .line 837
    .line 838
    goto :goto_1b

    .line 839
    :cond_2a
    iput-object v10, v2, LY9/m;->a:LY9/f;

    .line 840
    .line 841
    iput-object v9, v2, LY9/m;->b:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 842
    .line 843
    iput-object v6, v2, LY9/m;->c:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

    .line 844
    .line 845
    move-object v8, v7

    .line 846
    check-cast v8, Ljava/util/List;

    .line 847
    .line 848
    iput-object v8, v2, LY9/m;->d:Ljava/util/List;

    .line 849
    .line 850
    move-object v8, v1

    .line 851
    check-cast v8, Ljava/util/Map;

    .line 852
    .line 853
    iput-object v8, v2, LY9/m;->e:Ljava/util/Map;

    .line 854
    .line 855
    move-object v8, v0

    .line 856
    check-cast v8, Ljava/util/Map;

    .line 857
    .line 858
    iput-object v8, v2, LY9/m;->f:Ljava/util/Map;

    .line 859
    .line 860
    const/4 v8, 0x4

    .line 861
    iput v8, v2, LY9/m;->j:I

    .line 862
    .line 863
    const-string v8, "music-videos"

    .line 864
    .line 865
    invoke-virtual {v10, v8, v4, v2}, LY9/f;->c(Ljava/lang/String;Ljava/util/ArrayList;Lgi/c;)Ljava/io/Serializable;

    .line 866
    .line 867
    .line 868
    move-result-object v2

    .line 869
    if-ne v2, v3, :cond_2b

    .line 870
    .line 871
    :goto_1c
    return-object v3

    .line 872
    :cond_2b
    move-object v3, v1

    .line 873
    move-object v1, v2

    .line 874
    move-object v4, v7

    .line 875
    move-object v7, v9

    .line 876
    move-object v2, v10

    .line 877
    :goto_1d
    check-cast v1, Ljava/util/Map;

    .line 878
    .line 879
    if-nez v1, :cond_2c

    .line 880
    .line 881
    move-object v10, v2

    .line 882
    move-object v1, v3

    .line 883
    move-object v9, v7

    .line 884
    move-object v7, v4

    .line 885
    goto :goto_1e

    .line 886
    :cond_2c
    move-object v8, v3

    .line 887
    goto :goto_1f

    .line 888
    :cond_2d
    :goto_1e
    move-object v8, v1

    .line 889
    move-object v1, v5

    .line 890
    move-object v4, v7

    .line 891
    move-object v7, v9

    .line 892
    move-object v2, v10

    .line 893
    :goto_1f
    invoke-static {v0, v1}, Lbi/H;->v(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 894
    .line 895
    .line 896
    move-result-object v9

    .line 897
    if-eqz v6, :cond_31

    .line 898
    .line 899
    invoke-virtual {v6}, Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;->getParticipantsList()Ljava/util/List;

    .line 900
    .line 901
    .line 902
    move-result-object v0

    .line 903
    if-eqz v0, :cond_31

    .line 904
    .line 905
    check-cast v0, Ljava/lang/Iterable;

    .line 906
    .line 907
    new-instance v1, Ljava/util/ArrayList;

    .line 908
    .line 909
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 910
    .line 911
    .line 912
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 913
    .line 914
    .line 915
    move-result-object v0

    .line 916
    :cond_2e
    :goto_20
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 917
    .line 918
    .line 919
    move-result v3

    .line 920
    if-eqz v3, :cond_2f

    .line 921
    .line 922
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 923
    .line 924
    .line 925
    move-result-object v3

    .line 926
    move-object v5, v3

    .line 927
    check-cast v5, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;

    .line 928
    .line 929
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 930
    .line 931
    .line 932
    move-result-object v6

    .line 933
    if-eqz v6, :cond_2e

    .line 934
    .line 935
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentity()Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;

    .line 936
    .line 937
    .line 938
    move-result-object v5

    .line 939
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;->getIdentifier()Ljava/lang/String;

    .line 940
    .line 941
    .line 942
    move-result-object v5

    .line 943
    if-eqz v5, :cond_2e

    .line 944
    .line 945
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 946
    .line 947
    .line 948
    goto :goto_20

    .line 949
    :cond_2f
    const/16 v0, 0xa

    .line 950
    .line 951
    invoke-static {v1, v0}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 952
    .line 953
    .line 954
    move-result v0

    .line 955
    invoke-static {v0}, Lbi/G;->n(I)I

    .line 956
    .line 957
    .line 958
    move-result v0

    .line 959
    const/16 v3, 0x10

    .line 960
    .line 961
    if-ge v0, v3, :cond_30

    .line 962
    .line 963
    move v0, v3

    .line 964
    :cond_30
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 965
    .line 966
    invoke-direct {v5, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 967
    .line 968
    .line 969
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 970
    .line 971
    .line 972
    move-result-object v0

    .line 973
    :goto_21
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 974
    .line 975
    .line 976
    move-result v1

    .line 977
    if-eqz v1, :cond_31

    .line 978
    .line 979
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 980
    .line 981
    .line 982
    move-result-object v1

    .line 983
    check-cast v1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;

    .line 984
    .line 985
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 986
    .line 987
    .line 988
    move-result-object v3

    .line 989
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueParticipantProtobuf;->getIdentity()Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;

    .line 990
    .line 991
    .line 992
    move-result-object v1

    .line 993
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/UserIdentityProtobuf;->getIdentifier()Ljava/lang/String;

    .line 994
    .line 995
    .line 996
    move-result-object v1

    .line 997
    new-instance v6, Lkotlin/Pair;

    .line 998
    .line 999
    invoke-direct {v6, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1000
    .line 1001
    .line 1002
    invoke-virtual {v6}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v1

    .line 1006
    invoke-virtual {v6}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v3

    .line 1010
    invoke-interface {v5, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1011
    .line 1012
    .line 1013
    goto :goto_21

    .line 1014
    :cond_31
    move-object v10, v5

    .line 1015
    invoke-virtual {v7}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v0

    .line 1019
    const-string v1, "getContentItemList(...)"

    .line 1020
    .line 1021
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1022
    .line 1023
    .line 1024
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v0

    .line 1028
    check-cast v0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 1029
    .line 1030
    if-eqz v0, :cond_32

    .line 1031
    .line 1032
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v0

    .line 1036
    if-eqz v0, :cond_32

    .line 1037
    .line 1038
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAlwaysLive()Z

    .line 1039
    .line 1040
    .line 1041
    move-result v0

    .line 1042
    :goto_22
    move v11, v0

    .line 1043
    goto :goto_23

    .line 1044
    :cond_32
    const/4 v0, 0x0

    .line 1045
    goto :goto_22

    .line 1046
    :goto_23
    invoke-virtual {v7}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v0

    .line 1050
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1051
    .line 1052
    .line 1053
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v0

    .line 1057
    check-cast v0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 1058
    .line 1059
    if-eqz v0, :cond_33

    .line 1060
    .line 1061
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v0

    .line 1065
    if-eqz v0, :cond_33

    .line 1066
    .line 1067
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getTitle()Ljava/lang/String;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v0

    .line 1071
    :cond_33
    iget-object v0, v2, LY9/f;->a:Ljava/lang/String;

    .line 1072
    .line 1073
    invoke-interface {v8}, Ljava/util/Map;->size()I

    .line 1074
    .line 1075
    .line 1076
    if-eqz v4, :cond_34

    .line 1077
    .line 1078
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 1079
    .line 1080
    .line 1081
    move-result v0

    .line 1082
    new-instance v1, Ljava/lang/Integer;

    .line 1083
    .line 1084
    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 1085
    .line 1086
    .line 1087
    :cond_34
    invoke-virtual {v7}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemCount()I

    .line 1088
    .line 1089
    .line 1090
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1091
    .line 1092
    .line 1093
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1094
    .line 1095
    .line 1096
    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1097
    .line 1098
    .line 1099
    new-instance v6, LY9/f$a;

    .line 1100
    .line 1101
    invoke-direct/range {v6 .. v11}, LY9/f$a;-><init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;Ljava/util/Map;Ljava/util/LinkedHashMap;Ljava/util/Map;Z)V

    .line 1102
    .line 1103
    .line 1104
    return-object v6
.end method

.method public final e(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getQueueIdentifier()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 5
    .line 6
    sget-object p1, LXj/b;->b:LXj/b;

    .line 7
    .line 8
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance v0, LY9/f$h;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p0, v1}, LY9/f$h;-><init>(LY9/f;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x3

    .line 19
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final getAllQueueItems()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getAllItems()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getAllItems(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getAudioVariant()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public final getAvailableTracks()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 2
    .line 3
    invoke-static {p0}, Lbi/v;->Q0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getBufferedPosition()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getContainerArtworkToken()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerArtworkToken()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getContinuousPlaybackState()I
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContinuousPlaybackMode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getCrossFadeDuration()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public final getCrossFadeMode()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public final getCrossFadeState()I
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    return p0
.end method

.method public final getCurrentContainerHashId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerHashIdAtIndex(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public final getCurrentContainerIndex()I
    .locals 1

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerIndexAtIndex(I)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public final getCurrentContainerPersistentId()J
    .locals 2

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerPersistentIdAtIndex(I)J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    return-wide v0
.end method

.method public final getCurrentContainerStoreId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerStoreIdAtIndex(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public final getCurrentContainerType()I
    .locals 1

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerTypeAtIndex(I)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public final getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 3
    .line 4
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public final getCurrentPlaybackFormat()Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->build()Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final getCurrentPosition()J
    .locals 11

    .line 1
    iget-object p0, p0, LY9/f;->f:Lpa/e;

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    if-eqz p0, :cond_7

    .line 6
    .line 7
    iget-object p0, p0, Lpa/e;->f:Lpa/d;

    .line 8
    .line 9
    iget-object v2, p0, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-string v3, "getContentItemList(...)"

    .line 16
    .line 17
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v2, Ljava/lang/Iterable;

    .line 21
    .line 22
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_1

    .line 31
    .line 32
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    move-object v5, v4

    .line 37
    check-cast v5, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 38
    .line 39
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaybackRate()F

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    float-to-double v5, v5

    .line 48
    const-wide v7, 0x3fb999999999999aL    # 0.1

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    cmpl-double v5, v5, v7

    .line 54
    .line 55
    if-lez v5, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/4 v4, 0x0

    .line 59
    :goto_0
    check-cast v4, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 60
    .line 61
    if-nez v4, :cond_2

    .line 62
    .line 63
    iget-object p0, p0, Lpa/d;->c:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContentItemList()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    move-object v4, p0

    .line 77
    check-cast v4, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 78
    .line 79
    :cond_2
    if-eqz v4, :cond_3

    .line 80
    .line 81
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-eqz p0, :cond_3

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getElapsedTimeTimestamp()D

    .line 88
    .line 89
    .line 90
    move-result-wide v2

    .line 91
    goto :goto_1

    .line 92
    :cond_3
    const-wide/16 v2, 0x0

    .line 93
    .line 94
    :goto_1
    if-eqz v4, :cond_4

    .line 95
    .line 96
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-eqz p0, :cond_4

    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getPlaybackRate()F

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    goto :goto_2

    .line 107
    :cond_4
    const/4 p0, 0x0

    .line 108
    :goto_2
    if-eqz v4, :cond_5

    .line 109
    .line 110
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    if-eqz v5, :cond_5

    .line 115
    .line 116
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getElapsedTime()D

    .line 117
    .line 118
    .line 119
    move-result-wide v5

    .line 120
    double-to-long v5, v5

    .line 121
    goto :goto_3

    .line 122
    :cond_5
    move-wide v5, v0

    .line 123
    :goto_3
    const/16 v7, 0x3e8

    .line 124
    .line 125
    int-to-long v7, v7

    .line 126
    mul-long/2addr v5, v7

    .line 127
    if-eqz v4, :cond_6

    .line 128
    .line 129
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getMetadata()Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    if-eqz v4, :cond_6

    .line 134
    .line 135
    invoke-virtual {v4}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getDuration()D

    .line 136
    .line 137
    .line 138
    move-result-wide v7

    .line 139
    double-to-long v7, v7

    .line 140
    goto :goto_4

    .line 141
    :cond_6
    move-wide v7, v0

    .line 142
    :goto_4
    const/16 v4, 0x2710

    .line 143
    .line 144
    int-to-long v9, v4

    .line 145
    mul-long/2addr v7, v9

    .line 146
    invoke-static {v2, v3}, LF2/a;->n(D)J

    .line 147
    .line 148
    .line 149
    move-result-wide v9

    .line 150
    long-to-float v4, v9

    .line 151
    mul-float/2addr v4, p0

    .line 152
    long-to-float p0, v5

    .line 153
    add-float/2addr v4, p0

    .line 154
    float-to-long v4, v4

    .line 155
    invoke-static {v2, v3}, LF2/a;->n(D)J

    .line 156
    .line 157
    .line 158
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Long;->max(JJ)J

    .line 159
    .line 160
    .line 161
    move-result-wide v0

    .line 162
    invoke-static {v7, v8, v0, v1}, Ljava/lang/Long;->min(JJ)J

    .line 163
    .line 164
    .line 165
    move-result-wide v0

    .line 166
    :cond_7
    return-wide v0
.end method

.method public final getDuration()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LY9/f;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LY9/f;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    return-wide v0

    .line 23
    :cond_0
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    return-wide v0
.end method

.method public final getPlaybackQueueIndex()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getPlaybackQueueItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getPlaybackQueueRepeatableItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getRepeatableItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getPlaybackRate()F
    .locals 2

    .line 1
    iget-object p0, p0, LY9/f;->f:Lpa/e;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 6
    .line 7
    iget-object p0, p0, Lsa/f;->e:Lra/a;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-wide v0, p0, Lra/a;->b:D

    .line 12
    .line 13
    double-to-float p0, v0

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public final getPlaybackState()I
    .locals 1

    .line 1
    iget-object v0, p0, LY9/f;->f:Lpa/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lpa/e;->e:Lsa/f;

    .line 6
    .line 7
    iget-object v0, v0, Lsa/f;->e:Lra/a;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LY9/f;->f:Lpa/e;

    .line 19
    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 23
    .line 24
    iget-object p0, p0, Lsa/f;->e:Lra/a;

    .line 25
    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    iget-object p0, p0, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-static {p0}, Lba/a;->f(Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    return p0

    .line 37
    :cond_1
    const/4 p0, 0x3

    .line 38
    return p0
.end method

.method public final getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;

    .line 2
    .line 3
    iget-object p0, p0, LY9/f;->d:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy$Companion;->with(Lcom/apple/android/music/playback/player/MediaPlayerContext;)Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getQueueHasMultipleContainers()Z
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getQueueHasMultipleContainers()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getQueueItems()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getUpcomingItems(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getRepeatMode()I
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->f:Lpa/e;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 6
    .line 7
    iget-object p0, p0, Lsa/f;->e:Lra/a;

    .line 8
    .line 9
    iget-object p0, p0, Lra/a;->c:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lba/a;->d(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final getSavedPlaybackPosition()J
    .locals 2

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getShuffleMode()I
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->f:Lpa/e;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 6
    .line 7
    iget-object p0, p0, Lsa/f;->e:Lra/a;

    .line 8
    .line 9
    iget-object p0, p0, Lra/a;->d:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lba/a;->e(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, -0x1

    .line 19
    return p0
.end method

.method public final getSourceContainerTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getSourceContainerTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getTargetedPlaybackFormat(J)Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->build()Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final getVideoHeight()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getVideoPixelAspectRatio()F
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getVideoWidth()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getVocalAttenuationLevel()F
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getVocalAttenuationMode()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getVocalAttenuationState()I
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    return p0
.end method

.method public final isBuffering()Z
    .locals 3

    .line 1
    iget-object p0, p0, LY9/f;->f:Lpa/e;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lpa/e;->e:Lsa/f;

    .line 7
    .line 8
    iget-object p0, p0, Lsa/f;->e:Lra/a;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p0, v0

    .line 12
    :goto_0
    if-eqz p0, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move-object v1, v0

    .line 18
    :goto_1
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Playing:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 19
    .line 20
    if-eq v1, v2, :cond_2

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    goto :goto_2

    .line 24
    :cond_2
    const/4 v1, 0x0

    .line 25
    :goto_2
    if-eqz p0, :cond_3

    .line 26
    .line 27
    iget-object v0, p0, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 28
    .line 29
    :cond_3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    return v1
.end method

.method public final isLiveStream()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LY9/f;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v1, "getItem(...)"

    .line 19
    .line 20
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    instance-of v1, p0, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    check-cast p0, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/RadioMediaItem;->isLiveRadio()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/RadioMediaItem;->getStreamType()Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    sget-object v1, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->HLS:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 40
    .line 41
    if-ne p0, v1, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    return v0

    .line 45
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 46
    return p0
.end method

.method public final moveQueueItemWithId(JJI)V
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface/range {p0 .. p5}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->moveItemWithId(JJI)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final pause()V
    .locals 3

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LY9/f$f;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, LY9/f$f;-><init>(LY9/f;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final play()V
    .locals 3

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LY9/f$g;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, LY9/f$g;-><init>(LY9/f;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 1

    const-string v0, "queueProvider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, LY9/f;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    return-void
.end method

.method public final prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V
    .locals 1

    const-string p2, "queueProvider"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p2, 0x1

    const/4 v0, -0x1

    .line 3
    invoke-virtual {p0, p1, p2, p3, v0}, LY9/f;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V

    return-void
.end method

.method public final prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V
    .locals 2

    const-string p4, "queueProvider"

    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getShuffleMode()I

    move-result p4

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ne p4, v1, :cond_0

    .line 5
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->setShuffleMode(I)V

    .line 6
    iget-object p4, p0, LY9/f;->f:Lpa/e;

    if-eqz p4, :cond_1

    .line 7
    iput-boolean v1, p4, Lpa/e;->i:Z

    goto :goto_0

    .line 8
    :cond_0
    iget-object p4, p0, LY9/f;->f:Lpa/e;

    if-eqz p4, :cond_1

    .line 9
    iput-boolean v0, p4, Lpa/e;->i:Z

    .line 10
    :cond_1
    :goto_0
    iget-object p4, p0, LY9/f;->f:Lpa/e;

    if-eqz p4, :cond_2

    .line 11
    iput-boolean p3, p4, Lpa/e;->h:Z

    .line 12
    :cond_2
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->addItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    return-void
.end method

.method public final prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V
    .locals 1

    const-string v0, "queueProvider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0, p2}, LY9/f;->prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V

    return-void
.end method

.method public final release()V
    .locals 2

    .line 1
    iget-object v0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    iget-object v1, p0, LY9/f;->g:LY9/f$b;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->removeListener(Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->release()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, LY9/f;->f:Lpa/e;

    .line 13
    .line 14
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LY9/f;->c:Ljava/util/AbstractSet;

    .line 20
    .line 21
    return-void
.end method

.method public final removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LY9/f;->c:Ljava/util/AbstractSet;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lbi/L;->r(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LY9/f;->c:Ljava/util/AbstractSet;

    .line 13
    .line 14
    return-void
.end method

.method public final removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 8
    .line 9
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final removeQueueItemWithId(J)V
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->removeItemWithId(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final restoreState(ZZ)V
    .locals 3

    .line 1
    new-instance p1, LBa/P;

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    invoke-direct {p1, p0, p2}, LBa/P;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, LY9/f;->b:Landroid/os/Handler;

    .line 8
    .line 9
    sget v0, LOj/f;->a:I

    .line 10
    .line 11
    new-instance v0, LOj/d;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const-string v2, "WranglerPlayerController"

    .line 15
    .line 16
    invoke-direct {v0, p0, v2, v1}, LOj/d;-><init>(Landroid/os/Handler;Ljava/lang/String;Z)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    new-instance v1, LU3/f;

    .line 24
    .line 25
    invoke-direct {v1, p1, p2}, LU3/f;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, LUj/d;->a:Lei/e;

    .line 29
    .line 30
    invoke-virtual {v0, p0, v1}, LOj/d;->c0(Lei/e;Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final seekToPosition(J)V
    .locals 3

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LY9/f$i;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, p1, p2, v2}, LY9/f$i;-><init>(LY9/f;JLkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final setContinuousPlaybackState(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setContinuousPlaybackState(Z)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 7
    .line 8
    sget-object v0, LXj/b;->b:LXj/b;

    .line 9
    .line 10
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, LY9/f$j;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p0, p1, v2}, LY9/f$j;-><init>(LY9/f;ZLkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x3

    .line 21
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final setCrossFadeDuration(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setCrossFadeState(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setItemPositionProvider(Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setMediaAssetCacheUpdateWhenReady()V
    .locals 0

    .line 1
    return-void
.end method

.method public final setPauseReason(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setQueueUpcomingItemsMaxCount(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->setUpcomingItemsMaxCount(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setRadioLikeState(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setRepeatMode(I)V
    .locals 3

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LY9/f$k;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, p1, v2}, LY9/f$k;-><init>(LY9/f;ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final setShuffleMode(I)V
    .locals 3

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LY9/f$l;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, p1, v2}, LY9/f$l;-><init>(LY9/f;ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final setTimedTextOutputHandler(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setTimedTextTrackSelection(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setVideoOutputSurface(Landroid/view/Surface;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setVocalAttenuationLevel(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setVocalAttenuationMode(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setVolume(Ljava/lang/Float;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    sget-object v0, LXj/b;->b:LXj/b;

    .line 8
    .line 9
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, LY9/q;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v1, p0, p1, v2}, LY9/q;-><init>(LY9/f;FLkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x3

    .line 20
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final skipToNextItem()V
    .locals 3

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LY9/f$m;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, LY9/f$m;-><init>(LY9/f;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final skipToPreviousItem()V
    .locals 3

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LY9/f$n;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, LY9/f$n;-><init>(LY9/f;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final skipToQueueItemWithId(J)V
    .locals 8

    .line 1
    iget-object v0, p0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->indexOfId(J)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 12
    .line 13
    sget-object v0, LXj/b;->b:LXj/b;

    .line 14
    .line 15
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v2, LY9/f$o;

    .line 20
    .line 21
    const/4 v7, 0x0

    .line 22
    move-object v4, p0

    .line 23
    move-wide v5, p1

    .line 24
    invoke-direct/range {v2 .. v7}, LY9/f$o;-><init>(Lcom/apple/android/music/playback/model/PlayerQueueItem;LY9/f;JLkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x3

    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-static {v0, p1, p1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final stop()V
    .locals 3

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LY9/f$p;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, LY9/f$p;-><init>(LY9/f;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x3

    .line 16
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method
