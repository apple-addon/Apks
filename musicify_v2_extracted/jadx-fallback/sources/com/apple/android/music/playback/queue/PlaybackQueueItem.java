package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaybackQueueItem implements com.apple.android.music.playback.model.PlayerQueueItem {
    private final boolean isInQueueSection;
    private final com.apple.android.music.playback.model.PlayerMediaItem item;
    private final long queueId;

    public PlaybackQueueItem(com.apple.android.music.playback.model.PlayerMediaItem r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.item = r1
            r0.queueId = r2
            r1 = 0
            r0.isInQueueSection = r1
            return
    }

    public PlaybackQueueItem(com.apple.android.music.playback.model.PlayerMediaItem r1, long r2, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.item = r1
            r0.queueId = r2
            r0.isInQueueSection = r4
            return
    }

    @Override // com.apple.android.music.playback.model.PlayerQueueItem
    public com.apple.android.music.playback.model.PlayerMediaItem getItem() {
            r0 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.item
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerQueueItem
    public long getPlaybackQueueId() {
            r2 = this;
            long r0 = r2.queueId
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerQueueItem
    public boolean isInQueueSection() {
            r0 = this;
            boolean r0 = r0.isInQueueSection
            return r0
    }
}
