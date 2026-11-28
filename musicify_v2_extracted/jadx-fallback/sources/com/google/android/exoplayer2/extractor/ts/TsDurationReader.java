package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class TsDurationReader {
    private static final int TIMESTAMP_SEARCH_BYTES = 112800;
    private long durationUs;
    private long firstPcrValue;
    private boolean isDurationRead;
    private boolean isFirstPcrValueRead;
    private boolean isLastPcrValueRead;
    private long lastPcrValue;
    private final com.google.android.exoplayer2.util.ParsableByteArray packetBuffer;
    private final com.google.android.exoplayer2.util.TimestampAdjuster pcrTimestampAdjuster;

    public TsDurationReader() {
            r3 = this;
            r3.<init>()
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = new com.google.android.exoplayer2.util.TimestampAdjuster
            r1 = 0
            r0.<init>(r1)
            r3.pcrTimestampAdjuster = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.firstPcrValue = r0
            r3.lastPcrValue = r0
            r3.durationUs = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>()
            r3.packetBuffer = r0
            return
    }

    private int finishReadDuration(com.google.android.exoplayer2.extractor.ExtractorInput r3) {
            r2 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r2.packetBuffer
            byte[] r1 = com.google.android.exoplayer2.util.Util.EMPTY_BYTE_ARRAY
            r0.reset(r1)
            r0 = 1
            r2.isDurationRead = r0
            r3.resetPeekPosition()
            r2 = 0
            return r2
    }

    private int readFirstPcrValue(com.google.android.exoplayer2.extractor.ExtractorInput r7, com.google.android.exoplayer2.extractor.PositionHolder r8, int r9) throws java.io.IOException, java.lang.InterruptedException {
            r6 = this;
            long r0 = r7.getLength()
            r2 = 112800(0x1b8a0, double:5.57306E-319)
            long r0 = java.lang.Math.min(r2, r0)
            int r0 = (int) r0
            long r1 = r7.getPosition()
            r3 = 0
            long r4 = (long) r3
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            r2 = 1
            if (r1 == 0) goto L1a
            r8.position = r4
            return r2
        L1a:
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r6.packetBuffer
            r8.reset(r0)
            r7.resetPeekPosition()
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r6.packetBuffer
            byte[] r8 = r8.data
            r7.peekFully(r8, r3, r0)
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.packetBuffer
            long r7 = r6.readFirstPcrValueFromBuffer(r7, r9)
            r6.firstPcrValue = r7
            r6.isFirstPcrValueRead = r2
            return r3
    }

    private long readFirstPcrValueFromBuffer(com.google.android.exoplayer2.util.ParsableByteArray r6, int r7) {
            r5 = this;
            int r5 = r6.getPosition()
            int r0 = r6.limit()
        L8:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 >= r0) goto L24
            byte[] r3 = r6.data
            r3 = r3[r5]
            r4 = 71
            if (r3 == r4) goto L18
            goto L21
        L18:
            long r3 = com.google.android.exoplayer2.extractor.ts.TsUtil.readPcrFromPacket(r6, r5, r7)
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 == 0) goto L21
            return r3
        L21:
            int r5 = r5 + 1
            goto L8
        L24:
            return r1
    }

    private int readLastPcrValue(com.google.android.exoplayer2.extractor.ExtractorInput r6, com.google.android.exoplayer2.extractor.PositionHolder r7, int r8) throws java.io.IOException, java.lang.InterruptedException {
            r5 = this;
            long r0 = r6.getLength()
            r2 = 112800(0x1b8a0, double:5.57306E-319)
            long r2 = java.lang.Math.min(r2, r0)
            int r2 = (int) r2
            long r3 = (long) r2
            long r0 = r0 - r3
            long r3 = r6.getPosition()
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r4 = 1
            if (r3 == 0) goto L1a
            r7.position = r0
            return r4
        L1a:
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r5.packetBuffer
            r7.reset(r2)
            r6.resetPeekPosition()
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r5.packetBuffer
            byte[] r7 = r7.data
            r0 = 0
            r6.peekFully(r7, r0, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r5.packetBuffer
            long r6 = r5.readLastPcrValueFromBuffer(r6, r8)
            r5.lastPcrValue = r6
            r5.isLastPcrValueRead = r4
            return r0
    }

    private long readLastPcrValueFromBuffer(com.google.android.exoplayer2.util.ParsableByteArray r6, int r7) {
            r5 = this;
            int r5 = r6.getPosition()
            int r0 = r6.limit()
            int r0 = r0 + (-1)
        La:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 < r5) goto L26
            byte[] r3 = r6.data
            r3 = r3[r0]
            r4 = 71
            if (r3 == r4) goto L1a
            goto L23
        L1a:
            long r3 = com.google.android.exoplayer2.extractor.ts.TsUtil.readPcrFromPacket(r6, r0, r7)
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 == 0) goto L23
            return r3
        L23:
            int r0 = r0 + (-1)
            goto La
        L26:
            return r1
    }

    public long getDurationUs() {
            r2 = this;
            long r0 = r2.durationUs
            return r0
    }

    public com.google.android.exoplayer2.util.TimestampAdjuster getPcrTimestampAdjuster() {
            r0 = this;
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = r0.pcrTimestampAdjuster
            return r0
    }

    public boolean isDurationReadFinished() {
            r0 = this;
            boolean r0 = r0.isDurationRead
            return r0
    }

    public int readDuration(com.google.android.exoplayer2.extractor.ExtractorInput r5, com.google.android.exoplayer2.extractor.PositionHolder r6, int r7) throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            if (r7 > 0) goto L7
            int r4 = r4.finishReadDuration(r5)
            return r4
        L7:
            boolean r0 = r4.isLastPcrValueRead
            if (r0 != 0) goto L10
            int r4 = r4.readLastPcrValue(r5, r6, r7)
            return r4
        L10:
            long r0 = r4.lastPcrValue
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L20
            int r4 = r4.finishReadDuration(r5)
            return r4
        L20:
            boolean r0 = r4.isFirstPcrValueRead
            if (r0 != 0) goto L29
            int r4 = r4.readFirstPcrValue(r5, r6, r7)
            return r4
        L29:
            long r6 = r4.firstPcrValue
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 != 0) goto L34
            int r4 = r4.finishReadDuration(r5)
            return r4
        L34:
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = r4.pcrTimestampAdjuster
            long r6 = r0.adjustTsTimestamp(r6)
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = r4.pcrTimestampAdjuster
            long r1 = r4.lastPcrValue
            long r0 = r0.adjustTsTimestamp(r1)
            long r0 = r0 - r6
            r4.durationUs = r0
            int r4 = r4.finishReadDuration(r5)
            return r4
    }
}
