.class public Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/queue/IQueueTask;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;,
        Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$InstanceHolder;,
        Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;,
        Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;,
        Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;,
        Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfosFromAll;
    }
.end annotation


# instance fields
.field private files2AudioInfosThenAddToPlayListTaskQueue:Ljava/util/concurrent/ArrayBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ArrayBlockingQueue<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;",
            ">;"
        }
    .end annotation
.end field

.field private lastTaskAddAt:J

.field private loadingTaskMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;",
            ">;"
        }
    .end annotation
.end field

.field private mediaPathAndAudioInfosMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;>;"
        }
    .end annotation
.end field

.field private onPlaylistEvent:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;

.field private thread:Ljava/lang/Thread;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->mediaPathAndAudioInfosMap:Ljava/util/Map;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadingTaskMap:Ljava/util/Map;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->lambda$_loopTaskQueue$0()V

    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->hasNewTask(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static checkSameWithPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-ne v0, v1, :cond_4

    .line 11
    .line 12
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_4

    .line 17
    .line 18
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_4

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v1, 0x1

    .line 33
    sub-int/2addr v0, v1

    .line 34
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_4

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    sub-int/2addr v3, v1

    .line 45
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const/4 v3, 0x3

    .line 60
    if-lt v0, v3, :cond_0

    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const/4 v0, 0x0

    .line 65
    :goto_0
    add-int/lit8 v3, v0, -0x1

    .line 66
    .line 67
    if-lez v0, :cond_3

    .line 68
    .line 69
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    add-int/lit8 v0, v0, -0x2

    .line 74
    .line 75
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getRandomInt(II)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    new-instance v4, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v5, "rndIndex:"

    .line 85
    .line 86
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    if-eqz v4, :cond_2

    .line 104
    .line 105
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v4, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-nez v0, :cond_1

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_1
    move v0, v3

    .line 117
    goto :goto_0

    .line 118
    :cond_2
    :goto_1
    return v2

    .line 119
    :cond_3
    return v1

    .line 120
    :cond_4
    return v2
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$InstanceHolder;->access$000()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static getRandomInt(II)I
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sub-int/2addr p1, p0

    .line 6
    add-int/lit8 p1, p1, 0x1

    .line 7
    .line 8
    int-to-double v2, p1

    .line 9
    mul-double v0, v0, v2

    .line 10
    .line 11
    double-to-int p1, v0

    .line 12
    add-int/2addr p0, p1

    .line 13
    return p0
.end method

.method private hasNewTask(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Z
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->lastTaskAddAt:J

    .line 2
    .line 3
    iget-wide v2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->addedAt:J

    .line 4
    .line 5
    cmp-long p1, v0, v2

    .line 6
    .line 7
    if-lez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method

.method private synthetic lambda$_loopTaskQueue$0()V
    .locals 3

    .line 1
    :goto_0
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->files2AudioInfosThenAddToPlayListTaskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->take()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 14
    .line 15
    const-wide/16 v1, 0x64

    .line 16
    .line 17
    invoke-static {v1, v2}, Landroid/os/SystemClock;->sleep(J)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->hasNewTask(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadAudioInfosThenAddToPlaylist(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception v0

    .line 32
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void
.end method

.method private loadAudioInfosThenAddToPlaylist(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadingTaskMap:Ljava/util/Map;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->taskCallback:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    new-instance v0, Ljava/lang/Exception;

    .line 16
    .line 17
    const-string v1, "task path running..."

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;->onError(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    :cond_1
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->taskCallback:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;->onStart()V

    .line 31
    .line 32
    .line 33
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadingTaskMap:Ljava/util/Map;

    .line 34
    .line 35
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 36
    .line 37
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->mediaPathAndAudioInfosMap:Ljava/util/Map;

    .line 41
    .line 42
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 43
    .line 44
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const-string v1, "\u5f53\u524d\u6b4c\u66f2\u64ad\u653e\u5217\u8868\u4e00\u81f4,\u4e0d\u518d\u521b\u5efa"

    .line 49
    .line 50
    if-eqz v0, :cond_9

    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->mediaPathAndAudioInfosMap:Ljava/util/Map;

    .line 53
    .line 54
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 55
    .line 56
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Ljava/util/List;

    .line 61
    .line 62
    if-eqz v0, :cond_8

    .line 63
    .line 64
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_8

    .line 69
    .line 70
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-static {v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->checkSameWithPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_5

    .line 79
    .line 80
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadingTaskMap:Ljava/util/Map;

    .line 84
    .line 85
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 86
    .line 87
    invoke-interface {v1, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->taskCallback:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;

    .line 91
    .line 92
    if-eqz v1, :cond_3

    .line 93
    .line 94
    invoke-interface {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;->onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->onPlaylistEvent:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;

    .line 98
    .line 99
    if-eqz p1, :cond_4

    .line 100
    .line 101
    invoke-interface {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;->onCompleted(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 102
    .line 103
    .line 104
    :cond_4
    return-void

    .line 105
    :cond_5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->acquire(Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->invalidCurrentList()V

    .line 110
    .line 111
    .line 112
    if-eqz v2, :cond_8

    .line 113
    .line 114
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-eqz v3, :cond_8

    .line 119
    .line 120
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadingTaskMap:Ljava/util/Map;

    .line 121
    .line 122
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 123
    .line 124
    invoke-interface {v1, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->taskCallback:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;

    .line 128
    .line 129
    if-eqz v1, :cond_6

    .line 130
    .line 131
    invoke-interface {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;->onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 132
    .line 133
    .line 134
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->onPlaylistEvent:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;

    .line 135
    .line 136
    if-eqz p1, :cond_7

    .line 137
    .line 138
    invoke-interface {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;->onCompleted(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 139
    .line 140
    .line 141
    :cond_7
    return-void

    .line 142
    :cond_8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->mediaPathAndAudioInfosMap:Ljava/util/Map;

    .line 143
    .line 144
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 145
    .line 146
    invoke-interface {v0, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    :cond_9
    :try_start_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 150
    .line 151
    .line 152
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    const/4 v2, 0x0

    .line 157
    if-eqz v0, :cond_11

    .line 158
    .line 159
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$1;

    .line 164
    .line 165
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 166
    .line 167
    .line 168
    invoke-interface {v0, p1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfos;->loadAudioInfos(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->hasNewTask(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Z

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    if-eqz v3, :cond_a

    .line 177
    .line 178
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadingTaskMap:Ljava/util/Map;

    .line 179
    .line 180
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 181
    .line 182
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :catch_0
    move-exception v0

    .line 187
    goto/16 :goto_2

    .line 188
    .line 189
    :cond_a
    new-instance v3, Ljava/util/ArrayList;

    .line 190
    .line 191
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 192
    .line 193
    .line 194
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 195
    .line 196
    invoke-virtual {v4}, Landroid/util/SparseArray;->size()I

    .line 197
    .line 198
    .line 199
    move-result v4

    .line 200
    const/4 v5, 0x0

    .line 201
    :goto_0
    if-ge v5, v4, :cond_c

    .line 202
    .line 203
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->hasNewTask(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Z

    .line 204
    .line 205
    .line 206
    move-result v6

    .line 207
    if-eqz v6, :cond_b

    .line 208
    .line 209
    return-void

    .line 210
    :cond_b
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    .line 211
    .line 212
    invoke-virtual {v6, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v6

    .line 216
    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 217
    .line 218
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    add-int/lit8 v5, v5, 0x1

    .line 222
    .line 223
    goto :goto_0

    .line 224
    :cond_c
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-nez v0, :cond_e

    .line 229
    .line 230
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->hasNewTask(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    if-eqz v0, :cond_d

    .line 235
    .line 236
    return-void

    .line 237
    :cond_d
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->acquire(Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->invalidCurrentList()V

    .line 242
    .line 243
    .line 244
    iget-boolean v4, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->cacheResult:Z

    .line 245
    .line 246
    if-eqz v4, :cond_f

    .line 247
    .line 248
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->mediaPathAndAudioInfosMap:Ljava/util/Map;

    .line 249
    .line 250
    iget-object v5, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 251
    .line 252
    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    goto :goto_1

    .line 256
    :cond_e
    move-object v0, v2

    .line 257
    :cond_f
    :goto_1
    iget-object v4, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->taskCallback:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;

    .line 258
    .line 259
    if-eqz v4, :cond_10

    .line 260
    .line 261
    invoke-interface {v4, p1, v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;->onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 262
    .line 263
    .line 264
    :cond_10
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->onPlaylistEvent:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;

    .line 265
    .line 266
    if-eqz v3, :cond_11

    .line 267
    .line 268
    invoke-interface {v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;->onCompleted(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 269
    .line 270
    .line 271
    :cond_11
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->loadAudioInfosFromAll:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfosFromAll;

    .line 272
    .line 273
    if-eqz v0, :cond_1a

    .line 274
    .line 275
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 276
    .line 277
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->playableMedia:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 278
    .line 279
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    invoke-virtual {v0, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_12

    .line 288
    .line 289
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->listQueryResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 290
    .line 291
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    const-string v3, "Songlist"

    .line 296
    .line 297
    invoke-virtual {v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 302
    .line 303
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    check-cast v0, Ljava/lang/String;

    .line 308
    .line 309
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 310
    .line 311
    .line 312
    move-result v3

    .line 313
    if-nez v3, :cond_12

    .line 314
    .line 315
    const-string v3, "|.JiShiHouBo.|"

    .line 316
    .line 317
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v0

    .line 321
    if-eqz v0, :cond_12

    .line 322
    .line 323
    return-void

    .line 324
    :cond_12
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->loadAudioInfosFromAll:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfosFromAll;

    .line 325
    .line 326
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$2;

    .line 327
    .line 328
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V

    .line 329
    .line 330
    .line 331
    invoke-interface {v0, p1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfosFromAll;->loadAudioInfos(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Ljava/util/List;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->hasNewTask(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Z

    .line 336
    .line 337
    .line 338
    move-result v3

    .line 339
    if-eqz v3, :cond_13

    .line 340
    .line 341
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadingTaskMap:Ljava/util/Map;

    .line 342
    .line 343
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 344
    .line 345
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    return-void

    .line 349
    :cond_13
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 350
    .line 351
    .line 352
    move-result v3

    .line 353
    if-nez v3, :cond_18

    .line 354
    .line 355
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->hasNewTask(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Z

    .line 356
    .line 357
    .line 358
    move-result v3

    .line 359
    if-eqz v3, :cond_14

    .line 360
    .line 361
    return-void

    .line 362
    :cond_14
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    invoke-static {v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->checkSameWithPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;)Z

    .line 367
    .line 368
    .line 369
    move-result v4

    .line 370
    if-eqz v4, :cond_17

    .line 371
    .line 372
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadingTaskMap:Ljava/util/Map;

    .line 376
    .line 377
    iget-object v4, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 378
    .line 379
    invoke-interface {v1, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->taskCallback:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;

    .line 383
    .line 384
    if-eqz v1, :cond_15

    .line 385
    .line 386
    invoke-interface {v1, p1, v0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;->onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 387
    .line 388
    .line 389
    :cond_15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->onPlaylistEvent:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;

    .line 390
    .line 391
    if-eqz v0, :cond_16

    .line 392
    .line 393
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;->onCompleted(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 394
    .line 395
    .line 396
    :cond_16
    return-void

    .line 397
    :cond_17
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->acquire(Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 398
    .line 399
    .line 400
    move-result-object v2

    .line 401
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->invalidCurrentList()V

    .line 402
    .line 403
    .line 404
    iget-boolean v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->cacheResult:Z

    .line 405
    .line 406
    if-eqz v1, :cond_18

    .line 407
    .line 408
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->mediaPathAndAudioInfosMap:Ljava/util/Map;

    .line 409
    .line 410
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 411
    .line 412
    invoke-interface {v1, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    :cond_18
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->taskCallback:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;

    .line 416
    .line 417
    if-eqz v1, :cond_19

    .line 418
    .line 419
    invoke-interface {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;->onCompleted(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 420
    .line 421
    .line 422
    :cond_19
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->onPlaylistEvent:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;

    .line 423
    .line 424
    if-eqz v0, :cond_1a

    .line 425
    .line 426
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;->onCompleted(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 427
    .line 428
    .line 429
    goto :goto_3

    .line 430
    :goto_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 431
    .line 432
    .line 433
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->taskCallback:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;

    .line 434
    .line 435
    if-eqz v1, :cond_1a

    .line 436
    .line 437
    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task$ITaskCallback;->onError(Ljava/lang/Throwable;)V

    .line 438
    .line 439
    .line 440
    :cond_1a
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadingTaskMap:Ljava/util/Map;

    .line 441
    .line 442
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->path:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 443
    .line 444
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    return-void
.end method


# virtual methods
.method public _loopTaskQueue()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->thread:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->thread:Ljava/lang/Thread;

    .line 10
    .line 11
    :cond_0
    new-instance v0, Ljava/lang/Thread;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/core/a;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/a;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    const-string v1, "thread_playlist_creator"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->thread:Ljava/lang/Thread;

    .line 30
    .line 31
    return-void
.end method

.method public cancelCurrentTask()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->lastTaskAddAt:J

    .line 6
    .line 7
    return-void
.end method

.method public clearPlaylistTaskCache()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->mediaPathAndAudioInfosMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadingTaskMap:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->thread:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->thread:Ljava/lang/Thread;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public hasLoadingTask()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadingTaskMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    return v0
.end method

.method public init()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->files2AudioInfosThenAddToPlayListTaskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->_loopTaskQueue()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public put(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->lastTaskAddAt:J

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->files2AudioInfosThenAddToPlayListTaskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->clear()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    iput-wide v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->addedAt:J

    .line 17
    .line 18
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->files2AudioInfosThenAddToPlayListTaskQueue:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ArrayBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p1

    .line 25
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public setOnPlaylistEvent(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->onPlaylistEvent:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$OnPlaylistEvent;

    .line 2
    .line 3
    return-void
.end method
