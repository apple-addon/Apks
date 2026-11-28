package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaPeriodPrepareListener {
    void onMediaSourceUpstreamCreated(com.google.android.exoplayer2.source.MediaSource r1, com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller r2);

    void onPeriodPrepared(com.google.android.exoplayer2.source.MediaPeriod r1);

    void onPrepareError(java.io.IOException r1);
}
