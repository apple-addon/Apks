package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface PlayerQueueItem {
    com.apple.android.music.playback.model.PlayerMediaItem getItem();

    long getPlaybackQueueId();

    boolean isInQueueSection();
}
