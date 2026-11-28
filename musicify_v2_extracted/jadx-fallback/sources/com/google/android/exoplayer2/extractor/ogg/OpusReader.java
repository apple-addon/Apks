package com.google.android.exoplayer2.extractor.ogg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class OpusReader extends com.google.android.exoplayer2.extractor.ogg.StreamReader {
    private static final int DEFAULT_SEEK_PRE_ROLL_SAMPLES = 3840;
    private static final int OPUS_CODE = 1332770163;
    private static final byte[] OPUS_SIGNATURE = null;
    private static final int SAMPLE_RATE = 48000;
    private boolean headerRead;

    static {
            r0 = 8
            byte[] r0 = new byte[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [79, 112, 117, 115, 72, 101, 97, 100} // fill-array
            com.google.android.exoplayer2.extractor.ogg.OpusReader.OPUS_SIGNATURE = r0
            return
    }

    public OpusReader() {
            r0 = this;
            r0.<init>()
            return
    }

    private long getPacketDurationUs(byte[] r6) {
            r5 = this;
            r5 = 0
            r5 = r6[r5]
            r0 = r5 & 255(0xff, float:3.57E-43)
            r1 = 3
            r5 = r5 & r1
            r2 = 1
            if (r5 == 0) goto L14
            r3 = 2
            if (r5 == r2) goto L15
            if (r5 == r3) goto L15
            r5 = r6[r2]
            r3 = r5 & 63
            goto L15
        L14:
            r3 = r2
        L15:
            int r5 = r0 >> 3
            r6 = r5 & 3
            r0 = 16
            if (r5 < r0) goto L21
            r5 = 2500(0x9c4, float:3.503E-42)
            int r5 = r5 << r6
            goto L33
        L21:
            r0 = 12
            r4 = 10000(0x2710, float:1.4013E-41)
            if (r5 < r0) goto L2b
            r5 = r5 & r2
            int r5 = r4 << r5
            goto L33
        L2b:
            if (r6 != r1) goto L31
            r5 = 60000(0xea60, float:8.4078E-41)
            goto L33
        L31:
            int r5 = r4 << r6
        L33:
            long r0 = (long) r3
            long r5 = (long) r5
            long r0 = r0 * r5
            return r0
    }

    private void putNativeOrderLong(java.util.List<byte[]> r5, int r6) {
            r4 = this;
            long r0 = (long) r6
            r2 = 1000000000(0x3b9aca00, double:4.94065646E-315)
            long r0 = r0 * r2
            r2 = 48000(0xbb80, double:2.3715E-319)
            long r0 = r0 / r2
            r4 = 8
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r4)
            java.nio.ByteOrder r6 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r4 = r4.order(r6)
            java.nio.ByteBuffer r4 = r4.putLong(r0)
            byte[] r4 = r4.array()
            r5.add(r4)
            return
    }

    public static boolean verifyBitstreamType(com.google.android.exoplayer2.util.ParsableByteArray r4) {
            int r0 = r4.bytesLeft()
            byte[] r1 = com.google.android.exoplayer2.extractor.ogg.OpusReader.OPUS_SIGNATURE
            int r2 = r1.length
            r3 = 0
            if (r0 >= r2) goto Lb
            return r3
        Lb:
            int r0 = r1.length
            byte[] r0 = new byte[r0]
            int r2 = r1.length
            r4.readBytes(r0, r3, r2)
            boolean r4 = java.util.Arrays.equals(r0, r1)
            return r4
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    public long preparePayload(com.google.android.exoplayer2.util.ParsableByteArray r3) {
            r2 = this;
            byte[] r3 = r3.data
            long r0 = r2.getPacketDurationUs(r3)
            long r2 = r2.convertTimeToGranule(r0)
            return r2
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    public boolean readHeaders(com.google.android.exoplayer2.util.ParsableByteArray r12, long r13, com.google.android.exoplayer2.extractor.ogg.StreamReader.SetupData r15) {
            r11 = this;
            boolean r13 = r11.headerRead
            r14 = 1
            if (r13 != 0) goto L4a
            byte[] r13 = r12.data
            int r12 = r12.limit()
            byte[] r12 = java.util.Arrays.copyOf(r13, r12)
            r13 = 9
            r13 = r12[r13]
            r5 = r13 & 255(0xff, float:3.57E-43)
            r13 = 11
            r13 = r12[r13]
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << 8
            r0 = 10
            r0 = r12[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r13 = r13 | r0
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 3
            r7.<init>(r0)
            r7.add(r12)
            r11.putNativeOrderLong(r7, r13)
            r12 = 3840(0xf00, float:5.381E-42)
            r11.putNativeOrderLong(r7, r12)
            r9 = 0
            r10 = 0
            r0 = 0
            java.lang.String r1 = "audio/opus"
            r2 = 0
            r3 = -1
            r4 = -1
            r6 = 48000(0xbb80, float:6.7262E-41)
            r8 = 0
            com.google.android.exoplayer2.Format r12 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r15.format = r12
            r11.headerRead = r14
            return r14
        L4a:
            int r11 = r12.readInt()
            r13 = 1332770163(0x4f707573, float:4.034229E9)
            r15 = 0
            if (r11 != r13) goto L55
            goto L56
        L55:
            r14 = r15
        L56:
            r12.setPosition(r15)
            return r14
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.StreamReader
    public void reset(boolean r1) {
            r0 = this;
            super.reset(r1)
            if (r1 == 0) goto L8
            r1 = 0
            r0.headerRead = r1
        L8:
            return
    }
}
