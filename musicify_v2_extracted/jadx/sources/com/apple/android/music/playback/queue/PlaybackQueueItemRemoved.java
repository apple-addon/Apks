package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaybackQueueItemRemoved extends PlaybackQueueUpdate {
    private int itemIndex;

    public PlaybackQueueItemRemoved(int i10) {
        super(PlaybackQueueUpdate.UpdateType.ITEM_REMOVED);
        this.itemIndex = i10;
    }

    public int getItemIndex() {
        return this.itemIndex;
    }
}
