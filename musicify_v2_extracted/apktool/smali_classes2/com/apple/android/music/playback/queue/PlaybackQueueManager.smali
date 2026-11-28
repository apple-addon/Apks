.class public interface abstract Lcom/apple/android/music/playback/queue/PlaybackQueueManager;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;
    }
.end annotation


# static fields
.field public static final QUEUE_ID_UNSET:J = -0x1L


# virtual methods
.method public abstract addItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V
.end method

.method public abstract addListener(Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;)V
.end method

.method public abstract canAddItems(I)Z
.end method

.method public abstract canEdit()Z
.end method

.method public abstract canSetContinuousPlaybackMode()Z
.end method

.method public abstract canSetRadioLikeStateForIndex(I)Z
.end method

.method public abstract canSetRepeatMode()Z
.end method

.method public abstract canSetShuffleMode()Z
.end method

.method public abstract clampItemIndex(I)I
.end method

.method public abstract clearQueueSection()V
.end method

.method public abstract getAllItems()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getContainerArtworkToken()Ljava/lang/String;
.end method

.method public abstract getContainerCloudLibraryUniversalId(I)Ljava/lang/String;
.end method

.method public abstract getContainerHashIdAtIndex(I)Ljava/lang/String;
.end method

.method public abstract getContainerIndexAtIndex(I)I
.end method

.method public abstract getContainerPersistentIdAtIndex(I)J
.end method

.method public abstract getContainerStoreIdAtIndex(I)Ljava/lang/String;
.end method

.method public abstract getContainerTypeAtIndex(I)I
.end method

.method public abstract getContinuousPlaybackMode()I
.end method

.method public abstract getCurrentIndex()I
.end method

.method public abstract getFeatureNameAtIndex(I)Ljava/lang/String;
.end method

.method public abstract getIdAtIndex(I)J
.end method

.method public abstract getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;
.end method

.method public abstract getItemCount()I
.end method

.method public abstract getItemProviderWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;
.end method

.method public abstract getLastInsertionType()I
.end method

.method public abstract getPAFLastAutoPlaySeededId()Ljava/lang/String;
.end method

.method public abstract getQueueHasMultipleContainers()Z
.end method

.method public abstract getQueueUUID()Ljava/util/UUID;
.end method

.method public abstract getRepeatMode()I
.end method

.method public abstract getRepeatableItemCount()I
.end method

.method public abstract getShuffleMode()I
.end method

.method public abstract getSourceContainerTitle()Ljava/lang/String;
.end method

.method public abstract getStartIndex()I
.end method

.method public abstract getUpcomingItems()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;"
        }
    .end annotation
.end method

.method public abstract indexOfId(J)I
.end method

.method public abstract isItemAtIndexPlayable(I)Z
.end method

.method public abstract moveItemWithId(JJI)V
.end method

.method public abstract nextItemIndexForIndex(I)I
.end method

.method public abstract nextPlaybackIndexForIndex(I)I
.end method

.method public abstract populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
.end method

.method public abstract previousItemIndexForIndex(I)I
.end method

.method public abstract previousPlaybackIndexForIndex(I)I
.end method

.method public abstract release()V
.end method

.method public abstract removeItemWithId(J)V
.end method

.method public abstract removeListener(Lcom/apple/android/music/playback/queue/PlaybackQueueManager$Listener;)V
.end method

.method public abstract removeProvider(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
.end method

.method public abstract restoreState()V
.end method

.method public abstract setContinuousPlaybackState(Z)V
.end method

.method public abstract setCurrentIndex(I)V
.end method

.method public abstract setRadioLikeStateForIndex(II)V
.end method

.method public abstract setRepeatMode(I)V
.end method

.method public abstract setShuffleMode(I)V
.end method

.method public abstract setShuffleMode(IZ)V
.end method

.method public abstract setUpcomingItemsMaxCount(I)V
.end method

.method public abstract timelineIndexOfId(J)I
.end method
