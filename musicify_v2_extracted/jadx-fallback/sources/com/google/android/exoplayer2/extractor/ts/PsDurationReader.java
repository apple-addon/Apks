package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class PsDurationReader {
    private static final int TIMESTAMP_SEARCH_BYTES = 20000;
    private long durationUs;
    private long firstScrValue;
    private boolean isDurationRead;
    private boolean isFirstScrValueRead;
    private boolean isLastScrValueRead;
    private long lastScrValue;
    private final com.google.android.exoplayer2.util.ParsableByteArray packetBuffer;
    private final com.google.android.exoplayer2.util.TimestampAdjuster scrTimestampAdjuster;

    public PsDurationReader() {
            r3 = this;
            r3.<init>()
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = new com.google.android.exoplayer2.util.TimestampAdjuster
            r1 = 0
            r0.<init>(r1)
            r3.scrTimestampAdjuster = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.firstScrValue = r0
            r3.lastScrValue = r0
            r3.durationUs = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>()
            r3.packetBuffer = r0
            return
    }

    private static boolean checkMarkerBits(byte[] r3) {
            r0 = 0
            r1 = r3[r0]
            r1 = r1 & 196(0xc4, float:2.75E-43)
            r2 = 68
            if (r1 == r2) goto La
            return r0
        La:
            r1 = 2
            r1 = r3[r1]
            r2 = 4
            r1 = r1 & r2
            if (r1 == r2) goto L12
            return r0
        L12:
            r1 = r3[r2]
            r1 = r1 & r2
            if (r1 == r2) goto L18
            return r0
        L18:
            r1 = 5
            r1 = r3[r1]
            r2 = 1
            r1 = r1 & r2
            if (r1 == r2) goto L20
            return r0
        L20:
            r1 = 8
            r3 = r3[r1]
            r1 = 3
            r3 = r3 & r1
            if (r3 != r1) goto L29
            return r2
        L29:
            return r0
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

    private int peekIntAtPosition(byte[] r2, int r3) {
            r1 = this;
            r1 = r2[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 24
            int r0 = r3 + 1
            r0 = r2[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 16
            r1 = r1 | r0
            int r0 = r3 + 2
            r0 = r2[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 8
            r1 = r1 | r0
            int r3 = r3 + 3
            r2 = r2[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r1 = r1 | r2
            return r1
    }

    private int readFirstScrValue(com.google.android.exoplayer2.extractor.ExtractorInput r7, com.google.android.exoplayer2.extractor.PositionHolder r8) throws java.io.IOException, java.lang.InterruptedException {
            r6 = this;
            long r0 = r7.getLength()
            r2 = 20000(0x4e20, double:9.8813E-320)
            long r0 = java.lang.Math.min(r2, r0)
            int r0 = (int) r0
            long r1 = r7.getPosition()
            r3 = 0
            long r4 = (long) r3
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            r2 = 1
            if (r1 == 0) goto L19
            r8.position = r4
            return r2
        L19:
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r6.packetBuffer
            r8.reset(r0)
            r7.resetPeekPosition()
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r6.packetBuffer
            byte[] r8 = r8.data
            r7.peekFully(r8, r3, r0)
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.packetBuffer
            long r7 = r6.readFirstScrValueFromBuffer(r7)
            r6.firstScrValue = r7
            r6.isFirstScrValueRead = r2
            return r3
    }

    private long readFirstScrValueFromBuffer(com.google.android.exoplayer2.util.ParsableByteArray r8) {
            r7 = this;
            int r0 = r8.getPosition()
            int r1 = r8.limit()
        L8:
            int r2 = r1 + (-3)
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 >= r2) goto L2c
            byte[] r2 = r8.data
            int r2 = r7.peekIntAtPosition(r2, r0)
            r5 = 442(0x1ba, float:6.2E-43)
            if (r2 != r5) goto L29
            int r2 = r0 + 4
            r8.setPosition(r2)
            long r5 = readScrValueFromPack(r8)
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L29
            return r5
        L29:
            int r0 = r0 + 1
            goto L8
        L2c:
            return r3
    }

    private int readLastScrValue(com.google.android.exoplayer2.extractor.ExtractorInput r6, com.google.android.exoplayer2.extractor.PositionHolder r7) throws java.io.IOException, java.lang.InterruptedException {
            r5 = this;
            long r0 = r6.getLength()
            r2 = 20000(0x4e20, double:9.8813E-320)
            long r2 = java.lang.Math.min(r2, r0)
            int r2 = (int) r2
            long r3 = (long) r2
            long r0 = r0 - r3
            long r3 = r6.getPosition()
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r4 = 1
            if (r3 == 0) goto L19
            r7.position = r0
            return r4
        L19:
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r5.packetBuffer
            r7.reset(r2)
            r6.resetPeekPosition()
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r5.packetBuffer
            byte[] r7 = r7.data
            r0 = 0
            r6.peekFully(r7, r0, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r5.packetBuffer
            long r6 = r5.readLastScrValueFromBuffer(r6)
            r5.lastScrValue = r6
            r5.isLastScrValueRead = r4
            return r0
    }

    private long readLastScrValueFromBuffer(com.google.android.exoplayer2.util.ParsableByteArray r7) {
            r6 = this;
            int r0 = r7.getPosition()
            int r1 = r7.limit()
            int r1 = r1 + (-4)
        La:
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 < r0) goto L2c
            byte[] r4 = r7.data
            int r4 = r6.peekIntAtPosition(r4, r1)
            r5 = 442(0x1ba, float:6.2E-43)
            if (r4 != r5) goto L29
            int r4 = r1 + 4
            r7.setPosition(r4)
            long r4 = readScrValueFromPack(r7)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 == 0) goto L29
            return r4
        L29:
            int r1 = r1 + (-1)
            goto La
        L2c:
            return r2
    }

    public static long readScrValueFromPack(com.google.android.exoplayer2.util.ParsableByteArray r6) {
            int r0 = r6.getPosition()
            int r1 = r6.bytesLeft()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = 9
            if (r1 >= r4) goto L12
            return r2
        L12:
            byte[] r1 = new byte[r4]
            r5 = 0
            r6.readBytes(r1, r5, r4)
            r6.setPosition(r0)
            boolean r6 = checkMarkerBits(r1)
            if (r6 != 0) goto L22
            return r2
        L22:
            long r0 = readScrValueFromPackHeader(r1)
            return r0
    }

    private static long readScrValueFromPackHeader(byte[] r13) {
            r0 = 0
            r0 = r13[r0]
            long r1 = (long) r0
            r3 = 56
            long r1 = r1 & r3
            r3 = 3
            long r1 = r1 >> r3
            r4 = 30
            long r1 = r1 << r4
            long r4 = (long) r0
            r6 = 3
            long r4 = r4 & r6
            r0 = 28
            long r4 = r4 << r0
            long r0 = r1 | r4
            r2 = 1
            r2 = r13[r2]
            long r4 = (long) r2
            r8 = 255(0xff, double:1.26E-321)
            long r4 = r4 & r8
            r2 = 20
            long r4 = r4 << r2
            long r0 = r0 | r4
            r2 = 2
            r2 = r13[r2]
            long r4 = (long) r2
            r10 = 248(0xf8, double:1.225E-321)
            long r4 = r4 & r10
            long r4 = r4 >> r3
            r12 = 15
            long r4 = r4 << r12
            long r0 = r0 | r4
            long r4 = (long) r2
            long r4 = r4 & r6
            r2 = 13
            long r4 = r4 << r2
            long r0 = r0 | r4
            r2 = r13[r3]
            long r4 = (long) r2
            long r4 = r4 & r8
            r2 = 5
            long r4 = r4 << r2
            long r0 = r0 | r4
            r2 = 4
            r13 = r13[r2]
            long r4 = (long) r13
            long r4 = r4 & r10
            long r2 = r4 >> r3
            long r0 = r0 | r2
            return r0
    }

    public long getDurationUs() {
            r2 = this;
            long r0 = r2.durationUs
            return r0
    }

    public com.google.android.exoplayer2.util.TimestampAdjuster getScrTimestampAdjuster() {
            r0 = this;
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = r0.scrTimestampAdjuster
            return r0
    }

    public boolean isDurationReadFinished() {
            r0 = this;
            boolean r0 = r0.isDurationRead
            return r0
    }

    public int readDuration(com.google.android.exoplayer2.extractor.ExtractorInput r5, com.google.android.exoplayer2.extractor.PositionHolder r6) throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            boolean r0 = r4.isLastScrValueRead
            if (r0 != 0) goto L9
            int r4 = r4.readLastScrValue(r5, r6)
            return r4
        L9:
            long r0 = r4.lastScrValue
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L19
            int r4 = r4.finishReadDuration(r5)
            return r4
        L19:
            boolean r0 = r4.isFirstScrValueRead
            if (r0 != 0) goto L22
            int r4 = r4.readFirstScrValue(r5, r6)
            return r4
        L22:
            long r0 = r4.firstScrValue
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L2d
            int r4 = r4.finishReadDuration(r5)
            return r4
        L2d:
            com.google.android.exoplayer2.util.TimestampAdjuster r6 = r4.scrTimestampAdjuster
            long r0 = r6.adjustTsTimestamp(r0)
            com.google.android.exoplayer2.util.TimestampAdjuster r6 = r4.scrTimestampAdjuster
            long r2 = r4.lastScrValue
            long r2 = r6.adjustTsTimestamp(r2)
            long r2 = r2 - r0
            r4.durationUs = r2
            int r4 = r4.finishReadDuration(r5)
            return r4
    }
}
