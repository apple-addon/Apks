package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaybackQueueItemsAdded extends com.apple.android.music.playback.queue.PlaybackQueueUpdate {
    private final int containerType;
    private final int index;
    private final int insertionNotificationMode;
    private final int insertionType;
    private final int itemType;
    private final int numOfItems;

    /* JADX INFO: compiled from: MusicApp */
    public static class Builder {
        private int containerType;
        private int index;
        private int insertionNotificationMode;
        private int insertionType;
        private int itemType;
        private int numOfItems;

        public Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.insertionType = r0
                r1.containerType = r0
                r1.itemType = r0
                r0 = -1
                r1.index = r0
                r1.numOfItems = r0
                r0 = 2
                r1.insertionNotificationMode = r0
                return
        }

        public static /* bridge */ /* synthetic */ int a(com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder r0) {
                int r0 = r0.containerType
                return r0
        }

        public static /* bridge */ /* synthetic */ int b(com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder r0) {
                int r0 = r0.index
                return r0
        }

        public static /* bridge */ /* synthetic */ int c(com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder r0) {
                int r0 = r0.insertionNotificationMode
                return r0
        }

        public static /* bridge */ /* synthetic */ int d(com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder r0) {
                int r0 = r0.insertionType
                return r0
        }

        public static /* bridge */ /* synthetic */ int e(com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder r0) {
                int r0 = r0.itemType
                return r0
        }

        public static /* bridge */ /* synthetic */ int f(com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder r0) {
                int r0 = r0.numOfItems
                return r0
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemsAdded build() {
                r1 = this;
                com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r0 = new com.apple.android.music.playback.queue.PlaybackQueueItemsAdded
                r0.<init>(r1)
                return r0
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder setContainerType(int r1) {
                r0 = this;
                r0.containerType = r1
                return r0
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder setIndex(int r1) {
                r0 = this;
                r0.index = r1
                return r0
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder setInsertionNotificationMode(int r1) {
                r0 = this;
                r0.insertionNotificationMode = r1
                return r0
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder setInsertionType(int r1) {
                r0 = this;
                r0.insertionType = r1
                return r0
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder setItemType(int r1) {
                r0 = this;
                r0.itemType = r1
                return r0
        }

        public com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder setNumOfItems(int r1) {
                r0 = this;
                r0.numOfItems = r1
                return r0
        }
    }

    public PlaybackQueueItemsAdded(com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder r2) {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEMS_ADDED
            r1.<init>(r0)
            int r0 = com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder.d(r2)
            r1.insertionType = r0
            int r0 = com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder.a(r2)
            r1.containerType = r0
            int r0 = com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder.e(r2)
            r1.itemType = r0
            int r0 = com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder.b(r2)
            r1.index = r0
            int r0 = com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder.f(r2)
            r1.numOfItems = r0
            int r2 = com.apple.android.music.playback.queue.PlaybackQueueItemsAdded.Builder.c(r2)
            r1.insertionNotificationMode = r2
            return
    }

    public int getContainerType() {
            r0 = this;
            int r0 = r0.containerType
            return r0
    }

    public int getIndex() {
            r0 = this;
            int r0 = r0.index
            return r0
    }

    public int getInsertionNotificationMode() {
            r0 = this;
            int r0 = r0.insertionNotificationMode
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueUpdate
    public int getInsertionType() {
            r0 = this;
            int r0 = r0.insertionType
            return r0
    }

    public int getItemType() {
            r0 = this;
            int r0 = r0.itemType
            return r0
    }

    public int getNumOfItems() {
            r0 = this;
            int r0 = r0.numOfItems
            return r0
    }
}
