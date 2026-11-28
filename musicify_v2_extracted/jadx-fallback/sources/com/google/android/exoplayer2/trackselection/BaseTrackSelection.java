package com.google.android.exoplayer2.trackselection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseTrackSelection implements com.google.android.exoplayer2.trackselection.TrackSelection {
    private final long[] blacklistUntilTimes;
    private final com.google.android.exoplayer2.Format[] formats;
    protected final com.google.android.exoplayer2.source.TrackGroup group;
    private int hashCode;
    protected final int length;
    protected final int[] tracks;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.trackselection.BaseTrackSelection$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DecreasingBandwidthComparator implements java.util.Comparator<com.google.android.exoplayer2.Format> {
        private DecreasingBandwidthComparator() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ DecreasingBandwidthComparator(com.google.android.exoplayer2.trackselection.BaseTrackSelection.AnonymousClass1 r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(com.google.android.exoplayer2.Format r1, com.google.android.exoplayer2.Format r2) {
                r0 = this;
                int r0 = r2.bitrate
                int r1 = r1.bitrate
                int r0 = r0 - r1
                return r0
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.google.android.exoplayer2.Format r1, com.google.android.exoplayer2.Format r2) {
                r0 = this;
                com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
                com.google.android.exoplayer2.Format r2 = (com.google.android.exoplayer2.Format) r2
                int r0 = r0.compare2(r1, r2)
                return r0
        }
    }

    public BaseTrackSelection(com.google.android.exoplayer2.source.TrackGroup r5, int... r6) {
            r4 = this;
            r4.<init>()
            int r0 = r6.length
            r1 = 0
            if (r0 <= 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = r1
        La:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r5)
            com.google.android.exoplayer2.source.TrackGroup r0 = (com.google.android.exoplayer2.source.TrackGroup) r0
            r4.group = r0
            int r0 = r6.length
            r4.length = r0
            com.google.android.exoplayer2.Format[] r0 = new com.google.android.exoplayer2.Format[r0]
            r4.formats = r0
            r0 = r1
        L1d:
            int r2 = r6.length
            if (r0 >= r2) goto L2d
            com.google.android.exoplayer2.Format[] r2 = r4.formats
            r3 = r6[r0]
            com.google.android.exoplayer2.Format r3 = r5.getFormat(r3)
            r2[r0] = r3
            int r0 = r0 + 1
            goto L1d
        L2d:
            com.google.android.exoplayer2.Format[] r6 = r4.formats
            com.google.android.exoplayer2.trackselection.BaseTrackSelection$DecreasingBandwidthComparator r0 = new com.google.android.exoplayer2.trackselection.BaseTrackSelection$DecreasingBandwidthComparator
            r2 = 0
            r0.<init>(r2)
            java.util.Arrays.sort(r6, r0)
            int r6 = r4.length
            int[] r6 = new int[r6]
            r4.tracks = r6
        L3e:
            int r6 = r4.length
            if (r1 >= r6) goto L51
            int[] r6 = r4.tracks
            com.google.android.exoplayer2.Format[] r0 = r4.formats
            r0 = r0[r1]
            int r0 = r5.indexOf(r0)
            r6[r1] = r0
            int r1 = r1 + 1
            goto L3e
        L51:
            long[] r5 = new long[r6]
            r4.blacklistUntilTimes = r5
            return
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final boolean blacklist(int r10, long r11) {
            r9 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            boolean r2 = r9.isBlacklisted(r10, r0)
            r3 = 0
            r4 = r3
        La:
            int r5 = r9.length
            r6 = 1
            if (r4 >= r5) goto L1f
            if (r2 != 0) goto L1f
            if (r4 == r10) goto L1b
            boolean r2 = r9.isBlacklisted(r4, r0)
            if (r2 != 0) goto L1b
            r2 = r6
            goto L1c
        L1b:
            r2 = r3
        L1c:
            int r4 = r4 + 1
            goto La
        L1f:
            if (r2 != 0) goto L22
            return r3
        L22:
            long[] r9 = r9.blacklistUntilTimes
            r7 = r9[r10]
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2 = r11
            long r11 = com.google.android.exoplayer2.util.Util.addWithOverflowDefault(r0, r2, r4)
            long r11 = java.lang.Math.max(r7, r11)
            r9[r10] = r11
            return r6
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public void disable() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public void enable() {
            r0 = this;
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L25
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L12
            goto L25
        L12:
            com.google.android.exoplayer2.trackselection.BaseTrackSelection r5 = (com.google.android.exoplayer2.trackselection.BaseTrackSelection) r5
            com.google.android.exoplayer2.source.TrackGroup r2 = r4.group
            com.google.android.exoplayer2.source.TrackGroup r3 = r5.group
            if (r2 != r3) goto L25
            int[] r4 = r4.tracks
            int[] r5 = r5.tracks
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L25
            return r0
        L25:
            return r1
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public int evaluateQueueSize(long r1, java.util.List<? extends com.google.android.exoplayer2.source.chunk.MediaChunk> r3) {
            r0 = this;
            int r0 = r3.size()
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final com.google.android.exoplayer2.Format getFormat(int r1) {
            r0 = this;
            com.google.android.exoplayer2.Format[] r0 = r0.formats
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final int getIndexInTrackGroup(int r1) {
            r0 = this;
            int[] r0 = r0.tracks
            r0 = r0[r1]
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final com.google.android.exoplayer2.Format getSelectedFormat() {
            r1 = this;
            com.google.android.exoplayer2.Format[] r0 = r1.formats
            int r1 = r1.getSelectedIndex()
            r1 = r0[r1]
            return r1
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final int getSelectedIndexInTrackGroup() {
            r1 = this;
            int[] r0 = r1.tracks
            int r1 = r1.getSelectedIndex()
            r1 = r0[r1]
            return r1
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final com.google.android.exoplayer2.source.TrackGroup getTrackGroup() {
            r0 = this;
            com.google.android.exoplayer2.source.TrackGroup r0 = r0.group
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.hashCode
            if (r0 != 0) goto L15
            com.google.android.exoplayer2.source.TrackGroup r0 = r2.group
            int r0 = java.lang.System.identityHashCode(r0)
            int r0 = r0 * 31
            int[] r1 = r2.tracks
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            r2.hashCode = r1
        L15:
            int r2 = r2.hashCode
            return r2
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final int indexOf(int r3) {
            r2 = this;
            r0 = 0
        L1:
            int r1 = r2.length
            if (r0 >= r1) goto Lf
            int[] r1 = r2.tracks
            r1 = r1[r0]
            if (r1 != r3) goto Lc
            return r0
        Lc:
            int r0 = r0 + 1
            goto L1
        Lf:
            r2 = -1
            return r2
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final int indexOf(com.google.android.exoplayer2.Format r3) {
            r2 = this;
            r0 = 0
        L1:
            int r1 = r2.length
            if (r0 >= r1) goto Lf
            com.google.android.exoplayer2.Format[] r1 = r2.formats
            r1 = r1[r0]
            if (r1 != r3) goto Lc
            return r0
        Lc:
            int r0 = r0 + 1
            goto L1
        Lf:
            r2 = -1
            return r2
    }

    public final boolean isBlacklisted(int r1, long r2) {
            r0 = this;
            long[] r0 = r0.blacklistUntilTimes
            r0 = r0[r1]
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public final int length() {
            r0 = this;
            int[] r0 = r0.tracks
            int r0 = r0.length
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelection
    public void onPlaybackSpeed(float r1) {
            r0 = this;
            return
    }
}
