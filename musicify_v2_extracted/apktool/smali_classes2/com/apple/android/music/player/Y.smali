.class public Lcom/apple/android/music/player/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;


# virtual methods
.method public final onAvailableTracksChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final onBufferingStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onCurrentItemChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onItemEnded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onMetadataUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPerformanceDownloadCompleteEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPerformancePlayBackStartEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPerformancePlaybackErrorEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPerformancePlaybackSessionEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPlaybackCrossFadeModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPlaybackModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPlaybackQueueChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPlaybackStateUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onPlayerStateRestored(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onVideoSizeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;IIF)V
    .locals 0

    .line 1
    return-void
.end method
