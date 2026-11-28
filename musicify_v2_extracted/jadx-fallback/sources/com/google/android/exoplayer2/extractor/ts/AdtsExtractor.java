package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AdtsExtractor implements com.google.android.exoplayer2.extractor.Extractor {
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
    public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING = 1;
    private static final int MAX_PACKET_SIZE = 2048;
    private static final int MAX_SNIFF_BYTES = 8192;
    private static final int NUM_FRAMES_FOR_AVERAGE_FRAME_SIZE = 1000;
    private int averageFrameSize;
    private com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
    private long firstFramePosition;
    private long firstSampleTimestampUs;
    private final int flags;
    private boolean hasCalculatedAverageFrameSize;
    private boolean hasOutputSeekMap;
    private final com.google.android.exoplayer2.util.ParsableByteArray packetBuffer;
    private final com.google.android.exoplayer2.extractor.ts.AdtsReader reader;
    private final com.google.android.exoplayer2.util.ParsableByteArray scratch;
    private final com.google.android.exoplayer2.util.ParsableBitArray scratchBits;
    private boolean startedPacket;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    static {
            F9.c r0 = new F9.c
            r0.<init>()
            com.google.android.exoplayer2.extractor.ts.AdtsExtractor.FACTORY = r0
            return
    }

    public AdtsExtractor() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public AdtsExtractor(int r3) {
            r2 = this;
            r2.<init>()
            r2.flags = r3
            com.google.android.exoplayer2.extractor.ts.AdtsReader r3 = new com.google.android.exoplayer2.extractor.ts.AdtsReader
            r0 = 1
            r3.<init>(r0)
            r2.reader = r3
            com.google.android.exoplayer2.util.ParsableByteArray r3 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0 = 2048(0x800, float:2.87E-42)
            r3.<init>(r0)
            r2.packetBuffer = r3
            r3 = -1
            r2.averageFrameSize = r3
            r0 = -1
            r2.firstFramePosition = r0
            com.google.android.exoplayer2.util.ParsableByteArray r3 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0 = 10
            r3.<init>(r0)
            r2.scratch = r3
            com.google.android.exoplayer2.util.ParsableBitArray r0 = new com.google.android.exoplayer2.util.ParsableBitArray
            byte[] r3 = r3.data
            r0.<init>(r3)
            r2.scratchBits = r0
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    private void calculateAverageFrameSize(com.google.android.exoplayer2.extractor.ExtractorInput r10) throws java.io.IOException, java.lang.InterruptedException {
            r9 = this;
            boolean r0 = r9.hasCalculatedAverageFrameSize
            if (r0 == 0) goto L5
            return
        L5:
            r0 = -1
            r9.averageFrameSize = r0
            r10.resetPeekPosition()
            long r1 = r10.getPosition()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L18
            r9.peekId3Header(r10)
        L18:
            r1 = 0
            r2 = r1
        L1a:
            r5 = 1
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r9.scratch     // Catch: java.io.EOFException -> L72
            byte[] r6 = r6.data     // Catch: java.io.EOFException -> L72
            r7 = 2
            boolean r6 = r10.peekFully(r6, r1, r7, r5)     // Catch: java.io.EOFException -> L72
            if (r6 == 0) goto L72
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r9.scratch     // Catch: java.io.EOFException -> L72
            r6.setPosition(r1)     // Catch: java.io.EOFException -> L72
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r9.scratch     // Catch: java.io.EOFException -> L72
            int r6 = r6.readUnsignedShort()     // Catch: java.io.EOFException -> L72
            boolean r6 = com.google.android.exoplayer2.extractor.ts.AdtsReader.isAdtsSyncWord(r6)     // Catch: java.io.EOFException -> L72
            if (r6 != 0) goto L38
            goto L73
        L38:
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r9.scratch     // Catch: java.io.EOFException -> L72
            byte[] r6 = r6.data     // Catch: java.io.EOFException -> L72
            r7 = 4
            boolean r6 = r10.peekFully(r6, r1, r7, r5)     // Catch: java.io.EOFException -> L72
            if (r6 != 0) goto L44
            goto L72
        L44:
            com.google.android.exoplayer2.util.ParsableBitArray r6 = r9.scratchBits     // Catch: java.io.EOFException -> L72
            r7 = 14
            r6.setPosition(r7)     // Catch: java.io.EOFException -> L72
            com.google.android.exoplayer2.util.ParsableBitArray r6 = r9.scratchBits     // Catch: java.io.EOFException -> L72
            r7 = 13
            int r6 = r6.readBits(r7)     // Catch: java.io.EOFException -> L72
            r7 = 6
            if (r6 <= r7) goto L68
            long r7 = (long) r6     // Catch: java.io.EOFException -> L72
            long r3 = r3 + r7
            int r2 = r2 + 1
            r7 = 1000(0x3e8, float:1.401E-42)
            if (r2 != r7) goto L5f
            goto L67
        L5f:
            int r6 = r6 + (-6)
            boolean r6 = r10.advancePeekPosition(r6, r5)     // Catch: java.io.EOFException -> L72
            if (r6 != 0) goto L1a
        L67:
            goto L72
        L68:
            r9.hasCalculatedAverageFrameSize = r5     // Catch: java.io.EOFException -> L72
            com.google.android.exoplayer2.ParserException r1 = new com.google.android.exoplayer2.ParserException     // Catch: java.io.EOFException -> L72
            java.lang.String r6 = "Malformed ADTS stream"
            r1.<init>(r6)     // Catch: java.io.EOFException -> L72
            throw r1     // Catch: java.io.EOFException -> L72
        L72:
            r1 = r2
        L73:
            r10.resetPeekPosition()
            if (r1 <= 0) goto L7e
            long r0 = (long) r1
            long r3 = r3 / r0
            int r10 = (int) r3
            r9.averageFrameSize = r10
            goto L80
        L7e:
            r9.averageFrameSize = r0
        L80:
            r9.hasCalculatedAverageFrameSize = r5
            return
    }

    private static int getBitrateFromFrameSize(int r4, long r5) {
            int r4 = r4 * 8
            long r0 = (long) r4
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r2
            long r0 = r0 / r5
            int r4 = (int) r0
            return r4
    }

    private com.google.android.exoplayer2.extractor.SeekMap getConstantBitrateSeekMap(long r11) {
            r10 = this;
            int r0 = r10.averageFrameSize
            com.google.android.exoplayer2.extractor.ts.AdtsReader r1 = r10.reader
            long r1 = r1.getSampleDurationUs()
            int r8 = getBitrateFromFrameSize(r0, r1)
            com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap r3 = new com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap
            long r6 = r10.firstFramePosition
            int r9 = r10.averageFrameSize
            r4 = r11
            r3.<init>(r4, r6, r8, r9)
            return r3
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.ts.AdtsExtractor r0 = new com.google.android.exoplayer2.extractor.ts.AdtsExtractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
    }

    private void maybeOutputSeekMap(long r6, boolean r8, boolean r9) {
            r5 = this;
            boolean r0 = r5.hasOutputSeekMap
            if (r0 == 0) goto L5
            goto L22
        L5:
            r0 = 1
            if (r8 == 0) goto Le
            int r8 = r5.averageFrameSize
            if (r8 <= 0) goto Le
            r8 = r0
            goto Lf
        Le:
            r8 = 0
        Lf:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r8 == 0) goto L23
            com.google.android.exoplayer2.extractor.ts.AdtsReader r3 = r5.reader
            long r3 = r3.getSampleDurationUs()
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L23
            if (r9 != 0) goto L23
        L22:
            return
        L23:
            com.google.android.exoplayer2.extractor.ExtractorOutput r9 = r5.extractorOutput
            java.lang.Object r9 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r9)
            com.google.android.exoplayer2.extractor.ExtractorOutput r9 = (com.google.android.exoplayer2.extractor.ExtractorOutput) r9
            if (r8 == 0) goto L3f
            com.google.android.exoplayer2.extractor.ts.AdtsReader r8 = r5.reader
            long r3 = r8.getSampleDurationUs()
            int r8 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r8 == 0) goto L3f
            com.google.android.exoplayer2.extractor.SeekMap r6 = r5.getConstantBitrateSeekMap(r6)
            r9.seekMap(r6)
            goto L47
        L3f:
            com.google.android.exoplayer2.extractor.SeekMap$Unseekable r6 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
            r6.<init>(r1)
            r9.seekMap(r6)
        L47:
            r5.hasOutputSeekMap = r0
            return
    }

    private int peekId3Header(com.google.android.exoplayer2.extractor.ExtractorInput r7) throws java.io.IOException, java.lang.InterruptedException {
            r6 = this;
            r0 = 0
            r1 = r0
        L2:
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r6.scratch
            byte[] r2 = r2.data
            r3 = 10
            r7.peekFully(r2, r0, r3)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r6.scratch
            r2.setPosition(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r6.scratch
            int r2 = r2.readUnsignedInt24()
            r3 = 4801587(0x494433, float:6.728456E-39)
            if (r2 == r3) goto L2d
            r7.resetPeekPosition()
            r7.advancePeekPosition(r1)
            long r2 = r6.firstFramePosition
            r4 = -1
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 != 0) goto L2c
            long r2 = (long) r1
            r6.firstFramePosition = r2
        L2c:
            return r1
        L2d:
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r6.scratch
            r3 = 3
            r2.skipBytes(r3)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r6.scratch
            int r2 = r2.readSynchSafeInt()
            int r3 = r2 + 10
            int r1 = r1 + r3
            r7.advancePeekPosition(r2)
            goto L2
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(com.google.android.exoplayer2.extractor.ExtractorOutput r4) {
            r3 = this;
            r3.extractorOutput = r4
            com.google.android.exoplayer2.extractor.ts.AdtsReader r3 = r3.reader
            com.google.android.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator r0 = new com.google.android.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
            r1 = 0
            r2 = 1
            r0.<init>(r1, r2)
            r3.createTracks(r4, r0)
            r4.endTracks()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r7, com.google.android.exoplayer2.extractor.PositionHolder r8) throws java.io.IOException, java.lang.InterruptedException {
            r6 = this;
            long r0 = r7.getLength()
            int r8 = r6.flags
            r2 = 1
            r8 = r8 & r2
            r3 = 0
            if (r8 == 0) goto L13
            r4 = -1
            int r8 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r8 == 0) goto L13
            r8 = r2
            goto L14
        L13:
            r8 = r3
        L14:
            if (r8 == 0) goto L19
            r6.calculateAverageFrameSize(r7)
        L19:
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r6.packetBuffer
            byte[] r4 = r4.data
            r5 = 2048(0x800, float:2.87E-42)
            int r7 = r7.read(r4, r3, r5)
            r4 = -1
            if (r7 != r4) goto L28
            r5 = r2
            goto L29
        L28:
            r5 = r3
        L29:
            r6.maybeOutputSeekMap(r0, r8, r5)
            if (r5 == 0) goto L2f
            return r4
        L2f:
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r6.packetBuffer
            r8.setPosition(r3)
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r6.packetBuffer
            r8.setLimit(r7)
            boolean r7 = r6.startedPacket
            if (r7 != 0) goto L47
            com.google.android.exoplayer2.extractor.ts.AdtsReader r7 = r6.reader
            long r0 = r6.firstSampleTimestampUs
            r8 = 4
            r7.packetStarted(r0, r8)
            r6.startedPacket = r2
        L47:
            com.google.android.exoplayer2.extractor.ts.AdtsReader r7 = r6.reader
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r6.packetBuffer
            r7.consume(r6)
            return r3
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long r1, long r3) {
            r0 = this;
            r1 = 0
            r0.startedPacket = r1
            com.google.android.exoplayer2.extractor.ts.AdtsReader r1 = r0.reader
            r1.seek()
            r0.firstSampleTimestampUs = r3
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            int r0 = r8.peekId3Header(r9)
            r1 = 0
            r3 = r0
        L6:
            r2 = r1
            r4 = r2
        L8:
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.scratch
            byte[] r5 = r5.data
            r6 = 2
            r9.peekFully(r5, r1, r6)
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.scratch
            r5.setPosition(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.scratch
            int r5 = r5.readUnsignedShort()
            boolean r5 = com.google.android.exoplayer2.extractor.ts.AdtsReader.isAdtsSyncWord(r5)
            if (r5 != 0) goto L31
            r9.resetPeekPosition()
            int r3 = r3 + 1
            int r2 = r3 - r0
            r4 = 8192(0x2000, float:1.148E-41)
            if (r2 < r4) goto L2d
            return r1
        L2d:
            r9.advancePeekPosition(r3)
            goto L6
        L31:
            r5 = 1
            int r2 = r2 + r5
            r6 = 4
            if (r2 < r6) goto L3b
            r7 = 188(0xbc, float:2.63E-43)
            if (r4 <= r7) goto L3b
            return r5
        L3b:
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.scratch
            byte[] r5 = r5.data
            r9.peekFully(r5, r1, r6)
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r8.scratchBits
            r6 = 14
            r5.setPosition(r6)
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r8.scratchBits
            r6 = 13
            int r5 = r5.readBits(r6)
            r6 = 6
            if (r5 > r6) goto L55
            return r1
        L55:
            int r6 = r5 + (-6)
            r9.advancePeekPosition(r6)
            int r4 = r4 + r5
            goto L8
    }
}
