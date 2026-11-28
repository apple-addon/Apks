package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaybackQueueUpdate {
    private boolean contentRestrictionsChanged;
    private boolean shuffleModeChanged;
    private final com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType updateType;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum UpdateType extends java.lang.Enum<com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType> {
        private static final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType[] $VALUES = null;
        public static final com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType ITEMS_ADDED = null;
        public static final com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType ITEMS_UPDATED = null;
        public static final com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType ITEM_AUDIO_QUALITY_CHANGED = null;
        public static final com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType ITEM_MOVED = null;
        public static final com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType ITEM_REMOVED = null;

        private static /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType[] $values() {
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEMS_UPDATED
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r1 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEMS_ADDED
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r2 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_MOVED
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r3 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_REMOVED
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r4 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_AUDIO_QUALITY_CHANGED
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType[] r0 = new com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = new com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType
                java.lang.String r1 = "ITEMS_UPDATED"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEMS_UPDATED = r0
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = new com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType
                java.lang.String r1 = "ITEMS_ADDED"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEMS_ADDED = r0
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = new com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType
                java.lang.String r1 = "ITEM_MOVED"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_MOVED = r0
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = new com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType
                java.lang.String r1 = "ITEM_REMOVED"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_REMOVED = r0
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = new com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType
                java.lang.String r1 = "ITEM_AUDIO_QUALITY_CHANGED"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_AUDIO_QUALITY_CHANGED = r0
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType[] r0 = $values()
                com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.$VALUES = r0
                return
        }

        private UpdateType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType> r0 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r1 = (com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType) r1
                return r1
        }

        public static com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType[] values() {
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType[] r0 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType[] r0 = (com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType[]) r0
                return r0
        }
    }

    public PlaybackQueueUpdate() {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEMS_UPDATED
            r1.<init>(r0)
            return
    }

    public PlaybackQueueUpdate(com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType r1) {
            r0 = this;
            r0.<init>()
            r0.updateType = r1
            r1 = 0
            r0.shuffleModeChanged = r1
            r0.contentRestrictionsChanged = r1
            return
    }

    public int getInsertionType() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isShuffleModeChanged() {
            r0 = this;
            boolean r0 = r0.shuffleModeChanged
            return r0
    }

    public void setShuffleModeChanged(boolean r1) {
            r0 = this;
            r0.shuffleModeChanged = r1
            return
    }

    public com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType updateType() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = r0.updateType
            return r0
    }
}
