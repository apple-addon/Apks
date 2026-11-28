.class final Lcom/apple/android/music/playback/player/PlayerLoadControl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/LoadControl;


# static fields
.field private static final AHEAD_HLS_PERIOD_MAX:I = 0x2

.field private static final AHEAD_HLS_PERIOD_UNKNOWN:I = -0x1

.field private static final HLS_PERIOD_BUFFER_MAX_MS:I = 0x493e0

.field private static final PLAYER_BUFFER_REBUFFER_MS:I = 0x2710

.field private static final PLAYER_BUFFER_START_MS:I = 0x1388

.field private static final PLAYER_MAX_BUFFER_MS:I = 0xc350

.field private static final PLAYER_MIN_BUFFER_MS:I = 0xc350


# instance fields
.field private bufferAheadPeriods:I

.field private final delegateLoadControl:Lcom/google/android/exoplayer2/LoadControl;

.field private final mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 7
    .line 8
    new-instance p1, Lcom/google/android/exoplayer2/DefaultLoadControl$Builder;

    .line 9
    .line 10
    invoke-direct {p1}, Lcom/google/android/exoplayer2/DefaultLoadControl$Builder;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance p2, Lcom/google/android/exoplayer2/upstream/DefaultAllocator;

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    const/high16 v1, 0x10000

    .line 17
    .line 18
    invoke-direct {p2, v0, v1}, Lcom/google/android/exoplayer2/upstream/DefaultAllocator;-><init>(ZI)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Lcom/google/android/exoplayer2/DefaultLoadControl$Builder;->setAllocator(Lcom/google/android/exoplayer2/upstream/DefaultAllocator;)Lcom/google/android/exoplayer2/DefaultLoadControl$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/16 p2, 0x1388

    .line 26
    .line 27
    const/16 v0, 0x2710

    .line 28
    .line 29
    const v1, 0xc350

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v1, v1, p2, v0}, Lcom/google/android/exoplayer2/DefaultLoadControl$Builder;->setBufferDurationsMs(IIII)Lcom/google/android/exoplayer2/DefaultLoadControl$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/DefaultLoadControl$Builder;->createDefaultLoadControl()Lcom/google/android/exoplayer2/DefaultLoadControl;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->delegateLoadControl:Lcom/google/android/exoplayer2/LoadControl;

    .line 41
    .line 42
    const/4 p1, -0x1

    .line 43
    iput p1, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->bufferAheadPeriods:I

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public getAllocator()Lcom/google/android/exoplayer2/upstream/Allocator;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->delegateLoadControl:Lcom/google/android/exoplayer2/LoadControl;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/LoadControl;->getAllocator()Lcom/google/android/exoplayer2/upstream/Allocator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getBackBufferDurationUs()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->delegateLoadControl:Lcom/google/android/exoplayer2/LoadControl;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/LoadControl;->getBackBufferDurationUs()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public onPrepared()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->bufferAheadPeriods:I

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->delegateLoadControl:Lcom/google/android/exoplayer2/LoadControl;

    .line 5
    .line 6
    invoke-interface {p0}, Lcom/google/android/exoplayer2/LoadControl;->onPrepared()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onReleased()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->bufferAheadPeriods:I

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->delegateLoadControl:Lcom/google/android/exoplayer2/LoadControl;

    .line 5
    .line 6
    invoke-interface {p0}, Lcom/google/android/exoplayer2/LoadControl;->onReleased()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStopped()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->bufferAheadPeriods:I

    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->delegateLoadControl:Lcom/google/android/exoplayer2/LoadControl;

    .line 5
    .line 6
    invoke-interface {p0}, Lcom/google/android/exoplayer2/LoadControl;->onStopped()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onTracksSelected([Lcom/google/android/exoplayer2/Renderer;Lcom/google/android/exoplayer2/source/TrackGroupArray;Lcom/google/android/exoplayer2/trackselection/TrackSelectionArray;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->delegateLoadControl:Lcom/google/android/exoplayer2/LoadControl;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, Lcom/google/android/exoplayer2/LoadControl;->onTracksSelected([Lcom/google/android/exoplayer2/Renderer;Lcom/google/android/exoplayer2/source/TrackGroupArray;Lcom/google/android/exoplayer2/trackselection/TrackSelectionArray;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public retainBackBufferFromKeyframe()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->delegateLoadControl:Lcom/google/android/exoplayer2/LoadControl;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/google/android/exoplayer2/LoadControl;->retainBackBufferFromKeyframe()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public setBufferAheadPeriods(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->bufferAheadPeriods:I

    .line 2
    .line 3
    return-void
.end method

.method public shouldContinueLoading(JF)Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->bufferAheadPeriods:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-gt v0, v1, :cond_0

    .line 8
    .line 9
    const-wide/32 v0, 0x11e1a300

    .line 10
    .line 11
    .line 12
    cmp-long v0, p1, v0

    .line 13
    .line 14
    if-gez v0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0

    .line 18
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->delegateLoadControl:Lcom/google/android/exoplayer2/LoadControl;

    .line 19
    .line 20
    invoke-interface {p0, p1, p2, p3}, Lcom/google/android/exoplayer2/LoadControl;->shouldContinueLoading(JF)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
.end method

.method public shouldPrepareNextPeriodForCaching(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/source/MediaPeriod;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isAssetCacheEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_6

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    :try_start_0
    iget-object p1, p1, Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;->periodUid:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Ljava/lang/Long;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    iget-object p1, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 28
    .line 29
    invoke-interface {p1, v2, v3}, Lcom/apple/android/music/playback/player/MediaPlayer;->getQueueItemIndex(J)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 v0, -0x1

    .line 34
    if-ne p1, v0, :cond_1

    .line 35
    .line 36
    return v1

    .line 37
    :cond_1
    add-int/lit8 v0, p1, -0x1

    .line 38
    .line 39
    if-gez v0, :cond_2

    .line 40
    .line 41
    return v1

    .line 42
    :cond_2
    iget-object v2, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 43
    .line 44
    invoke-interface {v2, v0}, Lcom/apple/android/music/playback/player/MediaPlayer;->getQueueItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->mediaPlayer:Lcom/apple/android/music/playback/player/MediaPlayer;

    .line 49
    .line 50
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/player/MediaPlayer;->getQueueItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-eqz v0, :cond_6

    .line 55
    .line 56
    if-nez p0, :cond_3

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isCacheable()Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_6

    .line 72
    .line 73
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isCacheable()Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-nez p1, :cond_4

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    if-eqz p1, :cond_5

    .line 85
    .line 86
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAssetUrl()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-static {p0}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isReadableFile(Landroid/net/Uri;)Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-eqz p0, :cond_5

    .line 99
    .line 100
    return v1

    .line 101
    :cond_5
    invoke-interface {p2}, Lcom/google/android/exoplayer2/source/MediaPeriod;->isReadingFromNetwork()Z

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    xor-int/lit8 p0, p0, 0x1

    .line 106
    .line 107
    return p0

    .line 108
    :catch_0
    :cond_6
    :goto_0
    return v1
.end method

.method public shouldStartPlayback(JFZ)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/PlayerLoadControl;->delegateLoadControl:Lcom/google/android/exoplayer2/LoadControl;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/google/android/exoplayer2/LoadControl;->shouldStartPlayback(JFZ)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
