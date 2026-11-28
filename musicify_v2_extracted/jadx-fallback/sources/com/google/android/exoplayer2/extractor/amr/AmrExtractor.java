package com.google.android.exoplayer2.extractor.amr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AmrExtractor implements com.google.android.exoplayer2.extractor.Extractor {
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
    public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING = 1;
    private static final int MAX_FRAME_SIZE_BYTES = 0;
    private static final int NUM_SAME_SIZE_CONSTANT_BIT_RATE_THRESHOLD = 20;
    private static final int SAMPLE_RATE_NB = 8000;
    private static final int SAMPLE_RATE_WB = 16000;
    private static final int SAMPLE_TIME_PER_FRAME_US = 20000;
    private static final byte[] amrSignatureNb = null;
    private static final byte[] amrSignatureWb = null;
    private static final int[] frameSizeBytesByTypeNb = null;
    private static final int[] frameSizeBytesByTypeWb = null;
    private int currentSampleBytesRemaining;
    private int currentSampleSize;
    private long currentSampleTimeUs;
    private com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
    private long firstSamplePosition;
    private int firstSampleSize;
    private final int flags;
    private boolean hasOutputFormat;
    private boolean hasOutputSeekMap;
    private boolean isWideBand;
    private int numSamplesWithSameSize;
    private final byte[] scratch;
    private com.google.android.exoplayer2.extractor.SeekMap seekMap;
    private long timeOffsetUs;
    private com.google.android.exoplayer2.extractor.TrackOutput trackOutput;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    static {
            r0 = 16
            r1 = 1
            J3.J r2 = new J3.J
            r2.<init>(r1)
            com.google.android.exoplayer2.extractor.amr.AmrExtractor.FACTORY = r2
            int[] r1 = new int[r0]
            r1 = {x0030: FILL_ARRAY_DATA , data: [13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1} // fill-array
            com.google.android.exoplayer2.extractor.amr.AmrExtractor.frameSizeBytesByTypeNb = r1
            int[] r0 = new int[r0]
            r0 = {x0054: FILL_ARRAY_DATA , data: [18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1} // fill-array
            com.google.android.exoplayer2.extractor.amr.AmrExtractor.frameSizeBytesByTypeWb = r0
            java.lang.String r1 = "#!AMR\n"
            byte[] r1 = com.google.android.exoplayer2.util.Util.getUtf8Bytes(r1)
            com.google.android.exoplayer2.extractor.amr.AmrExtractor.amrSignatureNb = r1
            java.lang.String r1 = "#!AMR-WB\n"
            byte[] r1 = com.google.android.exoplayer2.util.Util.getUtf8Bytes(r1)
            com.google.android.exoplayer2.extractor.amr.AmrExtractor.amrSignatureWb = r1
            r1 = 8
            r0 = r0[r1]
            com.google.android.exoplayer2.extractor.amr.AmrExtractor.MAX_FRAME_SIZE_BYTES = r0
            return
    }

    public AmrExtractor() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public AmrExtractor(int r1) {
            r0 = this;
            r0.<init>()
            r0.flags = r1
            r1 = 1
            byte[] r1 = new byte[r1]
            r0.scratch = r1
            r1 = -1
            r0.firstSampleSize = r1
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    public static byte[] amrSignatureNb() {
            byte[] r0 = com.google.android.exoplayer2.extractor.amr.AmrExtractor.amrSignatureNb
            int r1 = r0.length
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)
            return r0
    }

    public static byte[] amrSignatureWb() {
            byte[] r0 = com.google.android.exoplayer2.extractor.amr.AmrExtractor.amrSignatureWb
            int r1 = r0.length
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)
            return r0
    }

    public static int frameSizeBytesByTypeNb(int r1) {
            int[] r0 = com.google.android.exoplayer2.extractor.amr.AmrExtractor.frameSizeBytesByTypeNb
            r1 = r0[r1]
            return r1
    }

    public static int frameSizeBytesByTypeWb(int r1) {
            int[] r0 = com.google.android.exoplayer2.extractor.amr.AmrExtractor.frameSizeBytesByTypeWb
            r1 = r0[r1]
            return r1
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
            int r0 = r10.firstSampleSize
            r1 = 20000(0x4e20, double:9.8813E-320)
            int r8 = getBitrateFromFrameSize(r0, r1)
            com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap r3 = new com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap
            long r6 = r10.firstSamplePosition
            int r9 = r10.firstSampleSize
            r4 = r11
            r3.<init>(r4, r6, r8, r9)
            return r3
    }

    private int getFrameSizeInBytes(int r4) throws com.google.android.exoplayer2.ParserException {
            r3 = this;
            boolean r0 = r3.isValidFrameType(r4)
            if (r0 != 0) goto L2b
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal AMR "
            r1.<init>(r2)
            boolean r3 = r3.isWideBand
            if (r3 == 0) goto L16
            java.lang.String r3 = "WB"
            goto L18
        L16:
            java.lang.String r3 = "NB"
        L18:
            r1.append(r3)
            java.lang.String r3 = " frame type "
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L2b:
            boolean r3 = r3.isWideBand
            if (r3 == 0) goto L34
            int[] r3 = com.google.android.exoplayer2.extractor.amr.AmrExtractor.frameSizeBytesByTypeWb
            r3 = r3[r4]
            return r3
        L34:
            int[] r3 = com.google.android.exoplayer2.extractor.amr.AmrExtractor.frameSizeBytesByTypeNb
            r3 = r3[r4]
            return r3
    }

    private boolean isNarrowBandValidFrameType(int r1) {
            r0 = this;
            boolean r0 = r0.isWideBand
            if (r0 != 0) goto Le
            r0 = 12
            if (r1 < r0) goto Lc
            r0 = 14
            if (r1 <= r0) goto Le
        Lc:
            r0 = 1
            return r0
        Le:
            r0 = 0
            return r0
    }

    private boolean isValidFrameType(int r2) {
            r1 = this;
            if (r2 < 0) goto L14
            r0 = 15
            if (r2 > r0) goto L14
            boolean r0 = r1.isWideBandValidFrameType(r2)
            if (r0 != 0) goto L12
            boolean r1 = r1.isNarrowBandValidFrameType(r2)
            if (r1 == 0) goto L14
        L12:
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    private boolean isWideBandValidFrameType(int r1) {
            r0 = this;
            boolean r0 = r0.isWideBand
            if (r0 == 0) goto Le
            r0 = 10
            if (r1 < r0) goto Lc
            r0 = 13
            if (r1 <= r0) goto Le
        Lc:
            r0 = 1
            return r0
        Le:
            r0 = 0
            return r0
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.amr.AmrExtractor r0 = new com.google.android.exoplayer2.extractor.amr.AmrExtractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
    }

    private void maybeOutputFormat() {
            r14 = this;
            boolean r0 = r14.hasOutputFormat
            if (r0 != 0) goto L2f
            r0 = 1
            r14.hasOutputFormat = r0
            boolean r0 = r14.isWideBand
            if (r0 == 0) goto Lf
            java.lang.String r1 = "audio/amr-wb"
        Ld:
            r3 = r1
            goto L12
        Lf:
            java.lang.String r1 = "audio/3gpp"
            goto Ld
        L12:
            if (r0 == 0) goto L18
            r0 = 16000(0x3e80, float:2.2421E-41)
        L16:
            r8 = r0
            goto L1b
        L18:
            r0 = 8000(0x1f40, float:1.121E-41)
            goto L16
        L1b:
            com.google.android.exoplayer2.extractor.TrackOutput r14 = r14.trackOutput
            int r6 = com.google.android.exoplayer2.extractor.amr.AmrExtractor.MAX_FRAME_SIZE_BYTES
            r12 = 0
            r13 = 0
            r2 = 0
            r4 = 0
            r5 = -1
            r7 = 1
            r9 = -1
            r10 = 0
            r11 = 0
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.format(r0)
        L2f:
            return
    }

    private void maybeOutputSeekMap(long r5, int r7) {
            r4 = this;
            boolean r0 = r4.hasOutputSeekMap
            if (r0 == 0) goto L5
            goto L24
        L5:
            int r0 = r4.flags
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto L33
            r2 = -1
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L33
            int r0 = r4.firstSampleSize
            r2 = -1
            if (r0 == r2) goto L1b
            int r3 = r4.currentSampleSize
            if (r0 == r3) goto L1b
            goto L33
        L1b:
            int r0 = r4.numSamplesWithSameSize
            r3 = 20
            if (r0 >= r3) goto L25
            if (r7 != r2) goto L24
            goto L25
        L24:
            return
        L25:
            com.google.android.exoplayer2.extractor.SeekMap r5 = r4.getConstantBitrateSeekMap(r5)
            r4.seekMap = r5
            com.google.android.exoplayer2.extractor.ExtractorOutput r6 = r4.extractorOutput
            r6.seekMap(r5)
            r4.hasOutputSeekMap = r1
            return
        L33:
            com.google.android.exoplayer2.extractor.SeekMap$Unseekable r5 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.<init>(r6)
            r4.seekMap = r5
            com.google.android.exoplayer2.extractor.ExtractorOutput r6 = r4.extractorOutput
            r6.seekMap(r5)
            r4.hasOutputSeekMap = r1
            return
    }

    private boolean peekAmrSignature(com.google.android.exoplayer2.extractor.ExtractorInput r3, byte[] r4) throws java.io.IOException, java.lang.InterruptedException {
            r2 = this;
            r3.resetPeekPosition()
            int r2 = r4.length
            byte[] r2 = new byte[r2]
            r0 = 0
            int r1 = r4.length
            r3.peekFully(r2, r0, r1)
            boolean r2 = java.util.Arrays.equals(r2, r4)
            return r2
    }

    private int peekNextSampleSize(com.google.android.exoplayer2.extractor.ExtractorInput r4) throws java.io.IOException, java.lang.InterruptedException {
            r3 = this;
            r4.resetPeekPosition()
            byte[] r0 = r3.scratch
            r1 = 1
            r2 = 0
            r4.peekFully(r0, r2, r1)
            byte[] r4 = r3.scratch
            r4 = r4[r2]
            r0 = r4 & 131(0x83, float:1.84E-43)
            if (r0 > 0) goto L1b
            int r4 = r4 >> 3
            r4 = r4 & 15
            int r3 = r3.getFrameSizeInBytes(r4)
            return r3
        L1b:
            com.google.android.exoplayer2.ParserException r3 = new com.google.android.exoplayer2.ParserException
            java.lang.String r0 = "Invalid padding bits for frame header "
            java.lang.String r4 = F9.c.a(r4, r0)
            r3.<init>(r4)
            throw r3
    }

    private boolean readAmrHeader(com.google.android.exoplayer2.extractor.ExtractorInput r5) throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            byte[] r0 = com.google.android.exoplayer2.extractor.amr.AmrExtractor.amrSignatureNb
            boolean r1 = r4.peekAmrSignature(r5, r0)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L11
            r4.isWideBand = r2
            int r4 = r0.length
            r5.skipFully(r4)
            return r3
        L11:
            byte[] r0 = com.google.android.exoplayer2.extractor.amr.AmrExtractor.amrSignatureWb
            boolean r1 = r4.peekAmrSignature(r5, r0)
            if (r1 == 0) goto L20
            r4.isWideBand = r3
            int r4 = r0.length
            r5.skipFully(r4)
            return r3
        L20:
            return r2
    }

    private int readSample(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            int r0 = r8.currentSampleBytesRemaining
            r1 = 1
            r2 = -1
            if (r0 != 0) goto L29
            int r0 = r8.peekNextSampleSize(r9)     // Catch: java.io.EOFException -> L28
            r8.currentSampleSize = r0     // Catch: java.io.EOFException -> L28
            r8.currentSampleBytesRemaining = r0
            int r0 = r8.firstSampleSize
            if (r0 != r2) goto L1c
            long r3 = r9.getPosition()
            r8.firstSamplePosition = r3
            int r0 = r8.currentSampleSize
            r8.firstSampleSize = r0
        L1c:
            int r0 = r8.firstSampleSize
            int r3 = r8.currentSampleSize
            if (r0 != r3) goto L29
            int r0 = r8.numSamplesWithSameSize
            int r0 = r0 + r1
            r8.numSamplesWithSameSize = r0
            goto L29
        L28:
            return r2
        L29:
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r8.trackOutput
            int r3 = r8.currentSampleBytesRemaining
            int r9 = r0.sampleData(r9, r3, r1)
            if (r9 != r2) goto L34
            return r2
        L34:
            int r0 = r8.currentSampleBytesRemaining
            int r0 = r0 - r9
            r8.currentSampleBytesRemaining = r0
            r9 = 0
            if (r0 <= 0) goto L3d
            return r9
        L3d:
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r8.trackOutput
            long r2 = r8.timeOffsetUs
            long r4 = r8.currentSampleTimeUs
            long r2 = r2 + r4
            int r5 = r8.currentSampleSize
            r6 = 0
            r7 = 0
            r4 = 1
            r1.sampleMetadata(r2, r4, r5, r6, r7)
            long r0 = r8.currentSampleTimeUs
            r2 = 20000(0x4e20, double:9.8813E-320)
            long r0 = r0 + r2
            r8.currentSampleTimeUs = r0
            return r9
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(com.google.android.exoplayer2.extractor.ExtractorOutput r3) {
            r2 = this;
            r2.extractorOutput = r3
            r0 = 0
            r1 = 1
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r3.track(r0, r1)
            r2.trackOutput = r0
            r3.endTracks()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r5, com.google.android.exoplayer2.extractor.PositionHolder r6) throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            long r0 = r5.getPosition()
            r2 = 0
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L19
            boolean r6 = r4.readAmrHeader(r5)
            if (r6 == 0) goto L11
            goto L19
        L11:
            com.google.android.exoplayer2.ParserException r4 = new com.google.android.exoplayer2.ParserException
            java.lang.String r5 = "Could not find AMR header."
            r4.<init>(r5)
            throw r4
        L19:
            r4.maybeOutputFormat()
            int r6 = r4.readSample(r5)
            long r0 = r5.getLength()
            r4.maybeOutputSeekMap(r0, r6)
            return r6
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long r3, long r5) {
            r2 = this;
            r5 = 0
            r2.currentSampleTimeUs = r5
            r0 = 0
            r2.currentSampleSize = r0
            r2.currentSampleBytesRemaining = r0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L1c
            com.google.android.exoplayer2.extractor.SeekMap r0 = r2.seekMap
            boolean r1 = r0 instanceof com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap
            if (r1 == 0) goto L1c
            com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap r0 = (com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap) r0
            long r3 = r0.getTimeUsAtPosition(r3)
            r2.timeOffsetUs = r3
            return
        L1c:
            r2.timeOffsetUs = r5
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException {
            r0 = this;
            boolean r0 = r0.readAmrHeader(r1)
            return r0
    }
}
