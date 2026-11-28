package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FlacSeekTableSeekMap implements com.google.android.exoplayer2.extractor.SeekMap {
    private final long firstFrameOffset;
    private final com.google.android.exoplayer2.util.FlacStreamMetadata flacStreamMetadata;

    public FlacSeekTableSeekMap(com.google.android.exoplayer2.util.FlacStreamMetadata r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.flacStreamMetadata = r1
            r0.firstFrameOffset = r2
            return
    }

    private com.google.android.exoplayer2.extractor.SeekPoint getSeekPoint(long r3, long r5) {
            r2 = this;
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r0
            com.google.android.exoplayer2.util.FlacStreamMetadata r0 = r2.flacStreamMetadata
            int r0 = r0.sampleRate
            long r0 = (long) r0
            long r3 = r3 / r0
            long r0 = r2.firstFrameOffset
            long r0 = r0 + r5
            com.google.android.exoplayer2.extractor.SeekPoint r2 = new com.google.android.exoplayer2.extractor.SeekPoint
            r2.<init>(r3, r0)
            return r2
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
            r2 = this;
            com.google.android.exoplayer2.util.FlacStreamMetadata r2 = r2.flacStreamMetadata
            long r0 = r2.getDurationUs()
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public com.google.android.exoplayer2.extractor.SeekMap.SeekPoints getSeekPoints(long r10) {
            r9 = this;
            com.google.android.exoplayer2.util.FlacStreamMetadata r0 = r9.flacStreamMetadata
            com.google.android.exoplayer2.util.FlacStreamMetadata$SeekTable r0 = r0.seekTable
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.util.FlacStreamMetadata r0 = r9.flacStreamMetadata
            com.google.android.exoplayer2.util.FlacStreamMetadata$SeekTable r1 = r0.seekTable
            long[] r2 = r1.pointSampleNumbers
            long[] r1 = r1.pointOffsets
            long r3 = r0.getSampleNumber(r10)
            r0 = 0
            r5 = 1
            int r0 = com.google.android.exoplayer2.util.Util.binarySearchFloor(r2, r3, r5, r0)
            r3 = 0
            r6 = -1
            if (r0 != r6) goto L20
            r7 = r3
            goto L22
        L20:
            r7 = r2[r0]
        L22:
            if (r0 != r6) goto L25
            goto L27
        L25:
            r3 = r1[r0]
        L27:
            com.google.android.exoplayer2.extractor.SeekPoint r3 = r9.getSeekPoint(r7, r3)
            long r6 = r3.timeUs
            int r10 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r10 == 0) goto L45
            int r10 = r2.length
            int r10 = r10 - r5
            if (r0 != r10) goto L36
            goto L45
        L36:
            int r0 = r0 + r5
            r10 = r2[r0]
            r0 = r1[r0]
            com.google.android.exoplayer2.extractor.SeekPoint r9 = r9.getSeekPoint(r10, r0)
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r10 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            r10.<init>(r3, r9)
            return r10
        L45:
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r9 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            r9.<init>(r3)
            return r9
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
            r0 = this;
            r0 = 1
            return r0
    }
}
