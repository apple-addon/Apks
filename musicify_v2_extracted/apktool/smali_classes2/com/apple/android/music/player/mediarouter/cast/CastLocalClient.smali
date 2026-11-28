.class public interface abstract Lcom/apple/android/music/player/mediarouter/cast/CastLocalClient;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract checkIsCurrentContentSupported(Z)Z
.end method

.method public abstract getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;
.end method

.method public abstract getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;
.end method

.method public abstract isLiveStreaming()Z
.end method

.method public abstract notifyBuffering()V
.end method

.method public abstract notifyCurrentItemChanged(II)V
.end method

.method public abstract notifyError(ILjava/lang/String;)V
.end method

.method public abstract notifyInitComplete()V
.end method

.method public abstract notifyPlaybackStateChanged(II)V
.end method

.method public abstract notifyPlaybackStatusUpdated()V
.end method

.method public abstract notifyRequiresQueueOverwrite()V
.end method

.method public abstract restoreFromRemoteQueue(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
.end method
