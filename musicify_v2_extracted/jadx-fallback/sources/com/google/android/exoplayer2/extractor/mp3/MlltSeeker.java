package com.google.android.exoplayer2.extractor.mp3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class MlltSeeker implements com.google.android.exoplayer2.extractor.mp3.Seeker {
    private final long durationUs;
    private final long[] referencePositions;
    private final long[] referenceTimesMs;

    private MlltSeeker(long[] r1, long[] r2) {
            r0 = this;
            r0.<init>()
            r0.referencePositions = r1
            r0.referenceTimesMs = r2
            int r1 = r2.length
            int r1 = r1 + (-1)
            r1 = r2[r1]
            long r1 = com.google.android.exoplayer2.C.msToUs(r1)
            r0.durationUs = r1
            return
    }

    public static com.google.android.exoplayer2.extractor.mp3.MlltSeeker create(long r9, com.google.android.exoplayer2.metadata.id3.MlltFrame r11) {
            int[] r0 = r11.bytesDeviations
            int r0 = r0.length
            int r1 = r0 + 1
            long[] r2 = new long[r1]
            long[] r1 = new long[r1]
            r3 = 0
            r2[r3] = r9
            r4 = 0
            r1[r3] = r4
            r3 = 1
        L11:
            if (r3 > r0) goto L2e
            int r6 = r11.bytesBetweenReference
            int[] r7 = r11.bytesDeviations
            int r8 = r3 + (-1)
            r7 = r7[r8]
            int r6 = r6 + r7
            long r6 = (long) r6
            long r9 = r9 + r6
            int r6 = r11.millisecondsBetweenReference
            int[] r7 = r11.millisecondsDeviations
            r7 = r7[r8]
            int r6 = r6 + r7
            long r6 = (long) r6
            long r4 = r4 + r6
            r2[r3] = r9
            r1[r3] = r4
            int r3 = r3 + 1
            goto L11
        L2e:
            com.google.android.exoplayer2.extractor.mp3.MlltSeeker r9 = new com.google.android.exoplayer2.extractor.mp3.MlltSeeker
            r9.<init>(r2, r1)
            return r9
    }

    private static android.util.Pair<java.lang.Long, java.lang.Long> linearlyInterpolate(long r10, long[] r12, long[] r13) {
            r0 = 1
            int r1 = com.google.android.exoplayer2.util.Util.binarySearchFloor(r12, r10, r0, r0)
            r2 = r12[r1]
            r4 = r13[r1]
            int r1 = r1 + r0
            int r0 = r12.length
            if (r1 != r0) goto L1a
            java.lang.Long r10 = java.lang.Long.valueOf(r2)
            java.lang.Long r11 = java.lang.Long.valueOf(r4)
            android.util.Pair r10 = android.util.Pair.create(r10, r11)
            return r10
        L1a:
            r6 = r12[r1]
            r12 = r13[r1]
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L25
            r0 = 0
            goto L2b
        L25:
            double r0 = (double) r10
            double r8 = (double) r2
            double r0 = r0 - r8
            long r6 = r6 - r2
            double r2 = (double) r6
            double r0 = r0 / r2
        L2b:
            long r12 = r12 - r4
            double r12 = (double) r12
            double r0 = r0 * r12
            long r12 = (long) r0
            long r12 = r12 + r4
            java.lang.Long r10 = java.lang.Long.valueOf(r10)
            java.lang.Long r11 = java.lang.Long.valueOf(r12)
            android.util.Pair r10 = android.util.Pair.create(r10, r11)
            return r10
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getDataEndPosition() {
            r2 = this;
            r0 = -1
            return r0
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
            r2 = 0
            long r4 = r6.durationUs
            r0 = r7
            long r7 = com.google.android.exoplayer2.util.Util.constrainValue(r0, r2, r4)
            long r7 = com.google.android.exoplayer2.C.usToMs(r7)
            long[] r0 = r6.referenceTimesMs
            long[] r6 = r6.referencePositions
            android.util.Pair r6 = linearlyInterpolate(r7, r0, r6)
            java.lang.Object r7 = r6.first
            java.lang.Long r7 = (java.lang.Long) r7
            long r7 = r7.longValue()
            long r7 = com.google.android.exoplayer2.C.msToUs(r7)
            java.lang.Object r6 = r6.second
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r6 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            com.google.android.exoplayer2.extractor.SeekPoint r2 = new com.google.android.exoplayer2.extractor.SeekPoint
            r2.<init>(r7, r0)
            r6.<init>(r2)
            return r6
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long r2) {
            r1 = this;
            long[] r0 = r1.referencePositions
            long[] r1 = r1.referenceTimesMs
            android.util.Pair r1 = linearlyInterpolate(r2, r0, r1)
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            long r1 = com.google.android.exoplayer2.C.msToUs(r1)
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
            r0 = this;
            r0 = 1
            return r0
    }
}
