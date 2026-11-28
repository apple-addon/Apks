package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ChunkIndex implements com.google.android.exoplayer2.extractor.SeekMap {
    private final long durationUs;
    public final long[] durationsUs;
    public final int length;
    public final long[] offsets;
    public final int[] sizes;
    public final long[] timesUs;

    public ChunkIndex(int[] r3, long[] r4, long[] r5, long[] r6) {
            r2 = this;
            r2.<init>()
            r2.sizes = r3
            r2.offsets = r4
            r2.durationsUs = r5
            r2.timesUs = r6
            int r3 = r3.length
            r2.length = r3
            if (r3 <= 0) goto L1c
            int r4 = r3 + (-1)
            r4 = r5[r4]
            int r3 = r3 + (-1)
            r0 = r6[r3]
            long r4 = r4 + r0
            r2.durationUs = r4
            return
        L1c:
            r3 = 0
            r2.durationUs = r3
            return
    }

    public int getChunkIndex(long r2) {
            r1 = this;
            long[] r1 = r1.timesUs
            r0 = 1
            int r1 = com.google.android.exoplayer2.util.Util.binarySearchFloor(r1, r2, r0, r0)
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
            r2 = this;
            long r0 = r2.durationUs
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public com.google.android.exoplayer2.extractor.SeekMap.SeekPoints getSeekPoints(long r7) {
            r6 = this;
            int r0 = r6.getChunkIndex(r7)
            com.google.android.exoplayer2.extractor.SeekPoint r1 = new com.google.android.exoplayer2.extractor.SeekPoint
            long[] r2 = r6.timesUs
            r2 = r2[r0]
            long[] r4 = r6.offsets
            r4 = r4[r0]
            r1.<init>(r2, r4)
            long r2 = r1.timeUs
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 >= 0) goto L33
            int r7 = r6.length
            int r7 = r7 + (-1)
            if (r0 != r7) goto L1e
            goto L33
        L1e:
            com.google.android.exoplayer2.extractor.SeekPoint r7 = new com.google.android.exoplayer2.extractor.SeekPoint
            long[] r8 = r6.timesUs
            int r0 = r0 + 1
            r2 = r8[r0]
            long[] r6 = r6.offsets
            r4 = r6[r0]
            r7.<init>(r2, r4)
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r6 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            r6.<init>(r1, r7)
            return r6
        L33:
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r6 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            r6.<init>(r1)
            return r6
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
            r0 = this;
            r0 = 1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ChunkIndex(length="
            r0.<init>(r1)
            int r1 = r2.length
            r0.append(r1)
            java.lang.String r1 = ", sizes="
            r0.append(r1)
            int[] r1 = r2.sizes
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", offsets="
            r0.append(r1)
            long[] r1 = r2.offsets
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", timeUs="
            r0.append(r1)
            long[] r1 = r2.timesUs
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", durationsUs="
            r0.append(r1)
            long[] r2 = r2.durationsUs
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
