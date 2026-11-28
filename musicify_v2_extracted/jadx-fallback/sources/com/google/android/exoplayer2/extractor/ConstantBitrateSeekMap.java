package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ConstantBitrateSeekMap implements com.google.android.exoplayer2.extractor.SeekMap {
    private final int bitrate;
    private final long dataSize;
    private final long durationUs;
    private final long firstFrameBytePosition;
    private final int frameSize;
    private final long inputLength;

    public ConstantBitrateSeekMap(long r3, long r5, int r7, int r8) {
            r2 = this;
            r2.<init>()
            r2.inputLength = r3
            r2.firstFrameBytePosition = r5
            r0 = -1
            if (r8 != r0) goto Lb
            r8 = 1
        Lb:
            r2.frameSize = r8
            r2.bitrate = r7
            r0 = -1
            int r8 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r8 != 0) goto L1f
            r2.dataSize = r0
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.durationUs = r3
            return
        L1f:
            long r0 = r3 - r5
            r2.dataSize = r0
            long r3 = getTimeUsAtPosition(r3, r5, r7)
            r2.durationUs = r3
            return
    }

    private long getFramePositionForTimeUs(long r10) {
            r9 = this;
            int r0 = r9.bitrate
            long r0 = (long) r0
            long r10 = r10 * r0
            r0 = 8000000(0x7a1200, double:3.952525E-317)
            long r10 = r10 / r0
            int r0 = r9.frameSize
            long r1 = (long) r0
            long r10 = r10 / r1
            long r1 = (long) r0
            long r3 = r10 * r1
            long r10 = r9.dataSize
            long r0 = (long) r0
            long r7 = r10 - r0
            r5 = 0
            long r10 = com.google.android.exoplayer2.util.Util.constrainValue(r3, r5, r7)
            long r0 = r9.firstFrameBytePosition
            long r0 = r0 + r10
            return r0
    }

    private static long getTimeUsAtPosition(long r2, long r4, int r6) {
            r0 = 0
            long r2 = r2 - r4
            long r2 = java.lang.Math.max(r0, r2)
            r4 = 8000000(0x7a1200, double:3.952525E-317)
            long r2 = r2 * r4
            long r4 = (long) r6
            long r2 = r2 / r4
            return r2
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
            r2 = this;
            long r0 = r2.durationUs
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public com.google.android.exoplayer2.extractor.SeekMap.SeekPoints getSeekPoints(long r8) {
            r7 = this;
            long r0 = r7.dataSize
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L17
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r8 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            com.google.android.exoplayer2.extractor.SeekPoint r9 = new com.google.android.exoplayer2.extractor.SeekPoint
            r0 = 0
            long r2 = r7.firstFrameBytePosition
            r9.<init>(r0, r2)
            r8.<init>(r9)
            return r8
        L17:
            long r0 = r7.getFramePositionForTimeUs(r8)
            long r2 = r7.getTimeUsAtPosition(r0)
            com.google.android.exoplayer2.extractor.SeekPoint r4 = new com.google.android.exoplayer2.extractor.SeekPoint
            r4.<init>(r2, r0)
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 >= 0) goto L44
            int r8 = r7.frameSize
            long r2 = (long) r8
            long r2 = r2 + r0
            long r5 = r7.inputLength
            int r9 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r9 < 0) goto L33
            goto L44
        L33:
            long r8 = (long) r8
            long r0 = r0 + r8
            long r7 = r7.getTimeUsAtPosition(r0)
            com.google.android.exoplayer2.extractor.SeekPoint r9 = new com.google.android.exoplayer2.extractor.SeekPoint
            r9.<init>(r7, r0)
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r7 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            r7.<init>(r4, r9)
            return r7
        L44:
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r7 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            r7.<init>(r4)
            return r7
    }

    public long getTimeUsAtPosition(long r3) {
            r2 = this;
            long r0 = r2.firstFrameBytePosition
            int r2 = r2.bitrate
            long r2 = getTimeUsAtPosition(r3, r0, r2)
            return r2
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
            r4 = this;
            long r0 = r4.dataSize
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto La
            r4 = 1
            return r4
        La:
            r4 = 0
            return r4
    }
}
