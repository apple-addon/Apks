package com.google.android.exoplayer2.extractor.mp3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class VbriSeeker implements com.google.android.exoplayer2.extractor.mp3.Seeker {
    private static final java.lang.String TAG = "VbriSeeker";
    private final long dataEndPosition;
    private final long durationUs;
    private final long[] positions;
    private final long[] timesUs;

    private VbriSeeker(long[] r1, long[] r2, long r3, long r5) {
            r0 = this;
            r0.<init>()
            r0.timesUs = r1
            r0.positions = r2
            r0.durationUs = r3
            r0.dataEndPosition = r5
            return
    }

    public static com.google.android.exoplayer2.extractor.mp3.VbriSeeker create(long r20, long r22, com.google.android.exoplayer2.extractor.MpegAudioHeader r24, com.google.android.exoplayer2.util.ParsableByteArray r25) {
            r0 = r20
            r2 = r24
            r3 = r25
            r4 = 10
            r3.skipBytes(r4)
            int r4 = r3.readInt()
            r5 = 0
            if (r4 > 0) goto L13
            return r5
        L13:
            int r6 = r2.sampleRate
            long r7 = (long) r4
            r4 = 32000(0x7d00, float:4.4842E-41)
            if (r6 < r4) goto L1d
            r4 = 1152(0x480, float:1.614E-42)
            goto L1f
        L1d:
            r4 = 576(0x240, float:8.07E-43)
        L1f:
            long r9 = (long) r4
            r11 = 1000000(0xf4240, double:4.940656E-318)
            long r9 = r9 * r11
            long r11 = (long) r6
            long r16 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r7, r9, r11)
            int r4 = r3.readUnsignedShort()
            int r6 = r3.readUnsignedShort()
            int r7 = r3.readUnsignedShort()
            r8 = 2
            r3.skipBytes(r8)
            int r2 = r2.frameSize
            long r9 = (long) r2
            long r9 = r22 + r9
            long[] r14 = new long[r4]
            long[] r15 = new long[r4]
            r2 = 0
            r11 = r22
        L45:
            if (r2 >= r4) goto L87
            r13 = r5
            r18 = r6
            long r5 = (long) r2
            long r5 = r5 * r16
            r22 = r13
            r19 = r14
            long r13 = (long) r4
            long r5 = r5 / r13
            r19[r2] = r5
            long r5 = java.lang.Math.max(r11, r9)
            r15[r2] = r5
            r5 = 1
            if (r7 == r5) goto L76
            if (r7 == r8) goto L71
            r5 = 3
            if (r7 == r5) goto L6c
            r5 = 4
            if (r7 == r5) goto L67
            return r22
        L67:
            int r5 = r3.readUnsignedIntToInt()
            goto L7a
        L6c:
            int r5 = r3.readUnsignedInt24()
            goto L7a
        L71:
            int r5 = r3.readUnsignedShort()
            goto L7a
        L76:
            int r5 = r3.readUnsignedByte()
        L7a:
            int r5 = r5 * r18
            long r5 = (long) r5
            long r11 = r11 + r5
            int r2 = r2 + 1
            r5 = r22
            r6 = r18
            r14 = r19
            goto L45
        L87:
            r19 = r14
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto La7
            int r2 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r2 == 0) goto La7
            java.lang.String r2 = "VBRI data size mismatch: "
            java.lang.String r3 = ", "
            java.lang.StringBuilder r0 = H.C1151a.g(r0, r2, r3)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "VbriSeeker"
            com.google.android.exoplayer2.util.Log.w(r1, r0)
        La7:
            com.google.android.exoplayer2.extractor.mp3.VbriSeeker r13 = new com.google.android.exoplayer2.extractor.mp3.VbriSeeker
            r14 = r19
            r18 = r11
            r13.<init>(r14, r15, r16, r18)
            return r13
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
    public com.google.android.exoplayer2.extractor.SeekMap.SeekPoints getSeekPoints(long r8) {
            r7 = this;
            long[] r0 = r7.timesUs
            r1 = 1
            int r0 = com.google.android.exoplayer2.util.Util.binarySearchFloor(r0, r8, r1, r1)
            com.google.android.exoplayer2.extractor.SeekPoint r2 = new com.google.android.exoplayer2.extractor.SeekPoint
            long[] r3 = r7.timesUs
            r3 = r3[r0]
            long[] r5 = r7.positions
            r5 = r5[r0]
            r2.<init>(r3, r5)
            long r3 = r2.timeUs
            int r8 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r8 >= 0) goto L35
            long[] r8 = r7.timesUs
            int r8 = r8.length
            int r8 = r8 - r1
            if (r0 != r8) goto L21
            goto L35
        L21:
            com.google.android.exoplayer2.extractor.SeekPoint r8 = new com.google.android.exoplayer2.extractor.SeekPoint
            long[] r9 = r7.timesUs
            int r0 = r0 + r1
            r3 = r9[r0]
            long[] r7 = r7.positions
            r0 = r7[r0]
            r8.<init>(r3, r0)
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r7 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            r7.<init>(r2, r8)
            return r7
        L35:
            com.google.android.exoplayer2.extractor.SeekMap$SeekPoints r7 = new com.google.android.exoplayer2.extractor.SeekMap$SeekPoints
            r7.<init>(r2)
            return r7
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long r3) {
            r2 = this;
            long[] r0 = r2.timesUs
            long[] r2 = r2.positions
            r1 = 1
            int r2 = com.google.android.exoplayer2.util.Util.binarySearchFloor(r2, r3, r1, r1)
            r2 = r0[r2]
            return r2
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
            r0 = this;
            r0 = 1
            return r0
    }
}
