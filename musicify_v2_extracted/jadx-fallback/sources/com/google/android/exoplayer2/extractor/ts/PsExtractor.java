package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class PsExtractor implements com.google.android.exoplayer2.extractor.Extractor {
    public static final int AUDIO_STREAM = 192;
    public static final int AUDIO_STREAM_MASK = 224;
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
    private static final long MAX_SEARCH_LENGTH = 1048576;
    private static final long MAX_SEARCH_LENGTH_AFTER_AUDIO_AND_VIDEO_FOUND = 8192;
    private static final int MAX_STREAM_ID_PLUS_ONE = 256;
    static final int MPEG_PROGRAM_END_CODE = 441;
    static final int PACKET_START_CODE_PREFIX = 1;
    static final int PACK_START_CODE = 442;
    public static final int PRIVATE_STREAM_1 = 189;
    static final int SYSTEM_HEADER_START_CODE = 443;
    public static final int VIDEO_STREAM = 224;
    public static final int VIDEO_STREAM_MASK = 240;
    private final com.google.android.exoplayer2.extractor.ts.PsDurationReader durationReader;
    private boolean foundAllTracks;
    private boolean foundAudioTrack;
    private boolean foundVideoTrack;
    private boolean hasOutputSeekMap;
    private long lastTrackPosition;
    private com.google.android.exoplayer2.extractor.ExtractorOutput output;
    private com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker psBinarySearchSeeker;
    private final com.google.android.exoplayer2.util.ParsableByteArray psPacketBuffer;
    private final android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.PsExtractor.PesReader> psPayloadReaders;
    private final com.google.android.exoplayer2.util.TimestampAdjuster timestampAdjuster;

    /* JADX INFO: compiled from: MusicApp */
    public static final class PesReader {
        private static final int PES_SCRATCH_SIZE = 64;
        private boolean dtsFlag;
        private int extendedHeaderLength;
        private final com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader pesPayloadReader;
        private final com.google.android.exoplayer2.util.ParsableBitArray pesScratch;
        private boolean ptsFlag;
        private boolean seenFirstDts;
        private long timeUs;
        private final com.google.android.exoplayer2.util.TimestampAdjuster timestampAdjuster;

        public PesReader(com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r1, com.google.android.exoplayer2.util.TimestampAdjuster r2) {
                r0 = this;
                r0.<init>()
                r0.pesPayloadReader = r1
                r0.timestampAdjuster = r2
                com.google.android.exoplayer2.util.ParsableBitArray r1 = new com.google.android.exoplayer2.util.ParsableBitArray
                r2 = 64
                byte[] r2 = new byte[r2]
                r1.<init>(r2)
                r0.pesScratch = r1
                return
        }

        private void parseHeader() {
                r3 = this;
                com.google.android.exoplayer2.util.ParsableBitArray r0 = r3.pesScratch
                r1 = 8
                r0.skipBits(r1)
                com.google.android.exoplayer2.util.ParsableBitArray r0 = r3.pesScratch
                boolean r0 = r0.readBit()
                r3.ptsFlag = r0
                com.google.android.exoplayer2.util.ParsableBitArray r0 = r3.pesScratch
                boolean r0 = r0.readBit()
                r3.dtsFlag = r0
                com.google.android.exoplayer2.util.ParsableBitArray r0 = r3.pesScratch
                r2 = 6
                r0.skipBits(r2)
                com.google.android.exoplayer2.util.ParsableBitArray r0 = r3.pesScratch
                int r0 = r0.readBits(r1)
                r3.extendedHeaderLength = r0
                return
        }

        private void parseHeaderExtension() {
                r10 = this;
                r0 = 0
                r10.timeUs = r0
                boolean r0 = r10.ptsFlag
                if (r0 == 0) goto L81
                com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.pesScratch
                r1 = 4
                r0.skipBits(r1)
                com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.pesScratch
                r2 = 3
                int r0 = r0.readBits(r2)
                long r3 = (long) r0
                r0 = 30
                long r3 = r3 << r0
                com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
                r6 = 1
                r5.skipBits(r6)
                com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
                r7 = 15
                int r5 = r5.readBits(r7)
                int r5 = r5 << r7
                long r8 = (long) r5
                long r3 = r3 | r8
                com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
                r5.skipBits(r6)
                com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
                int r5 = r5.readBits(r7)
                long r8 = (long) r5
                long r3 = r3 | r8
                com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
                r5.skipBits(r6)
                boolean r5 = r10.seenFirstDts
                if (r5 != 0) goto L79
                boolean r5 = r10.dtsFlag
                if (r5 == 0) goto L79
                com.google.android.exoplayer2.util.ParsableBitArray r5 = r10.pesScratch
                r5.skipBits(r1)
                com.google.android.exoplayer2.util.ParsableBitArray r1 = r10.pesScratch
                int r1 = r1.readBits(r2)
                long r1 = (long) r1
                long r0 = r1 << r0
                com.google.android.exoplayer2.util.ParsableBitArray r2 = r10.pesScratch
                r2.skipBits(r6)
                com.google.android.exoplayer2.util.ParsableBitArray r2 = r10.pesScratch
                int r2 = r2.readBits(r7)
                int r2 = r2 << r7
                long r8 = (long) r2
                long r0 = r0 | r8
                com.google.android.exoplayer2.util.ParsableBitArray r2 = r10.pesScratch
                r2.skipBits(r6)
                com.google.android.exoplayer2.util.ParsableBitArray r2 = r10.pesScratch
                int r2 = r2.readBits(r7)
                long r7 = (long) r2
                long r0 = r0 | r7
                com.google.android.exoplayer2.util.ParsableBitArray r2 = r10.pesScratch
                r2.skipBits(r6)
                com.google.android.exoplayer2.util.TimestampAdjuster r2 = r10.timestampAdjuster
                r2.adjustTsTimestamp(r0)
                r10.seenFirstDts = r6
            L79:
                com.google.android.exoplayer2.util.TimestampAdjuster r0 = r10.timestampAdjuster
                long r0 = r0.adjustTsTimestamp(r3)
                r10.timeUs = r0
            L81:
                return
        }

        public void consume(com.google.android.exoplayer2.util.ParsableByteArray r5) throws com.google.android.exoplayer2.ParserException {
                r4 = this;
                com.google.android.exoplayer2.util.ParsableBitArray r0 = r4.pesScratch
                byte[] r0 = r0.data
                r1 = 3
                r2 = 0
                r5.readBytes(r0, r2, r1)
                com.google.android.exoplayer2.util.ParsableBitArray r0 = r4.pesScratch
                r0.setPosition(r2)
                r4.parseHeader()
                com.google.android.exoplayer2.util.ParsableBitArray r0 = r4.pesScratch
                byte[] r0 = r0.data
                int r1 = r4.extendedHeaderLength
                r5.readBytes(r0, r2, r1)
                com.google.android.exoplayer2.util.ParsableBitArray r0 = r4.pesScratch
                r0.setPosition(r2)
                r4.parseHeaderExtension()
                com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r0 = r4.pesPayloadReader
                long r1 = r4.timeUs
                r3 = 4
                r0.packetStarted(r1, r3)
                com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r0 = r4.pesPayloadReader
                r0.consume(r5)
                com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r4 = r4.pesPayloadReader
                r4.packetFinished()
                return
        }

        public void seek() {
                r1 = this;
                r0 = 0
                r1.seenFirstDts = r0
                com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader r1 = r1.pesPayloadReader
                r1.seek()
                return
        }
    }

    static {
            F9.d r0 = new F9.d
            r1 = 6
            r0.<init>(r1)
            com.google.android.exoplayer2.extractor.ts.PsExtractor.FACTORY = r0
            return
    }

    public PsExtractor() {
            r3 = this;
            com.google.android.exoplayer2.util.TimestampAdjuster r0 = new com.google.android.exoplayer2.util.TimestampAdjuster
            r1 = 0
            r0.<init>(r1)
            r3.<init>(r0)
            return
    }

    public PsExtractor(com.google.android.exoplayer2.util.TimestampAdjuster r2) {
            r1 = this;
            r1.<init>()
            r1.timestampAdjuster = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0 = 4096(0x1000, float:5.74E-42)
            r2.<init>(r0)
            r1.psPacketBuffer = r2
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.psPayloadReaders = r2
            com.google.android.exoplayer2.extractor.ts.PsDurationReader r2 = new com.google.android.exoplayer2.extractor.ts.PsDurationReader
            r2.<init>()
            r1.durationReader = r2
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.ts.PsExtractor r0 = new com.google.android.exoplayer2.extractor.ts.PsExtractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
    }

    private void maybeOutputSeekMap(long r8) {
            r7 = this;
            boolean r0 = r7.hasOutputSeekMap
            if (r0 != 0) goto L44
            r0 = 1
            r7.hasOutputSeekMap = r0
            com.google.android.exoplayer2.extractor.ts.PsDurationReader r0 = r7.durationReader
            long r0 = r0.getDurationUs()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L34
            com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker r1 = new com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker
            com.google.android.exoplayer2.extractor.ts.PsDurationReader r0 = r7.durationReader
            com.google.android.exoplayer2.util.TimestampAdjuster r2 = r0.getScrTimestampAdjuster()
            com.google.android.exoplayer2.extractor.ts.PsDurationReader r0 = r7.durationReader
            long r3 = r0.getDurationUs()
            r5 = r8
            r1.<init>(r2, r3, r5)
            r7.psBinarySearchSeeker = r1
            com.google.android.exoplayer2.extractor.ExtractorOutput r7 = r7.output
            com.google.android.exoplayer2.extractor.SeekMap r8 = r1.getSeekMap()
            r7.seekMap(r8)
            return
        L34:
            com.google.android.exoplayer2.extractor.ExtractorOutput r8 = r7.output
            com.google.android.exoplayer2.extractor.SeekMap$Unseekable r9 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
            com.google.android.exoplayer2.extractor.ts.PsDurationReader r7 = r7.durationReader
            long r0 = r7.getDurationUs()
            r9.<init>(r0)
            r8.seekMap(r9)
        L44:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void init(com.google.android.exoplayer2.extractor.ExtractorOutput r1) {
            r0 = this;
            r0.output = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r11, com.google.android.exoplayer2.extractor.PositionHolder r12) throws java.io.IOException, java.lang.InterruptedException {
            r10 = this;
            long r0 = r11.getLength()
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L19
            com.google.android.exoplayer2.extractor.ts.PsDurationReader r5 = r10.durationReader
            boolean r5 = r5.isDurationReadFinished()
            if (r5 != 0) goto L19
            com.google.android.exoplayer2.extractor.ts.PsDurationReader r10 = r10.durationReader
            int r10 = r10.readDuration(r11, r12)
            return r10
        L19:
            r10.maybeOutputSeekMap(r0)
            com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker r5 = r10.psBinarySearchSeeker
            if (r5 == 0) goto L2d
            boolean r5 = r5.isSeeking()
            if (r5 == 0) goto L2d
            com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker r10 = r10.psBinarySearchSeeker
            int r10 = r10.handlePendingSeek(r11, r12)
            return r10
        L2d:
            r11.resetPeekPosition()
            if (r4 == 0) goto L38
            long r4 = r11.getPeekPosition()
            long r0 = r0 - r4
            goto L39
        L38:
            r0 = r2
        L39:
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r2 = -1
            if (r12 == 0) goto L45
            r3 = 4
            int r12 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r12 >= 0) goto L45
            return r2
        L45:
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r10.psPacketBuffer
            byte[] r12 = r12.data
            r0 = 4
            r1 = 0
            r3 = 1
            boolean r12 = r11.peekFully(r12, r1, r0, r3)
            if (r12 != 0) goto L53
            return r2
        L53:
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r10.psPacketBuffer
            r12.setPosition(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r10.psPacketBuffer
            int r12 = r12.readInt()
            r0 = 441(0x1b9, float:6.18E-43)
            if (r12 != r0) goto L63
            return r2
        L63:
            r0 = 442(0x1ba, float:6.2E-43)
            if (r12 != r0) goto L85
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r10.psPacketBuffer
            byte[] r12 = r12.data
            r0 = 10
            r11.peekFully(r12, r1, r0)
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r10.psPacketBuffer
            r0 = 9
            r12.setPosition(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r10.psPacketBuffer
            int r10 = r10.readUnsignedByte()
            r10 = r10 & 7
            int r10 = r10 + 14
            r11.skipFully(r10)
            return r1
        L85:
            r0 = 443(0x1bb, float:6.21E-43)
            r2 = 2
            r4 = 6
            if (r12 != r0) goto La2
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r10.psPacketBuffer
            byte[] r12 = r12.data
            r11.peekFully(r12, r1, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r10.psPacketBuffer
            r12.setPosition(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r10.psPacketBuffer
            int r10 = r10.readUnsignedShort()
            int r10 = r10 + r4
            r11.skipFully(r10)
            return r1
        La2:
            r0 = r12 & (-256(0xffffffffffffff00, float:NaN))
            int r0 = r0 >> 8
            if (r0 == r3) goto Lac
            r11.skipFully(r3)
            return r1
        Lac:
            r0 = r12 & 255(0xff, float:3.57E-43)
            android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.PsExtractor$PesReader> r5 = r10.psPayloadReaders
            java.lang.Object r5 = r5.get(r0)
            com.google.android.exoplayer2.extractor.ts.PsExtractor$PesReader r5 = (com.google.android.exoplayer2.extractor.ts.PsExtractor.PesReader) r5
            boolean r6 = r10.foundAllTracks
            if (r6 != 0) goto L131
            if (r5 != 0) goto L111
            r6 = 189(0xbd, float:2.65E-43)
            if (r0 != r6) goto Lce
            com.google.android.exoplayer2.extractor.ts.Ac3Reader r12 = new com.google.android.exoplayer2.extractor.ts.Ac3Reader
            r12.<init>()
            r10.foundAudioTrack = r3
            long r6 = r11.getPosition()
            r10.lastTrackPosition = r6
            goto Lf7
        Lce:
            r6 = r12 & 224(0xe0, float:3.14E-43)
            r7 = 192(0xc0, float:2.69E-43)
            if (r6 != r7) goto Le2
            com.google.android.exoplayer2.extractor.ts.MpegAudioReader r12 = new com.google.android.exoplayer2.extractor.ts.MpegAudioReader
            r12.<init>()
            r10.foundAudioTrack = r3
            long r6 = r11.getPosition()
            r10.lastTrackPosition = r6
            goto Lf7
        Le2:
            r12 = r12 & 240(0xf0, float:3.36E-43)
            r6 = 224(0xe0, float:3.14E-43)
            if (r12 != r6) goto Lf6
            com.google.android.exoplayer2.extractor.ts.H262Reader r12 = new com.google.android.exoplayer2.extractor.ts.H262Reader
            r12.<init>()
            r10.foundVideoTrack = r3
            long r6 = r11.getPosition()
            r10.lastTrackPosition = r6
            goto Lf7
        Lf6:
            r12 = 0
        Lf7:
            if (r12 == 0) goto L111
            com.google.android.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator r5 = new com.google.android.exoplayer2.extractor.ts.TsPayloadReader$TrackIdGenerator
            r6 = 256(0x100, float:3.59E-43)
            r5.<init>(r0, r6)
            com.google.android.exoplayer2.extractor.ExtractorOutput r6 = r10.output
            r12.createTracks(r6, r5)
            com.google.android.exoplayer2.extractor.ts.PsExtractor$PesReader r5 = new com.google.android.exoplayer2.extractor.ts.PsExtractor$PesReader
            com.google.android.exoplayer2.util.TimestampAdjuster r6 = r10.timestampAdjuster
            r5.<init>(r12, r6)
            android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.PsExtractor$PesReader> r12 = r10.psPayloadReaders
            r12.put(r0, r5)
        L111:
            boolean r12 = r10.foundAudioTrack
            if (r12 == 0) goto L11f
            boolean r12 = r10.foundVideoTrack
            if (r12 == 0) goto L11f
            long r6 = r10.lastTrackPosition
            r8 = 8192(0x2000, double:4.0474E-320)
            long r6 = r6 + r8
            goto L122
        L11f:
            r6 = 1048576(0x100000, double:5.180654E-318)
        L122:
            long r8 = r11.getPosition()
            int r12 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r12 <= 0) goto L131
            r10.foundAllTracks = r3
            com.google.android.exoplayer2.extractor.ExtractorOutput r12 = r10.output
            r12.endTracks()
        L131:
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r10.psPacketBuffer
            byte[] r12 = r12.data
            r11.peekFully(r12, r1, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r10.psPacketBuffer
            r12.setPosition(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r10.psPacketBuffer
            int r12 = r12.readUnsignedShort()
            int r12 = r12 + r4
            if (r5 != 0) goto L14a
            r11.skipFully(r12)
            goto L169
        L14a:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r10.psPacketBuffer
            r0.reset(r12)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r10.psPacketBuffer
            byte[] r0 = r0.data
            r11.readFully(r0, r1, r12)
            com.google.android.exoplayer2.util.ParsableByteArray r11 = r10.psPacketBuffer
            r11.setPosition(r4)
            com.google.android.exoplayer2.util.ParsableByteArray r11 = r10.psPacketBuffer
            r5.consume(r11)
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r10.psPacketBuffer
            int r11 = r10.capacity()
            r10.setLimit(r11)
        L169:
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long r3, long r5) {
            r2 = this;
            com.google.android.exoplayer2.util.TimestampAdjuster r3 = r2.timestampAdjuster
            long r3 = r3.getTimestampOffsetUs()
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L10
            goto L26
        L10:
            com.google.android.exoplayer2.util.TimestampAdjuster r3 = r2.timestampAdjuster
            long r3 = r3.getFirstSampleTimestampUs()
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L30
            com.google.android.exoplayer2.util.TimestampAdjuster r3 = r2.timestampAdjuster
            long r3 = r3.getFirstSampleTimestampUs()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L30
        L26:
            com.google.android.exoplayer2.util.TimestampAdjuster r3 = r2.timestampAdjuster
            r3.reset()
            com.google.android.exoplayer2.util.TimestampAdjuster r3 = r2.timestampAdjuster
            r3.setFirstSampleTimestampUs(r5)
        L30:
            com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker r3 = r2.psBinarySearchSeeker
            if (r3 == 0) goto L37
            r3.setSeekTargetUs(r5)
        L37:
            r3 = 0
        L38:
            android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.PsExtractor$PesReader> r4 = r2.psPayloadReaders
            int r4 = r4.size()
            if (r3 >= r4) goto L4e
            android.util.SparseArray<com.google.android.exoplayer2.extractor.ts.PsExtractor$PesReader> r4 = r2.psPayloadReaders
            java.lang.Object r4 = r4.valueAt(r3)
            com.google.android.exoplayer2.extractor.ts.PsExtractor$PesReader r4 = (com.google.android.exoplayer2.extractor.ts.PsExtractor.PesReader) r4
            r4.seek()
            int r3 = r3 + 1
            goto L38
        L4e:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException, java.lang.InterruptedException {
            r8 = this;
            r8 = 14
            byte[] r0 = new byte[r8]
            r1 = 0
            r9.peekFully(r0, r1, r8)
            r8 = r0[r1]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 24
            r2 = 1
            r3 = r0[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 16
            r8 = r8 | r3
            r3 = 2
            r4 = r0[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r5 = 8
            int r4 = r4 << r5
            r8 = r8 | r4
            r4 = 3
            r6 = r0[r4]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r8 = r8 | r6
            r6 = 442(0x1ba, float:6.2E-43)
            if (r6 == r8) goto L2a
            return r1
        L2a:
            r8 = 4
            r6 = r0[r8]
            r6 = r6 & 196(0xc4, float:2.75E-43)
            r7 = 68
            if (r6 == r7) goto L34
            return r1
        L34:
            r6 = 6
            r6 = r0[r6]
            r6 = r6 & r8
            if (r6 == r8) goto L3b
            return r1
        L3b:
            r6 = r0[r5]
            r6 = r6 & r8
            if (r6 == r8) goto L41
            return r1
        L41:
            r8 = 9
            r8 = r0[r8]
            r8 = r8 & r2
            if (r8 == r2) goto L49
            return r1
        L49:
            r8 = 12
            r8 = r0[r8]
            r8 = r8 & r4
            if (r8 == r4) goto L51
            return r1
        L51:
            r8 = 13
            r8 = r0[r8]
            r8 = r8 & 7
            r9.advancePeekPosition(r8)
            r9.peekFully(r0, r1, r4)
            r8 = r0[r1]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << 16
            r9 = r0[r2]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r9 = r9 << r5
            r8 = r8 | r9
            r9 = r0[r3]
            r9 = r9 & 255(0xff, float:3.57E-43)
            r8 = r8 | r9
            if (r2 != r8) goto L71
            return r2
        L71:
            return r1
    }
}
