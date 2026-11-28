.class public interface abstract Lcom/apple/android/music/playback/player/MediaPlayer;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/MediaPlayer$PauseReasonType;,
        Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;,
        Lcom/apple/android/music/playback/player/MediaPlayer$ListenerDelegate;,
        Lcom/apple/android/music/playback/player/MediaPlayer$Listener;,
        Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;
    }
.end annotation


# static fields
.field public static final DURATION_UNKNOWN:J = -0x1L

.field public static final PLAYBACK_INDEX_UNSET:I = -0x1

.field public static final POSITION_UNKNOWN:J = -0x1L


# virtual methods
.method public abstract addListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V
.end method

.method public abstract addQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
.end method

.method public abstract addSkipInProgressListener(Lcom/apple/android/music/playback/player/MediaPlayer$SkipInProgressListener;)V
.end method

.method public abstract canAddItemsToPlaybackQueue(I)Z
.end method

.method public abstract canEditPlaybackQueue()Z
.end method

.method public abstract canSeek()Z
.end method

.method public abstract canSetContinuousPlaybackMode()Z
.end method

.method public abstract canSetCrossFadeMode()Z
.end method

.method public abstract canSetPlaybackIndexForQueueId()Z
.end method

.method public abstract canSetRadioLikeState()Z
.end method

.method public abstract canSetRepeatMode()Z
.end method

.method public abstract canSetShuffleMode()Z
.end method

.method public abstract changePlaybackIndexBy(I)V
.end method

.method public abstract clearQueueSection()V
.end method

.method public abstract getAllQueueItems()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getAvailableTracks()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getBufferedPosition()J
.end method

.method public abstract getContainerArtworkToken()Ljava/lang/String;
.end method

.method public abstract getContinuousPlaybackState()I
.end method

.method public abstract getCrossFadeDuration()I
.end method

.method public abstract getCrossFadeMode()I
.end method

.method public abstract getCrossFadeState()I
.end method

.method public abstract getCurrentContainerHashId()Ljava/lang/String;
.end method

.method public abstract getCurrentContainerIndex()I
.end method

.method public abstract getCurrentContainerPersistentId()J
.end method

.method public abstract getCurrentContainerStoreId()Ljava/lang/String;
.end method

.method public abstract getCurrentContainerType()I
.end method

.method public abstract getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;
.end method

.method public abstract getCurrentMediaAssetInfo()Landroid/os/Bundle;
.end method

.method public abstract getCurrentPlaybackFormat()Lcom/apple/android/music/playback/player/PlaybackFormat;
.end method

.method public abstract getCurrentPosition()J
.end method

.method public abstract getDuration()J
.end method

.method public abstract getNextItemIndex()I
.end method

.method public abstract getOnPlayerErrorPosition()J
.end method

.method public abstract getPauseReason()I
.end method

.method public abstract getPlaybackItemCount()I
.end method

.method public abstract getPlaybackQueueIndex()I
.end method

.method public abstract getPlaybackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;
.end method

.method public abstract getPlaybackRate()F
.end method

.method public abstract getPlaybackState()I
.end method

.method public abstract getPreviousItemIndex()I
.end method

.method public abstract getQueueHasMultipleContainers()Z
.end method

.method public abstract getQueueItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;
.end method

.method public abstract getQueueItemIdAtIndex(I)J
.end method

.method public abstract getQueueItemIndex(J)I
.end method

.method public abstract getQueueItems()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getRepeatMode()I
.end method

.method public abstract getRepeatablePlaybackItemCount()I
.end method

.method public abstract getSavedPlaybackPosition()J
.end method

.method public abstract getShuffleMode()I
.end method

.method public abstract getSourceContainerTitle()Ljava/lang/String;
.end method

.method public abstract getTargetedPlaybackFormat(J)Lcom/apple/android/music/playback/player/PlaybackFormat;
.end method

.method public abstract getVideoHeight()I
.end method

.method public abstract getVideoPixelAspectRatio()F
.end method

.method public abstract getVideoWidth()I
.end method

.method public abstract getVocalAttenuationLevel()F
.end method

.method public abstract getVocalAttenuationMode()I
.end method

.method public abstract getVocalAttenuationState()I
.end method

.method public abstract getVolume()F
.end method

.method public abstract isBuffering()Z
.end method

.method public abstract isLiveStream()Z
.end method

.method public abstract moveQueueItemWithId(JJI)V
.end method

.method public abstract pause()V
.end method

.method public abstract play()V
.end method

.method public abstract populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
.end method

.method public abstract populatePlayActivityEventForQueueId(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;J)V
.end method

.method public abstract prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
.end method

.method public abstract prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V
.end method

.method public abstract prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V
.end method

.method public abstract release()V
.end method

.method public abstract removeListener(Lcom/apple/android/music/playback/player/MediaPlayer$Listener;)V
.end method

.method public abstract removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
.end method

.method public abstract removeQueueItemWithId(J)V
.end method

.method public abstract restoreState(Z)V
.end method

.method public abstract retry()Z
.end method

.method public abstract seekToPosition(J)V
.end method

.method public abstract setContinuousPlaybackState(Z)V
.end method

.method public abstract setCrossFadeDuration(I)V
.end method

.method public abstract setCrossFadeState(I)V
.end method

.method public abstract setHttpConnectTimeout(I)V
.end method

.method public abstract setHttpReadTimeout(I)V
.end method

.method public abstract setItemPositionProvider(Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;)V
.end method

.method public abstract setMediaAssetCacheUpdateWhenReady()V
.end method

.method public abstract setPauseReason(I)V
.end method

.method public abstract setPlaybackIndex(I)V
.end method

.method public abstract setPlaybackIndexFromQueueId(J)Z
.end method

.method public abstract setQueueUpcomingItemsMaxCount(I)V
.end method

.method public abstract setRadioLikeState(I)V
.end method

.method public abstract setRepeatMode(I)V
.end method

.method public abstract setShuffleMode(I)V
.end method

.method public abstract setTimedTextOutputHandler(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V
.end method

.method public abstract setTimedTextTrackSelection(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V
.end method

.method public abstract setVideoOutputSurface(Landroid/view/Surface;)V
.end method

.method public abstract setVocalAttenuationLevel(F)V
.end method

.method public abstract setVocalAttenuationMode(I)V
.end method

.method public abstract setVolume(F)V
.end method

.method public abstract stop()V
.end method
