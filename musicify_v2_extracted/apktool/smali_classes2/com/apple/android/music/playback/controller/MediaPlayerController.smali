.class public interface abstract Lcom/apple/android/music/playback/controller/MediaPlayerController;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;
    }
.end annotation


# static fields
.field public static final DURATION_UNKNOWN:J = -0x1L

.field public static final INDEX_UNSET:I = -0x1

.field public static final POSITION_UNKNOWN:J = -0x1L


# virtual methods
.method public abstract addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V
.end method

.method public abstract addQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
.end method

.method public abstract canAddToQueueSection()Z
.end method

.method public abstract canAppendToPlaybackQueue()Z
.end method

.method public abstract canEditPlaybackQueue()Z
.end method

.method public abstract canPrependToPlaybackQueue()Z
.end method

.method public abstract canSeek()Z
.end method

.method public abstract canSetContinuousPlaybackMode()Z
.end method

.method public abstract canSetCrossFadeMode()Z
.end method

.method public abstract canSetRadioLikeState()Z
.end method

.method public abstract canSetRepeatMode()Z
.end method

.method public abstract canSetShuffleMode()Z
.end method

.method public abstract canSkipToNextItem()Z
.end method

.method public abstract canSkipToPreviousItem()Z
.end method

.method public abstract canSkipToQueueItem()Z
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

.method public abstract getAudioVariant()I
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

.method public abstract getCurrentPlaybackFormat()Lcom/apple/android/music/playback/player/PlaybackFormat;
.end method

.method public abstract getCurrentPosition()J
.end method

.method public abstract getDuration()J
.end method

.method public abstract getPlaybackQueueIndex()I
.end method

.method public abstract getPlaybackQueueItemCount()I
.end method

.method public abstract getPlaybackQueueRepeatableItemCount()I
.end method

.method public abstract getPlaybackRate()F
.end method

.method public abstract getPlaybackState()I
.end method

.method public abstract getPlaybackStoreConfiguration()Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;
.end method

.method public abstract getQueueHasMultipleContainers()Z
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

.method public abstract prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
.end method

.method public abstract prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZ)V
.end method

.method public abstract prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IZI)V
.end method

.method public abstract prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V
.end method

.method public abstract release()V
.end method

.method public abstract removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V
.end method

.method public abstract removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
.end method

.method public abstract removeQueueItemWithId(J)V
.end method

.method public abstract restoreState(ZZ)V
.end method

.method public abstract seekToPosition(J)V
.end method

.method public abstract setContinuousPlaybackState(Z)V
.end method

.method public abstract setCrossFadeDuration(I)V
.end method

.method public abstract setCrossFadeState(I)V
.end method

.method public abstract setItemPositionProvider(Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;)V
.end method

.method public abstract setMediaAssetCacheUpdateWhenReady()V
.end method

.method public abstract setPauseReason(I)V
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

.method public abstract setVolume(Ljava/lang/Float;)V
.end method

.method public abstract skipToNextItem()V
.end method

.method public abstract skipToPreviousItem()V
.end method

.method public abstract skipToQueueItemWithId(J)V
.end method

.method public abstract stop()V
.end method
