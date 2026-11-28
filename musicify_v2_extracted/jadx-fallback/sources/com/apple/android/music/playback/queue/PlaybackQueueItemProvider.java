package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlaybackQueueItemProvider extends java.io.Externalizable, android.os.Parcelable {

    /* JADX INFO: compiled from: MusicApp */
    public interface CancellationContext {
        void cancel();

        boolean isCanceled();

        void reset();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {

        /* JADX INFO: compiled from: MusicApp */
        public static final enum ItemsChangeType extends java.lang.Enum<com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType> {
            private static final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType[] $VALUES = null;
            public static final com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType ItemChangeAdd = null;
            public static final com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType ItemChangeMove = null;
            public static final com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType ItemChangeRemove = null;
            public static final com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType ItemChangeUpdate = null;

            private static /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType[] $values() {
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r0 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeAdd
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r1 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeRemove
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r2 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeMove
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r3 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeUpdate
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType[] r0 = new com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType[]{r0, r1, r2, r3}
                    return r0
            }

            static {
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r0 = new com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType
                    java.lang.String r1 = "ItemChangeAdd"
                    r2 = 0
                    r0.<init>(r1, r2)
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeAdd = r0
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r0 = new com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType
                    java.lang.String r1 = "ItemChangeRemove"
                    r2 = 1
                    r0.<init>(r1, r2)
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeRemove = r0
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r0 = new com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType
                    java.lang.String r1 = "ItemChangeMove"
                    r2 = 2
                    r0.<init>(r1, r2)
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeMove = r0
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r0 = new com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType
                    java.lang.String r1 = "ItemChangeUpdate"
                    r2 = 3
                    r0.<init>(r1, r2)
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeUpdate = r0
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType[] r0 = $values()
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.$VALUES = r0
                    return
            }

            private ItemsChangeType(java.lang.String r1, int r2) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    return
            }

            public static com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType> r0 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType r1 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType) r1
                    return r1
            }

            public static com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType[] values() {
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType[] r0 = com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider$Listener$ItemsChangeType[] r0 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType[]) r0
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class ProviderItemsUpdate {
            private final int postUpdateIndex;
            private final int preUpdateIndex;

            public ProviderItemsUpdate(int r1, int r2) {
                    r0 = this;
                    r0.<init>()
                    r0.preUpdateIndex = r1
                    r0.postUpdateIndex = r2
                    return
            }

            public int getPostUpdateIndex() {
                    r0 = this;
                    int r0 = r0.postUpdateIndex
                    return r0
            }

            public int getPreUpdateIndex() {
                    r0 = this;
                    int r0 = r0.preUpdateIndex
                    return r0
            }

            public java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "ProviderItemsUpdate(preUpdateIndex: "
                    r0.<init>(r1)
                    int r1 = r2.preUpdateIndex
                    r0.append(r1)
                    java.lang.String r1 = ", postUpdateIndex: "
                    r0.append(r1)
                    int r2 = r2.postUpdateIndex
                    java.lang.String r1 = ")"
                    java.lang.String r2 = G8.m.b(r2, r1, r0)
                    return r2
            }
        }

        void onProviderError(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, java.io.IOException r2);

        void onProviderItemMetadataChanged(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2);

        void onProviderItemsChanged(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ItemsChangeType r2, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener.ProviderItemsUpdate r3);

        void onProviderPrepared(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1);
    }

    boolean canAddToPlaybackQueue(int r1);

    boolean canSetRadioLikeStateForIndex(int r1);

    com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext cancellationContext();

    void didMoveItem(int r1);

    void didRemoveItem(int r1);

    java.lang.String getContainerArtworkToken();

    java.lang.String getContainerCloudLibraryUniversalId();

    java.lang.String getContainerHashId();

    long getContainerPersistentId();

    java.lang.String getContainerStoreId();

    java.lang.String getContainerTitle();

    int getContainerType();

    int getCurrentIndex();

    java.lang.String getFeatureName();

    int getGlobalShuffleMode();

    int getId();

    int getInsertionNotificationMode();

    com.apple.android.music.playback.model.PlayerMediaItem getItemAtIndex(int r1);

    int getItemCount();

    int getShuffleMode();

    int getStartItemIndex();

    boolean isCollaborative();

    boolean isDynamic();

    boolean isEditable();

    boolean isMirroringRemoteQueue();

    boolean isPartial();

    void populatePlayActivityEventForIndex(com.apple.android.music.playback.reporting.PlayActivityEventBuilder r1, int r2);

    void prepare(com.apple.android.music.playback.queue.PlaybackQueueManager r1, com.apple.android.music.playback.player.MediaPlayerContext r2, java.util.concurrent.ExecutorService r3, android.os.Handler r4, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener r5);

    void release(boolean r1);

    void setCancellationContext(com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r1);

    void setCurrentIndex(int r1);

    void setGlobalShuffleMode(int r1);

    void setId(int r1);

    void setRadioLikeStateForIndex(int r1, int r2);

    void setShuffleMode(int r1);

    void setStartItemIndex(int r1);

    void updatePlaybackMetadataForIndex(int r1, java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r2);
}
