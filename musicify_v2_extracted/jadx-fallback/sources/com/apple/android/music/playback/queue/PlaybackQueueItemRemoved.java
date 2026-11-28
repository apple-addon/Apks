package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaybackQueueItemRemoved extends com.apple.android.music.playback.queue.PlaybackQueueUpdate {
    private int itemIndex;

    public PlaybackQueueItemRemoved(int r2) {
            r1 = this;
            com.apple.android.music.playback.queue.PlaybackQueueUpdate$UpdateType r0 = com.apple.android.music.playback.queue.PlaybackQueueUpdate.UpdateType.ITEM_REMOVED
            r1.<init>(r0)
            r1.itemIndex = r2
            return
    }

    public int getItemIndex() {
            r0 = this;
            int r0 = r0.itemIndex
            return r0
    }
}
