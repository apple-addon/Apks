package com.google.android.exoplayer2.extractor.mp3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Mp3Extractor implements com.google.android.exoplayer2.extractor.Extractor {
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
    public static final int FLAG_DISABLE_ID3_METADATA = 2;
    public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING = 1;
    private static final int MAX_SNIFF_BYTES = 16384;
    private static final int MAX_SYNC_BYTES = 131072;
    private static final int MPEG_AUDIO_HEADER_MASK = -128000;
    private static final com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate REQUIRED_ID3_FRAME_PREDICATE = null;
    private static final int SCRATCH_LENGTH = 10;
    private static final int SEEK_HEADER_INFO = 1231971951;
    private static final int SEEK_HEADER_UNSET = 0;
    private static final int SEEK_HEADER_VBRI = 1447187017;
    private static final int SEEK_HEADER_XING = 1483304551;
    private long basisTimeUs;
    private boolean disableSeeking;
    private com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
    private long firstSamplePosition;
    private final int flags;
    private final long forcedFirstSampleTimestampUs;
    private final com.google.android.exoplayer2.extractor.GaplessInfoHolder gaplessInfoHolder;
    private final com.google.android.exoplayer2.extractor.Id3Peeker id3Peeker;
    private com.google.android.exoplayer2.metadata.Metadata metadata;
    private int sampleBytesRemaining;
    private long samplesRead;
    private final com.google.android.exoplayer2.util.ParsableByteArray scratch;
    private com.google.android.exoplayer2.extractor.mp3.Seeker seeker;
    private final com.google.android.exoplayer2.extractor.MpegAudioHeader synchronizedHeader;
    private int synchronizedHeaderData;
    private com.google.android.exoplayer2.extractor.TrackOutput trackOutput;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    static {
            J3.F r0 = new J3.F
            r1 = 6
            r0.<init>(r1)
            com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.FACTORY = r0
            J3.G r0 = new J3.G
            r1 = 7
            r0.<init>(r1)
            com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.REQUIRED_ID3_FRAME_PREDICATE = r0
            return
    }

    public Mp3Extractor() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public Mp3Extractor(int r3) {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.<init>(r3, r0)
            return
    }

    public Mp3Extractor(int r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.flags = r1
            r0.forcedFirstSampleTimestampUs = r2
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            r2 = 10
            r1.<init>(r2)
            r0.scratch = r1
            com.google.android.exoplayer2.extractor.MpegAudioHeader r1 = new com.google.android.exoplayer2.extractor.MpegAudioHeader
            r1.<init>()
            r0.synchronizedHeader = r1
            com.google.android.exoplayer2.extractor.GaplessInfoHolder r1 = new com.google.android.exoplayer2.extractor.GaplessInfoHolder
            r1.<init>()
            r0.gaplessInfoHolder = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.basisTimeUs = r1
            com.google.android.exoplayer2.extractor.Id3Peeker r1 = new com.google.android.exoplayer2.extractor.Id3Peeker
            r1.<init>()
            r0.id3Peeker = r1
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    public static /* synthetic */ boolean b(int r0, int r1, int r2, int r3, int r4) {
            boolean r0 = lambda$static$1(r0, r1, r2, r3, r4)
            return r0
    }

    private com.google.android.exoplayer2.extractor.mp3.Seeker getConstantBitrateSeeker(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratch
            byte[] r0 = r0.data
            r1 = 4
            r2 = 0
            r9.peekFully(r0, r2, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratch
            r0.setPosition(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r8.scratch
            int r0 = r0.readInt()
            com.google.android.exoplayer2.extractor.MpegAudioHeader r1 = r8.synchronizedHeader
            com.google.android.exoplayer2.extractor.MpegAudioHeader.populateHeader(r0, r1)
            com.google.android.exoplayer2.extractor.mp3.ConstantBitrateSeeker r2 = new com.google.android.exoplayer2.extractor.mp3.ConstantBitrateSeeker
            long r3 = r9.getLength()
            long r5 = r9.getPosition()
            com.google.android.exoplayer2.extractor.MpegAudioHeader r7 = r8.synchronizedHeader
            r2.<init>(r3, r5, r7)
            return r2
    }

    private static int getSeekFrameHeader(com.google.android.exoplayer2.util.ParsableByteArray r2, int r3) {
            int r0 = r2.limit()
            int r1 = r3 + 4
            if (r0 < r1) goto L1a
            r2.setPosition(r3)
            int r3 = r2.readInt()
            r0 = 1483304551(0x58696e67, float:1.02664153E15)
            if (r3 == r0) goto L19
            r0 = 1231971951(0x496e666f, float:976486.94)
            if (r3 != r0) goto L1a
        L19:
            return r3
        L1a:
            int r3 = r2.limit()
            r0 = 40
            if (r3 < r0) goto L31
            r3 = 36
            r2.setPosition(r3)
            int r2 = r2.readInt()
            r3 = 1447187017(0x56425249, float:5.3414667E13)
            if (r2 != r3) goto L31
            return r3
        L31:
            r2 = 0
            return r2
    }

    private static boolean headersMatch(int r4, long r5) {
            r0 = -128000(0xfffffffffffe0c00, float:NaN)
            r4 = r4 & r0
            long r0 = (long) r4
            r2 = -128000(0xfffffffffffe0c00, double:NaN)
            long r4 = r5 & r2
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L10
            r4 = 1
            return r4
        L10:
            r4 = 0
            return r4
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.mp3.Mp3Extractor r0 = new com.google.android.exoplayer2.extractor.mp3.Mp3Extractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
    }

    private static /* synthetic */ boolean lambda$static$1(int r3, int r4, int r5, int r6, int r7) {
            r0 = 67
            r1 = 2
            r2 = 77
            if (r4 != r0) goto L11
            r0 = 79
            if (r5 != r0) goto L11
            if (r6 != r2) goto L11
            if (r7 == r2) goto L1f
            if (r3 == r1) goto L1f
        L11:
            if (r4 != r2) goto L21
            r4 = 76
            if (r5 != r4) goto L21
            if (r6 != r4) goto L21
            r4 = 84
            if (r7 == r4) goto L1f
            if (r3 != r1) goto L21
        L1f:
            r3 = 1
            return r3
        L21:
            r3 = 0
            return r3
    }

    private static com.google.android.exoplayer2.extractor.mp3.MlltSeeker maybeHandleSeekMetadata(com.google.android.exoplayer2.metadata.Metadata r4, long r5) {
            if (r4 == 0) goto L1b
            int r0 = r4.length()
            r1 = 0
        L7:
            if (r1 >= r0) goto L1b
            com.google.android.exoplayer2.metadata.Metadata$Entry r2 = r4.get(r1)
            boolean r3 = r2 instanceof com.google.android.exoplayer2.metadata.id3.MlltFrame
            if (r3 == 0) goto L18
            com.google.android.exoplayer2.metadata.id3.MlltFrame r2 = (com.google.android.exoplayer2.metadata.id3.MlltFrame) r2
            com.google.android.exoplayer2.extractor.mp3.MlltSeeker r4 = com.google.android.exoplayer2.extractor.mp3.MlltSeeker.create(r5, r2)
            return r4
        L18:
            int r1 = r1 + 1
            goto L7
        L1b:
            r4 = 0
            return r4
    }

    private com.google.android.exoplayer2.extractor.mp3.Seeker maybeReadSeekFrame(com.google.android.exoplayer2.extractor.ExtractorInput r11) throws java.io.IOException, java.lang.InterruptedException {
            r10 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            com.google.android.exoplayer2.extractor.MpegAudioHeader r0 = r10.synchronizedHeader
            int r0 = r0.frameSize
            r5.<init>(r0)
            byte[] r0 = r5.data
            com.google.android.exoplayer2.extractor.MpegAudioHeader r1 = r10.synchronizedHeader
            int r1 = r1.frameSize
            r6 = 0
            r11.peekFully(r0, r6, r1)
            com.google.android.exoplayer2.extractor.MpegAudioHeader r0 = r10.synchronizedHeader
            int r1 = r0.version
            r2 = 1
            r1 = r1 & r2
            r3 = 21
            if (r1 == 0) goto L25
            int r0 = r0.channels
            if (r0 == r2) goto L23
            r3 = 36
        L23:
            r7 = r3
            goto L2d
        L25:
            int r0 = r0.channels
            if (r0 == r2) goto L2a
            goto L23
        L2a:
            r3 = 13
            goto L23
        L2d:
            int r8 = getSeekFrameHeader(r5, r7)
            r0 = 1483304551(0x58696e67, float:1.02664153E15)
            r9 = 1231971951(0x496e666f, float:976486.94)
            if (r8 == r0) goto L5c
            if (r8 != r9) goto L3c
            goto L5c
        L3c:
            r0 = 1447187017(0x56425249, float:5.3414667E13)
            if (r8 != r0) goto L57
            long r0 = r11.getLength()
            long r2 = r11.getPosition()
            com.google.android.exoplayer2.extractor.MpegAudioHeader r4 = r10.synchronizedHeader
            com.google.android.exoplayer2.extractor.mp3.VbriSeeker r0 = com.google.android.exoplayer2.extractor.mp3.VbriSeeker.create(r0, r2, r4, r5)
            com.google.android.exoplayer2.extractor.MpegAudioHeader r10 = r10.synchronizedHeader
            int r10 = r10.frameSize
            r11.skipFully(r10)
            return r0
        L57:
            r11.resetPeekPosition()
            r10 = 0
            return r10
        L5c:
            long r0 = r11.getLength()
            long r2 = r11.getPosition()
            com.google.android.exoplayer2.extractor.MpegAudioHeader r4 = r10.synchronizedHeader
            com.google.android.exoplayer2.extractor.mp3.XingSeeker r0 = com.google.android.exoplayer2.extractor.mp3.XingSeeker.create(r0, r2, r4, r5)
            if (r0 == 0) goto L94
            com.google.android.exoplayer2.extractor.GaplessInfoHolder r1 = r10.gaplessInfoHolder
            boolean r1 = r1.hasGaplessInfo()
            if (r1 != 0) goto L94
            r11.resetPeekPosition()
            int r7 = r7 + 141
            r11.advancePeekPosition(r7)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.scratch
            byte[] r1 = r1.data
            r2 = 3
            r11.peekFully(r1, r6, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.scratch
            r1.setPosition(r6)
            com.google.android.exoplayer2.extractor.GaplessInfoHolder r1 = r10.gaplessInfoHolder
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r10.scratch
            int r2 = r2.readUnsignedInt24()
            r1.setFromXingHeaderValue(r2)
        L94:
            com.google.android.exoplayer2.extractor.MpegAudioHeader r1 = r10.synchronizedHeader
            int r1 = r1.frameSize
            r11.skipFully(r1)
            if (r0 == 0) goto Laa
            boolean r1 = r0.isSeekable()
            if (r1 != 0) goto Laa
            if (r8 != r9) goto Laa
            com.google.android.exoplayer2.extractor.mp3.Seeker r10 = r10.getConstantBitrateSeeker(r11)
            return r10
        Laa:
            return r0
    }

    private boolean peekEndOfStreamOrHeader(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            com.google.android.exoplayer2.extractor.mp3.Seeker r0 = r8.seeker
            r1 = 1
            if (r0 == 0) goto L1b
            long r2 = r0.getDataEndPosition()
            r4 = -1
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L1b
            long r4 = r9.getPeekPosition()
            r6 = 4
            long r2 = r2 - r6
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L1b
            return r1
        L1b:
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r8.scratch     // Catch: java.io.EOFException -> L27
            byte[] r8 = r8.data     // Catch: java.io.EOFException -> L27
            r0 = 0
            r2 = 4
            boolean r8 = r9.peekFully(r8, r0, r2, r1)     // Catch: java.io.EOFException -> L27
            r8 = r8 ^ r1
            return r8
        L27:
            return r1
    }

    private int readSample(com.google.android.exoplayer2.extractor.ExtractorInput r14) throws java.io.IOException, java.lang.InterruptedException {
            r13 = this;
            int r0 = r13.sampleBytesRemaining
            r1 = 1
            r2 = -1
            r3 = 0
            if (r0 != 0) goto L6b
            r14.resetPeekPosition()
            boolean r0 = r13.peekEndOfStreamOrHeader(r14)
            if (r0 == 0) goto L11
            return r2
        L11:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r13.scratch
            r0.setPosition(r3)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r13.scratch
            int r0 = r0.readInt()
            int r4 = r13.synchronizedHeaderData
            long r4 = (long) r4
            boolean r4 = headersMatch(r0, r4)
            if (r4 == 0) goto L65
            int r4 = com.google.android.exoplayer2.extractor.MpegAudioHeader.getFrameSize(r0)
            if (r4 != r2) goto L2c
            goto L65
        L2c:
            com.google.android.exoplayer2.extractor.MpegAudioHeader r4 = r13.synchronizedHeader
            com.google.android.exoplayer2.extractor.MpegAudioHeader.populateHeader(r0, r4)
            long r4 = r13.basisTimeUs
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L5e
            com.google.android.exoplayer2.extractor.mp3.Seeker r0 = r13.seeker
            long r4 = r14.getPosition()
            long r4 = r0.getTimeUs(r4)
            r13.basisTimeUs = r4
            long r4 = r13.forcedFirstSampleTimestampUs
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 == 0) goto L5e
            com.google.android.exoplayer2.extractor.mp3.Seeker r0 = r13.seeker
            r4 = 0
            long r4 = r0.getTimeUs(r4)
            long r6 = r13.basisTimeUs
            long r8 = r13.forcedFirstSampleTimestampUs
            long r8 = r8 - r4
            long r8 = r8 + r6
            r13.basisTimeUs = r8
        L5e:
            com.google.android.exoplayer2.extractor.MpegAudioHeader r0 = r13.synchronizedHeader
            int r0 = r0.frameSize
            r13.sampleBytesRemaining = r0
            goto L6b
        L65:
            r14.skipFully(r1)
            r13.synchronizedHeaderData = r3
            return r3
        L6b:
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r13.trackOutput
            int r4 = r13.sampleBytesRemaining
            int r14 = r0.sampleData(r14, r4, r1)
            if (r14 != r2) goto L76
            return r2
        L76:
            int r0 = r13.sampleBytesRemaining
            int r0 = r0 - r14
            r13.sampleBytesRemaining = r0
            if (r0 <= 0) goto L7e
            return r3
        L7e:
            long r0 = r13.basisTimeUs
            long r4 = r13.samplesRead
            r6 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 * r6
            com.google.android.exoplayer2.extractor.MpegAudioHeader r14 = r13.synchronizedHeader
            int r2 = r14.sampleRate
            long r6 = (long) r2
            long r4 = r4 / r6
            long r7 = r4 + r0
            com.google.android.exoplayer2.extractor.TrackOutput r6 = r13.trackOutput
            int r10 = r14.frameSize
            r11 = 0
            r12 = 0
            r9 = 1
            r6.sampleMetadata(r7, r9, r10, r11, r12)
            long r0 = r13.samplesRead
            com.google.android.exoplayer2.extractor.MpegAudioHeader r14 = r13.synchronizedHeader
            int r14 = r14.samplesPerFrame
            long r4 = (long) r14
            long r0 = r0 + r4
            r13.samplesRead = r0
            r13.sampleBytesRemaining = r3
            return r3
    }

    private boolean synchronize(com.google.android.exoplayer2.extractor.ExtractorInput r11, boolean r12) throws java.io.IOException, java.lang.InterruptedException {
            r10 = this;
            if (r12 == 0) goto L5
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L7
        L5:
            r0 = 131072(0x20000, float:1.83671E-40)
        L7:
            r11.resetPeekPosition()
            long r1 = r11.getPosition()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 0
            if (r1 != 0) goto L3c
            int r1 = r10.flags
            r1 = r1 & 2
            if (r1 != 0) goto L1d
            r1 = 0
            goto L1f
        L1d:
            com.google.android.exoplayer2.metadata.id3.Id3Decoder$FramePredicate r1 = com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.REQUIRED_ID3_FRAME_PREDICATE
        L1f:
            com.google.android.exoplayer2.extractor.Id3Peeker r3 = r10.id3Peeker
            com.google.android.exoplayer2.metadata.Metadata r1 = r3.peekId3Data(r11, r1)
            r10.metadata = r1
            if (r1 == 0) goto L2e
            com.google.android.exoplayer2.extractor.GaplessInfoHolder r3 = r10.gaplessInfoHolder
            r3.setFromMetadata(r1)
        L2e:
            long r3 = r11.getPeekPosition()
            int r1 = (int) r3
            if (r12 != 0) goto L38
            r11.skipFully(r1)
        L38:
            r3 = r2
        L39:
            r4 = r3
            r5 = r4
            goto L3f
        L3c:
            r1 = r2
            r3 = r1
            goto L39
        L3f:
            boolean r6 = r10.peekEndOfStreamOrHeader(r11)
            r7 = 1
            if (r6 == 0) goto L4f
            if (r4 <= 0) goto L49
            goto L99
        L49:
            java.io.EOFException r10 = new java.io.EOFException
            r10.<init>()
            throw r10
        L4f:
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.scratch
            r6.setPosition(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.scratch
            int r6 = r6.readInt()
            if (r3 == 0) goto L63
            long r8 = (long) r3
            boolean r8 = headersMatch(r6, r8)
            if (r8 == 0) goto L6a
        L63:
            int r8 = com.google.android.exoplayer2.extractor.MpegAudioHeader.getFrameSize(r6)
            r9 = -1
            if (r8 != r9) goto L8b
        L6a:
            int r3 = r5 + 1
            if (r5 != r0) goto L79
            if (r12 == 0) goto L71
            return r2
        L71:
            com.google.android.exoplayer2.ParserException r10 = new com.google.android.exoplayer2.ParserException
            java.lang.String r11 = "Searched too many bytes."
            r10.<init>(r11)
            throw r10
        L79:
            if (r12 == 0) goto L84
            r11.resetPeekPosition()
            int r4 = r1 + r3
            r11.advancePeekPosition(r4)
            goto L87
        L84:
            r11.skipFully(r7)
        L87:
            r4 = r2
            r5 = r3
            r3 = r4
            goto L3f
        L8b:
            int r4 = r4 + 1
            if (r4 != r7) goto L96
            com.google.android.exoplayer2.extractor.MpegAudioHeader r3 = r10.synchronizedHeader
            com.google.android.exoplayer2.extractor.MpegAudioHeader.populateHeader(r6, r3)
            r3 = r6
            goto La6
        L96:
            r6 = 4
            if (r4 != r6) goto La6
        L99:
            if (r12 == 0) goto La0
            int r1 = r1 + r5
            r11.skipFully(r1)
            goto La3
        La0:
            r11.resetPeekPosition()
        La3:
            r10.synchronizedHeaderData = r3
            return r7
        La6:
            int r8 = r8 + (-4)
            r11.advancePeekPosition(r8)
            goto L3f
    }

    public void disableSeeking() {
            r1 = this;
            r0 = 1
            r1.disableSeeking = r0
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(com.google.android.exoplayer2.extractor.ExtractorOutput r3) {
            r2 = this;
            r2.extractorOutput = r3
            r0 = 0
            r1 = 1
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r3.track(r0, r1)
            r2.trackOutput = r3
            com.google.android.exoplayer2.extractor.ExtractorOutput r2 = r2.extractorOutput
            r2.endTracks()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r20, com.google.android.exoplayer2.extractor.PositionHolder r21) throws java.io.IOException, java.lang.InterruptedException {
            r19 = this;
            r0 = r19
            r1 = r20
            int r2 = r0.synchronizedHeaderData
            if (r2 != 0) goto Lf
            r2 = 0
            r0.synchronize(r1, r2)     // Catch: java.io.EOFException -> Ld
            goto Lf
        Ld:
            r0 = -1
            return r0
        Lf:
            com.google.android.exoplayer2.extractor.mp3.Seeker r2 = r0.seeker
            if (r2 != 0) goto L8a
            com.google.android.exoplayer2.extractor.mp3.Seeker r2 = r19.maybeReadSeekFrame(r20)
            com.google.android.exoplayer2.metadata.Metadata r3 = r0.metadata
            long r4 = r1.getPosition()
            com.google.android.exoplayer2.extractor.mp3.MlltSeeker r3 = maybeHandleSeekMetadata(r3, r4)
            boolean r4 = r0.disableSeeking
            if (r4 == 0) goto L2d
            com.google.android.exoplayer2.extractor.mp3.Seeker$UnseekableSeeker r2 = new com.google.android.exoplayer2.extractor.mp3.Seeker$UnseekableSeeker
            r2.<init>()
            r0.seeker = r2
            goto L4c
        L2d:
            if (r3 == 0) goto L32
            r0.seeker = r3
            goto L36
        L32:
            if (r2 == 0) goto L36
            r0.seeker = r2
        L36:
            com.google.android.exoplayer2.extractor.mp3.Seeker r2 = r0.seeker
            if (r2 == 0) goto L46
            boolean r2 = r2.isSeekable()
            if (r2 != 0) goto L4c
            int r2 = r0.flags
            r2 = r2 & 1
            if (r2 == 0) goto L4c
        L46:
            com.google.android.exoplayer2.extractor.mp3.Seeker r2 = r19.getConstantBitrateSeeker(r20)
            r0.seeker = r2
        L4c:
            com.google.android.exoplayer2.extractor.ExtractorOutput r2 = r0.extractorOutput
            com.google.android.exoplayer2.extractor.mp3.Seeker r3 = r0.seeker
            r2.seekMap(r3)
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r0.trackOutput
            com.google.android.exoplayer2.extractor.MpegAudioHeader r3 = r0.synchronizedHeader
            java.lang.String r5 = r3.mimeType
            int r9 = r3.channels
            int r10 = r3.sampleRate
            com.google.android.exoplayer2.extractor.GaplessInfoHolder r3 = r0.gaplessInfoHolder
            int r12 = r3.encoderDelay
            int r13 = r3.encoderPadding
            int r3 = r0.flags
            r3 = r3 & 2
            if (r3 == 0) goto L6d
            r3 = 0
        L6a:
            r18 = r3
            goto L70
        L6d:
            com.google.android.exoplayer2.metadata.Metadata r3 = r0.metadata
            goto L6a
        L70:
            r4 = 0
            r6 = 0
            r7 = -1
            r8 = 4096(0x1000, float:5.74E-42)
            r11 = -1
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            com.google.android.exoplayer2.Format r3 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r2.format(r3)
            long r2 = r1.getPosition()
            r0.firstSamplePosition = r2
            goto La1
        L8a:
            long r2 = r0.firstSamplePosition
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto La1
            long r2 = r1.getPosition()
            long r4 = r0.firstSamplePosition
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto La1
            long r4 = r4 - r2
            int r2 = (int) r4
            r1.skipFully(r2)
        La1:
            int r0 = r19.readSample(r20)
            return r0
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
            r0.synchronizedHeaderData = r1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.basisTimeUs = r2
            r2 = 0
            r0.samplesRead = r2
            r0.sampleBytesRemaining = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r2) throws java.io.IOException, java.lang.InterruptedException {
            r1 = this;
            r0 = 1
            boolean r1 = r1.synchronize(r2, r0)
            return r1
    }
}
