package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface LoadControl {
    com.google.android.exoplayer2.upstream.Allocator getAllocator();

    long getBackBufferDurationUs();

    void onPrepared();

    void onReleased();

    void onStopped();

    void onTracksSelected(com.google.android.exoplayer2.Renderer[] r1, com.google.android.exoplayer2.source.TrackGroupArray r2, com.google.android.exoplayer2.trackselection.TrackSelectionArray r3);

    boolean retainBackBufferFromKeyframe();

    default void setBufferAheadPeriods(int r1) {
            r0 = this;
            return
    }

    boolean shouldContinueLoading(long r1, float r3);

    boolean shouldPrepareNextPeriodForCaching(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, com.google.android.exoplayer2.source.MediaPeriod r2);

    boolean shouldStartPlayback(long r1, float r3, boolean r4);
}
