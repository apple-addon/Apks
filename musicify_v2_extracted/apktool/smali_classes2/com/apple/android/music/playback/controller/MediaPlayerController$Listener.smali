.class public interface abstract Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/controller/MediaPlayerController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Listener"
.end annotation


# virtual methods
.method public onAvailableTracksChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/Set;)V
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

.method public abstract onBufferingStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Z)V
.end method

.method public abstract onCurrentItemChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
.end method

.method public onDeviceWithLowerSampleRate(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onItemEnded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V
.end method

.method public onMediaAssetCacheScanCompleted(Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onMediaAssetCacheUpdated(Lcom/apple/android/music/playback/model/MediaAssetCacheInfoList;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onMetadataUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
.end method

.method public onPerformanceDownloadCompleteEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPerformancePlayBackStartEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPerformancePlaybackErrorEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPerformancePlaybackSessionEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackAudioVariantChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IJLcom/apple/android/music/playback/player/PlaybackFormat;Lcom/apple/android/music/playback/player/PlaybackFormat;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackCrossFadeModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V
.end method

.method public abstract onPlaybackModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
.end method

.method public abstract onPlaybackQueueChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
.end method

.method public abstract onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V
.end method

.method public abstract onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V
.end method

.method public abstract onPlaybackStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V
.end method

.method public abstract onPlaybackStateUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
.end method

.method public abstract onPlayerStateRestored(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
.end method

.method public onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onRemoteSessionFullyLoaded(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onRemoteSessionJoined(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSeekToPosition(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/lang/Long;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onVideoSizeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;IIF)V
    .locals 0

    .line 1
    return-void
.end method
