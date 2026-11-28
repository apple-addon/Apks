.class public Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/MediaPlayer$Listener;
.implements Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;


# static fields
.field private static final TAG:Ljava/lang/String; = "PlayActivityEventHandler"


# instance fields
.field private endPosition:J

.field private isBuffering:Z

.field private isLiveOfEndedItem:Z

.field private isSeeking:Z

.field private lastPlaybackState:J

.field private naturalTransition:Z

.field private onItemEnded:Z

.field private pauseTime:J

.field private pauseToMetadataTs:J

.field private pendingStartEvent:Z

.field playbackQueueManager:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
            ">;"
        }
    .end annotation
.end field

.field private playbackStartTimestamp:J

.field private previousTimeMetadataRawValue:[B

.field private reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

.field private skipDelta:I

.field private skipPressed:Z

.field private startEventIndexChanged:Z

.field private timeMetadataTs:J

.field private vocalAttenuationDurationMs:I

.field private vocalAttenuationStartTimestamp:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackQueueManager:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->getInstance()Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 16
    .line 17
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 18
    .line 19
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->setPlaybackQueueManager(Ljava/lang/ref/WeakReference;)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->onItemEnded:Z

    .line 27
    .line 28
    const-wide/16 v0, 0x0

    .line 29
    .line 30
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 31
    .line 32
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->naturalTransition:Z

    .line 33
    .line 34
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->startEventIndexChanged:Z

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    iput-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 38
    .line 39
    const-wide/16 v2, -0x1

    .line 40
    .line 41
    iput-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->timeMetadataTs:J

    .line 42
    .line 43
    iput-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 44
    .line 45
    iput-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseToMetadataTs:J

    .line 46
    .line 47
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->lastPlaybackState:J

    .line 48
    .line 49
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isBuffering:Z

    .line 50
    .line 51
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pendingStartEvent:Z

    .line 52
    .line 53
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->skipPressed:Z

    .line 54
    .line 55
    iput-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseTime:J

    .line 56
    .line 57
    iput-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->vocalAttenuationStartTimestamp:J

    .line 58
    .line 59
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->vocalAttenuationDurationMs:I

    .line 60
    .line 61
    return-void
.end method

.method private accumulateVocalAttenuation(Lcom/apple/android/music/playback/player/MediaPlayer;J)V
    .locals 6

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getVocalAttenuationState()I

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->vocalAttenuationDurationMs:I

    .line 5
    .line 6
    iget-wide v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->vocalAttenuationStartTimestamp:J

    .line 7
    .line 8
    const-wide/16 v3, -0x1

    .line 9
    .line 10
    cmp-long v5, v1, v3

    .line 11
    .line 12
    if-eqz v5, :cond_0

    .line 13
    .line 14
    sub-long/2addr p2, v1

    .line 15
    long-to-int p2, p2

    .line 16
    add-int/2addr v0, p2

    .line 17
    iput v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->vocalAttenuationDurationMs:I

    .line 18
    .line 19
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 20
    .line 21
    invoke-virtual {p2, p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->updateVocalAttenuationDuration(Lcom/apple/android/music/playback/player/MediaPlayer;I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iput-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->vocalAttenuationStartTimestamp:J

    .line 25
    .line 26
    return-void
.end method

.method private reportPause(Lcom/apple/android/music/playback/player/MediaPlayer;J)V
    .locals 14

    .line 1
    const-wide/16 v2, -0x1

    .line 2
    .line 3
    cmp-long v0, p2, v2

    .line 4
    .line 5
    const-wide/16 v4, 0x0

    .line 6
    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->onItemEnded:Z

    .line 10
    .line 11
    iget-wide v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-wide v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 17
    .line 18
    cmp-long v0, v6, v4

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 23
    .line 24
    .line 25
    move-result-wide v6

    .line 26
    iput-wide v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 27
    .line 28
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 29
    .line 30
    .line 31
    move-result-wide v6

    .line 32
    iget-wide v8, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 33
    .line 34
    sub-long/2addr v6, v8

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    move-wide/from16 v6, p2

    .line 37
    .line 38
    :goto_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPauseReason()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const/4 v8, 0x1

    .line 43
    if-ne v0, v8, :cond_3

    .line 44
    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->setPauseReason(I)V

    .line 47
    .line 48
    .line 49
    const/4 v0, 0x4

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    const/4 v0, 0x3

    .line 52
    :goto_1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->isLiveStream()Z

    .line 53
    .line 54
    .line 55
    move-result v8

    .line 56
    if-nez v8, :cond_4

    .line 57
    .line 58
    iget-object v9, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackQueueManager:Ljava/lang/ref/WeakReference;

    .line 59
    .line 60
    invoke-virtual {v9}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    check-cast v9, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 65
    .line 66
    if-eqz v9, :cond_4

    .line 67
    .line 68
    invoke-interface {v9}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 69
    .line 70
    .line 71
    move-result v10

    .line 72
    const/4 v11, -0x1

    .line 73
    if-eq v10, v11, :cond_4

    .line 74
    .line 75
    invoke-interface {v9, v10}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 76
    .line 77
    .line 78
    move-result-object v9

    .line 79
    if-eqz v9, :cond_4

    .line 80
    .line 81
    invoke-interface {v9}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 82
    .line 83
    .line 84
    move-result-object v8

    .line 85
    invoke-interface {v8}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 86
    .line 87
    .line 88
    move-result v8

    .line 89
    :cond_4
    iget-object v9, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 90
    .line 91
    if-eqz v9, :cond_6

    .line 92
    .line 93
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 94
    .line 95
    .line 96
    move-result-wide v9

    .line 97
    iget-wide v11, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->timeMetadataTs:J

    .line 98
    .line 99
    cmp-long v13, v11, v2

    .line 100
    .line 101
    if-eqz v13, :cond_5

    .line 102
    .line 103
    sub-long v11, v9, v11

    .line 104
    .line 105
    iput-wide v11, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseToMetadataTs:J

    .line 106
    .line 107
    cmp-long v4, v11, v4

    .line 108
    .line 109
    if-gtz v4, :cond_5

    .line 110
    .line 111
    iput-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseToMetadataTs:J

    .line 112
    .line 113
    :cond_5
    iput-wide v9, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->timeMetadataTs:J

    .line 114
    .line 115
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 116
    .line 117
    .line 118
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 119
    .line 120
    array-length v2, v2

    .line 121
    :cond_6
    invoke-direct {p0, p1, v6, v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->accumulateVocalAttenuation(Lcom/apple/android/music/playback/player/MediaPlayer;J)V

    .line 122
    .line 123
    .line 124
    move v2, v0

    .line 125
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 126
    .line 127
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 128
    .line 129
    move-wide v3, v6

    .line 130
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackQueueIndex()I

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    move-object v6, p0

    .line 135
    move-object v1, p1

    .line 136
    move v5, v8

    .line 137
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventSameQueue(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V

    .line 138
    .line 139
    .line 140
    return-void
.end method

.method private resetSkipPressed()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->skipPressed:Z

    .line 3
    .line 4
    return-void
.end method

.method private setVocalAttenuationStartTime(Lcom/apple/android/music/playback/player/MediaPlayer;JZ)V
    .locals 2

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getVocalAttenuationState()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    iput p4, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->vocalAttenuationDurationMs:I

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 11
    .line 12
    invoke-virtual {v1, p1, p4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->updateVocalAttenuationDuration(Lcom/apple/android/music/playback/player/MediaPlayer;I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 p4, 0x1

    .line 22
    if-ne p1, p4, :cond_1

    .line 23
    .line 24
    iput-wide p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->vocalAttenuationStartTimestamp:J

    .line 25
    .line 26
    :cond_1
    return-void
.end method


# virtual methods
.method public onAvailableTracksChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 2
    .line 3
    .line 4
    invoke-interface {p2}, Ljava/util/Set;->size()I

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onBufferingStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Z)V
    .locals 10

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pendingStartEvent:Z

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    if-nez p2, :cond_2

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    iget-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseTime:J

    .line 22
    .line 23
    const-wide/16 v6, -0x1

    .line 24
    .line 25
    cmp-long v0, v2, v6

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-wide v2, v4

    .line 31
    :goto_0
    invoke-direct {p0, p1, v2, v3, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->setVocalAttenuationStartTime(Lcom/apple/android/music/playback/player/MediaPlayer;JZ)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->updateVocalAttenuationState(Lcom/apple/android/music/playback/player/MediaPlayer;)V

    .line 37
    .line 38
    .line 39
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 40
    .line 41
    iget-wide v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseTime:J

    .line 42
    .line 43
    const/4 v8, 0x0

    .line 44
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    move-object v3, p1

    .line 49
    invoke-virtual/range {v2 .. v9}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addStartPlayEvent(Lcom/apple/android/music/playback/player/MediaPlayer;JJZLcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    const/4 p1, 0x0

    .line 53
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pendingStartEvent:Z

    .line 54
    .line 55
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->startEventIndexChanged:Z

    .line 56
    .line 57
    const-wide/16 v0, 0x1

    .line 58
    .line 59
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->lastPlaybackState:J

    .line 60
    .line 61
    :cond_2
    iput-boolean p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isBuffering:Z

    .line 62
    .line 63
    return-void
.end method

.method public onItemEnded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V
    .locals 9

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    instance-of v3, p1, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    check-cast p1, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;

    .line 18
    .line 19
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem;->getStoreItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    :cond_0
    sub-long v3, p3, v0

    .line 30
    .line 31
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    const-wide/16 p1, 0x0

    .line 39
    .line 40
    cmp-long v5, v0, p1

    .line 41
    .line 42
    const/4 v6, 0x1

    .line 43
    if-lez v5, :cond_1

    .line 44
    .line 45
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(J)J

    .line 46
    .line 47
    .line 48
    move-result-wide v3

    .line 49
    const-wide/16 v7, 0x3e7

    .line 50
    .line 51
    cmp-long v3, v3, v7

    .line 52
    .line 53
    if-gez v3, :cond_1

    .line 54
    .line 55
    const/4 v3, 0x0

    .line 56
    iput-boolean v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->onItemEnded:Z

    .line 57
    .line 58
    iput-boolean v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->naturalTransition:Z

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iput-boolean v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->onItemEnded:Z

    .line 62
    .line 63
    :goto_0
    const-wide/16 v3, -0x1

    .line 64
    .line 65
    cmp-long v3, p3, v3

    .line 66
    .line 67
    if-nez v3, :cond_3

    .line 68
    .line 69
    iget-wide p3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 70
    .line 71
    cmp-long p1, p3, p1

    .line 72
    .line 73
    if-nez p1, :cond_2

    .line 74
    .line 75
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 76
    .line 77
    .line 78
    move-result-wide p1

    .line 79
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 80
    .line 81
    :cond_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 82
    .line 83
    .line 84
    move-result-wide p1

    .line 85
    iget-wide p3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 86
    .line 87
    sub-long p3, p1, p3

    .line 88
    .line 89
    :cond_3
    iget-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->naturalTransition:Z

    .line 90
    .line 91
    if-eqz p1, :cond_4

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_4
    move-wide v0, p3

    .line 95
    :goto_1
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 96
    .line 97
    iput-boolean v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isLiveOfEndedItem:Z

    .line 98
    .line 99
    return-void
.end method

.method public onMetadataUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onPlaybackAudioVariantChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IJLcom/google/android/exoplayer2/Format;Lcom/google/android/exoplayer2/Format;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->onPlaybackAudioVariantChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IJLcom/google/android/exoplayer2/Format;Lcom/google/android/exoplayer2/Format;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-static {p6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onPlaybackIndexChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
    .locals 14

    .line 1
    move/from16 v8, p3

    .line 2
    .line 3
    const/4 v9, 0x0

    .line 4
    iput-boolean v9, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pendingStartEvent:Z

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackQueueManager:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v10, v0

    .line 13
    check-cast v10, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 14
    .line 15
    if-nez v10, :cond_0

    .line 16
    .line 17
    goto/16 :goto_7

    .line 18
    .line 19
    :cond_0
    iget-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->lastPlaybackState:J

    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->naturalTransition:Z

    .line 22
    .line 23
    const-wide/16 v4, -0x1

    .line 24
    .line 25
    iput-wide v4, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseToMetadataTs:J

    .line 26
    .line 27
    iput-wide v4, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseTime:J

    .line 28
    .line 29
    const-wide/16 v4, 0x2

    .line 30
    .line 31
    cmp-long v4, v2, v4

    .line 32
    .line 33
    const-wide/16 v11, 0x0

    .line 34
    .line 35
    const/4 v5, -0x1

    .line 36
    const/4 v13, 0x1

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    cmp-long v2, v2, v11

    .line 40
    .line 41
    if-nez v2, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move/from16 v7, p2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    :goto_0
    iget-boolean v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isSeeking:Z

    .line 48
    .line 49
    if-nez v2, :cond_1

    .line 50
    .line 51
    if-nez v0, :cond_1

    .line 52
    .line 53
    move/from16 v7, p2

    .line 54
    .line 55
    if-eq v7, v5, :cond_3

    .line 56
    .line 57
    move v9, v13

    .line 58
    :cond_3
    iput-boolean v9, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pendingStartEvent:Z

    .line 59
    .line 60
    return-void

    .line 61
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 66
    .line 67
    .line 68
    move-result-wide v2

    .line 69
    iput-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->timeMetadataTs:J

    .line 70
    .line 71
    :cond_4
    iget-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 72
    .line 73
    invoke-direct {p0, p1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->accumulateVocalAttenuation(Lcom/apple/android/music/playback/player/MediaPlayer;J)V

    .line 74
    .line 75
    .line 76
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getLastInsertionType()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    const/4 v2, 0x7

    .line 81
    if-ne v0, v2, :cond_5

    .line 82
    .line 83
    move v0, v13

    .line 84
    goto :goto_2

    .line 85
    :cond_5
    move v0, v9

    .line 86
    :goto_2
    iget-boolean v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->onItemEnded:Z

    .line 87
    .line 88
    const/4 v3, 0x2

    .line 89
    const/16 v4, 0xe

    .line 90
    .line 91
    if-eqz v2, :cond_a

    .line 92
    .line 93
    if-ne v8, v5, :cond_6

    .line 94
    .line 95
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 96
    .line 97
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 98
    .line 99
    iget-boolean v5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isLiveOfEndedItem:Z

    .line 100
    .line 101
    iget-object v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 102
    .line 103
    const/4 v7, -0x1

    .line 104
    const/4 v2, 0x5

    .line 105
    move-object v1, p1

    .line 106
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventManualPlayback(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V

    .line 107
    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_6
    iget-boolean v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->skipPressed:Z

    .line 111
    .line 112
    if-eqz v1, :cond_8

    .line 113
    .line 114
    iget v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->skipDelta:I

    .line 115
    .line 116
    if-ne v0, v5, :cond_7

    .line 117
    .line 118
    move v2, v4

    .line 119
    goto :goto_3

    .line 120
    :cond_7
    move v2, v3

    .line 121
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 122
    .line 123
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 124
    .line 125
    iget-boolean v5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isLiveOfEndedItem:Z

    .line 126
    .line 127
    iget-object v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 128
    .line 129
    move-object v1, p1

    .line 130
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventSameQueue(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V

    .line 131
    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_8
    if-eqz v0, :cond_9

    .line 135
    .line 136
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 137
    .line 138
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 139
    .line 140
    iget-boolean v5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isLiveOfEndedItem:Z

    .line 141
    .line 142
    iget-object v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 143
    .line 144
    const/4 v2, 0x7

    .line 145
    move-object v1, p1

    .line 146
    move/from16 v7, p2

    .line 147
    .line 148
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventManualPlayback(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V

    .line 149
    .line 150
    .line 151
    goto :goto_4

    .line 152
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 153
    .line 154
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 155
    .line 156
    iget-boolean v5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isLiveOfEndedItem:Z

    .line 157
    .line 158
    iget-object v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 159
    .line 160
    const/4 v2, 0x5

    .line 161
    move-object v1, p1

    .line 162
    move/from16 v7, p2

    .line 163
    .line 164
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventManualPlayback(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V

    .line 165
    .line 166
    .line 167
    :goto_4
    iput-boolean v9, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->onItemEnded:Z

    .line 168
    .line 169
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 170
    .line 171
    .line 172
    move-result-wide v0

    .line 173
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 174
    .line 175
    iput-wide v11, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_a
    iget-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->naturalTransition:Z

    .line 179
    .line 180
    if-eqz v0, :cond_b

    .line 181
    .line 182
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 183
    .line 184
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 185
    .line 186
    iget-boolean v5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isLiveOfEndedItem:Z

    .line 187
    .line 188
    iget-object v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 189
    .line 190
    const/4 v2, 0x7

    .line 191
    move-object v1, p1

    .line 192
    move/from16 v7, p2

    .line 193
    .line 194
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventSameQueue(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V

    .line 195
    .line 196
    .line 197
    goto :goto_6

    .line 198
    :cond_b
    iget-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->skipPressed:Z

    .line 199
    .line 200
    if-eqz v0, :cond_d

    .line 201
    .line 202
    iget v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->skipDelta:I

    .line 203
    .line 204
    if-ne v0, v5, :cond_c

    .line 205
    .line 206
    move v2, v4

    .line 207
    goto :goto_5

    .line 208
    :cond_c
    move v2, v3

    .line 209
    :goto_5
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 210
    .line 211
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 212
    .line 213
    iget-boolean v5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isLiveOfEndedItem:Z

    .line 214
    .line 215
    iget-object v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 216
    .line 217
    move-object v1, p1

    .line 218
    move/from16 v7, p2

    .line 219
    .line 220
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventSameQueue(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V

    .line 221
    .line 222
    .line 223
    goto :goto_6

    .line 224
    :cond_d
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 225
    .line 226
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->endPosition:J

    .line 227
    .line 228
    iget-boolean v5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isLiveOfEndedItem:Z

    .line 229
    .line 230
    iget-object v6, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 231
    .line 232
    const/4 v7, -0x1

    .line 233
    const/4 v2, 0x5

    .line 234
    move-object v1, p1

    .line 235
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventManualPlayback(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V

    .line 236
    .line 237
    .line 238
    :goto_6
    invoke-direct {p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->resetSkipPressed()V

    .line 239
    .line 240
    .line 241
    iput-boolean v9, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->startEventIndexChanged:Z

    .line 242
    .line 243
    iput-boolean v9, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->naturalTransition:Z

    .line 244
    .line 245
    invoke-direct {p0, p1, v11, v12, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->setVocalAttenuationStartTime(Lcom/apple/android/music/playback/player/MediaPlayer;JZ)V

    .line 246
    .line 247
    .line 248
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-ne v0, v13, :cond_f

    .line 253
    .line 254
    iget-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isBuffering:Z

    .line 255
    .line 256
    iput-boolean v13, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->startEventIndexChanged:Z

    .line 257
    .line 258
    if-nez v0, :cond_e

    .line 259
    .line 260
    iput-boolean v9, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pendingStartEvent:Z

    .line 261
    .line 262
    invoke-interface {v10, v8}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 263
    .line 264
    .line 265
    move-result-object v7

    .line 266
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 267
    .line 268
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 269
    .line 270
    .line 271
    move-result-wide v2

    .line 272
    iget-wide v4, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseTime:J

    .line 273
    .line 274
    const/4 v6, 0x1

    .line 275
    move-object v1, p1

    .line 276
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addStartPlayEvent(Lcom/apple/android/music/playback/player/MediaPlayer;JJZLcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 277
    .line 278
    .line 279
    return-void

    .line 280
    :cond_e
    iput-boolean v13, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pendingStartEvent:Z

    .line 281
    .line 282
    :cond_f
    :goto_7
    return-void
.end method

.method public onPlaybackMetadataChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_5

    .line 13
    .line 14
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/apple/android/music/playback/player/metadata/MetadataItem;

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->getId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "PRIV"

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_4

    .line 31
    .line 32
    const-string v1, "com.apple.radio.ping.jingle"

    .line 33
    .line 34
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->getInfo()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_4

    .line 43
    .line 44
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/metadata/MetadataItem;->rawValue()[B

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 49
    .line 50
    invoke-static {v1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_4

    .line 55
    .line 56
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 57
    .line 58
    .line 59
    move-result-wide v1

    .line 60
    iget-object v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 61
    .line 62
    if-eqz v3, :cond_3

    .line 63
    .line 64
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseToMetadataTs:J

    .line 65
    .line 66
    const-wide/16 v5, -0x1

    .line 67
    .line 68
    cmp-long v3, v3, v5

    .line 69
    .line 70
    if-eqz v3, :cond_0

    .line 71
    .line 72
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 73
    .line 74
    iget-wide v7, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->timeMetadataTs:J

    .line 75
    .line 76
    cmp-long v3, v3, v7

    .line 77
    .line 78
    if-gtz v3, :cond_0

    .line 79
    .line 80
    iput-wide v5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseToMetadataTs:J

    .line 81
    .line 82
    :cond_0
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseToMetadataTs:J

    .line 83
    .line 84
    cmp-long v7, v3, v5

    .line 85
    .line 86
    if-eqz v7, :cond_1

    .line 87
    .line 88
    add-long/2addr v3, v1

    .line 89
    iget-wide v7, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 90
    .line 91
    sub-long/2addr v3, v7

    .line 92
    :goto_1
    move-wide v9, v3

    .line 93
    goto :goto_2

    .line 94
    :cond_1
    iget-wide v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->timeMetadataTs:J

    .line 95
    .line 96
    sub-long v3, v1, v3

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :goto_2
    iget-object v7, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 100
    .line 101
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->isLiveStream()Z

    .line 102
    .line 103
    .line 104
    move-result v11

    .line 105
    iget-object v12, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 106
    .line 107
    move-object v8, p1

    .line 108
    invoke-virtual/range {v7 .. v12}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addTimedMetadataEvent(Lcom/apple/android/music/playback/player/MediaPlayer;JZ[B)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v8}, Lcom/apple/android/music/playback/player/MediaPlayer;->isLiveStream()Z

    .line 112
    .line 113
    .line 114
    invoke-interface {v8}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 118
    .line 119
    if-eqz p1, :cond_2

    .line 120
    .line 121
    array-length p1, p1

    .line 122
    :cond_2
    iput-wide v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 123
    .line 124
    iput-wide v5, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseToMetadataTs:J

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_3
    move-object v8, p1

    .line 128
    :goto_3
    iput-wide v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->timeMetadataTs:J

    .line 129
    .line 130
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_4
    move-object v8, p1

    .line 134
    :goto_4
    move-object p1, v8

    .line 135
    goto :goto_0

    .line 136
    :cond_5
    return-void
.end method

.method public onPlaybackModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackQueueChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 2
    .line 3
    .line 4
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    const-wide/16 p1, -0x1

    .line 8
    .line 9
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->timeMetadataTs:J

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 13
    .line 14
    iget-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->lastPlaybackState:J

    .line 15
    .line 16
    const-wide/16 v0, 0x2

    .line 17
    .line 18
    cmp-long p1, p1, v0

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->startEventIndexChanged:Z

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->resetStartEvent()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
    .locals 11

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 2
    .line 3
    .line 4
    move-result-wide v2

    .line 5
    iget-boolean p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->startEventIndexChanged:Z

    .line 6
    .line 7
    iget-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->lastPlaybackState:J

    .line 8
    .line 9
    const-wide/16 v4, 0x2

    .line 10
    .line 11
    cmp-long v4, v0, v4

    .line 12
    .line 13
    const-wide/16 v8, -0x1

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    iput-wide v8, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseTime:J

    .line 18
    .line 19
    :cond_0
    const/4 v4, 0x0

    .line 20
    if-eqz p3, :cond_7

    .line 21
    .line 22
    const/4 v10, 0x1

    .line 23
    if-eq p3, v10, :cond_3

    .line 24
    .line 25
    const/4 p2, 0x2

    .line 26
    if-eq p3, p2, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const-wide/16 v5, 0x1

    .line 30
    .line 31
    cmp-long p2, v0, v5

    .line 32
    .line 33
    if-eqz p2, :cond_2

    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    int-to-long p2, p3

    .line 37
    iput-wide p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->lastPlaybackState:J

    .line 38
    .line 39
    iput-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseTime:J

    .line 40
    .line 41
    invoke-direct {p0, p1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reportPause(Lcom/apple/android/music/playback/player/MediaPlayer;J)V

    .line 42
    .line 43
    .line 44
    iput-boolean v4, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->startEventIndexChanged:Z

    .line 45
    .line 46
    return-void

    .line 47
    :cond_3
    int-to-long v0, p3

    .line 48
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->lastPlaybackState:J

    .line 49
    .line 50
    if-nez p2, :cond_4

    .line 51
    .line 52
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 53
    .line 54
    iget-wide v4, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseTime:J

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    move-object v1, p1

    .line 62
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addStartPlayEvent(Lcom/apple/android/music/playback/player/MediaPlayer;JJZLcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_4
    move-object v1, p1

    .line 67
    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 68
    .line 69
    .line 70
    move-result-wide p1

    .line 71
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->playbackStartTimestamp:J

    .line 72
    .line 73
    iget-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseTime:J

    .line 74
    .line 75
    cmp-long p3, p1, v8

    .line 76
    .line 77
    if-eqz p3, :cond_5

    .line 78
    .line 79
    move-wide v2, p1

    .line 80
    :cond_5
    invoke-direct {p0, v1, v2, v3, v10}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->setVocalAttenuationStartTime(Lcom/apple/android/music/playback/player/MediaPlayer;JZ)V

    .line 81
    .line 82
    .line 83
    invoke-interface {v1}, Lcom/apple/android/music/playback/player/MediaPlayer;->isLiveStream()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_6

    .line 88
    .line 89
    const/4 p1, 0x0

    .line 90
    iput-object p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 91
    .line 92
    iput-wide v8, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->timeMetadataTs:J

    .line 93
    .line 94
    iput-wide v8, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pauseToMetadataTs:J

    .line 95
    .line 96
    :cond_6
    :goto_1
    return-void

    .line 97
    :cond_7
    int-to-long p1, p3

    .line 98
    iput-wide p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->lastPlaybackState:J

    .line 99
    .line 100
    iput-boolean v4, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->startEventIndexChanged:Z

    .line 101
    .line 102
    return-void
.end method

.method public onPlaybackStateUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;)V
    .locals 2

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackState()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    int-to-long v0, p1

    .line 6
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->lastPlaybackState:J

    .line 7
    .line 8
    return-void
.end method

.method public onPlayerError(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/MediaPlayerException;)V
    .locals 10

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x3

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    instance-of v0, p2, Lcom/apple/android/music/playback/model/PlaybackQueueReplaceException;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    instance-of v0, p2, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    check-cast p2, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/ErrorConditionException;->ignorableForPlayback()Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    :goto_0
    return-void

    .line 33
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    instance-of p2, p2, Lcom/apple/android/music/playback/model/MediaAssetNotFoundException;

    .line 38
    .line 39
    if-eqz p2, :cond_2

    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->pendingStartEvent:Z

    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 46
    .line 47
    if-eqz p2, :cond_3

    .line 48
    .line 49
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    iput-wide v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->timeMetadataTs:J

    .line 54
    .line 55
    :cond_3
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->accumulateVocalAttenuation(Lcom/apple/android/music/playback/player/MediaPlayer;J)V

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 63
    .line 64
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 65
    .line 66
    .line 67
    move-result-wide v5

    .line 68
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->isLiveStream()Z

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    iget-object v8, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->previousTimeMetadataRawValue:[B

    .line 73
    .line 74
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackQueueIndex()I

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    const/16 v4, 0xa

    .line 79
    .line 80
    move-object v3, p1

    .line 81
    invoke-virtual/range {v2 .. v9}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventSameQueue(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V

    .line 82
    .line 83
    .line 84
    invoke-direct {p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->resetSkipPressed()V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public onSeekBegin(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V
    .locals 8

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->accumulateVocalAttenuation(Lcom/apple/android/music/playback/player/MediaPlayer;J)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackQueueIndex()I

    .line 7
    .line 8
    .line 9
    move-result v7

    .line 10
    const/16 v2, 0xc

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    move-object v1, p1

    .line 15
    move-wide v3, p2

    .line 16
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventSameQueue(Lcom/apple/android/music/playback/player/MediaPlayer;IJZ[BI)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isSeeking:Z

    .line 21
    .line 22
    return-void
.end method

.method public onSeekEnd(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    move-wide v6, p4

    .line 3
    invoke-direct {p0, p1, v6, v7, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->setVocalAttenuationStartTime(Lcom/apple/android/music/playback/player/MediaPlayer;JZ)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 7
    .line 8
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getPlaybackQueueIndex()I

    .line 9
    .line 10
    .line 11
    move-result v10

    .line 12
    const/16 v3, 0xd

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x0

    .line 16
    move-object v2, p1

    .line 17
    move-wide v4, p2

    .line 18
    invoke-virtual/range {v1 .. v10}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->addEndPlayEventSameQueue(Lcom/apple/android/music/playback/player/MediaPlayer;IJJZ[BI)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    iput-boolean p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->isSeeking:Z

    .line 23
    .line 24
    return-void
.end method

.method public onSkipInProgress(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->skipPressed:Z

    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->skipDelta:I

    .line 5
    .line 6
    return-void
.end method

.method public onVideoSizeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IIF)V
    .locals 0

    .line 1
    return-void
.end method

.method public onVocalAttenuationModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
    .locals 3

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getCurrentPosition()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->accumulateVocalAttenuation(Lcom/apple/android/music/playback/player/MediaPlayer;J)V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne p2, v2, :cond_0

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    invoke-direct {p0, p1, v0, v1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->setVocalAttenuationStartTime(Lcom/apple/android/music/playback/player/MediaPlayer;JZ)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEventHandler;->reporter:Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsReporter;->updateVocalAttenuationState(Lcom/apple/android/music/playback/player/MediaPlayer;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
