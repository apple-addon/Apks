package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class LatmReader implements com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader {
    private static final int INITIAL_BUFFER_SIZE = 1024;
    private static final int STATE_FINDING_SYNC_1 = 0;
    private static final int STATE_FINDING_SYNC_2 = 1;
    private static final int STATE_READING_HEADER = 2;
    private static final int STATE_READING_SAMPLE = 3;
    private static final int SYNC_BYTE_FIRST = 86;
    private static final int SYNC_BYTE_SECOND = 224;
    private int audioMuxVersionA;
    private int bytesRead;
    private int channelCount;
    private com.google.android.exoplayer2.Format format;
    private java.lang.String formatId;
    private int frameLengthType;
    private final java.lang.String language;
    private int numSubframes;
    private long otherDataLenBits;
    private boolean otherDataPresent;
    private com.google.android.exoplayer2.extractor.TrackOutput output;
    private final com.google.android.exoplayer2.util.ParsableBitArray sampleBitArray;
    private final com.google.android.exoplayer2.util.ParsableByteArray sampleDataBuffer;
    private long sampleDurationUs;
    private int sampleRateHz;
    private int sampleSize;
    private int secondHeaderByte;
    private int state;
    private boolean streamMuxRead;
    private long timeUs;

    public LatmReader(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            r1.language = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0 = 1024(0x400, float:1.435E-42)
            r2.<init>(r0)
            r1.sampleDataBuffer = r2
            com.google.android.exoplayer2.util.ParsableBitArray r0 = new com.google.android.exoplayer2.util.ParsableBitArray
            byte[] r2 = r2.data
            r0.<init>(r2)
            r1.sampleBitArray = r0
            return
    }

    private static long latmGetValue(com.google.android.exoplayer2.util.ParsableBitArray r2) {
            r0 = 2
            int r0 = r2.readBits(r0)
            int r0 = r0 + 1
            int r0 = r0 * 8
            int r2 = r2.readBits(r0)
            long r0 = (long) r2
            return r0
    }

    private void parseAudioMuxElement(com.google.android.exoplayer2.util.ParsableBitArray r3) throws com.google.android.exoplayer2.ParserException {
            r2 = this;
            boolean r0 = r3.readBit()
            if (r0 != 0) goto Ld
            r0 = 1
            r2.streamMuxRead = r0
            r2.parseStreamMuxConfig(r3)
            goto L12
        Ld:
            boolean r0 = r2.streamMuxRead
            if (r0 != 0) goto L12
            goto L2b
        L12:
            int r0 = r2.audioMuxVersionA
            if (r0 != 0) goto L32
            int r0 = r2.numSubframes
            if (r0 != 0) goto L2c
            int r0 = r2.parsePayloadLengthInfo(r3)
            r2.parsePayloadMux(r3, r0)
            boolean r0 = r2.otherDataPresent
            if (r0 == 0) goto L2b
            long r0 = r2.otherDataLenBits
            int r2 = (int) r0
            r3.skipBits(r2)
        L2b:
            return
        L2c:
            com.google.android.exoplayer2.ParserException r2 = new com.google.android.exoplayer2.ParserException
            r2.<init>()
            throw r2
        L32:
            com.google.android.exoplayer2.ParserException r2 = new com.google.android.exoplayer2.ParserException
            r2.<init>()
            throw r2
    }

    private int parseAudioSpecificConfig(com.google.android.exoplayer2.util.ParsableBitArray r4) throws com.google.android.exoplayer2.ParserException {
            r3 = this;
            int r0 = r4.bitsLeft()
            r1 = 1
            android.util.Pair r1 = com.google.android.exoplayer2.util.CodecSpecificDataUtil.parseAacAudioSpecificConfig(r4, r1)
            java.lang.Object r2 = r1.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3.sampleRateHz = r2
            java.lang.Object r1 = r1.second
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r3.channelCount = r1
            int r3 = r4.bitsLeft()
            int r0 = r0 - r3
            return r0
    }

    private void parseFrameLength(com.google.android.exoplayer2.util.ParsableBitArray r4) {
            r3 = this;
            r0 = 3
            int r1 = r4.readBits(r0)
            r3.frameLengthType = r1
            if (r1 == 0) goto L2f
            r3 = 1
            if (r1 == r3) goto L29
            r2 = 6
            if (r1 == r0) goto L25
            r0 = 4
            if (r1 == r0) goto L25
            r0 = 5
            if (r1 == r0) goto L25
            if (r1 == r2) goto L21
            r0 = 7
            if (r1 != r0) goto L1b
            goto L21
        L1b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        L21:
            r4.skipBits(r3)
            return
        L25:
            r4.skipBits(r2)
            return
        L29:
            r3 = 9
            r4.skipBits(r3)
            return
        L2f:
            r3 = 8
            r4.skipBits(r3)
            return
    }

    private int parsePayloadLengthInfo(com.google.android.exoplayer2.util.ParsableBitArray r3) throws com.google.android.exoplayer2.ParserException {
            r2 = this;
            int r2 = r2.frameLengthType
            if (r2 != 0) goto L11
            r2 = 0
        L5:
            r0 = 8
            int r0 = r3.readBits(r0)
            int r2 = r2 + r0
            r1 = 255(0xff, float:3.57E-43)
            if (r0 == r1) goto L5
            return r2
        L11:
            com.google.android.exoplayer2.ParserException r2 = new com.google.android.exoplayer2.ParserException
            r2.<init>()
            throw r2
    }

    private void parsePayloadMux(com.google.android.exoplayer2.util.ParsableBitArray r9, int r10) {
            r8 = this;
            int r0 = r9.getPosition()
            r1 = r0 & 7
            if (r1 != 0) goto L10
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r8.sampleDataBuffer
            int r0 = r0 >> 3
            r9.setPosition(r0)
            goto L1f
        L10:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.sampleDataBuffer
            byte[] r0 = r0.data
            int r1 = r10 * 8
            r2 = 0
            r9.readBits(r0, r2, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r8.sampleDataBuffer
            r9.setPosition(r2)
        L1f:
            com.google.android.exoplayer2.extractor.TrackOutput r9 = r8.output
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.sampleDataBuffer
            r9.sampleData(r0, r10)
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r8.output
            long r2 = r8.timeUs
            r6 = 0
            r7 = 0
            r4 = 1
            r5 = r10
            r1.sampleMetadata(r2, r4, r5, r6, r7)
            long r9 = r8.timeUs
            long r0 = r8.sampleDurationUs
            long r9 = r9 + r0
            r8.timeUs = r9
            return
    }

    private void parseStreamMuxConfig(com.google.android.exoplayer2.util.ParsableBitArray r20) throws com.google.android.exoplayer2.ParserException {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = 1
            int r3 = r1.readBits(r2)
            r4 = 0
            if (r3 != r2) goto L11
            int r5 = r1.readBits(r2)
            goto L12
        L11:
            r5 = r4
        L12:
            r0.audioMuxVersionA = r5
            if (r5 != 0) goto Lcd
            if (r3 != r2) goto L1b
            latmGetValue(r1)
        L1b:
            boolean r5 = r1.readBit()
            if (r5 == 0) goto Lc7
            r5 = 6
            int r5 = r1.readBits(r5)
            r0.numSubframes = r5
            r5 = 4
            int r5 = r1.readBits(r5)
            r6 = 3
            int r6 = r1.readBits(r6)
            if (r5 != 0) goto Lc1
            if (r6 != 0) goto Lc1
            r5 = 8
            if (r3 != 0) goto L81
            int r6 = r1.getPosition()
            int r7 = r19.parseAudioSpecificConfig(r20)
            r1.setPosition(r6)
            int r6 = r7 + 7
            int r6 = r6 / r5
            byte[] r6 = new byte[r6]
            r1.readBits(r6, r4, r7)
            java.lang.String r8 = r0.formatId
            int r13 = r0.channelCount
            int r14 = r0.sampleRateHz
            java.util.List r15 = java.util.Collections.singletonList(r6)
            r17 = 0
            java.lang.String r4 = r0.language
            java.lang.String r9 = "audio/mp4a-latm"
            r10 = 0
            r11 = -1
            r12 = -1
            r16 = 0
            r18 = r4
            com.google.android.exoplayer2.Format r4 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            com.google.android.exoplayer2.Format r6 = r0.format
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L8e
            r0.format = r4
            int r6 = r4.sampleRate
            long r6 = (long) r6
            r8 = 1024000000(0x3d090000, double:5.059232213E-315)
            long r8 = r8 / r6
            r0.sampleDurationUs = r8
            com.google.android.exoplayer2.extractor.TrackOutput r6 = r0.output
            r6.format(r4)
            goto L8e
        L81:
            long r6 = latmGetValue(r1)
            int r4 = (int) r6
            int r6 = r19.parseAudioSpecificConfig(r20)
            int r4 = r4 - r6
            r1.skipBits(r4)
        L8e:
            r19.parseFrameLength(r20)
            boolean r4 = r1.readBit()
            r0.otherDataPresent = r4
            r6 = 0
            r0.otherDataLenBits = r6
            if (r4 == 0) goto Lb7
            if (r3 != r2) goto La6
            long r2 = latmGetValue(r1)
            r0.otherDataLenBits = r2
            goto Lb7
        La6:
            boolean r2 = r1.readBit()
            long r3 = r0.otherDataLenBits
            long r3 = r3 << r5
            int r6 = r1.readBits(r5)
            long r6 = (long) r6
            long r3 = r3 + r6
            r0.otherDataLenBits = r3
            if (r2 != 0) goto La6
        Lb7:
            boolean r0 = r1.readBit()
            if (r0 == 0) goto Lc0
            r1.skipBits(r5)
        Lc0:
            return
        Lc1:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            r0.<init>()
            throw r0
        Lc7:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            r0.<init>()
            throw r0
        Lcd:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            r0.<init>()
            throw r0
    }

    private void resetBufferForSize(int r2) {
            r1 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r1.sampleDataBuffer
            r0.reset(r2)
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r1.sampleBitArray
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.sampleDataBuffer
            byte[] r1 = r1.data
            r2.reset(r1)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(com.google.android.exoplayer2.util.ParsableByteArray r7) throws com.google.android.exoplayer2.ParserException {
            r6 = this;
        L0:
            int r0 = r7.bytesLeft()
            if (r0 <= 0) goto L82
            int r0 = r6.state
            r1 = 86
            r2 = 1
            if (r0 == 0) goto L78
            r3 = 2
            r4 = 0
            if (r0 == r2) goto L64
            r1 = 3
            if (r0 == r3) goto L48
            if (r0 != r1) goto L42
            int r0 = r7.bytesLeft()
            int r1 = r6.sampleSize
            int r2 = r6.bytesRead
            int r1 = r1 - r2
            int r0 = java.lang.Math.min(r0, r1)
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r6.sampleBitArray
            byte[] r1 = r1.data
            int r2 = r6.bytesRead
            r7.readBytes(r1, r2, r0)
            int r1 = r6.bytesRead
            int r1 = r1 + r0
            r6.bytesRead = r1
            int r0 = r6.sampleSize
            if (r1 != r0) goto L0
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r6.sampleBitArray
            r0.setPosition(r4)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r6.sampleBitArray
            r6.parseAudioMuxElement(r0)
            r6.state = r4
            goto L0
        L42:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>()
            throw r6
        L48:
            int r0 = r6.secondHeaderByte
            r0 = r0 & (-225(0xffffffffffffff1f, float:NaN))
            int r0 = r0 << 8
            int r2 = r7.readUnsignedByte()
            r0 = r0 | r2
            r6.sampleSize = r0
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r6.sampleDataBuffer
            byte[] r2 = r2.data
            int r2 = r2.length
            if (r0 <= r2) goto L5f
            r6.resetBufferForSize(r0)
        L5f:
            r6.bytesRead = r4
            r6.state = r1
            goto L0
        L64:
            int r0 = r7.readUnsignedByte()
            r2 = r0 & 224(0xe0, float:3.14E-43)
            r5 = 224(0xe0, float:3.14E-43)
            if (r2 != r5) goto L73
            r6.secondHeaderByte = r0
            r6.state = r3
            goto L0
        L73:
            if (r0 == r1) goto L0
            r6.state = r4
            goto L0
        L78:
            int r0 = r7.readUnsignedByte()
            if (r0 != r1) goto L0
            r6.state = r2
            goto L0
        L82:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(com.google.android.exoplayer2.extractor.ExtractorOutput r3, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r4) {
            r2 = this;
            r4.generateNewId()
            int r0 = r4.getTrackId()
            r1 = 1
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r3.track(r0, r1)
            r2.output = r3
            java.lang.String r3 = r4.getFormatId()
            r2.formatId = r3
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long r1, int r3) {
            r0 = this;
            r0.timeUs = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
            r1 = this;
            r0 = 0
            r1.state = r0
            r1.streamMuxRead = r0
            return
    }
}
