package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaybackQueueItemMoved extends com.apple.android.music.playback.queue.PlaybackQueueUpdate {
    private final int fromIndex;
    private final int toIndex;

    public PlaybackQueueItemMoved(int r2, int r3) {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_MOVED
            r1.<init>(r0)
            r1.fromIndex = r2
            r1.toIndex = r3
            return
    }

    public int getFromIndex() {
            r0 = this;
            int r0 = r0.fromIndex
            return r0
    }

    public int getToIndex() {
            r0 = this;
            int r0 = r0.toIndex
            return r0
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueUpdate
    public com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType updateType() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_MOVED
            return r0
    }
}
