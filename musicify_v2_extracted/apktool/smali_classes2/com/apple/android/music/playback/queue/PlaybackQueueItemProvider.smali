.class public interface abstract Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Externalizable;
.implements Landroid/os/Parcelable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;,
        Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;
    }
.end annotation


# virtual methods
.method public abstract canAddToPlaybackQueue(I)Z
.end method

.method public abstract canSetRadioLikeStateForIndex(I)Z
.end method

.method public abstract cancellationContext()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;
.end method

.method public abstract didMoveItem(I)V
.end method

.method public abstract didRemoveItem(I)V
.end method

.method public abstract getContainerArtworkToken()Ljava/lang/String;
.end method

.method public abstract getContainerCloudLibraryUniversalId()Ljava/lang/String;
.end method

.method public abstract getContainerHashId()Ljava/lang/String;
.end method

.method public abstract getContainerPersistentId()J
.end method

.method public abstract getContainerStoreId()Ljava/lang/String;
.end method

.method public abstract getContainerTitle()Ljava/lang/String;
.end method

.method public abstract getContainerType()I
.end method

.method public abstract getCurrentIndex()I
.end method

.method public abstract getFeatureName()Ljava/lang/String;
.end method

.method public abstract getGlobalShuffleMode()I
.end method

.method public abstract getId()I
.end method

.method public abstract getInsertionNotificationMode()I
.end method

.method public abstract getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;
.end method

.method public abstract getItemCount()I
.end method

.method public abstract getShuffleMode()I
.end method

.method public abstract getStartItemIndex()I
.end method

.method public abstract isCollaborative()Z
.end method

.method public abstract isDynamic()Z
.end method

.method public abstract isEditable()Z
.end method

.method public abstract isMirroringRemoteQueue()Z
.end method

.method public abstract isPartial()Z
.end method

.method public abstract populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
.end method

.method public abstract prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/util/concurrent/ExecutorService;Landroid/os/Handler;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;)V
.end method

.method public abstract release(Z)V
.end method

.method public abstract setCancellationContext(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
.end method

.method public abstract setCurrentIndex(I)V
.end method

.method public abstract setGlobalShuffleMode(I)V
.end method

.method public abstract setId(I)V
.end method

.method public abstract setRadioLikeStateForIndex(II)V
.end method

.method public abstract setShuffleMode(I)V
.end method

.method public abstract setStartItemIndex(I)V
.end method

.method public abstract updatePlaybackMetadataForIndex(ILjava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)V"
        }
    .end annotation
.end method
