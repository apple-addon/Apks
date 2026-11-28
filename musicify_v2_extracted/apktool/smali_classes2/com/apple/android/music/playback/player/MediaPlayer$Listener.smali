.class public interface abstract Lcom/apple/android/music/playback/player/MediaPlayer$Listener;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Listener"
.end annotation


# virtual methods
.method public abstract onAvailableTracksChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/Set;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onBufferingStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Z)V
.end method

.method public onDeviceWithLowerSampleRate(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public onDownloadEventData(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onItemEnded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V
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

.method public abstract onMetadataUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
.end method

.method public onPlaybackAudioVariantChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IJLcom/google/android/exoplayer2/Format;Lcom/google/android/exoplayer2/Format;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackErrorEventData(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackEventData(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onPlaybackIndexChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
.end method

.method public abstract onPlaybackMetadataChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onPlaybackModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
.end method

.method public abstract onPlaybackQueueChanged(Lcom/apple/android/music/playback/player/MediaPlayer;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/MediaPlayer;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
.end method

.method public abstract onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
.end method

.method public onPlaybackSessionEventData(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
.end method

.method public abstract onPlaybackStateChanged(Lcom/apple/android/music/playback/player/MediaPlayer;II)V
.end method

.method public abstract onPlaybackStateUpdated(Lcom/apple/android/music/playback/player/MediaPlayer;)V
.end method

.method public abstract onPlayerError(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/model/MediaPlayerException;)V
.end method

.method public onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/player/MediaPlayer;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract onSeekBegin(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V
.end method

.method public abstract onSeekEnd(Lcom/apple/android/music/playback/player/MediaPlayer;JJ)V
.end method

.method public abstract onVideoSizeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IIF)V
.end method

.method public onVocalAttenuationModeChanged(Lcom/apple/android/music/playback/player/MediaPlayer;I)V
    .locals 0

    .line 1
    return-void
.end method
