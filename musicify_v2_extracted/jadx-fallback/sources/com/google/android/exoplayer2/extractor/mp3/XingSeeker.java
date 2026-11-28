package com.google.android.exoplayer2.extractor.mp3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class XingSeeker implements com.google.android.exoplayer2.extractor.mp3.Seeker {
    private static final java.lang.String TAG = "XingSeeker";
    private final long dataEndPosition;
    private final long dataSize;
    private final long dataStartPosition;
    private final long durationUs;
    private final long[] tableOfContents;
    private final int xingFrameSize;

    private XingSeeker(long r10, int r12, long r13) {
            r9 = this;
            r6 = -1
            r8 = 0
            r0 = r9
            r1 = r10
            r3 = r12
            r4 = r13
            r0.<init>(r1, r3, r4, r6, r8)
            return
    }

    private XingSeeker(long r1, int r3, long r4, long r6, long[] r8) {
            r0 = this;
            r0.<init>()
            r0.dataStartPosition = r1
            r0.xingFrameSize = r3
            r0.durationUs = r4
            r0.tableOfContents = r8
            r0.dataSize = r6
            r3 = -1
            int r5 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r5 != 0) goto L14
            goto L16
        L14:
            long r3 = r1 + r6
        L16:
            r0.dataEndPosition = r3
            return
    }

    public static com.google.android.exoplayer2.extractor.mp3.XingSeeker create(long r22, long r24, com.google.android.exoplayer2.extractor.MpegAudioHeader r26, com.google.android.exoplayer2.util.ParsableByteArray r27) {
            r0 = r22
            r2 = r26
            int r3 = r2.samplesPerFrame
            int r4 = r2.sampleRate
            int r5 = r27.readInt()
            r6 = r5 & 1
            r7 = 1
            if (r6 != r7) goto L7a
            int r6 = r27.readUnsignedIntToInt()
            if (r6 != 0) goto L18
            goto L7a
        L18:
            long r7 = (long) r6
            long r9 = (long) r3
            r11 = 1000000(0xf4240, double:4.940656E-318)
            long r9 = r9 * r11
            long r11 = (long) r4
            long r17 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r7, r9, r11)
            r3 = 6
            r4 = r5 & 6
            if (r4 == r3) goto L34
            com.google.android.exoplayer2.extractor.mp3.XingSeeker r13 = new com.google.android.exoplayer2.extractor.mp3.XingSeeker
            int r0 = r2.frameSize
            r14 = r24
            r16 = r0
            r13.<init>(r14, r16, r17)
            return r13
        L34:
            int r3 = r27.readUnsignedIntToInt()
            long r3 = (long) r3
            r5 = 100
            long[] r6 = new long[r5]
            r7 = 0
        L3e:
            if (r7 >= r5) goto L4a
            int r8 = r27.readUnsignedByte()
            long r8 = (long) r8
            r6[r7] = r8
            int r7 = r7 + 1
            goto L3e
        L4a:
            r7 = -1
            int r5 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r5 == 0) goto L6a
            long r7 = r24 + r3
            int r5 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r5 == 0) goto L6a
            java.lang.String r5 = "XING data size mismatch: "
            java.lang.String r9 = ", "
            java.lang.StringBuilder r0 = H.C1151a.g(r0, r5, r9)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "XingSeeker"
            com.google.android.exoplayer2.util.Log.w(r1, r0)
        L6a:
            com.google.android.exoplayer2.extractor.mp3.XingSeeker r13 = new com.google.android.exoplayer2.extractor.mp3.XingSeeker
            int r0 = r2.frameSize
            r14 = r24
            r16 = r0
            r19 = r3
            r21 = r6
            r13.<init>(r14, r16, r17, r19, r21)
            return r13
        L7a:
            r0 = 0
            return r0
    }

    private long getTimeUsForTableIndex(int r3) {
            r2 = this;
            long r0 = r2.durationUs
            long r2 = (long) r3
            long r0 = r0 * r2
            r2 = 100
            long r0 = r0 / r2
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getDataEndPosition() {
            r2 = this;
            long r0 = r2.dataEndPosition
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
            r2 = this;
            long r0 = r2.durationUs
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public com.google.android.exoplayer2.extractor.SeekMap.SeekPoints getSeekPoints(long r13) {
            r12 = this;
            boolean r0 = r12.isSeekable()
            if (r0 != 0) goto L19
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r13 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            com.google.android.exoplayer2.extractor.SeekPoint r14 = new com.google.android.exoplayer2.extractor.SeekPoint
            long r0 = r12.dataStartPosition
            int r12 = r12.xingFrameSize
            long r2 = (long) r12
            long r0 = r0 + r2
            r2 = 0
            r14.<init>(r2, r0)
            r13.<init>(r14)
            return r13
        L19:
            r6 = 0
            long r8 = r12.durationUs
            r4 = r13
            long r13 = com.google.android.exoplayer2.util.Util.constrainValue(r4, r6, r8)
            double r0 = (double) r13
            r2 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r0 = r0 * r2
            long r4 = r12.durationUs
            double r4 = (double) r4
            double r0 = r0 / r4
            r4 = 0
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r7 = 4643211215818981376(0x4070000000000000, double:256.0)
            if (r6 > 0) goto L33
            goto L55
        L33:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L39
            r4 = r7
            goto L55
        L39:
            int r2 = (int) r0
            long[] r3 = r12.tableOfContents
            java.lang.Object r3 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            long[] r3 = (long[]) r3
            r4 = r3[r2]
            double r4 = (double) r4
            r6 = 99
            if (r2 != r6) goto L4b
            r9 = r7
            goto L50
        L4b:
            int r6 = r2 + 1
            r9 = r3[r6]
            double r9 = (double) r9
        L50:
            double r2 = (double) r2
            double r0 = r0 - r2
            double r9 = r9 - r4
            double r9 = r9 * r0
            double r4 = r4 + r9
        L55:
            double r4 = r4 / r7
            long r0 = r12.dataSize
            double r0 = (double) r0
            double r4 = r4 * r0
            long r6 = java.lang.Math.round(r4)
            int r0 = r12.xingFrameSize
            long r8 = (long) r0
            long r0 = r12.dataSize
            r2 = 1
            long r10 = r0 - r2
            long r0 = com.google.android.exoplayer2.util.Util.constrainValue(r6, r8, r10)
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r2 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            com.google.android.exoplayer2.extractor.SeekPoint r3 = new com.google.android.exoplayer2.extractor.SeekPoint
            long r4 = r12.dataStartPosition
            long r4 = r4 + r0
            r3.<init>(r13, r4)
            r2.<init>(r3)
            return r2
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long r12) {
            r11 = this;
            long r0 = r11.dataStartPosition
            long r12 = r12 - r0
            boolean r0 = r11.isSeekable()
            if (r0 == 0) goto L52
            int r0 = r11.xingFrameSize
            long r0 = (long) r0
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 > 0) goto L11
            goto L52
        L11:
            long[] r0 = r11.tableOfContents
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            long[] r0 = (long[]) r0
            double r12 = (double) r12
            r1 = 4643211215818981376(0x4070000000000000, double:256.0)
            double r12 = r12 * r1
            long r1 = r11.dataSize
            double r1 = (double) r1
            double r12 = r12 / r1
            long r1 = (long) r12
            r3 = 1
            int r1 = com.google.android.exoplayer2.util.Util.binarySearchFloor(r0, r1, r3, r3)
            long r2 = r11.getTimeUsForTableIndex(r1)
            r4 = r0[r1]
            int r6 = r1 + 1
            long r7 = r11.getTimeUsForTableIndex(r6)
            r11 = 99
            if (r1 != r11) goto L3a
            r0 = 256(0x100, double:1.265E-321)
            goto L3c
        L3a:
            r0 = r0[r6]
        L3c:
            int r11 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r11 != 0) goto L43
            r11 = 0
            goto L49
        L43:
            double r9 = (double) r4
            double r12 = r12 - r9
            long r0 = r0 - r4
            double r0 = (double) r0
            double r11 = r12 / r0
        L49:
            long r7 = r7 - r2
            double r0 = (double) r7
            double r11 = r11 * r0
            long r11 = java.lang.Math.round(r11)
            long r11 = r11 + r2
            return r11
        L52:
            r11 = 0
            return r11
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
            r0 = this;
            long[] r0 = r0.tableOfContents
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }
}
