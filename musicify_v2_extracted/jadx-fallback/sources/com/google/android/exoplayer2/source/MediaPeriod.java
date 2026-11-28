package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface MediaPeriod extends com.google.android.exoplayer2.source.SequenceableLoader {

    /* JADX INFO: compiled from: MusicApp */
    public interface Callback extends com.google.android.exoplayer2.source.SequenceableLoader.Callback<com.google.android.exoplayer2.source.MediaPeriod> {
        void onPrepared(com.google.android.exoplayer2.source.MediaPeriod r1);
    }

    default boolean continueLoadNext() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    boolean continueLoading(long r1);

    void discardBuffer(long r1, boolean r3);

    long getAdjustedSeekPositionUs(long r1, com.google.android.exoplayer2.SeekParameters r3);

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    long getBufferedPositionUs();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    long getNextLoadPositionUs();

    default java.util.List<com.google.android.exoplayer2.offline.StreamKey> getStreamKeys(java.util.List<com.google.android.exoplayer2.trackselection.TrackSelection> r1) {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    boolean isLoading();

    boolean isReadingFromNetwork();

    void maybeThrowPrepareError() throws java.io.IOException;

    void prepare(com.google.android.exoplayer2.source.MediaPeriod.Callback r1, long r2);

    long readDiscontinuity();

    @Override // com.google.android.exoplayer2.source.SequenceableLoader
    void reevaluateBuffer(long r1);

    long seekToUs(long r1);

    long selectTracks(com.google.android.exoplayer2.trackselection.TrackSelection[] r1, boolean[] r2, com.google.android.exoplayer2.source.SampleStream[] r3, boolean[] r4, long r5);

    default void setCachePeriod(boolean r1) {
            r0 = this;
            return
    }
}
