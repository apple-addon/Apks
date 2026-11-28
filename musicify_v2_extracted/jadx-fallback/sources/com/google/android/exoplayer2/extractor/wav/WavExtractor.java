package com.google.android.exoplayer2.extractor.wav;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class WavExtractor implements com.google.android.exoplayer2.extractor.Extractor {
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
    private static final int TARGET_SAMPLES_PER_SECOND = 10;
    private long dataEndPosition;
    private int dataStartPosition;
    private com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
    private com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter outputWriter;
    private com.google.android.exoplayer2.extractor.TrackOutput trackOutput;

    /* JADX INFO: compiled from: MusicApp */
    public static final class ImaAdPcmOutputWriter implements com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter {
        private static final int[] INDEX_TABLE = null;
        private static final int[] STEP_TABLE = null;
        private final com.google.android.exoplayer2.util.ParsableByteArray decodedData;
        private final com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
        private final com.google.android.exoplayer2.Format format;
        private final int framesPerBlock;
        private final com.google.android.exoplayer2.extractor.wav.WavHeader header;
        private final byte[] inputData;
        private long outputFrameCount;
        private int pendingInputBytes;
        private int pendingOutputBytes;
        private long startTimeUs;
        private final int targetSampleSizeFrames;
        private final com.google.android.exoplayer2.extractor.TrackOutput trackOutput;

        static {
                r0 = 16
                int[] r0 = new int[r0]
                r0 = {x0014: FILL_ARRAY_DATA , data: [-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8} // fill-array
                com.google.android.exoplayer2.extractor.wav.WavExtractor.ImaAdPcmOutputWriter.INDEX_TABLE = r0
                r0 = 89
                int[] r0 = new int[r0]
                r0 = {x0038: FILL_ARRAY_DATA , data: [7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767} // fill-array
                com.google.android.exoplayer2.extractor.wav.WavExtractor.ImaAdPcmOutputWriter.STEP_TABLE = r0
                return
        }

        public ImaAdPcmOutputWriter(com.google.android.exoplayer2.extractor.ExtractorOutput r19, com.google.android.exoplayer2.extractor.TrackOutput r20, com.google.android.exoplayer2.extractor.wav.WavHeader r21) throws com.google.android.exoplayer2.ParserException {
                r18 = this;
                r0 = r18
                r1 = r21
                r0.<init>()
                r2 = r19
                r0.extractorOutput = r2
                r2 = r20
                r0.trackOutput = r2
                r0.header = r1
                int r2 = r1.frameRateHz
                int r2 = r2 / 10
                r3 = 1
                int r2 = java.lang.Math.max(r3, r2)
                r0.targetSampleSizeFrames = r2
                com.google.android.exoplayer2.util.ParsableByteArray r4 = new com.google.android.exoplayer2.util.ParsableByteArray
                byte[] r5 = r1.extraData
                r4.<init>(r5)
                r4.readLittleEndianUnsignedShort()
                int r4 = r4.readLittleEndianUnsignedShort()
                r0.framesPerBlock = r4
                int r5 = r1.numChannels
                int r6 = r1.blockSize
                int r7 = r5 * 4
                int r6 = r6 - r7
                int r6 = r6 * 8
                int r7 = r1.bitsPerSample
                int r7 = r7 * r5
                int r6 = r6 / r7
                int r6 = r6 + r3
                if (r4 != r6) goto L76
                int r3 = com.google.android.exoplayer2.util.Util.ceilDivide(r2, r4)
                int r6 = r1.blockSize
                int r6 = r6 * r3
                byte[] r6 = new byte[r6]
                r0.inputData = r6
                com.google.android.exoplayer2.util.ParsableByteArray r6 = new com.google.android.exoplayer2.util.ParsableByteArray
                int r7 = numOutputFramesToBytes(r4, r5)
                int r3 = r3 * r7
                r6.<init>(r3)
                r0.decodedData = r6
                int r3 = r1.frameRateHz
                int r6 = r1.blockSize
                int r3 = r3 * r6
                int r3 = r3 * 8
                int r9 = r3 / r4
                int r10 = numOutputFramesToBytes(r2, r5)
                int r11 = r1.numChannels
                int r12 = r1.frameRateHz
                r16 = 0
                r17 = 0
                r6 = 0
                java.lang.String r7 = "audio/raw"
                r8 = 0
                r13 = 2
                r14 = 0
                r15 = 0
                com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                r0.format = r1
                return
            L76:
                com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
                java.lang.String r1 = "Expected frames per block: "
                java.lang.String r2 = "; got: "
                java.lang.String r1 = J3.r.d(r6, r4, r1, r2)
                r0.<init>(r1)
                throw r0
        }

        private void decode(byte[] r5, int r6, com.google.android.exoplayer2.util.ParsableByteArray r7) {
                r4 = this;
                r0 = 0
                r1 = r0
            L2:
                if (r1 >= r6) goto L16
                r2 = r0
            L5:
                com.google.android.exoplayer2.extractor.wav.WavHeader r3 = r4.header
                int r3 = r3.numChannels
                if (r2 >= r3) goto L13
                byte[] r3 = r7.data
                r4.decodeBlockForChannel(r5, r1, r2, r3)
                int r2 = r2 + 1
                goto L5
            L13:
                int r1 = r1 + 1
                goto L2
            L16:
                int r5 = r4.framesPerBlock
                int r5 = r5 * r6
                int r4 = r4.numOutputFramesToBytes(r5)
                r7.reset(r4)
                return
        }

        private void decodeBlockForChannel(byte[] r11, int r12, int r13, byte[] r14) {
                r10 = this;
                com.google.android.exoplayer2.extractor.wav.WavHeader r0 = r10.header
                int r1 = r0.blockSize
                int r0 = r0.numChannels
                int r2 = r12 * r1
                int r3 = r13 * 4
                int r3 = r3 + r2
                int r2 = r0 * 4
                int r2 = r2 + r3
                int r1 = r1 / r0
                int r1 = r1 + (-4)
                int r4 = r3 + 1
                r4 = r11[r4]
                r4 = r4 & 255(0xff, float:3.57E-43)
                int r4 = r4 << 8
                r5 = r11[r3]
                r5 = r5 & 255(0xff, float:3.57E-43)
                r4 = r4 | r5
                short r4 = (short) r4
                r5 = 2
                int r3 = r3 + r5
                r3 = r11[r3]
                r3 = r3 & 255(0xff, float:3.57E-43)
                r6 = 88
                int r3 = java.lang.Math.min(r3, r6)
                int[] r6 = com.google.android.exoplayer2.extractor.wav.WavExtractor.ImaAdPcmOutputWriter.STEP_TABLE
                r6 = r6[r3]
                int r10 = r10.framesPerBlock
                int r12 = r12 * r10
                int r12 = r12 * r0
                int r12 = r12 + r13
                int r12 = r12 * r5
                r10 = r4 & 255(0xff, float:3.57E-43)
                byte r10 = (byte) r10
                r14[r12] = r10
                int r10 = r12 + 1
                int r13 = r4 >> 8
                byte r13 = (byte) r13
                r14[r10] = r13
                r10 = 0
                r13 = r10
            L43:
                int r7 = r1 * 2
                if (r13 >= r7) goto L97
                int r7 = r13 / 8
                int r8 = r13 / 2
                int r8 = r8 % 4
                int r7 = r7 * r0
                int r7 = r7 * 4
                int r7 = r7 + r2
                int r7 = r7 + r8
                r7 = r11[r7]
                r8 = r7 & 255(0xff, float:3.57E-43)
                int r9 = r13 % 2
                if (r9 != 0) goto L5d
                r7 = r7 & 15
                goto L5f
            L5d:
                int r7 = r8 >> 4
            L5f:
                r8 = r7 & 7
                r9 = 1
                int r6 = H4.b.a(r8, r5, r9, r6)
                int r6 = r6 >> 3
                r8 = r7 & 8
                if (r8 == 0) goto L6d
                int r6 = -r6
            L6d:
                int r4 = r4 + r6
                r6 = -32768(0xffffffffffff8000, float:NaN)
                r8 = 32767(0x7fff, float:4.5916E-41)
                int r4 = com.google.android.exoplayer2.util.Util.constrainValue(r4, r6, r8)
                int r6 = r0 * 2
                int r12 = r12 + r6
                r6 = r4 & 255(0xff, float:3.57E-43)
                byte r6 = (byte) r6
                r14[r12] = r6
                int r6 = r12 + 1
                int r8 = r4 >> 8
                byte r8 = (byte) r8
                r14[r6] = r8
                int[] r6 = com.google.android.exoplayer2.extractor.wav.WavExtractor.ImaAdPcmOutputWriter.INDEX_TABLE
                r6 = r6[r7]
                int r3 = r3 + r6
                int[] r6 = com.google.android.exoplayer2.extractor.wav.WavExtractor.ImaAdPcmOutputWriter.STEP_TABLE
                int r7 = r6.length
                int r7 = r7 - r9
                int r3 = com.google.android.exoplayer2.util.Util.constrainValue(r3, r10, r7)
                r6 = r6[r3]
                int r13 = r13 + 1
                goto L43
            L97:
                return
        }

        private int numOutputBytesToFrames(int r1) {
                r0 = this;
                com.google.android.exoplayer2.extractor.wav.WavHeader r0 = r0.header
                int r0 = r0.numChannels
                int r0 = r0 * 2
                int r1 = r1 / r0
                return r1
        }

        private int numOutputFramesToBytes(int r1) {
                r0 = this;
                com.google.android.exoplayer2.extractor.wav.WavHeader r0 = r0.header
                int r0 = r0.numChannels
                int r0 = numOutputFramesToBytes(r1, r0)
                return r0
        }

        private static int numOutputFramesToBytes(int r0, int r1) {
                int r0 = r0 * 2
                int r0 = r0 * r1
                return r0
        }

        private void writeSampleMetadata(int r12) {
                r11 = this;
                long r0 = r11.startTimeUs
                long r2 = r11.outputFrameCount
                com.google.android.exoplayer2.extractor.wav.WavHeader r4 = r11.header
                int r4 = r4.frameRateHz
                long r6 = (long) r4
                r4 = 1000000(0xf4240, double:4.940656E-318)
                long r2 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r2, r4, r6)
                long r5 = r0 + r2
                int r8 = r11.numOutputFramesToBytes(r12)
                int r0 = r11.pendingOutputBytes
                int r9 = r0 - r8
                com.google.android.exoplayer2.extractor.TrackOutput r4 = r11.trackOutput
                r7 = 1
                r10 = 0
                r4.sampleMetadata(r5, r7, r8, r9, r10)
                long r0 = r11.outputFrameCount
                long r2 = (long) r12
                long r0 = r0 + r2
                r11.outputFrameCount = r0
                int r12 = r11.pendingOutputBytes
                int r12 = r12 - r8
                r11.pendingOutputBytes = r12
                return
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        public void init(int r9, long r10) {
                r8 = this;
                com.google.android.exoplayer2.extractor.ExtractorOutput r0 = r8.extractorOutput
                com.google.android.exoplayer2.extractor.wav.WavSeekMap r1 = new com.google.android.exoplayer2.extractor.wav.WavSeekMap
                com.google.android.exoplayer2.extractor.wav.WavHeader r2 = r8.header
                int r3 = r8.framesPerBlock
                long r4 = (long) r9
                r6 = r10
                r1.<init>(r2, r3, r4, r6)
                r0.seekMap(r1)
                com.google.android.exoplayer2.extractor.TrackOutput r9 = r8.trackOutput
                com.google.android.exoplayer2.Format r8 = r8.format
                r9.format(r8)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        public void reset(long r2) {
                r1 = this;
                r0 = 0
                r1.pendingInputBytes = r0
                r1.startTimeUs = r2
                r1.pendingOutputBytes = r0
                r2 = 0
                r1.outputFrameCount = r2
                return
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        public boolean sampleData(com.google.android.exoplayer2.extractor.ExtractorInput r7, long r8) throws java.io.IOException, java.lang.InterruptedException {
                r6 = this;
                int r0 = r6.targetSampleSizeFrames
                int r1 = r6.pendingOutputBytes
                int r1 = r6.numOutputBytesToFrames(r1)
                int r0 = r0 - r1
                int r1 = r6.framesPerBlock
                int r0 = com.google.android.exoplayer2.util.Util.ceilDivide(r0, r1)
                com.google.android.exoplayer2.extractor.wav.WavHeader r1 = r6.header
                int r1 = r1.blockSize
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.pendingInputBytes
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.inputData
                int r5 = r6.pendingInputBytes
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.pendingInputBytes
                int r4 = r4 + r3
                r6.pendingInputBytes = r4
                goto L1e
            L3e:
                int r7 = r6.pendingInputBytes
                com.google.android.exoplayer2.extractor.wav.WavHeader r8 = r6.header
                int r8 = r8.blockSize
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.inputData
                com.google.android.exoplayer2.util.ParsableByteArray r9 = r6.decodedData
                r6.decode(r8, r7, r9)
                int r8 = r6.pendingInputBytes
                com.google.android.exoplayer2.extractor.wav.WavHeader r9 = r6.header
                int r9 = r9.blockSize
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.pendingInputBytes = r8
                com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.decodedData
                int r7 = r7.limit()
                com.google.android.exoplayer2.extractor.TrackOutput r8 = r6.trackOutput
                com.google.android.exoplayer2.util.ParsableByteArray r9 = r6.decodedData
                r8.sampleData(r9, r7)
                int r8 = r6.pendingOutputBytes
                int r8 = r8 + r7
                r6.pendingOutputBytes = r8
                int r7 = r6.numOutputBytesToFrames(r8)
                int r8 = r6.targetSampleSizeFrames
                if (r7 < r8) goto L75
                r6.writeSampleMetadata(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.pendingOutputBytes
                int r7 = r6.numOutputBytesToFrames(r7)
                if (r7 <= 0) goto L82
                r6.writeSampleMetadata(r7)
            L82:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface OutputWriter {
        void init(int r1, long r2) throws com.google.android.exoplayer2.ParserException;

        void reset(long r1);

        boolean sampleData(com.google.android.exoplayer2.extractor.ExtractorInput r1, long r2) throws java.io.IOException, java.lang.InterruptedException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PassthroughOutputWriter implements com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter {
        private final com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
        private final com.google.android.exoplayer2.Format format;
        private final com.google.android.exoplayer2.extractor.wav.WavHeader header;
        private long outputFrameCount;
        private int pendingOutputBytes;
        private long startTimeUs;
        private final int targetSampleSizeBytes;
        private final com.google.android.exoplayer2.extractor.TrackOutput trackOutput;

        public PassthroughOutputWriter(com.google.android.exoplayer2.extractor.ExtractorOutput r17, com.google.android.exoplayer2.extractor.TrackOutput r18, com.google.android.exoplayer2.extractor.wav.WavHeader r19, java.lang.String r20, int r21) throws com.google.android.exoplayer2.ParserException {
                r16 = this;
                r0 = r16
                r1 = r19
                r0.<init>()
                r2 = r17
                r0.extractorOutput = r2
                r2 = r18
                r0.trackOutput = r2
                r0.header = r1
                int r2 = r1.numChannels
                int r3 = r1.bitsPerSample
                int r2 = r2 * r3
                int r2 = r2 / 8
                int r3 = r1.blockSize
                if (r3 != r2) goto L3f
                int r3 = r1.frameRateHz
                int r3 = r3 * r2
                int r3 = r3 / 10
                int r8 = java.lang.Math.max(r2, r3)
                r0.targetSampleSizeBytes = r8
                int r10 = r1.frameRateHz
                int r2 = r2 * r10
                int r7 = r2 * 8
                int r9 = r1.numChannels
                r14 = 0
                r15 = 0
                r4 = 0
                r6 = 0
                r12 = 0
                r13 = 0
                r5 = r20
                r11 = r21
                com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
                r0.format = r1
                return
            L3f:
                com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
                java.lang.String r3 = "Expected block size: "
                java.lang.String r4 = "; got: "
                java.lang.StringBuilder r2 = J3.C1334e.c(r2, r3, r4)
                int r1 = r1.blockSize
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                r0.<init>(r1)
                throw r0
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        public void init(int r9, long r10) {
                r8 = this;
                com.google.android.exoplayer2.extractor.ExtractorOutput r0 = r8.extractorOutput
                com.google.android.exoplayer2.extractor.wav.WavSeekMap r1 = new com.google.android.exoplayer2.extractor.wav.WavSeekMap
                com.google.android.exoplayer2.extractor.wav.WavHeader r2 = r8.header
                r3 = 1
                long r4 = (long) r9
                r6 = r10
                r1.<init>(r2, r3, r4, r6)
                r0.seekMap(r1)
                com.google.android.exoplayer2.extractor.TrackOutput r9 = r8.trackOutput
                com.google.android.exoplayer2.Format r8 = r8.format
                r9.format(r8)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        public void reset(long r1) {
                r0 = this;
                r0.startTimeUs = r1
                r1 = 0
                r0.pendingOutputBytes = r1
                r1 = 0
                r0.outputFrameCount = r1
                return
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        public boolean sampleData(com.google.android.exoplayer2.extractor.ExtractorInput r13, long r14) throws java.io.IOException, java.lang.InterruptedException {
                r12 = this;
                r0 = 0
                int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
                r1 = 1
                if (r0 != 0) goto L9
            L7:
                r0 = r1
                goto La
            L9:
                r0 = 0
            La:
                if (r0 != 0) goto L29
                int r2 = r12.pendingOutputBytes
                int r3 = r12.targetSampleSizeBytes
                if (r2 >= r3) goto L29
                int r3 = r3 - r2
                long r2 = (long) r3
                long r2 = java.lang.Math.min(r2, r14)
                int r2 = (int) r2
                com.google.android.exoplayer2.extractor.TrackOutput r3 = r12.trackOutput
                int r2 = r3.sampleData(r13, r2, r1)
                r3 = -1
                if (r2 != r3) goto L23
                goto L7
            L23:
                int r3 = r12.pendingOutputBytes
                int r3 = r3 + r2
                r12.pendingOutputBytes = r3
                goto La
            L29:
                com.google.android.exoplayer2.extractor.wav.WavHeader r13 = r12.header
                int r14 = r13.blockSize
                int r15 = r12.pendingOutputBytes
                int r15 = r15 / r14
                if (r15 <= 0) goto L57
                long r1 = r12.startTimeUs
                long r3 = r12.outputFrameCount
                int r13 = r13.frameRateHz
                long r7 = (long) r13
                r5 = 1000000(0xf4240, double:4.940656E-318)
                long r3 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r3, r5, r7)
                long r6 = r1 + r3
                int r9 = r15 * r14
                int r13 = r12.pendingOutputBytes
                int r10 = r13 - r9
                com.google.android.exoplayer2.extractor.TrackOutput r5 = r12.trackOutput
                r8 = 1
                r11 = 0
                r5.sampleMetadata(r6, r8, r9, r10, r11)
                long r13 = r12.outputFrameCount
                long r1 = (long) r15
                long r13 = r13 + r1
                r12.outputFrameCount = r13
                r12.pendingOutputBytes = r10
            L57:
                return r0
        }
    }

    static {
            F9.f r0 = new F9.f
            r0.<init>()
            com.google.android.exoplayer2.extractor.wav.WavExtractor.FACTORY = r0
            return
    }

    public WavExtractor() {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.dataStartPosition = r0
            r0 = -1
            r2.dataEndPosition = r0
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    private void assertInitialized() {
            r1 = this;
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r1.trackOutput
            com.google.android.exoplayer2.util.Assertions.checkStateNotNull(r0)
            com.google.android.exoplayer2.extractor.ExtractorOutput r1 = r1.extractorOutput
            com.google.android.exoplayer2.util.Util.castNonNull(r1)
            return
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.wav.WavExtractor r0 = new com.google.android.exoplayer2.extractor.wav.WavExtractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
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
    public int read(com.google.android.exoplayer2.extractor.ExtractorInput r7, com.google.android.exoplayer2.extractor.PositionHolder r8) throws java.io.IOException, java.lang.InterruptedException {
            r6 = this;
            r6.assertInitialized()
            com.google.android.exoplayer2.extractor.wav.WavExtractor$OutputWriter r8 = r6.outputWriter
            if (r8 != 0) goto L77
            com.google.android.exoplayer2.extractor.wav.WavHeader r3 = com.google.android.exoplayer2.extractor.wav.WavHeaderReader.peek(r7)
            if (r3 == 0) goto L6f
            int r8 = r3.formatType
            r0 = 17
            if (r8 != r0) goto L1f
            com.google.android.exoplayer2.extractor.wav.WavExtractor$ImaAdPcmOutputWriter r8 = new com.google.android.exoplayer2.extractor.wav.WavExtractor$ImaAdPcmOutputWriter
            com.google.android.exoplayer2.extractor.ExtractorOutput r0 = r6.extractorOutput
            com.google.android.exoplayer2.extractor.TrackOutput r1 = r6.trackOutput
            r8.<init>(r0, r1, r3)
            r6.outputWriter = r8
            goto L77
        L1f:
            r0 = 6
            if (r8 != r0) goto L31
            com.google.android.exoplayer2.extractor.wav.WavExtractor$PassthroughOutputWriter r0 = new com.google.android.exoplayer2.extractor.wav.WavExtractor$PassthroughOutputWriter
            com.google.android.exoplayer2.extractor.ExtractorOutput r1 = r6.extractorOutput
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r6.trackOutput
            java.lang.String r4 = "audio/g711-alaw"
            r5 = -1
            r0.<init>(r1, r2, r3, r4, r5)
            r6.outputWriter = r0
            goto L77
        L31:
            r0 = 7
            if (r8 != r0) goto L43
            com.google.android.exoplayer2.extractor.wav.WavExtractor$PassthroughOutputWriter r0 = new com.google.android.exoplayer2.extractor.wav.WavExtractor$PassthroughOutputWriter
            com.google.android.exoplayer2.extractor.ExtractorOutput r1 = r6.extractorOutput
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r6.trackOutput
            java.lang.String r4 = "audio/g711-mlaw"
            r5 = -1
            r0.<init>(r1, r2, r3, r4, r5)
            r6.outputWriter = r0
            goto L77
        L43:
            int r0 = r3.bitsPerSample
            int r5 = com.google.android.exoplayer2.audio.WavUtil.getPcmEncodingForType(r8, r0)
            if (r5 == 0) goto L59
            com.google.android.exoplayer2.extractor.wav.WavExtractor$PassthroughOutputWriter r0 = new com.google.android.exoplayer2.extractor.wav.WavExtractor$PassthroughOutputWriter
            com.google.android.exoplayer2.extractor.ExtractorOutput r1 = r6.extractorOutput
            com.google.android.exoplayer2.extractor.TrackOutput r2 = r6.trackOutput
            java.lang.String r4 = "audio/raw"
            r0.<init>(r1, r2, r3, r4, r5)
            r6.outputWriter = r0
            goto L77
        L59:
            com.google.android.exoplayer2.ParserException r6 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Unsupported WAV format type: "
            r7.<init>(r8)
            int r8 = r3.formatType
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L6f:
            com.google.android.exoplayer2.ParserException r6 = new com.google.android.exoplayer2.ParserException
            java.lang.String r7 = "Unsupported or unrecognized wav header."
            r6.<init>(r7)
            throw r6
        L77:
            int r8 = r6.dataStartPosition
            r0 = -1
            if (r8 != r0) goto L9c
            android.util.Pair r8 = com.google.android.exoplayer2.extractor.wav.WavHeaderReader.skipToData(r7)
            java.lang.Object r1 = r8.first
            java.lang.Long r1 = (java.lang.Long) r1
            int r1 = r1.intValue()
            r6.dataStartPosition = r1
            java.lang.Object r8 = r8.second
            java.lang.Long r8 = (java.lang.Long) r8
            long r1 = r8.longValue()
            r6.dataEndPosition = r1
            com.google.android.exoplayer2.extractor.wav.WavExtractor$OutputWriter r8 = r6.outputWriter
            int r3 = r6.dataStartPosition
            r8.init(r3, r1)
            goto Lab
        L9c:
            long r1 = r7.getPosition()
            r3 = 0
            int r8 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r8 != 0) goto Lab
            int r8 = r6.dataStartPosition
            r7.skipFully(r8)
        Lab:
            long r1 = r6.dataEndPosition
            r3 = -1
            int r8 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r1 = 0
            if (r8 == 0) goto Lb6
            r8 = 1
            goto Lb7
        Lb6:
            r8 = r1
        Lb7:
            com.google.android.exoplayer2.util.Assertions.checkState(r8)
            long r2 = r6.dataEndPosition
            long r4 = r7.getPosition()
            long r2 = r2 - r4
            com.google.android.exoplayer2.extractor.wav.WavExtractor$OutputWriter r6 = r6.outputWriter
            boolean r6 = r6.sampleData(r7, r2)
            if (r6 == 0) goto Lca
            return r0
        Lca:
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long r1, long r3) {
            r0 = this;
            com.google.android.exoplayer2.extractor.wav.WavExtractor$OutputWriter r0 = r0.outputWriter
            if (r0 == 0) goto L7
            r0.reset(r3)
        L7:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException {
            r0 = this;
            com.google.android.exoplayer2.extractor.wav.WavHeader r0 = com.google.android.exoplayer2.extractor.wav.WavHeaderReader.peek(r1)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }
}
