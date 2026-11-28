package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackQueueReplaceException extends java.lang.RuntimeException {
    private final com.apple.android.music.playback.queue.PlaybackQueueItemProvider queueItemProvider;
    private final int remainingItemCount;

    public PlaybackQueueReplaceException(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.queueItemProvider = r1
            r0.remainingItemCount = r2
            return
    }

    public com.apple.android.music.playback.queue.PlaybackQueueItemProvider getQueueItemProvider() {
            r0 = this;
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.queueItemProvider
            return r0
    }

    public int getRemainingItemCount() {
            r0 = this;
            int r0 = r0.remainingItemCount
            return r0
    }
}
