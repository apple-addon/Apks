package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface CastLocalClient {
    boolean checkIsCurrentContentSupported(boolean r1);

    com.apple.android.music.playback.model.PlayerQueueItem getCurrentItem();

    com.apple.android.music.playback.queue.PlaybackQueueManager getPlaybackQueueManager();

    boolean isLiveStreaming();

    void notifyBuffering();

    void notifyCurrentItemChanged(int r1, int r2);

    void notifyError(int r1, java.lang.String r2);

    void notifyInitComplete();

    void notifyPlaybackStateChanged(int r1, int r2);

    void notifyPlaybackStatusUpdated();

    void notifyRequiresQueueOverwrite();

    void restoreFromRemoteQueue(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1);
}
