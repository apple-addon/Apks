package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AdtsReader implements com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader {
    private static final int CRC_SIZE = 2;
    private static final int HEADER_SIZE = 5;
    private static final int ID3_HEADER_SIZE = 10;
    private static final byte[] ID3_IDENTIFIER = null;
    private static final int ID3_SIZE_OFFSET = 6;
    private static final int MATCH_STATE_FF = 512;
    private static final int MATCH_STATE_I = 768;
    private static final int MATCH_STATE_ID = 1024;
    private static final int MATCH_STATE_START = 256;
    private static final int MATCH_STATE_VALUE_SHIFT = 8;
    private static final int STATE_CHECKING_ADTS_HEADER = 1;
    private static final int STATE_FINDING_SAMPLE = 0;
    private static final int STATE_READING_ADTS_HEADER = 3;
    private static final int STATE_READING_ID3_HEADER = 2;
    private static final int STATE_READING_SAMPLE = 4;
    private static final java.lang.String TAG = "AdtsReader";
    private static final int VERSION_UNSET = -1;
    private final com.google.android.exoplayer2.util.ParsableBitArray adtsScratch;
    private int bytesRead;
    private int currentFrameVersion;
    private com.google.android.exoplayer2.extractor.TrackOutput currentOutput;
    private long currentSampleDuration;
    private final boolean exposeId3;
    private int firstFrameSampleRateIndex;
    private int firstFrameVersion;
    private java.lang.String formatId;
    private boolean foundFirstFrame;
    private boolean hasCrc;
    private boolean hasOutputFormat;
    private final com.google.android.exoplayer2.util.ParsableByteArray id3HeaderBuffer;
    private com.google.android.exoplayer2.extractor.TrackOutput id3Output;
    private final java.lang.String language;
    private int matchState;
    private com.google.android.exoplayer2.extractor.TrackOutput output;
    private long sampleDurationUs;
    private int sampleSize;
    private int state;
    private long timeUs;

    static {
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [73, 68, 51} // fill-array
            com.google.android.exoplayer2.extractor.ts.AdtsReader.ID3_IDENTIFIER = r0
            return
    }

    public AdtsReader(boolean r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public AdtsReader(boolean r4, java.lang.String r5) {
            r3 = this;
            r3.<init>()
            com.google.android.exoplayer2.util.ParsableBitArray r0 = new com.google.android.exoplayer2.util.ParsableBitArray
            r1 = 7
            byte[] r1 = new byte[r1]
            r0.<init>(r1)
            r3.adtsScratch = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            byte[] r1 = com.google.android.exoplayer2.extractor.ts.AdtsReader.ID3_IDENTIFIER
            r2 = 10
            byte[] r1 = java.util.Arrays.copyOf(r1, r2)
            r0.<init>(r1)
            r3.id3HeaderBuffer = r0
            r3.setFindingSampleState()
            r0 = -1
            r3.firstFrameVersion = r0
            r3.firstFrameSampleRateIndex = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.sampleDurationUs = r0
            r3.exposeId3 = r4
            r3.language = r5
            return
    }

    private void checkAdtsHeader(com.google.android.exoplayer2.util.ParsableByteArray r3) {
            r2 = this;
            int r0 = r3.bytesLeft()
            if (r0 != 0) goto L7
            return
        L7:
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r2.adtsScratch
            byte[] r0 = r0.data
            byte[] r1 = r3.data
            int r3 = r3.getPosition()
            r3 = r1[r3]
            r1 = 0
            r0[r1] = r3
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r2.adtsScratch
            r0 = 2
            r3.setPosition(r0)
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r2.adtsScratch
            r0 = 4
            int r3 = r3.readBits(r0)
            int r0 = r2.firstFrameSampleRateIndex
            r1 = -1
            if (r0 == r1) goto L2e
            if (r3 == r0) goto L2e
            r2.resetSync()
            return
        L2e:
            boolean r0 = r2.foundFirstFrame
            if (r0 != 0) goto L3b
            r0 = 1
            r2.foundFirstFrame = r0
            int r0 = r2.currentFrameVersion
            r2.firstFrameVersion = r0
            r2.firstFrameSampleRateIndex = r3
        L3b:
            r2.setReadingAdtsHeaderState()
            return
    }

    private boolean checkSyncPositionValid(com.google.android.exoplayer2.util.ParsableByteArray r9, int r10) {
            r8 = this;
            int r0 = r10 + 1
            r9.setPosition(r0)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r8.adtsScratch
            byte[] r0 = r0.data
            r1 = 1
            boolean r0 = r8.tryRead(r9, r0, r1)
            r2 = 0
            if (r0 != 0) goto L12
            return r2
        L12:
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r8.adtsScratch
            r3 = 4
            r0.setPosition(r3)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r8.adtsScratch
            int r0 = r0.readBits(r1)
            int r4 = r8.firstFrameVersion
            r5 = -1
            if (r4 == r5) goto L26
            if (r0 == r4) goto L26
            return r2
        L26:
            int r4 = r8.firstFrameSampleRateIndex
            r6 = 2
            if (r4 == r5) goto L4b
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r8.adtsScratch
            byte[] r4 = r4.data
            boolean r4 = r8.tryRead(r9, r4, r1)
            if (r4 != 0) goto L36
            return r1
        L36:
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r8.adtsScratch
            r4.setPosition(r6)
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r8.adtsScratch
            int r4 = r4.readBits(r3)
            int r7 = r8.firstFrameSampleRateIndex
            if (r4 == r7) goto L46
            return r2
        L46:
            int r4 = r10 + 2
            r9.setPosition(r4)
        L4b:
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r8.adtsScratch
            byte[] r4 = r4.data
            boolean r3 = r8.tryRead(r9, r4, r3)
            if (r3 != 0) goto L56
            return r1
        L56:
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r8.adtsScratch
            r4 = 14
            r3.setPosition(r4)
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r8.adtsScratch
            r4 = 13
            int r3 = r3.readBits(r4)
            r4 = 7
            if (r3 >= r4) goto L69
            return r2
        L69:
            byte[] r4 = r9.data
            int r9 = r9.limit()
            int r10 = r10 + r3
            if (r10 < r9) goto L73
            return r1
        L73:
            r3 = r4[r10]
            if (r3 != r5) goto L8d
            int r10 = r10 + r1
            if (r10 != r9) goto L7b
            return r1
        L7b:
            r9 = r4[r10]
            boolean r8 = r8.isAdtsSyncBytes(r5, r9)
            if (r8 == 0) goto L8c
            r8 = r4[r10]
            r8 = r8 & 8
            int r8 = r8 >> 3
            if (r8 != r0) goto L8c
            return r1
        L8c:
            return r2
        L8d:
            r8 = 73
            if (r3 == r8) goto L92
            return r2
        L92:
            int r8 = r10 + 1
            if (r8 != r9) goto L97
            return r1
        L97:
            r8 = r4[r8]
            r0 = 68
            if (r8 == r0) goto L9e
            return r2
        L9e:
            int r10 = r10 + r6
            if (r10 != r9) goto La2
            return r1
        La2:
            r8 = r4[r10]
            r9 = 51
            if (r8 != r9) goto La9
            return r1
        La9:
            return r2
    }

    private boolean continueRead(com.google.android.exoplayer2.util.ParsableByteArray r3, byte[] r4, int r5) {
            r2 = this;
            int r0 = r3.bytesLeft()
            int r1 = r2.bytesRead
            int r1 = r5 - r1
            int r0 = java.lang.Math.min(r0, r1)
            int r1 = r2.bytesRead
            r3.readBytes(r4, r1, r0)
            int r3 = r2.bytesRead
            int r3 = r3 + r0
            r2.bytesRead = r3
            if (r3 != r5) goto L1a
            r2 = 1
            return r2
        L1a:
            r2 = 0
            return r2
    }

    private void findNextSample(com.google.android.exoplayer2.util.ParsableByteArray r10) {
            r9 = this;
            byte[] r0 = r10.data
            int r1 = r10.getPosition()
            int r2 = r10.limit()
        La:
            if (r1 >= r2) goto L79
            int r3 = r1 + 1
            r4 = r0[r1]
            r5 = r4 & 255(0xff, float:3.57E-43)
            int r6 = r9.matchState
            r7 = 512(0x200, float:7.17E-43)
            if (r6 != r7) goto L4a
            byte r6 = (byte) r5
            r8 = -1
            boolean r6 = r9.isAdtsSyncBytes(r8, r6)
            if (r6 == 0) goto L4a
            boolean r6 = r9.foundFirstFrame
            if (r6 != 0) goto L2c
            int r6 = r1 + (-1)
            boolean r6 = r9.checkSyncPositionValid(r10, r6)
            if (r6 == 0) goto L4a
        L2c:
            r0 = r4 & 8
            int r0 = r0 >> 3
            r9.currentFrameVersion = r0
            r0 = 1
            r1 = r4 & 1
            if (r1 != 0) goto L38
            goto L39
        L38:
            r0 = 0
        L39:
            r9.hasCrc = r0
            boolean r0 = r9.foundFirstFrame
            if (r0 != 0) goto L43
            r9.setCheckingAdtsHeaderState()
            goto L46
        L43:
            r9.setReadingAdtsHeaderState()
        L46:
            r10.setPosition(r3)
            return
        L4a:
            int r4 = r9.matchState
            r5 = r5 | r4
            r6 = 329(0x149, float:4.61E-43)
            if (r5 == r6) goto L73
            r6 = 511(0x1ff, float:7.16E-43)
            if (r5 == r6) goto L70
            r6 = 836(0x344, float:1.171E-42)
            if (r5 == r6) goto L6b
            r6 = 1075(0x433, float:1.506E-42)
            if (r5 == r6) goto L64
            r5 = 256(0x100, float:3.59E-43)
            if (r4 == r5) goto L77
            r9.matchState = r5
            goto La
        L64:
            r9.setReadingId3HeaderState()
            r10.setPosition(r3)
            return
        L6b:
            r1 = 1024(0x400, float:1.435E-42)
            r9.matchState = r1
            goto L77
        L70:
            r9.matchState = r7
            goto L77
        L73:
            r1 = 768(0x300, float:1.076E-42)
            r9.matchState = r1
        L77:
            r1 = r3
            goto La
        L79:
            r10.setPosition(r1)
            return
    }

    private boolean isAdtsSyncBytes(byte r1, byte r2) {
            r0 = this;
            r0 = r1 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 8
            r1 = r2 & 255(0xff, float:3.57E-43)
            r0 = r0 | r1
            boolean r0 = isAdtsSyncWord(r0)
            return r0
    }

    public static boolean isAdtsSyncWord(int r1) {
            r0 = 65526(0xfff6, float:9.1821E-41)
            r1 = r1 & r0
            r0 = 65520(0xfff0, float:9.1813E-41)
            if (r1 != r0) goto Lb
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    private void parseAdtsHeader() throws com.google.android.exoplayer2.ParserException {
            r14 = this;
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r14.adtsScratch
            r1 = 0
            r0.setPosition(r1)
            boolean r0 = r14.hasOutputFormat
            if (r0 != 0) goto L7a
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r14.adtsScratch
            r1 = 2
            int r0 = r0.readBits(r1)
            r2 = 1
            int r0 = r0 + r2
            if (r0 == r1) goto L2e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Detected audio object type: "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", but assuming AAC LC."
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r3 = "AdtsReader"
            com.google.android.exoplayer2.util.Log.w(r3, r0)
            goto L2f
        L2e:
            r1 = r0
        L2f:
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r14.adtsScratch
            r3 = 5
            r0.skipBits(r3)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r14.adtsScratch
            r3 = 3
            int r0 = r0.readBits(r3)
            int r3 = r14.firstFrameSampleRateIndex
            byte[] r0 = com.google.android.exoplayer2.util.CodecSpecificDataUtil.buildAacAudioSpecificConfig(r1, r3, r0)
            android.util.Pair r1 = com.google.android.exoplayer2.util.CodecSpecificDataUtil.parseAacAudioSpecificConfig(r0)
            java.lang.String r3 = r14.formatId
            java.lang.Object r4 = r1.second
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r8 = r4.intValue()
            java.lang.Object r1 = r1.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r9 = r1.intValue()
            java.util.List r10 = java.util.Collections.singletonList(r0)
            r12 = 0
            java.lang.String r13 = r14.language
            java.lang.String r4 = "audio/mp4a-latm"
            r5 = 0
            r6 = -1
            r7 = -1
            r11 = 0
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            int r1 = r0.sampleRate
            long r3 = (long) r1
            r5 = 1024000000(0x3d090000, double:5.059232213E-315)
            long r5 = r5 / r3
            r14.sampleDurationUs = r5
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r14.output
            r1.format(r0)
            r14.hasOutputFormat = r2
            goto L81
        L7a:
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r14.adtsScratch
            r1 = 10
            r0.skipBits(r1)
        L81:
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r14.adtsScratch
            r1 = 4
            r0.skipBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r14.adtsScratch
            r1 = 13
            int r0 = r0.readBits(r1)
            int r1 = r0 + (-7)
            boolean r2 = r14.hasCrc
            if (r2 == 0) goto L97
            int r1 = r0 + (-9)
        L97:
            r7 = r1
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r14.output
            long r4 = r14.sampleDurationUs
            r6 = 0
            r2 = r14
            r2.setReadingSampleState(r3, r4, r6, r7)
            return
    }

    private void parseId3Header() {
            r9 = this;
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r9.id3Output
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r9.id3HeaderBuffer
            r2 = 10
            r0.sampleData(r1, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r9.id3HeaderBuffer
            r1 = 6
            r0.setPosition(r1)
            com.google.android.exoplayer2.extractor.TrackOutput r4 = r9.id3Output
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r9.id3HeaderBuffer
            int r0 = r0.readSynchSafeInt()
            int r8 = r0 + 10
            r5 = 0
            r7 = 10
            r3 = r9
            r3.setReadingSampleState(r4, r5, r7, r8)
            return
    }

    private void readSample(com.google.android.exoplayer2.util.ParsableByteArray r8) {
            r7 = this;
            int r0 = r8.bytesLeft()
            int r1 = r7.sampleSize
            int r2 = r7.bytesRead
            int r1 = r1 - r2
            int r0 = java.lang.Math.min(r0, r1)
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r7.currentOutput
            r1.sampleData(r8, r0)
            int r8 = r7.bytesRead
            int r8 = r8 + r0
            r7.bytesRead = r8
            int r4 = r7.sampleSize
            if (r8 != r4) goto L2f
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r7.currentOutput
            long r1 = r7.timeUs
            r5 = 0
            r6 = 0
            r3 = 1
            r0.sampleMetadata(r1, r3, r4, r5, r6)
            long r0 = r7.timeUs
            long r2 = r7.currentSampleDuration
            long r0 = r0 + r2
            r7.timeUs = r0
            r7.setFindingSampleState()
        L2f:
            return
    }

    private void resetSync() {
            r1 = this;
            r0 = 0
            r1.foundFirstFrame = r0
            r1.setFindingSampleState()
            return
    }

    private void setCheckingAdtsHeaderState() {
            r1 = this;
            r0 = 1
            r1.state = r0
            r0 = 0
            r1.bytesRead = r0
            return
    }

    private void setFindingSampleState() {
            r1 = this;
            r0 = 0
            r1.state = r0
            r1.bytesRead = r0
            r0 = 256(0x100, float:3.59E-43)
            r1.matchState = r0
            return
    }

    private void setReadingAdtsHeaderState() {
            r1 = this;
            r0 = 3
            r1.state = r0
            r0 = 0
            r1.bytesRead = r0
            return
    }

    private void setReadingId3HeaderState() {
            r1 = this;
            r0 = 2
            r1.state = r0
            byte[] r0 = com.google.android.exoplayer2.extractor.ts.AdtsReader.ID3_IDENTIFIER
            int r0 = r0.length
            r1.bytesRead = r0
            r0 = 0
            r1.sampleSize = r0
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.id3HeaderBuffer
            r1.setPosition(r0)
            return
    }

    private void setReadingSampleState(com.google.android.exoplayer2.extractor.TrackOutput r2, long r3, int r5, int r6) {
            r1 = this;
            r0 = 4
            r1.state = r0
            r1.bytesRead = r5
            r1.currentOutput = r2
            r1.currentSampleDuration = r3
            r1.sampleSize = r6
            return
    }

    private boolean tryRead(com.google.android.exoplayer2.util.ParsableByteArray r2, byte[] r3, int r4) {
            r1 = this;
            int r1 = r2.bytesLeft()
            r0 = 0
            if (r1 >= r4) goto L8
            return r0
        L8:
            r2.readBytes(r3, r0, r4)
            r1 = 1
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(com.google.android.exoplayer2.util.ParsableByteArray r3) throws com.google.android.exoplayer2.ParserException {
            r2 = this;
        L0:
            int r0 = r3.bytesLeft()
            if (r0 <= 0) goto L4d
            int r0 = r2.state
            if (r0 == 0) goto L49
            r1 = 1
            if (r0 == r1) goto L45
            r1 = 2
            if (r0 == r1) goto L35
            r1 = 3
            if (r0 == r1) goto L20
            r1 = 4
            if (r0 != r1) goto L1a
            r2.readSample(r3)
            goto L0
        L1a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
        L20:
            boolean r0 = r2.hasCrc
            if (r0 == 0) goto L26
            r0 = 7
            goto L27
        L26:
            r0 = 5
        L27:
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r2.adtsScratch
            byte[] r1 = r1.data
            boolean r0 = r2.continueRead(r3, r1, r0)
            if (r0 == 0) goto L0
            r2.parseAdtsHeader()
            goto L0
        L35:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r2.id3HeaderBuffer
            byte[] r0 = r0.data
            r1 = 10
            boolean r0 = r2.continueRead(r3, r0, r1)
            if (r0 == 0) goto L0
            r2.parseId3Header()
            goto L0
        L45:
            r2.checkAdtsHeader(r3)
            goto L0
        L49:
            r2.findNextSample(r3)
            goto L0
        L4d:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(com.google.android.exoplayer2.extractor.ExtractorOutput r3, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r4) {
            r2 = this;
            r4.generateNewId()
            java.lang.String r0 = r4.getFormatId()
            r2.formatId = r0
            int r0 = r4.getTrackId()
            r1 = 1
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r3.track(r0, r1)
            r2.output = r0
            boolean r0 = r2.exposeId3
            if (r0 == 0) goto L36
            r4.generateNewId()
            int r0 = r4.getTrackId()
            r1 = 4
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r3.track(r0, r1)
            r2.id3Output = r3
            java.lang.String r2 = r4.getFormatId()
            java.lang.String r4 = "application/id3"
            r0 = -1
            r1 = 0
            com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.Format.createSampleFormat(r2, r4, r1, r0, r1)
            r3.format(r2)
            return
        L36:
            com.google.android.exoplayer2.extractor.DummyTrackOutput r3 = new com.google.android.exoplayer2.extractor.DummyTrackOutput
            r3.<init>()
            r2.id3Output = r3
            return
    }

    public long getSampleDurationUs() {
            r2 = this;
            long r0 = r2.sampleDurationUs
            return r0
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
            r0 = this;
            r0.resetSync()
            return
    }
}
