package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaybackQueueItemMoved extends PlaybackQueueUpdate {
    private final int fromIndex;
    private final int toIndex;

    public PlaybackQueueItemMoved(int i10, int i11) {
        super(PlaybackQueueUpdate.UpdateType.ITEM_MOVED);
        this.fromIndex = i10;
        this.toIndex = i11;
    }

    public int getFromIndex() {
        return this.fromIndex;
    }

    public int getToIndex() {
        return this.toIndex;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueUpdate
    public PlaybackQueueUpdate.UpdateType updateType() {
        return PlaybackQueueUpdate.UpdateType.ITEM_MOVED;
    }
}
