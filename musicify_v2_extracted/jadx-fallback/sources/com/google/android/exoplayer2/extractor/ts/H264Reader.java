package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H264Reader implements com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader {
    private static final int NAL_UNIT_TYPE_PPS = 8;
    private static final int NAL_UNIT_TYPE_SEI = 6;
    private static final int NAL_UNIT_TYPE_SPS = 7;
    private final boolean allowNonIdrKeyframes;
    private final boolean detectAccessUnits;
    private java.lang.String formatId;
    private boolean hasOutputFormat;
    private com.google.android.exoplayer2.extractor.TrackOutput output;
    private long pesTimeUs;
    private final com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer pps;
    private final boolean[] prefixFlags;
    private boolean randomAccessIndicator;
    private com.google.android.exoplayer2.extractor.ts.H264Reader.SampleReader sampleReader;
    private final com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer sei;
    private final com.google.android.exoplayer2.extractor.ts.SeiReader seiReader;
    private final com.google.android.exoplayer2.util.ParsableByteArray seiWrapper;
    private final com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer sps;
    private long totalBytesWritten;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.ts.H264Reader$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SampleReader {
        private static final int DEFAULT_BUFFER_SIZE = 128;
        private static final int NAL_UNIT_TYPE_AUD = 9;
        private static final int NAL_UNIT_TYPE_IDR = 5;
        private static final int NAL_UNIT_TYPE_NON_IDR = 1;
        private static final int NAL_UNIT_TYPE_PARTITION_A = 2;
        private final boolean allowNonIdrKeyframes;
        private final com.google.android.exoplayer2.util.ParsableNalUnitBitArray bitArray;
        private byte[] buffer;
        private int bufferLength;
        private final boolean detectAccessUnits;
        private boolean isFilling;
        private long nalUnitStartPosition;
        private long nalUnitTimeUs;
        private int nalUnitType;
        private final com.google.android.exoplayer2.extractor.TrackOutput output;
        private final android.util.SparseArray<com.google.android.exoplayer2.util.NalUnitUtil.PpsData> pps;
        private com.google.android.exoplayer2.extractor.ts.H264Reader.SampleReader.SliceHeaderData previousSliceHeader;
        private boolean readingSample;
        private boolean sampleIsKeyframe;
        private long samplePosition;
        private long sampleTimeUs;
        private com.google.android.exoplayer2.extractor.ts.H264Reader.SampleReader.SliceHeaderData sliceHeader;
        private final android.util.SparseArray<com.google.android.exoplayer2.util.NalUnitUtil.SpsData> sps;

        /* JADX INFO: compiled from: MusicApp */
        public static final class SliceHeaderData {
            private static final int SLICE_TYPE_ALL_I = 7;
            private static final int SLICE_TYPE_I = 2;
            private boolean bottomFieldFlag;
            private boolean bottomFieldFlagPresent;
            private int deltaPicOrderCnt0;
            private int deltaPicOrderCnt1;
            private int deltaPicOrderCntBottom;
            private boolean fieldPicFlag;
            private int frameNum;
            private boolean hasSliceType;
            private boolean idrPicFlag;
            private int idrPicId;
            private boolean isComplete;
            private int nalRefIdc;
            private int picOrderCntLsb;
            private int picParameterSetId;
            private int sliceType;
            private com.google.android.exoplayer2.util.NalUnitUtil.SpsData spsData;

            private SliceHeaderData() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ SliceHeaderData(com.google.android.exoplayer2.extractor.ts.H264Reader.AnonymousClass1 r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public static /* synthetic */ boolean access$100(com.google.android.exoplayer2.extractor.ts.H264Reader.SampleReader.SliceHeaderData r0, com.google.android.exoplayer2.extractor.ts.H264Reader.SampleReader.SliceHeaderData r1) {
                    boolean r0 = r0.isFirstVclNalUnitOfPicture(r1)
                    return r0
            }

            private boolean isFirstVclNalUnitOfPicture(com.google.android.exoplayer2.extractor.ts.H264Reader.SampleReader.SliceHeaderData r5) {
                    r4 = this;
                    boolean r0 = r4.isComplete
                    if (r0 == 0) goto L70
                    boolean r0 = r5.isComplete
                    r1 = 1
                    if (r0 == 0) goto L6f
                    int r0 = r4.frameNum
                    int r2 = r5.frameNum
                    if (r0 != r2) goto L6f
                    int r0 = r4.picParameterSetId
                    int r2 = r5.picParameterSetId
                    if (r0 != r2) goto L6f
                    boolean r0 = r4.fieldPicFlag
                    boolean r2 = r5.fieldPicFlag
                    if (r0 != r2) goto L6f
                    boolean r0 = r4.bottomFieldFlagPresent
                    if (r0 == 0) goto L29
                    boolean r0 = r5.bottomFieldFlagPresent
                    if (r0 == 0) goto L29
                    boolean r0 = r4.bottomFieldFlag
                    boolean r2 = r5.bottomFieldFlag
                    if (r0 != r2) goto L6f
                L29:
                    int r0 = r4.nalRefIdc
                    int r2 = r5.nalRefIdc
                    if (r0 == r2) goto L33
                    if (r0 == 0) goto L6f
                    if (r2 == 0) goto L6f
                L33:
                    com.google.android.exoplayer2.util.NalUnitUtil$SpsData r0 = r4.spsData
                    int r0 = r0.picOrderCountType
                    if (r0 != 0) goto L4b
                    com.google.android.exoplayer2.util.NalUnitUtil$SpsData r2 = r5.spsData
                    int r2 = r2.picOrderCountType
                    if (r2 != 0) goto L4b
                    int r2 = r4.picOrderCntLsb
                    int r3 = r5.picOrderCntLsb
                    if (r2 != r3) goto L6f
                    int r2 = r4.deltaPicOrderCntBottom
                    int r3 = r5.deltaPicOrderCntBottom
                    if (r2 != r3) goto L6f
                L4b:
                    if (r0 != r1) goto L5f
                    com.google.android.exoplayer2.util.NalUnitUtil$SpsData r0 = r5.spsData
                    int r0 = r0.picOrderCountType
                    if (r0 != r1) goto L5f
                    int r0 = r4.deltaPicOrderCnt0
                    int r2 = r5.deltaPicOrderCnt0
                    if (r0 != r2) goto L6f
                    int r0 = r4.deltaPicOrderCnt1
                    int r2 = r5.deltaPicOrderCnt1
                    if (r0 != r2) goto L6f
                L5f:
                    boolean r0 = r4.idrPicFlag
                    boolean r2 = r5.idrPicFlag
                    if (r0 != r2) goto L6f
                    if (r0 == 0) goto L70
                    if (r2 == 0) goto L70
                    int r4 = r4.idrPicId
                    int r5 = r5.idrPicId
                    if (r4 == r5) goto L70
                L6f:
                    return r1
                L70:
                    r4 = 0
                    return r4
            }

            public void clear() {
                    r1 = this;
                    r0 = 0
                    r1.hasSliceType = r0
                    r1.isComplete = r0
                    return
            }

            public boolean isISlice() {
                    r1 = this;
                    boolean r0 = r1.hasSliceType
                    if (r0 == 0) goto Le
                    int r1 = r1.sliceType
                    r0 = 7
                    if (r1 == r0) goto Lc
                    r0 = 2
                    if (r1 != r0) goto Le
                Lc:
                    r1 = 1
                    return r1
                Le:
                    r1 = 0
                    return r1
            }

            public void setAll(com.google.android.exoplayer2.util.NalUnitUtil.SpsData r1, int r2, int r3, int r4, int r5, boolean r6, boolean r7, boolean r8, boolean r9, int r10, int r11, int r12, int r13, int r14) {
                    r0 = this;
                    r0.spsData = r1
                    r0.nalRefIdc = r2
                    r0.sliceType = r3
                    r0.frameNum = r4
                    r0.picParameterSetId = r5
                    r0.fieldPicFlag = r6
                    r0.bottomFieldFlagPresent = r7
                    r0.bottomFieldFlag = r8
                    r0.idrPicFlag = r9
                    r0.idrPicId = r10
                    r0.picOrderCntLsb = r11
                    r0.deltaPicOrderCntBottom = r12
                    r0.deltaPicOrderCnt0 = r13
                    r0.deltaPicOrderCnt1 = r14
                    r1 = 1
                    r0.isComplete = r1
                    r0.hasSliceType = r1
                    return
            }

            public void setSliceType(int r1) {
                    r0 = this;
                    r0.sliceType = r1
                    r1 = 1
                    r0.hasSliceType = r1
                    return
            }
        }

        public SampleReader(com.google.android.exoplayer2.extractor.TrackOutput r1, boolean r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.output = r1
                r0.allowNonIdrKeyframes = r2
                r0.detectAccessUnits = r3
                android.util.SparseArray r1 = new android.util.SparseArray
                r1.<init>()
                r0.sps = r1
                android.util.SparseArray r1 = new android.util.SparseArray
                r1.<init>()
                r0.pps = r1
                com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData r1 = new com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData
                r2 = 0
                r1.<init>(r2)
                r0.previousSliceHeader = r1
                com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData r1 = new com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData
                r1.<init>(r2)
                r0.sliceHeader = r1
                r1 = 128(0x80, float:1.8E-43)
                byte[] r1 = new byte[r1]
                r0.buffer = r1
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r2 = new com.google.android.exoplayer2.util.ParsableNalUnitBitArray
                r3 = 0
                r2.<init>(r1, r3, r3)
                r0.bitArray = r2
                r0.reset()
                return
        }

        private void outputSample(int r8) {
                r7 = this;
                boolean r3 = r7.sampleIsKeyframe
                long r0 = r7.nalUnitStartPosition
                long r4 = r7.samplePosition
                long r0 = r0 - r4
                int r4 = (int) r0
                com.google.android.exoplayer2.extractor.TrackOutput r0 = r7.output
                long r1 = r7.sampleTimeUs
                r6 = 0
                r5 = r8
                r0.sampleMetadata(r1, r3, r4, r5, r6)
                return
        }

        public void appendToNalUnit(byte[] r24, int r25, int r26) {
                r23 = this;
                r0 = r23
                r1 = r25
                boolean r2 = r0.isFilling
                if (r2 != 0) goto La
                goto L184
            La:
                int r2 = r26 - r1
                byte[] r3 = r0.buffer
                int r4 = r3.length
                int r5 = r0.bufferLength
                int r6 = r5 + r2
                r7 = 2
                if (r4 >= r6) goto L1e
                int r5 = r5 + r2
                int r5 = r5 * r7
                byte[] r3 = java.util.Arrays.copyOf(r3, r5)
                r0.buffer = r3
            L1e:
                byte[] r3 = r0.buffer
                int r4 = r0.bufferLength
                r5 = r24
                java.lang.System.arraycopy(r5, r1, r3, r4, r2)
                int r1 = r0.bufferLength
                int r1 = r1 + r2
                r0.bufferLength = r1
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r2 = r0.bitArray
                byte[] r3 = r0.buffer
                r4 = 0
                r2.reset(r3, r4, r1)
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                r2 = 8
                boolean r1 = r1.canReadBits(r2)
                if (r1 != 0) goto L40
                goto L184
            L40:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                r1.skipBit()
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                int r10 = r1.readBits(r7)
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                r2 = 5
                r1.skipBits(r2)
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                boolean r1 = r1.canReadExpGolombCodedNum()
                if (r1 != 0) goto L5b
                goto L184
            L5b:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                r1.readUnsignedExpGolombCodedInt()
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                boolean r1 = r1.canReadExpGolombCodedNum()
                if (r1 != 0) goto L6a
                goto L184
            L6a:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                int r11 = r1.readUnsignedExpGolombCodedInt()
                boolean r1 = r0.detectAccessUnits
                if (r1 != 0) goto L7c
                r0.isFilling = r4
                com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData r0 = r0.sliceHeader
                r0.setSliceType(r11)
                return
            L7c:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                boolean r1 = r1.canReadExpGolombCodedNum()
                if (r1 != 0) goto L86
                goto L184
            L86:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                int r13 = r1.readUnsignedExpGolombCodedInt()
                android.util.SparseArray<com.google.android.exoplayer2.util.NalUnitUtil$PpsData> r1 = r0.pps
                int r1 = r1.indexOfKey(r13)
                if (r1 >= 0) goto L97
                r0.isFilling = r4
                return
            L97:
                android.util.SparseArray<com.google.android.exoplayer2.util.NalUnitUtil$PpsData> r1 = r0.pps
                java.lang.Object r1 = r1.get(r13)
                com.google.android.exoplayer2.util.NalUnitUtil$PpsData r1 = (com.google.android.exoplayer2.util.NalUnitUtil.PpsData) r1
                android.util.SparseArray<com.google.android.exoplayer2.util.NalUnitUtil$SpsData> r3 = r0.sps
                int r5 = r1.seqParameterSetId
                java.lang.Object r3 = r3.get(r5)
                r9 = r3
                com.google.android.exoplayer2.util.NalUnitUtil$SpsData r9 = (com.google.android.exoplayer2.util.NalUnitUtil.SpsData) r9
                boolean r3 = r9.separateColorPlaneFlag
                if (r3 == 0) goto Lbd
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r3 = r0.bitArray
                boolean r3 = r3.canReadBits(r7)
                if (r3 != 0) goto Lb8
                goto L184
            Lb8:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r3 = r0.bitArray
                r3.skipBits(r7)
            Lbd:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r3 = r0.bitArray
                int r5 = r9.frameNumLength
                boolean r3 = r3.canReadBits(r5)
                if (r3 != 0) goto Lc9
                goto L184
            Lc9:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r3 = r0.bitArray
                int r5 = r9.frameNumLength
                int r12 = r3.readBits(r5)
                boolean r3 = r9.frameMbsOnlyFlag
                r5 = 1
                if (r3 != 0) goto L102
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r3 = r0.bitArray
                boolean r3 = r3.canReadBits(r5)
                if (r3 != 0) goto Le0
                goto L184
            Le0:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r3 = r0.bitArray
                boolean r3 = r3.readBit()
                if (r3 == 0) goto Lfd
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r6 = r0.bitArray
                boolean r6 = r6.canReadBits(r5)
                if (r6 != 0) goto Lf2
                goto L184
            Lf2:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r6 = r0.bitArray
                boolean r6 = r6.readBit()
                r14 = r3
                r15 = r5
                r16 = r6
                goto L105
            Lfd:
                r14 = r3
                r15 = r4
            Lff:
                r16 = r15
                goto L105
            L102:
                r14 = r4
                r15 = r14
                goto Lff
            L105:
                int r3 = r0.nalUnitType
                if (r3 != r2) goto L10c
                r17 = r5
                goto L10e
            L10c:
                r17 = r4
            L10e:
                if (r17 == 0) goto L123
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r2 = r0.bitArray
                boolean r2 = r2.canReadExpGolombCodedNum()
                if (r2 != 0) goto L11a
                goto L184
            L11a:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r2 = r0.bitArray
                int r2 = r2.readUnsignedExpGolombCodedInt()
                r18 = r2
                goto L125
            L123:
                r18 = r4
            L125:
                int r2 = r9.picOrderCountType
                if (r2 != 0) goto L161
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r2 = r0.bitArray
                int r3 = r9.picOrderCntLsbLength
                boolean r2 = r2.canReadBits(r3)
                if (r2 != 0) goto L134
                goto L184
            L134:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r2 = r0.bitArray
                int r3 = r9.picOrderCntLsbLength
                int r2 = r2.readBits(r3)
                boolean r1 = r1.bottomFieldPicOrderInFramePresentFlag
                if (r1 == 0) goto L15a
                if (r14 != 0) goto L15a
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                boolean r1 = r1.canReadExpGolombCodedNum()
                if (r1 != 0) goto L14b
                goto L184
            L14b:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                int r1 = r1.readSignedExpGolombCodedInt()
                r20 = r1
                r19 = r2
                r21 = r4
            L157:
                r22 = r21
                goto L1a2
            L15a:
                r19 = r2
                r20 = r4
            L15e:
                r21 = r20
                goto L157
            L161:
                if (r2 != r5) goto L19d
                boolean r2 = r9.deltaPicOrderAlwaysZeroFlag
                if (r2 != 0) goto L19d
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r2 = r0.bitArray
                boolean r2 = r2.canReadExpGolombCodedNum()
                if (r2 != 0) goto L170
                goto L184
            L170:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r2 = r0.bitArray
                int r2 = r2.readSignedExpGolombCodedInt()
                boolean r1 = r1.bottomFieldPicOrderInFramePresentFlag
                if (r1 == 0) goto L194
                if (r14 != 0) goto L194
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                boolean r1 = r1.canReadExpGolombCodedNum()
                if (r1 != 0) goto L185
            L184:
                return
            L185:
                com.google.android.exoplayer2.util.ParsableNalUnitBitArray r1 = r0.bitArray
                int r1 = r1.readSignedExpGolombCodedInt()
                r22 = r1
                r21 = r2
                r19 = r4
                r20 = r19
                goto L1a2
            L194:
                r21 = r2
                r19 = r4
                r20 = r19
                r22 = r20
                goto L1a2
            L19d:
                r19 = r4
                r20 = r19
                goto L15e
            L1a2:
                com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData r8 = r0.sliceHeader
                r8.setAll(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
                r0.isFilling = r4
                return
        }

        public boolean endNalUnit(long r5, int r7, boolean r8, boolean r9) {
                r4 = this;
                int r0 = r4.nalUnitType
                r1 = 9
                r2 = 0
                r3 = 1
                if (r0 == r1) goto L16
                boolean r0 = r4.detectAccessUnits
                if (r0 == 0) goto L30
                com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData r0 = r4.sliceHeader
                com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData r1 = r4.previousSliceHeader
                boolean r0 = com.google.android.exoplayer2.extractor.ts.H264Reader.SampleReader.SliceHeaderData.access$100(r0, r1)
                if (r0 == 0) goto L30
            L16:
                if (r8 == 0) goto L24
                boolean r8 = r4.readingSample
                if (r8 == 0) goto L24
                long r0 = r4.nalUnitStartPosition
                long r5 = r5 - r0
                int r5 = (int) r5
                int r7 = r7 + r5
                r4.outputSample(r7)
            L24:
                long r5 = r4.nalUnitStartPosition
                r4.samplePosition = r5
                long r5 = r4.nalUnitTimeUs
                r4.sampleTimeUs = r5
                r4.sampleIsKeyframe = r2
                r4.readingSample = r3
            L30:
                boolean r5 = r4.allowNonIdrKeyframes
                if (r5 == 0) goto L3a
                com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData r5 = r4.sliceHeader
                boolean r9 = r5.isISlice()
            L3a:
                boolean r5 = r4.sampleIsKeyframe
                int r6 = r4.nalUnitType
                r7 = 5
                if (r6 == r7) goto L45
                if (r9 == 0) goto L46
                if (r6 != r3) goto L46
            L45:
                r2 = r3
            L46:
                r5 = r5 | r2
                r4.sampleIsKeyframe = r5
                return r5
        }

        public boolean needsSpsPps() {
                r0 = this;
                boolean r0 = r0.detectAccessUnits
                return r0
        }

        public void putPps(com.google.android.exoplayer2.util.NalUnitUtil.PpsData r2) {
                r1 = this;
                android.util.SparseArray<com.google.android.exoplayer2.util.NalUnitUtil$PpsData> r1 = r1.pps
                int r0 = r2.picParameterSetId
                r1.append(r0, r2)
                return
        }

        public void putSps(com.google.android.exoplayer2.util.NalUnitUtil.SpsData r2) {
                r1 = this;
                android.util.SparseArray<com.google.android.exoplayer2.util.NalUnitUtil$SpsData> r1 = r1.sps
                int r0 = r2.seqParameterSetId
                r1.append(r0, r2)
                return
        }

        public void reset() {
                r1 = this;
                r0 = 0
                r1.isFilling = r0
                r1.readingSample = r0
                com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData r1 = r1.sliceHeader
                r1.clear()
                return
        }

        public void startNalUnit(long r1, int r3, long r4) {
                r0 = this;
                r0.nalUnitType = r3
                r0.nalUnitTimeUs = r4
                r0.nalUnitStartPosition = r1
                boolean r1 = r0.allowNonIdrKeyframes
                r2 = 1
                if (r1 == 0) goto Ld
                if (r3 == r2) goto L19
            Ld:
                boolean r1 = r0.detectAccessUnits
                if (r1 == 0) goto L29
                r1 = 5
                if (r3 == r1) goto L19
                if (r3 == r2) goto L19
                r1 = 2
                if (r3 != r1) goto L29
            L19:
                com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData r1 = r0.previousSliceHeader
                com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader$SliceHeaderData r3 = r0.sliceHeader
                r0.previousSliceHeader = r3
                r0.sliceHeader = r1
                r1.clear()
                r1 = 0
                r0.bufferLength = r1
                r0.isFilling = r2
            L29:
                return
        }
    }

    public H264Reader(com.google.android.exoplayer2.extractor.ts.SeiReader r1, boolean r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.seiReader = r1
            r0.allowNonIdrKeyframes = r2
            r0.detectAccessUnits = r3
            r1 = 3
            boolean[] r1 = new boolean[r1]
            r0.prefixFlags = r1
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = new com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer
            r2 = 7
            r3 = 128(0x80, float:1.8E-43)
            r1.<init>(r2, r3)
            r0.sps = r1
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = new com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer
            r2 = 8
            r1.<init>(r2, r3)
            r0.pps = r1
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = new com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer
            r2 = 6
            r1.<init>(r2, r3)
            r0.sei = r1
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1.<init>()
            r0.seiWrapper = r1
            return
    }

    private void endNalUnit(long r18, int r20, int r21, long r22) {
            r17 = this;
            r0 = r17
            r1 = r21
            boolean r2 = r0.hasOutputFormat
            if (r2 == 0) goto L10
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r2 = r0.sampleReader
            boolean r2 = r2.needsSpsPps()
            if (r2 == 0) goto Ldf
        L10:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r2 = r0.sps
            r2.endNalUnit(r1)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r2 = r0.pps
            r2.endNalUnit(r1)
            boolean r2 = r0.hasOutputFormat
            r3 = 3
            if (r2 != 0) goto La6
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r2 = r0.sps
            boolean r2 = r2.isCompleted()
            if (r2 == 0) goto Ldf
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r2 = r0.pps
            boolean r2 = r2.isCompleted()
            if (r2 == 0) goto Ldf
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r2 = r0.sps
            byte[] r4 = r2.nalData
            int r2 = r2.nalLength
            byte[] r2 = java.util.Arrays.copyOf(r4, r2)
            r12.add(r2)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r2 = r0.pps
            byte[] r4 = r2.nalData
            int r2 = r2.nalLength
            byte[] r2 = java.util.Arrays.copyOf(r4, r2)
            r12.add(r2)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r2 = r0.sps
            byte[] r4 = r2.nalData
            int r2 = r2.nalLength
            com.google.android.exoplayer2.util.NalUnitUtil$SpsData r2 = com.google.android.exoplayer2.util.NalUnitUtil.parseSpsNalUnit(r4, r3, r2)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r4 = r0.pps
            byte[] r5 = r4.nalData
            int r4 = r4.nalLength
            com.google.android.exoplayer2.util.NalUnitUtil$PpsData r3 = com.google.android.exoplayer2.util.NalUnitUtil.parsePpsNalUnit(r5, r3, r4)
            com.google.android.exoplayer2.extractor.TrackOutput r4 = r0.output
            r5 = r4
            java.lang.String r4 = r0.formatId
            int r6 = r2.profileIdc
            int r7 = r2.constraintsFlagsAndReservedZero2Bits
            int r8 = r2.levelIdc
            java.lang.String r6 = com.google.android.exoplayer2.util.CodecSpecificDataUtil.buildAvcCodecString(r6, r7, r8)
            int r9 = r2.width
            int r10 = r2.height
            float r14 = r2.pixelWidthAspectRatio
            r15 = 0
            r7 = r5
            java.lang.String r5 = "video/avc"
            r8 = r7
            r7 = -1
            r11 = r8
            r8 = -1
            r13 = r11
            r11 = -1082130432(0xffffffffbf800000, float:-1.0)
            r16 = r13
            r13 = -1
            r1 = r16
            com.google.android.exoplayer2.Format r4 = com.google.android.exoplayer2.Format.createVideoSampleFormat(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1.format(r4)
            r1 = 1
            r0.hasOutputFormat = r1
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r1 = r0.sampleReader
            r1.putSps(r2)
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r1 = r0.sampleReader
            r1.putPps(r3)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r0.sps
            r1.reset()
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r0.pps
            r1.reset()
            goto Ldf
        La6:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r0.sps
            boolean r1 = r1.isCompleted()
            if (r1 == 0) goto Lc3
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r0.sps
            byte[] r2 = r1.nalData
            int r1 = r1.nalLength
            com.google.android.exoplayer2.util.NalUnitUtil$SpsData r1 = com.google.android.exoplayer2.util.NalUnitUtil.parseSpsNalUnit(r2, r3, r1)
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r2 = r0.sampleReader
            r2.putSps(r1)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r0.sps
            r1.reset()
            goto Ldf
        Lc3:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r0.pps
            boolean r1 = r1.isCompleted()
            if (r1 == 0) goto Ldf
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r0.pps
            byte[] r2 = r1.nalData
            int r1 = r1.nalLength
            com.google.android.exoplayer2.util.NalUnitUtil$PpsData r1 = com.google.android.exoplayer2.util.NalUnitUtil.parsePpsNalUnit(r2, r3, r1)
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r2 = r0.sampleReader
            r2.putPps(r1)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r0.pps
            r1.reset()
        Ldf:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r0.sei
            r2 = r21
            boolean r1 = r1.endNalUnit(r2)
            if (r1 == 0) goto L10b
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r1 = r0.sei
            byte[] r2 = r1.nalData
            int r1 = r1.nalLength
            int r1 = com.google.android.exoplayer2.util.NalUnitUtil.unescapeStream(r2, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r0.seiWrapper
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r3 = r0.sei
            byte[] r3 = r3.nalData
            r2.reset(r3, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r0.seiWrapper
            r2 = 4
            r1.setPosition(r2)
            com.google.android.exoplayer2.extractor.ts.SeiReader r1 = r0.seiReader
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r0.seiWrapper
            r3 = r22
            r1.consume(r3, r2)
        L10b:
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r3 = r0.sampleReader
            boolean r7 = r0.hasOutputFormat
            boolean r8 = r0.randomAccessIndicator
            r4 = r18
            r6 = r20
            boolean r1 = r3.endNalUnit(r4, r6, r7, r8)
            if (r1 == 0) goto L11e
            r1 = 0
            r0.randomAccessIndicator = r1
        L11e:
            return
    }

    private void nalUnitData(byte[] r2, int r3, int r4) {
            r1 = this;
            boolean r0 = r1.hasOutputFormat
            if (r0 == 0) goto Lc
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r0 = r1.sampleReader
            boolean r0 = r0.needsSpsPps()
            if (r0 == 0) goto L16
        Lc:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r1.sps
            r0.appendToNalUnit(r2, r3, r4)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r1.pps
            r0.appendToNalUnit(r2, r3, r4)
        L16:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r1.sei
            r0.appendToNalUnit(r2, r3, r4)
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r1 = r1.sampleReader
            r1.appendToNalUnit(r2, r3, r4)
            return
    }

    private void startNalUnit(long r2, int r4, long r5) {
            r1 = this;
            boolean r0 = r1.hasOutputFormat
            if (r0 == 0) goto Lc
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r0 = r1.sampleReader
            boolean r0 = r0.needsSpsPps()
            if (r0 == 0) goto L16
        Lc:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r1.sps
            r0.startNalUnit(r4)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r1.pps
            r0.startNalUnit(r4)
        L16:
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r1.sei
            r0.startNalUnit(r4)
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r1 = r1.sampleReader
            r1.startNalUnit(r2, r4, r5)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(com.google.android.exoplayer2.util.ParsableByteArray r15) {
            r14 = this;
            int r0 = r15.getPosition()
            int r1 = r15.limit()
            byte[] r2 = r15.data
            long r3 = r14.totalBytesWritten
            int r5 = r15.bytesLeft()
            long r5 = (long) r5
            long r3 = r3 + r5
            r14.totalBytesWritten = r3
            com.google.android.exoplayer2.extractor.TrackOutput r3 = r14.output
            int r4 = r15.bytesLeft()
            r3.sampleData(r15, r4)
        L1d:
            boolean[] r15 = r14.prefixFlags
            int r15 = com.google.android.exoplayer2.util.NalUnitUtil.findNalUnit(r2, r0, r1, r15)
            if (r15 != r1) goto L29
            r14.nalUnitData(r2, r0, r1)
            return
        L29:
            int r6 = com.google.android.exoplayer2.util.NalUnitUtil.getNalUnitType(r2, r15)
            int r3 = r15 - r0
            if (r3 <= 0) goto L34
            r14.nalUnitData(r2, r0, r15)
        L34:
            int r10 = r1 - r15
            long r4 = r14.totalBytesWritten
            long r7 = (long) r10
            long r4 = r4 - r7
            if (r3 >= 0) goto L3f
            int r0 = -r3
        L3d:
            r11 = r0
            goto L41
        L3f:
            r0 = 0
            goto L3d
        L41:
            long r12 = r14.pesTimeUs
            r7 = r14
            r8 = r4
            r7.endNalUnit(r8, r10, r11, r12)
            r3 = r7
            long r7 = r3.pesTimeUs
            r3.startNalUnit(r4, r6, r7)
            int r0 = r15 + 3
            r14 = r3
            goto L1d
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(com.google.android.exoplayer2.extractor.ExtractorOutput r5, com.google.android.exoplayer2.extractor.ts.TsPayloadReader.TrackIdGenerator r6) {
            r4 = this;
            r6.generateNewId()
            java.lang.String r0 = r6.getFormatId()
            r4.formatId = r0
            int r0 = r6.getTrackId()
            r1 = 2
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r5.track(r0, r1)
            r4.output = r0
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r1 = new com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader
            boolean r2 = r4.allowNonIdrKeyframes
            boolean r3 = r4.detectAccessUnits
            r1.<init>(r0, r2, r3)
            r4.sampleReader = r1
            com.google.android.exoplayer2.extractor.ts.SeiReader r4 = r4.seiReader
            r4.createTracks(r5, r6)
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
            r0.pesTimeUs = r1
            boolean r1 = r0.randomAccessIndicator
            r2 = r3 & 2
            if (r2 == 0) goto La
            r2 = 1
            goto Lb
        La:
            r2 = 0
        Lb:
            r1 = r1 | r2
            r0.randomAccessIndicator = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
            r2 = this;
            boolean[] r0 = r2.prefixFlags
            com.google.android.exoplayer2.util.NalUnitUtil.clearPrefixFlags(r0)
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r2.sps
            r0.reset()
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r2.pps
            r0.reset()
            com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer r0 = r2.sei
            r0.reset()
            com.google.android.exoplayer2.extractor.ts.H264Reader$SampleReader r0 = r2.sampleReader
            r0.reset()
            r0 = 0
            r2.totalBytesWritten = r0
            r0 = 0
            r2.randomAccessIndicator = r0
            return
    }
}
