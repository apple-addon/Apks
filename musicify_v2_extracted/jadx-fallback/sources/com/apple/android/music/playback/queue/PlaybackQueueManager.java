package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlaybackQueueManager {
    public static final long QUEUE_ID_UNSET = -1;

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onPlaybackModeChange(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2);

        void onPlaybackQueueChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, int r2);

        void onPlaybackQueueError(com.apple.android.music.playback.queue.PlaybackQueueManager r1, java.lang.Exception r2);

        void onPlaybackQueueItemMetadataChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.model.PlayerQueueItem r2);

        void onPlaybackQueueItemProviderError(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, java.lang.Exception r3);

        void onPlaybackQueueItemsAdded(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2);

        void onPlaybackQueueTimelineInvalidated(com.apple.android.music.playback.queue.PlaybackQueueManager r1);

        void onPlaybackQueueUpdated(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueUpdate r2);

        void onPlaybackRepeatModeChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, int r2);

        void onPlaybackShuffleModeChanged(com.apple.android.music.playback.queue.PlaybackQueueManager r1, int r2);

        void onReadyToAddContinuousProvider(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r2);
    }

    void addItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2);

    void addListener(com.apple.android.music.playback.queue.PlaybackQueueManager.Listener r1);

    boolean canAddItems(int r1);

    boolean canEdit();

    boolean canSetContinuousPlaybackMode();

    boolean canSetRadioLikeStateForIndex(int r1);

    boolean canSetRepeatMode();

    boolean canSetShuffleMode();

    int clampItemIndex(int r1);

    void clearQueueSection();

    java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getAllItems();

    java.lang.String getContainerArtworkToken();

    java.lang.String getContainerCloudLibraryUniversalId(int r1);

    java.lang.String getContainerHashIdAtIndex(int r1);

    int getContainerIndexAtIndex(int r1);

    long getContainerPersistentIdAtIndex(int r1);

    java.lang.String getContainerStoreIdAtIndex(int r1);

    int getContainerTypeAtIndex(int r1);

    int getContinuousPlaybackMode();

    int getCurrentIndex();

    java.lang.String getFeatureNameAtIndex(int r1);

    long getIdAtIndex(int r1);

    com.apple.android.music.playback.model.PlayerQueueItem getItemAtIndex(int r1);

    int getItemCount();

    android.database.sqlite.SQLiteDatabase getItemProviderWritableDatabase();

    int getLastInsertionType();

    java.lang.String getPAFLastAutoPlaySeededId();

    boolean getQueueHasMultipleContainers();

    java.util.UUID getQueueUUID();

    int getRepeatMode();

    int getRepeatableItemCount();

    int getShuffleMode();

    java.lang.String getSourceContainerTitle();

    int getStartIndex();

    java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getUpcomingItems();

    int indexOfId(long r1);

    boolean isItemAtIndexPlayable(int r1);

    void moveItemWithId(long r1, long r3, int r5);

    int nextItemIndexForIndex(int r1);

    int nextPlaybackIndexForIndex(int r1);

    void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r1, int r2);

    int previousItemIndexForIndex(int r1);

    int previousPlaybackIndexForIndex(int r1);

    void release();

    void removeItemWithId(long r1);

    void removeListener(com.apple.android.music.playback.queue.PlaybackQueueManager.Listener r1);

    void removeProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1);

    void restoreState();

    void setContinuousPlaybackState(boolean r1);

    void setCurrentIndex(int r1);

    void setRadioLikeStateForIndex(int r1, int r2);

    void setRepeatMode(int r1);

    void setShuffleMode(int r1);

    void setShuffleMode(int r1, boolean r2);

    void setUpcomingItemsMaxCount(int r1);

    int timelineIndexOfId(long r1);
}
