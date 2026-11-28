package com.google.android.exoplayer2.trackselection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FixedTrackSelection extends com.google.android.exoplayer2.trackselection.BaseTrackSelection {
    private final java.lang.Object data;
    private final int reason;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static final class Factory implements com.google.android.exoplayer2.trackselection.TrackSelection.Factory {
        private final java.lang.Object data;
        private final int reason;

        public Factory() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.reason = r0
                r0 = 0
                r1.data = r0
                return
        }

        public Factory(int r1, java.lang.Object r2) {
                r0 = this;
                r0.<init>()
                r0.reason = r1
                r0.data = r2
                return
        }

        public static /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelection a(com.google.android.exoplayer2.trackselection.FixedTrackSelection.Factory r0, com.google.android.exoplayer2.trackselection.TrackSelection.Definition r1) {
                com.google.android.exoplayer2.trackselection.TrackSelection r0 = r0.lambda$createTrackSelections$0(r1)
                return r0
        }

        private /* synthetic */ com.google.android.exoplayer2.trackselection.TrackSelection lambda$createTrackSelections$0(com.google.android.exoplayer2.trackselection.TrackSelection.Definition r4) {
                r3 = this;
                com.google.android.exoplayer2.trackselection.FixedTrackSelection r0 = new com.google.android.exoplayer2.trackselection.FixedTrackSelection
                com.google.android.exoplayer2.source.TrackGroup r1 = r4.group
                int[] r4 = r4.tracks
                r2 = 0
                r4 = r4[r2]
                int r2 = r3.reason
                java.lang.Object r3 = r3.data
                r0.<init>(r1, r4, r2, r3)
                return r0
        }

        @Override // com.google.android.exoplayer2.trackselection.TrackSelection.Factory
        public com.google.android.exoplayer2.trackselection.TrackSelection[] createTrackSelections(com.google.android.exoplayer2.trackselection.TrackSelection.Definition[] r1, com.google.android.exoplayer2.upstream.BandwidthMeter r2) {
                r0 = this;
                J4.P2 r2 = new J4.P2
                r2.<init>(r0)
                com.google.android.exoplayer2.trackselection.TrackSelection[] r0 = com.google.android.exoplayer2.trackselection.TrackSelectionUtil.createTrackSelectionsForDefinitions(r1, r2)
                return r0
        }
    }

    public FixedTrackSelection(com.google.android.exoplayer2.source.TrackGroup r3, int r4) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public FixedTrackSelection(com.google.android.exoplayer2.source.TrackGroup r1, int r2, int r3, java.lang.Object r4) {
            r0 = this;
            int[] r2 = new int[]{r2}
            r0.<init>(r1, r2)
            r0.reason = r3
            r0.data = r4
            return
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public int getSelectedIndex() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public java.lang.Object getSelectionData() {
            r0 = this;
            java.lang.Object r0 = r0.data
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public int getSelectionReason() {
            r0 = this;
            int r0 = r0.reason
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public void updateSelectedTrack(long r1, long r3, long r5, java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r7, com.google.android.exoplayer2.source.chunk.MediaChunkIterator[] r8, long r9) {
            r0 = this;
            return
    }
}
