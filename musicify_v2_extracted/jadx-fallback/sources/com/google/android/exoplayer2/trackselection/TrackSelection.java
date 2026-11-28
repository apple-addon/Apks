package com.google.android.exoplayer2.trackselection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface TrackSelection {

    /* JADX INFO: compiled from: MusicApp */
    public static final class Definition {
        public final java.lang.Object data;
        public final com.google.android.exoplayer2.source.TrackGroup group;
        public final int reason;
        public final int[] tracks;

        public Definition(com.google.android.exoplayer2.source.TrackGroup r3, int... r4) {
                r2 = this;
                r0 = 0
                r1 = 0
                r2.<init>(r3, r4, r0, r1)
                return
        }

        public Definition(com.google.android.exoplayer2.source.TrackGroup r1, int[] r2, int r3, java.lang.Object r4) {
                r0 = this;
                r0.<init>()
                r0.group = r1
                r0.tracks = r2
                r0.reason = r3
                r0.data = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Factory {
        com.google.android.exoplayer2.trackselection.TrackSelection[] createTrackSelections(com.google.android.exoplayer2.trackselection.TrackSelection.Definition[] r1, com.google.android.exoplayer2.upstream.BandwidthMeter r2);
    }

    boolean blacklist(int r1, long r2);

    void disable();

    void enable();

    int evaluateQueueSize(long r1, java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r3);

    com.google.android.exoplayer2.Format getFormat(int r1);

    int getIndexInTrackGroup(int r1);

    com.google.android.exoplayer2.Format getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    java.lang.Object getSelectionData();

    int getSelectionReason();

    com.google.android.exoplayer2.source.TrackGroup getTrackGroup();

    int indexOf(int r1);

    int indexOf(com.google.android.exoplayer2.Format r1);

    int length();

    default void onDiscontinuity() {
            r0 = this;
            return
    }

    void onPlaybackSpeed(float r1);

    void updateSelectedTrack(long r1, long r3, long r5, java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r7, com.google.android.exoplayer2.source.chunk.MediaChunkIterator[] r8, long r9);
}
