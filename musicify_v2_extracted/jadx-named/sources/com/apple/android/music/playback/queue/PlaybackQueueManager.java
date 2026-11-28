package com.apple.android.music.playback.queue;

import android.database.sqlite.SQLiteDatabase;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.reporting.PlayActivityEventBuilder;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlaybackQueueManager {
    public static final long QUEUE_ID_UNSET = -1;

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onPlaybackModeChange(PlaybackQueueManager playbackQueueManager, PlaybackModeContainer playbackModeContainer);

        void onPlaybackQueueChanged(PlaybackQueueManager playbackQueueManager, int i10);

        void onPlaybackQueueError(PlaybackQueueManager playbackQueueManager, Exception exc);

        void onPlaybackQueueItemMetadataChanged(PlaybackQueueManager playbackQueueManager, PlayerQueueItem playerQueueItem);

        void onPlaybackQueueItemProviderError(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider playbackQueueItemProvider, Exception exc);

        void onPlaybackQueueItemsAdded(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemsAdded playbackQueueItemsAdded);

        void onPlaybackQueueTimelineInvalidated(PlaybackQueueManager playbackQueueManager);

        void onPlaybackQueueUpdated(PlaybackQueueManager playbackQueueManager, PlaybackQueueUpdate playbackQueueUpdate);

        void onPlaybackRepeatModeChanged(PlaybackQueueManager playbackQueueManager, int i10);

        void onPlaybackShuffleModeChanged(PlaybackQueueManager playbackQueueManager, int i10);

        void onReadyToAddContinuousProvider(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider.CancellationContext cancellationContext);
    }

    void addItems(PlaybackQueueItemProvider playbackQueueItemProvider, int i10);

    void addListener(Listener listener);

    boolean canAddItems(int i10);

    boolean canEdit();

    boolean canSetContinuousPlaybackMode();

    boolean canSetRadioLikeStateForIndex(int i10);

    boolean canSetRepeatMode();

    boolean canSetShuffleMode();

    int clampItemIndex(int i10);

    void clearQueueSection();

    List<PlayerQueueItem> getAllItems();

    String getContainerArtworkToken();

    String getContainerCloudLibraryUniversalId(int i10);

    String getContainerHashIdAtIndex(int i10);

    int getContainerIndexAtIndex(int i10);

    long getContainerPersistentIdAtIndex(int i10);

    String getContainerStoreIdAtIndex(int i10);

    int getContainerTypeAtIndex(int i10);

    int getContinuousPlaybackMode();

    int getCurrentIndex();

    String getFeatureNameAtIndex(int i10);

    long getIdAtIndex(int i10);

    PlayerQueueItem getItemAtIndex(int i10);

    int getItemCount();

    SQLiteDatabase getItemProviderWritableDatabase();

    int getLastInsertionType();

    String getPAFLastAutoPlaySeededId();

    boolean getQueueHasMultipleContainers();

    UUID getQueueUUID();

    int getRepeatMode();

    int getRepeatableItemCount();

    int getShuffleMode();

    String getSourceContainerTitle();

    int getStartIndex();

    List<PlayerQueueItem> getUpcomingItems();

    int indexOfId(long j10);

    boolean isItemAtIndexPlayable(int i10);

    void moveItemWithId(long j10, long j11, int i10);

    int nextItemIndexForIndex(int i10);

    int nextPlaybackIndexForIndex(int i10);

    void populatePlayActivityEventForIndex(PlayActivityEventBuilder playActivityEventBuilder, int i10);

    int previousItemIndexForIndex(int i10);

    int previousPlaybackIndexForIndex(int i10);

    void release();

    void removeItemWithId(long j10);

    void removeListener(Listener listener);

    void removeProvider(PlaybackQueueItemProvider playbackQueueItemProvider);

    void restoreState();

    void setContinuousPlaybackState(boolean z10);

    void setCurrentIndex(int i10);

    void setRadioLikeStateForIndex(int i10, int i11);

    void setRepeatMode(int i10);

    void setShuffleMode(int i10);

    void setShuffleMode(int i10, boolean z10);

    void setUpcomingItemsMaxCount(int i10);

    int timelineIndexOfId(long j10);
}
